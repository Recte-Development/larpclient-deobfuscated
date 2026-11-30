package com.larpclient;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import com.larpclient.module.o8;
import com.larpclient.module.oi;
import com.larpclient.module.os;
import com.larpclient.module.wu;
import com.larpclient.module.x6;
import com.larpclient.module.x8;
import com.larpclient.module.xn;
import com.larpclient.module.xp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.stream.Collectors;

public final class g {
   private static  Gson b;
   private boolean r;
   private boolean j;
   private String P = "";
   private JsonObject O;
   private int W = 3;
   private static  String[] a;
   private static  String[] c;

   public boolean n() {
      int var1 = kz.z;
      g var10000 = this;
      if (var1 == 0) {
         if (!this.r) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.j : var10000.j;
   }

   public void J(String var1, String var2) {
      int var3 = kz.z;
      g var10000 = this;
      if (var3 == 0) {
         if (!this.r) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!var10000.P.equals(var1)) {
            return;
         }

         var10000 = this;
      }

      var10000.P = h7.r(var2);
   }

   public JsonObject n$JsonObject() {
      int var10000 = kz.z;
      JsonObject var2 = new JsonObject();
      int var1 = var10000;
      JsonObject var3 = var2;
      if (var1 == 0) {
         var2.addProperty("active", this.r);
         var2.addProperty("version", this.W);
         if (this.r) {
            if (var1 != 0) {
               return this.O;
            }

            if (this.O != null) {
               var2.addProperty("profile", this.P);
               var2.add("previous", this.O.deepCopy());
            }
         }

         var3 = var2;
      }

      return var3;
   }

   public static g q(JsonObject var0) {
      int var10000 = kz.z;
      g var2 = new g();
      int var1 = var10000;

      try {
         JsonObject var7 = var0;
         if (var1 == 0) {
            if (!h7.k(var0.get("active"))) {
               return var2;
            }

            var7 = var0;
         }

         String var3 = h7.r(h7.w(var7, "profile", 128));
         JsonObject var4 = var0.getAsJsonObject("previous");
         JsonObject var8 = var0;
         String var10001 = "version";
         if (var1 == 0) {
            if (var0.has(var10001)) {
               h7.W(var0.get("version"), 1.0, 3.0, true);
            }

            var8 = var0;
            var10001 = "version";
         }

         label51: {
            if (var1 == 0) {
               if (!var8.has(var10001)) {
                  var10000 = 1;
                  break label51;
               }

               var8 = var0;
               var10001 = "version";
            }

            var10000 = var8.get(var10001).getAsInt();
         }

         int var5 = var10000;
         JsonObject var10 = var4;
         if (var1 == 0) {
            if (var4 == null) {
               throw new IllegalArgumentException("Incomplete restore journal");
            }

            var10 = var4;
         }

         var10000 = var10.size();
         int var12 = var5;
         if (var1 == 0) {
            var12 = var5 == 1 ? 6 : 8;
         }

         if (var10000 == var12) {
            var2.W = var5;
            var2.r = true;
            var2.P = var3;
            var2.O = var4.deepCopy();
            return var2;
         } else {
            throw new IllegalArgumentException("Incomplete restore journal");
         }
      } catch (RuntimeException var6) {
         gw.b("Larp Preset", "Invalid local restore journal ignored; profile values retained: {}", var6.toString());
         return var2;
      }
   }

   private static <T extends Module> T e(List<Module> var0, Class<T> var1) {
      return var0.stream()
         .filter(var1::isInstance)
         .map(var1::cast)
         .findFirst()
         .orElseThrow(() -> new IllegalStateException("Missing cosmetic: " + var1.getSimpleName()));
   }

