package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ingame.MerchantScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MerchantScreen.class})
public interface mLqZXWVZMixin {
   @Accessor("selectedIndex")
   default void mio$setSelected(int var1) {}

   @Invoker("syncRecipeIndex")
   default void mio$syncRecipe() {}
}
