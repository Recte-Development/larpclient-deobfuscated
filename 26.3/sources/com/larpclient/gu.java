package com.larpclient;

import com.larpclient.loader.nm;
import com.larpclient.module.Module;
import com.larpclient.module.od;
import com.larpclient.module.ot;
import com.larpclient.module.vd;
import com.larpclient.module.wf;
import com.larpclient.module.wi;
import com.larpclient.module.x5;
import com.larpclient.module.x_;
import com.larpclient.module.xj;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.world.item.ItemStack;

public final class gu {
   private static  Set<String> Z;
   private static  String[] a;
   private static  String[] b;

   private gu() {
   }

   public static com.larpclient.module.m A() {
      return com.larpclient.loader.pv.Z();
   }

   public static List<Module> A$ListModule() {
      return A().E();
   }

   public static List<Module> G() {
      return A$ListModule();
   }

   public static boolean n() {
      try {
         com.larpclient.loader.pv.Z().f().E();
         return true;
      } catch (IOException var1) {
         gw.F("Config", "HUD profile save failed", var1);
         return false;
      }
   }

   public static void L() {
      nm.B();
   }

   public static void i() {
      t.i().H("HUD save failed", "Edits remain in memory. Reopen the editor to retry.", t.c.m, 6000L);
   }

   public static String n$String() {
      return com.larpclient.loader.pv.Z().f().x();
   }

   public static boolean s(String var0) {
      return com.larpclient.loader.pv.Z().f().t(var0);
   }

   public static void A(String var0, boolean var1) {
      com.larpclient.loader.pv.Z().f().m(var0, var1);
   }

   public static boolean U() {
      try {
         com.larpclient.loader.pv.Z().f().T();
         return true;
      } catch (IOException var1) {
         gw.F("Config", "HUD lock save failed", var1);
         return false;
      }
   }

   public static boolean c() {
      return mz.c().a;
   }

   public static boolean C() {
      return mz.c().h;
   }

   public static double d() {
      return mz.c().N;
   }

   public static boolean T() {
      return mz.c().i;
   }

   public static mk.v K() {
      return mz.c().R();
   }

   public static boolean B(String var0) {
      return Z.contains(var0);
   }

   public static List<com.larpclient.module.p<?>> C(String var0) {
      boolean var10000 = mz.Y;
      xj var2 = xj.G();
      boolean var1 = var10000;
      String var5 = var0;
      if (!var1) {
         if (!B(var0)) {
            return List.of();
         }

         var5 = var0;
      }

      String var10001;
      var10001 = "target";
      label48:
      if (!var1) {
         if (!var5.equals(var10001)) {
            var5 = var0;
            var10001 = "staffs";
            if (var1) {
               break label48;
            }

            if (!var0.equals(var10001)) {
               xj var6 = var2;
               if (!var1) {
                  if (var2 == null) {
                     return List.of();
                  }

                  var6 = var2;
               }

               return var6.m(var0);
            }
         }

         var5 = var0;
         var10001 = "target";
      }

      Module var3 = var5.equals(var10001) ? rm.O(od.class) : rm.O(x5.class);
      ArrayList var4 = new ArrayList();
      if (var3 != null) {
         var4.addAll(var3.getSettings());
      }

      if (var2 != null) {
         var4.addAll(var2.m(var0));
      }

      return List.copyOf(var4);
   }

   public static boolean z(String var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(mz.Y));
      xj var2 = xj.G();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      if (var2 != null) {
         String var6 = var0;
         if (!var1) {
            if (!B(var0)) {
               return false;
            }

            var6 = var0;
         }

         String var3 = var6;
         byte var4 = -1;
         var10000 = var3.hashCode();
         label209:
         if (!var1) {
            switch (var10000) {
               case -213424028:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("watermark")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 0;
                  if (!var1) {
                     break;
                  }
               case 3237038:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("info")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 1;
                  if (!var1) {
                     break;
                  }
               case 1227433863:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("modules")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 2;
                  if (!var1) {
                     break;
                  }
               case 93086015:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("armor")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 3;
                  if (!var1) {
                     break;
                  }
               case 503572695:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("keybinds")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 4;
                  if (!var1) {
                     break;
                  }
               case -1833928446:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("effects")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 5;
                  if (!var1) {
                     break;
                  }
               case 109641799:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("speed")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 6;
                  if (!var1) {
                     break;
                  }
               case 1397962786:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("crosshair")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 7;
                  if (!var1) {
                     break;
                  }
               case -892495469:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("staffs")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 8;
                  if (!var1) {
                     break;
                  }
               case 1272354024:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("notifications")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 9;
                  if (!var1) {
                     break;
                  }
               case -1179387371:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("island")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 10;
                  if (!var1) {
                     break;
                  }
               case -880905839:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("target")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 11;
                  if (!var1) {
                     break;
                  }
               case 250472040:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("cooldowns")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 12;
                  if (!var1) {
                     break;
                  }
               case -2020599460:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("inventory")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 13;
                  if (!var1) {
                     break;
                  }
               case 1123654140:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("keystrokes")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 14;
                  if (!var1) {
                     break;
                  }
               case 103900799:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("miner")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 15;
                  if (!var1) {
                     break;
                  }
               case 230944667:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("builder")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 16;
                  if (!var1) {
                     break;
                  }
               case 106669752:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("pilot")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 == 0) {
                     break;
                  }

                  var4 = 17;
                  if (!var1) {
                     break;
                  }
               case -1206091904:
                  var10000 = (com.larpclient.DecompiledValues.integer(var3.equals("hunter")));
                  if (var1) {
                     break label209;
                  }

                  if (var10000 != 0) {
                     var4 = 18;
                  }
            }

            var10000 = var4;
         }

