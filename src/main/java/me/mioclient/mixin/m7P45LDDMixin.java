package me.mioclient.mixin;

import net.minecraft.block.spawner.MobSpawnerLogic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import me.mioclient.module.Delay;

@Mixin({MobSpawnerLogic.class})
public interface m7P45LDDMixin {
   @Accessor("spawnDelay")
   default int getSpawnDelay() { return 0;}
}
