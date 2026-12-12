package me.mioclient.mixin;

import net.minecraft.util.math.Vec3d;

public interface DuckObject26 {
   default Vec3d mio$getPrevVelocity() { return null;}

   default float getCameraPitch() { return 0.0f;}

   default void setCameraPitch(float var1) {}

   default void setCameraYaw(float var1) {}

   default float getCameraYaw() { return 0.0f;}
}
