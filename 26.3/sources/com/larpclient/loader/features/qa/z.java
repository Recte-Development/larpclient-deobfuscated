package com.larpclient.loader.features.qa;

import com.larpclient.bo;
import com.larpclient.loader.n2;
import java.util.ArrayDeque;
import java.util.Iterator;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class z implements n2 {
   private final ArrayDeque<Long> Z = new ArrayDeque<>();

   public void queue(long var1, int var3) {
      boolean var4 = p.D;

      z var10000;
      while (true) {
         if (this.Z.size() >= var3) {
            var10000 = this;
            if (var4 || var4) {
               break;
            }

            if (!this.Z.isEmpty()) {
               this.Z.removeFirst();
               if (!var4) {
                  continue;
               }
            }
         }

         var10000 = this;
         break;
      }

      var10000.Z.addLast(var1);
   }

   public void clear() {
      this.Z.clear();
   }

   public boolean idle() {
      return this.Z.isEmpty();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void draw(GuiGraphicsExtractor var1, double var2, double var4, long var6, double var8, int var10, double var11, int var13, double var14) {
      int var10000 = (p.D ? 1 : 0);
      this.A(var6, var8);
      boolean var16 = (boolean)(var10000 != 0);
      int var17 = var10 >>> 24;
      var10000 = (this.Z.isEmpty() ? 1 : 0);
      if (!var16) {
         if (var10000 != 0) {
            return;
         }

         var10000 = var17;
      }

      if (var10000 != 0) {
         double var18 = Math.hypot(var1.pose().m00(), var1.pose().m01()) * var14;
         int var20 = Math.max(1, var13 / 2);
         double var21 = 3.0 * var18;
         double var23 = var11 * var18;
         var1.pose().pushMatrix();
         boolean var39 = false /* VF: Semaphore variable */;

         try {
            var39 = true;
            var1.pose().translate((float)var2, (float)var4);
            var1.pose().scale((float)(1.0 / var18));
            Iterator var25 = this.Z.iterator();

            while (true) {
               if (var25.hasNext()) {
                  long var26 = (Long)var25.next();
                  double var28 = Math.clamp((var6 - var26) / var8, 0.0, 1.0);
                  if (var16) {
                     var39 = false;
                     return;
                  }

                  double var30 = 1.0 - Math.pow(1.0 - var28, 3.0);
                  int var32 = (int)Math.round(var17 * (1.0 - var28) * (1.0 - var28));
                  var10000 = var32;
                  if (!var16) {
                     if (var32 <= 0) {
                        continue;
                     }

                     var10000 = var32 << 24 | var10 & 16777215;
                  }

                  label108:
                  while (true) {
                     int var33 = var10000;
                     int var34 = (int)Math.round(var21 + (var23 - var21) * var30);
                     int var35 = 0;

                     while (true) {
                        if (var35 >= var20) {
                           break label108;
                        }

                        if (var16) {
                           var10000 = var34 | var35 & 2;
                           break;
                        }

                        int var36 = var34 - var35 * 2;
                        if (!var16) {
                           if (var36 < 2) {
                              break label108;
                           }

                           bo.M(var1, -var36, -var36, 2 * var36, 2 * var36, var36, var33);
                           var35++;
                        }

                        if (var16) {
                           break label108;
                        }
                     }
                  }

                  if (!var16) {
                     continue;
                  }

                  var39 = false;
                  break;
               }

               var39 = false;
               break;
            }
         } finally {
            if (var39) {
               var1.pose().popMatrix();
            }
         }

         var1.pose().popMatrix();
      }
   }

   private void A(long var1, double var3) {
      boolean var5 = p.D;

      while (!this.Z.isEmpty() && var1 - this.Z.peekFirst() >= var3) {
         this.Z.removeFirst();
         if (var5) {
            break;
         }
      }
   }
}
