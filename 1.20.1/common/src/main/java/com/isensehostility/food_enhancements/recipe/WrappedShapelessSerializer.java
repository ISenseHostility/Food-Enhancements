package com.isensehostility.food_enhancements.recipe;

import com.google.gson.JsonObject;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

import java.util.function.Function;

/**
 * Serializer for shapeless recipes with custom crafting behaviour. Recipe files use the exact
 * format of {@code minecraft:crafting_shapeless}; parsing and syncing is left to the vanilla
 * serializer and the result is wrapped in the custom recipe class.
 */
public record WrappedShapelessSerializer<T extends ShapelessRecipe>(Function<ShapelessRecipe, T> factory) implements RecipeSerializer<T> {

    @Override
    public T fromJson(ResourceLocation id, JsonObject json) {
        return factory.apply(RecipeSerializer.SHAPELESS_RECIPE.fromJson(id, json));
    }

    @Override
    public T fromNetwork(ResourceLocation id, FriendlyByteBuf buffer) {
        return factory.apply(RecipeSerializer.SHAPELESS_RECIPE.fromNetwork(id, buffer));
    }

    @Override
    public void toNetwork(FriendlyByteBuf buffer, T recipe) {
        RecipeSerializer.SHAPELESS_RECIPE.toNetwork(buffer, recipe);
    }
}
