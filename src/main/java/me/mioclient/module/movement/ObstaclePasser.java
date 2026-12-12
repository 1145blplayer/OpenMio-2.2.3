package me.mioclient.module.movement;

public class ObstaclePasser extends me.mioclient.module.Module {
    // [src-fix] signature stub regenerated from class file (decompile unavailable)
    public static me.mioclient.module.player.RotationLock m$$5qook8wIlISVQZUTNIcNwxtQtshu8EOYGxABrrK3QEP9l7sINy7uoZ3K16lTA0DhxsnDxN6RDmQJXVOrv045nBZFqGadhxUgw;
    public static final me.mioclient.FireworksHelper2 m$$jrtDvGv0SLvpqjnkDbfGWZYJQzbk6dFEq9hTnPbgCAsTVaNcqOBU8949PnSC9eL5rGqGRJjXPryDbW9X9AysRG6HKi6c56CJy = null;
    public static final me.mioclient.FireworksHelper m$$JT0U2eM0EUMpqJphhEzVnLDnUFNOtG5Vz7JF0JCfs4X1eIQGkD38ZivIdnvC8DKGgS9l0IAtseQNpKFBYLEkISY1u8BgX1wLm = null;
    public me.mioclient.ObstaclePasserHelper8 m$$1JLWQ9WRi3n1kGnkekaFblyGCU7N2TD7EP7LIVwH7v0tCJhqn0iqB0x3O4sUW44N4YfRyXBriy3G6MjeGERJocqJrRUP6bay6;
    public me.mioclient.api.Setting m$$1iqCwyOmsWrt1JsR8Q0kiTN57C3c8oUI52drMyrHTocCVC3RS9dtJmKVNIeGU1oLU5RDbM5SIHo4eo8q8fLZyuDLQNksWdE4r;
    public me.mioclient.api.Setting m$$3kBZ5bXYTcn6R5X0lBU0wF4qWS7t9zLw816uzM5iVPmY3DaM8igLZH7IWlj7d7FzdHPYBBCf0XkUMAYgjhpsGajgwtjU0yL9j;
    public me.mioclient.api.Setting m$$akgmIoXXyFIjDqm3I8Xeq0uOWHRuOZEPHw4ZDGFlKPaNPGGu9JmV5P5nGcfWJDO5fsxjqQp4ggmmDZr8RL3G9HiarSbRAI5FU;
    public me.mioclient.api.Setting m$$ojBqJpPsHDegzZb1fSTxs3wkLFE9L3z90TYscqsOc9JXyFJVZvXM03nVCRSTzTAPn3IMZWSqS0wCAkTmyBwchYjFlgSiwfYWP;
    public me.mioclient.SpeedHelper9 m$$kwbKsgMjvL103Y1lQlInO3wY6s5zZKtHh9kDCza9Rehav0CvvUzsqaS7me8JuC7KT5gxuxgu16wqUd7sSwwAQYG1QIzYdmbTK;
    public float m$$51ElhQGUWcJQrwWAgBifUKD3E8l5AYrcRFZC8itakM8L8Qvij6s6azKcdnDcso4ezuvGfCDcPLwCZjM6g3qH6FR7eI1xwAH26;
    public net.minecraft.util.math.BlockPos m$$MetC6uuF71edVgYXiwIOPMzQPurb6nvHoroWOdeKLTVrhJoF0gWQsFMmht4cA4vo93qdwFYM7JV8XqfVH7JqAIsUVWy8vdtvi;
    public boolean m$$gDPojGQOYDIDMgyTzwuPhOtK1hnZuwmEQsHjLwlH5WEalEVfSMr3oXSap3OfXeW7kQC5mH5lvoFTNEvSatLJsM95msjOmmxWh;
    public boolean m$$LFV8vGTAigsijUjwehxcunBm8o6SfTFTy0ZRqGxWTdQlYyHtECcNXkp2LuDWZuq3adfTZddxx6ermiaidRZFMZFbb45MoFj1j;
    public boolean m$$u04SyR7RkDRFH9TOwuuTIEswfsJryN3sv8tykcTJJxO5RZIxDp6KyGFyXW2El8EBAFPVMpOZHHxSOtTrszzmUjbN4ejKb7dm8;
    public int m$$LflLIFu9pfkFNTSMnms32MiiEa6bxD1ycriKjq4Qxkw2U7ShUs7qgNKJRPxIuY2AMicP5oPDUaVPnXJiKjvxUiULwkS5tqjzN;
    public me.mioclient.WatermarkMode m$$Su32uahtvZ5JX1wazKrtrSFEAzThHCTzzrK6qqdj0XaWWzSfNbYmC8ssTjv3dEhBQL9ibF9F1H2t31lkbKvsPF003EDf3wAXc;
    public static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;
    public static final java.lang.String[] e = null;
    public static final java.lang.String[] f = null;
    public static final long[] g = null;
    public static final java.lang.Integer[] h = null;
    public static final long[] i = null;
    public static final java.lang.Long[] j = null;
    public static final java.lang.Object[] m = null;
    public static final java.lang.String[] n = null;
    public ObstaclePasser() { }
    public static int b(int var0, long var1) { return 0;}
    public static java.lang.reflect.Method x(long var0) { return null;}
    public static java.lang.String c(int var0, int var1) { return null;}
    public static long c(int var0, long var1) { return 0L;}
    public static java.lang.Object f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.invoke.MutableCallSite var1, java.lang.String var2, java.lang.invoke.MethodType var3, java.lang.Object[] var4) { return null;}
    public static java.lang.invoke.MethodHandle f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.invoke.MutableCallSite var1, java.lang.String var2, java.lang.invoke.MethodType var3, long var4) { return null;}
    public static void f() {}
    public static java.lang.invoke.CallSite f(java.lang.invoke.MethodHandles.Lookup var0, java.lang.String var1, java.lang.invoke.MethodType var2) { return null;}
    public static java.lang.reflect.Method l(java.lang.Class var0, java.lang.String var1, java.lang.Class var2, int var3, java.lang.Class[] var4) { return null;}
    public static java.lang.reflect.Field l(java.lang.Class var0, java.lang.String var1, java.lang.Class var2) { return null;}
    public static net.minecraft.util.InvalidIdentifierException a(net.minecraft.util.InvalidIdentifierException var0) { return null;}
    public static java.lang.reflect.Method k(java.lang.Class var0, java.lang.String var1, java.lang.Class var2, int var3, java.lang.Class[] var4) { return null;}
    public static java.lang.reflect.Field k(java.lang.Class var0, java.lang.String var1, java.lang.Class var2) { return null;}
    public static java.lang.Class v(long var0) { return null;}
    public static java.lang.reflect.Field w(long var0) { return null;}
    public static int u(long var0) { return 0;}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(me.mioclient.event.FastFallEvent3 var0) {}
    public void m$$zuygEX3RyGt3VlqW38nhmw8TCwaq1BeiOyLA3j6XAbvXIoeC3N2X8wU8ldfYs0j6jwg2Tjra3LXe7wUZLEEazqs6nC0X8W9F8(me.mioclient.event.ModuleListEvent var0) {}
    public void m$$VNUxFdmTkySgC55SUm8AuE43GkoYdtoEdVCYZ8rZWUZMa5Mi3mcSOtw0aV4xhExsIlyZfemYIoxfdc4tghJwIOe7MEV6NfTGW(Object var0) {}
    public boolean m$$4FAokTXXR8nWu92toAzx0g12o6O5NO6AyWqN0fAn5kgJImO2sgBmbd1KAAsku652VFfLNmHhooNlcblVEOeDDzY72RetYEARt(int var0) { return false;}
    public double m$$3p7t07HFfQhhPeIzo51Vrab0JGrwd73SFr7EoQwxr1Mfye8wukWbKzL1WDMjaVxhZRFes7nnqRkUFwpugSRswrnx4a7uuTY3T(net.minecraft.util.math.Vec3d var0, net.minecraft.util.math.Vec3d var1, int var2) { return 0.0;}
    public float m$$H0dofC6i8YL1T7EMLSCVr8Ydy8GyPJBYnVdSoq6ICGlBb0G2mFnwcO2WC8c6R1T6MGCeWw37tS1aDOgTIti2YKMJqMxI9iGzy(int var0) { return 0.0f;}
    public boolean m$$CkmrjugZTWgwaUGkXJfbcJxmtWOHZuPhohw29euJK5SgYpUajRNvAvlrmVT8iy4njGLGvsztylD4P1GjkDctvXalbx2GReWDh(int var0) { return false;}
    public static java.lang.String m$$Xo87xbmSFXCn2veAv53XYA8Nwt8PTRwBIknSjYUDqrICEFhnip3gkqPq8MCqzO1Vf46biSRNOqn56Xk3gcpDVwOurBT4mRWaw(java.lang.invoke.MethodHandles.Lookup var0, java.lang.String var1, java.lang.Class var2, int var3) { return null;}
    public boolean m$$XGPkO4LKg0mVhaXszis4jSXpWJPtFNY26r4SpO5ceHrLxEXAbZUQFuHriXqgPKdQih4398RT5UXVTr6DnXB5PtTK5SYqSXMxt(int var0) { return false;}
    public void m$$AByUdULr6f1MLAUVbYkWL47pABaTSXKYJF6xeqD4iWbq7P20jejekqKFg5wfsP5KNbUtRSIoK5ZZDNcQjqmU4hlFPjDV1Nip6(int var0) {}
    public boolean m$$3IvQANI4ws1oIka1Y3O7RyNpnHj7i7KWSR2VEVY6PKnLKFRFVjlUALMKki4oVvGETw64AmEOmMpU4bG6qE873LlAyBueWS3ao(int var0) { return false;}
    public void m$$GxF7altroRJyDONMdl6MrKhinxy4XwEBpSLZi1IR0ZKCWK6rxRMshx6PpLsITe5rGHo4JJdYvW1rNPI3DBNpb58RMmY9P5QG7(int var0) {}
    public boolean m$$Ls2DTbOUbFr0ICMj0DMx2hhjrOxDlmJ2bSSBNvT53qqCK91FynpwK0f6xvw9O6Q2N4nuMRu1hvdy7GV47thGwI3Ru6i2YcsX8(int var0) { return false;}
    public net.minecraft.util.math.Vec3d m$$nGoOg8gnFNcW44nOTRgqpZwH003DZBtFMDrAb6o2bwdqDKnoFnPIuNFThnSalkOIa5M5WmsBX8gzBV8sPuwPgHjE1Imx0T7GN(float var0, int var1) { return null;}
    public void onDisable() {}
    public void onEnable() {}
}
