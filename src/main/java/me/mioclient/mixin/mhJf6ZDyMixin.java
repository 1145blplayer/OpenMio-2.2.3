package me.mioclient.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({LivingEntity.class})
public interface mhJf6ZDyMixin {
   @Accessor("leaningPitch")
   default float mio$getLeaningPitch() { return 0.0f;}

   @Accessor("glidingTicks")
   default void mio$setGlidingTicks(int var1) {}

   @Accessor("leaningPitch")
   default void mio$setLeaningPitch(float var1) {}

   @Accessor("lastLeaningPitch")
   default float mio$getLastLeaningPitch() { return 0.0f;}

   @Accessor("lastLeaningPitch")
   default void mio$setLastLeaningPitch(float var1) {}

   @Accessor("itemUseTimeLeft")
   default void setItemUseTimeLeft(int var1) {}

   @Invoker("getHandSwingDuration")
   default int getSwingDuration() { return 0;}
}
