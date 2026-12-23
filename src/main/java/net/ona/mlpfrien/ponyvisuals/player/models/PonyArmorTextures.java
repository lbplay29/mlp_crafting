package net.ona.mlpfrien.ponyvisuals.player.models;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.server.packs.resources.ResourceManagerReloadListener;
import net.minecraft.world.entity.EquipmentSlot;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

@OnlyIn(Dist.CLIENT)
@EventBusSubscriber(modid = MyLittlePonyCraftingFriends.MODID, value = Dist.CLIENT)
public final class PonyArmorTextures {
    private PonyArmorTextures() {}

    private static final int[] H_HEAD = {0, 0, 8, 8, 8};
    private static final int[] H_BODY = {16, 16, 8, 12, 4};
    private static final int[] H_ARM = {40, 16, 4, 12, 4};
    private static final int[] H_LEG = {0, 16, 4, 12, 4};

    private static final int[] P_HEAD = {0, 44, 8, 8, 8};
    private static final int[] P_BODY = {0, 0, 8, 7, 15};
    private static final int[] P_FRONT_RIGHT = {0, 60, 4, 11, 4};  // rightArm
    private static final int[] P_FRONT_LEFT = {16, 60, 4, 11, 4};  // leftArm
    private static final int[] P_HIND_RIGHT = {32, 60, 4, 11, 4};  // rightLeg
    private static final int[] P_HIND_LEFT = {48, 60, 4, 11, 4};   // leftLeg
    private static final int PONY_TEXTURE_SIZE = 128;

    private static final int SPLIT_ROW = 7;
    private static final float BELT_BAND = 5.0F / 15.0F;

