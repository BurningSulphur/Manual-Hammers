package com.burning_sulphur.manual_hammers;

import com.burning_sulphur.manual_hammers.item.ModItems;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import com.burning_sulphur.manual_hammers.item.ModItems;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;




// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(ManualHammers.MOD_ID)
public class ManualHammers {
    public static final String MOD_ID = "manual_hammers";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public ManualHammers(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        ModItems.register(modEventBus);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }


    //------------------------------------------ADDING TO CREATIVE MENU--------------------------------------------

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (ModItems.CRYSTALLINE_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.CRYSTALLINE_HAMMER .get());
        }
        if (ModItems.GOBBER_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.GOBBER_HAMMER.get());
        }if (ModItems.GOBBER_HAMMER_NETHER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.GOBBER_HAMMER_NETHER.get());
        }if (ModItems.GOBBER_HAMMER_END != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.GOBBER_HAMMER_END.get());
        }if (ModItems.ENDERITE_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.ENDERITE_HAMMER.get());
        }if (ModItems.ALUMINUM_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.ALUMINUM_HAMMER.get());
        }if (ModItems.INVAR_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.INVAR_HAMMER.get());
        }if (ModItems.KOBOLD_IRON_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.KOBOLD_IRON_HAMMER.get());
        }if (ModItems.NEPTUNIUM_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.NEPTUNIUM_HAMMER.get());
        }if (ModItems.SILEX_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.SILEX_HAMMER.get());
        }if (ModItems.DRACO_ARCANUS_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.DRACO_ARCANUS_HAMMER.get()); // the draco tools are unobtainable atm
        }if (ModItems.NETHER_QUARTZ_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.NETHER_QUARTZ_HAMMER.get());
        }if (ModItems.CERTUS_QUARTZ_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.CERTUS_QUARTZ_HAMMER.get());
        }if (ModItems.FLUIX_HAMMER != null && (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES)) {
            event.accept(ModItems.FLUIX_HAMMER.get());
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
