package com.isensehostility.food_enhancements.recipe;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.ShapelessRecipe;

import java.util.List;

/**
 * A shapeless recipe with custom crafting behaviour. Recipe files use the exact format of
 * {@code minecraft:crafting_shapeless}, and the recipe still is a {@link ShapelessRecipe}, so the
 * recipe book and recipe viewers treat it like any other.
 */
public abstract class CustomShapelessRecipe extends ShapelessRecipe {

    // ShapelessRecipe keeps these private, so a copy is kept here for the codecs and subclasses.
    protected final ItemStackTemplate result;
    protected final List<Ingredient> ingredients;

    protected CustomShapelessRecipe(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                                    ItemStackTemplate result, List<Ingredient> ingredients) {
        super(commonInfo, bookInfo, result, ingredients);
        this.result = result;
        this.ingredients = ingredients;
    }

    @FunctionalInterface
    public interface Factory {
        CustomShapelessRecipe create(Recipe.CommonInfo commonInfo, CraftingRecipe.CraftingBookInfo bookInfo,
                                     ItemStackTemplate result, List<Ingredient> ingredients);
    }

    /**
     * A serializer that reads and writes the same fields as vanilla's shapeless serializer. It is typed for
     * {@link ShapelessRecipe} because {@link #getSerializer()} has to return a serializer of that type.
     */
    public static RecipeSerializer<ShapelessRecipe> serializer(Factory factory) {
        MapCodec<CustomShapelessRecipe> codec = RecordCodecBuilder.mapCodec(i -> i.group(
                Recipe.CommonInfo.MAP_CODEC.forGetter(recipe -> recipe.commonInfo),
                CraftingRecipe.CraftingBookInfo.MAP_CODEC.forGetter(recipe -> recipe.bookInfo),
                ItemStackTemplate.CODEC.fieldOf("result").forGetter(recipe -> recipe.result),
                Ingredient.CODEC.listOf(1, 9).fieldOf("ingredients").forGetter(recipe -> recipe.ingredients)
        ).apply(i, factory::create));
        StreamCodec<RegistryFriendlyByteBuf, CustomShapelessRecipe> streamCodec = StreamCodec.composite(
                Recipe.CommonInfo.STREAM_CODEC, recipe -> recipe.commonInfo,
                CraftingRecipe.CraftingBookInfo.STREAM_CODEC, recipe -> recipe.bookInfo,
                ItemStackTemplate.STREAM_CODEC, recipe -> recipe.result,
                Ingredient.CONTENTS_STREAM_CODEC.apply(ByteBufCodecs.list()), recipe -> recipe.ingredients,
                factory::create);
        return new RecipeSerializer<>(
                codec.xmap(recipe -> recipe, recipe -> (CustomShapelessRecipe) recipe),
                streamCodec.map(recipe -> recipe, recipe -> (CustomShapelessRecipe) recipe));
    }
}
