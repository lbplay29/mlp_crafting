package net.ona.mlpfrien.events;

import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.stats.Stats;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.npc.Villager;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BonemealableBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import net.neoforged.neoforge.event.entity.EntityEvent;
import net.neoforged.neoforge.event.entity.living.FinalizeSpawnEvent;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;
import net.neoforged.neoforge.event.entity.living.LivingEntityUseItemEvent;
import net.neoforged.neoforge.event.entity.living.MobSpawnEvent;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.entity.player.PlayerXpEvent;
import net.neoforged.neoforge.event.entity.player.UseItemOnBlockEvent;
import net.neoforged.neoforge.event.level.BlockDropsEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.event.level.block.CropGrowEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.neoforge.network.PacketDistributor;
import net.ona.mlpfrien.MyLittlePonyCraftingFriends;
import net.ona.mlpfrien.data.*;
import net.ona.mlpfrien.data.skill.*;
import net.ona.mlpfrien.init.PonyTags;
import net.ona.mlpfrien.init.PonyTriggers;
import net.ona.mlpfrien.magic.DelayedSpellManager;
import net.ona.mlpfrien.magic.SpellCaster;
import net.ona.mlpfrien.network.ChangeScreenPayload;
import net.ona.mlpfrien.ponyvisuals.enderman.EnderManPonyModel;
import net.ona.mlpfrien.ponyvisuals.enderman.EnderManPonyRenderer;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;
import net.ona.mlpfrien.ponyvisuals.generic.render.GenericPonyRenderer;
import net.ona.mlpfrien.ponyvisuals.skeleton.SkeletonPonyModel;
import net.ona.mlpfrien.ponyvisuals.skeleton.SkeletonPonyRenderer;
import net.ona.mlpfrien.util.BasicUtilities;
import net.ona.mlpfrien.util.PonyAttributeManager;
import net.ona.mlpfrien.util.ReplacingPlaceContext;

import java.util.*;

@EventBusSubscriber(modid = MyLittlePonyCraftingFriends.MODID)
public class PonyEvents {
    public static final Map<UUID, Integer> castingTime = new HashMap<>();
    private static final Map<UUID, Float> lastMana = new HashMap<>();

