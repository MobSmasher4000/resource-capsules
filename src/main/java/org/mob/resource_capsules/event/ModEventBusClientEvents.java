package org.mob.resource_capsules.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.mob.resource_capsules.ResourceCapsules;
import org.mob.resource_capsules.block.entity.ModBlockEntities;
import org.mob.resource_capsules.block.entity.renderer.*;
import org.mob.resource_capsules.screen.ModMenuTypes;
import org.mob.resource_capsules.screen.screen.*;

@EventBusSubscriber(modid = ResourceCapsules.MOD_ID, value = Dist.CLIENT)
public class ModEventBusClientEvents {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
    }

    @SubscribeEvent
    public static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event) {
    }

    @SubscribeEvent
    public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(ModBlockEntities.RESOURCE_GEN_MULTIBLOCK_BE.get(), ResourceGenMultiblockPreviewRenderer::new);
        event.registerBlockEntityRenderer(ModBlockEntities.FLUID_GEN_MULTIBLOCK_BE.get(), FluidGenMultiblockPreviewRenderer::new);
    }

    @SubscribeEvent
    public static void registerScreens(RegisterMenuScreensEvent event){
        event.register(ModMenuTypes.RESOURCE_GEN_TIER_1_MENU.get(), ResourceGenTier1Screen::new);
        event.register(ModMenuTypes.RESOURCE_GEN_TIER_2_MENU.get(), ResourceGenTier2Screen::new);
        event.register(ModMenuTypes.RESOURCE_GEN_TIER_3_MENU.get(), ResourceGenTier3Screen::new);
        event.register(ModMenuTypes.RESOURCE_GEN_MULTIBLOCK_MENU.get(), ResourceGenMultiblockScreen::new);
        event.register(ModMenuTypes.TIER_9001_MENU.get(), Tier9001Screen::new);
        event.register(ModMenuTypes.DIMENSIONAL_RESOURCE_GEN_MENU.get(), DimensionalResourceGenScreen::new);
        event.register(ModMenuTypes.ENCAPSULATING_TRANSMUTATOR_MENU.get(), EncapsulatingTransmutatorScreen::new);
        event.register(ModMenuTypes.CATALYTIC_CONVERTER_MENU.get(), CatalyticConverterScreen::new);
        event.register(ModMenuTypes.BIO_RESOURCE_GEN_MENU.get(), BioResourceGenScreen::new);
        event.register(ModMenuTypes.FLUID_GEN_MENU.get(), FluidGenScreen::new);
        event.register(ModMenuTypes.ITEM_OUTPUT_HATCH_MENU.get(), ItemOutputHatchScreen::new);
        event.register(ModMenuTypes.FLUID_OUTPUT_HATCH_MENU.get(), FluidOutputHatchScreen::new);
        event.register(ModMenuTypes.FLUID_GEN_MULTIBLOCK_MENU.get(), FluidGenMultiblockScreen::new);
    }
}
