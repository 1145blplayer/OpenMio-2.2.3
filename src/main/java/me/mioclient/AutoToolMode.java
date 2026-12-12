package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;
import me.mioclient.module.combat.AutoMine;

public enum AutoToolMode {
   AutoMine,
   AutoToolHelper3;

   public static String m$$qFA0GlZAJvD3kE9mufGyQXnBcSzsXVldFtcnTaIgZKcpeFRPq5jtmRlCupJO51715FsiSFSjcPTWGLFmmxheqdUnEh6uOId0w(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])PrefixHelper4.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-59, 68, 61, -77, -21, 115, 102, -81};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 8];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
