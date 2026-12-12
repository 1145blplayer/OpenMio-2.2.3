package me.mioclient.mixin;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({FireworkRocketEntity.class})
public interface MixinLivingEntity {
   @Accessor("life")
   default void setLife(int var1) {}

   @Accessor("life")
   default int getLife() { return 0;}

   @Accessor("lifeTime")
   default int getLifeTime() { return 0;}

   @Accessor("shooter")
   default LivingEntity mio$getShooter() { return null;}
}
