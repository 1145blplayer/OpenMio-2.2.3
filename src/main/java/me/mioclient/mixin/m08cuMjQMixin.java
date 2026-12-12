package me.mioclient.mixin;

import java.util.List;
import net.minecraft.client.gui.Element;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Screen.class})
public interface m08cuMjQMixin {
   @Invoker("addDrawableChild")
   default Element addDrawableChildHook(Element var1) { return null;}

   @Accessor
   default void setDrawables(List var1) {}

   @Accessor
   default List getDrawables() { return null;}
}
