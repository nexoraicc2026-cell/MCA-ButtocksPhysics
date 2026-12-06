package com.mcabutt.mixin;

import com.mcabutt.main.MCAButtocks;
import com.mcabutt.main.entitydata.MCAButtockGenes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks MCA Genetics so buttocks genes get default values on create / inherit.
 */
@Mixin(targets = "forge.net.conczin.mca.entity.ai.Genetics", remap = false)
public abstract class GeneticsMixin {

    @Inject(method = "setGender", at = @At("TAIL"), remap = false, require = 0)
    private void mcabutt$applyButtockDefaults(CallbackInfo ci) {
        MCAButtockGenes.bootstrap();
        MCAButtocks.LOGGER.debug("Genetics setGender – buttocks defaults hook");
    }

    @Inject(method = "inherit", at = @At("TAIL"), remap = false, require = 0)
    private void mcabutt$onInherit(CallbackInfo ci) {
        MCAButtocks.LOGGER.debug("Genetics inherit – buttocks inheritance hook");
    }
}
