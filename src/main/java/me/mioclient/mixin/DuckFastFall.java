package me.mioclient.mixin;

public interface DuckFastFall {
   default boolean isServerSideDead() { return false;}

   default void setServerSideDead(boolean var1) {}
}
