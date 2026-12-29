package net.ona.mlpfrien.data.skill;

import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import static net.ona.mlpfrien.util.BasicUtilities.id;

public final class PonySkills {
    private static final Map<ResourceLocation, PonySkill> SKILLS = new LinkedHashMap<>();
    public record PonySkill(ResourceLocation id, Component name, Component description, ResourceLocation icon) {}

    public static final PonySkill ROOT_CM = register(new PonySkill(id("root_cm"),
            Component.translatable("skill.mlpfrien.root_cm"),
            Component.translatable("skill.mlpfrien.root_cm.description"),
            id("skills/root_cm")));

    public static final PonySkill HIGH_RANGE = register(new PonySkill(id("high_range"),
            Component.translatable("skill.mlpfrien.high_range"),
            Component.translatable("skill.mlpfrien.high_range.description"),
            id("skills/high_range")));
    public static final PonySkill REPLACING = register(new PonySkill(id("replacing"),
            Component.translatable("skill.mlpfrien.replacing"),
            Component.translatable("skill.mlpfrien.replacing.description"),
            id("skills/replacing")));
    public static final PonySkill EXTRA_BREAKING = register(new PonySkill(id("extra_breaking"),
            Component.translatable("skill.mlpfrien.extra_breaking"),
            Component.translatable("skill.mlpfrien.extra_breaking.description"),
            id("skills/extra_breaking")));

    public static final PonySkill FALL_RESIST = register(new PonySkill(id("fall_resist"),
            Component.translatable("skill.mlpfrien.fall_resist"),
            Component.translatable("skill.mlpfrien.fall_resist.description"),
            id("skills/fall_resist")));
    public static final PonySkill HIGH_SPEED = register(new PonySkill(id("high_speed"),
            Component.translatable("skill.mlpfrien.high_speed"),
            Component.translatable("skill.mlpfrien.high_speed.description"),
            id("skills/high_speed")));
    public static final PonySkill HIGH_JUMP = register(new PonySkill(id("high_jump"),
            Component.translatable("skill.mlpfrien.high_jump"),
            Component.translatable("skill.mlpfrien.high_jump.description"),
            id("skills/high_jump")));

    public static final PonySkill FAST_MINING = register(new PonySkill(id("fast_mining"),
            Component.translatable("skill.mlpfrien.fast_mining"),
            Component.translatable("skill.mlpfrien.fast_mining.description"),
            id("skills/fast_mining")));
    public static final PonySkill EXTRA_FORTUNE = register(new PonySkill(id("extra_fortune"),
            Component.translatable("skill.mlpfrien.extra_fortune"),
            Component.translatable("skill.mlpfrien.extra_fortune.description"),
            id("skills/extra_fortune")));
    public static final PonySkill HIGH_VISION = register(new PonySkill(id("high_vision"),
            Component.translatable("skill.mlpfrien.high_vision"),
            Component.translatable("skill.mlpfrien.high_vision.description"),
            id("skills/high_vision")));


    public static final PonySkill ROOT_PEGASUS = register(new PonySkill(id("root_pegasus"),
            Component.translatable("skill.mlpfrien.root_pegasus"),
            Component.translatable("skill.mlpfrien.root_pegasus.description"),
            id("skills/root_pegasus")));
    public static final PonySkill AIR_DASH = register(new PonySkill(id("air_dash"),
            Component.translatable("skill.mlpfrien.air_dash"),
            Component.translatable("skill.mlpfrien.air_dash.description"),
            id("skills/air_dash")));
    public static final PonySkill STRONG_WINGS = register(new PonySkill(id("flight_speed"),
            Component.translatable("skill.mlpfrien.flight_speed"),
            Component.translatable("skill.mlpfrien.flight_speed.description"),
            id("skills/flight_speed")));
    public static final PonySkill FLIGHT_DAMAGE = register(new PonySkill(id("flight_damage"),
            Component.translatable("skill.mlpfrien.flight_damage"),
            Component.translatable("skill.mlpfrien.flight_damage.description"),
            id("skills/flight_damage")));
    public static final PonySkill CONTROL_WINGS = register(new PonySkill(id("flight_control"),
            Component.translatable("skill.mlpfrien.flight_control"),
            Component.translatable( "skill.mlpfrien.flight_control.description"),
            id("skills/flight_control")));

    public static final PonySkill ROOT_UNICORN = register(new PonySkill(id("root_unicorn"),
            Component.translatable("skill.mlpfrien.root_unicorn"),
            Component.translatable("skill.mlpfrien.root_unicorn.description"),
            id("skills/root_unicorn")));
    public static final PonySkill HIGH_HEALTH = register(new PonySkill(id("high_health"),
            Component.translatable("skill.mlpfrien.high_health"),
            Component.translatable("skill.mlpfrien.high_health.description"),
            id("skills/high_health")));
    public static final PonySkill HIGH_MANA = register(new PonySkill(id("high_mana"),
            Component.translatable("skill.mlpfrien.high_mana"),
            Component.translatable("skill.mlpfrien.high_mana.description"),
            id("skills/high_mana")));
    public static final PonySkill MANA_REGEN = register(new PonySkill(id("mana_regen"),
            Component.translatable("skill.mlpfrien.mana_regen"),
            Component.translatable("skill.mlpfrien.mana_regen.description"),
            id("skills/mana_regen")));
    public static final PonySkill SPELL_SLOT = register(new PonySkill(id("spell_slot"),
            Component.translatable("skill.mlpfrien.spell_slot"),
            Component.translatable( "skill.mlpfrien.spell_slot.description"),
            id("skills/spell_slot")));

    public static final PonySkill ROOT_EARTH = register(new PonySkill(id("root_earth"),
            Component.translatable("skill.mlpfrien.root_earth"),
            Component.translatable("skill.mlpfrien.root_earth.description"),
            id("skills/root_earth")));
    public static final PonySkill HIGH_ARMOR = register(new PonySkill(id("high_armor"),
            Component.translatable("skill.mlpfrien.high_armor"),
            Component.translatable("skill.mlpfrien.high_armor.description"),
            id("skills/high_armor")));
    public static final PonySkill PLANT_RANGE = register(new PonySkill(id("plant_range"),
            Component.translatable("skill.mlpfrien.plant_range"),
            Component.translatable("skill.mlpfrien.plant_range.description"),
            id("skills/plant_range")));
    public static final PonySkill CROP_FORTUNE = register(new PonySkill(id("crop_fortune"),
            Component.translatable("skill.mlpfrien.crop_fortune"),
            Component.translatable("skill.mlpfrien.crop_fortune.description"),
            id("skills/crop_fortune")));
    public static final PonySkill HIGH_DAMAGE = register(new PonySkill(id("high_damage"),
            Component.translatable("skill.mlpfrien.high_damage"),
            Component.translatable( "skill.mlpfrien.high_damage.description"),
            id("skills/high_damage")));


    private static PonySkill register(PonySkill skill) {
        SKILLS.put(skill.id(), skill);
        return skill;
    }

    public static PonySkill get(ResourceLocation id) {
        return SKILLS.get(id);
    }

    public static Collection<PonySkill> getAll() {
        return SKILLS.values();
    }
    public static List<PonySkill> toggles() { return List.of(HIGH_VISION,REPLACING);}
}
