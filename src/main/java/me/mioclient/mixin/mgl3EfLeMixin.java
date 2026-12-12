package me.mioclient.mixin;

import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.client.util.InputUtil.Type;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Type.class})
public interface mgl3EfLeMixin {
   @Accessor("map")
   default Int2ObjectMap getKeyMap() { return null;}
}
