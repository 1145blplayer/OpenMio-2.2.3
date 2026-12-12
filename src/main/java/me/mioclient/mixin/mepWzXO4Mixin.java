package me.mioclient.mixin;

import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({EntityStatusS2CPacket.class})
public interface mepWzXO4Mixin {
   @Accessor("entityId")
   default int getId() { return 0;}
}
