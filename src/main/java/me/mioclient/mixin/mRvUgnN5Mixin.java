package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.gl.PostEffectProcessor;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({PostEffectProcessor.class})
public interface mRvUgnN5Mixin {
   @Accessor
   default List getPasses() { return null;}
}