    @SubscribeEvent
    public static void playerTick(PlayerTickEvent.Post event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {return;}
        SkillStateData skillState = player.getData(PonyAttachments.SKILL_STATE_DATA);
        int distance = player.getStats().getValue(Stats.CUSTOM.get(Stats.SPRINT_ONE_CM));
        PonyData data = player.getData(PonyAttachments.PONY_DATA);
        UnicornData unicornData = player.getData(PonyAttachments.UNICORN_DATA);
        if (data.cutieMark()== PonyData.CUTIE_MARKS.EXPLORING) {
            if (distance>=100000) {
                if (!data.discoveredCM()) {
                    discoverMark(data, (ServerPlayer) event.getEntity());
                }
            }
        }
        if (unicornData.mana()<unicornData.max_mana()) {
            SpellCaster.useMana(player, player.getData(PonyAttachments.LEVEL_DATA).skills().contains(SkillNodes.MANA_REGEN.skill()) ? -0.25f : -0.1f);
        }
        if (SkillManager.hasSkill(player,PonySkills.HIGH_VISION.id())) {
            if (skillState.isActive(PonySkills.HIGH_VISION)) {
                player.addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION,300,0,false,false));
            } else {
                player.removeEffect(MobEffects.NIGHT_VISION);
            }
        }
        UUID id = player.getUUID();
        int timer = castingTime.getOrDefault(id, 0);
        if (unicornData.isCasting() && timer <= 0) {
            float cost = lastMana.getOrDefault(id, unicornData.mana());
            timer = 20 + (Math.round(cost)*2);
        }

        if (timer > 0) {
            timer--;
            if (timer == 0) {
                UnicornData currentData = player.getData(PonyAttachments.UNICORN_DATA);
                player.setData(PonyAttachments.UNICORN_DATA, new UnicornData(currentData.spells(), currentData.equippedSpells(), currentData.spellSlots(), currentData.mana(),
                        currentData.max_mana(), currentData.level(), false));
            }
        }
        lastMana.put(id,unicornData.mana());
        if (timer > 0) castingTime.put(id, timer); else castingTime.remove(id);
    }

    @SubscribeEvent
    public static void onDamage(LivingDamageEvent.Pre event) {
        if (!(event.getEntity() instanceof Player player)) return;

        if (player.getData(PonyAttachments.LEVEL_DATA).skills().contains(PonySkills.FLIGHT_DAMAGE.id())) {
            if (event.getSource().is(DamageTypes.FLY_INTO_WALL) || event.getSource().is(DamageTypes.FALL)) {
                event.setNewDamage(event.getOriginalDamage()/2);
            }
        }

    }

    @SubscribeEvent
    public static void registerCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(Commands.literal("mlp").then(Commands.literal("data")
                .then(Commands.literal("reset").executes(context -> {
                                    ServerPlayer player = context.getSource().getPlayerOrException();
                                    player.setData(PonyAttachments.PONY_DATA, PonyData.defaultData());
                                    player.setData(PonyAttachments.UNICORN_DATA, UnicornData.defaultData());
                                    player.setData(PonyAttachments.APPEARANCE_DATA, AppearanceData.defaultData());
                                    player.setData(PonyAttachments.LEVEL_DATA, LevelData.defaultData());
                                    return 1;}))));
        event.getDispatcher().register(Commands.literal("mlp").then(Commands.literal("editor").executes(context -> {
            PacketDistributor.sendToPlayer(context.getSource().getPlayerOrException(), new ChangeScreenPayload(ChangeScreenPayload.ScreenType.creator_simple));
                    return 1;})));
        event.getDispatcher().register(Commands.literal("mlp").then(Commands.literal("editor")
                .then(Commands.literal("full").executes(context -> {
                    PacketDistributor.sendToPlayer(context.getSource().getPlayerOrException(), new ChangeScreenPayload(ChangeScreenPayload.ScreenType.creator));
                    return 1;}))));

    }

    @SubscribeEvent
    public static void playerEaten(LivingEntityUseItemEvent.Finish event) {
        if (!event.getItem().has(DataComponents.FOOD) || !(event.getEntity() instanceof Player player)) {
            return;
        }
        if (player.getData(PonyAttachments.PONY_DATA).race().canUseMagic()) {
            UnicornData data = player.getData(PonyAttachments.UNICORN_DATA);
            float heal = event.getItem().getFoodProperties(player).nutrition() *2;
            player.setData(PonyAttachments.UNICORN_DATA, new UnicornData(data.spells(),data.equippedSpells(), data.spellSlots(),
                    Math.min(data.mana()+heal, data.max_mana()), data.max_mana(), data.level(), data.isCasting()));
        }
    }

    @SubscribeEvent
    public static void blockBroken(BlockEvent.BreakEvent event) {
        PonyData data = event.getPlayer().getData(PonyAttachments.PONY_DATA);
        if (data.cutieMark()== PonyData.CUTIE_MARKS.MINING) {
            if (event.getState().is(BlockTags.DIAMOND_ORES)) {
                if (!data.discoveredCM()) {
                    discoverMark(data, (ServerPlayer) event.getPlayer());
                }
            }
        }
    }

    @SubscribeEvent
    public static void blockPlaced(BlockEvent.EntityPlaceEvent event) {
        if (!(event.getEntity() instanceof Player player)) return;
        PonyData data = player.getData(PonyAttachments.PONY_DATA);
        if (data.cutieMark()== PonyData.CUTIE_MARKS.BUILDING) {
            if (event.getState().is(BlockTags.LOGS)) {
                if (!data.discoveredCM()) {
                    discoverMark(data, (ServerPlayer) player);
                }
            }
        }
    }

    @SubscribeEvent
    public static void playerExp(PlayerXpEvent.PickupXp event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {return;}
        LevelData data = player.getData(PonyAttachments.LEVEL_DATA);
        if (data.skillXp()>=100) {
            List<SkillTrees.SkillTree> availableTrees = SkillTrees.getAll().stream().filter(skillTree -> skillTree.isAvailable(player.getData(PonyAttachments.PONY_DATA))).toList();
            if (!availableTrees.isEmpty()) {
                player.setData(PonyAttachments.LEVEL_DATA,new LevelData(data.skills(), data.skillPoints()+2, 0));
                player.playNotifySound(SoundEvents.BEACON_ACTIVATE, SoundSource.MASTER, 10f, 1f);
                player.displayClientMessage(Component.literal("Level up! +2 Skill points"),true);
            }
        } else {
            player.setData(PonyAttachments.LEVEL_DATA,new LevelData(data.skills(), data.skillPoints(), data.skillXp()+event.getOrb().getValue()));
        }
    }

    @SubscribeEvent
    public static void cropGrowth(PlayerInteractEvent.RightClickBlock event) {
        if (!event.getEntity().getItemInHand(InteractionHand.MAIN_HAND).isEmpty() || !(event.getLevel() instanceof ServerLevel level)) return;

        if (Math.random()>0.5) return;

        if (level.getBlockState(event.getPos()).getBlock() instanceof BonemealableBlock block) {
            if (event.getEntity().getData(PonyAttachments.LEVEL_DATA).skills().contains(PonySkills.PLANT_RANGE.id())) {
                block.performBonemeal(level, RandomSource.create(),event.getPos(),level.getBlockState(event.getPos()));
                level.sendParticles(ParticleTypes.COMPOSTER,event.getPos().getX(),event.getPos().getY(),event.getPos().getZ(),
                        50, 0.5,0.5,0.5,0);
            }
        }
    }


    @SubscribeEvent
    public static void replacing(UseItemOnBlockEvent event) {
        if (event.getUsePhase() != UseItemOnBlockEvent.UsePhase.ITEM_AFTER_BLOCK) {return;}
        if (!(event.getPlayer() instanceof Player player)) {return;}
        if (!SkillManager.hasSkill(player, PonySkills.REPLACING.id())) {return;}

        SkillStateData skillState = player.getData(PonyAttachments.SKILL_STATE_DATA);
        if (!skillState.isActive(PonySkills.REPLACING)) {return;}

        ItemStack stack = event.getItemStack();
        if (!(stack.getItem() instanceof BlockItem blockItem)) {return;}

        BlockPos pos = event.getPos();
        BlockState oldState = event.getLevel().getBlockState(pos);

        if (oldState.getDestroySpeed(event.getLevel(), pos) < 0 || oldState.getDestroySpeed(event.getLevel(), pos) > 49 || blockItem.getBlock().defaultBlockState()==oldState) {return;}
        if (event.getLevel().getBlockEntity(pos) != null) {return;}

        if (!player.isCreative() && blockItem.getBlock().defaultBlockState()!=oldState) {
            player.addItem(event.getLevel().getBlockState(pos).getBlock().asItem().getDefaultInstance());
        }

        BlockPlaceContext context = new ReplacingPlaceContext(event.getUseOnContext());
        blockItem.place(context);

        event.cancelWithResult(ItemInteractionResult.SUCCESS);
    }

    @SubscribeEvent
    public static void extraBreakingHarvest(PlayerEvent.HarvestCheck event) {
        Player player = event.getEntity();

        if (!SkillManager.hasSkill(player, PonySkills.EXTRA_BREAKING.id())) {return;}
        if (!player.getMainHandItem().isEmpty() && !(player.getMainHandItem().getItem() instanceof BlockItem)) {return;}

        BlockState state = event.getTargetBlock();
        if (!canBreakWithStoneHands(state)) {return;}
        event.setCanHarvest(true);
    }
    @SubscribeEvent
    public static void extraBreakingSpeed(PlayerEvent.BreakSpeed event) {
        Player player = event.getEntity();

        if (!SkillManager.hasSkill(player, PonySkills.EXTRA_BREAKING.id())) {return;}
        if (!player.getMainHandItem().isEmpty() && !(player.getMainHandItem().getItem() instanceof BlockItem)) {return;}

        BlockState state = event.getState();
        if (!canBreakWithStoneHands(state)) {return;}
        event.setNewSpeed(Math.max(event.getNewSpeed(), 7));
    }

    @SubscribeEvent(priority = EventPriority.HIGH)
    public static void extraDrops(BlockDropsEvent event) {
        if (!(event.getBreaker() instanceof ServerPlayer player)) {return;}
        if (SkillManager.hasSkill(player, PonySkills.EXTRA_FORTUNE.id())) {
            ServerLevel level = event.getLevel();

            Holder.Reference<Enchantment> fortune = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.FORTUNE);

            ItemStack originalTool = event.getTool();

            ItemStack fortuneTool;

            if (!originalTool.isEmpty()) {
                fortuneTool = originalTool.copy();
            } else {
                fortuneTool = new ItemStack(() -> Items.STONE_PICKAXE);
            }

            int currentFortune = fortuneTool.getEnchantmentLevel(fortune);

            EnchantmentHelper.updateEnchantments(fortuneTool, enchantments -> enchantments.set(fortune, currentFortune + 1));
            List<ItemStack> newDrops = Block.getDrops(event.getState(), level, event.getPos(), event.getBlockEntity(), player, fortuneTool);
            event.getDrops().clear();

            for (ItemStack drop : newDrops) {
                ItemEntity entity = new ItemEntity(level, event.getPos().getX() + 0.5, event.getPos().getY() + 0.5, event.getPos().getZ() + 0.5, drop);
                event.getDrops().add(entity);
            }
        }
        if (SkillManager.hasSkill(player,PonySkills.CROP_FORTUNE.id())) {
            event.getDrops().forEach(itemEntity -> {
                if (itemEntity.getItem().is(PonyTags.CROPS)) {
                    itemEntity.getItem().setCount(itemEntity.getItem().getCount()*2);
                }
            });
        }
    }

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(EntityType.ZOMBIE,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.HUSK,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.DROWNED,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));

        event.registerEntityRenderer(EntityType.SKELETON,(context -> new SkeletonPonyRenderer(context,
                new SkeletonPonyModel(context.bakeLayer(SkeletonPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.WITHER_SKELETON,(context -> new SkeletonPonyRenderer(context,
                new SkeletonPonyModel(context.bakeLayer(SkeletonPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.BOGGED,(context -> new SkeletonPonyRenderer(context,
                new SkeletonPonyModel(context.bakeLayer(SkeletonPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.STRAY,(context -> new SkeletonPonyRenderer(context,
                new SkeletonPonyModel(context.bakeLayer(SkeletonPonyModel.LAYER_LOCATION)), 0.5f)));

        event.registerEntityRenderer(EntityType.VILLAGER,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.ZOMBIE_VILLAGER,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.WANDERING_TRADER,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.WITCH,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));

        event.registerEntityRenderer(EntityType.PILLAGER,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.EVOKER,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));
        event.registerEntityRenderer(EntityType.VINDICATOR,(context -> new GenericPonyRenderer<>(context,
                new GenericPonyModel<>(context.bakeLayer(GenericPonyModel.LAYER_LOCATION)), 0.5f)));

        event.registerEntityRenderer(EntityType.ENDERMAN,(context -> new EnderManPonyRenderer(context,
                new EnderManPonyModel<>(context.bakeLayer(EnderManPonyModel.LAYER_LOCATION)), 0.5f)));
    }

    public static final List<Class<? extends Mob>> ponifiedMobs = List.of(Zombie.class, Husk.class, Drowned.class, Skeleton.class, WitherSkeleton.class, Stray.class,
            Bogged.class, AbstractVillager.class, AbstractIllager.class, ZombieVillager.class, EnderMan.class, Witch.class);
    public static boolean isPonifiable(Mob mob) {
        for (Class<? extends Mob> type : ponifiedMobs) {
            if (type.isInstance(mob)) return true;
        }
        return false;
    }
    @SubscribeEvent
    public static void onMobSpawn(FinalizeSpawnEvent event) {
        if (isPonifiable(event.getEntity())) {
            Mob mob = event.getEntity();
            RandomSource random = RandomSource.createNewThreadLocalInstance();
            if ((mob instanceof ZombieVillager)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.BLANK, false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(random.nextInt(0,GenericPonyModel.maneStyles),
                        List.of(BasicUtilities.randomColor(new int[]{90,120,90},new int[]{60,90,60}),BasicUtilities.randomColor(new int[]{90,120,90},new int[]{60,90,60}),BasicUtilities.randomColor(new int[]{90,120,90},new int[]{60,90,60}),BasicUtilities.randomColor(new int[]{90,120,90},new int[]{60,90,60})),
                        random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        0, random.nextInt(0,2)));
            } else if ((mob instanceof Zombie) || (mob instanceof Husk) || (mob instanceof Drowned)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.BLANK,false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(0, List.of(0x00,0x00,0x00,0x00),random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        0, random.nextInt(0,2)));
            } else if ((mob instanceof Skeleton) || (mob instanceof Stray) || (mob instanceof Bogged)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.UNICORN, PonyData.CUTIE_MARKS.BLANK,false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(0, List.of(0x00,0x00,0x00,0x00),random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        0, random.nextInt(0,2)));
            } else if ((mob instanceof EnderMan)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.BLANK,false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(6, List.of(0x00,0x00,0x00,0xFFA0F0),random.nextInt(75,125)/100f, random.nextInt(100,150)/100f,
                        0, random.nextInt(0,2)));
            } else if ((mob instanceof WitherSkeleton)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.EARTH, PonyData.CUTIE_MARKS.BLANK, false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(0, List.of(),random.nextInt(75,125)/100f, random.nextInt(100,150)/100f,
                        0, random.nextInt(0,2)));
            } else if ((mob instanceof AbstractVillager)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.BLANK, false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(random.nextInt(0,GenericPonyModel.maneStyles),
                        List.of(BasicUtilities.randomColor(null,null),BasicUtilities.randomColor(null,null),BasicUtilities.randomColor(null,null),BasicUtilities.randomColor(null,null)),
                        random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        random.nextInt(0,10), random.nextInt(0,2)));
            } else if ((mob instanceof AbstractIllager)) {
                if (mob instanceof SpellcasterIllager) {
                    mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.UNICORN, PonyData.CUTIE_MARKS.EQUALS, true));
                } else {
                    mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.EQUALS, true));
                }
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(random.nextInt(0,GenericPonyModel.maneStyles),
                        List.of(BasicUtilities.randomColor(new int[]{170,170,170},new int[]{150,150,150}),BasicUtilities.randomColor(new int[]{170,170,170},new int[]{150,150,150}),BasicUtilities.randomColor(new int[]{170,170,170},new int[]{150,150,150}),BasicUtilities.randomColor(new int[]{170,170,170},new int[]{150,150,150})),
                        random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        99, random.nextInt(0,2)));
            } else if ((mob instanceof Witch)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.EQUALS, true));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(random.nextInt(0,GenericPonyModel.maneStyles),
                        List.of(BasicUtilities.randomColor(new int[]{190,190,190},new int[]{100,100,100}),BasicUtilities.randomColor(new int[]{190,190,190},new int[]{100,100,100}),BasicUtilities.randomColor(new int[]{190,190,190},new int[]{100,100,100}),BasicUtilities.randomColor(new int[]{190,190,190},new int[]{100,100,100})),
                        random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        99, random.nextInt(0,2)));
            } else if ((mob instanceof WanderingTrader)) {
                mob.setData(PonyAttachments.PONY_DATA, new PonyData(PonyData.RACES.values()[random.nextInt(0,3)], PonyData.CUTIE_MARKS.BLANK, false));
                mob.setData(PonyAttachments.APPEARANCE_DATA, new AppearanceData(random.nextInt(0,GenericPonyModel.maneStyles),
                        List.of(BasicUtilities.randomColor(null,null),BasicUtilities.randomColor(null,null),BasicUtilities.randomColor(null,null),BasicUtilities.randomColor(null,null)),
                        random.nextInt(75,125)/100f, random.nextInt(75,125)/100f,
                        random.nextInt(0,10), random.nextInt(0,2)));
            }
        }
    }

    @SubscribeEvent
    public static void onPlayerLogin(PlayerEvent.PlayerLoggedInEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) {return;}
        PonyAttributeManager.applyModifiers(player.getData(PonyAttachments.PONY_DATA),player);
        if (player.getData(PonyAttachments.PONY_DATA).cutieMark()== PonyData.CUTIE_MARKS.ERROR) {
            PacketDistributor.sendToPlayer(player, new ChangeScreenPayload(ChangeScreenPayload.ScreenType.creator));
        }
        player.refreshDimensions();
    }

    @SubscribeEvent
    public static void earthPonyCropBoost(CropGrowEvent.Pre event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {return;}
        double EARTH_PONY_GROWTH_RADIUS = 120.0;

        BlockPos cropPos = event.getPos();
        boolean earthPonyNearby = level.players().stream()
                .filter(player -> player.distanceToSqr(Vec3.atCenterOf(cropPos)) <= EARTH_PONY_GROWTH_RADIUS * EARTH_PONY_GROWTH_RADIUS)
                .anyMatch(player -> {PonyData data = player.getData(PonyAttachments.PONY_DATA);return data.race() == PonyData.RACES.EARTH;});
        if (!earthPonyNearby) {return;}

        level.sendParticles(ParticleTypes.COMPOSTER,cropPos.getX(),cropPos.getY(),cropPos.getZ(),10,0.5,0.25,0.5,0.02 );
        event.setResult(CropGrowEvent.Pre.Result.GROW);
    }

    public static void discoverMark(PonyData data, ServerPlayer player) {
        player.setData(PonyAttachments.PONY_DATA, new PonyData(data.race(),data.cutieMark(), true));
        PonyTriggers.CUTIE_MARK_TRIGGER.get().trigger(player);
    }

    private static boolean canBreakWithStoneHands(BlockState state) {
        if (state.is(BlockTags.NEEDS_IRON_TOOL) || state.is(BlockTags.NEEDS_DIAMOND_TOOL)) {
            return false;
        }
        return state.is(BlockTags.MINEABLE_WITH_PICKAXE) || state.is(BlockTags.MINEABLE_WITH_AXE) || state.is(BlockTags.MINEABLE_WITH_SHOVEL)
                || state.is(BlockTags.MINEABLE_WITH_HOE);
    }

    @SubscribeEvent
    public static void onEntitySize(EntityEvent.Size event) {
        if (!(event.getEntity() instanceof Player player)) return;
        if (!player.isAddedToLevel()) return;

        AppearanceData appearanceData = player.getData(PonyAttachments.APPEARANCE_DATA);

        EntityDimensions original = event.getNewSize();

        float width = original.width();
        float height = original.height() * appearanceData.height()-0.25f;
        float eyeHeight = original.eyeHeight() * appearanceData.height()-0.25f;

        event.setNewSize(new EntityDimensions(width, height, eyeHeight, original.attachments(), true));
    }

    @SubscribeEvent
    public static void serverTick(ServerTickEvent.Post event) {

        DelayedSpellManager.tick();
    }
}
