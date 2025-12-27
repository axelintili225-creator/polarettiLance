package com.example.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(targets = "net.minecraft.world.gen.densityfunction.DensityFunction")
public interface FarlandsMixin {

    @Inject(method = "sample", at = @At("RETURN"), cancellable = true)
    default void sbollaFarlands(Object pos, CallbackInfoReturnable<Double> cir) {
        try {
            // Estraiamo le coordinate X e Z in modo forzato
            java.lang.reflect.Method getX = pos.getClass().getMethod("blockX");
            java.lang.reflect.Method getZ = pos.getClass().getMethod("blockZ");
            
            int x = (int) getX.invoke(pos);
            int z = (int) getZ.invoke(pos);

            double dist = Math.max(Math.abs(x), Math.abs(z));
            
            // Inizio sbollo a 10.000 blocchi
            if (dist > 10000) {
                double originalValue = cir.getReturnValue();
                
                // Effetto distorsione estremo
                double distorsione = Math.sin(x * 0.2) * Math.cos(z * 0.2) * 20.0;
                
                // Restituiamo il valore modificato
                cir.setReturnValue(originalValue + distorsione);
            }
        } catch (Exception e) {
            // Se fallisce, non bloccare il gioco ma scrivi l'errore
        }
    }
}