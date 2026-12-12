package me.mioclient.mixin;

import net.minecraft.client.session.Session;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({Session.class})
public interface mDf9Mg3BMixin {
   @Mutable
   @Accessor("username")
   default void setUsername(String var1) {}
}
