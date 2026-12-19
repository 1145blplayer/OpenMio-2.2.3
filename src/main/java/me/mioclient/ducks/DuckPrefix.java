package me.mioclient.ducks;

public interface DuckPrefix {
   default void mio$setClient(boolean var1) {}

   default boolean mio$isClient() { return false;}
}
