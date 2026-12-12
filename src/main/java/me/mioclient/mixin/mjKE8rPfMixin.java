package me.mioclient.mixin;

import net.minecraft.util.PlayerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import me.mioclient.module.movement.Sprint;

@Mixin({PlayerInput.class})
public interface mjKE8rPfMixin {
   @Mutable
   @Accessor("right")
   default void mio$setRight(boolean var1) {}

   @Mutable
   @Accessor("jump")
   default void mio$setJump(boolean var1) {}

   @Mutable
   @Accessor("forward")
   default void mio$setForward(boolean var1) {}

   @Mutable
   @Accessor("backward")
   default void mio$setBack(boolean var1) {}

   @Mutable
   @Accessor("left")
   default void mio$setLeft(boolean var1) {}

   @Mutable
   @Accessor("sneak")
   default void mio$setSneak(boolean var1) {}

   @Mutable
   @Accessor("sprint")
   default void mio$setSprint(boolean var1) {}
}
