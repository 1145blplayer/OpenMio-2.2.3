package me.mioclient.mixin;

import java.util.Map;
import net.minecraft.client.texture.TextureManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({TextureManager.class})
public interface mv6OpYJxMixin {
   @Accessor("textures")
   default Map getAllTextures() { return null;}
}
