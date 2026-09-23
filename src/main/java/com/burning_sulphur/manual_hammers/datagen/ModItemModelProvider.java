package com.burning_sulphur.manual_hammers.datagen;

import com.burning_sulphur.manual_hammers.ManualHammers;
import com.burning_sulphur.manual_hammers.item.ModItems;
import net.minecraft.data.PackOutput;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ManualHammers.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels(){

        //don't need to worry about if the mod is installed or not
        //though i might if it ties to load these and they are null
        if (ModList.get().isLoaded("phantasm")) {
            basicItem(ModItems.CRYSTALLINE_HAMMER.get());
        }
        if (ModList.get().isLoaded("gobber2")) {
            basicItem(ModItems.GOBBER_HAMMER.get());
            basicItem(ModItems.GOBBER_HAMMER_NETHER.get());
            basicItem(ModItems.GOBBER_HAMMER_END.get());
        }
        if (ModList.get().isLoaded("enderitemod")) {
            basicItem(ModItems.ENDERITE_HAMMER.get());
        }
        if (ModList.get().isLoaded("curiosities")) {
            basicItem(ModItems.INVAR_HAMMER.get());
            basicItem(ModItems.ALUMINUM_HAMMER.get());
        }
        if (ModList.get().isLoaded("kobolds")) {
            basicItem(ModItems.KOBOLD_IRON_HAMMER.get());
        }
        if (ModList.get().isLoaded("aquaculture")) {
            basicItem(ModItems.NEPTUNIUM_HAMMER.get());
        }
        if (ModList.get().isLoaded("sweety_archaeology")) {
            basicItem(ModItems.SILEX_HAMMER.get());
        }
        if (ModList.get().isLoaded("forbidden_arcanus")) {
            basicItem(ModItems.DRACO_ARCANUS_HAMMER.get());
        }
        if (ModList.get().isLoaded("ae2")) {
            basicItem(ModItems.NETHER_QUARTZ_HAMMER.get());
            basicItem(ModItems.CERTUS_QUARTZ_HAMMER.get());
            basicItem(ModItems.FLUIX_HAMMER.get());
        }
    }
}
