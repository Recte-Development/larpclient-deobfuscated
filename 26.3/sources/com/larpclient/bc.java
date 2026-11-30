package com.larpclient;

public final class bc {
   private bc.q S;
   private bc.n N;
   private int P;
   private int D;
   private int V;
   private boolean w;
   private boolean J;

   public boolean C(bc.q var1) {
      return this.S == var1;
   }

   public void z(bc.q var1, bc.n var2, int var3) {
      bc var11 = null;
      bc var7 = null;
      bc var9 = null;
      boolean var4;
      bc.n var5;
      label161: {
         label164: {
            var4 = qe.L;
            bc var10000 = this;
            if (!var4) {
               if (this.S == null) {
                  break label164;
               }

               var10000 = this;
            }

            if (!var4) {
               if (var10000.N.current()) {
                  var5 = this.N;
                  if (var4) {
                     break label161;
                  }

                  if (this.N.player() == var2.player()) {
                     break label164;
                  }
               }

               var10000 = this;
            }

            var10000.t();
         }

         var5 = var2;
      }

      label145: {
         int var6 = (com.larpclient.DecompiledValues.integer(var5.allowed()));
         if (!var4) {
            if (var6 == 0) {
               break label145;
            }

            var6 = var3;
         }

         if (var6 >= 0) {
            var7 = this;
            label138:
            if (!var4) {
               if (this.S != null) {
                  var7 = this;
                  if (var4) {
                     break label138;
                  }

                  if (this.S != var1) {
                     if (var1 != bc.q.w) {
                        return;
                     }

                     this.t();
                  }
               }

               var7 = this;
            }

            if (!var4) {
               if (var7.S != var1) {
                  var5 = var2;
                  if (!var4) {
                     if (var2.usingItem()) {
                        return;
                     }

                     var5 = var2;
                  }

                  if (!var4) {
                     if (var5.manualUse()) {
                        return;
                     }

                     var5 = var2;
                  }

                  if (!var4) {
                     if (!var5.usable(var3)) {
                        return;
                     }

                     this.S = var1;
                     this.N = var2;
                     this.P = var2.selected();
                     this.D = var3;
                     this.V = var2.tick();
                     this.w = this.J = false;
                     var2.select(this.D);
                     var5 = var2;
                  }

                  var5.holdUse(true);
                  return;
               }

               var7 = this;
            }

            label91:
            if (!var4) {
               if (!var7.N.manualUse()) {
                  var7 = this;
                  if (var4) {
                     break label91;
                  }

                  label95:
                  if (this.N.selected() == this.D) {
                     label126: {
                        label125: {
                           label124: {
                              label169: {
                                 label170: {
                                    var5 = this.N;
                                    if (!var4) {
                                       if (!this.N.usable(this.D)) {
                                          break label95;
                                       }

                                       var9 = this;
                                       if (var4) {
                                          break label170;
                                       }

                                       var5 = this.N;
                                    }

                                    if (var5.usingItem()) {
                                       this.w = true;
                                       if (!var4) {
                                          break label169;
                                       }
                                    }

                                    var9 = this;
                                 }

                                 if (var4) {
                                    break label126;
                                 }

                                 if (var9.w) {
                                    break label124;
                                 }

                                 int var10 = this.N.tick();
                                 if (!var4) {
                                    if (var10 - this.V >= 8) {
                                       break label124;
                                    }

                                    var11 = this;
                                    if (var4) {
                                       break label125;
                                    }

                                    var10 = (com.larpclient.DecompiledValues.integer(this.J));
                                 }

                                 if (var10 == 0) {
                                    this.J = this.N.startUnderScreen();
                                 }
                              }

                              var11 = this;
                              break label125;
                           }

                           var9 = this;
                           break label126;
                        }

                        var11.N.holdUse(true);
                        return;
                     }

                     var9.t();
                     return;
                  }
               }

               var7 = this;
            }

            var7.t();
            return;
         }
      }

      this.q(var1);
   }

   public void q(bc.q var1) {
      boolean var2 = qe.L;
      bc var10000 = this;
      if (!var2) {
         if (this.S != var1) {
            return;
         }

         var10000 = this;
      }

      var10000.t();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void t() {
      boolean var1;
      bc.n var2;
      int var3;
      int var4;
      bc.n var12;
      label121: {
         var2 = this.N;
         var3 = this.P;
         var1 = qe.L;
         var4 = this.D;
         this.S = null;
         this.N = null;
         if (!var1) {
            this.w = false;
            if (var2 == null) {
               return;
            }

            boolean var7 = false /* VF: Semaphore variable */;

            try {
               var7 = true;
               var12 = var2;
               if (var1) {
                  var7 = false;
                  break label121;
               }

               var2.releaseUse();
               var7 = false;
            } finally {
               if (var7) {
                  label123: {
                     var12 = var2;
                     if (!var1) {
                        if (!var2.current()) {
                           break label123;
                        }

                        var12 = var2;
                     }

                     if (!var1) {
                        if (var12.manualUse()) {
                           break label123;
                        }

                        var12 = var2;
                     }

                     if (!var1) {
                        if (var12.selected() != var4) {
                           break label123;
                        }

                        var12 = var2;
                     }

                     var12.select(var3);
                  }
               }
            }
         }

         if (!var2.current()) {
            return;
         }

         var12 = var2;
      }

      if (!var1) {
         if (var12.manualUse()) {
            return;
         }

         var12 = var2;
      }

      if (!var1) {
         if (var12.selected() != var4) {
            return;
         }

         var12 = var2;
      }

      var12.select(var3);
   }

   public interface n {
      Object player();

      int tick();

      boolean current();

      boolean allowed();

      int selected();

      void select(int var1);

      boolean usable(int var1);

      boolean usingItem();

      boolean manualUse();

      void holdUse(boolean var1);

      void releaseUse();

      boolean startUnderScreen();
   }

   public enum q {
      A(),
      w();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }
}
