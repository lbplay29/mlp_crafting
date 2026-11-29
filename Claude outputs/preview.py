"""Prototype: convert humanoid armor textures (64x32) into the pony texture layout (128x128),
three ways, and render a simple 3D preview of each on the pony body.

Face/UV conventions copied from net.minecraft.client.model.geom.ModelPart.Cube (1.21.1).
Model space: +y is DOWN, the pony faces -z (NORTH).
"""
import math
import sys
from PIL import Image, ImageDraw, ImageFont

ATT, OUT = sys.argv[1], sys.argv[2]
L1 = Image.open(f"{ATT}/442ec4d0-image.png").convert("RGBA")  # gold_layer_1
L2 = Image.open(f"{ATT}/f8822286-image.png").convert("RGBA")  # gold_layer_2
PONY_BASE = Image.open(f"{ATT}/9f2657fe-image.png").convert("RGBA")

# ---------------------------------------------------------------- cube face regions
def face_rects(u, v, w, h, d):
    """Texture rectangle (x0, y0, x1, y1) of each face, as ModelPart.Cube lays them out."""
    return {
        "DOWN":  (u + d,         v,     u + d + w,         v + d),      # visual TOP (model y is down)
        "UP":    (u + d + w,     v,     u + d + 2 * w,     v + d),      # visual BOTTOM
        "WEST":  (u,             v + d, u + d,             v + d + h),
        "NORTH": (u + d,         v + d, u + d + w,         v + d + h),  # front
        "EAST":  (u + d + w,     v + d, u + 2 * d + w,     v + d + h),
        "SOUTH": (u + 2 * d + w, v + d, u + 2 * d + 2 * w, v + d + h),  # back
    }

def get_face(img, box, face):
    return img.crop(face_rects(*box)[face])

def flip_h(im): return im.transpose(Image.FLIP_LEFT_RIGHT)
def flip_v(im): return im.transpose(Image.FLIP_TOP_BOTTOM)
def transpose(im): return im.transpose(Image.TRANSPOSE)

def mirror_box_net(net_get):
    """Mirrored cube (CubeListBuilder.mirror()): every face flipped horizontally, WEST/EAST swapped."""
    swap = {"WEST": "EAST", "EAST": "WEST"}
    return lambda face: flip_h(net_get(swap.get(face, face)))

# ---------------------------------------------------------------- resizing methods
def resize_nearest(im, W, H):
    return im.resize((W, H), Image.NEAREST)

def _axis_map(n_src, n_dst, border):
    """Index map that keeps `border` pixels at each end and nearest-resamples the middle."""
    if n_src == n_dst:
        return list(range(n_src))
    if n_dst <= 2 * border or n_src <= 2 * border:
        return [min(n_src - 1, int(i * n_src / n_dst)) for i in range(n_dst)]
    mid_src, mid_dst = n_src - 2 * border, n_dst - 2 * border
    out = list(range(border))
    out += [border + min(mid_src - 1, int((i + 0.5) * mid_src / mid_dst)) for i in range(mid_dst)]
    out += [n_src - border + i for i in range(border)]
    return out

def resize_9slice(im, W, H, border=1):
    """Keep the 1px rim crisp, stretch/shrink only the middle."""
    xs, ys = _axis_map(im.width, W, border), _axis_map(im.height, H, border)
    src, out = im.load(), Image.new("RGBA", (W, H))
    dst = out.load()
    for y in range(H):
        for x in range(W):
            dst[x, y] = src[xs[x], ys[y]]
    return out

def put(dest, box, face, im, resize, sub=None):
    """Write `im` into a face of a pony cube. `sub` = (fx0, fy0, fx1, fy1) fraction of the face to fill."""
    x0, y0, x1, y1 = face_rects(*box)[face]
    if sub:
        fx0, fy0, fx1, fy1 = sub
        w, h = x1 - x0, y1 - y0
        x0, x1 = x0 + round(fx0 * w), x0 + round(fx1 * w)
        y0, y1 = y0 + round(fy0 * h), y0 + round(fy1 * h)
    im = resize(im, x1 - x0, y1 - y0)
    dest.alpha_composite(im, (x0, y0))

