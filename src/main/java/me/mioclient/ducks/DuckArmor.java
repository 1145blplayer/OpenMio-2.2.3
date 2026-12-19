package me.mioclient.ducks;

import com.google.gson.JsonElement;

public interface DuckArmor {
   default JsonElement toJson() { return null;}

   default void fromJson(JsonElement var1) {}

   default String getConfigName() {
      return "";
   }
}
