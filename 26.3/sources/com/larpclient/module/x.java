package com.larpclient.module;

import com.larpclient.gw;
import com.larpclient.kt;
import com.larpclient.qc;
import com.larpclient.loader.f5;
import com.larpclient.loader.fa;
import com.larpclient.loader.fd;
import com.larpclient.loader.fk;
import com.larpclient.loader.fn;
import com.larpclient.loader.n8;
import com.larpclient.loader.n9;
import com.larpclient.loader.nc;
import com.larpclient.loader.nf;
import com.larpclient.loader.no;
import com.larpclient.loader.p4;
import com.larpclient.loader.pd;
import com.larpclient.loader.pz;
import com.larpclient.loader.u9;
import com.larpclient.loader.up;
import com.larpclient.loader.uv;
import com.larpclient.loader.features.q3.ib;
import com.larpclient.loader.features.q3.ie;
import com.larpclient.loader.features.q3.is;
import com.larpclient.loader.features.q3.r1;
import com.larpclient.loader.features.q3.rf;
import com.larpclient.loader.features.q3.rp;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.NoteBlock;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.HitResult.Type;

public final class x {
   private static  String[] Q;
   private static  String[] L;
   private static  String[] a;
   private static  String[] b;

   private x() {
   }

   private static String w(String var0) {
      boolean var1 = vd.P;
      String var10000 = var0;
      if (!var1) {
         if (var0.isEmpty()) {
            return var0;
         }

         var10000 = var0.substring(0, 1).toUpperCase(Locale.ROOT);
      }

      return var10000 + var0.substring(1).toLowerCase(Locale.ROOT);
   }

   private static int q(String var0) {
      boolean var1;
      int var10000;
      String var2 = var0;
      byte var3 = -1;
      var1 = vd.P;
      var10000 = var2.hashCode();
      label45:
      if (!var1) {
         switch (var10000) {
            case -2140712735:
               var10000 = (var2.equals("Hand 2") ? 1 : 0);
               if (var1) {
                  break label45;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 0;
               if (!var1) {
                  break;
               }
            case -2140712734:
               var10000 = (var2.equals("Hand 3") ? 1 : 0);
               if (var1) {
                  break label45;
               }

               if (var10000 == 0) {
                  break;
               }

               var3 = 1;
               if (!var1) {
                  break;
               }
            case 2043054649:
               var10000 = (var2.equals("Dealer") ? 1 : 0);
               if (var1) {
                  break label45;
               }

               if (var10000 != 0) {
                  var3 = 2;
               }
         }

         var10000 = var3;
      }

      if (!var1) {
         switch (var10000) {
            case 0:
               var10000 = 1;
               break;
            case 1:
               var10000 = 2;
               break;
            case 2:
               var10000 = -1;
               break;
            default:
               var10000 = 0;
         }
      }

      return var10000;
   }

   private static String c(int var0) {
      boolean var1 = vd.P;
      int var10000 = var0;
      if (!var1) {
         if (var0 < 0) {
            return "Dealer";
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000 == 1) {
            return "Hand 2";
         }

         var10000 = var0;
      }

      return var10000 == 2 ? "Hand 3" : "Player";
   }

   private static void y(u9 var0, List<String[]> var1, int var2) {
      int var4 = 0;
      boolean var3 = vd.P;

      while (true) {
         if (var4 < var2) {
            if (var3) {
               break;
            }

            String var6;
            String[] var10001;
            label33: {
               var10001 = new String[2];
               int var10004 = var2;
               if (!var3) {
                  if (var2 == 1) {
                     var6 = "Player";
                     break label33;
                  }

                  var10004 = var4 + 1;
               }

               var6 = "Hand " + var10004;
            }

            var10001[0] = var6;
            var10001[1] = var0.handText(var4);
            var1.add(var10001);
            var4++;
            if (!var3) {
               continue;
            }
         }

         var1.add(new String[]{"Dealer", var0.handText(-1)});
         var4 = var0.countTemplates();
         break;
      }

      String[] var5;
      String var8;
      label24: {
         var5 = new String[]{"Cards learned", null};
         int var7 = var4;
         if (!var3) {
            if (var4 == 0) {
               var8 = "None, open the table once";
               break label24;
            }

            var7 = var4;
         }

         var8 = Integer.toString(var7);
      }

      var5[1] = var8;
      var1.add(var5);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   abstract static class a extends vd {
      private final boolean K;
      private final int k;
      private final i H;
      private static  String[] a;
      private static  String[] b;

      a(String var1, String var2, qc var3, boolean var4, int var5, kt var6) {
         super(var1, var2, var3);
         this.K = var4;
         boolean var10000 = vd.P;
         this.k = var5;
         String[] var8 = new String[var5];
         int var9 = 0;
         boolean var7 = var10000;

         while (true) {
            if (var9 < var5) {
               var8[var9] = Integer.toString(var9 + 1);
               if (var7) {
                  break;
               }

               var9++;
               if (!var7) {
                  continue;
               }
            }

            this.H = this.addSetting(new i("Winner", "Which piece is shown as the winner", "1", var8) {
               @Override
               public String getModeLabel(String var1) {
                  return a.this.o(Integer.parseInt(var1));
               }
            });
            this.u("Side Bind", "Advance to the next winner", this::R);
            this.e("Dispenser Bind", var6);
            this.i("Select table", var6);
            this.w();
            this.b();
            this.L();
            this.r();
            this.H.h(var1x -> this.applySettings());
            break;
         }
      }

      private f5 d() {
         return (f5)this.H();
      }

      private String o(int var1) {
      com.larpclient.loader.f5 var6 = null;
      java.lang.String var8 = null;
      java.lang.String var9 = null;
         boolean var2;
         String var3;
         label91: {
            var2 = vd.P;
            int var10000 = (this.K ? 1 : 0);
            if (!var2) {
               if (this.K) {
                  label83: {
                     label82: {
                        Minecraft var5 = Minecraft.getInstance();
                        if (!var2) {
                           if (var5 == null) {
                              break label82;
                           }

                           var5 = Minecraft.getInstance();
                        }

                        if (var5.level != null) {
                           var6 = this.d();
                           break label83;
                        }
                     }

                     var6 = null;
                  }

                  label74: {
                     f5 var4 = var6;
                     f5 var7 = var4;
                     if (!var2) {
                        if (var4 == null) {
                           var8 = "";
                           break label74;
                        }

                        var7 = var4;
                     }

                     var8 = var7.choiceName(var1);
                  }

                  var3 = var8;
                  if (!var2) {
                     break label91;
                  }
               }

               var10000 = var1;
            }

            label64: {
               label63: {
                  if (!var2) {
                     if (var10000 < 1) {
                        break label63;
                     }

                     var10000 = var1;
                  }

                  if (var10000 < x.L.length) {
                     var9 = x.L[var1];
                     break label64;
                  }
               }

               var9 = "";
            }

            var3 = var9;
         }

         int var11;
         label54: {
            label94: {
               String var10 = var3;
               if (!var2) {
                  if (var3 == null) {
                     break label94;
                  }

                  var10 = var3;
               }

               var11 = (var10.isBlank() ? 1 : 0);
               if (var2) {
                  break label54;
               }

               if (var11 == 0) {
                  return var3;
               }
            }

            var11 = (this.K ? 1 : 0);
         }

         if (!var2) {
            if (var11 != 0) {
               return "Horse " + var1;
            }

            var11 = var1;
         }

         return Integer.toString(var11);
      }

      private void R() {
         this.H.setValue(Integer.toString(Integer.parseInt(this.H.getValue()) % this.k + 1));
         Z(this.getName() + " winner: " + this.H.getModeLabel(this.H.getValue()));
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         f5 var2 = this.d();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            f5 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.choose(Integer.parseInt(this.H.getValue()));
         }
      }

      @Override
      protected String targetName() {
         return "Winner";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         var1.add(new String[]{"Table", this.d().status()});
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class b extends x.a {
      private static  String[] c;
      private static  String[] e;

      public b() {
         super("Horse Racing", "Makes the horse armor you pick look like the winner", qc.N, true, 3, kt.t);
      }

      @Override
      protected fd newLocalRig() {
         return new ie();
      }

      public static void s(Supplier<pd> var0, Supplier<pd> var1) {
         l(x.b.class, var0, var1);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String d(int var0, int var1) { return ""; }
   }

   public static final class c extends vd {
      private final i N = this.addSetting(new i("Winner", "Which of the two items is shown as the winner", "1", "1", "2") {
         private static  String[] c;
         private static  String[] d;

         @Override
         public String getModeLabel(String var1) {
            boolean var2 = vd.P;
            String var10000 = "1";
            if (!var2) {
               var10000 = "1".equals(var1) ? "First item" : "Second item";
            }

            return var10000;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1) { return ""; }
      });
      private static  String[] a;
      private static  String[] b;

      @Override
      public String getDisplayName() {
         return "50/50";
      }

      @Override
      public List<String> getSearchAliases() {
         return List.of("50/50", "fifty fifty");
      }

      public c() {
         super("50-50", "Makes your pick look like the 50/50 winner without touching the real pull", qc.K);
         this.W("Side Bind", "Switch the winning item", this::x, true);
         this.e("Dispenser Bind", kt.i);
         this.i("Select table", kt.i);
         this.w();
         this.b();
         this.L();
         this.r();
         this.N.h(var1 -> this.applySettings());
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.c();
      }

      public static void A(Supplier<fk> var0, Supplier<fk> var1) {
         l(x.c.class, var0, var1);
      }

      private fk C() {
         return (fk)this.H();
      }

      private void x() {
         this.N.setValue(this.N.b("1") ? "2" : "1");
         Z("50/50 winner: " + this.N.getModeLabel(this.N.getValue()));
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         fk var2 = this.C();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            fk var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.choose(Integer.parseInt(this.N.getValue()));
         }
      }

      @Override
      protected String targetName() {
         return "Winner";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var2 = vd.P;
         String[] var10001 = new String[2];
         String[] var10002 = var10001;
         byte var10003 = 0;
         String var10004 = "Table screen";
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = this.C().connected() ? "Open" : "Closed";
         }

         var10002[var10003] = var10004;
         var1.add(var10001);
      }

      @Override
      protected boolean screenAllowsBinds(Minecraft var1) {
         boolean var10000 = vd.P;
         fk var3 = this.C();
         boolean var2 = var10000;
         fk var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return false;
            }

            var4 = var3;
         }

         var10000 = var4.connected();
         return var2 ? var10000 : var10000;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class d extends vd {
      private final com.larpclient.module.z a = this.addSetting(new com.larpclient.module.z("Hands", "Number of player hands at the table", 1.0, 1.0, 3.0, 1.0));
      private final i e = this.addSetting(new i("Draw For", "Auto prepares the player's safe draws at 12 to 16, then the dealer's losing draw once the player stands at 17. Player or Dealer keeps one side", "Auto", "Auto", "Player", "Dealer"));
      private static  String[] b;
      private static  String[] c;

      public d() {
         super("Blackjack Force Only", "Sets up the dispenser for the draw you want, but the server still decides what drops", qc.q);
         this.W("Side Bind", "Cycle Auto, Player and Dealer", this::w, true);
         this.u("Import Hotbar Bind", "Read the card map templates from your hotbar", this::J);
         this.e("Dispenser Bind", kt.J);
         this.i("Select table", kt.J);
         this.w();
         this.b();
         this.L();
         this.h("Import hotbar cards", this::J, () -> {
            boolean var10000 = vd.P;
            com.larpclient.loader.j var2 = this.T();
            boolean var1 = var10000;
            com.larpclient.loader.j var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return "Import hotbar cards";
               }

               var3 = var2;
            }

            return var3.hasImportedTemplates() ? "Hotbar cards imported" : "Import hotbar cards";
         });
         this.r();
         this.e.h(var1 -> this.applySettings());
         this.a.h(var1 -> this.applySettings());
      }

      @Override
      protected fd newLocalRig() {
         return new ib();
      }

      public static void L(Supplier<com.larpclient.loader.j> var0, Supplier<com.larpclient.loader.j> var1) {
         l(x.d.class, var0, var1);
      }

      private com.larpclient.loader.j T() {
         return (com.larpclient.loader.j)this.H();
      }

      @Override
      protected String targetName() {
         return "Drawing";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var10000 = vd.P;
         com.larpclient.loader.j var3 = this.T();
         boolean var2 = var10000;
         x.y(var3, var1, (int)Math.round(this.a.getValue()));
         String[] var10001 = new String[2];
         String[] var10002 = var10001;
         byte var10003 = 0;
         String var10004 = "Card values";
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = var3.hasImportedTemplates() ? "From hotbar" : "From table slots";
         }

         var10002[var10003] = var10004;
         var1.add(var10001);
      }

