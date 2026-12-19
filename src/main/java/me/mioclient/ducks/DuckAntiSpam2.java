package me.mioclient.ducks;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import me.mioclient.ObstaclePasserHelper9;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.METHOD})
public @interface DuckAntiSpam2 {
   int ObstaclePasserHelper9() default 0;
}
