package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.xf;
import com.larpclient.module.xp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class sz extends Module {
   private final xp t;
   private final xf X;
   private final kz m;
   private final com.larpclient.module.i a;
   private static sz C;
   private static List<Module> g;
   private static List<Module> b;
   private static  String[] c;
   private static  String[] d;

   public sz(final xp var1, final xf var2, final kz var3) {
      super(var1.getName(), b(24531, -26368), var1.getCategory(), -1);
      this.t = var1;
      this.X = var2;
      this.m = var3;
      ArrayList var4 = new ArrayList();
      var1.C().e().forEach(var1x -> var4.add("World: " + var1x));
      var2.H$i().e().forEach(var1x -> var4.add("Shader: " + var1x));
      this.a = new com.larpclient.module.i(b(24532, 21021), b(24538, -5391), b(24539, -10554), var4.toArray(String[]::new)) {
         private static  String[] c;
         private static  String[] d;

         public String getValue() {
            boolean var1x = mz.Y;
            String var10000 = sz.this.A();
            var var10001 = this;
            if (!var1x) {
               if (sz.this.A().equals("World")) {
                  return var10000 + ": " + var1.C().getValue();
               }

               var10001 = this;
            }

            return var10000 + ": " + var2.H().getValue();
         }

         @Override
         public String getModeLabel(String var1x) {
            boolean var10000 = mz.Y;
            String var3x = var1x.substring(var1x.indexOf(": ") + 2);
            boolean var2x = var10000;
            String var4x = var1x;
            if (!var2x) {
               var4x = var1x.startsWith("World:") ? var3x + " (Classic)" : var3x;
            }

            return var4x;
         }

         @Override
         public boolean isSearchable() {
            return true;
         }

         @Override
         public void setValue(String var1x) {
            boolean var2x = mz.Y;
            var var10000 = this;
            if (!var2x) {
               if (!this.acceptsValue(var1x)) {
                  throw new IllegalArgumentException("Unknown sky: " + var1x);
               }

               var10000 = this;
            }

            boolean var3x = sz.this.isEnabled();
            boolean var4x = var1x.startsWith("World:");
            (var4x ? var1.C() : var2.H()).setValue(var1x.substring(var1x.indexOf(": ") + 2));
            var3.V = var4x ? "World" : "Shader";
            if (!var2x) {
               if (var3x) {
                  sz.this.H(var4x);
               }

               gw.C("Sky", "Selected {}; enabled={}", var1x, var3x);
            }
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0, int var1x) { return ""; }
      };
   }

   private static com.larpclient.module.h X(String var0, Module var1) {
      com.larpclient.module.h var2 = new com.larpclient.module.h(var0, b(24534, 3633), var1.getKeyBind());
      var2.h(var1::setKeyBind);
      return var2;
   }

   private String A() {
      boolean var1 = mz.Y;
      sz var10000 = this;
      if (!var1) {
         if (this.t.isEnabled()) {
            this.m.V = b(24533, 27151);
            if (!var1) {
               return this.m.V;
            }
         }

         var10000 = this;
      }

      if (var1) {
         return var10000.m.V;
      }

      if (var10000.X.isEnabled()) {
         this.m.V = b(24536, -17988);
      }

      return this.m.V;
   }

   private void H(boolean var1) {
      boolean var2 = mz.Y;
      if (var1) {
         this.X.disable();
         this.t.enable();
         if (!var2) {
            return;
         }
      }

      this.t.disable();
      this.X.enable();
   }

   public com.larpclient.module.i A$comlarpclientmodulei() {
      return this.a;
   }

   public List<com.larpclient.module.p<?>> b() {
      return List.of(X(b(24528, -7786), this.t), X(b(24529, -27680), this.X));
   }

   public Module i() {
      boolean var1 = mz.Y;
      sz var10000 = this;
      if (!var1) {
         if (this.A().equals(b(24533, 27151))) {
            return this.t;
         }

         var10000 = this;
      }

      return var10000.X;
   }

   public List<com.larpclient.module.p<?>> A$Listcomlarpclientmodulep() {
      sz var4;
      label19: {
         boolean var1 = mz.Y;
         var4 = this;
         if (!var1) {
            if (this.A().equals(b(24533, 27151))) {
               var4 = this.t;
               break label19;
            }

            var4 = this;
         }

         var4 = var4.X;
      }

      Module var2 = var4;
      com.larpclient.module.i var3 = var2 == this.t ? this.t.C() : this.X.H$i();
      return var2.getSettings().stream().filter(var1x -> var1x != var3).toList();
   }

   @Override
   public String getDisplayName() {
      return b(24535, 31978);
   }

   @Override
   public boolean hasSettings() {
      return true;
   }

   @Override
   public List<com.larpclient.module.p<?>> getSettings() {
      ArrayList var1 = new ArrayList<>(this.t.getSettings());
      var1.addAll(this.X.getSettings());
      return var1;
   }

   @Override
   public boolean isEnabled() {
      boolean var1 = mz.Y;
      boolean var10000 = this.t.isEnabled();
      if (!var1) {
         if (!var10000) {
            var10000 = this.X.isEnabled();
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public boolean isOperational() {
      boolean var1 = mz.Y;
      boolean var10000 = this.t.isOperational();
      if (!var1) {
         if (!var10000) {
            var10000 = this.X.isOperational();
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public boolean isRuntimeActive() {
      boolean var1 = mz.Y;
      boolean var10000 = this.t.isRuntimeActive();
      if (!var1) {
         if (!var10000) {
            var10000 = this.X.isRuntimeActive();
            if (var1) {
               return var10000;
            }

            if (!var10000) {
               return false;
            }
         }

         var10000 = true;
      }

      return var10000;
   }

   @Override
   public void toggle() {
      boolean var1 = mz.Y;
      boolean var10001 = this.isEnabled();
      if (!var1) {
         var10001 = !var10001;
      }

      this.setEnabled(var10001);
   }

   @Override
   public void setEnabled(boolean var1) {
      boolean var2 = mz.Y;
      if (var1) {
         this.enable();
         if (!var2) {
            return;
         }
      }

      this.disable();
   }

   @Override
   public void enable() {
      this.H(this.A().equals(b(24530, 10106)));
   }

   @Override
   public void disable() {
      this.A();
      this.t.disable();
      this.X.disable();
   }

   public static List<Module> I(List<Module> var0, kz var1) {
      boolean var2;
      label112: {
         var2 = mz.Y;
         sz var10000 = C;
         if (!var2) {
            if (C == null) {
               break label112;
            }

            var10000 = C;
         }

         if (var10000.m == var1) {
            if (var2) {
               return g;
            }

            if (g.equals(var0)) {
               return b;
            }
         }
      }

      xp var3 = null;
      xf var4 = null;
      Iterator var5 = var0.iterator();

      while (true) {
         if (var5.hasNext()) {
            Module var6 = (Module)var5.next();
            if (var2) {
               break;
            }

            Module var13 = var6;
            if (!var2) {
               if (var6 instanceof xp var7) {
                  var3 = var7;
               }

               var13 = var6;
            }

            label95: {
               if (!var2) {
                  if (!(var13 instanceof xf)) {
                     break label95;
                  }

                  var13 = var6;
               }

               xf var10 = (xf)var13;
               var4 = var10;
            }

            if (!var2) {
               continue;
            }
         }

         if (var3 != null && var4 != null) {
            label83: {
               sz var14;
               var14 = C;
               label82:
               if (!var2) {
                  if (C != null) {
                     var14 = C;
                     if (var2) {
                        break label82;
                     }

                     if (C.t == var3) {
                        var14 = C;
                        if (var2) {
                           break label82;
                        }

                        if (C.X == var4) {
                           var14 = C;
                           if (var2) {
                              break label82;
                           }

                           if (C.m == var1) {
                              break label83;
                           }
                        }
                     }
                  }

                  var14 = new sz(var3, var4, var1);
               }

               C = var14;
            }

            ArrayList var8 = new ArrayList(var0.size() - 1);
            Iterator var9 = var0.iterator();

            while (true) {
               if (var9.hasNext()) {
                  Module var11 = (Module)var9.next();
                  if (var2) {
                     break;
                  }

                  label61: {
                     Module var15 = var11;
                     if (!var2) {
                        if (var11 == var3) {
                           var8.add(C);
                           if (!var2) {
                              break label61;
                           }
                        }

                        var15 = var11;
                     }

                     if (var15 != var4) {
                        var8.add(var11);
                     }
                  }

                  if (!var2) {
                     continue;
                  }
               }

               g = List.copyOf(var0);
               b = List.copyOf(var8);
               break;
            }

            return b;
         }
         break;
      }

      return var0;
   }

   public static Module M(Module var0, List<Module> var1, kz var2) {
      boolean var3 = mz.Y;
      Module var10000 = var0;
      if (!var3) {
         if (!(var0 instanceof xp)) {
            if (var3) {
               return var0;
            }

            if (!(var0 instanceof xf)) {
               return var0;
            }
         }

         var10000 = I(var1, var2).stream().filter(var0x -> var0x instanceof sz).findFirst().orElse(var0);
      }

      return var10000;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
