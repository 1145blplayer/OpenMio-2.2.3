package me.mioclient.mixin;
import me.mioclient.ESPHelper8;
import me.mioclient.RotationLockHelper;

public interface DuckObject4 {
   default void ESPHelper8(boolean var1) {}

   default boolean RotationLockHelper() { return false;}
}
