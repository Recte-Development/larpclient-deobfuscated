package com.larpclient.loader.features.q3;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.gw;
import com.mojang.serialization.JsonOps;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Arrays;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.registries.VanillaRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.RegistryOps;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class im {
   public static final int i = 5;
   public static final int o = 3;
   private static  String W;
   private static  Gson X;
   private static  String[] a;
   private static  String[] b;

   private im() {
   }

   private static int[] p(int var0) {
      int[] var1 = new int[var0];
      Arrays.fill(var1, -1);
      return var1;
   }

   public static int[] F() {
      return p(15);
   }

   public static int[] L(int[] var0) {
      boolean var1 = iq.Mk;
      int[] var10000 = var0;
      if (!var1) {
         label50:
         if (var0 != null) {
            var10000 = var0;
            if (!var1) {
               if (var0.length != 15) {
                  break label50;
               }

               var10000 = (int[])var0.clone();
            }

            int[] var2 = var10000;
            int var3 = 0;

            while (true) {
               if (var3 < var2.length) {
                  var10000 = var2;
                  if (var1) {
                     break;
                  }

                  label34: {
                     label33:
                     if (!var1) {
                        if (var2[var3] >= 1) {
                           var10000 = var2;
                           if (var1) {
                              break label33;
                           }

                           if (var2[var3] <= 9) {
                              break label34;
                           }
                        }

                        var10000 = var2;
                     }

                     var10000[var3] = -1;
                  }

                  var3++;
                  if (!var1) {
                     continue;
                  }
               }

               var10000 = var2;
               break;
            }

            return var10000;
         }

         var10000 = F();
      }

      return var10000;
   }

   private static Path D() {
      return rh.D("items.json");
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public static synchronized void H(i2 var0) {
      boolean var10000 = iq.Mk;
      Path var2 = D();
      boolean var1 = var10000;
      Path var7 = var2;
      if (var1) {
         try {
            JsonElement var3 = JsonParser.parseString(Files.readString(var7, StandardCharsets.UTF_8));
            Object var8 = var3;
            if (!var1) {
               if (var3 == null) {
                  throw new IOException("not a JSON object");
               }

               var8 = var3;
            }

            if (!var1) {
               if (!var8.isJsonObject()) {
                  throw new IOException("not a JSON object");
               }

               var8 = X.fromJson((JsonObject)var3, im.c.class);
            }

            im.c var4 = (im.c)var8;
            if (!var1) {
               if (var4 == null) {
                  throw new IOException("empty");
               }

               T(var0, var4);
            }
         } catch (Exception var6) {
            p(var2, var6);
         }
      } else if (Files.exists(var2)) {
         label31:
         try {
            var7 = var2;
            break label31;
         } catch (Exception var5) {
            p(var2, var5);
         }
      }
   }

   public static synchronized void t(i2 var0) {
      im.c var1 = new im.c();
      i(var0, var1);
      Path var2 = D();

      try {
         Files.createDirectories(var2.getParent());
         Path var3 = var2.resolveSibling(var2.getFileName() + ".tmp");
         Files.writeString(var3, X.toJson(var1), StandardCharsets.UTF_8);

         try {
            Files.move(var3, var2, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
         } catch (IOException var5) {
            Files.move(var3, var2, StandardCopyOption.REPLACE_EXISTING);
         }
      } catch (IOException var6) {
         gw.b("Rig", "Could not save casino game data: {}", new Object[]{var6.getMessage()});
      }
   }

   private static void p(Path var0, Exception var1) {
      gw.b("Rig", "Casino game data was unreadable ({}); starting from defaults", new Object[]{var1.getMessage()});

      try {
         Files.move(var0, var0.resolveSibling(var0.getFileName() + ".bad"), StandardCopyOption.REPLACE_EXISTING);
      } catch (IOException var3) {
      }
   }

   public static void i(i2 var0, im.c var1) {
      r var3 = r.w();
      r4 var4 = r4.u();
      i_ var5 = i_.d();
      var1.g = var3.d();
      var1.d = var3.w$Z();
      var1.s = var3.y().name();
      var1.Y = var3.x();
      var1.n = var3.k();
      var1.Z = w(var3.y);
      var1.k = w(var3.h);
      var1.x = W(var3, true);
      var1.y = W(var3, false);
      var1.W = n(var3, true);
      var1.i = n(var3, false);
      var1.H = w(var4.t);
      var1.D = w(var4.K);
      var1.f = w(var4.R);
      boolean var10000 = iq.Mk;
      var1.h = var4.v.name();
      var1.V = var4.E();
      boolean var2 = var10000;
      var1.m = w(var5.u);
      var1.c = w(var5.g);
      in var6 = in.q();
      var1.F = new int[10];
      int var7 = 1;

      while (true) {
         if (var7 <= 10) {
            if (var2) {
               break;
            }

            int var10001 = var7 - 1;
            int var10002 = var7;
            if (!var2) {
               var10002 = u(var7) ? var6.getTemplateIdForValue(var7) : -1;
            }

            var1.F[var10001] = var10002;
            var7++;
            if (!var2) {
               continue;
            }
         }

         var1.C = n.y().l();
         break;
      }

      i0 var10 = i0.v();
      int[] var8 = var10.G();
      var1.Q = new int[var8.length];
      int var9 = 0;

      while (true) {
         if (var9 < var8.length) {
            var1.Q[var9] = var10.getTemplateIdForValue(var8[var9]);
            if (var2) {
               break;
            }

            var9++;
            if (!var2) {
               continue;
            }
         }

         var1.A = var10.E();
         var1.K = z(iw.b());
         var1.p = z(ir.Q());
         var1.t = var0.n();
         break;
      }
   }

   public static void T(i2 var0, im.c var1) {
      int[] var14 = null;
      int var20 = 0;
      com.larpclient.loader.features.q3.iw var17 = null;
      int[] var22 = null;
      com.larpclient.loader.features.q3.ir var18 = null;
      int[] var24 = null;
      im.c var10002 = null;
      int var15 = 0;
      i0 var16 = null;
      boolean var2;
      r var3;
      r4 var4;
      i_ var5;
      r var12;
      String var19;
      label126: {
         boolean var10000 = iq.Mk;
         var3 = r.w();
         var4 = r4.u();
         var5 = i_.d();
         var2 = var10000;
         var3.Z(var1.Y);
         var12 = var3;
         var19 = var1.n;
         if (!var2) {
            var3.x(var1.n);
            var12 = var3;
            if (var1.s == null) {
               var19 = r.u.J.name().toLowerCase();
               break label126;
            }

            var19 = var1.s;
         }

         var19 = var19.toLowerCase();
      }

      var12.a(var19);
      var3.c(var1.d);
      var3.y = P(var1.Z, var3.y);
      if (!var2) {
         var3.h = P(var1.k, var3.h);
         var3.f(var1.g);
         z(var3, var1.x, true);
         K(var3, var1.W, true);
         if (!var1.g) {
            z(var3, var1.y, false);
            K(var3, var1.i, false);
         }

         var4.t = P(var1.H, var4.t);
         var4.K = P(var1.D, var4.K);
         var4.R = P(var1.f, var4.R);
         var4.v = M(var1.h, var4.v);
         var4.d(var1.V);
         var5.u = P(var1.m, var5.u);
         var5.g = P(var1.c, var5.g);
      }

      in var6 = in.q();
      int var7 = 1;

      while (true) {
         if (var7 <= 10) {
            if (var2) {
               break;
            }

            label114: {
               label135: {
                  label111:
                  if (u(var7)) {
                     im.c var13 = var1;
                     if (!var2) {
                        if (var1.F == null) {
                           break label111;
                        }

                        var13 = var1;
                     }

                     var14 = var13.F;
                     if (var2) {
                        break label135;
                     }

                     if (var13.F.length >= var7) {
                        var14 = var1.F;
                        break label135;
                     }
                  }

                  var15 = -1;
                  break label114;
               }

               var15 = var14[var7 - 1];
            }

            int var8 = var15;
            var6.setTemplateIdForValue(var7, var8);
            var7++;
            if (!var2) {
               continue;
            }
         }

         n.y().Z(var1.C);
         break;
      }

      i0 var10 = i0.v();
      int[] var11 = var10.G();
      int var9 = 0;

      while (true) {
         if (var9 < var11.length) {
            var16 = var10;
            if (var2) {
               break;
            }

            int var25;
            label90: {
               label89: {
                  label132: {
                     var20 = var11[var9];
                     var10002 = var1;
                     if (!var2) {
                        if (var1.Q == null) {
                           break label132;
                        }

                        var10002 = var1;
                     }

                     if (var2) {
                        break label89;
                     }

                     if (var10002.Q.length > var9) {
                        var10002 = var1;
                        break label89;
                     }
                  }

                  var25 = -1;
                  break label90;
               }

               var25 = var10002.Q[var9];
            }

            var10.setTemplateIdForValue(var20, var25);
            var9++;
            if (!var2) {
               continue;
            }
         }

         var16 = var10;
         break;
      }

      label74: {
         var16.k(var1.A);
         var17 = iw.b();
         im.c var21 = var1;
         if (!var2) {
            if (var1.K != null) {
               var22 = var1.K;
               break label74;
            }

            var21 = var1;
         }

         var22 = var21.F;
      }

      label68: {
         V(var17, var22);
         var18 = ir.Q();
         im.c var23 = var1;
         if (!var2) {
            if (var1.p != null) {
               var24 = var1.p;
               break label68;
            }

            var23 = var1;
         }

         var24 = var23.K;
      }

      V(var18, var24);
      var0.S(var1.t);
      if (in.Z) {
         iq.Mk = !var2;
      }
   }

   private static boolean u(int var0) {
      boolean var1 = iq.Mk;
      int var10000 = var0;
      if (!var1) {
         if (var0 != 1) {
            var10000 = var0;
            if (!var1) {
               if (var0 < 3) {
                  return false;
               }

               var10000 = var0;
            }

            if (var1) {
               return (var10000 != 0);
            }

            if (var10000 > 10) {
               return false;
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   private static int[] z(in var0) {
      int[] var2 = new int[9];
      int var3 = 1;
      boolean var1 = iq.Mk;

      int[] var10000;
      while (true) {
         if (var3 <= 9) {
            var10000 = var2;
            if (var1) {
               break;
            }

            var2[var3 - 1] = var0.getTemplateIdForValue(var3);
            var3++;
            if (!var1) {
               continue;
            }
         }

         var10000 = var2;
         break;
      }

      return var10000;
   }

   private static void V(in var0, int[] var1) {
      int[] var10002 = null;
      int var3 = 1;
      boolean var2 = iq.Mk;

      while (var3 <= 9) {
         int var4;
         label30: {
            label29: {
               label38: {
                  var10002 = var1;
                  if (!var2) {
                     if (var1 == null) {
                        break label38;
                     }

                     var10002 = var1;
                  }

                  if (var2) {
                     break label29;
                  }

                  if (var10002.length >= var3) {
                     var10002 = var1;
                     break label29;
                  }
               }

               var4 = -1;
               break label30;
            }

            var4 = var10002[var3 - 1];
         }

         var0.setTemplateIdForValue(var3, var4);
         var3++;
         if (var2) {
            break;
         }
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static Item P(String var0, Item var1) {
      boolean var2 = iq.Mk;
      Object var10000 = var0;
      if (!var2) {
         if (var0 == null) {
            return var1;
         }

         var10000 = var0;
      }

      if (var2) {
         try {
            return (Item)var10000;
         } catch (Exception var4) {
            return var1;
         }
      } else {
         if (var10000.isBlank()) {
            return var1;
         }

         label18:
         try {
            var10000 = BuiltInRegistries.ITEM.getValue(Identifier.parse(var0));
            break label18;
         } catch (Exception var5) {
            return var1;
         }
      }
   }

   private static String w(Item var0) {
      return BuiltInRegistries.ITEM.getKey(var0).toString();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static r4.y M(String var0, r4.y var1) {
      boolean var2 = iq.Mk;
      String var10000 = var0;
      label18:
      if (var2) {
         try {
            return ((r4.y)null).valueOf(var10000);
         } catch (IllegalArgumentException var4) {
            return var1;
         }
      } else {
         if (var0 == null) {
            return var1;
         }

         try {
            var10000 = var0;
            break label18;
         } catch (IllegalArgumentException var5) {
            return var1;
         }
      }
   }

   private static void z(r var0, String[] var1, boolean var2) {
      boolean var3 = iq.Mk;
      String[] var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      int var5 = var10000.length;
      if (!var3) {
         if (var5 < 9) {
            return;
         }

         var5 = 0;
      }

      int var4 = var5;

      while (var4 < 9) {
         var0.E(var2, var4, P(var1[var4], var0.P(var2, var4)));
         var4++;
         if (var3) {
            break;
         }
      }
   }

   private static String[] W(r var0, boolean var1) {
      String[] var6 = null;
      boolean var10000 = iq.Mk;
      String[] var3 = new String[9];
      boolean var2 = var10000;
      int var4 = 0;

      while (true) {
         if (var4 < 9) {
            Item var5 = var0.P(var1, var4);
            var6 = var3;
            if (var2) {
               break;
            }

            Item var10002 = var5;
            if (!var2) {
               var10002 = var5 == null ? Items.PAPER : var5;
            }

            var3[var4] = w(var10002);
            var4++;
            if (!var2) {
               continue;
            }
         }

         var6 = var3;
         break;
      }

      return var6;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private static void K(r var0, String[] var1, boolean var2) {
      String[] var9 = null;
      boolean var3 = iq.Mk;
      String[] var10000 = var1;
      if (!var3) {
         if (var1 == null) {
            return;
         }

         var10000 = var1;
      }

      if (var10000.length >= 9) {
         RegistryOps var4 = VanillaRegistries.createWorldLookup().createSerializationContext(JsonOps.INSTANCE);
         int var5 = 0;

         while (var5 < 9) {
            label49: {
               label64: {
                  var9 = var1;
                  int var10001 = var5;
                  if (!var3) {
                     if (var1[var5] == null) {
                        break label49;
                     }

                     var9 = var1;
                     if (var3) {
                        break label64;
                     }

                     var10001 = var5;
                  }

                  if (((Object[])var9)[var10001].isBlank()) {
                     break label49;
                  }

                  try {
                     var9 = ItemStack.CODEC.parse(var4, JsonParser.parseString(var1[var5])).result().orElse(ItemStack.EMPTY);
                  } catch (Exception var8) {
                     gw.b("Rig", "Could not restore Paper item metadata for slot {}", new Object[]{var5 + 1});
                     break label49;
                  }
               }

               try {
                  ItemStack var6 = (ItemStack)var9;
                  if (!var3 && !var6.isEmpty()) {
                     var0.e(var2, var5, var6);
                  }
               } catch (Exception var7) {
                  gw.b("Rig", "Could not restore Paper item metadata for slot {}", new Object[]{var5 + 1});
               }
            }

            var5++;
            if (var3) {
               break;
            }
         }
      }
   }

   private static String[] n(r var0, boolean var1) {
      String[] var7 = null;
      boolean var10000 = iq.Mk;
      RegistryOps var3 = VanillaRegistries.createWorldLookup().createSerializationContext(JsonOps.INSTANCE);
      String[] var4 = new String[9];
      boolean var2 = var10000;
      int var5 = 0;

      while (true) {
         if (var5 < 9) {
            ItemStack var6 = var0.z(var1, var5);
            var7 = var4;
            if (var2) {
               break;
            }

            String var8;
            label31: {
               label41: {
                  Object var10002 = var6;
                  if (!var2) {
                     if (var6 == null) {
                        break label41;
                     }

                     var10002 = var6;
                  }

                  if (!var2) {
                     if (var10002.isEmpty()) {
                        break label41;
                     }

                     var10002 = ItemStack.CODEC.encodeStart(var3, var6).result().<String>map(X::toJson).orElse("");
                  }

                  var8 = (String)var10002;
                  break label31;
               }

               var8 = "";
            }

            var4[var5] = var8;
            var5++;
            if (!var2) {
               continue;
            }
         }

         var7 = var4;
         break;
      }

      return var7;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class c {
      public boolean g = true;
      public boolean d = false;
      public String s = r.u.J.name();
      public String Y = "Host";
      public String n = "Viewer";
      public String Z = "minecraft:apple";
      public String k = "minecraft:diamond";
      public String[] x;
      public String[] y;
      public String[] W;
      public String[] i;
      public String H = "minecraft:stone";
      public String D = "minecraft:cobblestone";
      public String f = "minecraft:diamond";
      public String h = ((r4.y)null).Y.name();
      public int[] V;
      public String m = "minecraft:tnt";
      public String c = "minecraft:paper";
      public int[] F = im.p(10);
      public int[] C = im.p(11);
      public int[] Q = im.p(8);
      public int A = 0;
      public int[] K = im.p(9);
      public int[] p = im.p(9);
      public int[] t = im.F();
   }
}
