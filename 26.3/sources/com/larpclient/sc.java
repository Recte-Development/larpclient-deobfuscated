package com.larpclient;

import com.larpclient.loader.f2;
import com.larpclient.loader.features.q8._w;
import com.larpclient.module.Category;
import com.larpclient.module.Module;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.state.level.CameraRenderState;

public final class sc extends Module {
   private static  boolean j;
   private static Supplier<f2> r;
   private static Supplier<f2> o;
   private static sc m;
   private final com.larpclient.module.i a = this.addSetting(
      new com.larpclient.module.i(
         "Pet", "Companion style", "Tung Tung Tung Sahur", "Dragon", "Jellyfish", "Rune Orb", "Ghost", "Tung Tung Tung Sahur"
      )
   );
   private final com.larpclient.module.q X = this.addSetting(new com.larpclient.module.q("Realism", "Detailed anatomy, natural finishes and reactive gaze", false));
   private final com.larpclient.module.i z = this.addSetting(
      new com.larpclient.module.i(
         "Realistic Pet",
         "Detailed companion style",
         "Tung Tung Tung Sahur",
         "Dragon",
         "Jellyfish",
         "Rune Orb",
         "Bee",
         "Ghost",
         "Tung Tung Tung Sahur"
      )
   );
   private final com.larpclient.module.z g;
   private final com.larpclient.module.z e;
   private final com.larpclient.module.i L;
   private final com.larpclient.module.q c;
   private final com.larpclient.module.q h;
   private final com.larpclient.module.q B;
   private final com.larpclient.module.i F;
   private final com.larpclient.module.f s;
   private final Map<String, sc.u> k;
   private final ArrayDeque<sc.l> Q;
   private sc.l K;
   private long O;
   private final f2 v;
   private static  String[] b;
   private static  String[] d;

