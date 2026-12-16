package com.isensehostility.food_enhancements.forge;

import com.isensehostility.food_enhancements.FoodEnhancements;
import com.isensehostility.food_enhancements.loot.LootInjections;
import net.blay09.mods.balm.Balm;
import net.blay09.mods.balm.forge.platform.runtime.ForgeLoadContext;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(FoodEnhancements.MOD_ID)
public class ForgeFoodEnhancements {

    public ForgeFoodEnhancements(FMLJavaModLoadingContext context) {
        Balm.initializeMod(FoodEnhancements.MOD_ID, new ForgeLoadContext(context.getModBusGroup()), new FoodEnhancements(CreativeModeTab::builder));

        // Forge's loot table event can't refer to other loot tables since 26.3, so the drops are
        // added when a table is rolled instead, through Balm's global loot modifier.
        Balm.lootModifiers().registerLootModifier(FoodEnhancements.id("injections"), LootInjections::addDrops);
    }
}