   private static g.i o(List<Module> var0, Class<? extends Module> var1, Object... var2) {
      Module var4 = e(var0, var1);
      LinkedHashMap var5 = new LinkedHashMap();
      byte var6 = 0;
      int var3 = kz.z;

      while (var6 < var2.length) {
         String var7 = (String)var2[var6];
         com.larpclient.module.p var8 = var4.getSettings()
            .stream()
            .filter(var1x -> var1x.P().equals(var7))
            .findFirst()
            .orElseThrow(() -> new IllegalStateException("Missing preset field: " + var4.getName() + "/" + var7));
         Object var9 = a8.f(var8, b.toJsonTree(var2[var6 + 1]), true);
         var5.put(var8, var9);
         var6 += 2;
         if (var3 != 0) {
            break;
         }
      }

      return new g.i(var4, var5);
   }

   private static List<g.i> c(List<Module> var0) {
      return List.of(
         o(
            var0,
            xp.class,
            "Sky Style",
            "Nebula",
            "Nebula Brightness",
            0.75,
            "Nebula Saturation",
            0.85,
            "Nebula Intensity",
            0.65,
            "Nebula Motion",
            "Flow",
            "Nebula Animation Speed",
            1.0,
            "Nebula Flow Strength",
            0.35,
            "Nebula Scale",
            1.0,
            "Nebula Color",
            -1,
            "Nebula Rotation Speed",
            0.02,
            "Match Fog",
            true,
            "Clouds",
            false
         ),
         o(
            var0,
            x6.class,
            "Style",
            "Outline",
            "Model Opacity",
            0.85,
            "Outline",
            true,
            "Outline Color",
            -988929,
            "Outline Thickness",
            1.5,
            "Outline Opacity",
            0.8,
            "Outline Bloom",
            true,
            "Model Bloom",
            false,
            "Third Person",
            true
         ),
         o(
            var0,
            os.class,
            "Style",
            "Glow",
            "Player",
            true,
            "Width",
            0.09,
            "Lifetime",
            0.8,
            "Bloom",
            true,
            "Smoothing",
            true,
            "Color",
            -2043905,
            "Gradient",
            -7909428,
            "Trail Particles",
            true
         ),
         o(
            var0,
            oi.class,
            "Style",
            "Halo",
            "Speed",
            0.45,
            "Width",
            0.035,
            "Particles Per Second",
            12.0,
            "Bloom",
            true,
            "Theme Colors",
            false,
            "Color",
            -1780481,
            "Gradient",
            -7054365
         ),
         o(
            var0,
            x8.class,
            "Preset",
            "Energy",
            "Particles",
            true,
            "Hit Rings",
            true,
            "Amount",
            14.0,
            "Size",
            0.07,
            "Lifetime",
            0.6,
            "Bloom",
            true,
            "Color",
            -2571009,
            "Gradient",
            -7977523,
            "Ring Size",
            0.7,
            "Ring Fade",
            0.55
         ),
         o(
            var0,
            xn.class,
            "Mode",
            "Terrain",
            "Color Theme",
            "Custom",
            "Color",
            -3758859,
            "Maximum Radius",
            3.0,
            "Pulse Duration",
            0.9,
            "Opacity",
            0.7,
            "Glow Intensity",
            0.55
         ),
         o(
            var0,
            o8.class,
            "Ambient Color",
            -5342721,
            "Ambient Strength",
            0.65,
            "Tint",
            -1517057,
            "Shadow Tint",
            -3363084,
            "Highlight Tint",
            -923393,
            "Saturation",
            0.85,
            "Contrast",
            1.0,
            "Exposure",
            0.05,
            "Gamma",
            1.0,
            "Vignette",
            0.08
         ),
         o(
            var0,
            wu.class,
            "Style",
            "Both",
            "Radius",
            12.0,
            "Height",
            10.0,
            "Density",
            160.0,
            "Lifetime",
            5.0,
            "Speed",
            1.5,
            "Size",
            0.05,
            "Comet Count",
            12.0,
            "Vertical Travel",
            3.0,
            "Sideways Travel",
            2.5,
            "Motion Period",
            5.0,
            "Maximum Particles",
            1536.0,
            "Trail Length",
            0.8,
            "Trail Width",
            0.025,
            "Color",
            -1517057,
            "Tail Color",
            -6794006,
            "Opacity",
            0.7,
            "Bloom",
            true
         )
      );
   }

