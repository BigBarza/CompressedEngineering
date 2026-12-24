package com.pression.compressedengineering.mixin.compat.immersivepetroleum;

import com.pression.compressedengineering.CommonConfig;
import flaxbeard.immersivepetroleum.common.blocks.multiblocks.logic.coker.CokingChamber;
import net.minecraftforge.fluids.capability.IFluidHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(CokingChamber.class)
public class CokingChamberMixin {
    @ModifyArgs(method = "tick", at = @At(value = "INVOKE", target = "Lnet/minecraftforge/fluids/capability/templates/FluidTank;drain(ILnet/minecraftforge/fluids/capability/IFluidHandler$FluidAction;)Lnet/minecraftforge/fluids/FluidStack;"), remap = false)
    private void changeDrainRates(Args args){
        int maxDrain = args.get(0);
        IFluidHandler.FluidAction action = args.get(1);
        CokingChamber self = (CokingChamber) (Object) this;
        switch (self.getState()){
            case DRAIN_RESIDUE -> {
                //The rate at qhich the fluid output is drained into the output tank
                //This step has two calls to drain, only the simulate one should be altered to set the drain rate
                if(action == IFluidHandler.FluidAction.SIMULATE) args.set(0, CommonConfig.COKER_DRAINING_RATE.get());
            }
            case DUMPING -> {
                //The rate at which the flushing fluid is voided
                args.set(0, CommonConfig.COKER_FLUSHING_RATE.get());
            }
            default -> {
                //A case that doesn't need to be modified
            }
        }
    }
}
