package me.mioclient.mixin;

import net.minecraft.network.packet.CustomPayload;
import net.minecraft.network.packet.c2s.common.CustomPayloadC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({CustomPayloadC2SPacket.class})
public interface mnPOv40VMixin {
   @Mutable
   @Accessor("payload")
   default void setCustomPayload(CustomPayload var1) {}
}
