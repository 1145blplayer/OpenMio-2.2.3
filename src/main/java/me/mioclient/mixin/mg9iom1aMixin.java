package me.mioclient.mixin;

import net.minecraft.client.network.PendingUpdateManager;
import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientWorld.class})
public interface mg9iom1aMixin {
   @Accessor("pendingUpdateManager")
   default PendingUpdateManager getPendingUpdateManager() { return null;}
}
