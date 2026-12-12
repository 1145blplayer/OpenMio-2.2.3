package me.mioclient.mixin;

import net.minecraft.block.AbstractBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({AbstractBlock.class})
public interface m8ThfDQHMixin {
   @Accessor("collidable")
   default boolean isCollidable() { return false;}
}