   public sc() {
      super("Pets", "A little pet that follows you around and talks in speech bubbles. Only you can see it", Category.RENDER, -1);
      int var10000 = mu.a.w;
      this.g = this.addSetting(new com.larpclient.module.z("Realistic Size", "Detailed companion size", 1.0, 0.5, 2.5, 0.05));
      this.e = this.addSetting(new com.larpclient.module.z("Size", "Pet size", 1.3, 0.5, 2.5, 0.05));
      this.L = this.addSetting(
         new com.larpclient.module.i("Position", "Where the companion follows", "Shoulder", "Shoulder", "Orbit", "Behind")
      );
      this.c = this.addSetting(new com.larpclient.module.q("Sparkle trail", "Sparks follow the companion", true));
      this.h = this.addSetting(new com.larpclient.module.q("In first person", "Show the companion in first person", true));
      this.B = this.addSetting(new com.larpclient.module.q("Speech bubbles", "Show notifications above an on-screen companion", true));
      int var1 = var10000;
      this.F = this.addSetting(
         new com.larpclient.module.i("Color mode", "Realistic companion palette", "Natural", "Natural", "Theme", "Custom")
      );
      this.s = this.addSetting(new com.larpclient.module.f("Custom color", "Realistic companion glow", -1459895));
      this.k = new LinkedHashMap<>();
      this.Q = new ArrayDeque<>();
      this.v = j ? null : new _w();
      m = this;
      this.a.N(() -> {
         int var1x = mu.a.w;
         boolean var10000x = this.X.getValue();
         if (var1x == 0) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.e.N(() -> {
         int var1x = mu.a.w;
         boolean var10000x = this.X.getValue();
         if (var1x == 0) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      this.z.N(() -> this.X.getValue());
      this.g.N(() -> this.X.getValue());
      this.k.put("Dragon", new sc.u("Dragon", 50, "Scales", "Obsidian", "Gold"));
      this.k.put("Jellyfish", new sc.u("Jellyfish", 70, "Glass", "Energy", "Crystal"));
      this.k.put("Rune Orb", new sc.u("Rune Orb", 70, "Glass", "Crystal", "Obsidian"));
      this.k.put("Ghost", new sc.u("Ghost", 50, "Wisp", "Silk", "Glass"));
      this.B.h(var1x -> {
         if (!var1x) {
            this.C$V();
            this.Q.clear();
            this.K = null;
         }
      });
      this.F.N(() -> {
         int var1x = mu.a.w;
         Object var10000x = this.X.getValue();
         if (var1x == 0) {
            if (!(Boolean)var10000x) {
               return false;
            }

            var10000x = this.z.getValue();
         }

         boolean var2 = h((String)var10000x);
         return var1x != 0 ? var2 : !var2;
      });
      this.s.N(() -> {
         int var1x = mu.a.w;
         com.larpclient.module.i var10000x = this.F;
         if (var1x == 0) {
            if (!this.F.r()) {
               return false;
            }

            var10000x = this.F;
         }

         boolean var2 = var10000x.b("Custom");
         return var1x != 0 ? var2 : var2;
      });
      if (var1 != 0) {
         Module.Z = !Module.Z;
      }
   }

   public static sc K() {
      return m;
   }

   public List<com.larpclient.module.p<?>> q() {
      return List.of(this.X, this.a, this.z, this.e, this.g);
   }

   public List<com.larpclient.module.p<?>> C() {
      return List.of(this.L, this.h, this.c, this.B);
   }

   public List<com.larpclient.module.p<?>> N() {
      java.util.List var5 = null;
      int var10000 = mu.a.w;
      ArrayList var2 = new ArrayList<>(List.of(this.F, this.s));
      int var1 = var10000;
      Iterator var3 = this.k.values().iterator();

      while (true) {
         if (var3.hasNext()) {
            sc.u var4 = (sc.u)var3.next();
            var5 = var2;
            if (var1 != 0) {
               break;
            }

            var2.addAll(List.of(var4.u, var4.X, var4.g));
            if (var1 == 0) {
               continue;
            }
         }

         var5 = List.copyOf(var2);
         break;
      }

      return var5;
   }

   public List<com.larpclient.module.p<?>> y() {
      java.util.List var5 = null;
      int var10000 = mu.a.w;
      ArrayList var2 = new ArrayList();
      int var1 = var10000;
      Iterator var3 = this.k.values().iterator();

      while (true) {
         if (var3.hasNext()) {
            sc.u var4 = (sc.u)var3.next();
            var5 = var2;
            if (var1 != 0) {
               break;
            }

            var2.addAll(List.of(var4.Z, var4.o));
            if (var1 == 0) {
               continue;
            }
         }

         var5 = List.copyOf(var2);
         break;
      }

      return var5;
   }

   @Override
   public void onEnable() {
      this.c();
      gw.a(b(-21941, 5704), "Local companion activated: {}", this.a.getValue());
   }

   @Override
   public void onDisable() {
      this.c();
   }

   public void c() {
      this.C$V();
      this.Q.clear();
      int var10000 = mu.a.w;
      this.K = null;
      int var1 = var10000;
      f2 var2 = this.i();
      f2 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   private void C$V() {
      int var1;
      List var5;
      label25: {
         int var10000 = mu.a.w;
         sc.l var2 = this.K;
         long var3 = this.O;
         var5 = List.copyOf(this.Q);
         var1 = var10000;
         this.K = null;
         this.Q.clear();
         sc.l var9 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               break label25;
            }

            var9 = var2;
         }

         long var6 = var9.duration - (System.nanoTime() - var3) / 1000000L;
         if (var6 > 0L) {
            com.larpclient.bb.U(var2.title, var2.text, var2.type, var6);
         }
      }

      for (sc.l var7 : var5) {
         com.larpclient.bb.U(var7.title, var7.text, var7.type, var7.duration);
         if (var1 != 0) {
            break;
         }
      }
   }

   public void R() {
      int var1 = mu.a.w;
      sc var10000 = this;
      if (var1 == 0) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      f2 var2 = var10000.i();
      f2 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.react(1.5, true);
   }

   public void Z(float var1, CameraRenderState var2) {
      int var3;
      sc var6;
      label48: {
         var3 = mu.a.w;
         var6 = this;
         if (var3 == 0) {
            if (this.isRuntimeActive()) {
               var6 = this;
               if (var3 != 0) {
                  break label48;
               }

               if (this.isInGame()) {
                  var6 = this;
                  break label48;
               }
            }

            var6 = this;
         }

         f2 var4 = var6.i();
         f2 var7 = var4;
         if (var3 == 0) {
            if (var4 == null) {
               return;
            }

            var7 = var4;
         }

         var7.prepare(null, var1, var2);
         return;
      }

      f2 var5 = var6.X();
      f2 var8 = var5;
      if (var3 == 0) {
         if (var5 == null) {
            return;
         }

         var8 = var5;
      }

      if (var8.prepare(this.Z(), var1, var2)) {
         this.C$V();
         this.Q.clear();
         this.K = null;
      }
   }

   private f2.y Z() {

      int var10000 = mu.a.w;
      byte var2 = this.X.getValue();
      int var1 = var10000;
      String var3 = var2 != 0 ? this.z.getValue() : this.a.getValue();
      byte var4 = (byte)(h(var3) ? 1 : 0);
      sc.u var9 = this.k.getOrDefault(var3, this.k.get("Dragon"));
      var10000 = var4;
      if (var1 == 0) {
         if (var4 != 0) {
            byte var5 = -1;
            int var6 = mk.W;
            double var7 = this.c.getValue() ? 0.5 : 0.0;
            if (var1 == 0) {
               return new f2.y(
                  var3,
                  (boolean)(var2 != 0),
                  (boolean)(var4 != 0),
                  g(var3, var2 != 0 ? this.g.getValue() : this.e.getValue()),
                  this.L.getValue(),
                  this.c.getValue(),
                  this.h.getValue(),
                  var9.u.getValue(),
                  var5,
                  var6,
                  var7
               );
            }
         }

         var10000 = var2;
      }

      if (var1 == 0) {
         if (var10000 != 0) {
            String var11 = var3;
            byte var12 = -1;
            var10000 = var11.hashCode();
            label113:
            if (var1 == 0) {
               switch (var10000) {
                  case 2055055923:
                     var10000 = (var11.equals("Dragon") ? 1 : 0);
                     if (var1 != 0) {
                        break label113;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var12 = 0;
                     if (var1 == 0) {
                        break;
                     }
                  case 68778607:
                     var10000 = (var11.equals("Ghost") ? 1 : 0);
                     if (var1 != 0) {
                        break label113;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var12 = 1;
                     if (var1 == 0) {
                        break;
                     }
                  case -404472042:
                     var10000 = (var11.equals("Jellyfish") ? 1 : 0);
                     if (var1 != 0) {
                        break label113;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var12 = 2;
                     if (var1 == 0) {
                        break;
                     }
                  case 883790073:
                     var10000 = (var11.equals("Rune Orb") ? 1 : 0);
                     if (var1 != 0) {
                        break label113;
                     }

                     if (var10000 != 0) {
                        var12 = 3;
                     }
               }

               var10000 = var12;
            }

            if (var1 == 0) {
               switch (var10000) {
                  case 0:
                     var10000 = -10976403;
                     break;
                  case 1:
                     var10000 = -1840922;
                     break;
                  case 2:
                     var10000 = -7288099;
                     break;
                  case 3:
                     var10000 = -4025601;
                     break;
                  default:
                     var10000 = -2116013;
               }
            }

            int var10;
            int var18;
            var10 = var10000;
            var18 = var10;
            var11 = this.F.getValue();
            var10000 = -1;
            label88:
            if (var1 == 0) {
               var12 = -1;
               switch (var11.hashCode()) {
                  case 80774569:
                     var10000 = (var11.equals("Theme") ? 1 : 0);
                     if (var1 != 0) {
                        break label88;
                     }

                     if (var10000 == 0) {
                        break;
                     }

                     var12 = 0;
                     if (var1 == 0) {
                        break;
                     }
                  case 2029746065:
                     var10000 = (var11.equals("Custom") ? 1 : 0);
                     if (var1 != 0) {
                        break label88;
                     }

                     if (var10000 != 0) {
                        var12 = 1;
                     }
               }

               var10000 = var12;
            }

            if (var1 == 0) {
               switch (var10000) {
                  case 0:
                     var10000 = mk.W;
                     break;
                  case 1:
                     var10000 = this.s.getValue();
                     break;
                  default:
                     var10000 = var10;
               }
            }

            int var20 = var10000;
            double var22 = 0.6;
            if (var1 == 0) {
               return new f2.y(
                  var3,
                  (boolean)(var2 != 0),
                  (boolean)(var4 != 0),
                  g(var3, var2 != 0 ? this.g.getValue() : this.e.getValue()),
                  this.L.getValue(),
                  this.c.getValue(),
                  this.h.getValue(),
                  var9.u.getValue(),
                  var18,
                  var20,
                  var22
               );
            }
         }

         var10000 = var9.d();
      }

      int var19 = var10000;
      int var21 = var9.D();
      double var23 = var9.Z.getValue() / 100.0;
      return new f2.y(
         var3,
         (boolean)(var2 != 0),
         (boolean)(var4 != 0),
         g(var3, var2 != 0 ? this.g.getValue() : this.e.getValue()),
         this.L.getValue(),
         this.c.getValue(),
         this.h.getValue(),
         var9.u.getValue(),
         var19,
         var21,
         var23
      );
   }

   public static double g(String var0, double var1) {
      return var1 * (var0.equals("Tung Tung Tung Sahur") ? 1.2 : 1.0);
   }

   static boolean h(String var0) {
      return var0.equals("Tung Tung Tung Sahur");
   }

   public boolean g() {
      int var10000 = mu.a.w;
      f2 var2 = this.i();
      int var1 = var10000;
      f2 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = var3.glowing();
      return var1 != 0 ? var4 : var4;
   }

   public void N(sd var1, boolean var2) {
      int var10000 = mu.a.w;
      f2 var4 = this.i();
      int var3 = var10000;
      f2 var5 = var4;
      if (var3 == 0) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(var1, var2);
   }

   private m5.t Y() {
      int var10000 = mu.a.w;
      f2 var2 = this.i();
      int var1 = var10000;
      f2 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return var3.label();
   }

   private long I() {
      int var10000 = mu.a.w;
      f2 var2 = this.i();
      int var1 = var10000;
      f2 var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return 0L;
         }

         var3 = var2;
      }

      return var3.visibleAt();
   }

   public boolean A(String var1, String var2, String var3, long var4) {
      java.util.ArrayDeque<com.larpclient.sc.l> var13 = null;
      com.larpclient.sc var14 = null;
      com.larpclient.sc var15 = null;
      int var6;
      int var10000;
      String var8 = var3;
      byte var9 = -1;
      var6 = mu.a.w;
      var10000 = var8.hashCode();
      label131:
      if (var6 == 0) {
         switch (var10000) {
            case 1842428796:
               var10000 = (var8.equals("WARNING") ? 1 : 0);
               if (var6 != 0) {
                  break label131;
               }

               if (var10000 == 0) {
                  break;
               }

               var9 = 0;
               if (var6 == 0) {
                  break;
               }
            case 2009205283:
               var10000 = (var8.equals("DANGER") ? 1 : 0);
               if (var6 != 0) {
                  break label131;
               }

               if (var10000 != 0) {
                  var9 = 1;
               }
         }

         var10000 = var9;
      }

      if (var6 == 0) {
         switch (var10000) {
            case 0:
               var10000 = -996986;
               break;
            case 1:
               var10000 = -1415819;
               break;
            default:
               var10000 = mk.W;
         }
      }

      int var7 = var10000;
      int var11 = (this.isRuntimeActive() ? 1 : 0);
      if (var6 == 0) {
         if (var11 != 0) {
            var11 = (r2.B() ? 1 : 0);
            if (var6 != 0) {
               return var11;
            }

            if (var11 != 0) {
               var11 = (getMc().gameRenderer.gameRenderState().guiRenderState.isHudHidden ? 1 : 0);
               if (var6 != 0) {
                  return var11;
               }

               if (!(var11 != 0)) {
                  var11 = (com.larpclient.bb.r(getMc().gui.screen()) ? 1 : 0);
                  if (var6 != 0) {
                     return var11;
                  }

                  if (!(var11 != 0)) {
                     var11 = this.B.getValue();
                     if (var6 != 0) {
                        return var11;
                     }

                     label93:
                     if (var11 && (this.Y() != null ? 1 : 0)) {
                        label137: {
                           long var17;
                           var11 = (var17 = System.nanoTime() - this.I() - 250000000L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
                           if (var6 == 0) {
                              if (var11 > 0) {
                                 break label93;
                              }

                              var13 = this.Q;
                              if (var6 != 0) {
                                 break label137;
                              }

                              this.Q.removeIf(var1x -> var1x.title.equals(var1));
                           }

                           label80: {
                              if (this.K != null) {
                                 var14 = this;
                                 if (var6 != 0) {
                                    break label80;
                                 }

                                 if (this.K.title.equals(var1)) {
                                    this.K = null;
                                 }
                              }

                              var14 = this;
                           }

                           var13 = var14.Q;
                        }

                        var13.addLast(new sc.l(var1, var2 == null ? "" : var2, var7, Math.max(0L, var4), var3));

                        while (true) {
                           if (this.Q.size() > 4) {
                              var15 = this;
                              if (var6 != 0) {
                                 break;
                              }

                              this.Q.removeFirst();
                              if (var6 == 0) {
                                 continue;
                              }
                           }

                           var15 = this;
                           break;
                        }

                        f2 var10 = var15.i();
                        f2 var16 = var10;
                        if (var6 == 0) {
                           if (var10 == null) {
                              return true;
                           }

                           var16 = var10;
                        }

                        var16.react(0.6, false);
                        return true;
                     }
                  }
               }
            }
         }

         var11 = 0;
      }

      return (boolean)(var11 != 0);
   }

   public void F(String var1) {
      int var10000 = mu.a.w;
      this.Q.removeIf(var1x -> var1x.title.equals(var1));
      int var2 = var10000;
      sc var3 = this;
      if (var2 == 0) {
         if (this.K == null) {
            return;
         }

         var3 = this;
      }

      if (var2 == 0) {
         if (!var3.K.title.equals(var1)) {
            return;
         }

         var3 = this;
      }

      var3.K = null;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void E(GuiGraphicsExtractor var1) {
      int var10000 = mu.a.w;
      m5.t var3 = this.Y();
      int var2 = var10000;
      Object var28 = this;
      if (var2 == 0) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var28 = this.B.getValue();
      }

      if ((Boolean)var28 && var3 != null) {
         long var4 = System.nanoTime();
         sc var29 = this;
         if (var2 == 0) {
            if (this.K != null && (var4 - this.O) / 1000000L > this.K.duration + 220L) {
               this.K = null;
            }

            var29 = this;
         }

         label105:
         if (var2 == 0) {
            if (var29.K == null) {
               var29 = this;
               if (var2 != 0) {
                  break label105;
               }

               if (!this.Q.isEmpty()) {
                  this.K = this.Q.removeFirst();
                  this.O = var4;
               }
            }

            var29 = this;
         }

         if (var29.K != null) {
            double var6 = (var4 - this.O) / 1000000.0;
            double var8 = Math.clamp(var6 / 120.0, 0.0, 1.0) * (1.0 - Math.clamp((var6 - this.K.duration) / 220.0, 0.0, 1.0));
            double var10 = Math.clamp(var6 / 220.0, 0.0, 1.0);
            double var12 = 1.0 + 2.70158 * Math.pow(var10 - 1.0, 3.0) + 1.70158 * Math.pow(var10 - 1.0, 2.0);
            String var14 = ri.S(this.K.title, 220, ri.j.P);
            String var15 = ri.S(this.K.text, 220, ri.j.e);
            int var16 = Math.max(90, Math.max(ri.k(var14, ri.j.P), ri.a(var15)) + 24);
            int var17 = Math.clamp(Math.round(var3.x() - var16 / 2.0F), 4, Math.max(4, getMc().getWindow().getGuiScaledWidth() - var16 - 4));
            int var18 = Math.max(4, Math.round(var3.y()) - 42);
            var1.pose().pushMatrix();
            boolean var23 = false /* VF: Semaphore variable */;

            try {
               var23 = true;
               var1.pose().translate(var3.x(), var3.y());
               var1.pose().scale((float)var12, (float)var12);
               var1.pose().translate(-var3.x(), -var3.y());
               qo.g(var1, var17, var18, var16, 34.0F, 7.0F, gb.b(-185207568, var8));
               int var19 = Math.clamp(Math.round(var3.x()), var17 + 10, var17 + var16 - 10);
               int var20 = 0;

               while (var20 < 6) {
                  var1.fill(var19 - 5 + var20, var18 + 34 + var20, var19 + 5 - var20, var18 + 35 + var20, gb.b(-185207568, var8));
                  if (var2 != 0) {
                     var23 = false;
                     return;
                  }

                  var20++;
                  if (var2 != 0) {
                     break;
                  }
               }

               qo.g(var1, var17 + 8, var18 + 9, 3.0F, 3.0F, 1.0F, gb.b(this.K.color, var8));
               ri.N(var1, var14, var17 + 16, var18 + 5, gb.b(-14539990, var8), ri.j.P);
               ri.G(var1, var15, var17 + 8, var18 + 19, gb.b(-11381667, var8));
               var23 = false;
            } finally {
               if (var23) {
                  var1.pose().popMatrix();
               }
            }

            var1.pose().popMatrix();
         }
      }
   }

   private f2 X() {
      int var1 = mu.a.w;
      f2 var2;
      if (j) {
         var2 = r;
         if (var1 == 0) {
            if (r == null) {
               return null;
            }

            var2 = r.get();
         }

         var2 = var2;
      } else {
         var2 = this.v;
      }

      return var2;
   }

   private f2 i() {
      int var1 = mu.a.w;
      f2 var2;
      if (j) {
         var2 = o;
         if (var1 == 0) {
            if (o == null) {
               return null;
            }

            var2 = o.get();
         }

         var2 = var2;
      } else {
         var2 = this.v;
      }

      return var2;
   }

   public static void V(Supplier<f2> var0, Supplier<f2> var1) {
      if (!j) {
         throw new IllegalStateException("The streamed Pets host requires its bootstrap marker");
      }

      r = Objects.requireNonNull(var0);
      o = Objects.requireNonNull(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private record l(String title, String text, int color, long duration, String type) {
   }

   private final class u {
      final com.larpclient.module.i u;
      final com.larpclient.module.q X;
      final com.larpclient.module.f g;
      final com.larpclient.module.z Z;
      final com.larpclient.module.f o;
      private static  String[] a;
      private static  String[] b;

      u(String var2, int var3, String... var4) {
         this.u = sc.this.addSetting(new com.larpclient.module.i(var2 + " finish", "Companion surface finish", var4[0], var4));
         this.X = sc.this.addSetting(new com.larpclient.module.q(var2 + " natural colours", "Use the finish palette", false));
         this.g = sc.this.addSetting(new com.larpclient.module.f(var2 + " colour", "Main companion color", -1459895));
         this.Z = sc.this.addSetting(new com.larpclient.module.z(var2 + " glow", "Magic glow strength in percent", var3, 0.0, 100.0, 5.0));
         this.o = sc.this.addSetting(new com.larpclient.module.f(var2 + " glow colour", "Companion glow color", -1459895));
         this.u.N(() -> {
            int var2x = mu.a.w;
            Object var10000 = sc.this.a;
            if (var2x == 0) {
               if (!sc.this.a.b(var2)) {
                  return false;
               }

               var10000 = sc.this.X.getValue();
            }

            boolean var3x = (Boolean)var10000;
            return var2x != 0 ? var3x : !var3x;
         });
         this.X.N(() -> this.u.r());
         this.g.N(() -> {
            int var1x = mu.a.w;
            Object var10000 = this;
            if (var1x == 0) {
               if (!this.u.r()) {
                  return false;
               }

               var10000 = this.X.getValue();
            }

            boolean var2x = (Boolean)var10000;
            return var1x != 0 ? var2x : !var2x;
         });
         this.Z.N(() -> this.u.r());
         this.o.N(() -> {
            int var1x = mu.a.w;
            Object var10000 = this;
            if (var1x == 0) {
               if (!this.u.r()) {
                  return false;
               }

               var10000 = this.Z.getValue();
            }

            double var3x;
            int var2x = (var3x = (Double)var10000 - 0.0) == 0.0 ? 0 : (var3x < 0.0 ? -1 : 1);
            return (boolean)(var1x != 0 ? (var2x != 0) : var2x > 0);
         });
      }

      int d() {

      int var7 = 0;
         int var1;
         int var2;
         label157: {
            int var9;
            label156: {
               label160: {
                  var1 = mu.a.w;
                  Object var10000 = this.X;
                  if (var1 == 0) {
                     if (this.X.getValue()) {
                        String var3 = this.u.getValue();
                        byte var4 = -1;
                        var7 = var3.hashCode();
                        label144:
                        if (var1 == 0) {
                           switch (var7) {
                              case -1824322423:
                                 var7 = (var3.equals("Scales") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 == 0) {
                                    break;
                                 }

                                 var4 = 0;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 416515707:
                                 var7 = (var3.equals("Obsidian") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 == 0) {
                                    break;
                                 }

                                 var4 = 1;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 2225280:
                                 var7 = (var3.equals("Gold") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 == 0) {
                                    break;
                                 }

                                 var4 = 2;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 2080120488:
                                 var7 = (var3.equals("Energy") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 == 0) {
                                    break;
                                 }

                                 var4 = 3;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case -1582753002:
                                 var7 = (var3.equals("Crystal") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 == 0) {
                                    break;
                                 }

                                 var4 = 4;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 2696399:
                                 var7 = (var3.equals("Wisp") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 == 0) {
                                    break;
                                 }

                                 var4 = 5;
                                 if (var1 == 0) {
                                    break;
                                 }
                              case 2577013:
                                 var7 = (var3.equals("Silk") ? 1 : 0);
                                 if (var1 != 0) {
                                    break label144;
                                 }

                                 if (var7 != 0) {
                                    var4 = 6;
                                 }
                           }

                           var7 = var4;
                        }

                        if (var1 == 0) {
                           switch (var7) {
                              case 0:
                                 var7 = -10252932;
                                 break;
                              case 1:
                                 var7 = -13356471;
                                 break;
                              case 2:
                                 var7 = -2247330;
                                 break;
                              case 3:
                                 var7 = -5341185;
                                 break;
                              case 4:
                                 var7 = -6496791;
                                 break;
                              case 5:
                                 var7 = -2037525;
                                 break;
                              case 6:
                                 var7 = -4412714;
                                 break;
                              default:
                                 var7 = -5054483;
                           }
                        }

                        var2 = var7;
                        if (var1 == 0) {
                           break label157;
                        }
                     }

                     var8 = this.g;
                     if (var1 != 0) {
                        break label160;
                     }

                     var10000 = this.g.getValue();
                  }

                  if (((Integer)var10000).equals(this.g.M())) {
                     var9 = mk.W;
                     break label156;
                  }

                  var8 = this.g.getValue();
               }

               var9 = (Integer)var8;
            }

            var2 = var9;
         }

         int var10;
         String var5 = this.u.getValue();
         byte var6 = -1;
         var10 = var5.hashCode();
         label102:
         if (var1 == 0) {
            switch (var10) {
               case 2225280:
                  var10 = (var5.equals("Gold") ? 1 : 0);
                  if (var1 != 0) {
                     break label102;
                  }

                  if (var10 == 0) {
                     break;
                  }

                  var6 = 0;
                  if (var1 == 0) {
                     break;
                  }
               case 416515707:
                  var10 = (var5.equals("Obsidian") ? 1 : 0);
                  if (var1 != 0) {
                     break label102;
                  }

                  if (var10 == 0) {
                     break;
                  }

                  var6 = 1;
                  if (var1 == 0) {
                     break;
                  }
               case -1582753002:
                  var10 = (var5.equals("Crystal") ? 1 : 0);
                  if (var1 != 0) {
                     break label102;
                  }

                  if (var10 == 0) {
                     break;
                  }

                  var6 = 2;
                  if (var1 == 0) {
                     break;
                  }
               case 2577013:
                  var10 = (var5.equals("Silk") ? 1 : 0);
                  if (var1 != 0) {
                     break label102;
                  }

                  if (var10 != 0) {
                     var6 = 3;
                  }
            }

            var10 = var6;
         }

         if (var1 == 0) {
            switch (var10) {
               case 0:
                  var10 = gb.o(var2, -12168, 0.4);
                  break;
               case 1:
                  var10 = gb.o(var2, -15724259, 0.65);
                  break;
               case 2:
                  var10 = gb.o(var2, -1639937, 0.25);
                  break;
               case 3:
                  var10 = gb.o(var2, -1122056, 0.18);
                  break;
               default:
                  var10 = var2;
            }
         }

         return var10;
      }

      int D() {
         int var1 = mu.a.w;
         Object var10000 = this.o;
         if (var1 == 0) {
            if (this.o.getValue().equals(this.o.M())) {
               return mk.W;
            }

            var10000 = this.o.getValue();
         }

         return (Integer)var10000;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
