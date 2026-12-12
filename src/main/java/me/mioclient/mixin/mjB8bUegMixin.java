package me.mioclient.mixin;

import net.minecraft.client.render.Fog;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Fog.class})
public interface mjB8bUegMixin {
   @Mutable
   @Accessor("end")
   default void mio$setEnd(float var1) {}

   @Mutable
   @Accessor("red")
   default void mio$setRed(float var1) {}

   @Mutable
   @Accessor("green")
   default void mio$setGreen(float var1) {}

   @Mutable
   @Accessor("blue")
   default void mio$setBlue(float var1) {}

   @Mutable
   @Accessor("start")
   default void mio$setStart(float var1) {}

   @Mutable
   @Accessor("alpha")
   default void mio$setAlpha(float var1) {}
}
