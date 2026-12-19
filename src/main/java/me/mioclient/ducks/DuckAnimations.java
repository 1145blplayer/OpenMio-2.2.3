package me.mioclient.ducks;
import me.mioclient.event.Event;

public interface DuckAnimations {
   default void sendMovementPacketsWrapper() {}

   default void resetEvent() {}

   default void superTick() {}

   default void resetRotations() {}
}
