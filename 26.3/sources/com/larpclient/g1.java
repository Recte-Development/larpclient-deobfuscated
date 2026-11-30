package com.larpclient;

import com.larpclient.module.Module;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.ToIntFunction;

public final class g1 {
   private Module[] E = new Module[0];
   private boolean[] b = new boolean[0];
   private Object C;
   private int X;
   private int M;
   private List<g1.n> k = List.of();

   public List<g1.n> I(List<Module> var1, Object var2, int var3, int var4, ToIntFunction<String> var5) {
      int var17 = 0;
      boolean var6;
      int var15;
      label99: {
         label102: {
            var6 = mz.Y;
            g1 var10000 = this;
            if (!var6) {
               if (this.C != var2) {
                  break label102;
               }

               var10000 = this;
            }

            var15 = var10000.X;
            if (var6) {
               break label99;
            }

            if (var10000.X == var3) {
               var15 = this.M;
               if (var6) {
                  break label99;
               }

               if (this.M == var4) {
                  var15 = this.E.length;
                  if (var6) {
                     break label99;
                  }

                  if (var15 == var1.size()) {
                     var15 = 0;
                     break label99;
                  }
               }
            }
         }

         var15 = 1;
      }

      label82: {
         int var7 = var15;
         var15 = var7;
         if (!var6) {
            if (var7 == 0) {
               int var8 = 0;

               while (var8 < this.E.length) {
                  Module var9 = (Module)var1.get(var8);
                  if (var6) {
                     break label82;
                  }

                  label75: {
                     if (!var6) {
                        label72: {
                           if (this.E[var8] == var9) {
                              var17 = (this.b[var8] ? 1 : 0);
                              if (var6) {
                                 break label72;
                              }

                              if (var17 == (var9.isEnabled() ? 1 : 0)) {
                                 break label75;
                              }
                           }

                           var17 = 1;
                        }

                        var7 = var17;
                     }

                     if (!var6) {
                        break;
                     }
                  }

                  var8++;
                  if (var6) {
                     break;
                  }
               }
            }

            var15 = var7;
         }

         if (var15 == 0) {
            return this.k;
         }
      }

      Module[] var13 = var1.toArray(Module[]::new);
      boolean[] var14 = new boolean[var13.length];
      ArrayList var10 = new ArrayList();
      int var11 = 0;

      while (true) {
         if (var11 < var13.length) {
            Module var12 = var13[var11];
            if (var6) {
               break;
            }

            if (!var6) {
               var14[var11] = var12.isEnabled();
               if (var14[var11]) {
                  var10.add(new g1.n(var12.getDisplayName(), var5.applyAsInt(var12.getDisplayName())));
               }

               var11++;
            }

            if (!var6) {
               continue;
            }
         }

         var10.sort(Comparator.comparingInt(g1.n::width).reversed().thenComparing(g1.n::name));
         this.k = List.copyOf(var10);
         this.E = var13;
         this.b = var14;
         this.C = var2;
         this.X = var3;
         this.M = var4;
         break;
      }

      return this.k;
   }

   public record n(String name, int width) {
   }
}
