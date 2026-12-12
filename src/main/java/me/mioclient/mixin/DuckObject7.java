package me.mioclient.mixin;

import net.minecraft.client.gl.Framebuffer;

public interface DuckObject7 {
   default void mio$pushFramebuffer(Framebuffer var1) {}

   default void mio$popFramebuffer() {}
}
