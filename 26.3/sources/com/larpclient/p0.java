package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.v1;
import com.larpclient.module.v6;
import com.larpclient.module.vb;
import com.larpclient.module.w7;
import com.larpclient.module.wf;
import com.larpclient.module.wm;
import com.larpclient.module.x2;
import com.larpclient.module.x3;
import com.larpclient.module.x4;
import com.larpclient.module.x8;
import com.larpclient.module.xj;
import com.larpclient.module.xl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.BooleanSupplier;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;

final class p0 extends pz {
   private Module El;
   private String E6 = "";
   private final Map<Module, ro.r> C = new IdentityHashMap<>();
   private ro.r D;
   private final ro.p n = new ro.p() {
      @Override
      public Screen screen() {
         return p0.this.x.screen();
      }

      @Override
      public void text(String var1) {
         p0.this.text(var1);
      }

      @Override
      public void text(Supplier<String> var1) {
         p0.this.O(var1);
      }

      @Override
      public am command(String var1, Runnable var2) {
         return p0.this.F(var1, var2);
      }

      @Override
      public void add(ab var1) {
         p0.this.A(var1);
      }

      @Override
      public void rebuild() {
         p0.this.build();
         p0.this.layout();
      }
   };
   private final Map<am, hu.a> EB = new IdentityHashMap<>();
   private hu.h u;
   private Object Eh;
   private hv t;
   private b1 i;
   private int b;
   private int Eo;
   private final Set<String> EK = new HashSet<>();
   private final Map<String, am> EH = new HashMap<>();
   private final Map<ab, BooleanSupplier> Ea = new IdentityHashMap<>();
   private String z;
   private av Es;
   private a7 Z;
   private int ET;
   private ab EW;
   private static  String[] cb;
   private static  String[] db;

   p0() {
      super("Module");
   }

   static boolean t(Module var0) {
      boolean var1 = mz.Y;
      boolean var10000 = mz.j().widePage(var0);
      if (!var1) {
         if (var10000) {
            return true;
         }

         var10000 = var0 instanceof wm;
      }

      return var10000;
   }

   void D(Module var1) {
      boolean var2;
      p0 var7;
      label60: {
         label63: {
            Module var4 = this.El;
            var2 = mz.Y;
            Module var10000 = var4;
            if (!var2) {
               if (var4 instanceof xl var3) {
                  var3.J();
               }

               this.El = var1;
               this.EK.clear();
               if (var2) {
                  break label63;
               }

               this.N = 0;
               var10000 = var1;
            }

            if (var10000 instanceof wm) {
               wm var5 = (wm)var1;
               if (!var2) {
                  var7 = this;
                  if (!var2) {
                     if (this.Z != null) {
                        var7 = this;
                        if (var2) {
                           break label60;
                        }

                        if (this.Z.u == var5) {
                           break label63;
                        }
                     }

                     var7 = this;
                  }

                  var7.Z = new a7(var5, this::G);
                  break label63;
               }
            }

            this.Z = null;
         }

         var7 = this;
      }

      ro.r var8;
      label39: {
         var8 = var1;
         if (!var2) {
            if (var1 == null) {
               var8 = null;
               break label39;
            }

            var8 = this.C.computeIfAbsent(var1, mz.j()::page);
         }

         var8 = var8;
      }

      var7.D = var8;
      if (!var2) {
         if (this.D != null) {
            this.D.select();
         }

         this.E6 = "";
         this.build();
      }
   }

   void l(kk var1, int var2, int var3) {
      this.b = var2;
      this.Eo = var3;
      this.F(var1);
   }

   @Override
   protected double revealAmount() {
      return 1.0;
   }

   @Override
   protected boolean renderPopupInline() {
      return false;
   }

   @Override
   protected boolean horizontalInput(double var1) {
      boolean var3 = mz.Y;
      double var10000 = var1;
      p0 var10001 = this;
      if (!var3) {
         if (!(var1 >= this.b)) {
            return false;
         }

         var10000 = var1;
         var10001 = this;
      }

      double var5;
      int var4 = (var5 = var10000 - var10001.Eo) == 0.0 ? 0 : (var5 < 0.0 ? -1 : 1);
      return (boolean)(var3 ? (var4 != 0) : var4 < 0);
   }

   void T() {
      int var1 = this.N;
      this.build();
      this.layout();
      this.N = var1;
      this.layout();
   }