      private void J() {
      java.lang.String var6 = null;
         boolean var10000 = vd.P;
         com.larpclient.loader.j var2 = this.T();
         boolean var1 = var10000;
         com.larpclient.loader.j var4 = var2;
         if (!var1) {
            if (var2 == null) {
               Z("Turn the game on to set it up");
               return;
            }

            var4 = var2;
         }

         String var3;
         label25: {
            var3 = var4.importHotbar();
            String var5 = var3;
            if (!var1) {
               if (var3 == null) {
                  var6 = "Blackjack Force Only: hotbar card maps imported";
                  break label25;
               }

               var5 = var3;
            }

            var6 = "Hotbar import failed: " + var5;
         }

         Z(var6);
         if (var3 == null) {
            var2.engine().save();
         }
      }

      private void w() {
         this.e.b();
         Z("Blackjack Force Only draws for: " + this.e.getValue());
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         com.larpclient.loader.j var2 = this.T();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            com.larpclient.loader.j var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var2.setHandCount((int)Math.round(this.a.getValue()));
               var3 = var2;
            }

            var3.setForceOnlySide(this.e.getValue());
         }
      }

      @Override
      public void onDisable() {
         super.onDisable();
         boolean var10000 = vd.P;
         com.larpclient.loader.j var2 = (com.larpclient.loader.j)this.U();
         boolean var1 = var10000;
         com.larpclient.loader.j var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var3 = var2;
         }

         var3.setForceOnlySide("auto");
      }

      @Override
      protected boolean screenAllowsBinds(Minecraft var1) {
         boolean var10000 = vd.P;
         com.larpclient.loader.j var3 = this.T();
         boolean var2 = var10000;
         com.larpclient.loader.j var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return false;
            }

            var4 = var3;
         }

         var10000 = var4.visibleScreen(var1);
         return var2 ? var10000 : var10000;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class e extends x.a {
      private static  String[] c;
      private static  String[] e;

      public e() {
         super("Armor Game", "Makes the armor piece you pick look like the winner", qc.l, false, 4, kt.H);
      }

      @Override
      protected fd newLocalRig() {
         return new is();
      }

      public static void k(Supplier<fa> var0, Supplier<fa> var1) {
         l(x.e.class, var0, var1);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String d(int var0, int var1) { return ""; }
   }

   public static final class f extends vd {
      private final i X = this.addSetting(new i("Parity", "Which parity is shown as the result", "Odd", "Odd", "Even"));
      private static  String[] a;
      private static  String[] b;

      public f() {
         super("Even or Odd", "Swaps the dealt map card for an even or odd one, whichever you picked", qc.W);
         this.u("Side Bind", "Switch between odd and even", this::v);
         this.e("Dispenser Bind", kt.D);
         this.i("Select table", kt.D);
         this.w();
         this.b();
         this.L();
         this.r();
         this.X.h(var1 -> this.applySettings());
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.e();
      }

      public static void h(Supplier<n9> var0, Supplier<n9> var1) {
         l(x.f.class, var0, var1);
      }

      private n9 A() {
         return (n9)this.H();
      }

      private void v() {
         this.X.setValue(this.X.b("Odd") ? "Even" : "Odd");
         Z("Even or Odd: " + this.X.getValue());
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         n9 var2 = this.A();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            n9 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var2.setParity(this.X.b("Even"));
               var3 = var2;
            }

            var3.engine().save();
         }
      }

      @Override
      protected String targetName() {
         return "Result";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         String var5;
         String[] var10001;
         label14: {
            boolean var10000 = vd.P;
            n9 var3 = this.A();
            var1.add(new String[]{"Next card", var3.pendingLabel()});
            boolean var2 = var10000;
            int var4 = var3.countTemplates();
            var10001 = new String[]{"Cards learned", null};
            int var10004 = var4;
            if (!var2) {
               if (var4 == 0) {
                  var5 = "None, open the table once";
                  break label14;
               }

               var10004 = var4;
            }

            var5 = Integer.toString(var10004);
         }

         var10001[1] = var5;
         var1.add(var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class g extends vd {
      private final i A;
      private final vp X;
      private static  String[] a;
      private static  String[] b;

      @Override
      public String setupSummary() {
      java.lang.StringBuilder var12 = null;
         boolean var1;
         up var2;
         String var10;
         label69: {
            label72: {
               boolean var10000 = vd.P;
               var2 = this.E();
               var1 = var10000;
               var10 = var2;
               if (!var1) {
                  if (var2 == null) {
                     return super.setupSummary();
                  }

                  var10 = this.X;
                  if (var1) {
                     break label72;
                  }

                  var10 = this.X.getValue();
               }

               if (var10 == null) {
                  var10 = "";
                  break label69;
               }

               var10 = this.X.getValue();
            }

            var10 = var10.trim();
         }

         label57: {
            String var3 = var10;
            var10 = var3;
            if (!var1) {
               if (!p(var3)) {
                  break label57;
               }

               var10 = "Slot targets: " + var3.substring(0, 3) + " / " + var3.substring(3, 6) + " / " + var3.substring(6);
            }

            String var4 = var10;
            if (!var1) {
               return super.setupSummary() + "\nFirst: " + q(var2.item(0)) + ", second: " + q(var2.item(1)) + ", middle: " + q(var2.item(2)) + "\n" + var4;
            }
         }

         int[] var5 = var2.slotTargets();
         StringBuilder var6 = new StringBuilder();
         int var7 = 0;

         label48: {
            while (var7 < 9) {
               var12 = var6;
               if (var1) {
                  break label48;
               }

               String var13;
               label44: {
                  label43: {
                     int var10001 = var7;
                     if (!var1) {
                        if (var7 <= 0) {
                           break label43;
                        }

                        var10001 = var7 % 3;
                     }

                     if (var10001 == 0) {
                        var13 = " / ";
                        break label44;
                     }
                  }

                  var13 = "";
               }

               var6.append(var13).append(var5[var7]);
               var7++;
               if (var1) {
                  break;
               }
            }

            var12 = var6;
         }

         String var14 = "Slot Targets needs exactly 9 digits, each 1, 2 or 3. Still using " + var12;
         return super.setupSummary() + "\nFirst: " + q(var2.item(0)) + ", second: " + q(var2.item(1)) + ", middle: " + q(var2.item(2)) + "\n" + var14;
      }

      @Override
      public String getDisplayName() {
         return "45/45/10";
      }

      @Override
      public List<String> getSearchAliases() {
         return List.of("45/45/10", "forty five");
      }

      private static boolean p(String var0) {
         return var0.matches("[123]{9}");
      }

      public g() {
         super("45-45-10", "Makes the item you pick look like the winner on the 45/45/10 table. Only on your screen", qc.j);
         boolean var10000 = vd.P;
         this.A = this.addSetting(new i("Winner", "Which item is shown as the winning one", "First", "First", "Second", "Middle"));
         this.X = this.addSetting(new vp("Slot Targets", "Nine digits, one per dispenser slot from top left: 1 first item, 2 second item, 3 middle item", "112132122").z("112132122"));
         this.u("Side Bind", "Cycle first, second and middle winner", this::q);
         boolean var1 = var10000;
         this.u("From Hand Bind", "Store the item in your hand as the item of the current Winner", () -> this.P());
         this.e("Dispenser Bind", kt.d);
         this.i("Select table", kt.d);
         this.w();
         this.b();
         this.L();
         this.r("Select first item", "first (45%) item", var0 -> true, "Pick an item", var1x -> this.v(0, var1x, "first"), () -> this.y(0));
         this.r("Select second item", "second (45%) item", var0 -> true, "Pick an item", var1x -> this.v(1, var1x, "second"), () -> this.y(1));
         this.r("Select middle item", "middle (10%) item", var0 -> true, "Pick an item", var1x -> this.v(2, var1x, "middle"), () -> this.y(2));
         this.r();
         this.A.h(var1x -> this.applySettings());
         this.X.h(var1x -> this.applySettings());
         if (var1) {
            Module.Z = !Module.Z;
         }
      }

      @Override
      protected fd newLocalRig() {
         return new rp();
      }

      public static void u(Supplier<up> var0, Supplier<up> var1) {
         l(x.g.class, var0, var1);
      }

      private up E() {
         return (up)this.H();
      }

      private String v(int var1, ItemStack var2, String var3) {
         boolean var4 = vd.P;
         up var5 = this.E();
         if (!var4) {
            if (var5 == null) {
               return "Turn the game on to set it up";
            }

            var5.setItem(var1, var2.getItem());
            var5.engine().save();
         }

         return "45/45/10 " + var3 + " item: " + var2.getHoverName().getString();
      }

      private String y(int var1) {
         boolean var10000 = vd.P;
         up var3 = this.E();
         boolean var2 = var10000;
         up var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return null;
            }

            var4 = var3;
         }

         return q(var4.item(var1));
      }

      private void P() {
         String var4;
         label14: {
            boolean var10000 = vd.P;
            n8 var2 = this.l();
            boolean var1 = var10000;
            n8 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  var4 = "Turn the game on to set it up";
                  break label14;
               }

               var3 = var2;
            }

            var4 = var3.fromHand(qc.j);
         }

         Z(var4);
      }

      private void q() {
         String var2;
         i var10000;
         label17: {
            boolean var1 = vd.P;
            var10000 = this.A;
            i var10001 = this.A;
            String var10002 = "First";
            if (!var1) {
               if (var10001.b(var10002)) {
                  var2 = "Second";
                  break label17;
               }

               var10001 = this.A;
               var10002 = "Second";
            }

            var2 = var10001.b(var10002) ? "Middle" : "First";
         }

         var10000.setValue(var2);
         Z("45/45/10 winner: " + this.A.getValue());
      }

      @Override
      protected void applySettings() {
      java.lang.String var8 = null;
         boolean var10000 = vd.P;
         up var2 = this.E();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            label49: {
               label54: {
                  var10000 = (boolean)var2;
                  if (!var1) {
                     if (var2 == null) {
                        return;
                     }

                     var2.setWinner(this.A.getValue());
                     var7 = this.X;
                     if (var1) {
                        break label54;
                     }

                     var10000 = (boolean)this.X.getValue();
                  }

                  if (var10000 == null) {
                     var8 = "";
                     break label49;
                  }

                  var7 = this.X.getValue();
               }

               var8 = ((String)var7).trim();
            }

            String var3 = var8;
            if (!var1) {
               if (p(var3)) {
                  int[] var4 = new int[9];
                  int var5 = 0;

                  while (var5 < 9) {
                     var4[var5] = var3.charAt(var5) - '0';
                     if (var1) {
                        return;
                     }

                     var5++;
                     if (var1) {
                        break;
                     }
                  }

                  var2.applySlotTargets(var4);
               }

               var2.engine().save();
            }
         }
      }

      @Override
      protected String targetName() {
         return "Winner";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var2;
         String var5;
         label24: {
            up var3 = this.E();
            boolean var10000 = vd.P;
            var1.add(new String[]{"Winner item", q(var3.winnerItem())});
            var2 = var10000;
            var5 = this;
            if (!var2) {
               if (this.X.getValue() == null) {
                  var5 = "";
                  break label24;
               }

               var5 = this.X.getValue();
            }

            var5 = var5.trim();
         }

         if (!var2 && !p(var5)) {
            var1.add(new String[]{"Slot Targets", "Invalid, see settings"});
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class j extends vd {
      private final i B = this.addSetting(new i("Target", "Who takes the next cards after the first two. Player draws are counted; dealer draws are prepared to reach at least the player's total without going over 9", "Player", "Player", "Dealer") {
         private static  String[] c;
         private static  String[] d;

         @Override
         public String getModeLabel(String var1) {
            boolean var2 = vd.P;
            String var10000 = var1;
            if (!var2) {
               var10000 = var1.equals("Player") ? "Player (count)" : "Dealer (prepared)";
            }

            return var10000;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1) { return ""; }
      });
      private static  String[] a;
      private static  String[] b;

      public j() {
         super("Mexican Jack", "Counts both hands and sets up the dealer's draws", qc.d);
         this.B.R("Drawing");
         this.u("Side Bind", "Switch between player and dealer drawing", this::K);
         this.e("Dispenser Bind", kt.N);
         this.i("Select table", kt.N);
         this.w();
         this.b();
         this.L();
         this.r();
         this.B.h(var1 -> this.applySettings());
      }

      @Override
      protected fd newLocalRig() {
         return new r1();
      }

      public static void A(Supplier<uv> var0, Supplier<uv> var1) {
         l(x.j.class, var0, var1);
      }

      private uv b() {
         return (uv)this.H();
      }

      private void K() {
         this.B.setValue(this.B.b("Player") ? "Dealer" : "Player");
         Z("Mexican Jack: " + this.B.getModeLabel(this.B.getValue()));
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         uv var2 = this.b();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            uv var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.setTarget(this.B.getValue().toLowerCase(Locale.ROOT));
         }
      }

      @Override
      protected String targetName() {
         return "Drawing";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var2;
         uv var3;
         String var7;
         String[] var10001;
         label25: {
            boolean var10000 = vd.P;
            var3 = this.b();
            var1.add(new String[]{"Player", var3.playerLabel()});
            var1.add(new String[]{"Dealer", var3.dealerLabel()});
            var2 = var10000;
            int var4 = var3.next();
            var10001 = new String[]{"Next card", null};
            int var10004 = var4;
            if (!var2) {
               if (var4 < 1) {
                  var7 = "none";
                  break label25;
               }

               var10004 = var4;
            }

            var7 = Integer.toString(var10004);
         }

         label19: {
            var10001[1] = var7;
            var1.add(var10001);
            int var5 = var3.countTemplates();
            var10001 = new String[]{"Cards learned", null};
            int var8 = var5;
            if (!var2) {
               if (var5 == 0) {
                  var7 = "None, open the table once";
                  break label19;
               }

               var8 = var5;
            }

            var7 = Integer.toString(var8);
         }

         var10001[1] = var7;
         var1.add(var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class k extends vd {
      private final i e = this.addSetting(new i("Target", "Whether the next card is made to read higher or lower", "Higher", "Higher", "Lower"));
      private static  String[] a;
      private static  String[] b;

      public k() {
         super("Higher or Lower", "Sets up the next card to be higher or lower than the reference card", qc.S);
         this.u("Side Bind", "Switch between higher and lower", this::X);
         this.e("Dispenser Bind", kt.K);
         this.i("Select table", kt.K);
         this.w();
         this.b();
         this.L();
         this.r();
         this.e.h(var1 -> this.applySettings());
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.w();
      }

      public static void h(Supplier<nc> var0, Supplier<nc> var1) {
         l(x.k.class, var0, var1);
      }

      private nc M() {
         return (nc)this.H();
      }

      private void X() {
         this.e.setValue(this.e.b("Higher") ? "Lower" : "Higher");
         Z("Higher or Lower: " + this.e.getValue());
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         nc var2 = this.M();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            nc var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.setTarget(this.e.getValue().toLowerCase(Locale.ROOT));
         }
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var2;
         nc var3;
         String var7;
         String[] var10001;
         label25: {
            var3 = this.M();
            boolean var10000 = vd.P;
            int var4 = var3.referenceValue();
            var2 = var10000;
            var10001 = new String[]{"Shown card", null};
            int var10004 = var4;
            if (!var2) {
               if (var4 < 1) {
                  var7 = "-";
                  break label25;
               }

               var10004 = var4;
            }

            var7 = Integer.toString(var10004);
         }

         label19: {
            var10001[1] = var7;
            var1.add(var10001);
            var1.add(new String[]{"Next card", var3.pendingLabel()});
            int var5 = var3.countTemplates();
            var10001 = new String[]{"Cards learned", null};
            int var8 = var5;
            if (!var2) {
               if (var5 == 0) {
                  var7 = "None, open the table once";
                  break label19;
               }

               var8 = var5;
            }

            var7 = Integer.toString(var8);
         }

         var10001[1] = var7;
         var1.add(var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class l extends vd {
      private final i k;
      private final vp[] c;
      private final com.larpclient.module.h[] u;
      private static  String[] a;
      private static  String[] b;

      public l() {
         boolean var10000 = vd.P;
         super("Baccarat", "Counts the hands and lines up card values for the next draws", qc.F);
         this.k = this.addSetting(new i("Target", "Which hand the automatic plan makes win. Off leaves the draws alone unless you queue a preset", "Player", "Player", "Banker", "Off") {
            private static  String[] c;
            private static  String[] d;

            @Override
            public String getModeLabel(String var1) {
               boolean var2 = vd.P;
               String var10000x = var1;
               if (!var2) {
                  var10000x = var1.equals("Off") ? "Off (presets only)" : var1;
               }

               return var10000x;
            }

            // $VF: Irreducible bytecode was duplicated to produce valid code
            static { /* Obfuscated string initialization removed. */ }

            private static String a(int var0, int var1) { return ""; }
         });
         this.c = new vp[5];
         this.u = new com.larpclient.module.h[5];
         boolean var1 = var10000;
         this.u("Side Bind", "Switch between player and banker", this::C);
         this.e("Player Dispenser Bind", kt.b);
         this.i("Select player table", kt.b);
         this.e("Banker Dispenser Bind", kt.q);
         this.i("Select banker table", kt.q);
         this.w();
         int var2 = 0;

         while (true) {
            if (var2 < 5) {
               int var3 = var2;
               this.c[var2] = this.addSetting(new vp("Preset " + (var2 + 1), "Up to three card values 1 to 9 separated by spaces, queued by the preset bind", ""));
               vp var4 = this.c[var2];
               if (var1) {
                  break;
               }

               var4.h(var1x -> this.applySettings());
               this.u[var2] = this.u("Preset " + (var2 + 1) + " Bind", "Queue the values in Preset " + (var2 + 1), () -> this.y(var3));
               var2++;
               if (!var1) {
                  continue;
               }
            }

            this.b();
            this.L();
            this.r();
            this.k.h(var1x -> this.applySettings());
            break;
         }
      }

      @Override
      protected fd newLocalRig() {
         return new rf();
      }

      public static void B(Supplier<pz> var0, Supplier<pz> var1) {
         l(x.l.class, var0, var1);
      }

      private pz i() {
         return (pz)this.H();
      }

      private static int[] m(String var0) {
         int[] var2 = new int[3];
         boolean var1 = vd.P;
         int var3 = 0;
         String var10000 = var0;
         if (!var1) {
            if (var0 == null) {
               return Arrays.copyOf(var2, var3);
            }

            var10000 = var0.trim();
         }

         for (String var7 : var10000.split("[\\s,]+")) {
            int var8 = var3;
            if (!var1) {
               if (var3 == var2.length) {
                  break;
               }

               var8 = (var7.matches("[1-9]") ? 1 : 0);
            }

            if (var8 != 0) {
               var2[var3++] = Integer.parseInt(var7);
            }

            if (var1) {
               break;
            }
         }

         return Arrays.copyOf(var2, var3);
      }

      private void y(int var1) {
         boolean var2 = vd.P;
         int[] var3 = m(this.c[var1].getValue());
         if (!var2) {
            if (var3.length != 0) {
               pz var4 = this.i();
               pz var10000 = var4;
               if (!var2) {
                  if (var4 == null) {
                     Z("Turn the game on to set it up");
                     return;
                  }

                  var10000 = var4;
               }

               if (!var2) {
                  if (var10000.swapBusy()) {
                     Z("Baccarat preset " + (var1 + 1) + " not queued: a card is being swapped, press it again after this draw");
                     return;
                  }

                  var10000 = var4;
               }

               int var5 = (var10000.queuePreset(var1, var3) ? 1 : 0);
               if (!var2) {
                  if (var5 != 0) {
                     Z("Baccarat preset " + (var1 + 1) + " queued for the next draws: " + H(var3));
                     if (!var2) {
                        return;
                     }
                  }

                  var5 = var1 + 1;
               }

               Z("Baccarat preset " + var5 + " not queued: open a Baccarat table once so the cards are learned");
               return;
            }

            Z("Baccarat preset " + (var1 + 1) + " is empty");
         }
      }

      private static String H(int[] var0) {
      java.lang.StringBuilder var7 = null;
         boolean var10000 = vd.P;
         StringBuilder var2 = new StringBuilder();
         boolean var1 = var10000;
         int[] var3 = var0;
         int var4 = var3.length;
         int var5 = 0;

         while (true) {
            if (var5 < var4) {
               int var6 = var3[var5];
               var7 = var2;
               if (var1) {
                  break;
               }

               var2.append(var2.isEmpty() ? "" : " ").append(var6);
               var5++;
               if (!var1) {
                  continue;
               }
            }

            var7 = var2;
            break;
         }

         return var7.toString();
      }

      private static boolean o(String var0) {
      boolean var8 = false;
         boolean var1 = vd.P;
         String var10000 = var0;
         if (!var1) {
            if (var0 == null) {
               return true;
            }

            var10000 = var0;
         }

         if (!var1) {
            if (var10000.isBlank()) {
               return true;
            }

            var10000 = var0.trim();
         }

         String[] var2 = var10000.split("[\\s,]+");
         String[] var7 = var2;
         if (!var1) {
            if (var2.length > 3) {
               return false;
            }

            var7 = var2;
         }

         String[] var3 = var7;
         int var4 = var3.length;
         int var5 = 0;

         while (true) {
            if (var5 < var4) {
               String var6 = var3[var5];
               if (!var1) {
                  var8 = var6.matches("[1-9]");
                  if (var1) {
                     break;
                  }

                  if (!var8) {
                     return false;
                  }

                  var5++;
               }

               if (!var1) {
                  continue;
               }
            }

            var8 = true;
            break;
         }

         return var8;
      }

      @Override
      public String setupSummary() {
      java.lang.String var6 = null;
      java.lang.StringBuilder var8 = null;
         boolean var10000 = vd.P;
         StringBuilder var2 = new StringBuilder(super.setupSummary());
         int var3 = 0;
         boolean var1 = var10000;

         while (true) {
            if (var3 < 5) {
               var6 = this.c[var3].getValue();
               if (var1) {
                  break;
               }

               String var4 = var6;
               if (!var1) {
                  label47:
                  if (var4 != null) {
                     String var7 = var4;
                     if (!var1) {
                        if (var4.isBlank()) {
                           break label47;
                        }

                        var7 = var4;
                     }

                     String var10;
                     label40: {
                        int[] var5 = m(var7);
                        var8 = var2.append("\nPreset ").append(var3 + 1).append(": ");
                        int[] var10001 = var5;
                        if (!var1) {
                           if (var5.length == 0) {
                              var10 = "no valid values";
                              break label40;
                           }

                           var10001 = var5;
                        }

                        var10 = H(var10001);
                     }

                     StringBuilder var9 = var8.append(var10);
                     var10 = var4;
                     if (!var1) {
                        var10 = o(var4) ? "" : " (only values 1 to 9, at most three, are used)";
                     }

                     var9.append(var10);
                  }

                  var3++;
               }

               if (!var1) {
                  continue;
               }
            }

            var6 = var2.toString();
            break;
         }

         return var6;
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         int var10000 = (vd.P ? 1 : 0);
         pz var3 = this.i();
         boolean var2 = (boolean)(var10000 != 0);
         var10000 = var3.dealtCards();
         if (!var2) {
            var10000 = var10000 > 0 ? 1 : 0;
         }

         int var4 = var10000;
         String[] var10001 = new String[2];
         String[] var10002 = var10001;
         byte var10003 = 0;
         String var10004 = "Player";
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = var4 != 0 ? Integer.toString(var3.playerTotal()) : "-";
         }

         var10002[var10003] = var10004;
         var1.add(var10001);
         var10001 = new String[2];
         var10002 = var10001;
         var10003 = 0;
         var10004 = "Banker";
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = var4 != 0 ? Integer.toString(var3.bankerTotal()) : "-";
         }

         label45: {
            var10002[var10003] = var10004;
            var1.add(var10001);
            String var5 = var3.presetText();
            byte var9 = (byte)(var5.isEmpty() ? 1 : 0);
            if (!var2) {
               if (var9 != 0) {
                  var10001 = new String[]{"Next card", var3.pendingLabel()};
                  break label45;
               }

               var9 = 2;
            }

            var10001 = new String[var9];
            var10001[0] = "Preset queue";
            var10001[1] = var5;
         }

         label39: {
            var1.add(var10001);
            int var6 = var3.countTemplates();
            var10001 = new String[]{"Cards learned", null};
            int var15 = var6;
            if (!var2) {
               if (var6 == 0) {
                  var10004 = "None, open a table once";
                  break label39;
               }

               var15 = var6;
            }

            var10004 = Integer.toString(var15);
         }

         var10001[1] = var10004;
         var1.add(var10001);
      }

      private void C() {
         this.k.setValue(this.k.b("Player") ? "Banker" : "Player");
         Z("Baccarat: " + this.k.getValue());
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         pz var2 = this.i();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            pz var6 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var6 = var2;
            }

            var6.setTarget(this.k.getValue().toLowerCase(Locale.ROOT));
            int[] var3 = new int[15];
            Arrays.fill(var3, -1);
            int var4 = 0;

            while (true) {
               if (var4 < 5) {
                  int[] var5 = m(this.c[var4].getValue());
                  System.arraycopy(var5, 0, var3, var4 * 3, var5.length);
                  if (var1) {
                     break;
                  }

                  var4++;
                  if (!var1) {
                     continue;
                  }
               }

               var2.setPresetValues(var3);
               break;
            }
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class n extends vd {
      private final i h = this.addSetting(new i("Target", "Whether the shot is shown as a win or a loss", "Win", "Win", "Lose"));
      private static  String[] a;
      private static  String[] b;

      @Override
      public String setupSummary() {
         nf var1 = this.l();
         return var1 == null ? super.setupSummary() : super.setupSummary() + "\nX map: " + (var1.hasXMap() ? "selected" : "none");
      }

      public n() {
         super("Arrow Game", "Makes the arrow dispenser and item frames show a win or a loss. Only on your screen", qc.E);
         boolean var10000 = vd.P;
         this.u("Side Bind", "Switch between win and lose", this::F);
         this.u("Note Block Bind", "Look at a note block and press to bind it as the fake press trigger", this::e);
         this.u("X Map Bind", "Hold the filled map used as the X mark and press to store it", () -> {
            boolean var1x = vd.P;
            nf var2 = this.l();
            if (!var1x) {
               if (var2 == null) {
                  Z("Turn the game on to set it up");
                  return;
               }

               var2.storeHeldXMap();
               Z("Arrow Game: X map stored");
            }
         });
         this.u("Clear X Map Bind", "Forget the stored X map", this::l);
         this.e("Dispenser Bind", kt.e);
         this.i("Select table", kt.e);
         this.w();
         boolean var1 = var10000;
         this.b();
         this.L();
         this.r("Select X map", "filled map used as the X mark", var0 -> {
            boolean var1x = vd.P;
            Object var10000x = var0;
            if (!var1x) {
               if (!var0.is(Items.FILLED_MAP)) {
                  return false;
               }

               var10000x = var0.get(DataComponents.MAP_ID);
            }

            return var10000x != null;
         }, "Pick a filled map", var1x -> {
            boolean var10000x = vd.P;
            nf var3 = this.l();
            boolean var2 = var10000x;
            Object var5 = var3;
            if (!var2) {
               if (var3 == null) {
                  return "Turn the game on to set it up";
               }

               var5 = var1x.get(DataComponents.MAP_ID);
            }

            int var4 = ((MapId)var5).id();
            var3.setXMapId(var4);
            return "Arrow Game X map: map #" + var4;
         }, () -> {
            boolean var10000x = vd.P;
            nf var2 = this.l();
            boolean var1x = var10000x;
            nf var3 = var2;
            if (!var1x) {
               if (var2 == null) {
                  return null;
               }

               var3 = var2;
            }

            return var3.hasXMap() ? "" : null;
         });
         this.h("Select note block", () -> com.larpclient.module.a.Q("Right-click the note block that fires the shot (Esc cancels)", var0 -> var0.getBlock() instanceof NoteBlock, "That is not a note block", var1x -> {
            boolean var2 = vd.P;
            nf var3 = this.l();
            if (!var2) {
               if (var3 == null) {
                  return "Turn the game on to set it up";
               }

               var3.bindNoteBlock(var1x);
            }

            return "Arrow Game note block selected";
         }), () -> {
            boolean var1x;
            int var5;
            label34: {
               boolean var10000x = vd.P;
               nf var2 = this.l();
               var1x = var10000x;
               nf var4 = var2;
               if (!var1x) {
                  if (var2 == null) {
                     var5 = 0;
                     break label34;
                  }

                  var4 = var2;
               }

               var5 = var4.noteBlockCount();
            }

            int var3 = var5;
            var5 = var3;
            if (!var1x) {
               if (var3 == 0) {
                  return "Select note block";
               }

               var5 = var3;
            }

            if (!var1x) {
               if (var5 == 1) {
                  return "Note block selected";
               }

               var5 = var3;
            }

            return var5 + " note blocks selected";
         });
         this.h("Clear X map", this::l, () -> {
            boolean var10000x = vd.P;
            nf var2 = this.l();
            boolean var1x = var10000x;
            nf var3 = var2;
            if (!var1x) {
               if (var2 == null) {
                  return "No X map to clear";
               }

               var3 = var2;
            }

            return var3.hasXMap() ? "Clear X map" : "No X map to clear";
         });
         this.r();
         this.h.h(var1x -> this.applySettings());
         if (Module.Z) {
            vd.P = !var1;
         }
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.x();
      }

      public static void s(Supplier<nf> var0, Supplier<nf> var1) {
         l(x.n.class, var0, var1);
      }

      private nf l() {
         return (nf)this.H();
      }

      private void l$V() {
         boolean var1 = vd.P;
         nf var2 = this.l();
         if (!var1) {
            if (var2 == null) {
               Z("Turn the game on to set it up");
               return;
            }

            var2.clearXMap();
            Z("Arrow Game: X map cleared");
         }
      }

      private void e() {
         boolean var1;
         Minecraft var2;
         nf var3;
         label40: {
            boolean var10000 = vd.P;
            var2 = Minecraft.getInstance();
            var1 = var10000;
            var3 = this.l();
            if (!var1) {
               if (var3 != null) {
                  break label40;
               }

               Z("Turn the game on to set it up");
            }

            if (!var1) {
               return;
            }
         }

         label44: {
            Minecraft var6 = var2;
            if (!var1) {
               if (var2.level == null) {
                  break label44;
               }

               var6 = var2;
            }

            HitResult var5 = var6.hitResult;
            HitResult var7 = var5;
            if (!var1) {
               if (!(var5 instanceof BlockHitResult)) {
                  break label44;
               }

               var7 = var5;
            }

            BlockHitResult var4 = (BlockHitResult)var7;
            if (var4.getType() == Type.BLOCK && var2.level.getBlockState(var4.getBlockPos()).getBlock() instanceof NoteBlock) {
               var3.bindNoteBlock(var4.getBlockPos());
               Z("Arrow Game: note block bound");
               if (!var1) {
                  return;
               }
            }
         }

         Z("Look at a note block first");
      }

      private void F() {
         this.h.setValue(this.h.b("Win") ? "Lose" : "Win");
         Z("Arrow Game: " + this.h.getValue());
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         nf var2 = this.l();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            nf var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            var3.setTarget(this.h.getValue().toLowerCase(Locale.ROOT));
         }
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var2;
         nf var3;
         String var6;
         String[] var10001;
         label34: {
            var3 = this.l();
            boolean var10000 = vd.P;
            int var4 = var3.noteBlockCount();
            var2 = var10000;
            var10001 = new String[]{"Note block", null};
            int var10004 = var4;
            if (!var2) {
               if (var4 == 0) {
                  var6 = "Not selected";
                  break label34;
               }

               var10004 = var4;
            }

            if (!var2) {
               if (var10004 == 1) {
                  var6 = "Selected";
                  break label34;
               }

               var10004 = var4;
            }

            var6 = var10004 + " selected";
         }

         var10001[1] = var6;
         var1.add(var10001);
         var10001 = new String[2];
         String[] var10002 = var10001;
         byte var10003 = 0;
         var6 = "X map";
         if (!var2) {
            var10001[0] = var6;
            var10002 = var10001;
            var10003 = 1;
            var6 = var3.hasXMap() ? "Selected" : "Not selected";
         }

         var10002[var10003] = var6;
         var1.add(var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class p extends vd {
      private static  String[] a;
      private static  String[] b;

      @Override
      public String setupSummary() {
         fn var1 = this.w();
         return var1 == null
            ? super.setupSummary()
            : super.setupSummary() + "\nNormal: " + q(var1.normalItem()) + ", trigger: " + q(var1.triggerItem()) + (var1.armed() ? " (armed)" : "");
      }

      private void l() {
         boolean var10000 = vd.P;
         fn var2 = this.w();
         boolean var1 = var10000;
         fn var4 = var2;
         if (!var1) {
            if (var2 == null) {
               Z("Turn the game on to set it up");
               return;
            }

            var4 = var2;
         }

         boolean var3 = var4.toggleArm();
         Z("Russian Roulette: " + (var3 ? "armed, the next pull shows the trigger item" : "disarmed"));
      }

      @Override
      protected String targetName() {
         return "Next pull";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         fn var2 = this.w();
         var1.add(new String[]{"Normal item", q(var2.normalItem())});
         var1.add(new String[]{"Trigger item", q(var2.triggerItem())});
      }

      public p() {
         super("Russian Roulette", "Shows the trigger item instead of the normal one when armed. Only on your screen", qc.y);
         this.u("Arm Bind", "Arm or disarm the trigger item", this::l);
         this.u("From Hand Bind", "Store your hand item as the trigger item when armed, else the normal item", () -> {
            String var4;
            label14: {
               boolean var10000 = vd.P;
               n8 var2 = this.l();
               boolean var1 = var10000;
               n8 var3 = var2;
               if (!var1) {
                  if (var2 == null) {
                     var4 = "Turn the game on to set it up";
                     break label14;
                  }

                  var3 = var2;
               }

               var4 = var3.fromHand(qc.y);
            }

            Z(var4);
         });
         this.e("Dispenser Bind", kt.o);
         this.i("Select table", kt.o);
         this.w();
         this.b();
         this.L();
         this.r("Select normal item", "normal item", var0 -> true, "Pick an item", var1 -> {
            boolean var2 = vd.P;
            fn var3 = this.w();
            if (!var2) {
               if (var3 == null) {
                  return "Turn the game on to set it up";
               }

               var3.setNormalItem(var1.getItem());
               var3.engine().save();
            }

            return "Russian Roulette normal item: " + var1.getHoverName().getString();
         }, () -> {
            boolean var10000 = vd.P;
            fn var2 = this.w();
            boolean var1 = var10000;
            fn var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return null;
               }

               var3 = var2;
            }

            return q(var3.normalItem());
         });
         this.r("Select trigger item", "trigger item", var0 -> true, "Pick an item", var1 -> {
            boolean var2 = vd.P;
            fn var3 = this.w();
            if (!var2) {
               if (var3 == null) {
                  return "Turn the game on to set it up";
               }

               var3.setTriggerItem(var1.getItem());
               var3.engine().save();
            }

            return "Russian Roulette trigger item: " + var1.getHoverName().getString();
         }, () -> {
            boolean var10000 = vd.P;
            fn var2 = this.w();
            boolean var1 = var10000;
            fn var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return null;
               }

               var3 = var2;
            }

            return q(var3.triggerItem());
         });
         this.h("Arm or disarm", () -> {
            label16: {
               boolean var1 = vd.P;
               x.p var10000 = this;
               if (!var1) {
                  if (!this.isEnabled()) {
                     break label16;
                  }

                  var10000 = this;
               }

               var10000.l();
               if (!var1) {
                  return;
               }
            }

            Z("Enable Russian Roulette first");
         }, () -> {
            boolean var10000 = vd.P;
            fn var2 = this.w();
            boolean var1 = var10000;
            fn var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return "Arm trigger";
               }

               var3 = var2;
            }

            return var3.armed() ? "Armed: press to disarm" : "Arm trigger";
         });
         this.r();
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.l();
      }

      public static void I(Supplier<fn> var0, Supplier<fn> var1) {
         l(x.p.class, var0, var1);
      }

      private fn w() {
         return (fn)this.H();
      }

      @Override
      protected void applySettings() {
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class u extends vd {
      private static  String[] a;
      private static  String[] b;

      @Override
      public String setupSummary() {
         int var10000 = (vd.P ? 1 : 0);
         p4 var2 = this.m();
         boolean var1 = (boolean)(var10000 != 0);
         p4 var4 = var2;
         if (!var1) {
            if (var2 == null) {
               return "Turn the game on to set it up";
            }

            var4 = var2;
         }

         int var3 = var4.rodSlot();
         var10000 = var3;
         if (!var1) {
            if (var3 < 0) {
               return "No lure 3 rod in your inventory";
            }

            var10000 = var3 + 1;
         }

         return "Rig rod in inventory slot " + var10000;
      }

      public u() {
         super("Fishing Game", "Secretly casts a Lure 3 rod from your inventory any time you use a rod", qc.M);
         this.u("Hide Rod Bind", "Hide or show the rig rod in your inventory display", this::L);
         this.h("Hide or show rig rod", this::L, () -> {
            boolean var10000 = vd.P;
            p4 var2 = this.m();
            boolean var1 = var10000;
            p4 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return "Hide rig rod";
               }

               var3 = var2;
            }

            return var3.rodHidden() ? "Rig rod hidden: press to show" : "Hide rig rod";
         });
         this.K("Open game log", o2::O);
         this.b();
         this.L();
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.u();
      }

      public static void d(Supplier<p4> var0, Supplier<p4> var1) {
         l(x.u.class, var0, var1);
      }

      private p4 m() {
         return (p4)this.H();
      }

      private void L() {
         boolean var1 = vd.P;
         p4 var2 = this.m();
         if (!var1) {
            if (var2 == null) {
               Z("Turn the game on to set it up");
               return;
            }

            var2.toggleRodHidden();
         }

         Z("Fishing Game: rod " + (var2.rodHidden() ? "hidden" : "visible"));
      }

      protected void start(n8 var1) {
         boolean var10000 = vd.P;
         super.r(var1);
         boolean var2 = var10000;
         p4 var3 = this.m();
         p4 var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.setRigOn(true);
      }

      protected void releaseExtra(n8 var1) {
         boolean var10000 = vd.P;
         p4 var3 = (p4)this.U();
         boolean var2 = var10000;
         p4 var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.setRigOn(false);
      }

      @Override
      protected void applySettings() {
      }

      @Override
      public String getStatus() {
         boolean var10000 = vd.P;
         p4 var2 = this.m();
         boolean var1 = var10000;
         p4 var3 = var2;
         if (!var1) {
            if (var2 == null) {
               return "Rig paused";
            }

            var3 = var2;
         }

         return var3.rigOn() ? "Rig on" : "Rig paused";
      }

      public String setupHint() {
         return "Keep a lure 3 rod anywhere in your inventory, then cast with any rod.";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var10000 = vd.P;
         p4 var3 = this.m();
         boolean var2 = var10000;
         int var4 = var3.rodSlot();
         String[] var10001 = new String[2];
         String[] var10002 = var10001;
         byte var10003 = 0;
         String var10004 = "Rig";
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = var3.rigOn() ? "On" : "Paused";
         }

         label29: {
            var10002[var10003] = var10004;
            var1.add(var10001);
            var10001 = new String[]{"Lure 3 rod", null};
            int var9 = var4;
            if (!var2) {
               if (var4 < 0) {
                  var10004 = "Not found";
                  break label29;
               }

               var9 = var4 + 1;
            }

            var10004 = "Slot " + var9;
         }

         var10001[1] = var10004;
         var1.add(var10001);
         var10001 = new String[2];
         var10002 = var10001;
         var10003 = 0;
         var10004 = "Rod display";
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = var3.rodHidden() ? "Hidden" : "Visible";
         }

         var10002[var10003] = var10004;
         var1.add(var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class w extends vd {
      private final i b = this.addSetting(new i(c(13851, 1874), c(13830, -10167), c(13837, 19277), c(13837, 19277), c(13847, 21332)) {
         @Override
         public String getModeLabel(String var1) {
            return var1 + " table";
         }
      });
      private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q(c(13833, 9038), c(13840, -15617), true));
      private static  String[] a;
      private static  String[] c;

      public w() {
         super(c(13839, 15818), c(13868, -30915), qc.X);
         this.b.R(c(13828, 10191));
         this.p.R(c(13831, 27276));
         this.u(c(13850, 6494), c(13852, -7873), this::G);
         this.e(c(13844, 24166), kt.Q);
         this.i(c(13841, 25165), kt.Q);
         this.e(c(13848, -22389), kt.f);
         this.i(c(13853, 13202), kt.f);
         this.w();
         this.b();
         this.L();
         this.r();
         this.b.h(var1 -> this.applySettings());
         this.p.h(var1 -> {
            this.applySettings();
            if (this.isEnabled()) {
               gw.C(c(13838, -9285), c(13849, 27334), var1 ? c(13843, 27000) : c(13836, -13740));
            }
         });
      }

      @Override
      protected fd newLocalRig() {
         return c();
      }

      static fd c() {
         return new com.larpclient.loader.features.q3.z();
      }

      public static void D(Supplier<no> var0, Supplier<no> var1) {
         l(x.w.class, var0, var1);
      }

      private no l() {
         return (no)this.H();
      }

      private void G() {
         this.b.setValue(this.b.b(c(13855, 4760)) ? c(13842, 32263) : c(13837, 19277));
         Z("Paper winner: " + this.b.getModeLabel(this.b.getValue()));
      }

      @Override
      public String setupSummary() {
         int var10000 = (vd.P ? 1 : 0);
         String var2 = super.setupSummary();
         boolean var1 = (boolean)(var10000 != 0);
         no var3 = this.l();
         Minecraft var9 = getMc();
         if (!var1) {
            if (var9 == null) {
               return var2;
            }

            var9 = getMc();
         }

         if (var9.level != null) {
            no var10 = var3;
            if (!var1) {
               if (var3 == null) {
                  return var2;
               }

               var10 = var3;
            }

            var10000 = var10.engine().assignedCount(kt.Q);
            if (!var1) {
               var10000 = var10000 > 0 ? 1 : 0;
            }

            int var4 = var10000;
            var10000 = var3.engine().assignedCount(kt.f);
            if (!var1) {
               var10000 = var10000 > 0 ? 1 : 0;
            }

            int var5;
            byte var6;
            byte var7;
            var5 = var10000;
            var6 = (byte)(var3.hasLearnedItems(true) ? 1 : 0);
            var7 = (byte)(var3.hasLearnedItems(false) ? 1 : 0);
            var10000 = var4;
            label93:
            if (!var1) {
               if (var4 == 0) {
                  var10000 = var5;
                  if (var1) {
                     break label93;
                  }

                  if (var5 == 0) {
                     String var8 = c(13829, -4013);
                     if (!var1) {
                        return var2 + "\n" + var8;
                     }
                  }
               }

               var10000 = var4;
            }

            if (!var1) {
               if (var10000 == 0) {
                  String var14 = c(13826, 17358);
                  if (!var1) {
                     return var2 + "\n" + var14;
                  }
               }

               var10000 = var5;
            }

            if (!var1) {
               if (var10000 == 0) {
                  String var15 = c(13827, -17330);
                  if (!var1) {
                     return var2 + "\n" + var15;
                  }
               }

               var10000 = this.p.getValue();
            }

            label71:
            if (!var1) {
               if (var10000 != 0) {
                  var10000 = var6;
                  if (var1) {
                     break label71;
                  }

                  if (var6 == 0) {
                     String var16 = c(13832, -19976);
                     if (!var1) {
                        return var2 + "\n" + var16;
                     }
                  }
               }

               var10000 = var6;
            }

            if (!var1) {
               if (var10000 == 0) {
                  String var17 = c(13854, 12124);
                  if (!var1) {
                     return var2 + "\n" + var17;
                  }
               }

               var10000 = var7;
            }

            if (var10000 == 0) {
               String var18 = c(13824, 21012);
               if (!var1) {
                  return var2 + "\n" + var18;
               }
            }

            String var19 = "Ready. " + this.b.getModeLabel(this.b.getValue()) + " wins on your screen";
            return var2 + "\n" + var19;
         } else {
            return var2;
         }
      }

      public String setupHint() {
         return c(13834, -19097);
      }

      @Override
      protected String targetName() {
         return c(13835, -28721);
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         no var2 = this.l();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            no var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var3 = var2;
            }

            if (!var1) {
               if (var3.setUniversalItems(this.p.getValue())) {
                  var2.engine().save();
               }

               var3 = var2;
            }

            var3.setTarget(this.b.getValue().toLowerCase(Locale.ROOT));
         }
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         boolean var2 = vd.P;
         String[] var10001 = new String[2];
         String[] var10002 = var10001;
         byte var10003 = 0;
         String var10004 = c(13846, 18555);
         if (!var2) {
            var10001[0] = var10004;
            var10002 = var10001;
            var10003 = 1;
            var10004 = this.p.getValue() ? c(13845, 30084) : c(13825, 25145);
         }

         var10002[var10003] = var10004;
         var1.add(var10001);
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }

   public static final class z extends vd {
      private final com.larpclient.module.z U = this.addSetting(new com.larpclient.module.z("Hands", "Number of player hands at the table", 1.0, 1.0, 3.0, 1.0));
      private final i J = this.addSetting(new i("Side", "Who takes the next cards. Player hands are counted; dealer draws are prepared to beat the best hand. Starts each round on the first hand", "Player", x.Q) {
         private static  String[] c;
         private static  String[] d;

         @Override
         public List<String> getVisibleModes() {
            int var1 = z.this.W();
            return Arrays.stream(x.Q).filter(var1x -> {
               boolean var2 = vd.P;
               int var10000 = (var1x.equals("Dealer") ? 1 : 0);
               if (!var2) {
                  if (!(var10000 != 0)) {
                     var10000 = x.q(var1x);
                     if (var2) {
                        return (boolean)(var10000 != 0);
                     }

                     if (var10000 >= var1) {
                        return false;
                     }
                  }

                  var10000 = 1;
               }

               return (boolean)(var10000 != 0);
            }).toList();
         }

         @Override
         public String getModeLabel(String var1) {
            boolean var2 = vd.P;
            int var10000 = (var1.equals("Player") ? 1 : 0);
            if (!var2) {
               if (var10000 == 0) {
                  return var1;
               }

               var10000 = z.this.W();
            }

            return var10000 > 1 ? "Hand 1" : var1;
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1) { return ""; }
      });
      private static  String[] a;
      private static  String[] b;

      public z() {
         super("Blackjack", "Counts every hand and sets up the dealer's draws to beat the best player", qc.u);
         this.u("Side Bind", "Move to the next hand, then the dealer", this::s);
         this.e("Dispenser Bind", kt.T);
         this.i("Select table", kt.T);
         this.w();
         this.b();
         this.L();
         this.r();
         this.J.h(var1 -> this.applySettings());
         this.U.h(var1 -> {
            boolean var2 = vd.P;
            x.z var10000 = this;
            if (!var2) {
               if (x.q(this.J.getValue()) >= this.W()) {
                  this.J.setValue("Player");
               }

               var10000 = this;
            }

            var10000.applySettings();
         });
      }

      @Override
      protected fd newLocalRig() {
         return new com.larpclient.loader.features.q3.p();
      }

      public static void r(Supplier<u9> var0, Supplier<u9> var1) {
         l(x.z.class, var0, var1);
      }

      private u9 B() {
         return (u9)this.H();
      }

      private int W() {
         return (int)Math.round(this.U.getValue());
      }

      private void s() {
         this.J.b();
         Z("Blackjack: " + this.J.getModeLabel(this.J.getValue()) + " draws next");
      }

      @Override
      protected void applySettings() {
         boolean var10000 = vd.P;
         u9 var2 = this.B();
         boolean var1 = var10000;
         if (this.isEnabled()) {
            u9 var3 = var2;
            if (!var1) {
               if (var2 == null) {
                  return;
               }

               var2.setHandCount(this.W());
               var3 = var2;
            }

            var3.selectHand(x.q(this.J.getValue()));
         }
      }

      @Override
      protected void afterTick(Minecraft var1) {
         boolean var10000 = vd.P;
         u9 var3 = this.B();
         boolean var2 = var10000;
         u9 var5 = var3;
         if (!var2) {
            if (var3 == null) {
               return;
            }

            var5 = var3;
         }

         String var4 = x.c(var5.selectedHand());
         x.z var6 = this;
         if (!var2) {
            if (this.J.b(var4)) {
               return;
            }

            var6 = this;
         }

         i var7 = var6.J;
         if (!var2) {
            if (!var6.J.acceptsValue(var4)) {
               return;
            }

            var7 = this.J;
         }

         var7.setValue(var4);
      }

      @Override
      protected String targetName() {
         return "Drawing";
      }

      @Override
      protected void addHudRows(List<String[]> var1) {
         u9 var2 = this.B();
         x.y(var2, var1, this.W());
         var1.add(new String[]{"Dealer plan", var2.planText()});
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String c(int var0, int var1) { return ""; }
   }
}
