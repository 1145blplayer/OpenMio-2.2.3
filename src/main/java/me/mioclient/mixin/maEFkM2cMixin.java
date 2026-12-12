package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({SuggestionWindow.class})
public interface maEFkM2cMixin {
   @Accessor("completed")
   default boolean isCompleted() { return false;}

   @Accessor("typedText")
   default String getTypedText() { return null;}

   @Accessor("selection")
   default int getSelection() { return 0;}
}