   private static JsonObject C(List<g.i> var0) {
      JsonObject var7 = null;
      int var10000 = kz.z;
      JsonObject var2 = new JsonObject();
      int var1 = var10000;
      Iterator var3 = var0.iterator();

      while (true) {
         if (var3.hasNext()) {
            g.i var4 = (g.i)var3.next();
            var7 = new JsonObject();
            if (var1 != 0) {
               break;
            }

            JsonObject var5 = var7;
            var5.addProperty("enabled", var4.module.isEnabled());
            JsonObject var6 = new JsonObject();
            var4.values.keySet().forEach(var1x -> var6.add(var1x.P(), b.toJsonTree(var1x.getValue())));
            var5.add("settings", var6);
            var2.add(var4.module.getName(), var5);
            if (var1 == 0) {
               continue;
            }
         }

         var7 = var2;
         break;
      }

      return var7;
   }

   private static List<g.i> J(List<g.i> var0, JsonObject var1) {
      int var2 = kz.z;
      JsonObject var10000 = var1;
      if (var2 == 0) {
         if (var1 == null) {
            throw new IllegalArgumentException("Invalid restore journal");
         }

         var10000 = var1;
      }

      if (var10000.size() == var0.size()) {
         ArrayList var3 = new ArrayList();
         Iterator var4 = var0.iterator();

         label38:
         while (true) {
            Iterator var11 = var4;

            label36:
            while (var11.hasNext()) {
               g.i var5 = (g.i)var4.next();
               JsonObject var6 = var1.getAsJsonObject(var5.module.getName());
               h7.k(var6.get("enabled"));
               JsonObject var7 = var6.getAsJsonObject("settings");
               if (var7.size() != var5.values.size()) {
                  throw new IllegalArgumentException("Unexpected restore settings");
               }

               LinkedHashMap var8 = new LinkedHashMap();
               Iterator var9 = var5.values.keySet().iterator();

               while (var9.hasNext()) {
                  var11 = var9;
                  if (var2 != 0) {
                     continue label36;
                  }

                  com.larpclient.module.p var10 = (com.larpclient.module.p)var9.next();
                  var8.put(var10, a8.f(var10, var7.get(var10.P()), true));
                  if (var2 != 0) {
                     break;
                  }
               }

               var3.add(new g.i(var5.module, var8));
               if (var2 != 0) {
                  return var3;
               }
               continue label38;
            }

            return var3;
         }
      } else {
         throw new IllegalArgumentException("Invalid restore journal");
      }
   }

