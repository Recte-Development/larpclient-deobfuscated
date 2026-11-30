package com.larpclient.module;

public enum Category {
   COMBAT,
   MOVEMENT,
   RENDER,
   VISUALS,
   PLAYER;

   public final String displayName;
   public static int o;

   Category(String var3) {
      this.displayName = var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static { /* Obfuscated string initialization removed. */ }

      Category() { this(""); }
}
