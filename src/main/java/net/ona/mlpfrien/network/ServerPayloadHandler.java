package net.ona.mlpfrien.network;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.ona.mlpfrien.data.*;
import net.ona.mlpfrien.data.skill.*;
import net.ona.mlpfrien.gui.SkillTreeGUI;
import net.ona.mlpfrien.magic.SpellCaster;
import net.ona.mlpfrien.magic.UnicornSpell;
import net.ona.mlpfrien.util.PonyAttributeManager;

import java.util.*;

public class ServerPayloadHandler {
    public static void handlePonyData(PonyDataPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        PonyData newData = payload.data();
        PonyAttributeManager.applyModifiers(newData,player);
        player.setData(PonyAttachments.PONY_DATA, newData);
    }

    public static void handleAppearanceData(AppearanceDataPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        AppearanceData newData = payload.data();
        player.setData(PonyAttachments.APPEARANCE_DATA, newData);
        player.refreshDimensions();
    }

    public static void handleAirDash(PegasusDashPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        if (!player.getData(PonyAttachments.PONY_DATA).race().canFly()||player.onGround()||player.isPassenger()) {
            return;
        }
        if (player.getData(PonyAttachments.LEVEL_DATA).skills().contains(PonySkills.AIR_DASH.id())) {
            player.setDeltaMovement(player.getDeltaMovement().x + (1 * (player.getLookAngle().x)), player.getDeltaMovement().y + (1 * (player.getLookAngle().y)), player.getDeltaMovement().z + (1 * (player.getLookAngle().z)));
            player.hurtMarked = true;
        } else {
            player.setDeltaMovement(player.getDeltaMovement().x, player.getDeltaMovement().y + 1, player.getDeltaMovement().z);
        }
        if (!player.isFallFlying()) player.startFallFlying();
    }

