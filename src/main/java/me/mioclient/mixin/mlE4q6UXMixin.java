package me.mioclient.mixin;

public class mlE4q6UXMixin implements me.mioclient.mixin.DuckBorders {
    // [src-fix] signature stub regenerated from class file (decompile unavailable)
    private static final me.mioclient.module.Armor2 m$$BafPcD8AyD2MxXCHArfiCLTbqv9N7335ridGEjFLST2cJfkaaIo7O1bdEHqK9N48w9lm81dN53DiMQHFEc1fhjD2qvi4sfOxS = null;
    private static final me.mioclient.module.render.Tooltips m$$RBThGBWLNJyEvMpDnhaZ0c98JvmCnFkuakQfhAHA1TyMGgSmOqXm7t98r9DYtKkFX7MHLPNUba3shB6hbyySv82JodcY7Vb4S = null;
    private static final me.mioclient.module.player.InventoryTweaks m$$8qtmo4GCtcnkiaSRoIY546SJHBZIugwZOQUctPFYpkpWQqUVO2v6fga3nbYQHXvbu7Ytzv5gx4wIQjLqftxMcEu4cs7SBCpZc = null;
    protected net.minecraft.screen.slot.Slot focusedSlot;
    private int m$$iVFuRAgnHi2CxV6deRv8Nby0WaGkTkJSW8NBcubrjDDQ1RH6pXQ2PKrJqqfj2imWaA47vgFCl8DKwuvLBCb8Yk0iCgMmFFslj;
    private int m$$QP1nkKXdAqrK40sTFydvZusZNTgzKxMPxskK7CZm9X8APXIzUEFhDxTQe5o7kthCBprfG9JM9bg3LjcHok942TeBF3KG6ax0x;
    private int m$$DmZ8qDDTkUTq5jmy94sKb7BLAH0fu9GZZl53LaAlmSCqGRNhfqaV6TvUiXaVVGrEd8CXHYXImeXFlsOGcz36uOmDSWR1sBHkY;
    private int m$$68qnsV8FSqCewJikiTTdJQDgNAszNnyfZLVOMZZxTUuP4zo66i77V593z9xnBr9qna9ZVgLFES1aHO1vLId3zu9wmbyHSLy1x;
    private net.minecraft.screen.slot.Slot m$$VOxxPjOZrDJTvLQ6b20NvoCJzqJIwusXeHl2nPr10pKwrakXid1lh5psOuiuDJ59FoARYuvIn3j9JXXxf2d8zkmfqupm8JHSu;
    private net.minecraft.item.map.MapState m$$BZ65RmIfNTHlZVLTqiF3x3BrBHVqWNjci96p9rTkcqp5g8Ns6PKdf6DlvGRy6FZeXBK6HKN9N1nkVusc6Mo8oQYYxaFGA8Vlc;
    private int m$$mmn1FNAQv4heTEYj1Y6AX9V3HP7ijQKdxOFrpkb4dGwyUL48mbB6mJYM58GDumm2qtn6Ba6AXChcIjMHC8gQvX2vo9ROYG4ue;
    private me.mioclient.event.NoJumpDelayEvent m$$vcEvedNSKUdpCxUl8Gw3KYJ1bqLwIkAQejY5XtIFX2robfeBxmIfLAYcpYJaCQc48Enqb5dUrYcgRfxWjrXAottXty0tTZtCU;
    private static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;
    public mlE4q6UXMixin() { }
    public void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(int var0, int var1, int var2, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var3) {}
    private void m$$To3vhJ3WNHdOvPenZy6hBvuDgvoeXq6w8509uDqfBHJUZabEDFnEF0ubsZKnh9UBXReXrwigjnISrN3BxsODfNDDLhjE5DEVb(org.spongepowered.asm.mixin.injection.callback.CallbackInfo var0) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, int var1, int var2, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var3) {}
    private void m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(net.minecraft.client.gui.DrawContext var0, int var1, int var2, float var3, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var4) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(double var0, double var1, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var2) {}
    public boolean m$$OEp0YT29NNw42heIP0zmUASyxkpkgoNDAf3XefGfcuFiBO7f9sZHIryBvav7JKblNZDhvgVG6hujSvCycPiIiJ2hCkzUT8lyU(boolean var0) { return false;}
    private void m$$NtFIT6zaieEXzonXBenBHliG2woXkNgJjt4X3OkMyxQvkprFTKxt7G9OnHROZGaijRc67jurn4oNhpQ3ClXIfJPZ6vQ1PDJfh(org.spongepowered.asm.mixin.injection.invoke.arg.Args var0) {}
    private void m$$xywraAZxC3SLTK96kRMh7cNwSD2Qss427nzq1UR3Z9S4o6PGrAwjB8O8EYshNcTMnJ5qfU8pieX9vBUb7H3pYPGCsdMFmmZaL(org.spongepowered.asm.mixin.injection.invoke.arg.Args var0) {}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, net.minecraft.client.font.TextRenderer var1, java.util.List var2, java.util.Optional var3, int var4, int var5, net.minecraft.util.Identifier var6) { return false;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, net.minecraft.screen.slot.Slot var1, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var2) {}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, net.minecraft.item.ItemStack var1, int var2, int var3, int var4) { return false;}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, net.minecraft.client.font.TextRenderer var1, net.minecraft.item.ItemStack var2, int var3, int var4, java.lang.String var5, net.minecraft.screen.slot.Slot var6) { return false;}
   public boolean m$$boSDDsnld9fpfI2CRgKHgbDs8IDUChFQx4u41dIxUQqbHFB7q7U49ZQqHgtfyR92qixZIWZtzmz4QKTOg7Px7NCDSmsciXVvN() { return false;}
}
