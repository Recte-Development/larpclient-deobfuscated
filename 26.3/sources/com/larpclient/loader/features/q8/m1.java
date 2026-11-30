package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.pt;
import com.larpclient.q2;
import com.larpclient.loader.p9;
import com.larpclient.module.xp;
import com.mojang.blaze3d.pipeline.RenderTarget;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class m1 implements p9 {
   private final Set<String> c = new HashSet<>();
   private int E = -1;
   private boolean m;
   private final jx a = new jx();
   private final Map<String, js> S = new HashMap<>();
   private js k;
   private String s;
   private int B = -1;
   private double G = Double.NaN;
   private static  String[] b;
   private static  String[] d;

   public boolean available(String var1) {
      int var2 = __$h.e;
      byte var10000 = (byte)(this.m ? 1 : 0);
      if (var2 == 0) {
         if (!this.m) {
            if (var2 != 0) {
               return (this.E != 0);
            }

            if (this.E == com.larpclient.bk.U) {
               var10000 = (byte)(this.c.contains(var1) ? 1 : 0);
               if (var2 != 0) {
                  return (var10000 != 0);
               }

               if (var10000 != 0) {
                  return false;
               }
            }
         }

         var10000 = 1;
      }

      return (var10000 != 0);
   }

   public void requestRetry() {
      this.m = true;
   }

   public void beginFrame(boolean var1) {
      int var2;
      int var3;
      label33: {
         label32: {
            var2 = __$h.e;
            m1 var10000 = this;
            if (var2 == 0) {
               if (!this.m) {
                  var3 = this.E;
                  if (var2 != 0) {
                     break label33;
                  }

                  if (this.E == com.larpclient.bk.U) {
                     break label32;
                  }
               }

               this.c.clear();
               this.E = com.larpclient.bk.U;
               this.m = false;
               var10000 = this;
            }

            var10000.Y();
         }

         var3 = (var1 ? 1 : 0);
      }

      if (var3 == 0) {
         m1 var4 = this;
         if (var2 == 0) {
            if (this.k == null) {
               return;
            }

            var4 = this;
         }

         var4.close();
         gw.C("Sky", "Sky renderer disabled; GPU resources released", new Object[0]);
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean render(RenderTarget var1, xp var2) {
      com.larpclient.loader.features.q8.jx var21 = null;
      double var24 = 0;
      int var3 = __$h.e;
      int var10000 = (this.available(var2.Y()) ? 1 : 0);
      if (var3 == 0) {
         if (var10000 != 0) {
            long var4 = q2.W();
            boolean var12 = false /* VF: Semaphore variable */;

            boolean var8;
            short var25;
            label91: {
               boolean var7;
               try {
                  var12 = true;
                  var10000 = this.B;
                  if (var3 == 0) {
                     if (this.B != com.larpclient.bk.U) {
                        this.Y();
                     }

                     var10000 = (var2.Y().equals(this.s) ? 1 : 0);
                  }

                  if (var10000 == 0) {
                     m1 var20 = this;
                     if (var3 == 0) {
                        if (this.k != null) {
                           this.k.close();
                        }

                        this.G = Double.NaN;
                        this.s = var2.Y();
                        var20 = this;
                     }

                     var20.k = this.S.computeIfAbsent(this.s, var0 -> {
                        int var10000x;
                        String var2x = var0;
                        int var1x = __$h.e;
                        byte var3x = -1;
                        var10000x = var2x.hashCode();
                        label33:
                        if (var1x == 0) {
                           switch (var10000x) {
                              case 76007646:
                                 var10000x = (var2x.equals("Ocean") ? 1 : 0);
                                 if (var1x != 0) {
                                    break label33;
                                 }

                                 if (var10000x == 0) {
                                    break;
                                 }

                                 var3x = 0;
                                 if (var1x == 0) {
                                    break;
                                 }
                              case 772104268:
                                 var10000x = (var2x.equals("Israel Flag") ? 1 : 0);
                                 if (var1x != 0) {
                                    break label33;
                                 }

                                 if (var10000x != 0) {
                                    var3x = 1;
                                 }
                           }

                           var10000x = var3x;
                        }
                        return switch (var10000x) {
                           case 0 -> new mx();
                           case 1 -> new md();
                           default -> new mb();
                        };
                     });
                     gw.C("Sky", "Sky mode switched: {}; resource generation={}", new Object[]{this.s, this.B});
                  }

                  double var6;
                  label84: {
                     var6 = pt.S();
                     var21 = this.a;
                     double var23 = this.G;
                     if (var3 == 0) {
                        if (Double.isNaN(this.G)) {
                           var24 = 0.0;
                           break label84;
                        }

                        var23 = var6 - this.G;
                     }

                     var24 = Math.clamp(var23, 0.0, 0.1);
                  }

                  var21.f = var24;
                  var10000 = (short)26805;
                  this.G = var6;
                  var25 = -24238;
                  this.a.k = var1;
                  this.a.L = var2;
                  this.k.render(this.a);
                  var8 = true;
                  var12 = false;
                  break label91;
               } catch (RuntimeException | IOException var13) {
                  this.c.add(var2.Y());
                  this.E = com.larpclient.bk.U;
                  this.close();
                  gw.F("Sky", var2.Y() + " failed; using vanilla sky until F3+T or disable/enable; generation=" + this.B, var13);
                  var10000 = (short)26805;
                  var7 = false;
                  var25 = -24238;
                  var12 = false;
               } finally {
                  if (var12) {
                     this.a.k = null;
                     this.a.L = null;
                     q2.h("Sky", var4);
                  }
               }

               this.a.k = null;
               this.a.L = null;
               q2.h(a(var10000, var25), var4);
               return var7;
            }

            this.a.k = null;
            this.a.L = null;
            q2.h(a(var10000, var25), var4);
            return var8;
         }

         var10000 = 0;
      }

      return (var10000 != 0);
   }

   private void Y() {
      int var10000 = __$h.e;
      Iterator var2 = this.S.values().iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            js var3 = (js)var2.next();
            if (var1 != 0) {
               break;
            }

            var3.reload();
            if (var1 == 0) {
               continue;
            }
         }

         this.a.s.close();
         this.B = com.larpclient.bk.U;
         this.G = Double.NaN;
         break;
      }
   }

   public void close() {
      int var10000 = __$h.e;
      Iterator var2 = this.S.values().iterator();
      int var1 = var10000;

      while (true) {
         if (var2.hasNext()) {
            js var3 = (js)var2.next();
            var3.close();
            if (var1 != 0) {
               break;
            }

            if (var1 == 0) {
               continue;
            }
         }

         this.k = null;
         this.a.s.close();
         this.s = null;
         this.G = Double.NaN;
         break;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
