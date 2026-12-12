package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.CommandExecutionC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import me.mioclient.feature.Command;

@Mixin({CommandExecutionC2SPacket.class})
public interface mliKv1lXMixin {
   @Mutable
   @Accessor("command")
   default void setCommand(String var1) {}
}
