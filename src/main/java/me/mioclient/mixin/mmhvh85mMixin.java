package me.mioclient.mixin;

public abstract class mmhvh85mMixin extends net.minecraft.entity.Entity implements me.mioclient.mixin.DuckFastFall {
    // [src-fix] signature stub regenerated from class file (decompile unavailable)
    private int jumpingCooldown;
    private me.mioclient.UtilHelper229 m$$N412H07IafE9zLoJ1mWN61MZ5nSFs650IipuGltuDOeLdZgFqRiGc5xPGsNM9iJVNxIfOgujem5J4kzsE9NR0Ju3uP5N4NZm7;
    private me.mioclient.event.FlightEvent m$$NgFs7hcxUI7N06BV9oOVeofUPo3WEq3xfns0tB7GGPJyjQ4tgrlGZAyiYPyNAJuwssYzZuVc6qN98S292dAZt5Z2G3raqZDcd;
    private boolean m$$HBMNY6qD0VhX5INlLE0gbpbXn4LKk9QCfAIMnMKg52cqRBdVKFPLaE507eDpKnEwub5kBP7Y0Qe0pckX9unEJ0q08K5QQl9TI;
    private boolean m$$PuyggCM2X8HsXkuPN0yii5O72tDQfA4ARD0z5rfx80f94wThoRXpDny1bQlabtSiUYf3PDoXrj7LUqMY4ST3aztXHa4qeGQ3z;
    private float m$$yjT0gwMW9MmLxd8qUwalMR670uad7q40COQs9Wlq6x73I7lXu3f6XwTLQJtbWmc09hTbcre5CLUWZMtvZtNvcKOO6AEl8tzdc;
    private float m$$HWOrDG1HiPLhZw3jSfd0oxxaEWZvdjabKu7E0Q0HreRrpy73PHHGXl43FCQlO7CIwgkEqv0BKfd5VYr7Pdl8U6pCc5CJlEzqS;
    private long m$$mbBe7E2tRsEF4EMRhGORhln7Abx79NMX2pKb8KQRmyAGhNRvQSE8ypZ3OAnVRmzKcQjKu5GdrFTT9jejPAqykpSRwtxVq4Ymb;
    private static me.mioclient.FireworksHelper efly;
    private static me.mioclient.module.movement.NoJumpDelay m$$xR8fdWn9zYGJGIHZIUIJhKbIk8c0QGJQMjQcLsIVzBu9Lpf57BNW0GIQjau7wmHiviCAXCxhuU3JHuWhCEjs1fzwzy2HlZvAZ;
    private static me.mioclient.module.movement.Jesus2 jesus;
    private static me.mioclient.module.player.Scaffold swing;
    private static final me.mioclient.module.movement.Speed m$$rCRLtl0PFXapgVqgreQamx3n4n77n8s6JZqAGqGI12JjfecX38MNgoRhc8atvch74vKylhm68RcTTAayH2Ol6KZnbsHGNGwmi = null;
    private static final me.mioclient.module.movement.Fireworks m$$vOER7aAcoe5mTtjzceBJJTh2adOOONcDBAtSOiIA8cr9uzRh9MsxgtQ2MqVVPC0tk42kWuE7yPC026nbZXw6qfUiKSZzAxZRd = null;
    private static final me.mioclient.module.combat.Blocker m$$2A9hgGWVGy5mZnVXd5btscSXylXszIx1ArYZutp6RXaAH1EJe8UgQELZsw7YStCoRsGiK5FlPs07oxKbKAyaWlAGJP7MZpXlc = null;
    private static final me.mioclient.module.movement.HighJump m$$yjCVZcCt6yxJspwcDIRUm4MqtXo5JenJhw9IyMEm1YvWpRoXrc5iYsxSxqCGwLEBi4wQs4GB8itigwfqDQiAfifsxkmoSZmKL = null;
    private static int _u0101__u0201__u0301__u0401__u0601__u0701__u0801__u0901__u0A01__u0B01__u0E01__u0F01__u1001__u1101__u1201__u1301__u1401__u1501__u1601__u1701__u1801__u1901__u1A01__u1B01__u1C01__u1D01__u1E01__u1F01__u2101__u2201__u2301__u2401__u2501__u2701__u2801__u2901__u2A01__u2B01__u2C01__u2D01__u2E01__u2F01__u3001__u3101__u3201__u3301__u3401__u3501__u3601__u3701__u3801__u3901__u3A01__u3B01__u3C01__u3D01__u3E01__u3F01__u4001__u4101__u4201__u4301__u4401__u4501__u4601__u4701__u4801__u4901__u4A01__u4B01__u4C01__u4D01__u4E01__u4F01__u5001__u5101__u5201__u5301__u5401__u5501__u5601__u5701__u5801__u5901__u5A01__u5B01__u5C01__u5D01__u5E01__u5F01__u6001__u6101__u6201__u6301__u6401__u6501__u6601__u6701__u6801__u6901__u6A01__u6B01__u6C01__u6D01__u6E01__u6F01__u7001__u7101__u7201__u7301__u7401__u7501__u7601__u7701__u7801__u7901__u7A01__u7B01__u7C01__u7D01__u7E01__u7F01__u8001__u8101__u8201__u8301__u8401__u8501__u8601__u8701__u8801__u8901__u8A01__u8B01__u8C01__u8D01__u8E01__u8F01__u9001__u9101__u9201__u9301__u9401__u9501__u9601__u9701__u9801__u9901__u9A01__u9B01__u9C01__u9D01__u9E01__u9F01__uA001__uA101__uA201__uA301__uA401__uA501__uA601__uA701__uA801__uA901__uAA01__uAB01__uAC01__uAD01__uAE01__uAF01__uB001__uB101__uB201__uB301__uB401__uB501__uB601__uB701__uB801__uB901__uBA01__uBB01__uBC01__uBD01_;
    public mmhvh85mMixin(net.minecraft.entity.EntityType var0, net.minecraft.world.World var1) { super(null, null); }
    public float getYaw(float var0) { return 0.0f;}
    public void setBodyYaw(float var0) {}
    private void m$$zdzs89YFekBv8KLGae1MVDQVoFjk0F54IA5Y9iRtDbmE451u5jlwHwpccmDRAQwtimiOdEtwCyvBAkHmMUND2L6XupLm3aIk9(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var0) {}
    private void m$$9vFcpqa5eflTL0srBkFm1bU8MypCAaM5v14ItjdillmOT6Gglf4WzP03KAcJZpQ9VHDpKjp1jdtAMWZogLj82wQy1haS76Knc(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var0) {}
    private void m$$Bt2WCJQeHB4TyQsfZ992xBi26LbuV49cmrW6MFWw9l1Egjv10qEiHq87PKmGfmR1VNpWkJ6EsNCj7kXVm13P8hfE82mIMwLjf(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var0) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.util.math.Vec3d var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
    private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(net.minecraft.util.math.Vec3d var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
    private float m$$NtFIT6zaieEXzonXBenBHliG2woXkNgJjt4X3OkMyxQvkprFTKxt7G9OnHROZGaijRc67jurn4oNhpQ3ClXIfJPZ6vQ1PDJfh(float var0) { return 0.0f;}
    public void setServerSideDead(boolean var0) {}
    public boolean isServerSideDead() { return false;}
    public void m$$aaBlY2kZSTnSIK1CuOck1jRFfz4npfVQgapsxmjpEOH3k3140z22GhCd9BxFH0wp65wK68VXMkP80vOeJVZORXkiMwdLCa3DZ(org.spongepowered.asm.mixin.injection.callback.CallbackInfo var0) {}
    public void m$$fIHJjiNpd5FbKFtiMTTHoTvq5ynbCGuLvof5U0yGEfvBR3Ktg9NLo5x0TXsHGIMYCNnNvySKTnJ90rPAostsVBFMSioVkQMh3(org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var0) {}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.registry.entry.RegistryEntry var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var1) {}
    private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(net.minecraft.registry.entry.RegistryEntry var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var1) {}
    private void m$$Ak2eHYNVXPpGK8pnbRug4YxH1DLIhPJTEbYJxGY0mpn9PkRvhXgzLebzvirC4RkacUFYgacnWBiWLqbtiUmwVe7wD2qf4mg8K(org.spongepowered.asm.mixin.injection.callback.CallbackInfo var0) {}
    private float m$$xywraAZxC3SLTK96kRMh7cNwSD2Qss427nzq1UR3Z9S4o6PGrAwjB8O8EYshNcTMnJ5qfU8pieX9vBUb7H3pYPGCsdMFmmZaL(float var0) { return 0.0f;}
    private double m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(double var0, net.minecraft.util.math.Vec3d var1) { return 0.0;}
    private void m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(net.minecraft.util.math.Vec3d var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var1) {}
    private boolean m$$sLWT6jeaSJQCplj6UIZCOGxzBCp5guG2McQUL5IbYQpvZz7aqitOtCnf7fwF1ydJ0jFtgp29gWEVFb9oEHpUQqMkfkMNvkpgz(boolean var0, net.minecraft.nbt.NbtCompound var1) { return false;}
    private boolean m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(boolean var0, net.minecraft.nbt.NbtCompound var1) { return false;}
    private void m$$mxmQX5hox2xjlqJLqeOvwQPWw9WJpPYLpjooKpGENTSQ7j6n9A1BL4KWCvUAEeSQRlP7NeTZrGNFIgg0ZShxWRMjK5p4jBs5S(net.minecraft.util.math.Vec3d var0, float var1, org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable var2) {}
    private void m$$si2aX2X8Dch8BrpPv8C89mK3tHVjy6by3nrWOWcgTRS3w0VNjCaT6TzOK1vZM0JWisN0y7s9j2U6LywGMjYOWySMMEgPZT7WH(net.minecraft.util.math.Vec3d var0, org.spongepowered.asm.mixin.injection.callback.CallbackInfo var1) {}
}
