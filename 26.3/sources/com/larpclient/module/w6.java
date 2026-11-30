package com.larpclient.module;

import com.larpclient.ah;
import com.larpclient.gw;
import com.larpclient.hi;
import com.larpclient.r2;
import com.larpclient.sd;
import com.larpclient.loader.features.q8.ma;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.StagedVertexBuffer.ExecuteInfo;
import net.minecraft.client.renderer.entity.state.EndCrystalRenderState;
import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.world.phys.Vec3;

public final class w6 extends Module implements ah {
   private static w6 D;
   public static final String Y = "CrystalView";
   public static  List<String> b;
   public static  List<String> L;
   public static Map<String, String> g;
   public static  List<String> R;
   private static  boolean E;
   private static Supplier<com.larpclient.loader.k> Q;
   private static Supplier<com.larpclient.loader.k> u;
   private final com.larpclient.loader.k V;
   public final i f;
   public final i w;
   public final f T;
   public final f N;
   public final z a;
   public final z q;
   public final z O;
   public final com.larpclient.module.q K;
   public final com.larpclient.module.q J;
   public final com.larpclient.module.q r;
   public final i n;
   public final z z;
   public final z l;
   public final com.larpclient.module.q S;
   public final i v;
   public final z C;
   public final com.larpclient.module.q x;
   public final com.larpclient.module.q t;
   public final com.larpclient.module.q h;
   private static  String[] c;
   private static  String[] d;

