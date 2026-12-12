package me.mioclient.mixin;

import net.minecraft.client.render.OutlineVertexConsumerProvider;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({OutlineVertexConsumerProvider.class})
public interface m1T5vDEQMixin {
   @Accessor("plainDrawer")
   default Immediate getParent() { return null;}
}