# ---------------------------------------------------------------- the two body plans
H_HEAD, H_BODY, H_ARM, H_LEG = (0, 0, 8, 8, 8), (16, 16, 8, 12, 4), (40, 16, 4, 12, 4), (0, 16, 4, 12, 4)

P_HEAD = (0, 44, 8, 8, 8)
P_BODY = (0, 0, 8, 7, 15)
P_FRONT_R, P_FRONT_L = (0, 60, 4, 11, 4), (16, 60, 4, 11, 4)
P_HIND_R, P_HIND_L = (32, 60, 4, 11, 4), (48, 60, 4, 11, 4)

def body_faces(src):
    """Human torso laid along the pony: chest-front on the back, shoulders on the pony chest,
    waist on the rump. Returns pony-oriented face images (still at human pixel size)."""
    g = lambda f: get_face(src, H_BODY, f)
    return {
        "DOWN":  flip_v(g("NORTH")),                   # pony back   <- chestplate front
        "UP":    flip_v(flip_h(g("SOUTH"))),           # pony belly  <- chestplate back
        "WEST":  flip_h(flip_v(transpose(g("WEST")))), # pony side   <- human side (turned)
        "EAST":  transpose(g("EAST")),
        "NORTH": flip_v(g("DOWN")),                    # pony chest  <- shoulders
        "SOUTH": flip_v(flip_h(g("UP"))),              # pony rump   <- waist
    }

def body_faces_wrap(src):
    """Only uses faces that armor textures actually fill (front, back, sides)."""
    g = lambda f: get_face(src, H_BODY, f)
    front, back = g("NORTH"), g("SOUTH")
    return {
        "NORTH": front.crop((0, 0, 8, 8)),                 # pony chest <- top of chestplate front
        "DOWN":  flip_v(flip_h(back)),                     # pony back  <- chestplate back plate
        "UP":    flip_v(front.crop((0, 4, 8, 12))),        # belly      <- lower chestplate front
        "WEST":  flip_h(flip_v(transpose(g("WEST")))),     # sides      <- human sides, turned
        "EAST":  transpose(g("EAST")),
    }

def belt_faces(src):
    """Leggings: only the belt rows (7..12) of the waist are filled. Turn it into a band."""
    g = lambda f: get_face(src, H_BODY, f)
    return {
        "SOUTH": flip_h(g("SOUTH")).crop((0, 5, 8, 12)),   # rump
        "WEST":  flip_h(flip_v(transpose(g("WEST").crop((0, 7, 4, 12))))),
        "EAST":  transpose(g("EAST").crop((0, 7, 4, 12))),
        "DOWN":  flip_v(flip_h(g("SOUTH").crop((0, 7, 8, 12)))),
        "UP":    flip_v(g("NORTH").crop((0, 7, 8, 12))),
    }

def leg_net(src, box, mirrored):
    net = lambda f: get_face(src, box, f)
    return mirror_box_net(net) if mirrored else net

LEG_FACES = ["DOWN", "UP", "WEST", "NORTH", "EAST", "SOUTH"]

def put_leg(dest, pbox, net, resize, rows=None):
    """Copy a 4x12x4 human limb onto a 4x11x4 pony leg. rows=(a, b): only human rows a..b (of 12)
    go onto the matching fraction of the pony leg (sides only), the rest stays transparent."""
    for f in LEG_FACES:
        im = net(f)
        if f in ("DOWN", "UP"):
            if rows is None or (f == "DOWN" and rows[0] == 0) or (f == "UP" and rows[1] == 12):
                put(dest, pbox, f, im, resize)
            continue
        if rows is None:
            put(dest, pbox, f, im, resize)
        else:
            a, b = rows
            put(dest, pbox, f, im.crop((0, a, im.width, b)), resize, sub=(0, a / 12, 1, b / 12))

