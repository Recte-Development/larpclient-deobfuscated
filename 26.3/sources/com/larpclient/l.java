package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.vl;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.CameraRenderState;

final class l {
   private static List<ah> C;
   private static  String[] a;
   private static  String[] b;

   static void T(List<Module> var0) {
      C = var0.stream().map(l::K).filter(Objects::nonNull).toList();
   }

   private static ah K(Module var0) {
      int var1 = gw.v;
      Module var10000 = var0;
      if (var1 == 0) {
         if (var0 instanceof ah var3) {
            return var3;
         }

         var10000 = var0;
      }

      if (var1 == 0) {
         if (!(var10000 instanceof vl)) {
            return null;
         }

         var10000 = var0;
      }

      vl var2 = (vl)var10000;
      return com.larpclient.module.w.C(var2);
   }

   static void w(Minecraft var0) {
      int var10000 = gw.v;
      Iterator var2 = C.iterator();
      int var1 = var10000;

      while (var2.hasNext()) {
         label19: {
            ah var3 = (ah)var2.next();
            ah var4 = var3;
            if (var1 == 0) {
               if (!F(var3)) {
                  break label19;
               }

               var4 = var3;
            }

            r2.z(var4.effectName(), () -> var3.tick(var0));
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   static void O(float var0, CameraRenderState var1) {
      int var10000 = gw.v;
      Iterator var3 = C.iterator();
      int var2 = var10000;

      while (var3.hasNext()) {
         label19: {
            ah var4 = (ah)var3.next();
            ah var5 = var4;
            if (var2 == 0) {
               if (!F(var4)) {
                  break label19;
               }

               var5 = var4;
            }

            r2.z(var5.effectName(), () -> {
               long var3x = q2.W();

               try {
                  var4.prepare(var0, var1);
               } finally {
                  q2.h(var4.effectName() + " preparation CPU", var3x);
               }
            });
         }

         if (var2 != 0) {
            break;
         }
      }
   }

   static void u(sd var0, boolean var1) {
      int var2 = gw.v;
      if (!var1 || k8.E != bk.z.s) {
         for (ah var4 : C) {
            label25: {
               ah var10000 = var4;
               if (var2 == 0) {
                  if (!F(var4)) {
                     break label25;
                  }

                  var10000 = var4;
               }

               r2.z(var10000.effectName(), () -> {
                  long var3 = q2.W();
                  boolean var7 = false /* VF: Semaphore variable */;

                  try {
                     var7 = true;
                     var4.render(var0, var1);
                     var7 = false;
                  } finally {
                     if (var7) {
                        var0.v(false);
                        var0.blend(((h0.q)null).m);
                        q2.h(var4.effectName() + (var1 ? " glow CPU" : " base CPU"), var3);
                     }
                  }

                  var0.v(false);
                  var0.blend(((h0.q)null).m);
                  q2.h(var4.effectName() + (var1 ? " glow CPU" : " base CPU"), var3);
               });
            }

            if (var2 != 0) {
               break;
            }
         }
      }
   }

   private static boolean F(ah var0) {
      int var1 = gw.v;
      ah var10000 = var0;
      if (var1 == 0) {
         if (var0 instanceof com.larpclient.module.w var3) {
            return var3.M();
         }

         var10000 = var0;
      }

      boolean var4 = var10000 instanceof Module;
      if (var1 == 0) {
         if (var4) {
            Module var2 = (Module)var0;
            boolean var5 = var2.isRuntimeActive();
            if (var1 != 0) {
               return var5;
            }

            if (!var5) {
               return false;
            }
         }

         var4 = true;
      }

      return var4;
   }

   static boolean b() {
      int var0 = gw.v;
      if (k8.E != bk.z.s) {
         boolean var10000 = C.stream().anyMatch(var0x -> {
            int var1 = gw.v;
            ah var10000x = var0x;
            if (var1 == 0) {
               if (!F(var0x)) {
                  return false;
               }

               var10000x = var0x;
            }

            if (var1 == 0) {
               if (r2.y(var10000x.effectName())) {
                  return false;
               }

               var10000x = var0x;
            }

            boolean var2 = var10000x.glowing();
            return var1 != 0 ? var2 : var2;
         });
         if (var0 != 0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   static boolean d() {
      int var0 = gw.v;
      if (k8.E != bk.z.s) {
         boolean var10000 = C.stream().anyMatch(var0x -> {
            int var1 = gw.v;
            ah var10000x = var0x;
            if (var1 == 0) {
               if (!F(var0x)) {
                  return false;
               }

               var10000x = var0x;
            }

            if (var1 == 0) {
               if (r2.y(var10000x.effectName())) {
                  return false;
               }

               var10000x = var0x;
            }

            boolean var2 = var10000x.soft();
            return var1 != 0 ? var2 : var2;
         });
         if (var0 != 0) {
            return var10000;
         }

         if (var10000) {
            return true;
         }
      }

      return false;
   }

   static void v() {
      int var10000 = gw.v;
      Iterator var1 = C.iterator();
      int var0 = var10000;

      while (var1.hasNext()) {
         ah var2 = (ah)var1.next();
         R(var2.effectName());
         if (var0 != 0) {
            break;
         }
      }
   }

   static void R(String var0) {
      int var10000 = gw.v;
      Iterator var2 = C.iterator();
      int var1 = var10000;

      while (var2.hasNext()) {
         ah var3 = (ah)var2.next();
         if (var1 == 0 && var3.effectName().equals(var0)) {
            try {
               var3.clear();
            } catch (RuntimeException var5) {
               gw.f("Render", "Effect cleanup failed: " + var0, var5);
            }
         }

         if (var1 != 0) {
            break;
         }
      }
   }

   private l() {
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
