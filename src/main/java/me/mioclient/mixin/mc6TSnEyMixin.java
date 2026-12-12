package me.mioclient.mixin;

import net.minecraft.entity.player.PlayerPosition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({PlayerPosition.class})
public interface mc6TSnEyMixin {
   @Mutable
   @Accessor("pitch")
   default void mio$setPitch(float var1) {}

   @Mutable
   @Accessor("yaw")
   default void mio$setYaw(float var1) {}
}
