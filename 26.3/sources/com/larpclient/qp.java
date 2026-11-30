package com.larpclient;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import com.larpclient.module.wm;
import com.larpclient.module.x8;
import com.larpclient.module.xn;
import com.larpclient.module.xp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;

public final class qp {
   private static  Gson T;
   private boolean X;
   private boolean B;
   private String u = "";
   private JsonObject n;
   private static  String[] a;
   private static  String[] b;

   public boolean q() {
      int var1 = kz.z;
      qp var10000 = this;
      if (var1 == 0) {
         if (!this.X) {
            return false;
         }

         var10000 = this;
      }

      return var1 != 0 ? var10000.B : var10000.B;
   }

   public void O(String var1, String var2) {
      int var3 = kz.z;
      qp var10000 = this;
      if (var3 == 0) {
         if (!this.X) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!var10000.u.equals(var1)) {
            return;
         }

         var10000 = this;
      }

      var10000.u = h7.r(var2);
   }

   public JsonObject I() {
      int var10000 = kz.z;
      JsonObject var2 = new JsonObject();
      int var1 = var10000;
      JsonObject var3 = var2;
      if (var1 == 0) {
         var2.addProperty("active", this.X);
         if (this.X) {
            if (var1 != 0) {
               return this.n;
            }

            if (this.n != null) {
               var2.addProperty("profile", this.u);
               var2.add("previous", this.n.deepCopy());
            }
         }

         var3 = var2;
      }

      return var3;
   }

   public static qp z(JsonObject var0) {
      int var10000 = kz.z;
      qp var2 = new qp();
      int var1 = var10000;

      try {
         JsonObject var10 = var0;
         if (var1 == 0) {
            if (!h7.k(var0.get("active"))) {
               return var2;
            }

            var10 = var0;
         }

         String var3 = h7.r(h7.w(var10, "profile", 128));
         JsonObject var4 = var0.getAsJsonObject("previous");
         Object var11 = var4;
         if (var1 == 0) {
            if (var4 == null) {
               throw new IllegalArgumentException("Incomplete restore journal");
            }

            var11 = var4;
         }

         if (var1 == 0) {
            if (var11.size() != 4) {
               throw new IllegalArgumentException("Incomplete restore journal");
            }

            var11 = var4.get("China Hat");
         }

         Object var7 = var11;
         if (var1 == 0) {
            if (var7 instanceof JsonObject var5) {
               if (var1 != 0) {
                  return var2;
               }

               if (var5.get("settings") instanceof JsonObject var6) {
                  wm.T(var6);
                  wm.t(var6);
               }
            }

            var2.X = true;
            var2.u = var3;
            var2.n = var4.deepCopy();
         }

         return var2;
      } catch (RuntimeException var8) {
         gw.b("Israel mode", "Invalid local restore journal ignored; profile values retained: {}", var8.toString());
         return var2;
      }
   }

   private static <T extends Module> T B(List<Module> var0, Class<T> var1) {
      return var0.stream()
         .filter(var1::isInstance)
         .map(var1::cast)
         .findFirst()
         .orElseThrow(() -> new IllegalStateException("Missing cosmetic: " + var1.getSimpleName()));
   }

   private static List<qp.c> V(List<Module> var0) {
      xp var2 = B(var0, xp.class);
      wm var3 = B(var0, wm.class);
      int var10000 = kz.z;
      xn var4 = B(var0, xn.class);
      int var1 = var10000;
      x8 var5 = B(var0, x8.class);
      LinkedHashMap var6 = new LinkedHashMap();
      Iterator var7 = var3.A().iterator();

      while (true) {
         if (var7.hasNext()) {
            com.larpclient.module.p var8 = (com.larpclient.module.p)var7.next();
            var6.put(var8, var8.P().equals("Kippah"));
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         var6.put(var3.g(), true);
         break;
      }

      return List.of(
         new qp.c(var2, Map.of(var2.C(), "Israel Flag")),
         new qp.c(var3, var6),
         new qp.c(var4, Map.of(var4.V(), "Star of David")),
         new qp.c(var5, Map.of(var5.C(), "Cash", var5.T(), true))
      );
   }

   private static JsonObject l(List<qp.c> var0) {
      JsonObject var7 = null;
      JsonObject var2 = new JsonObject();
      int var10000 = kz.z;
      Iterator var3 = var0.iterator();
      int var1 = var10000;

      while (true) {
         if (var3.hasNext()) {
            qp.c var4 = (qp.c)var3.next();
            JsonObject var5 = new JsonObject();
            var5.addProperty("enabled", var4.module.isEnabled());
            var7 = new JsonObject();
            if (var1 != 0) {
               break;
            }

            JsonObject var6 = var7;
            var4.values.keySet().forEach(var1x -> var6.add(var1x.P(), T.toJsonTree(var1x.getValue())));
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

   private static List<qp.c> f(List<qp.c> var0, JsonObject var1) {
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

         for (Object var11 : var0) {
            label36:
            while (true) {
               qp.c var5 = (qp.c)var11;
               JsonObject var6 = var1.getAsJsonObject(var5.module.getName());
               h7.k(var6.get("enabled"));
               JsonObject var7 = var6.getAsJsonObject("settings");
               if (var7.size() != var5.values.size()) {
                  throw new IllegalArgumentException("Unexpected restore settings");
               }

               LinkedHashMap var8 = new LinkedHashMap();
               Iterator var9 = var5.values.keySet().iterator();

               while (var9.hasNext()) {
                  var11 = (com.larpclient.module.p)var9.next();
                  if (var2 != 0) {
                     continue label36;
                  }

                  Object var10 = var11;
                  var8.put(var10, a8.f((com.larpclient.module.p<?>)var10, var7.get(((com.larpclient.module.p)var10).P()), true));
                  if (var2 != 0) {
                     break;
                  }
               }

               var3.add(new qp.c(var5.module, var8));
               if (var2 != 0) {
                  return var3;
               }
               break;
            }
         }

         return var3;
      } else {
         throw new IllegalArgumentException("Invalid restore journal");
      }
   }

   private static void d(List<qp.c> var0, JsonObject var1) {
      boolean var7 = false;
      int var10000 = kz.z;
      Iterator var3 = var0.iterator();
      int var2 = var10000;

      while (var3.hasNext()) {
         qp.c var4;
         label32: {
            label40: {
               var4 = (qp.c)var3.next();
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

   public boolean E(boolean param1, List<Module> param2, String param3, BooleanSupplier param4) {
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
      // 00c: invokevirtual com/larpclient/qp.q ()Z
      // 00f: if_icmpne 014
      // 012: bipush 1
      // 013: ireturn
      // 014: aload 2
      // 015: invokestatic com/larpclient/qp.V (Ljava/util/List;)Ljava/util/List;
      // 018: astore 6
      // 01a: iload 5
      // 01c: ifne 03e
      // 01f: iload 1
      // 020: ifeq 095
      // 023: aload 0
      // 024: aload 6
      // 026: invokestatic com/larpclient/qp.l (Ljava/util/List;)Lcom/google/gson/JsonObject;
      // 029: putfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 02c: aload 0
      // 02d: aload 3
      // 02e: invokestatic com/larpclient/h7.r (Ljava/lang/String;)Ljava/lang/String;
      // 031: putfield com/larpclient/qp.u Ljava/lang/String;
      // 034: aload 0
      // 035: bipush 1
      // 036: iload 5
      // 038: ifne 056
      // 03b: putfield com/larpclient/qp.X Z
      // 03e: aload 4
      // 040: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 045: ifne 054
      // 048: aload 0
      // 049: bipush 0
      // 04a: putfield com/larpclient/qp.X Z
      // 04d: aload 0
      // 04e: aconst_null
      // 04f: putfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 052: bipush 0
      // 053: ireturn
      // 054: aload 0
      // 055: bipush 1
      // 056: putfield com/larpclient/qp.B Z
      // 059: aload 6
      // 05b: aconst_null
      // 05c: invokestatic com/larpclient/qp.d (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 05f: goto 0fb
      // 062: astore 7
      // 064: aload 6
      // 066: aload 0
      // 067: getfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 06a: invokestatic com/larpclient/qp.f (Ljava/util/List;Lcom/google/gson/JsonObject;)Ljava/util/List;
      // 06d: aload 0
      // 06e: getfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 071: invokestatic com/larpclient/qp.d (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 074: aload 0
      // 075: aload 0
      // 076: bipush 0
      // 077: dup_x1
      // 078: putfield com/larpclient/qp.B Z
      // 07b: putfield com/larpclient/qp.X Z
      // 07e: goto 08a
      // 081: astore 8
      // 083: aload 7
      // 085: aload 8
      // 087: invokevirtual java/lang/RuntimeException.addSuppressed (Ljava/lang/Throwable;)V
      // 08a: aload 4
      // 08c: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 091: pop
      // 092: aload 7
      // 094: athrow
      // 095: aload 6
      // 097: aload 0
      // 098: getfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 09b: invokestatic com/larpclient/qp.f (Ljava/util/List;Lcom/google/gson/JsonObject;)Ljava/util/List;
      // 09e: astore 7
      // 0a0: aload 0
      // 0a1: iload 5
      // 0a3: ifne 0cf
      // 0a6: bipush 0
      // 0a7: putfield com/larpclient/qp.X Z
      // 0aa: aload 4
      // 0ac: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 0b1: ifne 0bb
      // 0b4: aload 0
      // 0b5: bipush 1
      // 0b6: putfield com/larpclient/qp.X Z
      // 0b9: bipush 0
      // 0ba: ireturn
      // 0bb: aload 7
      // 0bd: aload 0
      // 0be: getfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 0c1: invokestatic com/larpclient/qp.d (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 0c4: aload 0
      // 0c5: bipush 0
      // 0c6: putfield com/larpclient/qp.B Z
      // 0c9: aload 0
      // 0ca: aconst_null
      // 0cb: putfield com/larpclient/qp.n Lcom/google/gson/JsonObject;
      // 0ce: aload 0
      // 0cf: ldc ""
      // 0d1: putfield com/larpclient/qp.u Ljava/lang/String;
      // 0d4: goto 0fb
      // 0d7: astore 8
      // 0d9: aload 0
      // 0da: bipush 1
      // 0db: putfield com/larpclient/qp.X Z
      // 0de: aload 6
      // 0e0: aconst_null
      // 0e1: invokestatic com/larpclient/qp.d (Ljava/util/List;Lcom/google/gson/JsonObject;)V
      // 0e4: goto 0f0
      // 0e7: astore 9
      // 0e9: aload 8
      // 0eb: aload 9
      // 0ed: invokevirtual java/lang/RuntimeException.addSuppressed (Ljava/lang/Throwable;)V
      // 0f0: aload 4
      // 0f2: invokeinterface java/util/function/BooleanSupplier.getAsBoolean ()Z 1
      // 0f7: pop
      // 0f8: aload 8
      // 0fa: athrow
      // 0fb: sipush -31261
      // 0fe: sipush 11194
      // 101: invokestatic com/larpclient/qp.a (II)Ljava/lang/String;
      // 104: iload 1
      // 105: ifeq 114
      // 108: sipush -31253
      // 10b: sipush -13273
      // 10e: invokestatic com/larpclient/qp.a (II)Ljava/lang/String;
      // 111: goto 11d
      // 114: sipush -31238
      // 117: sipush -2799
      // 11a: invokestatic com/larpclient/qp.a (II)Ljava/lang/String;
      // 11d: bipush 0
      // 11e: anewarray 4
      // 121: invokestatic com/larpclient/gw.C (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 124: bipush 1
      // 125: ireturn
      // 126: astore 6
      // 128: sipush -31261
      // 12b: sipush 11194
      // 12e: invokestatic com/larpclient/qp.a (II)Ljava/lang/String;
      // 131: sipush -31257
      // 134: sipush 1305
      // 137: invokestatic com/larpclient/qp.a (II)Ljava/lang/String;
      // 13a: aload 6
      // 13c: invokestatic com/larpclient/gw.F (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 13f: bipush 0
      // 140: ireturn
      // try (44 -> 47): 48 java/lang/RuntimeException
      // try (49 -> 62): 63 java/lang/RuntimeException
      // try (90 -> 103): 104 java/lang/RuntimeException
      // try (108 -> 111): 112 java/lang/RuntimeException
      // try (10 -> 40): 138 java/lang/RuntimeException
      // try (41 -> 89): 138 java/lang/RuntimeException
      // try (90 -> 137): 138 java/lang/RuntimeException
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public boolean W(List<Module> var1, String var2, BooleanSupplier var3) {
      int var4 = kz.z;
      boolean var10000 = this.X;
      if (var4 == 0) {
         label57:
         if (this.X) {
            qp var15 = this;
            if (var4 == 0) {
               if (this.B) {
                  break label57;
               }

               try {
                  var15 = this;
               } catch (RuntimeException var12) {
                  this.X = this.B = false;
                  this.n = null;
                  this.u = "";
                  var3.getAsBoolean();
                  gw.F("Israel mode", "Could not resume preset; loaded profile retained", var12);
                  return false;
               }
            }

            RuntimeException var7;
            label47: {
               try {
                  if (!var15.u.equals(var2)) {
                     throw new IllegalArgumentException("Active profile changed outside the client");
                  }

                  List var5 = V(var1);
                  List var6 = f(var5, this.n);

                  try {
                     d(var5, null);
                     this.B = true;
                  } catch (RuntimeException var13) {
                     var7 = var13;

                     try {
                        d(var6, this.n);
                        break label47;
                     } catch (RuntimeException var10) {
                        var13.addSuppressed(var10);
                        this.B = true;
                        gw.F(a(-31259, 5576), "Preset recovery failed; local restore journal retained for Off retry", var13);
                        return false;
                     }
                  }
               } catch (RuntimeException var14) {
                  this.X = this.B = false;
                  this.n = null;
                  this.u = "";
                  var3.getAsBoolean();
                  gw.F("Israel mode", "Could not resume preset; loaded profile retained", var14);
                  return false;
               }

               try {
                  gw.C("Israel mode", "Resumed local cosmetic preset for {}", this.u);
                  return true;
               } catch (RuntimeException var11) {
                  this.X = this.B = false;
                  this.n = null;
                  this.u = "";
                  var3.getAsBoolean();
                  gw.F("Israel mode", "Could not resume preset; loaded profile retained", var11);
                  return false;
               }
            }

            try {
               throw var7;
            } catch (RuntimeException var9) {
               this.X = this.B = false;
               this.n = null;
               this.u = "";
               var3.getAsBoolean();
               gw.F("Israel mode", "Could not resume preset; loaded profile retained", var9);
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   public void U(List<Module> var1, BooleanSupplier var2) {
      int var3 = kz.z;
      qp var10000 = this;
      if (var3 == 0) {
         if (!this.q()) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.E(false, var1, this.u, var2)) {
         throw new IllegalStateException("Israel mode restore/save failed; configuration load cancelled");
      }
   }

   public void r(Module var1, JsonObject var2) {
      int var3 = kz.z;
      qp var10000 = this;
      if (var3 == 0) {
         if (!this.q()) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (var10000.n == null) {
            return;
         }

         var10000 = this;
      }

      if (var3 == 0) {
         if (!var10000.n.has(var1.getName())) {
            return;
         }

         var10000 = this;
      }

      JsonObject var4 = var10000.n.getAsJsonObject(var1.getName());
      var2.add("enabled", var4.get("enabled").deepCopy());
      JsonObject var5 = var2.getAsJsonObject("settings");
      var4.getAsJsonObject("settings").entrySet().forEach(var1x -> var5.add((String)var1x.getKey(), ((JsonElement)var1x.getValue()).deepCopy()));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record c(Module module, Map<com.larpclient.module.p<?>, Object> values) {
   }
}
