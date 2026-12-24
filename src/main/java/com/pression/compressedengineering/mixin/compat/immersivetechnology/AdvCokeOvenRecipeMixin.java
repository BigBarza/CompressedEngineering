package com.pression.compressedengineering.mixin.compat.immersivetechnology;

import com.pression.compressedengineering.interfaces.CokeOvenFluidOutput;
import mctmods.immersivetechnology.common.recipes.AdvancedCokeOvenRecipe;
import net.minecraftforge.fluids.FluidStack;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(AdvancedCokeOvenRecipe.class)
public class AdvCokeOvenRecipeMixin implements CokeOvenFluidOutput {
    public FluidStack fluidOutput;

    public void setFluidOutput(FluidStack fluid){
        fluidOutput = fluid;
    }
    public FluidStack getFluidOutput(){
        return fluidOutput;
    }
}
