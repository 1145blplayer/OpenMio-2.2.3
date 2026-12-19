package me.mioclient.mixin;

import com.mojang.brigadier.ParseResults;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatInputSuggestor.SuggestionWindow;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({ChatInputSuggestor.class})
public interface mXqzMkFtMixin {
   @Accessor("window")
   SuggestionWindow getWindow();

   @Accessor("parse")
   ParseResults getParse();

   @Accessor("pendingSuggestions")
   CompletableFuture getSuggestion();
}
