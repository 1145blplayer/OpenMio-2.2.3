package me.mioclient.mixin;

public interface DuckZoom {
   default long getSpawnTime() { return 0L;}

   default void setMioAttacked(boolean var1) {}

   default boolean isMioAttacked() { return false;}
}