   public w6() {
      super("Crystal View", "Shader end crystals with spawn and pop effects", Category.RENDER, -1);
      this.V = E ? null : new ma();
      this.f = this.addSetting(new i("Style", "Shapes replace the crystal model; the other styles shade the vanilla model", "Prism Gem", V()) {
         @Override
         public boolean acceptsValue(String var1) {
            boolean var2 = wm.h;
            boolean var10000 = w6.g.containsKey(var1);
            if (!var2) {
               if (!var10000) {
                  var10000 = super.acceptsValue(var1);
                  if (var2) {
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
         public void setValue(String var1) {
            super.setValue(w6.g.getOrDefault(var1, var1));
         }
      });
      this.w = this.addSetting(new i("Color Mode", "Crystal palette", "Theme", "Theme", "Custom", "Chroma"));
      this.T = this.addSetting(new f("Color", "Main crystal color", -8740105));
      this.N = this.addSetting(new f("Second Color", "Shading and depth color", -12756575));
      this.a = this.addSetting(new z("Size", "Shape size", 1.0, 0.5, 1.6, 0.05));
      this.q = this.addSetting(new z("Glow", "Halo and shell brightness", 1.0, 0.0, 2.0, 0.05));
      this.O = this.addSetting(new z("Spin Speed", "Shape rotation speed", 1.0, 0.0, 4.0, 0.1));
      this.K = this.addSetting(new com.larpclient.module.q("Bob", "Float up and down like the vanilla crystal", true));
      this.J = this.addSetting(new com.larpclient.module.q("Spawn Animation", "New crystals grow in instead of appearing at full size", true));
      this.r = this.addSetting(new com.larpclient.module.q("Pop Effect", "Show an effect when a crystal is destroyed", true));
      this.n = this.addSetting(new i("Pop Style", "Afterimage fades the crystal out; Explosion adds a burst", "Afterimage", "Afterimage", "Explosion"));
      this.z = this.addSetting(new z("Pop Duration", "Pop effect length in seconds", 0.7, 0.3, 1.5, 0.05));
      this.l = this.addSetting(new z("Pop Size", "Explosion burst size", 1.0, 0.5, 2.0, 0.05));
      this.S = this.addSetting(new com.larpclient.module.q("Ground Ring", "A ring on the ground under the burst", true));
      this.v = this.addSetting(new i("Pop Sound", "Sound when a crystal pops", "Shatter", R.toArray(String[]::new)));
      this.C = this.addSetting(new z("Volume", "Pop sound volume", 1.0, 0.1, 2.0, 0.05));
      this.x = this.addSetting(new com.larpclient.module.q("Mute Vanilla Boom", "Silence the explosion sound of a crystal you can see", false));
      this.t = this.addSetting(new com.larpclient.module.q("Hide Vanilla Particles", "Hide explosion particles where a crystal popped", true));
      this.h = this.addSetting(new com.larpclient.module.q("Through Walls", "Draw crystals over terrain", false));
      D = this;
      this.T.N(() -> this.w.b("Custom"));
      this.N.N(() -> this.w.b("Custom"));
      this.a.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = u(this.f.getValue());
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.O.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = u(this.f.getValue());
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.K.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = u(this.f.getValue());
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.n.N(this.r::getValue);
      this.z.N(this.r::getValue);
      this.l.N(() -> {
         boolean var1 = wm.h;
         w6 var10000 = this;
         if (!var1) {
            if (!this.r.getValue()) {
               return false;
            }

            var10000 = this;
         }

         boolean var2 = var10000.n.b("Explosion");
         return var1 ? var2 : var2;
      });
      this.S.N(() -> {
         boolean var1 = wm.h;
         w6 var10000 = this;
         if (!var1) {
            if (!this.r.getValue()) {
               return false;
            }

            var10000 = this;
         }

         boolean var2 = var10000.n.b("Explosion");
         return var1 ? var2 : var2;
      });
      this.C.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.v.b("None");
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.f.h(var0 -> gw.C("CrystalView", "Style: {}", var0));
   }

   private static String[] V() {
      ArrayList var0 = new ArrayList<>(b);
      var0.addAll(L);
      return var0.toArray(String[]::new);
   }

   public static w6 K() {
      return D;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.Z);
   }

   @Override
   public void onEnable() {
      boolean var1;
      label29: {
         boolean var10000 = wm.h;
         com.larpclient.loader.k var2 = this.N();
         var1 = var10000;
         com.larpclient.loader.k var3 = var2;
         if (!var1) {
            if (var2 == null) {
               break label29;
            }

            var3 = var2;
         }

         var3.enable();
      }

      String var4 = "CrystalView";
      String var10001 = "Active: {} ({}), pop {} {}";
      Object[] var10002 = new Object[]{this.f.getValue(), null, null, null};
      String var10005 = this.f.getValue();
      if (!var1) {
         var10005 = u(var10005) ? "vanilla model shell" : "replaces the model";
      }

      var10002[1] = var10005;
      Object var5 = this;
      if (!var1) {
         var5 = this.r.getValue() ? this.n.getValue() : "off";
      }

      var10002[2] = var5;
      var10002[3] = this.v.getValue();
      gw.C(var4, var10001, var10002);
   }

   @Override
   public void onDisable() {
      this.clear();
   }

   @Override
   public String effectName() {
      return "CrystalView";
   }

   @Override
   public void tick(Minecraft var1) {
   }

   @Override
   public boolean glowing() {
      return false;
   }

   @Override
   public void clear() {
      boolean var10000 = wm.h;
      com.larpclient.loader.k var2 = this.N();
      boolean var1 = var10000;
      com.larpclient.loader.k var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.clear();
   }

   @Override
   public void reload() {
      boolean var10000 = wm.h;
      com.larpclient.loader.k var2 = this.N();
      boolean var1 = var10000;
      com.larpclient.loader.k var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.reload();
   }

   @Override
   public void prepare(float var1, CameraRenderState var2) {
      boolean var3 = wm.h;
      Minecraft var4 = getMc();
      if (!var3) {
         if (var4.level != null && var4.player != null) {
            com.larpclient.loader.k var5 = this.s();
            com.larpclient.loader.k var10000 = var5;
            if (!var3) {
               if (var5 == null) {
                  return;
               }

               var10000 = var5;
            }

            var10000.prepare(this, var1, var2);
            return;
         }

         this.clear();
      }
   }

   @Override
   public void render(sd var1, boolean var2) {
      boolean var10000 = wm.h;
      com.larpclient.loader.k var4 = this.s();
      boolean var3 = var10000;
      com.larpclient.loader.k var5 = var4;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         var5 = var4;
      }

      var5.render(this, var1, var2);
   }

   public static boolean B(PreparedRenderType var0, ExecuteInfo var1) {
      boolean var2;
      com.larpclient.loader.k var5;
      label33: {
         w6 var3 = D;
         var2 = wm.h;
         w6 var10000 = var3;
         if (!var2) {
            if (var3 == null) {
               var5 = null;
               break label33;
            }

            var10000 = var3;
         }

         var5 = var10000.N();
      }

      com.larpclient.loader.k var4 = var5;
      var5 = var4;
      if (!var2) {
         if (var4 == null) {
            return false;
         }

         var5 = var4;
      }

      boolean var7 = var5.drawGroup(var0, var1);
      return var2 ? var7 : var7;
   }

   public static boolean g(Object var0) {
      boolean var10 = false;
      boolean var1;
      w6 var2;
      Object var7;
      label107: {
         var2 = D;
         var1 = wm.h;
         w6 var10000 = var2;
         if (!var1) {
            if (var2 == null) {
               return false;
            }

            var10000 = var2;
         }

         boolean var6 = var10000.isRuntimeActive();
         if (var1) {
            return var6;
         }

         if (var6) {
            boolean var13 = u(var2.f.getValue());
            if (var1) {
               return var13;
            }

            if (!var13) {
               var7 = "CrystalView";
               if (var1) {
                  break label107;
               }

               if (r2.k((String)var7)) {
                  var7 = var0;
                  break label107;
               }
            }
         }

         return false;
      }

      boolean var8 = var7 instanceof EndCrystalRenderState;
      if (!var1) {
         label62:
         if (var8) {
            EndCrystalRenderState var3 = (EndCrystalRenderState)var0;
            Z var9 = var3;
            if (!var1) {
               if (var3.beamOffset != null) {
                  break label62;
               }

               var9 = (Z)var0;
            }

            var9 = var9 instanceof hi;
            if (!var1) {
               if (var10) {
                  hi var4 = (hi)var0;
                  if (!var1) {
                     com.larpclient.loader.k var5 = var2.N();
                     com.larpclient.loader.k var11 = var5;
                     if (!var1) {
                        if (var5 == null) {
                           return false;
                        }

                        var11 = var5;
                     }

                     boolean var12 = var11.showsShape(var4.larpCrystalId());
                     if (var1) {
                        return var12;
                     }

                     if (var12) {
                        return true;
                     }

                     return false;
                  }
               }

               var10 = false;
            }

            return var10;
         }

         var8 = false;
      }

      return var8;
   }

   public static void W(Vec3 var0) {
      w6 var2 = D;
      boolean var1 = wm.h;
      w6 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var10000 = var2;
      }

      if (var10000.isRuntimeActive() && var0 != null) {
         com.larpclient.loader.k var3 = var2.s();
         com.larpclient.loader.k var4 = var3;
         if (!var1) {
            if (var3 == null) {
               return;
            }

            var4 = var3;
         }

         var4.explosion(var0);
      }
   }

   public static boolean W(SoundInstance var0) {
      w6 var2 = D;
      boolean var1 = wm.h;
      w6 var10000 = var2;
      if (!var1) {
         if (var2 == null) {
            return false;
         }

         var10000 = var2;
      }

      boolean var3 = var10000.isRuntimeActive();
      if (var1) {
         return var3;
      }

      if (var3) {
         boolean var5 = var2.x.getValue();
         if (var1) {
            return var5;
         }

         if (var5 && var0 != null) {
            boolean var4 = "entity.generic.explode".equals(var0.getIdentifier().getPath());
            if (!var1) {
               if (!var4) {
                  return false;
               }

               var4 = var2.Y(var0.getX(), var0.getY(), var0.getZ());
            }

            if (var1) {
               return var4;
            }

            if (var4) {
               return true;
            }

            return false;
         }
      }

      return false;
   }

   public static boolean g(String var0, double var1, double var3, double var5) {
      int var13 = 0;
      boolean var7;
      w6 var8;
      String var12;
      label105: {
         var8 = D;
         var7 = wm.h;
         w6 var10000 = var8;
         if (!var7) {
            if (var8 == null) {
               return false;
            }

            var10000 = var8;
         }

         boolean var11 = var10000.isRuntimeActive();
         if (var7) {
            return var11;
         }

         if (var11) {
            boolean var14 = var8.t.getValue();
            if (var7) {
               return var14;
            }

            if (var14) {
               var12 = var0;
               if (var7) {
                  break label105;
               }

               if (var0 != null) {
                  var12 = var0;
                  break label105;
               }
            }
         }

         return false;
      }

      String var9 = var12;
      byte var10 = -1;
      var13 = var9.hashCode();
      label71:
      if (!var7) {
         switch (var13) {
            case 333722389:
               var13 = (byte)(var9.equals("explosion") ? 1 : 0);
               if (var7) {
                  break label71;
               }

               if (var13 == 0) {
                  break;
               }

               var10 = 0;
               if (!var7) {
                  break;
               }
            case -419319740:
               var13 = (byte)(var9.equals("explosion_emitter") ? 1 : 0);
               if (var7) {
                  break label71;
               }

               if (var13 == 0) {
                  break;
               }

               var10 = 1;
               if (!var7) {
                  break;
               }
            case 3446806:
               var13 = (byte)(var9.equals("poof") ? 1 : 0);
               if (var7) {
                  break label71;
               }

               if (var13 == 0) {
                  break;
               }

               var10 = 2;
               if (!var7) {
                  break;
               }
            case 109562223:
               var13 = (byte)(var9.equals("smoke") ? 1 : 0);
               if (var7) {
                  break label71;
               }

               if (var13 == 0) {
                  break;
               }

               var10 = 3;
               if (!var7) {
                  break;
               }
            case -1176809621:
               var13 = (byte)(var9.equals("large_smoke") ? 1 : 0);
               if (var7) {
                  break label71;
               }

               if (var13 != 0) {
                  var10 = 4;
               }
         }

         var13 = var10;
      }

      if (!var7) {
         switch (var13) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
               var13 = (byte)(var8.Y(var1, var3, var5) ? 1 : 0);
               break;
            default:
               var13 = 0;
         }
      }

      return (boolean)(var13 != 0);
   }

