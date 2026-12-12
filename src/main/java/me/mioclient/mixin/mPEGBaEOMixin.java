package me.mioclient.mixin;

import java.util.OptionalLong;
import net.minecraft.world.dimension.DimensionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({DimensionType.class})
public interface mPEGBaEOMixin {
   @Accessor("fixedTime")
   @Mutable
   default void mio$setFixedTime(OptionalLong var1) {}
}
