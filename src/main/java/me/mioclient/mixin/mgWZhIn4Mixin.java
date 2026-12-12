package me.mioclient.mixin;

import net.minecraft.client.sound.AbstractSoundInstance;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({AbstractSoundInstance.class})
public interface mgWZhIn4Mixin {
   @Accessor("volume")
   default void setVolume(float var1) {}
}
