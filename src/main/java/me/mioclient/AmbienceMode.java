package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;

public enum AmbienceMode {
   m$$wQS9hTPoJFdc1N8sg8JHtJ9OdcXEqbtXm5xPsJGmdHWgIVz9r4l5SXgnALi585NdIGaK8G0O1yxUzqdMq7giIBGUbZ3voPLaJ,
   m$$ngCuoMoevwW2td5Cmr1N7DmnNDlCKeoIdH1Nu8TGdk7H3egpHUbCwwhCLkUB790l29GYe0sqmJfzoKrd2k98e0kG5hoNqb147,
   m$$zeX74wilgnfhYNrR12Ig6andwrGUeFUmVyvEqF6sxsLOV3sQ6lv3VWmHXD0adgWs2jK5WYcfsUbZHzLLHEqM6D1oBcnpvQpGs,
   m$$XCPRSM3UmDofkuMd8BLHjuVIvL1jlwmE5e3hS4KBGFkz6QJCSIfTbUHsvEArR0z0HUF6gFMVeGAI58FNfSrlK52J2e0MjSKC5;

   public static String m$$R7lTWsxl9pZfhq5bwu5zGZ19LZFQlRLfKA25WdxP4kTtgFr0WkRwGhCuCwH3pOs4xOM6VrbRTAVF0sgNTeop40ioj0TrMYfFD(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])PrefixHelper4.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{66, 25, -57, -65, 55, 24, 121, -41, -69, 32, -20, -46, -88, -37, -49};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 15];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
