package me.mioclient.ducks;

import java.util.Collection;

public interface DuckReplenish {
   default boolean register(Object var1) { return false;}

   default boolean unregister(Object var1) { return false;}

   default Collection getRegistry() { return null;}
}
