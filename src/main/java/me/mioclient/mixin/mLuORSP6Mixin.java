package me.mioclient.mixin;

import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({EntityVelocityUpdateS2CPacket.class})
public interface mLuORSP6Mixin {
   @Mutable
   @Accessor("velocityX")
   default void setX(int var1) {}

   @Mutable
   @Accessor("velocityY")
   default void setY(int var1) {}

   @Mutable
   @Accessor("velocityZ")
   default void setZ(int var1) {}
}
