package com.pression.compressedengineering.mixin.compat.immersivetechnology;

import com.pression.compressedengineering.interfaces.CokeOvenFluidOutput;
import mctmods.immersivetechnology.client.integration.jei.category.AdvancedCokeOvenCategory;
import mctmods.immersivetechnology.common.recipes.AdvancedCokeOvenRecipe;
import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.recipe.IFocusGroup;
import net.minecraftforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(AdvancedCokeOvenCategory.class)
public class AdvCokeOvenJEIMixin {
    private CokeOvenFluidOutput currentRecipe;

    @Inject(method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lmctmods/immersivetechnology/common/recipes/AdvancedCokeOvenRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V", at = @At("HEAD"), remap = false)
    private void captureRecipe(IRecipeLayoutBuilder builder, AdvancedCokeOvenRecipe recipe, IFocusGroup focuses, CallbackInfo ci){
        currentRecipe = (CokeOvenFluidOutput) recipe;
    }

    @Redirect(method = "setRecipe(Lmezz/jei/api/gui/builder/IRecipeLayoutBuilder;Lmctmods/immersivetechnology/common/recipes/AdvancedCokeOvenRecipe;Lmezz/jei/api/recipe/IFocusGroup;)V"
    ,at = @At(value = "INVOKE", target = "Ljava/util/List;of(Ljava/lang/Object;)Ljava/util/List;"), remap = false)
    private List<FluidStack> switchFluid(Object par2){
        return List.of(currentRecipe.getFluidOutput());
    }
}
