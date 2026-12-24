package com.pression.compressedengineering.mixin.compat.immersivetechnology;

import com.immersiveconvergence.api.util.MarkableFluidTank;
import com.pression.compressedengineering.interfaces.CokeOvenFluidOutput;
import mctmods.immersivetechnology.common.multiblocks.stone.logic.AdvancedCokeOvenLogic;
import mctmods.immersivetechnology.common.recipes.AdvancedCokeOvenRecipe;
import net.minecraft.world.level.Level;
import net.minecraftforge.fluids.FluidStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(AdvancedCokeOvenLogic.class)
public abstract class AdvCokeOvenLogicMixin {
    @Invoker(value = "tryEnqueueProcess", remap = false)
    private static void tryEnqueueProcess(AdvancedCokeOvenLogic.State state, Level level, @Nullable AdvancedCokeOvenRecipe recipe){}

    @Redirect(method = "tickServer", at = @At(value = "INVOKE", target = "Lmctmods/immersivetechnology/common/multiblocks/stone/logic/AdvancedCokeOvenLogic;tryEnqueueProcess(Lmctmods/immersivetechnology/common/multiblocks/stone/logic/AdvancedCokeOvenLogic$State;Lnet/minecraft/world/level/Level;Lmctmods/immersivetechnology/common/recipes/AdvancedCokeOvenRecipe;)V"), remap = false)
    private void checkForFluidDifference(AdvancedCokeOvenLogic.State state, Level level, AdvancedCokeOvenRecipe recipe){
        if(recipe == null) {
            tryEnqueueProcess(state, level, recipe); //It'll get stopped anyway.
            return;
        }
        FluidStack output = ((CokeOvenFluidOutput) recipe).getFluidOutput();
        if(recipe.creosoteOutput == 0) {
            tryEnqueueProcess(state, level, recipe); //No fluid output.
            return;
        }
        MarkableFluidTank tank = state.tanks.output();
        if(tank.isEmpty() || tank.getFluid().isFluidEqual(output)){
            if(tank.getFluidAmount() + output.getAmount() <= tank.getCapacity()) {
                tryEnqueueProcess(state, level, recipe);
            }
        }
        //Otherwise, it's a recipe that won't fit. Don't try to enqueue it.
    }
}
