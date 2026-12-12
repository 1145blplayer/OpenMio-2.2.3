package me.mioclient;

import java.lang.invoke.MethodHandles.Lookup;
import java.nio.charset.StandardCharsets;

public enum Enum_molusm {
   m$$rBya0BSQTTi845kDks6TaV1hcH1yKHFuLLu8kclWxroxyb6lTyDuAr3MgzJrglwieucZJJJDroypCtXw2ObDtj1xAoCh7wQ3O,
   m$$6r8WIChfFfjDsIbaXg1nyK7t2V5wygPkyQGUsyT6ASnCUQ2rM44fr4YseY3Q25ZAkop7zD5yK8V9y74PXeVX8r52tRf0d3GPO;

   public final int m$$stovPF2786RDr522JR7Fkci03GPTCWHdGZXvDVMR6FnACv38Q1yKXzA8RdJrV17Sqi2sf2dFEgdT6oTEmvyqGnikPWzp8iQ3w = 1 << this.ordinal();

   public static String m$$sw1fbxyZhFUMVeo27Y05qhsU4R4hsGh03QfoWciVO6WXBglOcn4d04QYTfCC1C0I3st5C5MvFXdtR2E5AG54ZMRP8EY7tGpKj(
      Lookup var0, String var1, Class var2, int var3
   ) {
      try {
         byte[] var4 = (byte[])PrefixHelper4.m$$pTTKHpSuw5J3gbHYzQW8ZInMziIWQhcirMhd9LwUvq97vxPZzeU32NE8AgigeLpbjFlUWGMACm0tMpg4JbMWmhRBiwtt8HL94(
            var3
         );
         byte[] var5 = new byte[]{-103, -121, -76, 109, -33, 95, -92, -94, -23, 38, 115, -43};

         for (int var6 = 0; var6 < var4.length; var6++) {
            var4[var6] ^= var5[var6 % 12];
         }

         return new String(var4, StandardCharsets.UTF_8);
      } catch (Throwable var7) {
         return "";
      }
   }

   public int m$$IOZdgvG6tYTfTzyaA7kP37Eh9bvRjxcEHjVNh7gnaIHmM8YiZEEyFfjYouyj1i30TFPyBeix5LK3WjImuLVSDXToMm3MsJRCZ() {
      return this.m$$stovPF2786RDr522JR7Fkci03GPTCWHdGZXvDVMR6FnACv38Q1yKXzA8RdJrV17Sqi2sf2dFEgdT6oTEmvyqGnikPWzp8iQ3w;
   }
}
