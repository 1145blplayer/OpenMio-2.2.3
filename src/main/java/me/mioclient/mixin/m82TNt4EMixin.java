package me.mioclient.mixin;

import com.mojang.jtracy.MemoryPool;
import net.minecraft.client.texture.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({NativeImage.class})
public interface m82TNt4EMixin {
   @Accessor("sizeBytes")
   long mio$getSize();

   @Accessor("pointer")
   long mio$getPointer();

   @Accessor("MEMORY_POOL")
   static MemoryPool mio$getPool() {
      return null;
   }
}