# ---------------------------------------------------------------- the three approaches
def convert(approach):
    """Returns (outer, inner) pony-layout textures: outer from layer_1, inner from layer_2."""
    resize = resize_nearest if approach == "stretch" else resize_9slice
    outer = Image.new("RGBA", (128, 128))
    inner = Image.new("RGBA", (128, 128))

    # Helmet: identical 8x8x8 box, straight copy of the whole net.
    x0, y0, _, _ = face_rects(*H_HEAD)["WEST"]
    outer.alpha_composite(L1.crop((0, 0, 32, 16)), (0, 44))

    # Legs. Chestplate sleeves -> upper front legs, leggings -> hind legs, boots -> all four (lower).
    arm_r, arm_l = leg_net(L1, H_ARM, False), leg_net(L1, H_ARM, True)
    boot_r, boot_l = leg_net(L1, H_LEG, False), leg_net(L1, H_LEG, True)
    pants_r, pants_l = leg_net(L2, H_LEG, False), leg_net(L2, H_LEG, True)
    for pbox, arm, boot in ((P_FRONT_R, arm_r, boot_r), (P_FRONT_L, arm_l, boot_l)):
        put_leg(outer, pbox, arm, resize, rows=(0, 7))
        put_leg(outer, pbox, boot, resize, rows=(7, 12))
    for pbox, pants, boot in ((P_HIND_R, pants_r, boot_r), (P_HIND_L, pants_l, boot_l)):
        put_leg(inner, pbox, pants, resize)
        put_leg(outer, pbox, boot, resize, rows=(7, 12))

    # Body.
    chest = body_faces(L1)
    if approach in ("stretch", "9slice"):
        for f, im in chest.items():
            put(outer, P_BODY, f, im, resize)
    elif approach == "wrap":
        for f, im in body_faces_wrap(L1).items():
            put(outer, P_BODY, f, im, resize)
        band = 5 / 15  # rear third of the barrel
        belt = belt_faces(L2)
        put(inner, P_BODY, "SOUTH", belt["SOUTH"], resize)
        put(inner, P_BODY, "DOWN", belt["DOWN"], resize, sub=(0, 0, 1, band))
        put(inner, P_BODY, "UP", belt["UP"], resize, sub=(0, 0, 1, band))
        put(inner, P_BODY, "WEST", belt["WEST"], resize, sub=(0, 0, band, 1))
        put(inner, P_BODY, "EAST", belt["EAST"], resize, sub=(1 - band, 0, 1, 1))
    else:  # split: chestplate covers the front ~half of the barrel, leggings' waist the back half
        hips = body_faces(L2)
        front, back = 8 / 15, 7 / 15
        # Texture direction of "towards the head" differs per face (see face conventions):
        #   DOWN/UP rows go towards -z (head at the bottom), WEST cols go towards -z,
        #   EAST cols go towards +z.
        put(outer, P_BODY, "DOWN", chest["DOWN"], resize, sub=(0, back, 1, 1))
        put(outer, P_BODY, "UP", chest["UP"], resize, sub=(0, back, 1, 1))
        put(outer, P_BODY, "WEST", chest["WEST"], resize, sub=(back, 0, 1, 1))
        put(outer, P_BODY, "EAST", chest["EAST"], resize, sub=(0, 0, front, 1))
        put(outer, P_BODY, "NORTH", chest["NORTH"], resize)
        put(inner, P_BODY, "DOWN", hips["DOWN"], resize, sub=(0, 0, 1, back))
        put(inner, P_BODY, "UP", hips["UP"], resize, sub=(0, 0, 1, back))
        put(inner, P_BODY, "WEST", hips["WEST"], resize, sub=(0, 0, back, 1))
        put(inner, P_BODY, "EAST", hips["EAST"], resize, sub=(front, 0, 1, 1))
        put(inner, P_BODY, "SOUTH", hips["SOUTH"], resize)
    return outer, inner

# ---------------------------------------------------------------- tiny 3D renderer
def cube_polys(u, v, w, h, d, origin, grow=0.0):
    """ModelPart.Cube polygons: list of (face, [4 x (x,y,z)], (u1,v1,u2,v2))."""
    ox, oy, oz = origin[0] - grow, origin[1] - grow, origin[2] - grow
    fx, fy, fz = origin[0] + w + grow, origin[1] + h + grow, origin[2] + d + grow
    V = {
        7: (ox, oy, oz), 0: (fx, oy, oz), 1: (fx, fy, oz), 2: (ox, fy, oz),
        3: (ox, oy, fz), 4: (fx, oy, fz), 5: (fx, fy, fz), 6: (ox, fy, fz),
    }
    f4, f5, f6, f7 = u, u + d, u + d + w, u + d + 2 * w
    f8, f9 = u + d + w + d, u + d + w + d + w
    f10, f11, f12 = v, v + d, v + d + h
    return [
        ("DOWN", [V[4], V[3], V[7], V[0]], (f5, f10, f6, f11)),
        ("UP", [V[1], V[2], V[6], V[5]], (f6, f11, f7, f10)),
        ("WEST", [V[7], V[3], V[6], V[2]], (f4, f11, f5, f12)),
        ("NORTH", [V[0], V[7], V[2], V[1]], (f5, f11, f6, f12)),
        ("EAST", [V[4], V[0], V[1], V[5]], (f6, f11, f8, f12)),
        ("SOUTH", [V[3], V[4], V[5], V[6]], (f8, f11, f9, f12)),
    ]

