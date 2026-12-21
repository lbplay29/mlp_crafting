package net.ona.mlpfrien.data.skill;

import net.minecraft.resources.ResourceLocation;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static net.ona.mlpfrien.util.BasicUtilities.id;

public class SkillNodes {
    private static final Map<ResourceLocation, SkillNode> SKILL_NODES = new LinkedHashMap<>();
    public record SkillNode(ResourceLocation id, ResourceLocation skill, List<ResourceLocation> parents, List<ResourceLocation> locks, int x, int y, int cost) {}
    private static ResourceLocation replacing() {return id("cutie_mark/building/replacing");}
    private static ResourceLocation high_speed() {return id("cutie_mark/exploring/high_speed");}
    private static ResourceLocation extra_fortune() {return id("cutie_mark/mining/extra_fortune");}

    public static final SkillNode ROOT_CM_M = registerNode(new SkillNode(id("cutie_mark/mining/root"),
            PonySkills.ROOT_CM.id(), List.of(), List.of(), 0, 0, 0));
    public static final SkillNode ROOT_CM_B = registerNode(new SkillNode(id("cutie_mark/building/root"),
            PonySkills.ROOT_CM.id(), List.of(), List.of(), 0, 0, 0));
    public static final SkillNode ROOT_CM_E = registerNode(new SkillNode(id("cutie_mark/exploring/root"),
            PonySkills.ROOT_CM.id(), List.of(), List.of(), 0, 0, 0));

    public static final SkillNode HIGH_RANGE = registerNode(new SkillNode(id("cutie_mark/building/high_range"),
            PonySkills.HIGH_RANGE.id(), List.of(ROOT_CM_B.id()), List.of(), 0, 50, 2));
    public static final SkillNode EXTRA_BREAKING = registerNode(new SkillNode(id("cutie_mark/building/extra_breaking"),
            PonySkills.EXTRA_BREAKING.id(), List.of(HIGH_RANGE.id()), List.of(replacing()), 50, 100, 4));
    public static final SkillNode REPLACING = registerNode(new SkillNode(replacing(),
            PonySkills.REPLACING.id(), List.of(HIGH_RANGE.id()), List.of(EXTRA_BREAKING.id()), -50, 100, 4));

    public static final SkillNode FALL_RESIST = registerNode(new SkillNode(id("cutie_mark/exploring/fall_resist"),
            PonySkills.FALL_RESIST.id(), List.of(ROOT_CM_E.id()), List.of(), 0, 50, 2));
    public static final SkillNode HIGH_JUMP = registerNode(new SkillNode(id("cutie_mark/exploring/high_jump"),
            PonySkills.HIGH_JUMP.id(), List.of(FALL_RESIST.id()), List.of(high_speed()), 50, 100, 4));
    public static final SkillNode HIGH_SPEED = registerNode(new SkillNode(high_speed(),
            PonySkills.HIGH_SPEED.id(), List.of(FALL_RESIST.id()), List.of(HIGH_JUMP.id()), -50, 100, 4));

    public static final SkillNode FAST_MINING = registerNode(new SkillNode(id("cutie_mark/mining/fast_mining"),
            PonySkills.FAST_MINING.id(), List.of(ROOT_CM_M.id()), List.of(), 0, 50, 2));
    public static final SkillNode HIGH_VISION = registerNode(new SkillNode(id("cutie_mark/mining/high_vision"),
            PonySkills.HIGH_VISION.id(), List.of(FAST_MINING.id()), List.of(extra_fortune()), 50, 100, 4));
    public static final SkillNode EXTRA_FORTUNE = registerNode(new SkillNode(extra_fortune(),
            PonySkills.EXTRA_FORTUNE.id(), List.of(FAST_MINING.id()), List.of(HIGH_VISION.id()), -50, 100, 4));


