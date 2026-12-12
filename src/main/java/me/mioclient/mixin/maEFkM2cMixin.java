package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({SuggestionWindow.class})
public interface maEFkM2cMixin {
   @Accessor("completed")
   boolean isCompleted();

   @Accessor("typedText")
   String getTypedText();

   @Accessor("selection")
   int getSelection();
}