   @Override
   protected void build() {
      com.larpclient.hu.i var55 = null;
      boolean var58 = false;
      p0 var46 = null;
      p0 var49 = null;
      Module var59 = null;
      Module var61 = null;
      p0 var64 = null;
      this.A();
      boolean var10000 = mz.Y;
      this.EH.clear();
      this.Ea.clear();
      boolean var1 = var10000;
      p0 var40 = this;
      if (!var1) {
         this.Es = null;
         this.EB.clear();
         this.u = null;
         this.EW = null;
         if (this.El == null) {
            return;
         }

         var40 = this;
      }

      Module var2;
      String var65;
      label473: {
         var2 = var40.El;
         Module var10001 = var2;
         if (!var1) {
            if (!(var2 instanceof sz)) {
               var65 = null;
               break label473;
            }

            var10001 = var2;
         }

         sz var3 = (sz)var10001;
         var65 = var3.A().getValue();
      }

      this.z = var65;
      p0 var41 = this;
      if (!var1) {
         this.q = var2.getDisplayName();
         this.Es = new av("", var2);
         this.s.add(this.Es);
         if (this.Z == null && !var2.getDescription().isBlank()) {
            this.text(var2.getDescription());
         }

         var41 = this;
      }

      label466: {
         if (!var1) {
            if (var41.Z == null) {
               break label466;
            }

            var41 = this;
         }

         var41.c(this.Z);
      }

      Module var42 = var2;
      if (!var1) {
         if (var2 instanceof vb var12) {
            this.O(var12::getStatus);
         }

         var42 = var2;
      }

      if (!var1) {
         if (var42 instanceof v6) {
            v6 var13 = (v6)var2;
            this.g("Status", () -> {
               boolean var1x = mz.Y;
               v6 var10000x = var13;
               if (!var1x) {
                  if (!var13.isRuntimeActive()) {
                     return "Off";
                  }

                  var10000x = var13;
               }

               return var10000x.getStatus();
            });
         }

         var42 = var2;
      }

      if (!var1) {
         if (var42 instanceof v1) {
            v1 var14 = (v1)var2;
            this.g("Status", () -> {
               boolean var1x = mz.Y;
               v1 var10000x = var14;
               if (!var1x) {
                  if (!var14.isRuntimeActive()) {
                     return "Off";
                  }

                  var10000x = var14;
               }

               return var10000x.getStatus();
            });
         }

         var42 = var2;
      }

      label456: {
         if (!var1) {
            if (!(var42 instanceof wf)) {
               break label456;
            }

            var42 = var2;
         }

         wf var15 = (wf)var42;
         this.A(new p0.t(var15));
         am var4 = this.F("Clear drawing", var15::I);
         var4.K = true;
         this.Ea.put(var4, var15::i);
      }

      ro.r var16;
      label450: {
         var16 = this.D;
         ro.r var43 = var16;
         if (!var1) {
            if (var16 == null) {
               break label450;
            }

            var43 = var16;
         }

         var43.beforeSettings(this.n);
      }

      HashMap var17 = new HashMap();
      Module var44 = var2;
      if (!var1) {
         label404:
         if (var2 instanceof hu var5) {
            hu.h var6 = var5.status();
            if (!var1) {
               if (var6 != null) {
                  Iterator var7 = var5.settingGroups().iterator();

                  while (true) {
                     if (var7.hasNext()) {
                        hu.t var8 = (hu.t)var7.next();
                        var17.put(var8.title(), var8);
                        if (var1) {
                           break;
                        }

                        if (!var1) {
                           continue;
                        }
                     }

                     this.u = var6;
                     break;
                  }

                  ab var28 = t(var2) ? var5.preview() : null;
                  if (!var1) {
                     if (var28 != null && !var1 && mz.j().standingPicture(var28)) {
                        this.EW = var28;
                        this.s.add(var28);
                     }

                     this.C(() -> this.u.text(), () -> {
                        boolean var1x = mz.Y;
                        byte var10000x = (byte)(com.larpclient.DecompiledValues.byteValue(this.u.problem()));
                        if (!var1x) {
                           var10000x = (byte)(var10000x != 0 ? -996986 : mk.a);
                        }

                        return var10000x;
                     });
                  }

                  if (!var1) {
                     break label404;
                  }
               }

               this.O(var5::summary);
               this.O(var5::detail);
            }

            ab var29 = var5.preview();
            if (var29 != null) {
               this.A(var29);
            }

            String var32 = null;

            for (hu.v var10 : var5.commands()) {
               if (!var1) {
                  if (var1) {
                     break label404;
                  }

                  if (!var10.section().equals(var32)) {
                     var32 = var10.section();
                     this.A(new a0(var32));
                  }

                  this.F(var10.label(), () -> this.E6 = var10.run().get());
               }

               if (var1) {
                  break;
               }
            }

            this.O(() -> this.E6);
         }

         var44 = var2;
      }

      label400: {
         label482: {
            if (!var1) {
               if (!(var44 instanceof ge)) {
                  break label482;
               }

               var44 = var2;
            }

            label393: {
               label392: {
                  ge var18 = (ge)var44;
                  p0 var45 = this;
                  if (!var1) {
                     if (this.t != null) {
                        var46 = this;
                        if (var1) {
                           break label393;
                        }

                        if (this.t.n == var18) {
                           break label392;
                        }
                     }

                     var45 = this;
                  }

                  var45.t = new hv(var18, this);
               }

               var46 = this;
            }

            var46.t.U();
            if (!var1) {
               break label400;
            }
         }

         this.t = null;
      }

      label380: {
         label483: {
            Module var47 = var2;
            if (!var1) {
               if (!(var2 instanceof s2)) {
                  break label483;
               }

               var47 = var2;
            }

            label373: {
               label372: {
                  s2 var19 = (s2)var47;
                  p0 var48 = this;
                  if (!var1) {
                     if (this.i != null) {
                        var49 = this;
                        if (var1) {
                           break label373;
                        }

                        if (this.i.L == var19) {
                           break label372;
                        }
                     }

                     var48 = this;
                  }

                  var48.i = new b1(var19, this);
               }

               var49 = this;
            }

            var49.i.I();
            if (!var1) {
               break label380;
            }
         }

         this.i = null;
      }

      label360: {
         Module var50 = var2;
         if (!var1) {
            if (!(var2 instanceof w7)) {
               break label360;
            }

            var50 = var2;
         }

         w7 var20 = (w7)var50;
         this.O(var20::g);
         this.F("Choose blocks", () -> {
            this.E6 = "";
            var20.K(this.x.screen());
         });
         this.F("Add looked-at block", () -> this.E6 = var20.G());
         this.O(() -> this.E6);
      }

      Iterator var21 = (this.Z != null ? List.of() : mr.z(var2)).iterator();

      label353: {
         label352:
         while (true) {
            if (var21.hasNext()) {
               Object var51 = var21.next();

               hu.i var34;
               label347:
               while (true) {
                  mr.w var27 = (mr.w)var51;
                  if (var1) {
                     break label352;
                  }

                  var51 = var27;
                  label283:
                  if (!var1) {
                     if (var27.collapsed()) {
                        String var30 = (this.EK.contains(var27.title()) ? "Hide " : "Show ") + var27.title().toLowerCase(Locale.ROOT);
                        am var33 = this.F(var30, () -> {
                           p0 var7x;
                           label35: {
                              boolean var4x;
                              label36: {
                                 boolean var10000x = mz.Y;
                                 var4x = this.EH.get(var27.title()).S;
                                 boolean var3x = var10000x;
                                 boolean var5x = var2 instanceof hu;
                                 if (!var3x) {
                                    if (var5x) {
                                       this.Eh = null;
                                    }

                                    var7x = this;
                                    if (var3x) {
                                       break label36;
                                    }

                                    var5x = this.EK.remove(var27.title());
                                 }

                                 if (!var5x) {
                                    this.EK.add(var27.title());
                                 }

                                 var7x = this;
                                 if (var3x) {
                                    break label35;
                                 }

                                 this.build();
                                 var7x = this;
                              }

                              var7x.layout();
                              if (!var4x) {
                                 return;
                              }

                              var7x = this;
                           }

                           var7x.S(this.EH.get(var27.title()));
                        });
                        var33.Y = this.EK.contains(var27.title());
                        p0 var53 = this;
                        if (!var1) {
                           this.EH.put(var27.title(), var33);
                           if (!var17.isEmpty()) {
                              var33.K = true;
                           }

                           var51 = this.Ea.put(var33, () -> var27.settings().stream().anyMatch(com.larpclient.module.p::r));
                           if (var1) {
                              break label283;
                           }

                           var53 = this;
                        }

                        if (!var53.EK.contains(var27.title())) {
                           continue label352;
                        }
                     }

                     var51 = var17.get(var27.title());
                  }

                  label290: {
                     hu.t var31 = (hu.t)var51;
                     hu.t var54 = var31;
                     if (!var1) {
                        if (var31 == null) {
                           var55 = null;
                           break label290;
                        }

                        var54 = var31;
                     }

                     var55 = var54.setup();
                  }

                  label490: {
                     var34 = var55;
                     this.A(new a0(var27.title(), () -> var27.settings().stream().anyMatch(com.larpclient.module.p::r), var27.chips()));
                     if (!var1) {
                        if (var34 == null) {
                           break label490;
                        }

                        this.O(var34.value());
                     }

                     Supplier var35 = var34.value();
                     p0 var56 = this;
                     if (!var1) {
                        this.Ea.put(this.o.getLast(), () -> {
                           boolean var1x = mz.Y;
                           boolean var10000x = ((String)var35.get()).isBlank();
                           if (!var1x) {
                              var10000x = !var10000x;
                           }

                           return var10000x;
                        });
                        if (var34.settingsFirst()) {
                           break label490;
                        }

                        var56 = this;
                     }

                     var56.f(var34);
                  }

                  Iterator var36 = var27.settings().iterator();

                  while (true) {
                     if (!var36.hasNext()) {
                        break label347;
                     }

                     var51 = (com.larpclient.module.p)var36.next();
                     if (var1) {
                        break;
                     }

                     Object var37;
                     label342: {
                        label492: {
                           var37 = var51;
                           ro.r var57 = var16;
                           if (!var1) {
                              if (var16 == null) {
                                 break label492;
                              }

                              var57 = var16;
                           }

                           var58 = var57.setting(this.n, (com.larpclient.module.p<?>)var37);
                           if (var1) {
                              break label342;
                           }

                           if (var58) {
                              continue;
                           }
                        }

                        var58 = var37 instanceof com.larpclient.module.z;
                     }

                     label332:
                     if (!var1) {
                        if (var58) {
                           com.larpclient.module.z var11 = (com.larpclient.module.z)var37;
                           var58 = var11.Z();
                           if (var1) {
                              break label332;
                           }

                           if (var58) {
                              continue;
                           }
                        }

                        var58 = var27.chips();
                     }

                     label325: {
                        if (var58) {
                           this.A(ac.h((com.larpclient.module.p<?>)var37));
                           if (!var1) {
                              break label325;
                           }
                        }

                        this.A(new ac((com.larpclient.module.p<?>)var37));
                     }

                     var59 = var2;
                     label320:
                     if (!var1) {
                        if (var2 instanceof x8) {
                           var59 = var2;
                           if (var1) {
                              break label320;
                           }

                           x8 var38 = (x8)var2;
                           if (var37 == var38.C()) {
                              this.O(var38::b);
                           }
                        }

                        var59 = var2;
                     }

                     label313: {
                        if (!var1) {
                           if (!(var59 instanceof x2)) {
                              break label313;
                           }

                           var59 = var2;
                        }

                        x2 var39 = (x2)var59;
                        if (var37 == var39.Z()) {
                           this.O(var39::A);
                        }
                     }

                     if (var1) {
                        break label347;
                     }
                  }
               }

               label269: {
                  hu.i var60 = var34;
                  if (!var1) {
                     if (var34 == null) {
                        break label269;
                     }

                     var60 = var34;
                  }

                  if (var60.settingsFirst()) {
                     this.f(var34);
                  }
               }

               if (!var1) {
                  continue;
               }
            }

            var61 = var2;
            if (var1) {
               break label353;
            }

            if (var2 instanceof xj) {
               this.F("Open HUD editor", () -> this.x.openHudEditor());
            }
            break;
         }

         var61 = var2;
      }

      if (!var1) {
         if (var61 instanceof x3) {
            x3 var22 = (x3)var2;
            this.F("Apply skin", var22::z);
            this.F("Refresh skins", () -> {
               var22.O$V();
               this.build();
               this.layout();
            });
            this.F("Open skins folder", var22::s);
            this.O(() -> "Add a 64x64 or 64x32 PNG to the skins folder, then refresh.");
         }

         var61 = var2;
      }

      label255: {
         if (!var1) {
            if (!(var61 instanceof x4)) {
               break label255;
            }

            var61 = var2;
         }

         x4 var23 = (x4)var61;
         var23.k();
         this.F("Refresh images", () -> {
            var23.l();
            this.build();
            this.layout();
         });
         this.F("Open backgrounds folder", var23::o);
         this.O(() -> "Put a PNG or JPG in config/larp-client/backgrounds, refresh, then pick it under Image.\n" + var23.getStatus());
      }

      label249: {
         ro.r var62 = var16;
         if (!var1) {
            if (var16 == null) {
               break label249;
            }

            var62 = var16;
         }

         var62.afterSettings(this.n);
      }

      Module var63 = var2;
      if (!var1) {
         if (var2 instanceof xl var24) {
            this.F("Preview sound", var24::S);
         }

         var63 = var2;
      }

      label242: {
         if (!(var63 instanceof sz)) {
            this.A(new a0("Keybind"));
            com.larpclient.module.h var25 = new com.larpclient.module.h(
               var2 instanceof xj ? "Toggle HUD" : "Keybind", "Press a key or mouse button. For left or right click, click this field again. Escape/Delete clears the binding", var2.getKeyBind()
            );
            var25.h(var2::setKeyBind);
            var64 = this;
            if (var1) {
               break label242;
            }

            this.A(new ac(var25));
            if (var2.keybindMode() != null) {
               this.A(new ac(var2.keybindMode()));
            }
         }

         var64 = this;
      }

      am var26 = var64.F("Reset module settings", () -> {
         boolean var10000x = mz.Y;
         Iterator var4x = var2.getSettings().iterator();
         boolean var3x = var10000x;

         while (true) {
            if (var4x.hasNext()) {
               com.larpclient.module.p var5x = (com.larpclient.module.p)var4x.next();
               if (var3x) {
                  break;
               }

               var5x.K();
               if (!var3x) {
                  continue;
               }
            }

            label18: {
               ro.r var6x = var16;
               if (!var3x) {
                  if (var16 == null) {
                     break label18;
                  }

                  var6x = var16;
               }

               var6x.reset();
            }

            this.build();
            break;
         }
      });
      var26.K = true;
   }

