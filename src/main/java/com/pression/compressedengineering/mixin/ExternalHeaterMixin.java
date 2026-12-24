package com.pression.compressedengineering.mixin;

import blusunrize.immersiveengineering.api.tool.ExternalHeaterHandler;
import blusunrize.immersiveengineering.api.utils.CapabilityReference;
import blusunrize.immersiveengineering.common.blocks.metal.FurnaceHeaterBlockEntity;
import com.pression.compressedengineering.CommonConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Collection;

@Mixin(FurnaceHeaterBlockEntity.class)
public class ExternalHeaterMixin {

    @Shadow (remap = false) @Final
    private Collection<CapabilityReference<ExternalHeaterHandler.IExternalHeatable>> heatables;

    @Inject(method = "tickServer", at = @At("HEAD"), remap = false, cancellable = true)
    private void checkForInactivity(CallbackInfo ci){
        if(!CommonConfig.SHUTOFF_IDLE_HEATER.get()) return;
        FurnaceHeaterBlockEntity self = (FurnaceHeaterBlockEntity)(Object)this;
        for(CapabilityReference<ExternalHeaterHandler.IExternalHeatable> capRef : heatables){
            if(capRef.isPresent()) return;
        }
        if(!self.getIsActive()) return;
        else {
            self.setActive(false);
            self.setChanged();
            ci.cancel();
        }

    }

}
