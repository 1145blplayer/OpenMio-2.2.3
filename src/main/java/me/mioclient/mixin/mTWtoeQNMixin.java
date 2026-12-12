package me.mioclient.mixin;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.screen.slot.Slot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({HandledScreen.class})
public interface mTWtoeQNMixin {
   @Accessor("y")
   default int getY() { return 0;}

   @Accessor("x")
   default int getX() { return 0;}

   @Accessor("focusedSlot")
   default Slot mio$getFocusedSlot() { return null;}

   @Accessor("backgroundHeight")
   default int getBgHeight() { return 0;}

   @Accessor("backgroundWidth")
   default int getBgWidth() { return 0;}
}