# Pony parts: (texture box, cube origin in part space, part position in model space)
ROOT = (0.0, 10.0, -1.0)
def add(a, b): return tuple(x + y for x, y in zip(a, b))
PARTS = {
    "head": (P_HEAD, (-4, -8.9, -6), add(ROOT, (0, -3.2, -4))),
    "body": (P_BODY, (-4, -2.5, -8), add(ROOT, (0, -0.7, 2))),
    "front_r": (P_FRONT_R, (-2, -10.75, -2), add(ROOT, add((0, 3, -3), (-2, 11, -1)))),
    "front_l": (P_FRONT_L, (-2, -11, -2), add(ROOT, add((0, 3, -3), (2, 11.25, -1)))),
    "hind_r": (P_HIND_R, (-2, -11, -2), add(ROOT, add((0, 3, 7), (-2, 11.25, 0)))),
    "hind_l": (P_HIND_L, (-2, -11, -2), add(ROOT, add((0, 3, 7), (2, 11.25, 0)))),
}
NECK = ((80, 43, 4, 8, 4), (-2, -1, -2), 0.1745)  # child of head, offset (0,-2.9,-0.75), xRot

SHADE = {"DOWN": 1.0, "UP": 0.5, "NORTH": 0.85, "SOUTH": 0.7, "WEST": 0.75, "EAST": 0.75}
PONY_COLOR = (238, 196, 226, 255)

CENTER = (0.0, 11.0, 0.0)
def project(p, yaw, pitch, scale, cx, cy):
    """Like Minecraft's entity renderer: model -> world is scale(-1, -1, 1). Then a normal
    right-handed camera looking down -z (larger z = nearer). yaw turns the pony, pitch tilts
    the camera down (positive = looking from above)."""
    x, y, z = -(p[0] - CENTER[0]), -(p[1] - CENTER[1]), p[2] - CENTER[2]
    cyw, syw = math.cos(yaw), math.sin(yaw)
    x, z = x * cyw + z * syw, -x * syw + z * cyw
    cp, sp = math.cos(pitch), math.sin(pitch)
    y, z = y * cp - z * sp, y * sp + z * cp
    return (cx + x * scale, cy - y * scale, z)

def texel_quads(polys, tex, offset, rotate_x=None):
    """Split each face into one quad per texel: (corners_3d, rgba, face)."""
    out = []
    px = tex.load() if tex else None
    for face, verts, (u1, v1, u2, v2) in polys:
        if rotate_x:
            pivot, ang = rotate_x
            c, s = math.cos(ang), math.sin(ang)
            verts = [(x, y * c - z * s, y * s + z * c) for x, y, z in verts]
        verts = [add(vv, offset) for vv in verts]
        # vertex order: v0=(u2,v1) v1=(u1,v1) v2=(u1,v2) v3=(u2,v2)
        P0, P1, P2, P3 = verts
        def at(s, t):  # s: 0 at u1 -> 1 at u2 ; t: 0 at v1 -> 1 at v2
            top = [P1[i] + (P0[i] - P1[i]) * s for i in range(3)]
            bot = [P2[i] + (P3[i] - P2[i]) * s for i in range(3)]
            return tuple(top[i] + (bot[i] - top[i]) * t for i in range(3))
        nu, nv = int(round(abs(u2 - u1))), int(round(abs(v2 - v1)))
        for j in range(nv):
            for i in range(nu):
                tu = min(u1, u2) + i
                tv = min(v1, v2) + j
                if tex is None:
                    col = PONY_COLOR
                else:
                    col = px[int(tu), int(tv)]
                    if col[3] < 10:
                        continue
                s0 = (tu - u1) / (u2 - u1); s1 = (tu + 1 - u1) / (u2 - u1)
                t0 = (tv - v1) / (v2 - v1); t1 = (tv + 1 - v1) / (v2 - v1)
                out.append(([at(s0, t0), at(s1, t0), at(s1, t1), at(s0, t1)], col, face))
    return out