    private static final ResourceLocation FAILED = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID, "pony_armor/failed");
    private static final Map<String, ResourceLocation> CACHE = new HashMap<>();
    private static final Map<ResourceLocation, RenderType> DECAL_TYPES = new HashMap<>();

    /**
     * The pony-layout version of an armor texture for this slot, or null if it can't be converted
     * (missing file, not a 2:1 humanoid armor texture, or nothing to show for this slot).
     * Call on the render thread.
     */
    @Nullable
    public static ResourceLocation get(ResourceLocation source, EquipmentSlot slot) {
        return cached(slot.getName() + "|" + source, () -> convertFile(source, slot));
    }

    /**
     * The pony-layout version of an armor trim sprite (from the armor trims atlas) for this slot.
     * Trim sprites use the same humanoid layout as armor textures, so they convert the same way.
     */
    @Nullable
    public static ResourceLocation getTrim(TextureAtlasSprite sprite, EquipmentSlot slot) {
        ResourceLocation name = sprite.contents().name();
        return cached(slot.getName() + "|trim|" + name,
                () -> convertAndUpload(sprite.contents().getOriginalImage(), "trim/" + name.getNamespace() + "/" + name.getPath(), name, slot));
    }

    /** Render type for a converted trim texture. Decal trims (e.g. the "coast" pattern overlays) need their own. */
    public static RenderType trimRenderType(ResourceLocation ponyTrimTexture, boolean decal) {
        if (!decal) return RenderType.armorCutoutNoCull(ponyTrimTexture);
        // createArmorDecalCutoutNoCull isn't cached by vanilla, so keep one per texture.
        return DECAL_TYPES.computeIfAbsent(ponyTrimTexture, RenderType::createArmorDecalCutoutNoCull);
    }

    @Nullable
    private static ResourceLocation cached(String key, Supplier<ResourceLocation> converter) {
        ResourceLocation cached = CACHE.get(key);
        if (cached == null) {
            ResourceLocation converted = converter.get();
            cached = converted != null ? converted : FAILED;
            CACHE.put(key, cached);
        }
        return cached == FAILED ? null : cached;
    }

    @SubscribeEvent
    public static void registerReloadListener(RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((ResourceManagerReloadListener) resourceManager -> clearCache());
    }

    public static void clearCache() {
        var textures = Minecraft.getInstance().getTextureManager();
        for (ResourceLocation location : CACHE.values()) {
            if (location != FAILED) textures.release(location);
        }
        CACHE.clear();
        DECAL_TYPES.clear();
    }

    @Nullable
    private static ResourceLocation convertFile(ResourceLocation source, EquipmentSlot slot) {
        Optional<Resource> resource = Minecraft.getInstance().getResourceManager().getResource(source);
        if (resource.isEmpty()) {
            MyLittlePonyCraftingFriends.LOGGER.warn("Pony armor: texture {} not found", source);
            return null;
        }
        try (InputStream in = resource.get().open(); NativeImage image = NativeImage.read(in)) {
            return convertAndUpload(image, source.getNamespace() + "/" + source.getPath(), source, slot);
        } catch (IOException e) {
            MyLittlePonyCraftingFriends.LOGGER.warn("Pony armor: couldn't read {}", source, e);
            return null;
        }
    }

    /** Converts {@code image} (not closed here) and registers the result as a texture. */
    @Nullable
    private static ResourceLocation convertAndUpload(NativeImage image, String outputPath, Object debugName, EquipmentSlot slot) {
        int w = image.getWidth();
        int h = image.getHeight();
        if (w < 64 || w % 64 != 0 || w != h * 2) {
            MyLittlePonyCraftingFriends.LOGGER.warn("Pony armor: {} is {}x{}, not a humanoid armor texture (64x32 or a multiple)", debugName, w, h);
            return null;
        }
        Img converted = convert(Img.from(image), w / 64, slot);
        if (converted.isEmpty()) return null;

        NativeImage out = new NativeImage(converted.w, converted.h, true);
        for (int y = 0; y < converted.h; y++) {
            for (int x = 0; x < converted.w; x++) {
                out.setPixelRGBA(x, y, converted.get(x, y));
            }
        }
        ResourceLocation location = ResourceLocation.fromNamespaceAndPath(MyLittlePonyCraftingFriends.MODID,
                "pony_armor/" + slot.getName() + "/" + outputPath);
        Minecraft.getInstance().getTextureManager().register(location, new DynamicTexture(out));
        return location;
    }

    private static Img convert(Img src, int scale, EquipmentSlot slot) {
        Converter c = new Converter(src, scale);
        switch (slot) {
            case HEAD -> {
                for (Direction face : Direction.values()) {
                    c.put(P_HEAD, face, c.face(H_HEAD, face, false), null);
                }
            }
            case CHEST -> {
                c.putAll(P_BODY, c.chestplateBody());
                c.putLeg(P_FRONT_RIGHT, H_ARM, false, 0, SPLIT_ROW);
                c.putLeg(P_FRONT_LEFT, H_ARM, true, 0, SPLIT_ROW);
            }
            case LEGS -> {
                Map<Direction, Img> belt = c.leggingsBelt();
                float back = BELT_BAND;
                c.put(P_BODY, Direction.SOUTH, belt.get(Direction.SOUTH), null);
                c.put(P_BODY, Direction.DOWN, belt.get(Direction.DOWN), new float[]{0, 0, 1, back});
                c.put(P_BODY, Direction.UP, belt.get(Direction.UP), new float[]{0, 0, 1, back});
                c.put(P_BODY, Direction.WEST, belt.get(Direction.WEST), new float[]{0, 0, back, 1});
                c.put(P_BODY, Direction.EAST, belt.get(Direction.EAST), new float[]{1 - back, 0, 1, 1});
                c.putLeg(P_HIND_RIGHT, H_LEG, false, 0, 12);
                c.putLeg(P_HIND_LEFT, H_LEG, true, 0, 12);
            }
            case FEET -> {
                c.putLeg(P_FRONT_RIGHT, H_LEG, false, SPLIT_ROW, 12);
                c.putLeg(P_FRONT_LEFT, H_LEG, true, SPLIT_ROW, 12);
                c.putLeg(P_HIND_RIGHT, H_LEG, false, SPLIT_ROW, 12);
                c.putLeg(P_HIND_LEFT, H_LEG, true, SPLIT_ROW, 12);
            }
            default -> {
            }
        }
        return c.out;
    }

    private static int[] faceRect(int[] box, Direction face) {
        int u = box[0], v = box[1], w = box[2], h = box[3], d = box[4];
        return switch (face) {
            case DOWN -> new int[]{u + d, v, u + d + w, v + d};
            case UP -> new int[]{u + d + w, v, u + d + 2 * w, v + d};
            case WEST -> new int[]{u, v + d, u + d, v + d + h};
            case NORTH -> new int[]{u + d, v + d, u + d + w, v + d + h};
            case EAST -> new int[]{u + d + w, v + d, u + 2 * d + w, v + d + h};
            case SOUTH -> new int[]{u + 2 * d + w, v + d, u + 2 * d + 2 * w, v + d + h};
        };
    }

    private static final class Converter {
        final Img src;
        final Img out;
        final int s;

        Converter(Img src, int scale) {
            this.src = src;
            this.s = scale;
            this.out = Img.blank(PONY_TEXTURE_SIZE * scale, PONY_TEXTURE_SIZE * scale);
        }

        Img face(int[] box, Direction face, boolean mirrored) {
            if (mirrored) {
                Direction swapped = face == Direction.WEST ? Direction.EAST : face == Direction.EAST ? Direction.WEST : face;
                return face(box, swapped, false).flipH();
            }
            int[] r = faceRect(box, face);
            return src.crop(r[0] * s, r[1] * s, r[2] * s, r[3] * s);
        }

        Img crop(Img img, int x0, int y0, int x1, int y1) {
            return img.crop(x0 * s, y0 * s, x1 * s, y1 * s);
        }

        void put(int[] box, Direction face, @Nullable Img img, float @Nullable [] sub) {
            if (img == null || img.isEmpty()) return;
            int[] r = faceRect(box, face);
            int x0 = r[0] * s, y0 = r[1] * s, x1 = r[2] * s, y1 = r[3] * s;
            if (sub != null) {
                int w = x1 - x0, h = y1 - y0;
                x1 = x0 + Math.round(sub[2] * w);
                y1 = y0 + Math.round(sub[3] * h);
                x0 = x0 + Math.round(sub[0] * w);
                y0 = y0 + Math.round(sub[1] * h);
            }
            if (x1 <= x0 || y1 <= y0) return;
            out.paste(img.resize9Slice(x1 - x0, y1 - y0, s), x0, y0);
        }

        void putAll(int[] box, Map<Direction, Img> faces) {
            faces.forEach((face, img) -> put(box, face, img, null));
        }

        void putLeg(int[] ponyBox, int[] humanBox, boolean mirrored, int fromRow, int toRow) {
            for (Direction face : Direction.values()) {
                Img img = face(humanBox, face, mirrored);
                switch (face) {
                    case DOWN -> { if (fromRow == 0) put(ponyBox, face, img, null); }   // top cap
                    case UP -> { if (toRow == 12) put(ponyBox, face, img, null); }      // sole
                    default -> put(ponyBox, face, img.crop(0, fromRow * s, img.w, toRow * s),
                            new float[]{0, fromRow / 12.0F, 1, toRow / 12.0F});
                }
            }
        }

        Map<Direction, Img> chestplateBody() {
            Img front = face(H_BODY, Direction.NORTH, false);
            Img back = face(H_BODY, Direction.SOUTH, false);
            if (front.isEmpty()) front = back.flipH();
            if (back.isEmpty()) back = front.flipH();
            Map<Direction, Img> faces = new HashMap<>();
            faces.put(Direction.NORTH, crop(front, 0, 0, 8, 8));                  // pony chest <- top of chestplate front
            faces.put(Direction.DOWN, back.flipH().flipV());                       // pony back  <- back plate
            faces.put(Direction.UP, crop(front, 0, 4, 8, 12).flipV());             // belly      <- lower front
            faces.put(Direction.WEST, face(H_BODY, Direction.WEST, false).transpose().flipV().flipH());
            faces.put(Direction.EAST, face(H_BODY, Direction.EAST, false).transpose());
            return faces;
        }

        Map<Direction, Img> leggingsBelt() {
            Img front = face(H_BODY, Direction.NORTH, false);
            Img back = face(H_BODY, Direction.SOUTH, false);
            Map<Direction, Img> faces = new HashMap<>();
            faces.put(Direction.SOUTH, crop(back.flipH(), 0, 5, 8, 12));                       // rump
            faces.put(Direction.DOWN, crop(back, 0, 7, 8, 12).flipH().flipV());               // top of the band
            faces.put(Direction.UP, crop(front, 0, 7, 8, 12).flipV());                         // under the band
            faces.put(Direction.WEST, crop(face(H_BODY, Direction.WEST, false), 0, 7, 4, 12).transpose().flipV().flipH());
            faces.put(Direction.EAST, crop(face(H_BODY, Direction.EAST, false), 0, 7, 4, 12).transpose());
            return faces;
        }
    }

    private static final class Img {
        final int w, h;
        final int[] px;

        private Img(int w, int h, int[] px) {
            this.w = w;
            this.h = h;
            this.px = px;
        }

        static Img blank(int w, int h) {
            return new Img(w, h, new int[w * h]);
        }

        static Img from(NativeImage image) {
            Img img = blank(image.getWidth(), image.getHeight());
            for (int y = 0; y < img.h; y++) {
                for (int x = 0; x < img.w; x++) {
                    img.px[y * img.w + x] = image.getPixelRGBA(x, y);
                }
            }
            return img;
        }

        int get(int x, int y) {
            return px[y * w + x];
        }

        boolean isEmpty() {
            for (int p : px) {
                if ((p >>> 24) != 0) return false;
            }
            return true;
        }

        Img crop(int x0, int y0, int x1, int y1) {
            Img out = blank(x1 - x0, y1 - y0);
            for (int y = 0; y < out.h; y++) {
                System.arraycopy(px, (y0 + y) * w + x0, out.px, y * out.w, out.w);
            }
            return out;
        }

        Img flipH() {
            Img out = blank(w, h);
            for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) out.px[y * w + x] = get(w - 1 - x, y);
            return out;
        }

        Img flipV() {
            Img out = blank(w, h);
            for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) out.px[y * w + x] = get(x, h - 1 - y);
            return out;
        }

        Img transpose() {
            Img out = blank(h, w);
            for (int y = 0; y < h; y++) for (int x = 0; x < w; x++) out.px[x * out.w + y] = get(x, y);
            return out;
        }

        Img resize9Slice(int newW, int newH, int border) {
            if (newW == w && newH == h) return this;
            int[] xs = axisMap(w, newW, border);
            int[] ys = axisMap(h, newH, border);
            Img out = blank(newW, newH);
            for (int y = 0; y < newH; y++) for (int x = 0; x < newW; x++) out.px[y * newW + x] = get(xs[x], ys[y]);
            return out;
        }

        private static int[] axisMap(int src, int dst, int border) {
            int[] map = new int[dst];
            if (src == dst) {
                for (int i = 0; i < dst; i++) map[i] = i;
            } else if (dst <= 2 * border || src <= 2 * border) {
                for (int i = 0; i < dst; i++) map[i] = Math.min(src - 1, (int) ((long) i * src / dst));
            } else {
                int midSrc = src - 2 * border, midDst = dst - 2 * border;
                for (int i = 0; i < border; i++) {
                    map[i] = i;
                    map[dst - border + i] = src - border + i;
                }
                for (int i = 0; i < midDst; i++) {
                    map[border + i] = border + Math.min(midSrc - 1, (int) ((i + 0.5) * midSrc / midDst));
                }
            }
            return map;
        }

        void paste(Img img, int x0, int y0) {
            for (int y = 0; y < img.h; y++) {
                for (int x = 0; x < img.w; x++) {
                    int p = img.get(x, y);
                    if ((p >>> 24) != 0) px[(y0 + y) * w + (x0 + x)] = p;
                }
            }
        }
    }
}
