package me.mioclient.mixin;

public abstract class mfIHJjiNMixin implements me.mioclient.mixin.DuckObject6, me.mioclient.mixin.DuckBorders {
    // [src-fix] signature stub regenerated from class file (decompile unavailable)
    private static final me.mioclient.module.render.NoRender m$$aaBlY2kZSTnSIK1CuOck1jRFfz4npfVQgapsxmjpEOH3k3140z22GhCd9BxFH0wp65wK68VXMkP80vOeJVZORXkiMwdLCa3DZ = null;
    private static final me.mioclient.module.misc.ChatFilter m$$Ak2eHYNVXPpGK8pnbRug4YxH1DLIhPJTEbYJxGY0mpn9PkRvhXgzLebzvirC4RkacUFYgacnWBiWLqbtiUmwVe7wD2qf4mg8K = null;
    private static final me.mioclient.FireworksHelper4 m$$yDK4FTzT0i2VDZNDh5GziSLpLFnovzLlp04OMlyk2IbrNPsl5ZAX8OxCoTUJrTJ1PmqFEP1mlK8KKb9bceSGkNjoKEghmz29t = null;
    private static final me.mioclient.LogoutSpotsHelper m$$O9moVzDFftN5fRrs8mFeaispr2yW59EvwjyNQ4XMz90mYxUR017bEu7UaiqSOBcQMeVzS2x7KPBEzxFG12JkV7LnelYHuu0Bu = null;
    private java.util.List visibleMessages;
    private net.minecraft.network.message.MessageSignatureData m$$RG8NT6WebPFijbrMTAkZxU3uH0z96Dd9wMoDjQwA4DCEI9DPAQhMhEC70vFXhwJo363xsDKe4KkDWqFNLFmbjzp1GEHRJKgEV;
    private int current;
    private static boolean skip;
    private static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;
    public mfIHJjiNMixin() { }
    public void logChatMessage(net.minecraft.client.gui.hud.ChatHudLine var0) {}
    public void addVisibleMessage(net.minecraft.client.gui.hud.ChatHudLine var0) {}
    public void addMessage(net.minecraft.client.gui.hud.ChatHudLine var0) {}
    public void addMessage(net.minecraft.text.Text var0, net.minecraft.network.message.MessageSignatureData var1, net.minecraft.client.gui.hud.MessageIndicator var2) {}
    public double getChatScale() { return 0.0;}
    public int getLineHeight() { return 0;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.util.math.MatrixStack var0, int var1, int var2, net.minecraft.client.gui.hud.MessageIndicator.Icon var3) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.hud.ChatHudLine var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
    private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(net.minecraft.client.gui.hud.ChatHudLine var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
    private void m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(net.minecraft.client.gui.hud.ChatHudLine var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(java.util.List var0, int var1, java.lang.Object var2) { return false;}
    private net.minecraft.client.gui.hud.MessageIndicator m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.hud.MessageIndicator var0) { return null;}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, int var1, int var2, int var3, int var4, int var5) { return false;}
    private int m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, net.minecraft.client.font.TextRenderer var1, net.minecraft.text.OrderedText var2, int var3, int var4, int var5, com.llamalad7.mixinextras.injector.wrapoperation.Operation var6) { return 0;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, int var1, int var2, int var3, boolean var4, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var5) {}
    private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(net.minecraft.client.gui.DrawContext var0, int var1, int var2, int var3, boolean var4, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var5) {}
    private int m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(int var0) { return 0;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.text.Text var0, net.minecraft.network.message.MessageSignatureData var1, net.minecraft.client.gui.hud.MessageIndicator var2, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var3, net.minecraft.client.gui.hud.ChatHudLine var4) {}
    public int m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(int var0) { return 0;}
    public int m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(int var0) { return 0;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(boolean var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, int var1, int var2, int var3, int var4, int var5, com.llamalad7.mixinextras.injector.wrapoperation.Operation var6) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.gui.DrawContext var0, int var1, int var2, int var3, int var4, int var5, int var6, com.llamalad7.mixinextras.injector.wrapoperation.Operation var7) {}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(boolean var0, java.lang.String var1) { return false;}
    private net.minecraft.client.font.TextHandler m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.client.font.TextHandler var0) { return null;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(double var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var1) {}
    private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(double var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var1) {}
    public java.util.List getVisible() { return null;}
}
