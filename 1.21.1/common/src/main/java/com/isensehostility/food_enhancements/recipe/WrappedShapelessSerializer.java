package com.isensehostility.food_enhancements.recipe;

import com.mojang.serialization.MapCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

import java.util.function.Function;

/**
 * Serializer for shapeless recipes with custom crafting behaviour. Recipe files use the exact
 * format of {@code minecraft:crafting_shapeless}; parsing and syncing is left to the vanilla
 * serializer and the result is wrapped in the custom recipe class.
 */
public record WrappedShapelessSerializer<T extends ShapelessRecipe>(MapCodec<T> codec,
                                                                    StreamCodec<RegistryFriendlyByteBuf, T> streamCodec) implements RecipeSerializer<T> {

    public static <T extends ShapelessRecipe> WrappedShapelessSerializer<T> of(Function<ShapelessRecipe, T> factory) {
        MapCodec<T> codec = RecipeSerializer.SHAPELESS_RECIPE.codec().xmap(factory, recipe -> recipe);
        StreamCodec<RegistryFriendlyByteBuf, T> streamCodec = RecipeSerializer.SHAPELESS_RECIPE.streamCodec().map(factory, recipe -> recipe);
        return new WrappedShapelessSerializer<>(codec, streamCodec);
    }
}
