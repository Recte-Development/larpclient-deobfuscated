package com.larpclient.module;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.larpclient.g6;
import com.larpclient.gb;
import com.larpclient.gw;
import com.larpclient.mk;
import com.larpclient.sd;
import com.larpclient.loader.p0;
import com.larpclient.loader.u0;
import com.larpclient.loader.features.q8.bi;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import org.joml.Matrix4f;

public final class wm extends Module {
   private static  boolean U;
   private static Supplier<u0> D;
   private static Supplier<u0> LF;
   private static wm G;
   private final com.larpclient.module.q t = this.addSetting(new com.larpclient.module.q("Cone", "Wear the cone hat", true));
   private final com.larpclient.module.q L1 = this.addSetting(new com.larpclient.module.q("Kippah", "Wear the kippah", false));
   private final com.larpclient.module.q o = this.addSetting(new com.larpclient.module.q("Crown", "Wear the crown", false));
   private final com.larpclient.module.q v = this.addSetting(new com.larpclient.module.q("Halo", "Wear the halo", false));
   private final com.larpclient.module.q L5 = this.addSetting(new com.larpclient.module.q("Horns", "Wear the fiery horns", false));
   private final com.larpclient.module.q x = this.addSetting(new com.larpclient.module.q("Dominus", "Wear the Dominus hood", false));
   private final f A = this.addSetting(new f("Kippah Color", "Skullcap fabric color", -15258800));
   private final f LR = this.addSetting(new f("Star Color", "Star of David embroidery", -7517));
   private final z E = this.addSetting(V("Kippah Size", "Skullcap radius in blocks", 0.22, 0.15, 0.3, 0.01));
   private final z L = this.addSetting(V("Kippah Height", "Rounded dome height in blocks", 0.08, 0.03, 0.14, 0.01));
   private final z L3 = this.addSetting(new z("Kippah Offset", "Clearance above the head in blocks", 0.005, 0.0, 0.1, 0.005) {
      private static  String d;

      @Override
      public String getValueAsString() {
         return String.format(Locale.ROOT, d, this.getValue());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }
   });
   private final z m = this.addSetting(V("Kippah Opacity", "Kippah fabric transparency", 1.0, 0.1, 1.0, 0.05));
   private final z Y = this.addSetting(V("Accessory Opacity", "Crown or halo transparency", 1.0, 0.1, 1.0, 0.05));
   private final com.larpclient.module.q w = this.addSetting(new com.larpclient.module.q("Self", "Show your hat in third person", true));
   private final com.larpclient.module.q LJ = this.addSetting(new com.larpclient.module.q("Other Players", "Local preview on nearby players; never advertises their hats", false));
   private final com.larpclient.module.q z = this.addSetting(new com.larpclient.module.q("Theme Colors", "Use the current theme gradient", true));
   private final f y = this.addSetting(new f("Top Color", "Cone tip color", -3429889));
   private final f e = this.addSetting(new f("Rim Color", "Brim color", -8890948));
   private final z K = this.addSetting(new z("Radius", "Brim radius in blocks", 0.6, 0.25, 1.0, 0.05));
   private final z d = this.addSetting(new z("Height", "Cone height in blocks", 0.3, 0.1, 0.7, 0.05));
   private final z Lx = this.addSetting(new z("Offset", "Height above the head", 0.04, 0.0, 0.5, 0.01));
   private final z Lv = this.addSetting(new z("Opacity", "Cone transparency", 0.65, 0.1, 1.0, 0.05));
   private final com.larpclient.module.q B = this.addSetting(new com.larpclient.module.q("Outline", "Fine outline on the cone brim and kippah hem", true));
   private final f T = this.addSetting(new f("Horn Color", "Horn and thorn color", -61184));
   private final com.larpclient.module.q Ll;
   private final f LH;
   private final f Lf;
   private final com.larpclient.module.q F;
   private final z q;
   private final z W;
   private final f R;
   private final com.larpclient.module.q u;
   private final com.larpclient.module.q p;
   private final com.larpclient.module.q X;
   private final com.larpclient.module.q C;
   private final com.larpclient.module.q L6;
   private final com.larpclient.module.q g;
   private final com.larpclient.module.q j;
   private final f Li;
   private final com.larpclient.module.q c;
   private final f M;
   private final z k;
   private final com.larpclient.module.q Lj;
   private final f V;
   private final f N;
   private final com.larpclient.module.q S;
   private final f a;
   private final f i;
   private final f f;
   private final com.larpclient.module.q O;
   private final com.larpclient.module.q LW;
   private final com.larpclient.module.q J;
   private final com.larpclient.module.q Lq;
   private final com.larpclient.module.q I;
   private final f Ls;
   private final f L4;
   private final f P;
   private final com.larpclient.module.q LQ;
   private final f n;
   private final f s;
   private final f Ln;
   private final List<com.larpclient.module.q> r;
   private final Map<p<?>, u0.b> Q;
   private final Map<p<?>, u0.g> H;
   private final Map<p<?>, u0.f> l;
   private final List<p<?>> Lm;
   private final Map<p<?>, z> LM;
   private final u0 b;
   public static boolean h;
   private static  String[] cb;
   private static  String[] db;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public wm() {

      p var46 = null;
      p[] var47 = null;
      p[] var48 = null;
      super("China Hat", "Wear any combination of hats, from headbands and crowns to a Shakespeare bust", Category.VISUALS, -1);
      boolean var10000 = h;
      this.Ll = this.addSetting(new com.larpclient.module.q("Horn Theme", "Horns use the theme's second color", false));
      this.LH = this.addSetting(new f("Fire Color", "Outer flames and the horn tips", -42752));
      this.Lf = this.addSetting(new f("Fire Core Color", "Bright inner flames and the hottest tip points", -2304));
      this.F = this.addSetting(new com.larpclient.module.q("Fire Theme", "Fire uses the theme accent", false));
      boolean var1 = var10000;
      this.q = this.addSetting(V("Fire Size", "Width and height of the fire between the horns", 1.0, 0.5, 2.0, 0.05));
      this.W = this.addSetting(V("Fire Heat", "How fast and high the flames rise", 1.0, 0.5, 2.0, 0.05));
      this.R = this.addSetting(new f("Dominus Color", "Tints the hood and wings; white keeps the original shading", -1));
      this.u = this.addSetting(new com.larpclient.module.q("Black Valkyrie", "Wear the Black Valkyrie helm", false));
      this.p = this.addSetting(new com.larpclient.module.q("Blue Valkyrie", "Wear the Blue Valkyrie helm", false));
      this.X = this.addSetting(new com.larpclient.module.q("Emerald Valkyrie", "Wear the Emerald Valkyrie helm", false));
      this.C = this.addSetting(new com.larpclient.module.q("Black Sparkle Time Fedora", "Wear the Black Sparkle Time Fedora", false));
      this.L6 = this.addSetting(new com.larpclient.module.q("Purple Sparkle Time Fedora", "Wear the Purple Sparkle Time Fedora", false));
      this.g = this.addSetting(new com.larpclient.module.q("Headband", "Wear the karate headband", false));
      this.j = this.addSetting(new com.larpclient.module.q("Headband Theme", "The cloth uses the theme accent", false));
      this.Li = this.addSetting(new f("Headband Color", "Cloth color", -856090));
      this.c = this.addSetting(new com.larpclient.module.q("Headband Emblem", "A sun on the forehead", true));
      this.M = this.addSetting(new f("Emblem Color", "Forehead sun color", -3005654));
      this.k = this.addSetting(V("Tail Length", "Length of the headband's tails in blocks", 0.42, 0.2, 0.6, 0.01));
      this.Lj = this.addSetting(new com.larpclient.module.q("Ninja Headband", "Wear the ninja headband", false));
      this.V = this.addSetting(new f("Ninja Cloth Color", "Cloth color", -14934490));
      this.N = this.addSetting(new f("Plate Color", "Forehead plate color", -4669754));
      this.S = this.addSetting(new com.larpclient.module.q("Flame Headband", "Wear the flame headband", false));
      this.a = this.addSetting(new f("Flame Cloth Color", "Cloth color", -15329770));
      this.i = this.addSetting(new f("Flame Color", "Outer flame color", -46574));
      this.f = this.addSetting(new f("Flame Tip Color", "Hot inner flames", -11716));
      this.O = this.addSetting(new com.larpclient.module.q("Rainbow Headband", "Wear the rainbow headband", false));
      this.LW = this.addSetting(new com.larpclient.module.q("Rainbow Shift", "The stripes slowly cycle through the colors", false));
      this.J = this.addSetting(new com.larpclient.module.q("Void Star", "Wear The Void Star", false));
      this.Lq = this.addSetting(new com.larpclient.module.q("Shakespeare", "Wear a sculpted Shakespeare bust", false));
      this.I = this.addSetting(new com.larpclient.module.q("Poisoned Horns", "Wear the toxic green horns", false));
      this.Ls = this.addSetting(new f("Poisoned Horn Color", "Horn and thorn color", u0.b.O.y));
      this.L4 = this.addSetting(new f("Poisoned Fire Color", "Outer flames and the horn tips", u0.b.O.q));
      this.P = this.addSetting(new f("Poisoned Fire Core Color", "Bright inner flames and the hottest tip points", u0.b.O.T));
      this.LQ = this.addSetting(new com.larpclient.module.q("Frozen Horns", "Wear the icy blue horns", false));
      this.n = this.addSetting(new f("Frozen Horn Color", "Horn and thorn color", u0.b.c.y));
      this.s = this.addSetting(new f("Frozen Fire Color", "Outer flames and the horn tips", u0.b.c.q));
      this.Ln = this.addSetting(new f("Frozen Fire Core Color", "Bright inner flames and the hottest tip points", u0.b.c.T));
      this.r = this.m();
      this.Q = new LinkedHashMap<>();
      this.H = new LinkedHashMap<>();
      this.l = new LinkedHashMap<>();
      this.LM = new LinkedHashMap<>();
      this.b = U ? null : new bi();
      G = this;
      this.l.put(this.u, u0.f.F);
      this.l.put(this.p, u0.f.m);
      this.l.put(this.X, u0.f.l);
      this.l.put(this.C, u0.f.S);
      this.l.put(this.L6, u0.f.i);
      this.l.put(this.J, u0.f.Y);
      this.l.put(this.Lq, u0.f.p);
      Iterator var2 = Arrays.stream(u0.f.values()).filter(var0 -> var0.I).iterator();

      for (com.larpclient.module.q var4 : this.r) {
         this.l.put(var4, (u0.f)var2.next());
         if (var1) {
            Module.Z = !Module.Z;
            break;
         }
      }

      ArrayList var8 = new ArrayList<>(List.of(this.t, this.L1, this.o, this.v, this.L5, this.I, this.LQ, this.x));
      var8.addAll(this.r);
      var8.addAll(List.of(this.u, this.p, this.X, this.C, this.L6, this.J, this.Lq, this.g, this.Lj, this.S, this.O));
      this.Lm = List.copyOf(var8);
      p[] var9 = new p[]{this.A, this.LR, this.E, this.L, this.L3, this.m};
      int var5 = var9.length;
      int var6 = 0;

      label290: {
         label289: {
            BooleanSupplier var10001;
            label288:
            while (true) {
               if (var6 < var5) {
                  p var7 = var9[var6];
                  var46 = var7;
                  if (var1) {
                     var10001 = this.L1::getValue;
                     break;
                  }

                  var7.N(this.L1::getValue);
                  var6++;
                  if (!var1) {
                     continue;
                  }
               }

               label221: {
                  for (p var31 : new p[]{this.z, this.K, this.d, this.Lx}) {
                     var31.N(this.t::getValue);
                     if (var1) {
                        break label221;
                     }

                     if (var1) {
                        break;
                     }
                  }

                  this.z.R("Cone Theme");
                  this.K.R("Cone Radius");
                  this.d.R("Cone Height");
                  this.Lx.R("Cone Offset");
                  this.Q.put(this.L5, u0.b.k);
                  this.Q.put(this.I, u0.b.O);
                  this.Q.put(this.LQ, u0.b.c);
               }

               label210: {
                  for (p var16 : this.Q.keySet()) {
                     var16.h(var2x -> {
                        boolean var3 = h;
                        if (Boolean.TRUE.equals(var2x)) {
                           for (p var5x : this.Q.keySet()) {
                              if (var5x != var16 && Boolean.TRUE.equals(var5x.getValue())) {
                                 ((com.larpclient.module.q)var5x).setValue(false);
                              }

                              if (var3) {
                                 break;
                              }
                           }
                        }
                     });
                     if (var1) {
                        break label210;
                     }

                     if (var1) {
                        break;
                     }
                  }

                  this.L5.R("Fiery Horns");
               }

               var9 = new p[]{this.Ls, this.n};

               label199: {
                  for (p var32 : var9) {
                     if (var1) {
                        break label199;
                     }

                     var32.R("Horn Color");
                     if (var1) {
                        break;
                     }
                  }

                  var9 = new p[]{this.L4, this.s};
                  var5 = var9.length;
               }

               var6 = 0;

               label188: {
                  while (var6 < var5) {
                     var47 = var9;
                     if (var1) {
                        break label188;
                     }

                     p var33 = var9[var6];
                     var33.R("Fire Color");
                     var6++;
                     if (var1) {
                        break;
                     }
                  }

                  var9 = new p[]{this.P, this.Ln};
                  var47 = var9;
               }

               var5 = var47.length;
               var6 = 0;

               label177: {
                  while (var6 < var5) {
                     p var34 = var9[var6];
                     if (var1) {
                        break label177;
                     }

                     var34.R("Fire Core Color");
                     var6++;
                     if (var1) {
                        break;
                     }
                  }

                  var9 = new p[]{this.Ls, this.L4, this.P};
                  var5 = var9.length;
               }

               var6 = 0;

               label166: {
                  while (var6 < var5) {
                     p var35 = var9[var6];
                     if (var1) {
                        break label166;
                     }

                     var35.N(this.I::getValue);
                     var6++;
                     if (var1) {
                        break;
                     }
                  }

                  var9 = new p[]{this.n, this.s, this.Ln};
                  var5 = var9.length;
               }

               var6 = 0;

               while (var6 < var5) {
                  p var36 = var9[var6];
                  var46 = var36;
                  var10001 = this.LQ::getValue;
                  if (var1) {
                     break label288;
                  }

                  var36.N(var10001);
                  var6++;
                  if (var1) {
                     break;
                  }
               }

               this.R.N(this.x::getValue);
               this.Y.N(() -> {
                  boolean var1x = h;
                  boolean var10000x = this.o.getValue();
                  if (!var1x) {
                     if (!var10000x) {
                        var10000x = this.v.getValue();
                        if (var1x) {
                           return var10000x;
                        }

                        if (!var10000x) {
                           return false;
                        }
                     }

                     var10000x = true;
                  }

                  return var10000x;
               });
               this.Lv.N(this.t::getValue);
               this.B.N(() -> {
                  boolean var1x = h;
                  boolean var10000x = this.t.getValue();
                  if (!var1x) {
                     if (!var10000x) {
                        var10000x = this.L1.getValue();
                        if (var1x) {
                           return var10000x;
                        }

                        if (!var10000x) {
                           return false;
                        }
                     }

                     var10000x = true;
                  }

                  return var10000x;
               });
               var9 = new p[]{this.Ll, this.F};
               var5 = var9.length;
               var6 = 0;

               while (var6 < var5) {
                  if (var1) {
                     p var38 = var9[var6];
                     if (var1) {
                        break label290;
                     }

                     var46 = var38;
                     var10001 = this.S::getValue;
                     break label288;
                  }

                  p var37 = var9[var6];
                  var37.N(this.L5::getValue);
                  var6++;
                  if (var1) {
                     break;
                  }
               }

               var9 = new p[]{this.q, this.W};

               label155: {
                  for (p var39 : var9) {
                     if (var1) {
                        break label155;
                     }

                     var39.N(() -> this.Z() != null);
                     if (var1) {
                        break;
                     }
                  }

                  this.T.N(() -> {
                     boolean var1x = h;
                     Object var10000x = this.L5;
                     if (!var1x) {
                        if (!this.L5.getValue()) {
                           return false;
                        }

                        var10000x = this.Ll.getValue();
                     }

                     boolean var2x = (Boolean)var10000x;
                     return var1x ? var2x : !var2x;
                  });
                  var9 = new p[]{this.LH, this.Lf};
                  var5 = var9.length;
               }

               var6 = 0;

               label144: {
                  while (var6 < var5) {
                     p var40 = var9[var6];
                     if (var1) {
                        break label144;
                     }

                     var40.N(() -> {
                        boolean var1x = h;
                        Object var10000x = this.L5;
                        if (!var1x) {
                           if (!this.L5.getValue()) {
                              return false;
                           }

                           var10000x = this.F.getValue();
                        }

                        boolean var2x = (Boolean)var10000x;
                        return var1x ? var2x : !var2x;
                     });
                     var6++;
                     if (var1) {
                        break;
                     }
                  }

                  this.y.N(() -> {
                     boolean var1x = h;
                     Boolean var10000x = this.t.getValue();
                     if (!var1x) {
                        if (!var10000x) {
                           return false;
                        }

                        var10000x = this.z.getValue();
                     }

                     boolean var2x = var10000x;
                     return var1x ? var2x : !var2x;
                  });
                  this.e.N(() -> {
                     boolean var1x = h;
                     Object var10000x = this;
                     if (!var1x) {
                        if (!this.t.getValue()) {
                           return false;
                        }

                        var10000x = this.z.getValue();
                     }

                     boolean var2x = (Boolean)var10000x;
                     return var1x ? var2x : !var2x;
                  });
                  this.H.put(this.g, ((u0.g)null).f);
                  this.H.put(this.Lj, ((u0.g)null).m);
                  this.H.put(this.S, ((u0.g)null).P);
                  this.H.put(this.O, ((u0.g)null).d);
               }

               label133: {
                  for (p var19 : this.H.keySet()) {
                     if (var1) {
                        break label133;
                     }

                     var19.h(var2x -> {
                        boolean var3 = h;
                        if (Boolean.TRUE.equals(var2x)) {
                           for (p var5x : this.H.keySet()) {
                              if (var5x != var19 && Boolean.TRUE.equals(var5x.getValue())) {
                                 ((com.larpclient.module.q)var5x).setValue(false);
                              }

                              if (var3) {
                                 break;
                              }
                           }
                        }
                     });
                     if (var1) {
                        break;
                     }
                  }

                  this.g.R("Karate Headband");
               }

               var9 = new p[]{this.j, this.c};

               for (p var41 : var9) {
                  var46 = var41;
                  if (var1) {
                     var10001 = this.S::getValue;
                     break label288;
                  }

                  var41.N(this.g::getValue);
                  if (var1) {
                     break;
                  }
               }

               this.Li.N(() -> {
                  boolean var1x = h;
                  Boolean var10000x = this.g.getValue();
                  if (!var1x) {
                     if (!var10000x) {
                        return false;
                     }

                     var10000x = this.j.getValue();
                  }

                  boolean var2x = var10000x;
                  return var1x ? var2x : !var2x;
               });
               this.M.N(() -> {
                  boolean var1x = h;
                  Object var10000x = this;
                  if (!var1x) {
                     if (!this.g.getValue()) {
                        return false;
                     }

                     var10000x = this.c.getValue();
                  }

                  boolean var2x = (Boolean)var10000x;
                  return var1x ? var2x : var2x;
               });
               this.c.R("Emblem");
               this.k.N(() -> this.l() != null);
               var9 = new p[]{this.V, this.N};
               var5 = var9.length;
               var6 = 0;

               label122: {
                  while (var6 < var5) {
                     var48 = var9;
                     if (var1) {
                        break label122;
                     }

                     p var42 = var9[var6];
                     var42.N(this.Lj::getValue);
                     var6++;
                     if (var1) {
                        break;
                     }
                  }

                  var9 = new p[]{this.a, this.i, this.f};
                  var48 = var9;
               }

               var5 = var48.length;
               var6 = 0;
               if (var6 >= var5) {
                  break label289;
               }

               p var43 = var9[var6];
               if (var1) {
                  break label290;
               }

               var46 = var43;
               var10001 = this.S::getValue;
               break;
            }

            while (true) {
               var46.N(var10001);
               if (var1 || ++var6 >= var5) {
                  break;
               }

               p var44 = var9[var6];
               if (var1) {
                  break label290;
               }

               var46 = var44;
               var10001 = this.S::getValue;
            }
         }

         this.LW.N(this.O::getValue);
         this.V.R("Cloth Color");
         this.a.R("Cloth Color");
      }

      for (String var21 : L()) {
         p var30 = this.Lm.stream().filter(var1x -> var1x.P().equals(var21)).findFirst().orElseThrow();
         z var45 = this.addSetting(V(var21 + " Size", var30.getDisplayName() + " scale", 1.0, 0.6, 1.4, 0.05));
         var45.R("Size");
         var45.N(() -> Boolean.TRUE.equals(var30.getValue()));
         this.LM.put(var30, var45);
         if (var1) {
            break;
         }
      }
   }

