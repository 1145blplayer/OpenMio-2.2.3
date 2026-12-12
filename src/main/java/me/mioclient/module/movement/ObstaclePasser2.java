package me.mioclient.module.movement;

public class ObstaclePasser2 extends me.mioclient.module.Module {
    // [src-fix] signature stub regenerated from class file (decompile unavailable)
    public me.mioclient.api.Setting m$$d9jIfZJVzFp1uRy25gOZbhrSqHFfdvc0E0SnAatX73ARz2WEAQ2fKoAY1OfefVgWMpAVouezFWjP7lYt2hufXKfDaLSa6sP9N;
    public me.mioclient.api.Setting m$$YjNmw9cruKWkXSM1WOelSbIuNOAfsjg59nMBrOi7mrWqlyjzJUVY1dglyigG3v4kz63x77VVtFuQam7W4BiteqJTs6dNYXJHo;
    public me.mioclient.api.Setting m$$wvw1JPbH0eJyzcKCRrTPFAivmUddSjFUsKlTCqwIVoduY3014KvcIPHRrmaXGYXKPZNwJ4NP7qZwAo73UjBWZDBwOgR2E0q9c;
    public me.mioclient.api.Setting m$$vVZ9K08Ae5TTFPBmpTWtCksvhRSsb5f9i87IVuHwj9s91jT2c0jdVS2j0j7hfPE3mfldMxHlZVcktDuoyG5HalBx674cOGIzv;
    public me.mioclient.api.Setting m$$TVKiOpSo2HLvsCxJfqkAofRPEWhxntjW1afaF2RjpMrCASzsZeB5qYXjEbF7vzDHZgyl02gvREAoxgjDoW1nUvEHrIyKJVRLR;
    public me.mioclient.api.Setting m$$XOmFgrtXwLm4YJ1PR1AZG3rFLq4Qp8OjqeNVBq4M1OFI7Em03UMeDQFWucPdAkb3tRHbxOp6Ppanc0z3E2kveNUdsDcoiAskY;
    public me.mioclient.api.Setting m$$CZHSBS2MArUBVyTUtwJtDvL1VrcCACXWFt1qlk21TY4akZ1QLCu0ygCD2PBySKjXgZ79DwWbLCoefFCkFh6VElzr48W6EQneI;
    public static me.mioclient.module.combat.FeetPlace m$$b0LRkUBAQDdzDKLwlujEchvDXomCh6RjRZ9hhtn55kjtzsam5ZMCTxYRZNbjIpsK6DLfnoAvgcl0OuxBu0DJtj3EHoRAdz95X;
    public static me.mioclient.UtilHelper192 m$$7d8BW1JXLw0dfr8fKErLpPKVba9rla5ohCkGT9gXN4ZWzkboc7xi8jHPeAr6zYb7k5Gqr7NtwuSyWLHvvtjdJlllAtp3uYvzU;
    public java.util.Queue m$$IsLv4zlllmBUIpdry4k1JtEl7hRCsjGlzVcHyNsCIVGEGbM8MJ1EEdoQuqZcoJVXSK8rLC6WrPw38tSRJxHtthyKqkuzpwJP3;
    public me.mioclient.UtilHelper107 m$$YqFJ48aQkQ6QUT1MBaFf57cgfiXIiicfSvrxTOU2guHMdiXOvp0vRAQSa3QuQcs2mYmuIkbpkPY8OYagggR5nmz5t4c86yrwn;
    public net.minecraft.network.packet.s2c.play.PlayerPositionLookS2CPacket m$$xUafwKRg2wv9DUhxI0gJUMFcRvHJqjl1mGL8zE9h6GVMEDvB8pdXKsMzGsTs1vgfcuElUR2HNRd2GcLilQQlG8fgejELER3U4;
    public boolean m$$NJ4Of72W7n4MxhY92szWpysqR3BsmJlNYT0b6z2fBlPuyMb7S0G5gnNR5atEdd9PO8dyUnSYx00aPcY16kZpULr001kBXnb81;
    public boolean m$$3Z5yJ0St2Uiwxz2rY1iyK7EQVzc4mHn9IrYOrEvTv1ZZZJP75FYMs5ieIa0QafAN7iOTSflsDgppTfA3Mx5wcGG8Q9dXYaWb5;
    public net.minecraft.util.math.Vec3d m$$2APbZ4PhNR76R1ANeV2ytMrQg73SPzBcZ3HWhD7obhkhkau42naijfVcOg86rLcFPqZejvQbU2tc9wU1pzuGe74PNquktkHGu;
    public net.minecraft.util.math.Vec3d m$$7vQEgAJ8QIf9IJXlCYDOUBBRupOK3h5zth9E05pjzcHlMDSgpZ4WjrrmAMFomRlSVYspLzvP3g9YjyU9VKkpFWvkbHVUlVTPn;
    public static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;
    public static final java.lang.String[] e = null;
    public static final java.lang.String[] f = null;
    public static final long[] g = null;
    public static final java.lang.Integer[] h = null;
    public static final long[] i = null;
    public static final java.lang.Long[] j = null;
    public static final java.lang.Object[] m = null;
    public static final java.lang.String[] n = null;
    public ObstaclePasser2() { }
    public static int b(int var0, long var1) { return 0;}
    public static java.lang.reflect.Method x(long var0) { return null;}
    public static java.lang.String c(int var0, int var1) { return null;}
    public static long c(int var0, long var1) { return 0L;}
    public static void f() {}
    public static java.lang.invoke.CallSite f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.String var1, java.lang.invoke.MethodType var2) { return null;}
    public static java.lang.invoke.MethodHandle f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.invoke.MutableCallSite var1, java.lang.String var2, java.lang.invoke.MethodType var3, long var4) { return null;}
    public static java.lang.Object f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.invoke.MutableCallSite var1, java.lang.String var2, java.lang.invoke.MethodType var3, java.lang.Object[] var4) { return null;}
    public static java.lang.reflect.Field l(java.lang.Class var0, java.lang.String var1, java.lang.Class var2) { return null;}
    public static java.lang.reflect.Method l(java.lang.Class var0, java.lang.String var1, java.lang.Class var2, int var3, java.lang.Class[] var4) { return null;}
    public static net.minecraft.util.InvalidIdentifierException a(net.minecraft.util.InvalidIdentifierException var0) { return null;}
    public static java.lang.reflect.Method k(java.lang.Class var0, java.lang.String var1, java.lang.Class var2, int var3, java.lang.Class[] var4) { return null;}
    public static java.lang.reflect.Field k(java.lang.Class var0, java.lang.String var1, java.lang.Class var2) { return null;}
    public static java.lang.Class v(long var0) { return null;}
    public static java.lang.reflect.Field w(long var0) { return null;}
    public static int u(long var0) { return 0;}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(me.mioclient.event.AntiSpamEvent var0) {}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(me.mioclient.event.Event1 var0) {}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(Object var0) {}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(me.mioclient.event.ModuleListEvent var0) {}
    public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(Object var0) {}
    public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(Object var0) {}
    public void m$$U07Rr2ofjRcmUA6QhPzXslXNOFufwtMiGJG8TZchIFZaWxl3hMhO2YZrsAsNAVIaRCanwYWuiNYgWd6uEu76NduHoJDwCl2Hk(me.mioclient.event.TickHookPreEvent var0) {}
    public void onToggle() {}
    public void onDisable() {}
    public static java.lang.String m$$gIGLRTHb3zlFEaBte6tYvoUhfes3Hs2OTonY6GhXAx1OpWdDPez5AXhSkE3OWcLOK4FK9Z9c6LSmRz1QTh0Lk2Kcx0izk4VI0(java.lang.invoke.MethodHandles.Lookup var0, java.lang.String var1, java.lang.Class var2, int var3) { return null;}
    public void m$$Zvx4LYaHLinf1RmYfN72IATGu4x1Up8SZG4UwT4XjlrCszVCn4wyWsNJNRIQWfZM5uRbdCZhmBLqzjfgpnZoCc5FnXHMBz1Sz(int var0) {}
}
