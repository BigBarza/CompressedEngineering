package com.pression.compressedengineering.mixin;

import net.minecraftforge.fml.loading.LoadingModList;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class MixinPlugin implements IMixinConfigPlugin {

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        //Load the specific compat mixin sets only if the respective mod is loaded.
        boolean flag = true;
        if(mixinClassName.contains("com.pression.compressedengineering.mixin.compat.immersivepetroleum") && LoadingModList.get().getModFileById("immersivepetroleum") == null) flag = false;
        if(mixinClassName.contains("com.pression.compressedengineering.mixin.compat.create") && LoadingModList.get().getModFileById("create") == null) flag = false;
        if(mixinClassName.contains("com.pression.compressedengineering.mixin.compat.immersivetechnology") && LoadingModList.get().getModFileById("immersivetechnology") == null) flag = false;
        if(mixinClassName.contains("JEIMixin") && LoadingModList.get().getModFileById("jei") == null) flag = false;
        return flag;
    }


    @Override public void onLoad(String mixinPackage) {}
    @Override public String getRefMapperConfig() { return ""; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}
    @Override public List<String> getMixins() { return List.of(); }
    @Override public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
    @Override public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}