   private boolean Y(double var1, double var3, double var5) {
      boolean var10000 = wm.h;
      com.larpclient.loader.k var8 = this.N();
      boolean var7 = var10000;
      com.larpclient.loader.k var9 = var8;
      if (!var7) {
         if (var8 == null) {
            return false;
         }

         var9 = var8;
      }

      var10000 = var9.nearCrystal(var1, var3, var5);
      return var7 ? var10000 : var10000;
   }

   private com.larpclient.loader.k s() {
      boolean var1 = wm.h;
      com.larpclient.loader.k var2;
      if (E) {
         var2 = Q;
         if (!var1) {
            if (Q == null) {
               return null;
            }

            var2 = Q.get();
         }

         var2 = var2;
      } else {
         var2 = this.V;
      }

      return var2;
   }

   private com.larpclient.loader.k N() {
      boolean var1 = wm.h;
      com.larpclient.loader.k var2;
      if (E) {
         var2 = u;
         if (!var1) {
            if (u == null) {
               return null;
            }

            var2 = u.get();
         }

         var2 = var2;
      } else {
         var2 = this.V;
      }

      return var2;
   }

   public static void G(Supplier<com.larpclient.loader.k> var0, Supplier<com.larpclient.loader.k> var1) {
      if (!E) {
         throw new IllegalStateException("The streamed Crystal View host requires its bootstrap marker");
      }

      Q = Objects.requireNonNull(var0);
      u = Objects.requireNonNull(var1);
   }

   public static boolean u(String var0) {
      return L.contains(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
