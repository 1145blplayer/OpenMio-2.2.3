package me.mioclient;

import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import me.mioclient.event.Event9;
import me.mioclient.event.GetStatusEffectEvent;
import me.mioclient.event.SprintUpdateEvent;
import me.mioclient.event.TickHookPreEvent;

public final class TracersHelper3 {
   public MatrixStack TickHookPreEvent;
   public Color SprintUpdateEvent;
   public Color GetStatusEffectEvent;
   public float Event9;
   public boolean FireworksHelper3;
   public static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;

   public void ModuleListHelper7(MatrixStack var1) {
      this.TickHookPreEvent = var1;
   }

   public MatrixStack CryptoHelper2() {
      return this.TickHookPreEvent;
   }

   public void TotemsHelper(boolean var1) {
      this.FireworksHelper3 = var1;
   }

   public void ESPHelper8(Color var1) {
      this.GetStatusEffectEvent = var1;
   }

   public void PrefixHelper8(float var1) {
      this.Event9 = var1;
   }

   public boolean m$$W31A7r869w0tnOeAR5d4ZjdJ8Gu3GCCgLWP1VpIreV0aVCKl4I2HccHp5L4qAFk3FOlruaeWzvESXI3CQqoMdhUypgruVmVgs() {
      return this.FireworksHelper3;
   }

   public Color m$$wQy3lg9vnG0KvkKlZ8hqLZ5eODT6oJtS1VprDZdOXUZ3Cx2EC78OZ6BtKHv8BipPVcYByxexXFcRXppHWz2Y0eeYyLjaPqlvY() {
      return this.GetStatusEffectEvent;
   }

   public Color UtilHelper204() {
      return this.SprintUpdateEvent;
   }

   public void ESPHelper(Color var1) {
      this.SprintUpdateEvent = var1;
   }

   public float UtilHelper108() {
      if (this.Event9 <= 0.0F) {
         this.Event9 = 1.0F;
      }

      return this.Event9;
   }

   public boolean UtilHelper197() {
      return this.GetStatusEffectEvent != null
         && this.GetStatusEffectEvent.getAlpha() > 0;
   }

   public boolean UtilHelper193() {
      return this.SprintUpdateEvent != null
         && this.SprintUpdateEvent.getAlpha() > 0;
   }
}
