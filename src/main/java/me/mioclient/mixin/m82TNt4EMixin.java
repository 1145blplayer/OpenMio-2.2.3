package me.mioclient.mixin;

import com.mojang.jtracy.MemoryPool;
import net.minecraft.client.texture.NativeImage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({NativeImage.class})
public interface m82TNt4EMixin {
   @Accessor("sizeBytes")
   default long mio$getSize() { return 0L;}

   @Accessor("pointer")
   default long mio$getPointer() { return 0L;}

   @Accessor("MEMORY_POOL")
   static MemoryPool mio$getPool() {
      return null;
   }
}
