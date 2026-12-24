package com.pression.compressedengineering.mixin.compat.immersivepetroleum;

import com.pression.compressedengineering.CommonConfig;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.logic.coker.CokerUnitLogic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(CokerUnitLogic.BufferTanks.class)
public class CokerTanksMixin {

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/fluids/capability/templates/FluidTank;<init>(I)V", ordinal = 0), index = 0, remap = false)
    private int setInputTankCapacity(int capacity){
        return CommonConfig.COKER_INPUT_CAPACITY.get();
    }

    @ModifyArg(method = "<init>", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/fluids/capability/templates/FluidTank;<init>(I)V", ordinal = 1), index = 0, remap = false)
    private int setOutputtTankCapacity(int capacity){
        return CommonConfig.COKER_OUTPUT_CAPACITY.get();
    }

}