   private static List<String> L() {
      ArrayList var10 = null;
      ArrayList var11 = null;
      ArrayList var1 = new ArrayList<>(List.of("Crown", "Halo"));
      boolean var10000 = h;
      u0.b[] var2 = u0.b.values();
      int var3 = var2.length;
      int var4 = 0;
      boolean var0 = var10000;

      String var10001;
      while (true) {
         if (var4 < var3) {
            u0.b var5 = var2[var4];
            var10 = var1;
            var10001 = var5.K;
            if (var0) {
               break;
            }

            var1.add(var5.K);
            var4++;
            if (!var0) {
               continue;
            }
         }

         var10 = var1;
         var10001 = "Dominus";
         break;
      }

      var10.add(var10001);
      u0.f[] var6 = u0.f.values();
      var3 = var6.length;
      var4 = 0;

      while (true) {
         if (var4 < var3) {
            u0.f var9 = var6[var4];
            var11 = var1;
            if (var0) {
               break;
            }

            var1.add(var9.Z);
            var4++;
            if (!var0) {
               continue;
            }
         }

         var11 = var1;
         break;
      }

      return var11;
   }

   private z J(p<?> var1) {
      boolean var10000 = h;
      z var3 = this.LM.get(var1);
      boolean var2 = var10000;
      z var4 = var3;
      if (!var2) {
         if (var3 == null) {
            throw new IllegalArgumentException("Hat has no size: " + var1.P());
         }

         var4 = var3;
      }

      return var4;
   }

