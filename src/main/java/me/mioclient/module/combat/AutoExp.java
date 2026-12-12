package me.mioclient.module.combat;

public class AutoExp extends me.mioclient.module.Module {
    // [src-fix] signature stub regenerated from class file (decompile unavailable)
    public static final net.minecraft.util.math.Vec2f[] m$$sYqWRAdRFW3iwkauiigNIBQRHGosCQ2QfV07sWbVbV4zu8dw3lP1ouTedpcfJ4rmniUDRTB4rvE1bgesq3QRdHpz8Aq7bMbPH = null;
    public me.mioclient.api.Setting m$$tNm0iImpkBny8QnrzRlArlSvxuM48Dl4inb899f4g2LSxnKuIJ4rzB5MQDxasgfjwD9z6OM9b4EjrkEdYyVS7igWt30Aahhzc;
    public me.mioclient.api.Setting m$$9ttH2Y2DtJokZbo8x0BYUylFDzk6LUi9EFmEySUGoXwpk376g04BDvd3OeU7MJhS7PPDASEkZjjUogif1lDzU1dpSOj9n0H8y;
    public me.mioclient.api.Setting m$$RRIT7tdOTD1XLKLdCh8NwZmfDuBwieF8kHTel8syxOwEz7S0divjsxKCj6qEbS6RRUBv3PaW7RyGEitrWY9ZpPGcrwH9JTtQl;
    public me.mioclient.api.Setting m$$oe69qXMaFY8KGDTyzX8O0fKusbAofIyf8LNWlZmpn83Jns2Dl79ICi1Lk1ErcO0nuLmafsPUBip5T7IBpvJyY1De2SFMRmkFD;
    public me.mioclient.api.Setting m$$2A4SzCHJtd5waEpKQ21arUgjwHUMU5cMKLcoDDtVxw4SYRGKQBO09cVSEyd1vbtBZ55ZLiBn7uRNg5umogSyXa1v94XNujlLH;
    public me.mioclient.api.Setting m$$yi2OFolVuvPnUVlaX5Pmto03dgKdWIarmR5z3rfN2jlU6rN5NKnfv0BbwucqX3xst1Nu2H1QWPrBMJ3p5EDu4vT4APl4OyXex;
    public me.mioclient.api.Setting m$$S44W0TbL00yx4JfFlK0oEH9juQiPHQt0gHXXAFMnzot9XVOjzHjNmSLhbsHbxBDTGTdmkKn9J9heEDO404ht0kh3QKVgLhEjY;
    public me.mioclient.api.Setting m$$1HmqC2eTAuPZPugFIdMl4Okm71KXoFmzcdrHvtH9AZiFOQ6bQYIYdsTlzraeeBzWXIUsJVkmN8Ze3yMLL9O96mlypjJgXPXNu;
    public me.mioclient.api.Setting m$$WKRRgeR3tRbzlkV8n01TGkv3qrMU5JTZdtvfi2DGHP0pAoEQzfvxHS4JqugpOvVyexC7DnPsZCgOpsD604LxvpjXoz3FLIC43;
    public me.mioclient.api.Setting m$$el41K7ICsTMCQzq7PH57AsxVB95TcTxuhbFF3xMCrlpQuvyPQoZ6gu1fnlVCSv4w2SfF9kz3l0nQkJUAj4WVKr0tJeq77eCJK;
    public me.mioclient.api.Setting m$$XtNinPwctiSPQCreF25QAQjCx4BKIhO6buyJa9qWHajfEYi24Zs0RvfQ1CSFXgfVIcTdc0eCiu6TaitvLtTVb7snaifelrltQ;
    public me.mioclient.api.Setting m$$WaeyQFXM3BTC5vW3HdWblsB15JOSe9pfhe1EnIXn8ub1E4xHlxZBCpynInoU5lcYYwv3cu6kTIRTEKnZHwn0baVMFsxygniha;
    public me.mioclient.SpeedHelper9 m$$fZO8OZ4LoZuhQt3AcdSwqK0sfjESeuDxGOFswADBVHHSeNWFin0WyH4rHSPmOvQi2DDaIWm5s2RM4vrYL362HvCRKnnurVaJs;
    public int m$$vKqW7bt1z8UMggHRQovCVRr5ZxKJuYXmHW34R7QFGlXrqGVc7Ll4jYUYbMrGCdRJQm0sReVStyJa3uKMWQiPDyPdcdFrDbQkq;
    public float[] m$$AK8Bi5MsNi4Pnrs1gpBiO3XCna2apWK8jACi8vXfPBY4DcRjrfF2FgkRmVLvgKGcq9tKj8Hc2yksL2e7l0pdxzYXdYyeq9oea;
    public static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;
    public static final java.lang.String[] e = null;
    public static final java.lang.String[] f = null;
    public static final long[] g = null;
    public static final java.lang.Integer[] h = null;
    public static final long[] i = null;
    public static final java.lang.Long[] j = null;
    public static final java.lang.Object[] m = null;
    public static final java.lang.String[] n = null;
    public AutoExp() { }
    public static int b(int var0, long var1) { return 0;}
    public static java.lang.reflect.Method x(long var0) { return null;}
    public static java.lang.String c(int var0, int var1) { return null;}
    public static long c(int var0, long var1) { return 0L;}
    public static void f() {}
    public static java.lang.Object f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.invoke.MutableCallSite var1, java.lang.String var2, java.lang.invoke.MethodType var3, java.lang.Object[] var4) { return null;}
    public static java.lang.invoke.CallSite f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.String var1, java.lang.invoke.MethodType var2) { return null;}
    public static java.lang.invoke.MethodHandle f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.invoke.MutableCallSite var1, java.lang.String var2, java.lang.invoke.MethodType var3, long var4) { return null;}
    public static java.lang.reflect.Method l(java.lang.Class var0, java.lang.String var1, java.lang.Class var2, int var3, java.lang.Class[] var4) { return null;}
    public static java.lang.reflect.Field l(java.lang.Class var0, java.lang.String var1, java.lang.Class var2) { return null;}
    public static net.minecraft.util.InvalidIdentifierException a(net.minecraft.util.InvalidIdentifierException var0) { return null;}
    public static java.lang.reflect.Field k(java.lang.Class var0, java.lang.String var1, java.lang.Class var2) { return null;}
    public static java.lang.reflect.Method k(java.lang.Class var0, java.lang.String var1, java.lang.Class var2, int var3, java.lang.Class[] var4) { return null;}
    public static java.lang.Class v(long var0) { return null;}
    public static java.lang.reflect.Field w(long var0) { return null;}
    public static int u(long var0) { return 0;}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Object var0) {}
    public static java.lang.String m$$4MqIfxeIMm7GhfhxNIfDNY7Hs9o4jhAEpd8fcf5PliBZC9lnEkE60elyG0zi2C7bczYtc1lZsCgxkdBytfr5IQA6SE2ORSqb2(java.lang.invoke.MethodHandles.Lookup var0, java.lang.String var1, java.lang.Class var2, int var3) { return null;}
    public net.minecraft.util.hit.HitResult m$$02HvsQoTvlnydRVIW36DOf6IhnOfidT08XwqgDPPCZ2Wtgkecu728WgtTm98aq9fJSSTUWNTNQhmlG5n6sGg1XkvY5K4DiROq(float var0) { return null;}
    public boolean m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(net.minecraft.util.hit.HitResult var0, int var1) { return false;}
    public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(net.minecraft.util.Hand var0, net.minecraft.util.hit.BlockHitResult var1, int var2) {}
    public void m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(me.mioclient.event.AutoToolEvent var0) {}
    public void m$$RNsrWst7yAKMYKwpXYjjrYCF7BTC277WfK5cGU0p9qBzCp4ZE7ez02R6bq1lqp6vFKFlaek80XCHYdJ6DBOGMVriozri7vyQG(float[] var0, int var1) {}
    public net.minecraft.util.hit.HitResult m$$6fJZp9jdNDT0KjYdk0BomWa7i4ZYhmnBUwzzPxgVyIzMJiF6knxsrEudeckPQxXuwQTguWnqDttBwlOJTMJ2PvMeg7zvGRm7Q(float var0, float var1) { return null;}
    public net.minecraft.util.hit.HitResult m$$0a6satRcVmfiZwanl0RgzcMCb0erhZREX3tKsob6XE1D4QKMc68LuPqxPdhcvQymN439ibhFWuDkCK4ezfpJrVIkGLaGWuoTq(float var0, float var1, int var2) { return null;}
}
