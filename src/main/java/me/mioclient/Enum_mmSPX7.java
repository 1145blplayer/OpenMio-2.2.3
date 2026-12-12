package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;

public enum Enum_mmSPX7 {
   m$$mb5OlGvQTGpqxw6bglwd5gwzyhPvtwBgmhu8GYW3wluMeP3kqNhDYyfHVDXM2bHZ8TbTU1Vu6PLD0ruJWaZm50K4qzerMk9Uh,
   m$$Q8LRG9EiekHzQYQJkB7iNCng2Okq7r1MaYwvrGzbg9pzU1DraiJUWF00kxCpBbX3cLw2ZEoWgOwjBHeQuvmX6PZ5nHAWbJO7z;

   public static String m$$3yn118Q9thHrFErufs9z6R1IZOnp7lMHsIrAWN6mvcJfzKtyTXlMDgFcRTiumRlSg5Ke2iK4gQTrJIGhQXC00k7sNGgY2NcGL(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])PrefixHelper4.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-70, 65, 66, -48, 92, 25, -121, 63, 89};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 9];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
