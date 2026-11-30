package com.larpclient;

import com.larpclient.account.AccountVault;
import com.larpclient.account.MicrosoftAccounts;
import com.larpclient.module.Module;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.util.FormattedCharSequence;

public final class ad {
   static UUID c;
   private static final int e = -2;
   private static final int i = 20;
   private final Screen M;
   private final MicrosoftAccounts h = MicrosoftAccounts.INSTANCE;
   private final sk l = new sk(0.0);
   private final a_ r;
   private final a_ Y;
   private final a_ f;
   private final a_ E;
   private b5.r g = new b5.r(8, 8, 120, 22);
   private ad.h I = ((ad.h)null).x;
   private com.larpclient.proxy.i.l J = com.larpclient.proxy.i.l.i;
   private boolean y;
   private boolean p;
   private boolean z;
   private int H;
   private int d;
   private int q;
   private int L;
   private int V;
   private int A = Integer.MIN_VALUE;
   private int o;
   private String k = "";
   private UUID Q;
   private User D;
   private static  String[] a;
   private static  String[] b;

   public ad(Screen var1) {
      this.M = var1;
      this.r = new a_(a(-27812, -16157), var1x -> this.k = "", 8192).N().r(this::a);
      this.Y = new a_(a(-27798, -32763), this::a, 300).r(this::s);
      this.f = new a_(a(-27829, 28040), var1x -> this.k = "", 255).r(this::s);
      this.E = new a_(a(-27814, 10808), var1x -> this.k = "", 255).N().r(this::s);
   }

   public boolean c() {
      return this.y;
   }

   public void W(b5.r var1) {
      this.g = var1;
   }

   public void j() {
      int var1 = p4.J;
      ad var10000 = this;
      if (var1 == 0) {
         if (this.y) {
            this.A();
            return;
         }

         this.y = true;
         this.z = false;
         this.Q = null;
         this.p = false;
         this.d = this.q = 0;
         this.I = ((ad.h)null).x;
         this.p();
         this.D = Minecraft.getInstance().getUser();
         this.l.r(0.0);
         var10000 = this;
      }

      var10000.h.open(this.M);
   }

   public void A() {
      int var1 = p4.J;
      ad var10000 = this;
      if (var1 == 0) {
         if (this.y) {
            this.h.cancel(this.M);
         }

         this.y = false;
         this.z = false;
         this.Q = null;
         this.I = ((ad.h)null).x;
         var10000 = this;
      }

      var10000.p();
   }

   public static List<ad.s> A(User var0, User var1, List<AccountVault.Entry> var2, boolean var3) {
      LinkedHashMap var9 = null;
      LinkedHashMap var5 = new LinkedHashMap();
      int var10000 = p4.J;
      AccountVault.Entry var6 = var2.stream().filter(var1x -> var1x.id().equals(var0.getProfileId())).findFirst().orElse(null);
      int var4 = var10000;
      var5.put(var0.getProfileId(), new ad.s(var0.getProfileId(), var0.getName(), true, var6 != null, false, var6 == null ? "" : H(var6)));
      Iterator var7 = var2.iterator();

      UUID var10001;
      while (true) {
         if (var7.hasNext()) {
            AccountVault.Entry var8 = (AccountVault.Entry)var7.next();
            var9 = var5;
            var10001 = var8.id();
            if (var4 != 0) {
               break;
            }

            var5.putIfAbsent(var10001, new ad.s(var8.id(), var8.name(), false, true, false, H(var8)));
            if (var4 == 0) {
               continue;
            }
         }

         if (!var3 || var4 != 0 || var1 == null) {
            return List.copyOf(var5.values());
         }

         var9 = var5;
         var10001 = var1.getProfileId();
         break;
      }

      var9.putIfAbsent(var10001, new ad.s(var1.getProfileId(), var1.getName(), false, false, true, ""));
      return List.copyOf(var5.values());
   }

   public static List<ad.s> t(List<com.larpclient.proxy.i> var0, UUID var1) {
      ArrayList var6 = null;
      int var10000 = p4.J;
      ArrayList var3 = new ArrayList();
      int var2 = var10000;
      var3.add(new ad.s(c, a(-27822, 8948), var1 == null, false, false, a(-27831, 19327)));
      Iterator var4 = var0.iterator();

      while (true) {
         if (var4.hasNext()) {
            com.larpclient.proxy.i var5 = (com.larpclient.proxy.i)var4.next();
            var6 = var3;
            if (var2 != 0) {
               break;
            }

            var3.add(new ad.s(var5.id(), var5.label(), var5.id().equals(var1), true, false, var5.authenticated() ? a(-27836, 26749) : ""));
            if (var2 == 0) {
               continue;
            }
         }

         var6 = List.copyOf(var3);
         break;
      }

      return var6;
   }

   private static String H(AccountVault.Entry var0) {
      int var1 = p4.J;
      AccountVault.Entry var10000 = var0;
      if (var1 == 0) {
         if (!var0.token()) {
            return "";
         }

         var10000 = var0;
      }

      Instant var2 = var10000.tokenExpiry();
      Instant var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return a(-27797, -30475);
         }