   @Override
   public String getDisplayName() {
      return "Hats";
   }

   @Override
   public List<String> getSearchAliases() {
      return List.of("China Hat");
   }

   public static void T(JsonObject var0) {
      boolean var10000 = h;
      M(var0);
      JsonElement var2 = var0.remove("Mode");
      boolean var1 = var10000;
      JsonElement var7 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var7 = var2;
      }

      if (!var1) {
         if (!var7.isJsonPrimitive()) {
            return;
         }

         var7 = var2;
      }

      if (var7.getAsJsonPrimitive().isString()) {
         List<String> var3 = List.of("Cone", "Kippah", "Crown", "Halo", "Horns", "Dominus");
         String var4 = var2.getAsString();
         List<String> var8 = var3;
         if (!var1) {
            if (!var3.contains(var4)) {
               return;
            }

            var8 = var3;
         }

         if (!var1) {
            if (var8.stream().anyMatch(var0::has)) {
               return;
            }

            var8 = var3;
         }

         for (String var6 : var8) {
            var0.addProperty(var6, var6.equals(var4));
            if (var1) {
               break;
            }
         }
      }
   }

   private static void M(JsonObject var0) {
      String var8 = null;
      boolean var10000 = h;
      JsonElement var2 = var0.remove("Accessory Size");
      boolean var1 = var10000;
      JsonElement var6 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var6 = var2;
      }

      if (!var1) {
         if (!var6.isJsonPrimitive()) {
            return;
         }

         var6 = var2;
      }

      if (var6.getAsJsonPrimitive().isNumber()) {
         List<String> var3 = L().stream().map(var0x -> var0x + " Size").toList();
         List<String> var7 = var3;
         if (!var1) {
            if (var3.stream().anyMatch(var0::has)) {
               return;
            }

            var7 = var3;
         }

         Iterator var4 = var7.iterator();

         while (true) {
            if (var4.hasNext()) {
               var8 = (String)var4.next();
               if (var1) {
                  break;
               }

               String var5 = var8;
               var0.add(var5, var2.deepCopy());
               if (!var1) {
                  continue;
               }
            }

            var8 = "ChinaHat";
            break;
         }

         gw.C(var8, "Saved shared Accessory Size {} copied to each hat's own Size", var2);
      }
   }

   public static void t(JsonObject var0) {
      ArrayList<String> var17 = null;
      ArrayList<String> var2 = new ArrayList<>(List.of("Cone", "Kippah", "Crown", "Halo", "Horns", "Dominus"));
      boolean var10000 = h;
      u0.f[] var3 = u0.f.values();
      boolean var1 = var10000;

      for (u0.f var6 : var3) {
         var2.add(var6.Z);
         if (var1) {
            break;
         }
      }

      for (u0.g var15 : ((u0.g)null).values()) {
         var2.add(var15.j);
         if (var1) {
            break;
         }
      }

      u0.b[] var8 = u0.b.values();
      int var11 = var8.length;
      int var14 = 0;

      while (true) {
         if (var14 < var11) {
            u0.b var16 = var8[var14];
            if (!var1) {
               var17 = var2;
               if (var1) {
                  break;
               }

               if (!var2.contains(var16.K)) {
                  var2.add(var16.K);
               }

               var14++;
            }

            if (!var1) {
               continue;
            }
         }

         var17 = var2;
         break;
      }

      if (!var1) {
         if (var17.stream().noneMatch(var0::has)) {
            return;
         }

         var17 = var2;
      }

      for (String var12 : var17) {
         label44: {
            JsonObject var18 = var0;
            if (!var1) {
               if (var0.has(var12)) {
                  break label44;
               }

               var18 = var0;
            }

            var18.addProperty(var12, false);
         }

         if (var1) {
            break;
         }
      }
   }

   private static z V(String var0, String var1, double var2, double var4, double var6, double var8) {
      return new z(var0, var1, var2, var4, var6, var8) {
         private static  String d;

         @Override
         public String getValueAsString() {
            return String.format(Locale.ROOT, d, this.getValue());
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }
      };
   }

   private List<com.larpclient.module.q> m() {
      boolean var10000 = h;
      ArrayList var2 = new ArrayList();
      u0.f[] var3 = u0.f.values();
      int var4 = var3.length;
      int var5 = 0;
      boolean var1 = var10000;

      while (var5 < var4) {
         u0.f var6 = var3[var5];
         if (!var1) {
            if (var6.I) {
               var2.add(this.addSetting(new com.larpclient.module.q(var6.Z, "Wear Roblox's " + var6.Z, false)));
            }

            var5++;
         }

         if (var1) {
            break;
         }
      }

      return List.copyOf(var2);
   }

   private boolean P() {
      boolean var10000 = h;
      Iterator var2 = this.l.keySet().iterator();
      boolean var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            p var3 = (p)var2.next();
            var10000 = Boolean.TRUE.equals(var3.getValue());
            if (var1) {
               break;
            }

            if (var1) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            if (!var1) {
               continue;
            }
         }

         var10000 = false;
         break;
      }

      return var10000;
   }

   private List<u0.w> c() {
      boolean var1 = h;
      Object var10000 = this;
      if (!var1) {
         if (this.o.getValue()) {
            return this.v.getValue() ? List.of(u0.w.l, u0.w.G) : List.of(u0.w.l);
         }

         var10000 = this.v.getValue();
      }

      return (Boolean)var10000 ? List.of(u0.w.G) : List.of();
   }

   private wm.a t(p<?> var1) {

      p<?> var10000 = null;
      int var5;
      label44: {
         label47: {
            label48: {
               boolean var2 = h;
               var10000 = var1;
               wm var10001 = this;
               if (!var2) {
                  if (var1 == this.I) {
                     return new wm.a(this.Ls.getValue(), this.L4.getValue(), this.P.getValue(), this.q.getValue(), this.W.getValue(), u0.b.O);
                  }

                  var10000 = var1;
                  if (var2) {
                     break label48;
                  }

                  var10001 = this;
               }

               if (var10000 == var10001.LQ) {
                  return new wm.a(this.n.getValue(), this.s.getValue(), this.Ln.getValue(), this.q.getValue(), this.W.getValue(), u0.b.c);
               }

               var4 = this.F;
               if (var2) {
                  break label47;
               }

               var10000 = this.F.getValue();
            }

            if ((Boolean)var10000) {
               var5 = mk.W;
               break label44;
            }

            var4 = this.LH.getValue();
         }

         var5 = (Integer)var4;
      }

      int var3 = var5;
      return new wm.a(
         this.Ll.getValue() ? mk.x : this.T.getValue(), var3, this.F.getValue() ? u0.B(mk.W) : this.Lf.getValue(), this.q.getValue(), this.W.getValue(), u0.b.k
      );
   }

   private p<?> Z() {
      boolean var10000 = h;
      Iterator var2 = this.Q.keySet().iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         p var3 = (p)var2.next();
         if (Boolean.TRUE.equals(var3.getValue())) {
            return var3;
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   private p<?> l() {
      boolean var10000 = h;
      Iterator var2 = this.H.keySet().iterator();
      boolean var1 = var10000;

      while (var2.hasNext()) {
         p var3 = (p)var2.next();
         if (Boolean.TRUE.equals(var3.getValue())) {
            return var3;
         }

         if (var1) {
            break;
         }
      }

      return null;
   }

   private u0.j p(p<?> var1) {
      u0.g var3 = this.H.get(var1);
      boolean var10000 = h;
      double var4 = this.k.getValue();
      boolean var2 = var10000;
      u0.g var6 = var3;
      if (!var2) {
         if (var3 == ((u0.g)null).m) {
            return new u0.j(var3, this.V.getValue(), this.N.getValue(), 0, false, false, var4);
         }

         var6 = var3;
      }

      if (!var2) {
         if (var6 == ((u0.g)null).P) {
            return new u0.j(var3, this.a.getValue(), this.i.getValue(), this.f.getValue(), false, false, var4);
         }

         var6 = var3;
      }

      return var6 == ((u0.g)null).d
         ? new u0.j(var3, -1, 0, 0, false, this.LW.getValue(), var4)
         : new u0.j(((u0.g)null).f, this.j.getValue() ? mk.W : this.Li.getValue(), this.M.getValue(), 0, this.c.getValue(), false, var4);
   }

   public List<p<?>> A() {
      return this.Lm;
   }

   public p<?> g() {
      return this.w;
   }

   public static wm d() {
      return G;
   }

   @Override
   public void onEnable() {
      gw.C(
         "ChinaHat",
         "Cosmetic enabled; hats={}, sizes={}, cached geometry, depth tested; Kippah, Crown, Halo, horns, Dominus and headbands follow vanilla head pose",
         this.A().stream().filter(var0 -> Boolean.TRUE.equals(var0.getValue())).map(p::P).toList(),
         this.LM
            .entrySet()
            .stream()
            .filter(var0 -> Boolean.TRUE.equals(var0.getKey().getValue()))
            .map(var0 -> var0.getKey().P() + "=" + var0.getValue().getValueAsString())
            .toList()
      );
   }

   public List<wm.n> H() {
      boolean var1 = h;
      Object var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return List.of();
         }

         if (var1) {
            return this.s();
         }

         var10000 = this.w.getValue();
      }

      return !(Boolean)var10000 ? List.of() : this.s();
   }

   public List<wm.n> s() {
      ArrayList var2 = new ArrayList(6);
      ArrayList var3 = new ArrayList<>(this.Q.keySet());
      boolean var10000 = h;
      var3.add(this.x);
      var3.addAll(this.l.keySet());
      var3.addAll(this.H.keySet());
      boolean var1 = var10000;
      var3.addAll(List.of(this.o, this.v, this.L1, this.t));

      for (p var5 : var3) {
         if (!var1 && Boolean.TRUE.equals(var5.getValue())) {
            var2.add(this.e(var5));
         }

         if (var1) {
            break;
         }
      }

      return var2;
   }

   public wm.n e(p<?> var1) {
      boolean var10000 = h;
      u0 var3 = this.U();
      boolean var2 = var10000;
      Object var12 = this;
      if (!var2) {
         if (!this.Q.containsKey(var1)) {
            var12 = var1;
            if (!var2) {
               if (var1 == this.x) {
                  double var9 = this.J(var1).getValue();
                  return new wm.n(false, var9, var3 == null ? 0.0 : var3.hoodRise(var9), 0.0, this.R.getValue() | 0xFF000000, 0, false, null, null, true);
               }

               var12 = this.l.get(var1);
            }

            u0.f var8 = (u0.f)var12;
            var12 = var8;
            if (!var2) {
               if (var8 == null) {
                  if (this.H.containsKey(var1)) {
                     return new wm.n(false, var3 == null ? 0.0 : var3.bandReach(), 0.0, 0.0, -1, 0, false, null, null, false, null, this.p(var1));
                  }

                  p var15 = var1;
                  wm var10001 = this;
                  if (!var2) {
                     label97:
                     if (var1 != this.o) {
                        Object var16 = var1;
                        var10001 = this;
                        if (!var2) {
                           if (var1 == this.v) {
                              break label97;
                           }

                           var16 = var1;
                           var10001 = this;
                        }

                        label117: {
                           if (!var2) {
                              if (var16 == var10001.L1) {
                                 return new wm.n(
                                    true,
                                    this.E.getValue(),
                                    this.L.getValue(),
                                    this.L3.getValue(),
                                    gb.n(this.A.getValue(), this.m.getValue()),
                                    gb.n(this.LR.getValue(), this.m.getValue()),
                                    this.B.getValue()
                                 );
                              }

                              var16 = var1;
                              if (var2) {
                                 break label117;
                              }

                              var10001 = this;
                           }

                           if (var16 != var10001.t) {
                              throw new IllegalArgumentException("Not a hat toggle: " + var1.P());
                           }

                           var16 = this.Lv.getValue();
                        }

                        double var10 = (Double)var16;
                        return new wm.n(
                           false,
                           this.K.getValue(),
                           this.d.getValue(),
                           this.Lx.getValue(),
                           gb.n(this.z.getValue() ? mk.W : this.y.getValue(), var10),
                           gb.n(this.z.getValue() ? mk.x : this.e.getValue(), var10),
                           this.B.getValue()
                        );
                     }

                     var15 = var1;
                     var10001 = this;
                  }

                  u0.w var11 = var15 == var10001.o ? u0.w.l : u0.w.G;
                  double var6 = this.J(var1).getValue();
                  return new wm.n(false, var6, var3 == null ? 0.0 : var3.accessoryRise(var11, var6), 0.0, gb.n(16777215, this.Y.getValue()), 0, false, var11);
               }

               var12 = this.J(var1).getValue();
            }

            double var5 = (Double)var12;
            return new wm.n(false, var5, var3 == null ? 0.0 : var3.modelRise(var8, var5), 0.0, -1, 0, false, null, null, false, var8);
         }

         var12 = this.J(var1).getValue();
      }

      double var4 = (Double)var12;
      return new wm.n(false, var4, var3 == null ? 0.0 : var3.hornsRise(var4, this.q.getValue(), this.W.getValue()), 0.0, -1, 0, false, null, this.t(var1));
   }

   public List<p<?>> Y(p<?> var1) {
      boolean var2 = h;
      p var10000 = var1;
      if (!var2) {
         if (var1 == this.t) {
            return List.of(this.z, this.y, this.e, this.K, this.d, this.Lx, this.Lv, this.B);
         }

         var10000 = var1;
      }

      wm var10001 = this;
      if (!var2) {
         if (var10000 == this.L1) {
            return List.of(this.A, this.LR, this.E, this.L, this.L3, this.m, this.B);
         }

         var10000 = var1;
         var10001 = this;
      }

      if (!var2) {
         if (var10000 == var10001.o) {
            return List.of(this.J(var1), this.Y);
         }

         var10000 = var1;
         var10001 = this;
      }

      if (!var2) {
         if (var10000 == var10001.v) {
            return List.of(this.J(var1), this.Y);
         }

         var10000 = var1;
         var10001 = this;
      }

      if (!var2) {
         if (var10000 == var10001.L5) {
            return List.of(this.J(var1), this.Ll, this.T, this.F, this.LH, this.Lf, this.q, this.W);
         }

         var10000 = var1;
         var10001 = this;
      }

      if (!var2) {
         if (var10000 == var10001.I) {
            return List.of(this.J(var1), this.Ls, this.L4, this.P, this.q, this.W);
         }

         var10000 = var1;
         var10001 = this;
      }

      if (!var2) {
         if (var10000 == var10001.LQ) {
            return List.of(this.J(var1), this.n, this.s, this.Ln, this.q, this.W);
         }

         var10000 = var1;
         var10001 = this;
      }

      if (var10000 == var10001.x) {
         return List.of(this.J(var1), this.R);
      }

      wm var3 = this;
      if (!var2) {
         if (!this.l.containsKey(var1)) {
            var10000 = var1;
            var10001 = this;
            if (!var2) {
               if (var1 == this.g) {
                  return List.of(this.j, this.Li, this.c, this.M, this.k);
               }

               var10000 = var1;
               var10001 = this;
            }

            if (!var2) {
               if (var10000 == var10001.Lj) {
                  return List.of(this.V, this.N, this.k);
               }

               var10000 = var1;
               var10001 = this;
            }

            if (!var2) {
               if (var10000 == var10001.S) {
                  return List.of(this.a, this.i, this.f, this.k);
               }

               var10000 = var1;
               var10001 = this;
            }

            if (var10000 == var10001.O) {
               return List.of(this.LW, this.k);
            }

            throw new IllegalArgumentException("Not a hat toggle: " + var1.P());
         }

         var3 = this;
      }

      return List.of(var3.J(var1));
   }

   public List<p<?>> u() {
      return List.of(this.w, this.LJ);
   }

   public List<p<?>> d$Listp() {
      return List.of(
         this.z,
         this.y,
         this.e,
         this.A,
         this.LR,
         this.m,
         this.Ll,
         this.T,
         this.F,
         this.LH,
         this.Lf,
         this.Ls,
         this.L4,
         this.P,
         this.n,
         this.s,
         this.Ln,
         this.R,
         this.j,
         this.Li,
         this.c,
         this.M,
         this.V,
         this.N,
         this.a,
         this.i,
         this.f,
         this.LW,
         this.Lv,
         this.Y,
         this.B,
         this.q,
         this.W
      );
   }

   public List<p<?>> Z$Listp() {
      ArrayList var1 = new ArrayList<>(List.of(this.K, this.d, this.Lx, this.E, this.L, this.L3));
      var1.addAll(this.LM.values());
      var1.add(this.k);
      return List.copyOf(var1);
   }

   @Override
   public void onDisable() {
      boolean var10000 = h;
      u0 var2 = this.U();
      boolean var1 = var10000;
      u0 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   public boolean u(int var1) {
      boolean var2 = h;
      wm var10000 = this;
      if (!var2) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      u0 var3 = var10000.U();
      u0 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return false;
         }

         var4 = var3;
      }

      boolean var5 = var4.hooded(var1);
      return var2 ? var5 : var5;
   }

   public void B(float var1) {
      boolean var2 = h;
      wm var10000 = this;
      if (!var2) {
         if (!this.isInGame()) {
            u0 var4 = this.U();
            u0 var7 = var4;
            if (!var2) {
               if (var4 == null) {
                  return;
               }

               var7 = var4;
            }

            var7.prepare(null, var1);
            return;
         }

         var10000 = this;
      }

      label41: {
         if (!var2) {
            if (var10000.isOperational()) {
               var5 = this.m();
               break label41;
            }

            var10000 = this;
         }

         var5 = var10000.U();
      }

      u0 var3 = var5;
      u0 var6 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var6 = var3;
      }

      var6.prepare(this.k(), var1);
   }

   private u0.v k() {
      ArrayList var1 = new ArrayList(this.l.size());
      this.l.forEach((var1x, var2x) -> {
         boolean var3x = h;
         if (!var3x && Boolean.TRUE.equals(var1x.getValue())) {
            var1.add(var2x);
         }
      });
      p var2 = this.l();
      p var3 = this.Z();
      double var4 = this.m.getValue();
      HashMap var6 = new HashMap();
      this.LM.forEach((var1x, var2x) -> {
         boolean var3x = h;
         if (!var3x && Boolean.TRUE.equals(var1x.getValue())) {
            var6.put(var1x.P(), var2x.getValue());
         }
      });
      return new u0.v(
         this.isOperational(),
         this.isEnabled(),
         this.w.getValue(),
         this.LJ.getValue(),
         this.t.getValue(),
         this.z.getValue() ? mk.W : this.y.getValue(),
         this.z.getValue() ? mk.x : this.e.getValue(),
         this.K.getValue(),
         this.d.getValue(),
         this.Lx.getValue(),
         this.Lv.getValue(),
         this.B.getValue(),
         this.L1.getValue(),
         gb.n(this.A.getValue(), var4),
         gb.n(this.LR.getValue(), var4),
         this.E.getValue(),
         this.L.getValue(),
         this.L3.getValue(),
         this.c(),
         var6,
         gb.n(16777215, this.Y.getValue()),
         var3 == null ? null : this.t(var3),
         this.x.getValue(),
         this.R.getValue() | 0xFF000000,
         List.copyOf(var1),
         var2 == null ? null : this.p(var2)
      );
   }

   public void x(sd var1, float var2) {
      boolean var10000 = h;
      u0 var4 = this.U();
      boolean var3 = var10000;
      u0 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, mc.level);
   }

   public boolean D() {
      boolean var1 = h;
      wm var10000 = this;
      if (!var1) {
         if (!this.isOperational()) {
            return false;
         }

         var10000 = this;
      }

      u0 var2 = var10000.U();
      u0 var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing(mc.level);
      return var1 ? var4 : var4;
   }

   public void y(sd var1, g6 var2) {
      boolean var3 = h;
      wm var10000 = this;
      if (!var3) {
         if (!this.D()) {
            return;
         }

         var10000 = this;
      }

      u0 var4 = var10000.U();
      if (!var3) {
         if (var4 != null) {
            var4.renderGlow(var1);
         }

         var2.e();
      }
   }

   public List<wm.n> N() {
      boolean var1 = h;
      wm var10000 = this;
      if (!var1) {
         if (this.q() == null) {
            return List.of();
         }

         var10000 = this;
      }

      return var10000.H();
   }

   public u0.c w(u0.c var1, int var2) {
      boolean var10000 = h;
      u0 var4 = this.q();
      boolean var3 = var10000;
      u0 var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return null;
         }

         var5 = var4;
      }

      return var5.menuWearer(var1, var2);
   }

   public void e(p0 var1, Matrix4f var2, Matrix4f var3, List<wm.n> var4, double var5, u0.c var7) {
      u0 var8 = this.q();
      if (var8 != null && var7 != null) {
         var8.drawMenu(var1, var2, var3, var4, var5, var7);
      }
   }

   public double M(double var1, double var3, double var5) {
      boolean var10000 = h;
      u0 var8 = this.q();
      boolean var7 = var10000;
      u0 var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return 0.0;
         }

         var9 = var8;
      }

      return var9.hornsRise(var1, var3, var5);
   }

   public double O(wm.n var1) {
      boolean var10000 = h;
      u0 var3 = this.q();
      boolean var2 = var10000;
      u0 var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return var1.radius();
         }

         var4 = var3;
      }

      return var4.menuHalfWidth(var1);
   }

   private u0 q() {
      boolean var1 = h;
      wm var10000 = this;
      if (!var1) {
         if (this.isOperational()) {
            return this.m$u0();
         }

         var10000 = this;
      }

      return var10000.U();
   }

   private u0 m$u0() {
      boolean var1 = h;
      u0 var2;
      if (U) {
         var2 = D;
         if (!var1) {
            if (D == null) {
               return null;
            }

            var2 = D.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   private u0 U() {
      boolean var1 = h;
      u0 var2;
      if (U) {
         var2 = LF;
         if (!var1) {
            if (LF == null) {
               return null;
            }

            var2 = LF.get();
         }

         var2 = var2;
      } else {
         var2 = this.b;
      }

      return var2;
   }

   public static void U(Supplier<u0> var0, Supplier<u0> var1) {
      if (!U) {
         throw new IllegalStateException("The streamed China Hat host requires its bootstrap marker");
      }

      D = Objects.requireNonNull(var0);
      LF = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   public record a(int horn, int fire, int core, double size, double heat, u0.b style) {
      public a(int horn, int fire, int core, double size, double heat, u0.b style) {
         Objects.requireNonNull(style);
         this.horn = horn;
         this.fire = fire;
         this.core = core;
         this.size = size;
         this.heat = heat;
         this.style = style;
      }

      public a(int var1, int var2, int var3, double var4, double var6) {
         this(var1, var2, var3, var4, var6, u0.b.k);
      }
   }

   public record n(
      boolean kippah,
      double radius,
      double height,
      double offset,
      int top,
      int rim,
      boolean outline,
      u0.w accessory,
      wm.a horns,
      boolean dominus,
      u0.f model,
      u0.j headband
   ) {
      private static  String[] a;
      private static  String[] b;

      public n(boolean var1, double var2, double var4, double var6, int var8, int var9, boolean var10, u0.w var11, wm.a var12, boolean var13, u0.f var14) {
         this(var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, var14, null);
      }

      public n(boolean var1, double var2, double var4, double var6, int var8, int var9, boolean var10, u0.w var11, wm.a var12, boolean var13) {
         this(var1, var2, var4, var6, var8, var9, var10, var11, var12, var13, null);
      }

      public n(boolean var1, double var2, double var4, double var6, int var8, int var9, boolean var10) {
         this(var1, var2, var4, var6, var8, var9, var10, null, null, false);
      }

      public n(boolean var1, double var2, double var4, double var6, int var8, int var9, boolean var10, u0.w var11) {
         this(var1, var2, var4, var6, var8, var9, var10, var11, null, false);
      }

      public n(boolean var1, double var2, double var4, double var6, int var8, int var9, boolean var10, u0.w var11, wm.a var12) {
         this(var1, var2, var4, var6, var8, var9, var10, var11, var12, false);
      }

      public double rise() {
         return this.offset + this.height;
      }

      public boolean hidesHead() {
         boolean var1 = wm.h;
         boolean var10000 = this.dominus;
         if (!var1) {
            if (!this.dominus) {
               wm.n var2 = this;
               if (!var1) {
                  if (this.model == null) {
                     return false;
                  }

                  var2 = this;
               }

               if (var1) {
                  return var2.model.I;
               }

               if (!var2.model.I) {
                  return false;
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      public String label() {
         boolean var1 = wm.h;
         wm.n var10000 = this;
         if (!var1) {
            if (this.headband != null) {
               return this.headband.design().j;
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.model != null) {
               return this.model.Z;
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.dominus) {
               return "Dominus";
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.horns != null) {
               return this.horns.style().K;
            }

            var10000 = this;
         }

         if (!var1) {
            if (var10000.accessory != null) {
               return this.accessory.S;
            }

            var10000 = this;
         }

         return var10000.kippah ? "Kippah" : "Cone";
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
