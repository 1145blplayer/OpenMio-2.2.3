package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;

public enum PrefixMode {
   m$$F8mi6y2HdiUVH2WUpvqIzYWcVoMCgF0PhTVHzZJycoMWaRHvCr3H2WIYwnN21JTwTtX31GVopvQCuFcL5yB9SkjxYeyHHdFhu,
   m$$sRbf8V0rwocH7n5F0XY6zAVO5C49KlzJGEi9g0sCKbYLtsUHX1SM9D4qnZVxcrey2l7snOakbvdcdqxDTpZYSmW4kTFN6M3Ml;

   public static String m$$BzFYBor6Mjk3eJCWYs32gvmnODBdJDP3We3QA1Butbu52brBvNyo8VMjDmgVTqclqM2UsHWGYWLtEB7HA7UdECxLmq82Ahd0s(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])PrefixHelper4.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-64, 66, 104, 14, 85, 126, -90, 51, 57, 98, -20, 73};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }
}
