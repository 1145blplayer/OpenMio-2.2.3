package me.mioclient.mixin.ducks;

import net.minecraft.network.packet.c2s.play.VehicleMoveC2SPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({VehicleMoveC2SPacket.class})
public interface DuckVec3d {
   @Accessor("position")
   @Mutable
   default void mio$setPos(Vec3d var1) {}
}