   private static void P(List<g.i> var0, JsonObject var1) {
      boolean var7 = false;
      int var10000 = kz.z;
      Iterator var3 = var0.iterator();
      int var2 = var10000;

      while (var3.hasNext()) {
         g.i var4;
         label32: {
            label40: {
               var4 = (g.i)var3.next();
               var4.values.forEach((var0x, var1x) -> {
                  int var2x = kz.z;
                  com.larpclient.module.p var10000x = var0x;
                  if (var2x == 0) {
                     if (Objects.equals(var0x.getValue(), var1x)) {
                        return;
                     }

                     var10000x = var0x;
                  }

                  var10000x.setValue(var1x);
               });
               Object var6 = var1;
               if (var2 == 0) {
                  if (var1 == null) {
                     break label40;
                  }

                  var6 = var1.getAsJsonObject(var4.module.getName()).get("enabled");
               }

               var7 = h7.k((JsonElement)var6);
               if (var2 != 0) {
                  break label32;
               }

               if (!var7) {
                  var7 = false;
                  break label32;
               }
            }

            var7 = true;
         }

         boolean var5 = var7;
         var4.module.setEnabled(var5);
         if (var4.module.isEnabled() != var5) {
            throw new IllegalStateException("Cosmetic activation failed: " + var4.module.getName());
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   private static void S(BooleanSupplier var0, RuntimeException var1) {
      try {
         if (!var0.getAsBoolean()) {
            gw.b("Larp Preset", "Recovery preference save failed; in-memory state retained for retry");
         }
      } catch (RuntimeException var3) {
         var1.addSuppressed(var3);
      }
   }

   public boolean t(boolean param1, List<Module> param2, String param3, BooleanSupplier param4) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/kz.z I
      // 003: istore 5
      // 005: iload 1
      // 006: iload 5
      // 008: ifne 013
      // 00b: aload 0
      // 00c: invokevirtual com/larpclient/g.n ()Z
      // 00f: if_icmpne 014
      // 012: bipush 1
      // 013: ireturn
      // 014: aload 2
      // 015: invokestatic com/larpclient/g.c (Ljava/util/List;)Ljava/util/List;
      // 018: astore 6
      // 01a: iload 5
      // 01c: ifne 043
      // 01f: iload 1
      // 020: ifeq 0b7
      // 023: aload 0
      // 024: bipush 3
      // 025: putfield com/larpclient/g.W I
      // 028: aload 0
      // 029: aload 6
      // 02b: invokestatic com/larpclient/g.C (Ljava/util/List;)Lcom/google/gson/JsonObject;
      // 02e: putfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 031: aload 0
      // 032: aload 3
      // 033: invokestatic com/larpclient/h7.r (Ljava/lang/String;)Ljava/lang/String;
      // 036: putfield com/larpclient/g.P Ljava/lang/String;
      // 039: aload 0
      // 03a: bipush 1
      // 03b: iload 5
      // 03d: ifne 04f
      // 040: putfield com/larpclient/g.r Z
      // 043: aload 4
      // 045: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 04a: ifne 05f
      // 04d: aload 0
      // 04e: bipush 0
      // 04f: putfield com/larpclient/g.r Z
      // 052: aload 0
      // 053: aconst_null
      // 054: putfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 057: aload 0
      // 058: ldc ""
      // 05a: putfield com/larpclient/g.P Ljava/lang/String;
      // 05d: bipush 0
      // 05e: ireturn
      // 05f: goto 077
      // 062: astore 7
      // 064: aload 0
      // 065: bipush 0
      // 066: putfield com/larpclient/g.r Z
      // 069: aload 0
      // 06a: aconst_null
      // 06b: putfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 06e: aload 0
      // 06f: ldc ""
      // 071: putfield com/larpclient/g.P Ljava/lang/String;
      // 074: aload 7
      // 076: athrow
      // 077: aload 0
      // 078: bipush 1
      // 079: putfield com/larpclient/g.j Z
      // 07c: aload 6
      // 07e: aconst_null
      // 07f: invokestatic com/larpclient/g.P (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 082: goto 129
      // 085: astore 7
      // 087: aload 6
      // 089: aload 0
      // 08a: getfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 08d: invokestatic com/larpclient/g.J (Ljava/util/List;Lcom/google/gson/JsonObject;)Ljava/util/List;
      // 090: aload 0
      // 091: getfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 094: invokestatic com/larpclient/g.P (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 097: aload 0
      // 098: aload 0
      // 099: bipush 0
      // 09a: dup_x1
      // 09b: putfield com/larpclient/g.j Z
      // 09e: putfield com/larpclient/g.r Z
      // 0a1: goto 0ad
      // 0a4: astore 8
      // 0a6: aload 7
      // 0a8: aload 8
      // 0aa: invokevirtual java/lang/RuntimeException.addSuppressed (Ljava/lang/Throwable;)V
      // 0ad: aload 4
      // 0af: aload 7
      // 0b1: invokestatic com/larpclient/g.S (Ljava/util/function/BooleanSupplier;Ljava/lang/RuntimeException;)V
      // 0b4: aload 7
      // 0b6: athrow
      // 0b7: aload 6
      // 0b9: aload 0
      // 0ba: getfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 0bd: invokestatic com/larpclient/g.J (Ljava/util/List;Lcom/google/gson/JsonObject;)Ljava/util/List;
      // 0c0: astore 7
      // 0c2: aload 0
      // 0c3: bipush 0
      // 0c4: iload 5
      // 0c6: ifne 0d8
      // 0c9: putfield com/larpclient/g.r Z
      // 0cc: aload 4
      // 0ce: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 0d3: ifne 0dd
      // 0d6: aload 0
      // 0d7: bipush 1
      // 0d8: putfield com/larpclient/g.r Z
      // 0db: bipush 0
      // 0dc: ireturn
      // 0dd: goto 0ea
      // 0e0: astore 8
      // 0e2: aload 0
      // 0e3: bipush 1
      // 0e4: putfield com/larpclient/g.r Z
      // 0e7: aload 8
      // 0e9: athrow
      // 0ea: aload 7
      // 0ec: aload 0
      // 0ed: getfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 0f0: invokestatic com/larpclient/g.P (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 0f3: aload 0
      // 0f4: bipush 0
      // 0f5: putfield com/larpclient/g.j Z
      // 0f8: aload 0
      // 0f9: aconst_null
      // 0fa: putfield com/larpclient/g.O Lcom/google/gson/JsonObject;
      // 0fd: aload 0
      // 0fe: ldc ""
      // 100: putfield com/larpclient/g.P Ljava/lang/String;
      // 103: goto 129
      // 106: astore 8
      // 108: aload 0
      // 109: bipush 1
      // 10a: putfield com/larpclient/g.r Z
      // 10d: aload 6
      // 10f: aconst_null
      // 110: invokestatic com/larpclient/g.P (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 113: goto 11f
      // 116: astore 9
      // 118: aload 8
      // 11a: aload 9
      // 11c: invokevirtual java/lang/RuntimeException.addSuppressed (Ljava/lang/Throwable;)V
      // 11f: aload 4
      // 121: aload 8
      // 123: invokestatic com/larpclient/g.S (Ljava/util/function/BooleanSupplier;Ljava/lang/RuntimeException;)V
      // 126: aload 8
      // 128: athrow
      // 129: sipush -14994
      // 12c: sipush -11412
      // 12f: invokestatic com/larpclient/g.a (II)Ljava/lang/String;
      // 132: iload 1
      // 133: ifeq 142
      // 136: sipush -15020
      // 139: sipush 22899
      // 13c: invokestatic com/larpclient/g.a (II)Ljava/lang/String;
      // 13f: goto 14b
      // 142: sipush -15018
      // 145: sipush -4450
      // 148: invokestatic com/larpclient/g.a (II)Ljava/lang/String;
      // 14b: bipush 0
      // 14c: anewarray 4
      // 14f: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 152: bipush 1
      // 153: ireturn
      // 154: astore 6
      // 156: sipush -14994
      // 159: sipush -11412
      // 15c: invokestatic com/larpclient/g.a (II)Ljava/lang/String;
      // 15f: sipush -15053
      // 162: sipush -3264
      // 165: invokestatic com/larpclient/g.a (II)Ljava/lang/String;
      // 168: aload 6
      // 16a: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 16d: bipush 0
      // 16e: ireturn
      // try (33 -> 46): 48 java/lang/RuntimeException
      // try (63 -> 66): 67 java/lang/RuntimeException
      // try (68 -> 81): 82 java/lang/RuntimeException
      // try (101 -> 108): 110 java/lang/RuntimeException
      // try (116 -> 129): 130 java/lang/RuntimeException
      // try (134 -> 137): 138 java/lang/RuntimeException
      // try (10 -> 46): 164 java/lang/RuntimeException
      // try (47 -> 108): 164 java/lang/RuntimeException
      // try (109 -> 163): 164 java/lang/RuntimeException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public boolean x(List<Module> var1, String var2, BooleanSupplier var3) {
      int var4 = kz.z;
      boolean var10000 = this.r;
      if (var4 == 0) {
         label76:
         if (this.r) {
            g var16 = this;
            if (var4 == 0) {
               if (this.j) {
                  break label76;
               }

               try {
                  var16 = this;
               } catch (RuntimeException var12) {
                  this.r = this.j = false;
                  this.O = null;
                  this.P = "";
                  S(var3, var12);
                  gw.F("Larp Preset", "Could not resume preset; loaded profile retained", var12);
                  return false;
               }
            }

            List var5;
            try {
               label83: {
                  if (!var16.P.equals(var2)) {
                     throw new IllegalArgumentException("Active profile changed outside the client");
                  }

                  var5 = c(var1);
                  g var17 = this;
                  if (var4 == 0) {
                     if (this.W >= 3) {
                        break label83;
                     }

                     var17 = this;
                  }

                  var10000 = var17.t(var5, var3);
                  if (var4 == 0) {
                     if (var10000) {
                        break label83;
                     }

                     var10000 = false;
                  }

                  return var10000;
               }
            } catch (RuntimeException var15) {
               this.r = this.j = false;
               this.O = null;
               this.P = "";
               S(var3, var15);
               gw.F("Larp Preset", "Could not resume preset; loaded profile retained", var15);
               return false;
            }

            label53: {
               RuntimeException var7;
               try {
                  List var6 = J(var5, this.O);

                  try {
                     P(var5, null);
                     this.j = true;
                     break label53;
                  } catch (RuntimeException var13) {
                     var7 = var13;

                     try {
                        P(var6, this.O);
                     } catch (RuntimeException var10) {
                        var13.addSuppressed(var10);
                        this.j = true;
                        gw.F("Larp Preset", "Preset recovery failed; local restore journal retained for Off retry", var13);
                        return false;
                     }
                  }
               } catch (RuntimeException var14) {
                  this.r = this.j = false;
                  this.O = null;
                  this.P = "";
                  S(var3, var14);
                  gw.F("Larp Preset", "Could not resume preset; loaded profile retained", var14);
                  return false;
               }

               try {
                  throw var7;
               } catch (RuntimeException var9) {
                  this.r = this.j = false;
                  this.O = null;
                  this.P = "";
                  S(var3, var9);
                  gw.F("Larp Preset", "Could not resume preset; loaded profile retained", var9);
                  return false;
               }
            }

            try {
               gw.C("Larp Preset", "Resumed local cosmetic preset for {}", this.P);
               return true;
            } catch (RuntimeException var11) {
               this.r = this.j = false;
               this.O = null;
               this.P = "";
               S(var3, var11);
               gw.F("Larp Preset", "Could not resume preset; loaded profile retained", var11);
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   private boolean t(List<g.i> var1, BooleanSupplier var2) {
      g var20 = null;
      Set var23 = null;
      int var10000 = kz.z;
      JsonObject var4 = C(var1);
      Set var5 = Set.of("Sky Style", "Nebula Brightness", "Nebula Saturation", "Nebula Intensity");
      int var3 = var10000;
      Set var6 = Set.of("Vertical Travel", "Sideways Travel", "Motion Period", "Maximum Particles");
      int var7 = 0;
      Iterator var8 = var1.iterator();

      label108:
      while (true) {
         if (var8.hasNext()) {
            Object var19 = var8.next();

            label103:
            while (true) {
               g.i var9 = (g.i)var19;
               var20 = this;
               if (var3 != 0) {
                  break label108;
               }

               if (var3 == 0) {
                  if (this.W == 1) {
                     Module var21 = var9.module;
                     if (var3 == 0) {
                        if (var9.module instanceof o8) {
                           continue label108;
                        }

                        var21 = var9.module;
                     }

                     if (var21 instanceof wu) {
                        continue label108;
                     }
                  }

                  var20 = this;
               }

               JsonObject var10;
               JsonObject var11;
               label87: {
                  var10 = var20.O.getAsJsonObject(var9.module.getName());
                  h7.k(var10.get("enabled"));
                  var11 = var10.getAsJsonObject("settings");
                  var19 = this;
                  label86:
                  if (var3 == 0) {
                     if (this.W == 1) {
                        var19 = var9;
                        if (var3 != 0) {
                           break label86;
                        }

                        if (var9.module instanceof xp) {
                           var23 = var5;
                           break label87;
                        }
                     }

                     var19 = var9.values.keySet().stream().map(com.larpclient.module.p::P).filter(var2x -> {
                        int var3x = kz.z;
                        boolean var10000x = var9.module instanceof wu;
                        if (var3x == 0) {
                           if (var10000x) {
                              var10000x = var6.contains(var2x);
                              if (var3x != 0) {
                                 return var10000x;
                              }

                              if (var10000x) {
                                 return false;
                              }
                           }

                           var10000x = true;
                        }

                        return var10000x;
                     }).collect(Collectors.toSet());
                  }

                  var23 = (Set)var19;
               }

               Set var12 = var23;
               JsonObject var24 = var11;
               if (var3 == 0) {
                  if (!var11.keySet().equals(var12)) {
                     throw new IllegalArgumentException("Invalid legacy restore fields");
                  }

                  var24 = var4.getAsJsonObject(var9.module.getName());
               }

               JsonObject var13 = var24;
               var13.add("enabled", var10.get("enabled").deepCopy());
               Iterator var14 = var9.values.keySet().iterator();

               while (true) {
                  if (!var14.hasNext()) {
                     break label103;
                  }

                  var19 = (com.larpclient.module.p)var14.next();
                  if (var3 != 0) {
                     break;
                  }

                  label98: {
                     Object var15 = var19;
                     var24 = var11;
                     Object var10001 = var15;
                     if (var3 == 0) {
                        if (!var11.has(((com.larpclient.module.p)var15).P())) {
                           break label98;
                        }

                        a8.f((com.larpclient.module.p<?>)var15, var11.get(((com.larpclient.module.p)var15).P()), true);
                        var24 = var13.getAsJsonObject("settings");
                        var10001 = var15;
                     }

                     var24.add(((com.larpclient.module.p)var10001).P(), var11.get(((com.larpclient.module.p)var15).P()).deepCopy());
                  }

                  if (var3 != 0) {
                     break label103;
                  }
               }
            }

            var7++;
            if (var3 == 0) {
               continue;
            }
         }

         if (var7 != this.O.size()) {
            throw new IllegalArgumentException("Invalid legacy restore modules");
         }

         var20 = this;
         break;
      }

      JsonObject var17 = var20.O;
      int var18 = this.W;
      this.O = var4;
      this.W = 3;

      try {
         label60: {
            boolean var26 = var2.getAsBoolean();
            if (var3 == 0) {
               if (!var26) {
                  break label60;
               }

               var26 = true;
            }

            return var26;
         }
      } catch (RuntimeException var16) {
         gw.b("Larp Preset", "Preset journal upgrade save failed; loaded profile retained: {}", var16.toString());
      }

      this.O = var17;
      this.W = var18;
      return false;
   }

   public void Y(List<Module> var1, BooleanSupplier var2) {
      int var3 = kz.z;
      g var10000 = this;
      if (var3 == 0) {
         if (!this.n()) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.t(false, var1, this.P, var2)) {
         throw new IllegalStateException("Larp Preset restore/save failed; configuration load cancelled");
      }
   }

   public void B(Module var1, JsonObject var2) {
      int var3 = kz.z;
      g var10000 = this;
      if (var3 == 0) {
         if (!this.n()) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.O == null) {
            return;
         }

         var10000 = this;
      }

      JsonObject var6 = var10000.O;
      Module var10001 = var1;
      if (var3 == 0) {
         if (!var10000.O.has(var1.getName())) {
            return;
         }

         var6 = this.O;
         var10001 = var1;
      }

      JsonObject var4 = var6.getAsJsonObject(var10001.getName());
      var2.add("enabled", var4.get("enabled").deepCopy());
      JsonObject var5 = var2.getAsJsonObject("settings");
      var4.getAsJsonObject("settings").entrySet().forEach(var1x -> var5.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy()));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record i(Module module, Map<com.larpclient.module.p<?>, Object> values) {
   }
}
