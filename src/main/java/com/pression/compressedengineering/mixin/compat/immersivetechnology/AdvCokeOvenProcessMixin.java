package com.pression.compressedengineering.mixin.compat.immersivetechnology;

import com.immersiveconvergence.api.multiblock.blocks.env.IMultiblockLevel;
import com.immersiveconvergence.api.multiblock.process.ProcessContext;
import com.pression.compressedengineering.interfaces.CokeOvenFluidOutput;
import mctmods.immersivetechnology.common.recipes.AdvancedCokeOvenRecipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.capability.IFluidHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(targets = "mctmods.immersivetechnology.common.multiblocks.stone.logic.AdvancedCokeOvenLogic$AdvancedCokeOvenProcess")
public class AdvCokeOvenProcessMixin {

    @Unique
    private CokeOvenFluidOutput output;

    @Inject(method = "<init>(Lmctmods/immersivetechnology/common/recipes/AdvancedCokeOvenRecipe;)V", at = @At("RETURN"), remap = false)
    private void captureRecipe(AdvancedCokeOvenRecipe recipe, CallbackInfo ci){
        output = (CokeOvenFluidOutput) recipe;
    }

    @Redirect(method = "processFinish(Lcom/immersiveconvergence/api/multiblock/process/ProcessContext$ProcessContextInMachine;Lcom/immersiveconvergence/api/multiblock/blocks/env/IMultiblockLevel;)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraftforge/fluids/IFluidTank;fill(Lnet/minecraftforge/fluids/FluidStack;Lnet/minecraftforge/fluids/capability/IFluidHandler$FluidAction;)I"), remap = false)
    private int switchOutput(IFluidTank instance, FluidStack fluidStack, IFluidHandler.FluidAction fluidAction, ProcessContext.ProcessContextInMachine<AdvancedCokeOvenRecipe> context, IMultiblockLevel level){
        if(output == null) instance.fill(fluidStack, fluidAction);
        return instance.fill(output.getFluidOutput(), fluidAction);
    }
}
