package com.isensehostility.food_enhancements.neoforge.compat;

import com.isensehostility.food_enhancements.compat.ItemInformation;
import me.shedaniel.rei.api.client.plugins.REIClientPlugin;
import me.shedaniel.rei.api.client.registry.display.DisplayRegistry;
import me.shedaniel.rei.api.common.entry.EntryStack;
import me.shedaniel.rei.api.common.entry.type.VanillaEntryTypes;
import me.shedaniel.rei.forge.REIPluginClient;
import me.shedaniel.rei.plugin.client.BuiltinClientPlugin;
import net.minecraft.world.item.ItemStack;

/**
 * Adds an information page in REI to the items that only come from mobs, leaves and loot, which have no
 * recipe to look up. REI finds this class through the annotation; nothing else loads it, so the mod runs
 * without REI.
 */
@REIPluginClient
public class FoodEnhancementsReiPlugin implements REIClientPlugin {

    @Override
    public void registerDisplays(DisplayRegistry registry) {
        ItemInformation.forEach((item, text) -> {
            // Not EntryStacks.of, whose fluid overload would need Architectury to compile.
            EntryStack<ItemStack> stack = EntryStack.of(VanillaEntryTypes.ITEM, new ItemStack(item));
            BuiltinClientPlugin.getInstance().registerInformation(stack, stack.asFormattedText(), lines -> {
                lines.add(text);
                return lines;
            });
        });
    }
}