         var3 = var2;
      }

      return var3.isBefore(Instant.now()) ? a(-27821, 20402) : a(-27797, -30475);
   }

   private List<ad.s> R() {
      int var1 = p4.J;
      ad var10000 = this;
      if (var1 == 0) {
         if (this.I != ((ad.h)null).s) {
            Minecraft var2 = Minecraft.getInstance();
            return A(var2.getUser(), this.h.launcher(), this.h.entries(), this.h.canReturn(var2));
         }

         var10000 = this;
      }

      return t(var10000.h.proxies(), this.h.activeProxyId());
   }

   private ad.v R$adv() {
      int var1 = p4.J;
      ad var10000 = this;
      if (var1 == 0) {
         if (this.z) {
            return ad.v.X;
         }

         var10000 = this;
      }

      label45: {
         MicrosoftAccounts var2 = var10000.h;
         if (var1 == 0) {
            if (var10000.h.busy()) {
               return this.h.code().isBlank() ? ad.v.v : ad.v.t;
            }

            var10000 = this;
            if (var1 != 0) {
               break label45;
            }

            var2 = this.h;
         }

         if (!var2.unlocked()) {
            return ad.v.g;
         }

         var10000 = this;
      }
      return switch (var10000.I) {
         case x -> ad.v.b;
         case R -> ad.v.u;
         case s -> ad.v.P;
         case p -> ad.v.h;
      };
   }

   private static boolean d(ad.v var0) {
      int var1 = p4.J;
      ad.v var10000 = var0;
      if (var1 == 0) {
         if (var0 == ad.v.b) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == ad.v.P;
   }

   private static boolean B(ad.v var0) {
      int var1 = p4.J;
      ad.v var10000 = var0;
      if (var1 == 0) {
         if (var0 == ad.v.u) {
            return true;
         }

         var10000 = var0;
      }

      return var10000 == ad.v.h;
   }

   public static ad.j H(int var0, int var1, b5.r var2, int var3, int var4, ad.v var5, boolean var6) {
      int var7;
      int var8;
      int var22;
      label85: {
         label88: {
            var22 = p4.J;
            var8 = Math.max(1, Math.min(280, var0 - 16));
            var7 = var22;
            var22 = (com.larpclient.DecompiledValues.integer(d(var5)));
            if (var7 == 0) {
               if (var22 == 0) {
                  break label88;
               }

               var22 = (com.larpclient.DecompiledValues.integer(var6));
            }

            if (var7 != 0) {
               break label85;
            }

            if (var22 != 0) {
               var22 = 28;
               break label85;
            }
         }

         var22 = 0;
      }

      byte var9 = (byte)var22;

      int var10 = switch (var5) {
         case b, P -> Math.min(6, Math.max(1, var3)) * 32 + 46 + var9;
         case v -> 94;
         case t -> 166;
         case g -> 150;
         case X -> 124;
         case u -> 158;
         case h -> 200;
      };
      int var11 = Math.clamp(var2.x() + var2.width() / 2 - var8 / 2, 8, Math.max(8, var0 - var8 - 8));
      int var12 = var2.y() + var2.height() + 4;
      int var24 = (com.larpclient.DecompiledValues.integer(d(var5)));
      if (var7 == 0) {
         var24 = var24 != 0 ? 78 + var9 : var10;
      }

      byte var13;
      int var14;
      int var15;
      label73: {
         label89: {
            var13 = (byte)var24;
            var14 = var1 - 8 - var12;
            var15 = var2.y() - 12;
            var24 = var14;
            if (var7 == 0) {
               if (var14 >= var13) {
                  break label89;
               }

               var24 = var15;
            }

            if (var7 != 0) {
               break label73;
            }

            if (var24 > var14) {
               var24 = 1;
               break label73;
            }
         }

         var24 = 0;
      }

      int var16 = var24;
      var24 = var16;
      if (var7 == 0) {
         var24 = var16 != 0 ? var15 : var14;
      }

      int var17 = var24;
      int var18 = Math.max(1, Math.min(Math.min(var10, Math.max(var13, var17)), var1 - 16));
      var24 = var16;
      if (var7 == 0) {
         var24 = var16 != 0 ? var2.y() - var18 - 4 : var12;
      }

      int var19 = var24;
      int var20 = Math.clamp(var19, 8, Math.max(8, var1 - var18 - 8));
      int var21 = Math.max(1, (var18 - 46 - var9) / 32);
      ad.j var28 = new ad.j(
         new b5.r(var11, var20, var8, var18),
         new b5.r(var11 + 6, var20 + var18 - 34, var8 - 12, 28),
         var21,
         Math.clamp(var4, 0, Math.max(0, var3 - var21)),
         var9
      );
      if (var7 != 0) {
         Module.Z = !Module.Z;
      }

      return var28;
   }

   public static b5.r q(ad.j var0, ad.v var1, int var2) {
      b5.r var3 = var0.panel();
      int var4 = var1 == ad.v.h ? 4 : 1;
      int var5 = var3.y() + (var1 == ad.v.u ? 50 : 26);
      int var6 = var0.footer().y() - 4 - 20;
      int var7 = Math.max(12, Math.min(26, (var6 - var5) / var4));
      return new b5.r(var3.x() + 10, var5 + var2 * var7, var3.width() - 20, Math.max(10, Math.min(20, var7 - 4)));
   }

   private ad.j o(ad.v var1, int var2) {
      int var3 = p4.J;
      int var10000 = this.M.width;
      int var10001 = this.M.height;
      b5.r var10002 = this.g;
      int var10004 = this.H;
      boolean var10006 = this.A(var1).isBlank();
      if (var3 == 0) {
         var10006 = !var10006;
      }

      return H(var10000, var10001, var10002, var2, var10004, var1, var10006);
   }

   private static boolean M(b5.r var0, double var1, double var3) {
      int var5;
      double var10000;
      label42: {
         var5 = p4.J;
         var10000 = var1;
         b5.r var10001 = var0;
         if (var5 == 0) {
            if (!(var1 >= var0.x())) {
               return false;
            }

            var10000 = var3;
            if (var5 != 0) {
               break label42;
            }

            var10001 = var0;
         }

         if (!(var10000 >= var10001.y())) {
            return false;
         }

         var10000 = var1;
      }

      b5.r var7 = var0;
      if (var5 == 0) {
         if (!(var10000 < var0.x() + var0.width())) {
            return false;
         }

         var10000 = var3;
         var7 = var0;
      }

      double var8;
      int var6 = (var8 = var10000 - (var7.y() + var0.height())) == 0.0 ? 0 : (var8 < 0.0 ? -1 : 1);
      return (boolean)(var5 != 0 ? (var6 != 0) : var6 < 0);
   }

   private String A(ad.v var1) {
      int var2 = p4.J;
      ad.v var10000 = var1;
      if (var2 == 0) {
         if (B(var1)) {
            ad var5 = this;
            if (var2 == 0) {
               if (!this.k.isEmpty()) {
                  return this.k;
               }

               var5 = this;
            }

            if (var2 == 0) {
               if (!var5.h.error()) {
                  return "";
               }

               var5 = this;
            }

            return var5.h.status();
         }

         var10000 = var1;
      }

      if (var10000 == ad.v.P) {
         if (var2 != 0) {
            return this.h.status();
         }

         if (this.h.status().isBlank()) {
            String var4 = com.larpclient.proxy.w.v();
            if (var2 != 0) {
               return var4;
            }

            if (var4 != null) {
               return com.larpclient.proxy.w.v();
            }
         }
      }

      return this.h.status();
   }

   private boolean R(ad.v var1) {
      int var2 = p4.J;
      ad.v var10000 = var1;
      if (var2 == 0) {
         if (B(var1)) {
            return true;
         }

         var10000 = var1;
      }

      if (var10000 == ad.v.P) {
         if (var2 != 0) {
            return this.h.error();
         }

         if (this.h.status().isBlank()) {
            return com.larpclient.proxy.w.v() != null;
         }
      }

      return this.h.error();
   }

   private static boolean D() {
      return com.larpclient.proxy.w.K() != null || com.larpclient.proxy.w.v() != null;
   }

   private static String z() {
      int var0 = p4.J;
      String var10000;
      if (com.larpclient.proxy.w.K() != null) {
         var10000 = a(-27825, -9372);
      } else {
         var10000 = com.larpclient.proxy.w.v();
         if (var0 == 0) {
            var10000 = var10000 != null ? a(-27806, 5597) : a(-27810, -23455);
         }
      }

      return var10000;
   }

   private int t(ad.j var1, int var2, int var3, int var4) {
      int var7 = 0;
      int var10000 = p4.J;
      int var6 = var1.scroll();
      int var5 = var10000;

      while (true) {
         if (var6 < Math.min(var2, var1.scroll() + var1.capacity())) {
            var7 = (M(var1.row(var6), var3, var4) ? 1 : 0);
            if (var5 != 0) {
               break;
            }

            if (var5 != 0) {
               return var7;
            }

            if (var7 != 0) {
               return var6;
            }

            var6++;
            if (var5 == 0) {
               continue;
            }
         }

         var7 = -1;
         break;
      }

      return var7;
   }

   private static List<b5.r> g(b5.r var0, int var1) {
      ArrayList var6 = null;
      int var10000 = p4.J;
      int var3 = (var0.width() - 4 * (var1 - 1)) / var1;
      ArrayList var4 = new ArrayList();
      int var2 = var10000;
      int var5 = 0;

      while (true) {
         if (var5 < var1) {
            var6 = var4;
            if (var2 != 0) {
               break;
            }

            var4.add(
               new b5.r(
                  var0.x() + var5 * (var3 + 4), var0.y(), var5 == var1 - 1 ? var0.x() + var0.width() - (var0.x() + var5 * (var3 + 4)) : var3, var0.height()
               )
            );
            var5++;
            if (var2 == 0) {
               continue;
            }
         }

         var6 = var4;
         break;
      }

      return var6;
   }

   private List<ad.m> A(ad.j var1, ad.v var2, List<ad.s> var3, int var4) {
      ArrayList var27 = null;
      int var5;
      ArrayList var6;
      b5.r var7;
      label130: {
         int var10000 = p4.J;
         var6 = new ArrayList();
         var5 = var10000;
         var7 = var1.footer();
         b5.r var8 = new b5.r(var7.x(), var7.y() - 30, var7.width(), 24);
         switch (var2) {
            case b:
            case P:
               break label130;
            case t:
               List var9 = g(var8, 2);
               var6.add(new ad.m((b5.r)var9.get(0), a(-27835, -12911), this.h::openBrowser, false, false, 0));
               var6.add(new ad.m((b5.r)var9.get(1), a(-27813, 18353), this.h::copyCode, false, false, 0));
               var6.add(new ad.m(var7, a(-27796, -3474), () -> this.h.cancel(this.M), false, false, 0));
               if (var5 == 0) {
                  return var6;
               }
            case v:
               var6.add(new ad.m(var7, a(-27827, -24761), () -> this.h.cancel(this.M), false, false, 0));
               if (var5 == 0) {
                  return var6;
               }
            case X:
               List var14 = g(var7, 2);
               var6.add(new ad.m((b5.r)var14.get(0), a(-27804, 26557), () -> {
                  this.z = false;
                  this.h.archive(this.M);
               }, true, false, 0));
               var6.add(new ad.m((b5.r)var14.get(1), a(-27827, -24761), () -> this.z = false, false, false, 0));
               if (var5 == 0) {
                  return var6;
               }
            case g:
               List var15 = g(var8, 2);
               boolean var26 = var6.add(new ad.m((b5.r)var15.get(0), a(-27809, -6688), () -> this.h.open(this.M), false, false, 0));
               if (var5 == 0) {
                  if (this.h.exists()) {
                     var6.add(new ad.m((b5.r)var15.get(1), a(-27828, -8743), () -> this.z = true, false, false, 0));
                  }

                  var26 = D();
               }

               label118:
               if (var5 == 0) {
                  if (var26) {
                     List var10 = g(var7, 2);
                     var6.add(new ad.m((b5.r)var10.get(0), a(-27834, 19937), () -> this.h.proxyOff(this.M), false, false, 0));
                     var6.add(new ad.m((b5.r)var10.get(1), a(-27839, 17129), this::A, false, false, 0));
                     if (var5 == 0) {
                        break label118;
                     }
                  }

                  var6.add(new ad.m(var7, a(-27808, 8311), this::A, false, false, 0));
               }

               if (var5 == 0) {
                  return var6;
               }
            case u:
               List var16 = g(var7, 3);
               var6.add(new ad.m((b5.r)var16.get(0), a(-27815, -27580), this::z, false, false, 0));
               var6.add(new ad.m((b5.r)var16.get(1), a(-27820, 10611), this::a, false, false, 0));
               var6.add(new ad.m((b5.r)var16.get(2), a(-27827, -24761), () -> this.k(((ad.h)null).x), false, false, 0));
               if (var5 == 0) {
                  return var6;
               }
            case h:
               break;
            default:
               return var6;
         }

         List var17 = g(q(var1, var2, 0), 3);

         label109: {
            for (com.larpclient.proxy.i.l var13 : com.larpclient.proxy.i.l.values()) {
               var27 = var6;
               if (var5 != 0) {
                  break label109;
               }

               var6.add(new ad.m((b5.r)var17.get(var13.ordinal()), var13.f, () -> {
                  this.J = var13;
                  this.k = "";
               }, false, var13 == this.J, -2));
               if (var5 != 0) {
                  break;
               }
            }

            var27 = g(var7, 2);
         }

         List var20 = var27;
         var6.add(new ad.m((b5.r)var20.get(0), a(-27794, 7395), this::s, false, false, 0));
         var6.add(new ad.m((b5.r)var20.get(1), a(-27827, -24761), () -> this.k(((ad.h)null).s), false, false, 0));
         if (var5 == 0) {
            return var6;
         }
      }

      int var28;
      int var18 = var2 == ad.v.P ? 1 : 0;
      var28 = var4;
      label79:
      if (var5 == 0) {
         if (var4 >= var1.scroll()) {
            var28 = var4;
            if (var5 != 0) {
               break label79;
            }

            label86:
            if (var4 < Math.min(var3.size(), var1.scroll() + var1.capacity())) {
               ad.s var21 = (ad.s)var3.get(var4);
               b5.r var24 = var1.row(var4);
               int var25 = var24.x() + var24.width() - 4;
               ad.s var29 = var21;
               if (var5 == 0) {
                  if (var21.id().equals(this.Q)) {
                     var6.add(new ad.m(new b5.r(var25 - 124, var24.y() + 4, 64, 24), a(-27833, -20794), () -> {
                        int var3x = p4.J;
                        ad var10000x = this;
                        if (var3x == 0) {
                           this.Q = null;
                           if (com.larpclient.DecompiledValues.bool(var18)) {
                              this.h.removeProxy(this.M, var21.id());
                              if (var3x == 0) {
                                 return;
                              }
                           }

                           var10000x = this;
                        }

                        var10000x.h.remove(this.M, var21.id());
                     }, true, false, var4));
                     var6.add(new ad.m(new b5.r(var25 - 56, var24.y() + 4, 56, 24), a(-27827, -24761), () -> this.Q = null, false, false, var4));
                     if (var5 == 0) {
                        break label86;
                     }
                  }

                  var29 = var21;
               }

               if (var5 == 0) {
                  if (!var29.current()) {
                     var6.add(
                        new ad.m(
                           new b5.r(var25 - (var21.saved() ? 124 : 56), var24.y() + 4, 56, 24), var18 != 0 ? a(-27793, -30873) : a(-27826, -22835), () -> {
                              int var3x = p4.J;
                              boolean var10000x = com.larpclient.DecompiledValues.bool(var18);
                              if (var3x == 0) {
                                 if (com.larpclient.DecompiledValues.bool(var18)) {
                                    if (var21.id().equals(c)) {
                                       this.h.proxyOff(this.M);
                                       if (var3x == 0) {
                                          return;
                                       }
                                    }

                                    this.h.useProxy(this.M, var21.id());
                                    if (var3x == 0) {
                                       return;
                                    }
                                 }

                                 var10000x = var21.launcher();
                              }

                              if (var10000x) {
                                 this.h.returnToLauncher(this.M);
                                 if (var3x == 0) {
                                    return;
                                 }
                              }

                              this.h.switchTo(this.M, var21.id());
                           }, false, false, var4
                        )
                     );
                  }

                  var29 = var21;
               }

               var28 = (com.larpclient.DecompiledValues.integer(var29.saved()));
               if (var5 != 0) {
                  break label79;
               }

               if (var28 != 0) {
                  var6.add(new ad.m(new b5.r(var25 - 64, var24.y() + 4, 64, 24), a(-27837, 27558), () -> this.Q = var21.id(), true, false, var4));
               }
            }
         }

         var28 = var18;
      }

      if (var28 != 0) {
         List var22 = g(var7, 2);
         var6.add(new ad.m((b5.r)var22.get(0), a(-27838, 4307), () -> this.k(((ad.h)null).p), false, false, var3.size()));
         var6.add(new ad.m((b5.r)var22.get(1), a(-27832, 15457), () -> this.k(((ad.h)null).x), false, false, var3.size()));
         if (var5 == 0) {
            return var6;
         }
      }

      List var23 = g(var7, 3);
      var6.add(new ad.m((b5.r)var23.get(0), a(-27800, 24029), () -> {
         this.Q = null;
         this.h.add(this.M);
      }, false, false, var3.size()));
      var6.add(new ad.m((b5.r)var23.get(1), a(-27818, 23563), () -> this.k(((ad.h)null).R), false, false, var3.size()));
      var6.add(new ad.m((b5.r)var23.get(2), z(), () -> this.k(((ad.h)null).s), false, D(), var3.size()));
      return var6;
   }

   private List<a_> E(ad.v var1) {
      int var2 = p4.J;
      ad.v var10000 = var1;
      if (var2 == 0) {
         if (var1 == ad.v.u) {
            return List.of(this.r);
         }

         var10000 = var1;
      }

      return var10000 == ad.v.h ? List.of(this.Y, this.f, this.E) : List.of();
   }

   private List<Object> a(ad.v var1, List<ad.m> var2) {
      Iterator var9 = null;
      int var10000 = p4.J;
      ArrayList var4 = new ArrayList();
      int var3 = var10000;
      Iterator var5 = var2.iterator();

      while (true) {
         if (var5.hasNext()) {
            var9 = var5;
            if (var3 != 0) {
               break;
            }

            ad.m var6 = (ad.m)var5.next();
            if (var3 == 0 && var6.line() == -2) {
               var4.add(var6);
            }

            if (var3 == 0) {
               continue;
            }
         }

         var4.addAll(this.E(var1));
         var9 = var2.iterator();
         break;
      }

      var5 = var9;

      while (var5.hasNext()) {
         ad.m var8 = (ad.m)var5.next();
         if (var3 == 0 && var8.line() != -2) {
            var4.add(var8);
         }

         if (var3 != 0) {
            break;
         }
      }

      return var4;
   }

   private void i(ad.j var1, ad.v var2) {
      int var10000 = p4.J;
      List var4 = this.E(var2);
      int var3 = var10000;
      int var5 = 0;

      while (var5 < var4.size()) {
         b5.r var6 = q(var1, var2, var2 == ad.v.h ? var5 + 1 : var5);
         ((a_)var4.get(var5)).bounds(var6.x(), var6.y(), var6.width());
         ((a_)var4.get(var5)).x = var6.height();
         var5++;
         if (var3 != 0) {
            break;
         }
      }
   }

   private void W(List<Object> var1) {
      int var10000 = p4.J;
      Iterator var3 = List.of(this.r, this.Y, this.f, this.E).iterator();
      int var2 = var10000;

      while (var3.hasNext()) {
         a_ var4;
         boolean var5;
         label32: {
            label40: {
               var4 = (a_)var3.next();
               var5 = (boolean)this;
               if (var2 == 0) {
                  if (this.L < 0) {
                     break label40;
                  }

                  var5 = (boolean)this;
               }

               if (var2 == 0) {
                  if (var5.L >= var1.size()) {
                     break label40;
                  }

                  var5 = (boolean)var1.get(this.L);
               }

               if (var5 == var4) {
                  var5 = true;
                  break label32;
               }
            }

            var5 = false;
         }

         var4.G = var5;
         if (var2 != 0) {
            break;
         }
      }
   }

   private void k(ad.h var1) {
      label19: {
         this.I = var1;
         this.Q = null;
         int var10000 = p4.J;
         this.H = 0;
         int var2 = var10000;
         ad var5 = this;
         if (var2 == 0) {
            this.d = 0;
            this.q = 0;
            this.k = "";
            this.h.clearMessage();
            if (var1 != ((ad.h)null).x && var1 != ((ad.h)null).s) {
               break label19;
            }

            var5 = this;
         }

         var5.p();
      }

      ad.v var3 = this.R$adv();
      if (B(var3)) {
         List var4 = this.a(var3, this.A(this.o(var3, 0), var3, List.of(), -1));
         this.L = var4.indexOf(this.E(var3).getFirst());
         this.W(var4);
      }
   }

   private void p() {
      int var10000 = p4.J;
      Iterator var2 = List.of(this.r, this.Y, this.f, this.E).iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            a_ var3 = (a_)var2.next();
            var3.h = "";
            if (var1 != 0) {
               break;
            }

            var3.blur();
            if (var1 == 0) {
               continue;
            }
         }

         this.V = 0;
         this.L = 0;
         this.k = "";
         this.J = com.larpclient.proxy.i.l.i;
         break;
      }
   }

   private void a() {
      int var1 = p4.J;
      ad var10000 = this;
      if (var1 == 0) {
         if (this.R() != ad.v.u) {
            return;
         }

         this.k = "";
         var10000 = this;
      }

      var10000.h.addToken(this.M, this.r.h, () -> {
         this.r.h = "";
         this.k(((ad.h)null).x);
      });
   }

   private void z$V() {
      String var1 = Minecraft.getInstance().keyboardHandler.getClipboard();
      this.r.h = "";
      this.r.G = true;
      this.r.f(var1);
      ad.v var2 = this.R$adv();
      List var3 = this.a(var2, this.A(this.o(var2, 0), var2, List.of(), -1));
      this.L = var3.indexOf(this.r);
      this.W(var3);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void s() {
      int var1 = p4.J;
      ad var10000 = this;
      label20:
      if (var1 != 0) {
         com.larpclient.proxy.i var2;
         try {
            var2 = com.larpclient.proxy.i.parse(var10000.J, this.Y.h, this.f.h, this.E.h);
         } catch (IllegalArgumentException var4) {
            this.k = var4.getMessage();
            return;
         }

         this.k = "";
         this.h.saveProxy(this.M, var2, () -> this.k(((ad.h)null).s));
      } else if (this.R() == ad.v.h) {
         try {
            var10000 = this;
            break label20;
         } catch (IllegalArgumentException var5) {
            this.k = var5.getMessage();
         }
      }
   }

   private void a(String var1) {
      ad var6 = null;
      this.k = "";
      int var3 = this.V;
      int var10000 = p4.J;
      this.V = var1.length();
      int var2 = var10000;
      String var5 = var1;
      if (var2 == 0) {
         if (var1.length() - var3 <= 1) {
            return;
         }

         var5 = var1;
      }

      com.larpclient.proxy.i.d var4;
      label36: {
         var4 = com.larpclient.proxy.i.split(var5, this.J);
         if (var2 == 0) {
            if (var4 == null) {
               return;
            }

            var6 = this;
            if (var2 != 0) {
               break label36;
            }

            this.J = var4.type();
            this.Y.h = var4.address();
            this.V = this.Y.h.length();
         }

         if (var4.username().isEmpty() && var4.password().isEmpty()) {
            return;
         }

         this.f.h = var4.username();
         var6 = this;
      }

      var6.E.h = var4.password();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void H(GuiGraphicsExtractor var1, int var2, int var3) {
      int var54 = 0;
      int var57 = 0;
      List var59 = null;
      Iterator var66 = null;
      ad.v var69 = null;
      int var71 = 0;
      int var72 = 0;
      int var73 = 0;
      int var4 = p4.J;
      ad var10000 = this;
      if (var4 == 0) {
         if (!this.y) {
            return;
         }

         var10000 = this;
      }

      if (var4 == 0) {
         if (!var10000.h.busy() && Minecraft.getInstance().getUser() != this.D) {
            this.A();
            return;
         }

         var10000 = this;
      }

      ad.v var5;
      List var6;
      ad.j var7;
      label1195: {
         label1194: {
            var5 = var10000.R$adv();
            var6 = this.R();
            var7 = this.o(var5, var6.size());
            if (var4 == 0) {
               this.H = var7.scroll();
               if (var2 == this.A) {
                  var54 = var3;
                  if (var4 != 0) {
                     break label1195;
                  }

                  if (var3 == this.o) {
                     break label1194;
                  }
               }

               this.p = false;
               this.A = var2;
            }

            this.o = var3;
         }

         var54 = (d(var5) ? 1 : 0);
      }

      int var8;
      label1184: {
         label1201: {
            var8 = var54;
            int var55 = var8;
            if (var4 == 0) {
               if (var8 == 0) {
                  var57 = -1;
                  break label1184;
               }

               var10000 = this;
               if (var4 != 0) {
                  break label1201;
               }

               var55 = (com.larpclient.DecompiledValues.integer(this.p));
            }

            if (var55 != 0) {
               var57 = this.d;
               break label1184;
            }

            var10000 = this;
         }

         var57 = var10000.t(var7, var6.size(), var2, var3);
      }

      int var9;
      label1172: {
         label1171: {
            var9 = var57;
            if (var8 != 0) {
               var10000 = this;
               if (var4 != 0) {
                  break label1171;
               }

               if (this.Q != null) {
                  int var10 = 0;

                  while (var10 < var6.size()) {
                     var59 = var6;
                     if (var4 != 0) {
                        break label1172;
                     }

                     label1163: {
                        int var60 = (com.larpclient.DecompiledValues.integer(((ad.s)var6.get(var10)).id().equals(this.Q)));
                        if (var4 == 0) {
                           if (var60 == 0) {
                              break label1163;
                           }

                           var60 = var10;
                        }

                        var9 = var60;
                     }

                     var10++;
                     if (var4 != 0) {
                        break;
                     }
                  }
               }
            }

            var10000 = this;
         }

         var59 = var10000.A(var7, var5, var6, var9);
      }

      List var36 = var59;
      List var11 = B(var5) ? this.a(var5, var36) : List.of();
      boolean var12 = mz.c().a;
      double var13 = var12 ? this.l.L(1.0, 140) : 1.0;
      b5.r var15 = var7.panel();
      String var16 = this.A(var5);
      var1.nextStratum();
      hm.O(var1, var15.x(), var15.y(), var15.width(), var15.height(), 5, gb.b(-99347436, var13));
      hm.U(var1, var15.x(), var15.y(), var15.width(), var15.height(), 5, gb.b(-13290187, var13));
      var1.enableScissor(var15.x(), var15.y(), var15.x() + var15.width(), var15.y() + var15.height());
      boolean var31 = false /* VF: Semaphore variable */;

      try {
         label1249: {
            int var17;
            label1204: {
               label1205: {
                  label1141: {
                     var31 = true;
                     int var61 = var8;
                     if (var4 == 0) {
                        if (var8 != 0) {
                           var17 = this.H;

                           while (var17 < Math.min(var6.size(), this.H + var7.capacity())) {
                              if (var4 != 0) {
                                 var66 = var6.get(var17);
                                 break label1204;
                              }

                              ad.s var18 = (ad.s)var6.get(var17);
                              b5.r var19 = var7.row(var17);
                              int var62 = var17;
                              if (var4 == 0) {
                                 var62 = var17 == var9 ? 1 : 0;
                              }

                              int var20 = var62;
                              int var21 = var17;
                              int var63 = var20;
                              if (var4 == 0) {
                                 if (var20 != 0) {
                                    var63 = var36.stream().anyMatch(var1x -> {
                                       int var2x = p4.J;
                                       int var10000x = var1x.line();
                                       if (var2x == 0) {
                                          var10000x = var10000x == var21 ? 1 : 0;
                                       }

                                       return com.larpclient.DecompiledValues.bool(var10000x);
                                    });
                                    if (var4 == 0) {
                                       var63 = var63 != 0 ? 1 : 0;
                                    }
                                 } else {
                                    var63 = 0;
                                 }
                              } else if (var4 == 0) {
                                 var63 = var20 != 0 ? 1 : 0;
                              }

                              int var22 = var63;
                              String var64;
                              if (var4 == 0) {
                                 if (var20 != 0) {
                                    hm.O(var1, var19.x(), var19.y(), var19.width(), var19.height(), 3, gb.b(-14342875, var13));
                                 }

                                 var64 = var4 == 0 ? (var18.current() ? (var5 == ad.v.P ? a(-27824, 18217) : a(-27811, 16839)) : var18.note()) : var18.note();
                              } else {
                                 var64 = var20 != 0 ? (var5 == ad.v.P ? a(-27824, 18217) : a(-27811, 16839)) : var18.note();
                              }

                              String var23 = var64;
                              byte var65 = (byte)(com.larpclient.DecompiledValues.byteValue(var23.isEmpty()));
                              if (var4 == 0) {
                                 var65 = (byte)(var65 == 0 ? (var4 == 0 ? (var22 != 0 ? 14 : ri.a(var23) + 18) : var22 + 18) : 14);
                              }

                              int var24 = var65;
                              if (var22 != 0) {
                                 Iterator var25 = var36.iterator();

                                 while (var25.hasNext()) {
                                    var66 = var25;
                                    if (var4 != 0) {
                                       break label1204;
                                    }

                                    ad.m var26 = (ad.m)var25.next();
                                    int var67 = var26.line();
                                    if (var4 == 0) {
                                       if (var67 == var17) {
                                          var24 = Math.max(var24, var19.x() + var19.width() - var26.box().x() + 8);
                                       }
                                    } else {
                                       var24 = var67;
                                    }

                                    if (var4 != 0) {
                                       break;
                                    }
                                 }
                              }

                              String var10001 = ri.u(var18.name(), var19.width() - var24);
                              int var10002 = var19.x() + 8;
                              int var10003 = var19.y();
                              byte var10004 = 11;
                              if (var4 == 0) {
                                 var10003 += 11;
                                 var10004 = (byte)(var18.current() ? mk.a : mk.D);
                              }

                              ri.N(var1, var10001, var10002, var10003, gb.b(var10004, var13), var18.current() ? ri.j.P : ri.j.e);
                              if (var4 == 0) {
                                 if (!var23.isEmpty() && var22 == 0) {
                                    var10002 = var19.x() + var19.width() - 8 - ri.a(var23);
                                    var10003 = var19.y();
                                    var10004 = 11;
                                    if (var4 == 0) {
                                       var10003 += 11;
                                       var10004 = (byte)(a(-27817, 8748).equals(var23) ? -24915 : mk.d);
                                    }

                                    ri.G(var1, var23, var10002, var10003, gb.b(var10004, var13));
                                 }

                                 var17++;
                              }

                              if (var4 != 0) {
                                 break;
                              }
                           }

                           int var68 = var6.size();
                           if (var4 == 0) {
                              if (var68 > var7.capacity()) {
                                 var17 = var7.capacity() * 32;
                                 int var39 = Math.max(8, var17 * var7.capacity() / var6.size());
                                 int var42 = (var17 - var39) * this.H / (var6.size() - var7.capacity());
                                 qo.M(var1, var15.x() + var15.width() - 3, var15.y() + 6 + var42, 1, var39, gb.b(mk.D, var13));
                              }

                              var68 = var7.statusHeight();
                           }

                           if (var68 > 0) {
                              int var78 = var15.x() + 10;
                              int var83 = var7.footer().y() - var7.statusHeight() + 1;
                              int var88 = var15.width() - 20;
                              byte var10006 = (byte)(com.larpclient.DecompiledValues.byteValue(this.R(var5)));
                              if (var4 == 0) {
                                 var10006 = (byte)(var10006 != 0 ? -24915 : mk.d);
                              }

                              m(var1, var16, var78, var83, var88, 2, var10006, var13);
                           }

                           qo.M(var1, var15.x() + 6, var7.footer().y() - 3, var15.width() - 12, 1, gb.b(-13619152, var13));
                           if (var4 == 0) {
                              var17 = 0;
                              break label1205;
                           }
                        }

                        var69 = var5;
                        if (var4 != 0) {
                           break label1141;
                        }

                        var61 = (com.larpclient.DecompiledValues.integer(B(var5)));
                     }

                     if (var61 != 0) {
                        this.i(var7, var5);
                        boolean var38 = var5 == ad.v.u;
                        m(var1, var38 ? a(-27819, -11697) : a(-27830, -12248), var15.x() + 10, var15.y() + 10, var15.width() - 20, 1, mk.a, var13);
                        if (var4 == 0) {
                           if (var38) {
                              m(var1, a(-27799, -5195), var15.x() + 10, var15.y() + 24, var15.width() - 20, 2, mk.D, var13);
                           }

                           this.W(var11);
                        }

                        label1211: {
                           for (a_ var43 : this.E(var5)) {
                              if (var4 != 0) {
                                 break label1211;
                              }

                              var43.render(var1, var2, var3);
                              if (var4 != 0) {
                                 break;
                              }
                           }

                           if (!var16.isBlank()) {
                              int var79 = var15.x() + 10;
                              int var84 = var7.footer().y() - 4 - 20;
                              int var89 = var15.width() - 20;
                              byte var94 = (byte)(com.larpclient.DecompiledValues.byteValue(this.R(var5)));
                              if (var4 == 0) {
                                 var94 = (byte)(var94 != 0 ? -24915 : mk.d);
                              }

                              m(var1, var16, var79, var84, var89, 2, var94, var13);
                           }

                           qo.M(var1, var15.x() + 6, var7.footer().y() - 3, var15.width() - 12, 1, gb.b(-13619152, var13));
                        }

                        if (var4 == 0) {
                           var17 = 0;
                           break label1205;
                        }

                        var69 = var5;
                     } else {
                        var69 = var5;
                     }
                  }

                  label1213: {
                     if (var4 == 0) {
                        if (var69 == ad.v.t) {
                           m(var1, a(-27805, 9349), var15.x() + 10, var15.y() + 12, var15.width() - 20, 1, mk.a, var13);
                           m(var1, a(-27840, 32653), var15.x() + 10, var15.y() + 30, var15.width() - 20, 1, mk.D, var13);
                           ri.M(var1, this.h.code(), var15.x() + var15.width() / 2, var15.y() + 49, gb.b(mk.a, var13));
                           m(var1, a(-27795, 6594), var15.x() + 10, var15.y() + 69, var15.width() - 20, 2, mk.D, var13);
                           if (var4 == 0) {
                              break label1213;
                           }

                           var69 = var5;
                        } else {
                           var69 = var5;
                        }
                     }

                     if (var69 == ad.v.X) {
                        m(var1, a(-27823, -13023), var15.x() + 10, var15.y() + 12, var15.width() - 20, 1, mk.a, var13);
                        m(var1, a(-27807, -28066), var15.x() + 10, var15.y() + 34, var15.width() - 20, 3, mk.D, var13);
                        if (var4 == 0) {
                           break label1213;
                        }
                     }

                     String var74 = var4 == 0 ? (this.h.status().isBlank() ? a(-27816, 15974) : this.h.status()) : this.h.status();
                     int var80 = var15.x() + 10;
                     int var85 = var15.y() + 12;
                     int var90 = var15.width() - 20;
                     int var10005 = 1;
                     int var95 = var7.footer().y();
                     int var10007 = var15.y();
                     if (var4 == 0) {
                        var95 -= var10007;
                        var10007 = var5 == ad.v.g ? 46 : 18;
                     }

                     var95 = (var95 - var10007) / 10;
                     if (var4 == 0) {
                        var10005 = Math.max(1, var95);
                        var95 = this.h.error() ? -24915 : mk.D;
                     }

                     m(var1, var74, var80, var85, var90, var10005, var95, var13);
                  }

                  var17 = 0;
               }

               if (var17 >= var36.size()) {
                  var31 = false;
                  break label1249;
               }

               var66 = var36.get(var17);
            }

            while (true) {
               ad.m var41 = (ad.m)var66;
               if (var4 != 0) {
                  var31 = false;
                  return;
               }

               b5.r var44;
               label1013: {
                  label1215: {
                     var44 = var41.box();
                     var10000 = this;
                     if (var4 == 0) {
                        if (!this.p) {
                           break label1215;
                        }

                        var10000 = this;
                     }

                     var71 = (var10000.M(var5, var36, var11, var17) ? 1 : 0);
                     if (var4 != 0) {
                        break label1013;
                     }

                     if (var71 != 0) {
                        var71 = 1;
                        break label1013;
                     }
                  }

                  var71 = 0;
               }

               int var45;
               label1002: {
                  label1216: {
                     var45 = var71;
                     var72 = (this.p ? 1 : 0);
                     if (var4 == 0) {
                        if (this.p) {
                           break label1216;
                        }

                        var72 = (M(var44, var2, var3) ? 1 : 0);
                     }

                     if (var4 != 0) {
                        break label1002;
                     }

                     if (var72 != 0) {
                        var72 = 1;
                        break label1002;
                     }
                  }

                  var72 = 0;
               }

               int var46;
               label991: {
                  label1217: {
                     label1218: {
                        var46 = var72;
                        var73 = (byte)(var41.selected() ? 1 : 0);
                        if (var4 == 0) {
                           if (var73 != 0) {
                              break label1218;
                           }

                           var73 = var45;
                        }

                        if (var4 == 0) {
                           if (var73 != 0) {
                              break label1218;
                           }

                           var73 = var46;
                        }

                        if (var4 != 0) {
                           break label991;
                        }

                        if (var73 == 0) {
                           break label1217;
                        }
                     }

                     int var75 = var44.x();
                     int var81 = var44.y();
                     int var86 = var44.width();
                     int var91 = var44.height();
                     byte var97 = (byte)(com.larpclient.DecompiledValues.byteValue(var41.selected()));
                     if (var4 == 0) {
                        var97 = (byte)(var97 != 0 ? -13882324 : -13421773);
                     }

                     hm.O(var1, var75, var81, var86, var91, 3, gb.b(var97, var13));
                  }

                  var73 = var45;
               }

               if (var4 == 0) {
                  if (var73 != 0) {
                     hm.U(var1, var44.x(), var44.y(), var44.width(), var44.height(), 3, gb.b(mk.D, var13));
                  }

                  var73 = ri.a(var41.label());
               }

               int var47 = var73;
               float var48 = G(var47, var44.width() - 12);
               var1.pose().pushMatrix();

               try {
                  String var76;
                  int var93;
                  label1219: {
                     var1.pose().translate(var44.x() + (var44.width() - var47 * var48) / 2.0F, var44.y() + (var44.height() - 9.0F * var48) / 2.0F);
                     var1.pose().scale(var48, var48);
                     var76 = var41.label();
                     ad.m var92 = var41;
                     if (var4 == 0) {
                        if (var41.destructive()) {
                           var93 = -24915;
                           break label1219;
                        }

                        var92 = var41;
                     }

                     var93 = (com.larpclient.DecompiledValues.integer(var92.selected()));
                     label963:
                     if (var4 == 0) {
                        if (var93 == 0) {
                           var93 = var46;
                           if (var4 != 0) {
                              break label963;
                           }

                           if (var46 == 0) {
                              var93 = var45;
                              if (var4 != 0) {
                                 break label963;
                              }

                              if (var45 == 0) {
                                 var93 = mk.D;
                                 break label963;
                              }
                           }
                        }

                        var93 = mk.a;
                     }
                  }

                  ri.G(var1, var76, 0, 0, gb.b(var93, var13));
               } finally {
                  var1.pose().popMatrix();
               }

               var17++;
               if (var4 != 0) {
                  var31 = false;
                  break;
               }

               if (var17 >= var36.size()) {
                  var31 = false;
                  break;
               }

               var66 = var36.get(var17);
            }
         }
      } finally {
         if (var31) {
            var1.disableScissor();
         }
      }

      var1.disableScissor();
   }

   private boolean M(ad.v var1, List<ad.m> var2, List<Object> var3, int var4) {
      int var5 = p4.J;
      Object var10000 = var1;
      if (var5 == 0) {
         if (B(var1)) {
            var10000 = this;
            if (var5 == 0) {
               if (this.L < 0) {
                  return false;
               }

               var10000 = this;
            }

            if (var5 == 0) {
               if (((ad)var10000).L >= var3.size()) {
                  return false;
               }

               var10000 = var3.get(this.L);
            }

            if (var10000 == var2.get(var4)) {
               return true;
            }

            return false;
         }

         var10000 = var1;
      }

      if (var5 == 0) {
         if (!d((ad.v)var10000)) {
            int var11 = this.q;
            if (var5 == 0) {
               var11 = this.q == var4 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var11);
         }

         var10000 = var2.get(var4);
      }

      int var6 = ((ad.m)var10000).line();
      int var7 = 0;
      int var9 = var6;
      if (var5 == 0) {
         if (var6 != this.d) {
            return false;
         }

         var9 = 0;
      }

      int var8 = var9;

      while (true) {
         if (var8 < var4) {
            var9 = ((ad.m)var2.get(var8)).line();
            if (var5 != 0) {
               break;
            }

            if (var9 == var6) {
               var7++;
            }

            var8++;
            if (var5 == 0) {
               continue;
            }
         }

         var9 = var7;
         break;
      }

      if (var5 == 0) {
         var9 = var9 == this.q ? 1 : 0;
      }

      return com.larpclient.DecompiledValues.bool(var9);
   }

   public static float G(int var0, int var1) {
      return Math.min(1.0F, (float)Math.max(1, var1) / Math.max(1, var0));
   }

   private static void m(GuiGraphicsExtractor var0, String var1, int var2, int var3, int var4, int var5, int var6, double var7) {
      Minecraft var10 = Minecraft.getInstance();
      int var10000 = p4.J;
      List var11 = var10.font.split(ri.S(var1, ri.j.e), var4);
      int var9 = var10000;
      int var12 = 0;

      while (var12 < Math.min(var5, var11.size())) {
         var0.text(var10.font, (FormattedCharSequence)var11.get(var12), var2, var3 + var12 * 10, gb.b(var6, var7), false);
         var12++;
         if (var9 != 0) {
            break;
         }
      }
   }

   public boolean s(MouseButtonEvent var1) {
      List var18 = null;
      ad.m var20 = null;
      int var21 = 0;
      int var2 = p4.J;
      ad var10000 = this;
      if (var2 == 0) {
         if (!this.y) {
            return false;
         }

         var10000 = this;
      }

      ad.v var3 = var10000.R$adv();
      List var4 = this.R();
      ad.j var5 = this.o(var3, var4.size());
      int var15 = (com.larpclient.DecompiledValues.integer(M(var5.panel(), var1.x(), var1.y())));
      if (var2 == 0) {
         if (var15 == 0) {
            this.A();
            return true;
         }

         var15 = gk.z(var1);
      }

      if (var2 == 0) {
         if (var15 != 0) {
            return true;
         }

         this.p = false;
         var15 = (com.larpclient.DecompiledValues.integer(d(var3)));
      }

      int var6 = var15;
      int var16 = var6;
      if (var2 == 0) {
         var16 = var6 != 0 ? this.t(var5, var4.size(), (int)var1.x(), (int)var1.y()) : -1;
      }

      int var7;
      label125: {
         label124: {
            var7 = var16;
            if (var6 != 0) {
               var10000 = this;
               if (var2 != 0) {
                  break label124;
               }

               if (this.Q != null) {
                  int var8 = 0;

                  while (var8 < var4.size()) {
                     var18 = var4;
                     if (var2 != 0) {
                        break label125;
                     }

                     label116: {
                        int var19 = (com.larpclient.DecompiledValues.integer(((ad.s)var4.get(var8)).id().equals(this.Q)));
                        if (var2 == 0) {
                           if (var19 == 0) {
                              break label116;
                           }

                           var19 = var8;
                        }

                        var7 = var19;
                     }

                     var8++;
                     if (var2 != 0) {
                        break;
                     }
                  }
               }
            }

            var10000 = this;
         }

         var18 = var10000.A(var5, var3, var4, var7);
      }

      List var12 = var18;
      Iterator var9 = var12.iterator();

      label135: {
         label99: {
            label98:
            while (true) {
               if (var9.hasNext()) {
                  ad.m var10 = (ad.m)var9.next();
                  if (var2 != 0) {
                     break;
                  }

                  var20 = var10;
                  if (var2 != 0) {
                     break label135;
                  }

                  if (M(var10.box(), var1.x(), var1.y())) {
                     var20 = var10;
                     break label135;
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               var21 = (B(var3) ? 1 : 0);
               if (var2 != 0) {
                  break label99;
               }

               if (var21 != 0) {
                  this.i(var5, var3);
                  List var13 = this.a(var3, var12);

                  for (a_ var11 : this.E(var3)) {
                     if (var2 != 0) {
                        break label98;
                     }

                     if (var11.contains(var1.x(), var1.y())) {
                        this.L = var13.indexOf(var11);
                     }

                     if (var2 != 0) {
                        break;
                     }
                  }

                  this.W(var13);
               }
               break;
            }

            var21 = var7;
         }

         if (var2 == 0) {
            if (var21 >= 0) {
               this.d = var7;
               this.q = 0;
            }

            var21 = 1;
         }

         return (var21 != 0);
      }

      var20.action().run();
      return true;
   }

   public boolean g(CharacterEvent var1) {
      boolean var6 = false;
      int var2 = p4.J;
      ad var10000 = this;
      if (var2 == 0) {
         if (!this.y) {
            return false;
         }

         var10000 = this;
      }

      Iterator var3 = var10000.E(this.R$adv()).iterator();

      while (true) {
         if (var3.hasNext()) {
            label30: {
               a_ var4 = (a_)var3.next();
               a_ var5 = var4;
               if (var2 == 0) {
                  var6 = var4.G;
                  if (var2 != 0) {
                     break;
                  }

                  if (!var4.G) {
                     break label30;
                  }

                  var5 = var4;
               }

               var5.character(var1.codepoint());
            }

            if (var2 == 0) {
               continue;
            }
         }

         var6 = true;
         break;
      }

      return var6;
   }

   public boolean v(double var1, double var3, double var5) {
      int var7 = p4.J;
      ad var10000 = this;
      if (var7 == 0) {
         if (!this.y) {
            return false;
         }

         var10000 = this;
      }

      ad.v var8 = var10000.R$adv();
      List var9 = this.R();
      ad.j var10 = this.o(var8, var9.size());
      boolean var11 = d(var8);
      if (var7 == 0) {
         if (var11) {
            boolean var14 = M(var10.panel(), var1, var3);
            if (var7 != 0) {
               return var14;
            }

            if (var14) {
               double var12;
               int var15 = (var12 = var5 - 0.0) == 0.0 ? 0 : (var12 < 0.0 ? -1 : 1);
               if (var7 != 0) {
                  return com.larpclient.DecompiledValues.bool(var15);
               }

               if (com.larpclient.DecompiledValues.bool(var15)) {
                  int var10001 = var10.scroll();
                  double var13;
                  int var10002 = (var13 = var5 - 0.0) == 0.0 ? 0 : (var13 < 0.0 ? -1 : 1);
                  if (var7 == 0) {
                     var10002 = var10002 > 0 ? -1 : 1;
                  }

                  this.H = Math.clamp(var10001 + var10002, 0, Math.max(0, var9.size() - var10.capacity()));
                  this.Q = null;
               }
            }
         }

         var11 = true;
      }

      return var11;
   }

   public boolean W(KeyEvent var1) {
      ad.v var28 = null;
      ad var29 = null;
      int var2 = p4.J;
      int var10000 = (com.larpclient.DecompiledValues.integer(this.y));
      if (var2 == 0) {
         if (!this.y) {
            return false;
         }

         var10000 = gk.t(var1);
      }

      int var3 = var10000;
      ad.v var4 = this.R$adv();
      if (var2 == 0) {
         if (var3 == 256) {
            ad var27 = this;
            if (var2 == 0) {
               if (this.z) {
                  this.z = false;
                  if (var2 == 0) {
                     return true;
                  }
               }

               var27 = this;
            }

            label237: {
               if (var2 == 0) {
                  if (var27.Q == null) {
                     break label237;
                  }

                  var27 = this;
               }

               var27.Q = null;
               if (var2 == 0) {
                  return true;
               }
            }

            label229: {
               label228: {
                  label462: {
                     var28 = var4;
                     if (var2 == 0) {
                        if (var4 == ad.v.u) {
                           break label462;
                        }

                        var28 = var4;
                     }

                     if (var2 != 0) {
                        break label229;
                     }

                     if (var28 != ad.v.P) {
                        break label228;
                     }
                  }

                  this.k(((ad.h)null).x);
                  if (var2 == 0) {
                     return true;
                  }
               }

               var28 = var4;
            }

            if (var28 == ad.v.h) {
               this.k(((ad.h)null).s);
               if (var2 == 0) {
                  return true;
               }
            }

            this.A();
            return true;
         }

         this.p = true;
      }

      List var5 = this.R();
      ad.j var6 = this.o(var4, var5.size());
      var10000 = var1.modifiers();
      if (var2 == 0) {
         var10000 = (var10000 & 1) != 0 ? 1 : 0;
      }

      int var7;
      var7 = var10000;
      var10000 = var3;
      label454:
      if (var2 == 0) {
         if (var3 != 257) {
            var10000 = var3;
            if (var2 != 0) {
               break label454;
            }

            if (var3 != 335) {
               var10000 = var3;
               if (var2 != 0) {
                  break label454;
               }

               if (var3 != 32) {
                  var10000 = 0;
                  break label454;
               }
            }
         }

         var10000 = 1;
      }

      int var8 = var10000;
      if (var2 == 0) {
         if (!d(var4)) {
            List var15 = this.A(var6, var4, var5, -1);
            var10000 = (com.larpclient.DecompiledValues.integer(B(var4)));
            if (var2 == 0) {
               if (var10000 != 0) {
                  List var16 = this.a(var4, var15);
                  this.L = Math.clamp(this.L, 0, var16.size() - 1);
                  Object var17 = var16.get(this.L);
                  var10000 = var3;
                  if (var2 == 0) {
                     if (var3 == 258) {
                        int var35 = var7;
                        if (var2 == 0) {
                           var35 = var7 != 0 ? -1 : 1;
                        }

                        this.L = Math.floorMod(this.L + var35, var16.size());
                        this.W(var16);
                        return true;
                     }

                     var10000 = (com.larpclient.DecompiledValues.integer(var17 instanceof a_));
                  }

                  if (var2 == 0) {
                     if (var10000 != 0) {
                        a_ var19 = (a_)var17;
                        var19.G = true;
                        var19.key(var3);
                        return true;
                     }

                     var10000 = var3;
                  }

                  label286: {
                     label487: {
                        label467: {
                           if (var2 == 0) {
                              if (var10000 == 264) {
                                 break label467;
                              }

                              var10000 = var3;
                           }

                           if (var2 == 0) {
                              if (var10000 == 262) {
                                 break label467;
                              }

                              var10000 = var3;
                           }

                           if (var2 == 0) {
                              if (var10000 == 265) {
                                 break label467;
                              }

                              var10000 = var3;
                           }

                           if (var2 != 0) {
                              break label286;
                           }

                           if (var10000 != 263) {
                              break label487;
                           }
                        }

                        int var34;
                        var34 = var3;
                        label264:
                        if (var2 == 0) {
                           if (var3 != 265) {
                              var34 = var3;
                              if (var2 != 0) {
                                 break label264;
                              }

                              if (var3 != 263) {
                                 var34 = 1;
                                 break label264;
                              }
                           }

                           var34 = -1;
                        }

                        this.L = Math.floorMod(this.L + var34, var16.size());
                        this.W(var16);
                        if (var2 == 0) {
                           return true;
                        }
                     }

                     var10000 = var8;
                  }

                  if (var2 != 0) {
                     return com.larpclient.DecompiledValues.bool(var10000);
                  }

                  if (var10000 != 0) {
                     boolean var37 = var17 instanceof ad.m;
                     if (var2 != 0) {
                        return var37;
                     }

                     if (var37) {
                        ad.m var18 = (ad.m)var17;
                        var18.action().run();
                     }
                  }

                  return true;
               }

               var10000 = var3;
            }

            label331: {
               label488: {
                  label470: {
                     if (var2 == 0) {
                        if (var10000 == 258) {
                           break label470;
                        }

                        var10000 = var3;
                     }

                     if (var2 == 0) {
                        if (var10000 == 264) {
                           break label470;
                        }

                        var10000 = var3;
                     }

                     if (var2 != 0) {
                        break label331;
                     }

                     if (var10000 != 265) {
                        break label488;
                     }
                  }

                  int var33;
                  var33 = var3;
                  label314:
                  if (var2 == 0) {
                     if (var3 != 265) {
                        var33 = var7;
                        if (var2 != 0) {
                           break label314;
                        }

                        if (var7 == 0) {
                           var33 = 1;
                           break label314;
                        }
                     }

                     var33 = -1;
                  }

                  this.q = Math.floorMod(this.q + var33, Math.max(1, var15.size()));
               }

               var10000 = var8;
            }

            if (var2 == 0) {
               if (var10000 != 0) {
                  if (var2 != 0) {
                     return com.larpclient.DecompiledValues.bool(this.q);
                  }

                  if (this.q >= 0) {
                     if (var2 != 0) {
                        return com.larpclient.DecompiledValues.bool(this.q);
                     }

                     if (this.q < var15.size()) {
                        ((ad.m)var15.get(this.q)).action().run();
                     }
                  }
               }

               var10000 = 1;
            }

            return com.larpclient.DecompiledValues.bool(var10000);
         }

         this.d = Math.clamp(this.d, 0, var5.size());
      }

      label442: {
         label472: {
            int var9;
            int var10;
            label440: {
               label473: {
                  label474: {
                     var9 = var5.size() + 1;
                     var10 = Q(this.A(var6, var4, var5, this.d), this.d);
                     var10000 = var3;
                     if (var2 == 0) {
                        if (var3 == 264) {
                           break label474;
                        }

                        var10000 = var3;
                     }

                     if (var2 != 0) {
                        break label440;
                     }

                     if (var10000 != 265) {
                        break label473;
                     }
                  }

                  int var10002 = var3;
                  if (var2 == 0) {
                     var10002 = var3 == 265 ? -1 : 1;
                  }

                  this.d = Math.floorMod(this.d + var10002, var9);
                  this.q = 0;
                  this.Q = null;
                  if (var2 == 0) {
                     break label472;
                  }
               }

               var10000 = var3;
            }

            label424:
            if (var2 == 0) {
               if (var10000 == 258) {
                  var10000 = var7;
                  if (var2 != 0) {
                     break label424;
                  }

                  if (var7 == 0) {
                     ad var23 = this;
                     if (var2 == 0) {
                        if (this.q < var10 - 1) {
                           this.q++;
                           if (var2 == 0) {
                              break label472;
                           }
                        }

                        this.d = Math.floorMod(this.d + 1, var9);
                        this.q = 0;
                        var23 = this;
                     }

                     var23.Q = null;
                     if (var2 == 0) {
                        break label472;
                     }
                  }
               }

               var10000 = var3;
            }

            if (var2 == 0) {
               if (var10000 == 258) {
                  ad var24 = this;
                  if (var2 == 0) {
                     if (this.q > 0) {
                        this.q--;
                        if (var2 == 0) {
                           break label472;
                        }
                     }

                     this.d = Math.floorMod(this.d - 1, var9);
                     this.Q = null;
                     var24 = this;
                  }

                  var24.q = Math.max(0, Q(this.A(var6, var4, var5, this.d), this.d) - 1);
                  if (var2 == 0) {
                     break label472;
                  }
               }

               var10000 = var3;
            }

            if (var2 == 0) {
               if (var10000 == 268) {
                  this.d = 0;
                  this.q = 0;
                  if (var2 == 0) {
                     break label472;
                  }
               }

               var10000 = var3;
            }

            if (var2 == 0) {
               if (var10000 == 269) {
                  this.d = var5.size();
                  this.q = 0;
                  if (var2 == 0) {
                     break label472;
                  }
               }

               var10000 = var3;
            }

            label475: {
               if (var2 == 0) {
                  if (var10000 == 263) {
                     break label475;
                  }

                  var10000 = var3;
               }

               if (var2 != 0) {
                  break label442;
               }

               if (var10000 != 262) {
                  break label472;
               }
            }

            int var32 = var3;
            if (var2 == 0) {
               var32 = var3 == 262 ? 1 : -1;
            }

            this.q = Math.clamp(this.q + var32, 0, Math.max(0, var10 - 1));
         }

         var10000 = this.d;
      }

      if (var2 == 0) {
         if (var10000 < var5.size()) {
            long var30;
            label371: {
               label477: {
                  int var10001 = this.d;
                  if (var2 == 0) {
                     if (this.d < this.H) {
                        var30 = this.d;
                        break label371;
                     }

                     var29 = this;
                     if (var2 != 0) {
                        break label477;
                     }

                     var10001 = this.d;
                  }

                  if (var10001 >= this.H + var6.capacity()) {
                     var30 = this.d - var6.capacity() + 1;
                     break label371;
                  }

                  var29 = this;
               }

               var30 = var29.H;
            }

            this.H = Math.clamp(var30, 0, Math.max(0, var5.size() - var6.capacity()));
         }

         var10000 = var8;
      }

      if (var2 == 0) {
         if (var10000 != 0) {
            var6 = this.o(var4, var5.size());
            int var11 = 0;

            for (ad.m var13 : this.A(var6, var4, var5, this.d)) {
               var10000 = var13.line();
               if (var2 != 0) {
                  return com.larpclient.DecompiledValues.bool(var10000);
               }

               label350: {
                  ad var31 = this;
                  if (var2 == 0) {
                     if (var10000 != this.d) {
                        break label350;
                     }

                     var10000 = var11++;
                     var31 = this;
                  }

                  if (var10000 == var31.q) {
                     var13.action().run();
                     if (var2 == 0) {
                        break;
                     }
                  }
               }

               if (var2 != 0) {
                  break;
               }
            }
         }

         var10000 = 1;
      }

      return com.larpclient.DecompiledValues.bool(var10000);
   }

   private static int Q(List<ad.m> var0, int var1) {
      int var3 = 0;
      int var2 = p4.J;
      Iterator var4 = var0.iterator();

      int var10000;
      while (true) {
         if (var4.hasNext()) {
            ad.m var5 = (ad.m)var4.next();
            var10000 = var5.line();
            if (var2 != 0) {
               break;
            }

            if (var10000 == var1) {
               var3++;
            }

            if (var2 == 0) {
               continue;
            }
         }

         var10000 = var3;
         break;
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private enum h {
      x(),
      R(),
      s(),
      p();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record j(b5.r panel, b5.r footer, int capacity, int scroll, int statusHeight) {
      public b5.r row(int var1) {
         return new b5.r(this.panel.x() + 6, this.panel.y() + 6 + (var1 - this.scroll) * 32, this.panel.width() - 12, 32);
      }
   }

   private record m(b5.r box, String label, Runnable action, boolean destructive, boolean selected, int line) {
   }

   public record s(UUID id, String name, boolean current, boolean saved, boolean launcher, String note) {
   }

   public enum v {
      b(),
      v(),
      t(),
      g(),
      X(),
      u(),
      P(),
      h();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
