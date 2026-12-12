package me.mioclient.mixin;

import net.minecraft.client.render.RenderLayer.MultiPhaseParameters;
import net.minecraft.client.render.RenderPhase.Target;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({MultiPhaseParameters.class})
public interface m68QlsrWMixin {
   @Accessor("target")
   default Target mio$getTarget() { return null;}
}
