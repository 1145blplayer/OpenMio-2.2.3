package me.mioclient.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ClientPlayerEntity.class})
public interface mzw04xeLMixin {
   @Accessor("lastYawClient")
   float lastYaw();

   @Accessor("lastOnGround")
   boolean lastOnGround();
}
