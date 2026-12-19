package me.mioclient.ducks;

import net.minecraft.network.message.MessageSignatureData;
import net.minecraft.text.OrderedText;
import me.mioclient.NotificationsHelper2;

public interface DuckObject3 {
   default MessageSignatureData getSignature() { return null;}

   default OrderedText getContent() { return null;}

   default NotificationsHelper2 getProgress() { return null;}

   default void setSignature(MessageSignatureData var1) {}

   default long mio$getAddTime() { return 0L;}

   default void setContent(OrderedText var1) {}

   default void mio$setAddTime(long var1) {}
}
