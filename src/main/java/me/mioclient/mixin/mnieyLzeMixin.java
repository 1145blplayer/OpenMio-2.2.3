package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.ChatMessageC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ChatMessageC2SPacket.class})
public interface mnieyLzeMixin {
   @Mutable
   @Accessor("chatMessage")
   default void setChatMessage(String var1) {}
}
