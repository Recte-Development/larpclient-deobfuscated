package com.larpclient.auth;

import com.google.gson.JsonObject;
import com.larpclient.pg;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;

// Keyless build: client-side license gate is bypassed. Every public call that used to
// round-trip to larpclient.com is a safe constant. The loader is rewired to serve
// feature classes from the local jar, so S()/w() never get reached in practice.
public final class v {
   private static final String STATUS = "Keyless";
   private static final String HWID = "00000000000000000000000000000000";

   private v() {
   }

   public static synchronized boolean I() {
      return true;
   }

   public static synchronized pg v() {
      return new pg("keyless-token", HWID, playerName());
   }

   public static String Q() {
      return null;
   }

   public static synchronized String R() {
      return playerName();
   }

   public static synchronized boolean h() {
      return false;
   }

   public static synchronized String j() {
      return STATUS;
   }

   public static void u() {
   }

   public static synchronized void M(String ignored) {
   }

   public static synchronized CompletableFuture<Boolean> A(String ignored) {
      return CompletableFuture.completedFuture(true);
   }

   public static synchronized void l() {
   }

   public static synchronized void x() {
   }

   static synchronized long w() {
      return 0L;
   }

   static synchronized JsonObject S(long sessionId) throws IOException {
      throw new IOException("Keyless build: no server session; feature loader must resolve classes locally");
   }

   private static String playerName() {
      Minecraft mc = Minecraft.getInstance();
      if (mc == null) {
         return "keyless";
      }
      var user = mc.getUser();
      return user == null ? "keyless" : user.getName();
   }
}
