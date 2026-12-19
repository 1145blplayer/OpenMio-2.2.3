package me.mioclient.ducks;

import net.minecraft.entity.damage.DamageSource;

public interface DuckArmor2 {
   default boolean damageSuper(DamageSource var1, float var2) {
      return true;
   }
}
