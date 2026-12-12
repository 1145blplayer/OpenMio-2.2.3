package me.mioclient.mixin;

import net.minecraft.network.packet.c2s.play.PlayerMoveC2SPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import me.mioclient.module.Position;

@Mixin({PlayerMoveC2SPacket.class})
public interface m2cYMky3Mixin {
   @Accessor("changePosition")
   default boolean isChangePosition() { return false;}

   @Mutable
   @Accessor("onGround")
   default void setOnGround(boolean var1) {}

   @Mutable
   @Accessor("yaw")
   default void setYaw(float var1) {}

   @Mutable
   @Accessor("pitch")
   default void setPitch(float var1) {}

   @Mutable
   @Accessor("x")
   default void setX(double var1) {}

   @Mutable
   @Accessor("y")
   default void setY(double var1) {}

   @Mutable
   @Accessor("z")
   default void setZ(double var1) {}
}
