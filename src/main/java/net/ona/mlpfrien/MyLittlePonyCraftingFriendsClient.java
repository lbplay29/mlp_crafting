package net.ona.mlpfrien;

import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.ona.mlpfrien.ponyvisuals.enderman.EnderManPonyModel;
import net.ona.mlpfrien.ponyvisuals.generic.GenericPonyModel;
import net.ona.mlpfrien.ponyvisuals.generic.PonyArmorModel;
import net.ona.mlpfrien.ponyvisuals.player.PlayerPonyModel;
import net.ona.mlpfrien.ponyvisuals.skeleton.SkeletonPonyModel;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = MyLittlePonyCraftingFriends.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = MyLittlePonyCraftingFriends.MODID, value = Dist.CLIENT)
public class MyLittlePonyCraftingFriendsClient {
    public MyLittlePonyCraftingFriendsClient(ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
        // Some client setup code
        MyLittlePonyCraftingFriends.LOGGER.info("HELLO FROM CLIENT SETUP");
        MyLittlePonyCraftingFriends.LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
    }

    @SubscribeEvent
    public static void registeringLayers(EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(GenericPonyModel.LAYER_LOCATION, GenericPonyModel::createBodyLayer);
        event.registerLayerDefinition(SkeletonPonyModel.LAYER_LOCATION, SkeletonPonyModel::createBodyLayer);
        event.registerLayerDefinition(EnderManPonyModel.LAYER_LOCATION, EnderManPonyModel::createBodyLayer);
        event.registerLayerDefinition(PonyArmorModel.INNER_LAYER, PonyArmorModel::createInnerLayer);
        event.registerLayerDefinition(PonyArmorModel.OUTER_LAYER, PonyArmorModel::createOuterLayer);
    }
}
