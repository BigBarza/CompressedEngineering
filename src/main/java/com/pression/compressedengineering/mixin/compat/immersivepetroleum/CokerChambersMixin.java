package com.pression.compressedengineering.mixin.compat.immersivepetroleum;

import com.pression.compressedengineering.CommonConfig;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.logic.coker.CokerUnitLogic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(CokerUnitLogic.Chambers.class)
//This mixin allows the capacity of the coking chambers to be configurable.
public class CokerChambersMixin {
    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lflaxbeard/immersivepetroleum/common/blocks/multiblocks/logic/coker/CokingChamber;<init>(II)V"), index = 0, remap = false)
    private int setChamberRecipeCapacity(int itemCapacity){
        return CommonConfig.COKING_CHAMBER_RECIPE_CAPACITY.get();
    }

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lflaxbeard/immersivepetroleum/common/blocks/multiblocks/logic/coker/CokingChamber;<init>(II)V"), index = 1, remap = false)
    private int setChamberFluidCapacity(int itemCapacity){
        return CommonConfig.COKING_CHAMBER_FLUID_CAPACITY.get();
    }

}