   private void c(a7 var1) {
      boolean var10000 = mz.Y;
      wm var3 = var1.u;
      this.s.add(var1.L);
      this.text("Click a hat to wear it. You can wear several at once.");
      this.O(() -> "Hats is off. Turn it on to wear your hats in game.");
      boolean var2 = var10000;
      this.Ea.put(this.o.getLast(), () -> {
         boolean var1x = mz.Y;
         boolean var10000x = var3.isEnabled();
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });

      for (a7.l var5 : var1.P()) {
         this.A(var5);
         if (var2) {
            break;
         }
      }

      com.larpclient.module.p var8 = var1.f();
      this.A(new a0(var8.getDisplayName()));
      this.O(() -> "Not worn. Click its card to put it on.");
      this.Ea.put(this.o.getLast(), () -> {
         boolean var1x = mz.Y;
         boolean var10000x = a7.v(var8);
         if (!var1x) {
            var10000x = !var10000x;
         }

         return var10000x;
      });
      Iterator var9 = var3.Y(var8).iterator();

      while (true) {
         if (var9.hasNext()) {
            com.larpclient.module.p var6 = (com.larpclient.module.p)var9.next();
            if (var2) {
               break;
            }

            ac var7 = new ac(var6);
            this.A(var7);
            this.Ea.put(var7, () -> a7.v(var8));
            if (!var2) {
               continue;
            }
         }

         this.A(new a0("Wearers", () -> true, true));
         break;
      }

      for (com.larpclient.module.p var11 : var3.u()) {
         this.A(ac.h(var11));
         if (var2) {
            break;
         }
      }
   }