    public static final SkillNode ROOT_PEGASUS = registerNode(new SkillNode(id("pegasus/root"),
            PonySkills.ROOT_PEGASUS.id(), List.of(), List.of(), 0, 0, 0));
    public static final SkillNode FLIGHT_DAMAGE = registerNode(new SkillNode(id("pegasus/flight_damage"),
            PonySkills.FLIGHT_DAMAGE.id(), List.of(ROOT_PEGASUS.id()), List.of(), 0, 50, 2));
    public static final SkillNode STRONG_WINGS = registerNode(new SkillNode(id("pegasus/flight_speed"),
            PonySkills.STRONG_WINGS.id(), List.of(FLIGHT_DAMAGE.id()), List.of(), 50, 100, 2));
    public static final SkillNode CONTROL_WINGS = registerNode(new SkillNode(id("pegasus/flight_control"),
            PonySkills.CONTROL_WINGS.id(), List.of(STRONG_WINGS.id()), List.of(), 50, 150, 4));
    public static final SkillNode AIR_DASH = registerNode(new SkillNode(id("pegasus/air_dash"),
            PonySkills.AIR_DASH.id(), List.of(FLIGHT_DAMAGE.id()), List.of(), -50, 100, 4));

    public static final SkillNode ROOT_UNICORN = registerNode(new SkillNode(id("unicorn/root"),
            PonySkills.ROOT_UNICORN.id(), List.of(), List.of(), 0, 0, 0));
    public static final SkillNode HIGH_MANA = registerNode(new SkillNode(id("unicorn/high_mana"),
            PonySkills.HIGH_MANA.id(), List.of(ROOT_UNICORN.id()), List.of(), 0, 50, 2));
    public static final SkillNode HIGH_HEALTH = registerNode(new SkillNode(id("unicorn/high_health"),
            PonySkills.HIGH_HEALTH.id(), List.of(HIGH_MANA.id()), List.of(), -50, 100, 2));
    public static final SkillNode MANA_REGEN = registerNode(new SkillNode(id("unicorn/mana_regen"),
            PonySkills.MANA_REGEN.id(), List.of(HIGH_MANA.id()), List.of(), 50, 100, 4));
    public static final SkillNode SPELL_SLOT = registerNode(new SkillNode(id("unicorn/spell_slot"),
            PonySkills.SPELL_SLOT.id(), List.of(HIGH_HEALTH.id()), List.of(), -50, 150, 4));

    public static final SkillNode ROOT_EARTH = registerNode(new SkillNode(id("earth/root"),
            PonySkills.ROOT_EARTH.id(), List.of(), List.of(), 0, 0, 0));
    public static final SkillNode PLANT_RANGE = registerNode(new SkillNode(id("earth/plant_range"),
            PonySkills.PLANT_RANGE.id(), List.of(ROOT_EARTH.id()), List.of(), 0, 50, 2));
    public static final SkillNode HIGH_ARMOR = registerNode(new SkillNode(id("earth/high_armor"),
            PonySkills.HIGH_ARMOR.id(), List.of(PLANT_RANGE.id()), List.of(), -50, 100, 4));
    public static final SkillNode CROP_FORTUNE = registerNode(new SkillNode(id("earth/crop_fortune"),
            PonySkills.CROP_FORTUNE.id(), List.of(PLANT_RANGE.id()), List.of(), 50, 100, 2));
    public static final SkillNode HIGH_DAMAGE = registerNode(new SkillNode(id("earth/high_damage"),
            PonySkills.HIGH_DAMAGE.id(), List.of(HIGH_ARMOR.id()), List.of(), -50, 150, 4));

    private static SkillNode registerNode(SkillNode skill) {
        SKILL_NODES.put(skill.id(), skill);
        return skill;
    }

    public static SkillNode get(ResourceLocation id) {
        return SKILL_NODES.get(id);
    }
    public static List<SkillNode> unicornDataMods = List.of(HIGH_MANA,SPELL_SLOT);
    public static Collection<SkillNode> getAll() {
        return SKILL_NODES.values();
    }
}
