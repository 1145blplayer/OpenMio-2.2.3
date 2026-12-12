package me.mioclient.mixin;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.Pool;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({GameRenderer.class})
public interface mTYnu2yLMixin {
   @Accessor
   default Pool getPool() { return null;}
}