   private void G() {
      boolean var1;
      ab var2;
      boolean var4;
      label40: {
         label43: {
            var2 = this.k;
            var1 = mz.Y;
            ab var10000 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label43;
               }

               var10000 = var2;
            }

            var4 = var10000.S;
            if (var1) {
               break label40;
            }

            if (var10000.S) {
               var4 = true;
               break label40;
            }
         }

         var4 = false;
      }

      boolean var3 = var4;
      p0 var5 = this;
      if (!var1) {
         this.T();
         if (!var3) {
            return;
         }

         var5 = this;
      }

      if (!var1) {
         if (!var5.s.contains(var2)) {
            return;
         }

         var5 = this;
      }

      var5.S(var2);
   }

   @Override
   String helpText(int var1, int var2) {
      int var9 = 0;
      boolean var3;
      p0 var10000;
      var3 = mz.Y;
      var10000 = this;
      label128:
      if (!var3) {
         if (this.EW != null) {
            var10000 = this;
            if (var3) {
               break label128;
            }

            if (this.EW.C) {
               var10000 = this;
               if (var3) {
                  break label128;
               }

               if (!this.y) {
                  var10000 = this;
                  if (var3) {
                     break label128;
                  }

                  if (this.EW.contains(var1, var2)) {
                     return "Click to turn the picture a quarter and see another side of the schematic.";
                  }
               }
            }
         }

         var10000 = this;
      }

      if (!var3) {
         if (var10000.Z != null) {
            if (var3) {
               return super.helpText(var1, var2);
            }

            if (!this.y) {
               label133: {
                  a7.r var6 = this.Z.L;
                  if (!var3) {
                     if (this.Z.L.contains(var1, var2)) {
                        return "Drag sideways or use the arrow keys to turn the preview.";
                     }

                     var10000 = this;
                     if (var3) {
                        break label133;
                     }

                     var6 = this.Z.L;
                  }

                  if (var6.G) {
                     var10000 = this;
                     if (var3) {
                        break label133;
                     }

                     if (this.Z.L.S) {
                        return "Drag sideways or use the arrow keys to turn the preview.";
                     }
                  }

                  var10000 = this;
               }

               for (a7.l var5 : var10000.Z.P()) {
                  label135: {
                     a7.l var8 = var5;
                     if (!var3) {
                        if (!var5.C) {
                           break label135;
                        }

                        var8 = var5;
                     }

                     label136: {
                        label137: {
                           if (!var3) {
                              if (var8.contains(var1, var2)) {
                                 var9 = var2;
                                 if (var3) {
                                    break label137;
                                 }

                                 if (var2 >= this.g) {
                                    var9 = var2;
                                    if (var3) {
                                       break label137;
                                    }

                                    if (var2 < this.P) {
                                       return var5.h.D() + ". Click to wear it and edit it; the switch or Space takes it on and off.";
                                    }
                                 }
                              }

                              var8 = var5;
                           }

                           if (var3) {
                              break label136;
                           }

                           var9 = (var8.G ? 1 : 0);
                        }

                        if (var9 == 0) {
                           break label135;
                        }

                        var8 = var5;
                     }

                     if (var3) {
                        return var8.h.D() + ". Click to wear it and edit it; the switch or Space takes it on and off.";
                     }

                     if (var8.S) {
                        return var5.h.D() + ". Click to wear it and edit it; the switch or Space takes it on and off.";
                     }
                  }

                  if (var3) {
                     break;
                  }
               }
            }
         }

         return super.helpText(var1, var2);
      } else {
         return var10000.helpText(var1, var2);
      }
   }

   @Override
   protected boolean componentShown(ab var1) {
      boolean var10000 = mz.Y;
      BooleanSupplier var3 = this.Ea.get(var1);
      boolean var2 = var10000;
      if (super.componentShown(var1)) {
         BooleanSupplier var4 = var3;
         if (!var2) {
            if (var3 == null) {
               return true;
            }

            var4 = var3;
         }

         var10000 = var4.getAsBoolean();
         if (var2) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   private void f(hu.i var1) {
      List var6 = null;
      ab var7 = null;
      boolean var10000 = mz.Y;
      Iterator var3 = var1.rows().iterator();
      boolean var2 = var10000;

      label29: {
         while (true) {
            if (var3.hasNext()) {
               var6 = (List)var3.next();
               if (var2) {
                  break;
               }

               Object var4 = var6;
               this.C((List<hu.a>)var4);
               if (!var2) {
                  continue;
               }
            }

            var6 = this;
            if (!var2) {
               if (this.EW != null) {
                  var7 = null;
                  break label29;
               }

               var6 = var1.picture().get();
            }
            break;
         }

         var7 = (ab)var6;
      }

      ab var5 = var7;
      if (var5 != null) {
         this.A(var5);
      }
   }

   private void C(List<hu.a> var1) {
      boolean var2 = mz.Y;
      Object var10000 = var1;
      if (!var2) {
         if (var1.isEmpty()) {
            return;
         }

         var10000 = new Object();
      }

      Object var3 = var10000;
      Iterator var4 = var1.iterator();

      while (true) {
         if (var4.hasNext()) {
            var10000 = var4.next();
            if (var2) {
               break;
            }

            hu.a var5 = (hu.a)var10000;
            am var6 = new am(var5.label(), () -> {
               this.Eh = var3;
               this.E6 = var5.run().get();
            });
            var6.R = true;
            var6.E = var3;
            var6.x = 24;
            var6.J = var5.available().getAsBoolean();
            this.EB.put(var6, var5);
            this.A(var6);
            if (!var2) {
               continue;
            }
         }

         this.O(() -> {
            boolean var2x = mz.Y;
            p0 var10000x = this;
            if (!var2x) {
               if (this.Eh != var3) {
                  return "";
               }

               var10000x = this;
            }

            return var10000x.E6;
         });
         this.Ea.put(this.o.getLast(), () -> {
            boolean var2x = mz.Y;
            p0 var10000x = this;
            if (!var2x) {
               if (this.Eh != var3) {
                  return false;
               }

               var10000x = this;
            }

            boolean var3x = var10000x.E6.isBlank();
            return var2x ? var3x : !var3x;
         });
         break;
      }
   }

   private void m(hu var1) {
      boolean var10000 = mz.Y;
      var1.panelTick();
      boolean var2 = var10000;
      hu.h var3 = var1.status();
      if (!var2) {
         if (var3 != null) {
            this.u = var3;
         }

         this.EB.forEach((var0, var1x) -> var0.J = var1x.available().getAsBoolean());
      }
   }

   @Override
   protected int titleX() {
      return this.ET + 12;
   }

   @Override
   protected int titleY() {
      return this.d.bodyTop() + 6;
   }

   @Override
   protected int bodyTop() {
      return this.d.bodyTop() + 44;
   }

   @Override
   protected void renderExtra(GuiGraphicsExtractor var1, int var2, int var3) {
      boolean var4 = mz.Y;
      p0 var10000 = this;
      if (!var4) {
         if (this.Es != null) {
            this.Es.render(var1, var2, var3);
         }

         qo.n(var1, this.ET + 12, this.g - 5, this.a - this.ET - 24, false, mk.G);
         var10000 = this;
      }

      if (!var4) {
         if (var10000.Z != null) {
            this.Z.L.render(var1, var2, var3);
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.EW == null) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (!var10000.EW.C) {
            return;
         }

         var10000 = this;
      }

      var10000.EW.render(var1, var2, var3);
   }

   @Override
   public void extractRenderState(GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      boolean var5 = mz.Y;
      p0 var10000 = this;
      if (!var5) {
         super.extractRenderState(var1, var2, var3, var4);
         if (this.Z == null) {
            return;
         }

         var10000 = this;
      }

      if (!var5) {
         if (var10000.y) {
            return;
         }

         var10000 = this;
      }

      int var7;
      label21: {
         p0 var10002 = this;
         if (!var5) {
            if (this.Z.L.C) {
               var7 = this.Z.L.H;
               break label21;
            }

            var10002 = this;
         }

         var7 = var10002.f;
      }

      var10000.Z.i(var1, var7, this.g, this.a, this.P);
   }

   @Override
   protected void layout() {
      boolean var1 = mz.Y;
      p0 var10000 = this;
      if (!var1) {
         if (this.d == null) {
            return;
         }

         var10000 = this;
      }

      int var5;
      label57: {
         p0 var10002 = this;
         if (!var1) {
            if (this.d.columns()) {
               var5 = this.d.inspectorX();
               break label57;
            }

            var10002 = this;
         }

         var5 = var10002.d.contentX();
      }

      var10000.f = this.ET = var5;
      this.a = this.d.right();
      var10000 = this;
      if (!var1) {
         this.g = this.bodyTop();
         this.P = this.d.bottom();
         if (this.Es != null) {
            this.Es.bounds(this.f + 8, this.d.bodyTop() + 21, Math.max(1, this.a - this.f - 20));
            this.Es.x = 16;
         }

         var10000 = this;
      }

      label50:
      if (!var1) {
         if (var10000.Z != null) {
            var10000 = this;
            if (var1) {
               break label50;
            }

            int var2 = a7.C(this.a - this.ET);
            this.Z.L.p(this.ET + 8, this.g + 2, var2, Math.max(0, this.P - this.g - 10));
            if (var2 > 0) {
               this.f = this.ET + 8 + var2 + 2;
            }
         }

         var10000 = this;
      }

      label43:
      if (!var1) {
         if (var10000.EW != null) {
            var10000 = this;
            if (var1) {
               break label43;
            }

            int var3 = a7.C(this.a - this.ET);
            mz.j().placePicture(this.EW, this.ET + 8, this.g + 2, var3, Math.max(0, this.P - this.g - 10));
            if (var3 > 0) {
               this.f = this.ET + 8 + var3 + 2;
            }
         }

         var10000 = this;
      }

      var10000.N();
   }

   @Override
   void suspend() {
      boolean var1 = mz.Y;
      Module var3 = this.El;
      if (!var1) {
         if (var3 instanceof xl var2) {
            var2.J();
         }

         super.suspend();
      }
   }

   @Override
   public void onClose() {
      boolean var1 = mz.Y;
      Module var3 = this.El;
      if (!var1) {
         if (var3 instanceof xl var2) {
            var2.J();
         }

         this.x.closeSelection();
      }
   }

   public void tick() {
      boolean var8 = false;
      boolean var1;
      p0 var10000;
      var1 = mz.Y;
      var10000 = this;
      label77:
      if (!var1) {
         if (this.El instanceof sz var2) {
            var10000 = this;
            if (var1) {
               break label77;
            }

            if (!Objects.equals(this.z, var2.A().getValue())) {
               label71: {
                  label81: {
                     var10000 = this;
                     if (!var1) {
                        if (this.k == null) {
                           break label81;
                        }

                        var10000 = this;
                     }

                     var8 = var10000.k.S;
                     if (var1) {
                        break label71;
                     }

                     if (var10000.k.S) {
                        var8 = true;
                        break label71;
                     }
                  }

                  var8 = false;
               }

               boolean var5 = var8;
               var10000 = this;
               if (var1) {
                  break label77;
               }

               this.T();
               if (var5) {
                  this.o.stream().filter(var0 -> var0 instanceof ac).findFirst().ifPresent(this::S);
               }
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.D != null) {
            this.D.tick();
         }

         var10000 = this;
      }

      label55: {
         Module var6 = var10000.El;
         Module var9 = var6;
         if (!var1) {
            if (!(var6 instanceof hu)) {
               break label55;
            }

            var9 = var6;
         }

         hu var4 = (hu)var9;
         this.m(var4);
      }

      var10000 = this;
      if (!var1) {
         if (this.t != null) {
            this.t.R();
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.i == null) {
            return;
         }

         var10000 = this;
      }

      var10000.i.d();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }

   private static final class t extends ab {
      private static final int w = 88;
      private static final int l = 6;
      private static final int I = 14;
      private static final int E = 15;
      private static final int z = -14999514;
      private static final int g = -14275533;
      private static final int P = -13880517;
      private static final int F = -12958899;
      private final wf f;
      private boolean K;
      private boolean b;
      private int h;
      private int m;
      private static  String[] a;
      private static  String[] c;

      t(wf var1) {
         this.f = var1;
         this.x = 88;
      }

      @Override
      public void bounds(int var1, int var2, int var3) {
         boolean var4 = mz.Y;
         p0.t var10000 = this;
         int var10001 = var1;
         if (!var4) {
            super.bounds(var1, var2, var3);
            var10000 = this;
            var10001 = this.f.i$Z() ? 12 + 15 * this.Z() + 14 : 88;
         }

         var10000.x = var10001;
         var10000 = this;
         if (!var4) {
            if (this.f.i$Z()) {
               return;
            }

            var10000 = this;
         }

         var10000.release();
      }

      private int l() {
         return Math.clamp(this.y / 3, 56, 96);
      }

      private int G() {
         return this.y - this.l() - 4;
      }

      private int Z() {
         return Math.clamp((this.G() - 12) / 15, 3, 10);
      }

      private int Y() {
         return this.H + (this.G() - 15 * this.Z()) / 2;
      }

      private int z() {
         return this.p + 6;
      }

      private int L(double var1) {
         return (int)Math.floor((var1 - this.Y()) / this.Z());
      }

      private int o(double var1) {
         return (int)Math.floor((var1 - this.z()) / this.Z());
      }

      private static boolean Q(int var0, int var1) {
         boolean var2 = mz.Y;
         int var10000 = var0;
         if (!var2) {
            if (var0 < 0) {
               return false;
            }

            var10000 = var1;
         }

         if (!var2) {
            if (var10000 < 0) {
               return false;
            }

            var10000 = var0;
         }

         if (!var2) {
            if (var10000 >= 15) {
               return false;
            }

            var10000 = var1;
         }

         return (boolean)(var2 ? (var10000 != 0) : var10000 < 15);
      }

      @Override
      public void render(GuiGraphicsExtractor var1, int var2, int var3) {
      int var24 = 0;
         boolean var4 = mz.Y;
         p0.t var10000 = this;
         if (!var4) {
            if (!this.f.i$Z()) {
               int var19 = this.y / 2;
               this.Z(var1, this.H, this.p, var19 - 4, this.x, true);
               this.Z(var1, this.H + var19, this.p, var19 - 4, this.x, false);
               return;
            }

            var10000 = this;
         }

         int var5 = var10000.G();
         int var6 = this.Z();
         int var7 = this.Y();
         int var8 = this.z();
         int var23 = var6;
         if (!var4) {
            var23 = var6 >= 5 ? 1 : 0;
         }

         int var9 = var23;
         hm.O(var1, this.H, this.p, var5, this.x, 5, -14999514);
         hx var10 = this.f.u();
         int var11 = this.f.X();
         byte var12 = 7;
         int var13 = 0;

         while (true) {
            if (var13 < 15) {
               var24 = 0;
               if (var4) {
                  break;
               }

               int var14 = 0;

               label99: {
                  while (var14 < 15) {
                     int var15 = var7 + var14 * var6;
                     int var16 = var8 + var13 * var6;
                     if (var4) {
                        break label99;
                     }

                     label110: {
                        label94: {
                           if (!var4) {
                              if (!var10.V(var14, var13)) {
                                 break label94;
                              }

                              qo.M(var1, var15, var16, var6, var6, var11);
                           }

                           if (!var4) {
                              break label110;
                           }
                        }

                        int var10003;
                        int var10004;
                        int var10005;
                        label111: {
                           var10003 = var6 - var9;
                           var10004 = var6 - var9;
                           var10005 = var14;
                           label85:
                           if (!var4) {
                              if (var14 == var12) {
                                 var10005 = var13;
                                 if (var4) {
                                    break label85;
                                 }

                                 if (var13 == var12) {
                                    var10005 = -12958899;
                                    break label111;
                                 }
                              }

                              var10005 = var14;
                           }

                           label77:
                           if (!var4) {
                              if (var10005 != var12) {
                                 var10005 = var13;
                                 if (var4) {
                                    break label77;
                                 }

                                 if (var13 != var12) {
                                    var10005 = -14275533;
                                    break label77;
                                 }
                              }

                              var10005 = -13880517;
                           }
                        }

                        qo.M(var1, var15, var16, var10003, var10004, var10005);
                     }

                     var14++;
                     if (var4) {
                        break;
                     }
                  }

                  var13++;
               }

               if (!var4) {
                  continue;
               }
            }

            var13 = this.L(var2);
            var24 = this.o(var3);
            break;
         }

         label59: {
            int var20 = var24;
            int var25 = var2;
            if (!var4) {
               if (var2 < 0) {
                  break label59;
               }

               var25 = (com.larpclient.DecompiledValues.integer(Q(var13, var20)));
            }

            if (var25 != 0) {
               qo.q(var1, var7 + var13 * var6 - 1, var8 + var20 * var6 - 1, var6 + 1, var6 + 1, -1056964609);
            }
         }

         String var21 = ri.m("Left click draws, right click erases", Math.max(1, var5 - 12), ri.r.d);
         ri.W(var1, var21, this.H + 6, var8 + 15 * var6 + 4, -6643287, ri.r.d);
         int var22 = this.H + var5 + 4;
         int var17 = this.l() - 4;
         int var18 = (this.x - 4) / 2;
         this.Z(var1, var22, this.p, var17, var18, true);
         this.Z(var1, var22, this.p + var18 + 4, var17, this.x - var18 - 4, false);
      }

      private void Z(GuiGraphicsExtractor var1, int var2, int var3, int var4, int var5, boolean var6) {
         boolean var10000 = mz.Y;
         double var8 = Math.min((var4 - 8) / 2.0, var5 / 2.0 - 15.0);
         boolean var7 = var10000;
         double var10 = Math.min(1.0, Math.max(1.0, var8) / wf.c());
         byte var10006 = (byte)(com.larpclient.DecompiledValues.byteValue(var6));
         if (!var7) {
            var10006 = (byte)(var6 != false ? -14999514 : -2762790);
         }

         hm.O(var1, var2, var3, var4, var5, 5, var10006);
         String var10001 = var6 != false ? "Dark" : "Light";
         int var10002 = var2 + 7;
         int var10003 = var3;
         byte var10004 = 6;
         if (!var7) {
            var10003 = var3 + 6;
            var10004 = (byte)(var6 != false ? -4472376 : -12433328);
         }

         ri.N(var1, var10001, var10002, var10003, var10004);
         var1.pose().pushMatrix();

         try {
            var1.pose().translate(var2 + var4 / 2.0F, var3 + var5 / 2.0F + 7.0F);
            var1.pose().scale((float)var10, (float)var10);
            wf.l(var1, 0, 0);
         } finally {
            var1.pose().popMatrix();
         }
      }

      @Override
      public boolean click(double var1, double var3, int var5) {
         boolean var6 = mz.Y;
         int var10000 = this.f.i();
         if (!var6) {
            label47:
            if (com.larpclient.DecompiledValues.bool(var10000)) {
               var10000 = var5;
               if (!var6) {
                  if (var5 > 1) {
                     break label47;
                  }

                  var10000 = this.L(var1);
               }

               int var7 = var10000;
               int var8 = this.o(var3);
               var10000 = var7;
               if (!var6) {
                  if (Q(var7, var8)) {
                     int var10001;
                     label33: {
                        label54: {
                           var10001 = var5;
                           if (!var6) {
                              if (var5 != 0) {
                                 break label54;
                              }

                              var10001 = (com.larpclient.DecompiledValues.integer(this.f.u().V(var7, var8)));
                           }

                           if (var6) {
                              break label33;
                           }

                           if (var10001 == 0) {
                              var10001 = 1;
                              break label33;
                           }
                        }

                        var10001 = 0;
                     }

                     this.b = com.larpclient.DecompiledValues.bool(var10001);
                     this.K = true;
                     this.h = var7;
                     this.m = var8;
                     this.f.P(var7, var8, this.b);
                     return true;
                  }

                  var10000 = 0;
               }

               return com.larpclient.DecompiledValues.bool(var10000);
            }

            var10000 = 0;
         }

         return com.larpclient.DecompiledValues.bool(var10000);
      }

      @Override
      public void drag(double var1, double var3) {
         boolean var5 = mz.Y;
         p0.t var10000 = this;
         if (!var5) {
            if (!this.K) {
               return;
            }

            var10000 = this;
         }

         if (!var5) {
            if (!var10000.f.i$Z()) {
               return;
            }

            var10000 = this;
         }

         int var6 = var10000.L(var1);
         int var7 = this.o(var3);
         int var8 = var6 - this.h;
         int var9 = var7 - this.m;
         int var10 = Math.max(Math.abs(var8), Math.abs(var9));
         int var11 = 1;

         while (true) {
            if (var11 <= var10) {
               int var12 = this.h + (int)Math.round((double)var8 * var11 / var10);
               int var13 = this.m + (int)Math.round((double)var9 * var11 / var10);
               if (var5) {
                  break;
               }

               if (!var5) {
                  if (Q(var12, var13)) {
                     this.f.P(var12, var13, this.b);
                  }

                  var11++;
               }

               if (!var5) {
                  continue;
               }
            }

            this.h = var6;
            this.m = var7;
            break;
         }
      }

      @Override
      public void release() {
         boolean var1 = mz.Y;
         p0.t var10000 = this;
         if (!var1) {
            if (!this.K) {
               return;
            }

            var10000 = this;
         }

         var10000.K = false;
         gw.C("Crosshair", "Drawing edited: {} cells filled", this.f.u().I());
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