    public static void handleSpellCasting(SpellCastPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        if (!player.getData(PonyAttachments.PONY_DATA).race().canUseMagic()) {
            return;
        }
        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);
        Optional<UnicornSpell> spell = data.equippedSpells().get(payload.slot());
        if (spell.isEmpty()) {
            player.displayClientMessage(Component.literal("No spell equipped in slot "+(payload.slot()+1)), true);
            return;
        }
        if (data.mana()>=spell.get().cost() || player.isCreative()) {
            SpellCaster.castSpell(player, spell.get());
        } else {
            player.displayClientMessage(Component.literal("Not enough mana!"), true);
            //Missing "+ Math.round(spell.get().cost()-data.mana())).withColor(0xFF0000)
        }
    }

    public static void handleCreateSpell(CreateSpellPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}

        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);
        List<UnicornSpell> spells = new ArrayList<>(data.spells());
        spells.add(payload.spell());

        player.setData(PonyAttachments.UNICORN_DATA, new UnicornData(List.copyOf(spells), data.equippedSpells(), data.spellSlots(), data.mana(), data.max_mana(), data.level(), data.isCasting()));
    }

    public static void handleReplaceSpell(ReplaceSpellPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);

        if (payload.spellIndex() < 0 || payload.spellIndex() >= data.spells().size()) {
            return;
        }

        List<UnicornSpell> spells = new ArrayList<>(data.spells());
        UnicornSpell oldSpell = spells.get(payload.spellIndex());
        spells.set(payload.spellIndex(), payload.spell());

        List<Optional<UnicornSpell>> equipped = new ArrayList<>(data.equippedSpells());

        for (int i = 0; i < equipped.size(); i++) {
            if (equipped.get(i).filter(oldSpell::equals).isPresent()) {
                equipped.set(i, Optional.of(payload.spell()));
            }
        }
        player.setData(PonyAttachments.UNICORN_DATA,
                new UnicornData(List.copyOf(spells), List.copyOf(equipped), data.spellSlots(), data.mana(), data.max_mana(), data.level(), data.isCasting()));
    }
    public static void handleRemoveSpell(RemoveSpellPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);

        if (payload.spellIndex() < 0
                || payload.spellIndex() >= data.spells().size()) {
            return;
        }

        List<UnicornSpell> spells = new ArrayList<>(data.spells());
        UnicornSpell removedSpell = spells.remove(payload.spellIndex());
        List<Optional<UnicornSpell>> equipped = new ArrayList<>(data.equippedSpells());

        for (int i = 0; i < equipped.size(); i++) {
            Optional<UnicornSpell> equippedSpell = equipped.get(i);
            if (equippedSpell.isPresent() && equippedSpell.get().equals(removedSpell)) {
                equipped.set(i, Optional.empty());
            }
        }

        player.setData(PonyAttachments.UNICORN_DATA,
                new UnicornData(List.copyOf(spells), List.copyOf(equipped), data.spellSlots(), data.mana(), data.max_mana(), data.level(), data.isCasting()));
    }
    public static void handleEquipSpell(EquipSpellPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);

        if (payload.spellIndex() < 0 || payload.spellIndex() >= data.spells().size()) {
            return;
        }
        if (payload.slot() < 0 || payload.slot() >= data.spellSlots()) {
            return;
        }

        UnicornSpell spell = data.spells().get(payload.spellIndex());
        List<Optional<UnicornSpell>> equipped = new ArrayList<>(data.equippedSpells());
        equipped.set(payload.slot(), Optional.of(spell));

        player.setData(PonyAttachments.UNICORN_DATA, new UnicornData(data.spells(), List.copyOf(equipped), data.spellSlots(), data.mana(), data.max_mana(), data.level(), data.isCasting()));
    }

    public static void handleUnlockSkill(UnlockSkillPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}
        SkillNodes.SkillNode node = SkillNodes.get(payload.node());
        SkillTrees.SkillTree tree = SkillTrees.getTreeForNode(node.id());

        PonyData pony = player.getData(PonyAttachments.PONY_DATA);

        LevelData data = player.getData(PonyAttachments.LEVEL_DATA);
        if (tree == null || !tree.isAvailable(pony) || SkillManager.getState(node, data) != SkillTreeGUI.SkillNodeState.AVAILABLE) {
            return;
        }
        Set<ResourceLocation> unlocked = new HashSet<>(data.skills());
        unlocked.add(node.skill());
        player.setData(PonyAttachments.LEVEL_DATA, new LevelData(Set.copyOf(unlocked), data.skillPoints() - node.cost(),data.skillXp()));

        if (SkillNodes.unicornDataMods.contains(node)) {
            UnicornData uniData = player.getData(PonyAttachments.UNICORN_DATA);
            if (node.equals(SkillNodes.HIGH_MANA)) {
                player.setData(PonyAttachments.UNICORN_DATA, new UnicornData(uniData.spells(),uniData.equippedSpells(),uniData.spellSlots(),uniData.mana(),
                        uniData.max_mana()+20,uniData.level(),uniData.isCasting()));
            } else if (node.equals(SkillNodes.SPELL_SLOT)) {
                player.setData(PonyAttachments.UNICORN_DATA, new UnicornData(uniData.spells(),uniData.equippedSpells(),uniData.spellSlots()+1,uniData.mana(),
                        uniData.max_mana(),uniData.level(),uniData.isCasting()));
            }
        }
        PonyAttributeManager.applyModifiers(pony,player);
    }

    public static void handleToggle(ToggleReplacingPayload payload,IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) {return;}

        SkillStateData data = player.getData(PonyAttachments.SKILL_STATE_DATA);
        Set<ResourceLocation> active = new HashSet<>(data.activeModes());
        for (PonySkills.PonySkill skill : PonySkills.toggles()) {
            if (SkillManager.hasSkill(player, skill.id())) {
                if (!active.remove(skill.id())) {
                    active.add(skill.id());
                }
                boolean activated = player.getData(PonyAttachments.SKILL_STATE_DATA).isActive(skill);
                Component state = Component.literal(!activated ? "On" : "Off").withColor(!activated ? 0x00FF00 : 0xFF0000);
                player.displayClientMessage(Component.literal(Component.translatable("skill.mlpfrien." + skill.id().getPath()).getString()+": ").append(state),true);
            }
        }
        PonyAttributeManager.applyModifiers(player.getData(PonyAttachments.PONY_DATA),player);

        player.setData(PonyAttachments.SKILL_STATE_DATA, new SkillStateData(Set.copyOf(active),data.isKicking()));
    }

    public static void handleKickHurt(KickingHurtPayload payload, IPayloadContext context) {
        if (!(context.player() instanceof ServerPlayer player)) return;
        SkillStateData data = player.getData(PonyAttachments.SKILL_STATE_DATA);
        Level level = context.player().level();

        if (payload.amount() == 0) {
            player.setData(PonyAttachments.SKILL_STATE_DATA, new SkillStateData(data.activeModes(),false));
        } else {
            player.setData(PonyAttachments.SKILL_STATE_DATA, new SkillStateData(data.activeModes(),true));
            Entity target = player.serverLevel().getEntity(payload.entity());
            target.hurt(target.damageSources().playerAttack(context.player()), payload.amount());
            level.playSound(player,player.blockPosition(), SoundEvents.WITHER_DEATH, SoundSource.MASTER,1,1);
        }
    }
}
