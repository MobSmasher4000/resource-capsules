package org.mob.resource_capsules.event;

import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import org.mob.resource_capsules.block.entity.ModBlockEntities;

public class ModCapabilitiesEvents {

    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {

        // Fluid Output Hatch
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.FLUID_OUTPUT_HATCH_BE.get(),
                (be,side) ->be.getFluidHandler());

        // Item Output Hatch
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.ITEM_OUTPUT_HATCH_BE.get(),
                (be,side) ->be.getItemHandler());

        // Resource gen tier 1
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.RESOURCE_GEN_TIER_1_BE.get(),
                (be,side)->be.getItemHandler(side));

        // Resource gen tier 2
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.RESOURCE_GEN_TIER_2_BE.get(),
                (be,side)->be.getItemHandler(side));

        // Resource gen tier 3
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.RESOURCE_GEN_TIER_3_BE.get(),
                (be,side)->be.getItemHandler(side));

        //Resource Gen Multiblock
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.RESOURCE_GEN_MULTIBLOCK_BE.get(),
                (be, side) ->be.getItemHandler(side));

        // Bio Resource Gen
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.BIO_RESOURCE_GEN_BE.get(),
                (be,side)->be.getItemHandler(side));
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.BIO_RESOURCE_GEN_BE.get(),
                (be,side)->be.getFluidHandler(side));

        // Catalytic Convertor
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.CATALYTIC_CONVERTER_BE.get(),
                (be,side)->be.getItemHandler(side));

        // Dimensional Resource Generator
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.DIMENSIONAL_RESOURCE_GEN_BE.get(),
                (be,side)->be.getItemHandler(side));

        // Encapsulating Transmutator
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.ENCAPSULATING_TRANSMUTATOR_BE.get(),
                (be,side)->be.getItemHandler(side));

        // Fluid Gen
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK,
                ModBlockEntities.FLUID_GEN_BE.get(),
                (be,side)->be.getFluidHandler(side));

        // Tier 9001
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK,
                ModBlockEntities.TIER_9001_BE.get(),
                (be,side)->be.getItemHandler(side));
    }

}
