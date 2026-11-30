package com.larpclient;

import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.io.IOException;
import java.util.List;

public final class r5 implements kn {
   private final bm i;
   private static  String[] a;
   private static  String[] b;

   public r5(bm var1) {
      this.i = var1;
   }

   @Override
   public String getActiveProfile() {
      return this.i.x$String();
   }

   @Override
   public List<String> listProfiles() {
      return this.i.G();
   }

   @Override
   public boolean loadProfile(String var1) {
      try {
         this.i.o(var1);
         return true;
      } catch (IOException | IllegalArgumentException var3) {
         gw.F("Config", "Loader profile could not load", var3);
         return false;
      }
   }

   @Override
   public void saveCurrentAs(String var1, boolean var2) throws IOException {
      this.i.C(var1, var2);
   }

   @Override
   public void duplicateProfile(String var1, String var2) throws IOException {
      this.i.g(var1, var2);
   }

   @Override
   public void renameProfile(String var1, String var2) throws IOException {
      this.i.v(var1, var2);
   }

   @Override
   public void deleteSavedProfile(String var1) throws IOException {
      this.i.r(var1);
   }

   @Override
   public void resetActiveProfile() throws IOException {
      this.i.x();
   }

   @Override
   public JsonObject readSavedProfile(String var1) throws IOException {
      return this.i.c(var1);
   }

   @Override
   public boolean profileExists(String var1) {
      return this.i.Z(var1);
   }

   @Override
   public void importProfile(String var1, JsonObject var2, boolean var3, List<Module> var4) throws IOException {
      this.i.R(var1, var2, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