         if (!var1) {
            switch (var10000) {
               case 0:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.m()));
                  break;
               case 1:
                  var10000 = var2.e();
                  break;
               case 2:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.R()));
                  break;
               case 3:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.r()));
                  break;
               case 4:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.B()));
                  break;
               case 5:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.c()));
                  break;
               case 6:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.Y()));
                  break;
               case 7:
                  var10000 = (com.larpclient.DecompiledValues.integer(wf.s()));
                  break;
               case 8:
                  var10000 = (com.larpclient.DecompiledValues.integer(x5.e()));
                  break;
               case 9:
                  var10000 = 1;
                  break;
               case 10:
                  var10000 = (com.larpclient.DecompiledValues.integer(x_.n()));
                  break;
               case 11:
                  label238: {
                     od var5 = rm.O(od.class);
                     od var8 = var5;
                     if (!var1) {
                        if (var5 == null) {
                           break label238;
                        }

                        var8 = var5;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var8.isOperational()));
                     if (var1) {
                        break;
                     }

                     if (var10000 != 0) {
                        var10000 = 1;
                        break;
                     }
                  }

                  var10000 = 0;
                  break;
               case 12:
               case 13:
               case 14:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.t(var0)));
                  break;
               case 15:
               case 16:
               case 17:
               case 18:
                  var10000 = ho.X(var0).q() != null ? 1 : 0;
                  break;
               default:
                  var10000 = (com.larpclient.DecompiledValues.integer(var2.isOperational()));
            }
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      } else {
         return false;
      }
   }

   public static boolean p() {
      Minecraft var0 = Minecraft.getInstance();
      return var0.gui.screen() instanceof p1;
   }

   public static void y(ho.g var0) {
      Minecraft var1 = Minecraft.getInstance();
      var1.gui.setScreen(p1.M(var1.gui.screen(), var0));
   }

   public static boolean z() {
      return ot.g();
   }

   public static String N(UUID var0, String var1) {
      return s9.k(var0, var1);
   }

   public static int z(int var0) {
      return wi.x(var0);
   }

   public static GuiGraphicsExtractor i(GuiGraphicsExtractor var0) {
      return h4.Q(var0, false, false);
   }

   public static boolean W() {
      return x_.n();
   }

   public static boolean k() {
      return x_.B();
   }

   public static boolean l() {
      return wf.s();
   }

   public static int j() {
      return wf.c();
   }

   public static void o(GuiGraphicsExtractor var0, int var1, int var2) {
      wf.l(var0, var1, var2);
   }

   public static void C(GuiGraphicsExtractor var0, int var1, int var2, int var3, boolean var4) {
      boolean var10000 = mz.Y;
      x_ var6 = x_.O();
      boolean var5 = var10000;
      x_ var7 = var6;
      if (!var5) {
         if (var6 == null) {
            return;
         }

         var7 = var6;
      }

      var7.U(var0, var1, var2, var3, var4);
   }

   public static void S(GuiGraphicsExtractor var0, int var1, int var2) {
      t.k(var0, var1, var2);
   }

   public static boolean i$Z() {
      boolean var0 = mz.Y;
      if (r2.Q() == null) {
         boolean var10000 = hq.u();
         if (var0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   public static boolean x() {
      return x5.e();
   }

   public static boolean f() {
      return x5.k();
   }

   public static List<p6.f> E() {
      return x5.Y().stream().map(var0 -> new p6.f(var0.name(), var0.status().K, ItemStack.EMPTY, var0.info(), var0.status().F)).toList();
   }

   public static boolean J() {
      return vd.L() != null;
   }

   public static String Q() {
      boolean var10000 = mz.Y;
      vd var1 = vd.L();
      boolean var0 = var10000;
      vd var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return "Blackjack";
         }

         var2 = var1;
      }

      return var2.getDisplayName();
   }

   public static List<String[]> h() {
      boolean var10000 = mz.Y;
      vd var1 = vd.L();
      boolean var0 = var10000;
      vd var2 = var1;
      if (!var0) {
         if (var1 == null) {
            return List.of(
               new String[]{"Drawing", "Dealer"},
               new String[]{"Player", "18"},
               new String[]{"Dealer", "6"},
               new String[]{"Dealer plan", "A"}
            );
         }

         var2 = var1;
      }

      return var2.U$ListString();
   }

   public static List<ho.m> Q$Listhom() {
      return ho.s();
   }

   public static void w(GuiGraphicsExtractor var0, int var1, int var2, boolean var3) {
      hq.T(var0, var1, var2, var3);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
