package io.kito.kore.common.world.item.crafting

import net.minecraft.data.recipes.RecipeOutput
import net.minecraft.resources.ResourceLocation

class KRecipeBuilder<R: KRecipe<*>>(val recipe: R) : KRecipeBuilderBase<R, KRecipeBuilder<R>>() {
    override fun createRecipe() = recipe

    override fun save(recipeOutput: RecipeOutput, id: ResourceLocation) {
        recipeOutput.accept(id, recipe, null)
    }

    companion object {
        val <R: KRecipe<*>> R.builder get() = KRecipeBuilder(this)
    }
}