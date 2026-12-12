package me.mioclient.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ClientPlayerInteractionManager.class})
public interface mpicqd9GMixin {
   @Invoker("syncSelectedSlot")
   default void sync() {}
}
