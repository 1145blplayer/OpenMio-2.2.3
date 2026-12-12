package me.mioclient.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MinecraftClient.class})
public interface mlUTO7T7Mixin {
   @Accessor("itemUseCooldown")
   default void setItemUseCooldown(int var1) {}

   @Accessor("itemUseCooldown")
   default int getItemUseCooldown() { return 0;}

   @Accessor("disconnecting")
   default boolean mio$isDisconnecting() { return false;}

   @Invoker("doItemUse")
   default void interact() {}

   @Invoker("doAttack")
   default boolean attack() { return false;}

   @Mutable
   @Accessor("framebuffer")
   default void mio$setFramebuffer(Framebuffer var1) {}

   @Accessor("framebuffer")
   default Framebuffer mio$getFrambuffer() { return null;}
}
