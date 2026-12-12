package me.mioclient.mixin;

import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Vec3d.class})
public interface mKfU4wmOMixin {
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
