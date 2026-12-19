package me.mioclient.ducks;
import me.mioclient.ModuleListHelper7;

public interface DuckESP {
   default DuckESP ModuleListHelper7(
      DuckESP var1
   ) {
      return var2 -> {
         this.extend(var2);
         var1.extend(var2);
      };
   }

   static DuckESP ModuleListHelper7(
      DuckESP... var0
   ) {
      return var1 -> {
         for (DuckESP var5 : var0) {
            var5.extend(var1);
         }
      };
   }

   public void extend(boolean var1);
}
