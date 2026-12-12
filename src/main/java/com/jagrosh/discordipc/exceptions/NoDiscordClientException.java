package com.jagrosh.discordipc.exceptions;
import me.mioclient.module.client.Discord;

public class NoDiscordClientException extends Exception {
   public static final long serialVersionUID = 1L;

   public NoDiscordClientException() {
      super("No Valid Discord Client was found for this Instance");
   }
}