def render(outer, inner, yaw, pitch, size=(420, 360), scale=9, grow_out=0.75, grow_in=0.4):
    quads = []
    for name, (box, org, pos) in PARTS.items():
        quads += texel_quads(cube_polys(*box, org, 0.0), None, pos)
        quads += texel_quads(cube_polys(*box, org, grow_in), inner, pos)
        quads += texel_quads(cube_polys(*box, org, grow_out), outer, pos)
    head_pos = PARTS["head"][2]
    nbox, norg, nrot = NECK
    quads += texel_quads(cube_polys(*nbox, norg, 0.0), None, add(head_pos, (0, -2.9, -0.75)), (None, nrot))
    img = Image.new("RGBA", size, (34, 36, 44, 255))
    draw = ImageDraw.Draw(img)
    cx, cy = size[0] / 2, size[1] / 2
    proj = []
    for corners, col, face in quads:
        pts = [project(p, yaw, pitch, scale, cx, cy + 6 * scale * 0) for p in corners]
        depth = sum(p[2] for p in pts) / 4
        proj.append((depth, [(p[0], p[1] + 0) for p in pts], col, face))
    # far first: after the projection +z points away from the camera
    proj.sort(key=lambda q: q[0])  # far (small z) first
    for depth, pts, col, face in proj:
        k = SHADE[face]
        c = (int(col[0] * k), int(col[1] * k), int(col[2] * k), 255)
        draw.polygon(pts, fill=c)
    return img

def sheet_preview(outer, inner):
    """Converted textures over a faint copy of the pony texture, 3x."""
    faint = PONY_BASE.copy()
    faint.putalpha(faint.getchannel("A").point(lambda a: a // 4))
    out = []
    for tex in (outer, inner):
        bg = Image.new("RGBA", (128, 128), (34, 36, 44, 255))
        bg.alpha_composite(faint)
        bg.alpha_composite(tex)
        out.append(bg.resize((384, 384), Image.NEAREST))
    return out

if __name__ == "__main__":
    font = ImageFont.load_default()
    rows = []
    titles = {"stretch": "A. Turn + stretch", "9slice": "B. Turn + keep edges (9-slice)",
              "split": "C. Split chest/hips + keep edges",
              "wrap": "D. Wrap only the filled faces + keep edges, leggings belt as a band"}
    for approach in ("stretch", "9slice", "split", "wrap"):
        outer, inner = convert(approach)
        outer.save(f"{OUT}/{approach}_outer_layer1.png")
        inner.save(f"{OUT}/{approach}_inner_layer2.png")
        views = [render(outer, inner, math.radians(a), math.radians(p))
                 for a, p in ((215, 25), (270, 10), (35, 25), (180, 70))]
        sheets = sheet_preview(outer, inner)
        W = sum(v.width for v in views)
        row = Image.new("RGBA", (W, 360 + 30), (24, 25, 31, 255))
        d = ImageDraw.Draw(row)
        d.text((10, 8), titles[approach], fill=(255, 255, 255, 255), font=font)
        x = 0
        for v in views:
            row.alpha_composite(v, (x, 30)); x += v.width
        rows.append(row)
        sh = Image.new("RGBA", (384 * 2 + 30, 384 + 30), (24, 25, 31, 255))
        ImageDraw.Draw(sh).text((10, 8), titles[approach] + "  -  outer (layer_1)  |  inner (layer_2)",
                                fill=(255, 255, 255, 255), font=font)
        sh.alpha_composite(sheets[0], (0, 30)); sh.alpha_composite(sheets[1], (384 + 30, 30))
        sh.save(f"{OUT}/{approach}_texture_sheets.png")
    full = Image.new("RGBA", (rows[0].width, sum(r.height for r in rows)), (24, 25, 31, 255))
    y = 0
    for r in rows:
        full.alpha_composite(r, (0, y)); y += r.height
    full.save(f"{OUT}/compare_3d.png")
    print("ok")
