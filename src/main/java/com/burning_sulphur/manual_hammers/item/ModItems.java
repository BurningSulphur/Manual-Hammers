package com.burning_sulphur.manual_hammers.item;

import appeng.items.tools.quartz.QuartzToolType;
import com.burning_sulphur.manual_hammers.ManualHammers;
import com.evandev.manual_labour.content.item.HammerItem;
import com.stal111.forbidden_arcanus.common.item.ModTiers;
import com.syndicatemc.curiosities.core.registry.CItems;
import com.teammetallurgy.aquaculture.api.AquacultureAPI;
import net.enderitemc.enderitemod.materials.EnderiteMaterial;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.RegistryBuilder;

import com.kwpugh.gobber2.lists.ToolMaterialTiers;
import net.salju.kobolds.init.KoboldsItems;
import org.jetbrains.annotations.NotNull;

import static appeng.core.definitions.AEItems.CERTUS_QUARTZ_CRYSTAL;
import static appeng.core.definitions.AEItems.FLUIX_CRYSTAL;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ManualHammers.MOD_ID);

    //public static final DeferredItem<Item> TEST_HAMMER = ITEMS.register("test_hammer", () -> new HammerItem(Tiers.IRON, 6.0f, -3.1f, new Item.Properties()));

    //-------------------------------------Some mods do tiers weirdly----------------------------------
    //dumb silex tier
    private static final Tier SILEX_TIER = new Tier() {
        public int getUses() {
            return 48;
        }
        public float getSpeed() {
            return 6.0F;
        }
        public float getAttackDamageBonus() {
            return 0.0F;
        }
        public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {
            return BlockTags.INCORRECT_FOR_IRON_TOOL;
        }
        public int getEnchantmentValue() {
            return 13;
        }
        public @NotNull Ingredient getRepairIngredient() {
            return Ingredient.of(new ItemStack[]{new ItemStack(Items.FLINT)});
        }
    };

    //quartz tier
    private static final Tier NETHER_QUARTZ_TIER = new Tier() {
        public int getUses() {
            return Tiers.IRON.getUses();
        }
        public float getSpeed() {
            return Tiers.IRON.getSpeed();
        }
        public float getAttackDamageBonus() {
            return Tiers.IRON.getAttackDamageBonus();
        }
        public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {
            return Tiers.IRON.getIncorrectBlocksForDrops();
        }
        public int getEnchantmentValue() {
            return Tiers.IRON.getEnchantmentValue();
        }
        public @NotNull Ingredient getRepairIngredient() {return Ingredient.of(new ItemStack[]{new ItemStack(Items.QUARTZ)});
        }
    };

    //Certus tier
    private static final Tier CERTUS_QUARTZ_TIER = ModList.get().isLoaded("ae2")
            ? new Tier() {
        public int getUses() {return Tiers.IRON.getUses();}
        public float getSpeed() {return Tiers.IRON.getSpeed();}
        public float getAttackDamageBonus() {return Tiers.IRON.getAttackDamageBonus();}
        public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {return Tiers.IRON.getIncorrectBlocksForDrops();}
        public int getEnchantmentValue() {return Tiers.IRON.getEnchantmentValue();}
        public @NotNull Ingredient getRepairIngredient() {return Ingredient.of(new ItemStack[]{new ItemStack(CERTUS_QUARTZ_CRYSTAL)});}
    } : null;

    //fluix tier
    private static final Tier FLUIX_TIER = ModList.get().isLoaded("ae2")
            ? new Tier() {
        public int getUses() {return Tiers.IRON.getUses()*3;}
        public float getSpeed() {return Tiers.IRON.getSpeed()*1.2F;}
        public float getAttackDamageBonus() {return Tiers.IRON.getAttackDamageBonus()*1.2F;}
        public @NotNull TagKey<Block> getIncorrectBlocksForDrops() {return Tiers.IRON.getIncorrectBlocksForDrops();}
        public int getEnchantmentValue() {return Tiers.IRON.getEnchantmentValue();}
        public @NotNull Ingredient getRepairIngredient() {return Ingredient.of(new ItemStack[]{new ItemStack(FLUIX_CRYSTAL)});}
    } : null;








    //-----------------------------------------ADDING HAMMERS----------------------------------------
    /*
    Note to add a hammer:
     1. first add the cursemaven snippet for the mod
     2. Make the Hammer here - import the material tier
     3. add it to the creative menu in ManualHammers
     4. Add the name to the Lang Files
     5. Add to list in ModItemTagProvider
     5. Add to list in ModItemModelProvider
     6. Add item texture in assets/manual_hammers/textures/item
     7. add recipe




     */

    public static final DeferredItem<Item> CRYSTALLINE_HAMMER = ModList.get().isLoaded("phantasm")
            ? ITEMS.register("crystalline_hammer", () -> new HammerItem(net.lyof.phantasm.item.ModTiers.CRYSTALLINE, 7.0f, -3.0f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> GOBBER_HAMMER = ModList.get().isLoaded("gobber2")
            ? ITEMS.register("gobber_hammer", () -> new HammerItem(ToolMaterialTiers.OVERWORLD_GOBBER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> GOBBER_HAMMER_NETHER = ModList.get().isLoaded("gobber2")
            ? ITEMS.register("gobber_hammer_nether", () -> new HammerItem(ToolMaterialTiers.NETHER_GOBBER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> GOBBER_HAMMER_END = ModList.get().isLoaded("gobber2")
            ? ITEMS.register("gobber_hammer_end", () -> new HammerItem(ToolMaterialTiers.END_GOBBER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> ENDERITE_HAMMER = ModList.get().isLoaded("enderitemod")
            ? ITEMS.register("enderite_hammer", () -> new HammerItem(EnderiteMaterial.ENDERITE, 6.0f, -3.1f, new Item.Properties()))
            : null;

    public static final DeferredItem<Item> INVAR_HAMMER = ModList.get().isLoaded("curiosities")
            ? ITEMS.register("invar_hammer", () -> new HammerItem(CItems.INVAR_TIER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> ALUMINUM_HAMMER = ModList.get().isLoaded("curiosities")
            ? ITEMS.register("aluminum_hammer", () -> new HammerItem(CItems.ALUMINUM_TIER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> KOBOLD_IRON_HAMMER = ModList.get().isLoaded("kobolds")
            ? ITEMS.register("kobold_iron_hammer", () -> new HammerItem(KoboldsItems.KOBOLD_IRON, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> NEPTUNIUM_HAMMER = ModList.get().isLoaded("aquaculture")
            ? ITEMS.register("neptunium_hammer", () -> new HammerItem(AquacultureAPI.MATS.NEPTUNIUM, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> SILEX_HAMMER = ModList.get().isLoaded("sweety_archaeology")
            ? ITEMS.register("silex_hammer", () -> new HammerItem(SILEX_TIER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> DRACO_ARCANUS_HAMMER = ModList.get().isLoaded("forbidden_arcanus")
            ? ITEMS.register("draco_arcanus_hammer", () -> new HammerItem(ModTiers.REINFORCED_DEORUM, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> NETHER_QUARTZ_HAMMER = ModList.get().isLoaded("ae2")
            ? ITEMS.register("nether_quartz_hammer", () -> new HammerItem(NETHER_QUARTZ_TIER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> CERTUS_QUARTZ_HAMMER = ModList.get().isLoaded("ae2")
            ? ITEMS.register("certus_quartz_hammer", () -> new HammerItem(CERTUS_QUARTZ_TIER, 6.0f, -3.1f, new Item.Properties()))
            : null;
    public static final DeferredItem<Item> FLUIX_HAMMER = ModList.get().isLoaded("ae2")
            ? ITEMS.register("fluix_hammer", () -> new HammerItem(FLUIX_TIER, 6.0f, -3.1f, new Item.Properties()))
            : null;

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }


}
