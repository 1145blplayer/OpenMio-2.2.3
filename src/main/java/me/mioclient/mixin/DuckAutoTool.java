package me.mioclient.mixin;

import net.minecraft.util.math.BlockPos;

public interface DuckAutoTool {
   default float getBreakingProgress() { return 0.0f;}

   default BlockPos getCurrentBreakingBlock() { return null;}

   default void setCurrentBreakingBlock(BlockPos var1) {}

   default void setBreakingProgress(float var1) {}

   default void setBreakingBlock(boolean var1) {}

   default boolean isBreakingBlock() { return false;}
}
