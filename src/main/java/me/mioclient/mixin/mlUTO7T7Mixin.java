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
   void setItemUseCooldown(int var1);

   @Accessor("itemUseCooldown")
   int getItemUseCooldown();

   @Accessor("disconnecting")
   boolean mio$isDisconnecting();

   @Invoker("doItemUse")
   void interact();

   @Invoker("doAttack")
   boolean attack();

   @Mutable
   @Accessor("framebuffer")
   void mio$setFramebuffer(Framebuffer var1);

   @Accessor("framebuffer")
   Framebuffer mio$getFrambuffer();
}
