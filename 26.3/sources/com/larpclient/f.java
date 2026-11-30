package com.larpclient;

import com.larpclient.mixin.audio.ChannelSourceAccessor;
import com.larpclient.module.Module;
import com.mojang.blaze3d.audio.Channel;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.ChannelAccess.ChannelHandle;
import net.minecraft.sounds.SoundSource;
public final class f {
   static final float K = 7.943F;
   private static volatile boolean U;
   private static volatile boolean N;
   private static volatile int f;
   private static int n;
   private static int g;
   private static int x;
   private static int G;
   private static  Set<Integer> o;
   private static volatile f.c E;
   private static boolean e;
   public static boolean B;
   private static  String[] a;
   private static  String[] b;

   private f() {
   }

   public static boolean R() {
      return N;
   }

   public static double s() {
      return a(f);
   }

   static double Y(int var0) {
      return Math.pow(7.943F, var0);
   }

   static float v(double var0, int var2) {
      boolean var3 = B;
      double var10000 = var0;
      if (!var3) {
         if (!(var0 > 0.0)) {
            return 0.0F;
         }

         var10000 = Math.pow(10.0, var0 / 20.0) - 1.0;
      }

      double var4 = var10000;
      return (float)Math.clamp(var4 / Y(var2), 0.0, 1.0);
   }

   static double a(int var0) {
      return 20.0 * Math.log10(1.0 + Y(var0));
   }

   static float K(double var0) {
      return (float)Math.clamp(var0 * 4.0, 200.0, 3000.0);
   }

   public static void J(long var0) {
      String var10 = null;
      String var9 = null;
      U = false;
      int var10000 = (com.larpclient.DecompiledValues.integer(B));
      N = false;
      boolean var2 = com.larpclient.DecompiledValues.bool(var10000);
      o.clear();
      E = null;

      try {
         ALCapabilities var3 = AL.getCapabilities();
         int var4 = ALC10.alcGetInteger(var0, 131075);
         if (!var2) {
            label52:
            if (var3.ALC_EXT_EFX) {
               char var10001;
               label70: {
                  var10000 = var4;
                  if (!var2) {
                     if (var4 < 1) {
                        break label52;
                     }

                     AL10.alGetError();
                     n = EXTEfx.alGenEffects();
                     EXTEfx.alEffecti(n, 32769, 12);
                     G = EXTEfx.alGenFilters();
                     var10000 = G;
                     var10001 = '老';
                     if (var2) {
                        break label70;
                     }

                     EXTEfx.alFilteri(G, 32769, 1);
                     EXTEfx.alFilterf(G, 1, 1.0F);
                     EXTEfx.alFilterf(G, 2, 0.0F);
                     g = EXTEfx.alGenAuxiliaryEffectSlots();
                     x = g;
                     f = 1;
                     var10000 = var3.AL_SOFT_effect_target;
                  }

                  if (var10000 != 0) {
                     x = EXTEfx.alGenAuxiliaryEffectSlots();
                     EXTEfx.alAuxiliaryEffectSloti(g, 6556, x);
                     f = 2;
                  }

                  var10000 = x;
                  var10001 = 2;
               }

               Object[] var10002;
               label72: {
                  EXTEfx.alAuxiliaryEffectSlotf(var10000, var10001, 0.0F);
                  int var5 = AL10.alGetError();
                  if (!var2) {
                     if (var5 != 0) {
                        N = true;
                        gw.b("BassBooster", "Creating the equalizer failed with OpenAL error {}; Bass Booster stays silent", var5);
                        p();
                        return;
                     }

                     U = true;
                     var9 = "BassBooster";
                     var10 = "Equalizer ready ({} auxiliary sends, {} stages, up to {} dB)";
                     var10002 = new Object[]{var4, f, null};
                     if (var2) {
                        break label72;
                     }

                     var10002[2] = String.format(Locale.ROOT, "%.1f", a(f));
                     gw.C(var9, var10, var10002);
                  }

                  if (f >= 2) {
                     return;
                  }

                  var9 = "BassBooster";
                  var10 = "OpenAL cannot chain effect slots here; one stage limits the boost";
                  var10002 = new Object[0];
               }

               gw.b(var9, var10, var10002);
               return;
            }

            N = true;
            gw.b("BassBooster", "Audio device has no EFX auxiliary sends (EFX {}, sends {}); Bass Booster stays silent", var3.ALC_EXT_EFX, var4);
         }
      } catch (RuntimeException | LinkageError var6) {
         N = true;
         gw.F("BassBooster", "Equalizer setup failed; Bass Booster stays silent", var6);
      }
   }

   public static void L() {
      boolean var0;
      label22: {
         boolean var1 = U;
         var0 = B;
         U = false;
         if (!var0) {
            o.clear();
            E = null;
            if (!var1) {
               break label22;
            }

            p();
         }

         gw.a("BassBooster", "Equalizer released with the OpenAL context");
      }

      if (Module.Z) {
         B = !var0;
      }
   }

   private static void p() {
      boolean var0 = B;

      try {
         int var10000 = g;
         if (!var0) {
            if (g != 0) {
               EXTEfx.alDeleteAuxiliaryEffectSlots(g);
            }

            var10000 = x;
         }

         label46:
         if (!var0) {
            if (var10000 != 0) {
               var10000 = x;
               if (var0) {
                  break label46;
               }

               if (x != g) {
                  EXTEfx.alDeleteAuxiliaryEffectSlots(x);
               }
            }

            var10000 = n;
         }

         if (!var0) {
            if (var10000 != 0) {
               EXTEfx.alDeleteEffects(n);
            }

            var10000 = G;
         }

         if (!var0) {
            if (var10000 != 0) {
               EXTEfx.alDeleteFilters(G);
            }

            AL10.alGetError();
         }
      } catch (RuntimeException | LinkageError var2) {
         gw.f("BassBooster", "Equalizer cleanup failed", var2);
      }

      G = 0;
      n = 0;
      x = 0;
      g = 0;
   }

   public static void w(f.c var0, Executor var1, Map<SoundInstance, ChannelHandle> var2) {
      boolean var13 = false;
      boolean var3;
      f.c var8;
      label117: {
         var3 = B;
         boolean var10000 = U;
         if (!var3) {
            if (!U) {
               return;
            }

            var8 = var0;
            if (var3) {
               break label117;
            }

            var10000 = Objects.equals(var0, E);
         }

         if (var10000) {
            return;
         }

         var8 = E;
      }

      label101: {
         f.c var4;
         label119: {
            label99: {
               label120: {
                  label121: {
                     var4 = var8;
                     var8 = var0;
                     if (!var3) {
                        E = var0;
                        var1.execute(() -> S(var0));
                        if (var4 == null) {
                           break label121;
                        }

                        var8 = var0;
                     }

                     if (!var3) {
                        if (var8 == null) {
                           break label121;
                        }

                        var8 = var4;
                     }

                     boolean var10 = var8.music;
                     if (!var3) {
                        if (var8.music != var0.music) {
                           break label121;
                        }

                        var10 = var4.game;
                     }

                     if (!var3) {
                        if (var10 != var0.game) {
                           break label121;
                        }

                        var8 = var4;
                        if (var3) {
                           break label99;
                        }

                        var10 = var4.menu;
                     }

                     if (var10 == var0.menu) {
                        break label120;
                     }
                  }

                  for (Entry var6 : var2.entrySet()) {
                     if (var3) {
                        break label119;
                     }

                     label71: {
                        label124: {
                           var8 = var0;
                           if (!var3) {
                              if (var0 == null) {
                                 break label124;
                              }

                              var8 = var0;
                           }

                           var13 = var8.covers(((SoundInstance)var6.getKey()).getSource());
                           if (var3) {
                              break label71;
                           }

                           if (var13) {
                              var13 = true;
                              break label71;
                           }
                        }

                        var13 = false;
                     }

                     boolean var7 = var13;
                     ((ChannelHandle)var6.getValue()).execute(var1x -> F(var1x, var7));
                     if (var3) {
                        break;
                     }
                  }
               }

               var8 = var0;
            }

            if (var3) {
               break label101;
            }

            if (var8 == null) {
               gw.C("BassBooster", "Bass boost off");
               if (!var3) {
                  return;
               }
            }
         }

         var8 = var4;
      }

      if (var8 == null) {
         gw.C("BassBooster", "Bass boost on: {} dB below {} Hz", var0.boostDb, var0.frequency);
      }
   }

   public static void R(SoundInstance var0, ChannelHandle var1) {
      boolean var2 = B;
      if (U) {
         boolean var5;
         label39: {
            label43: {
               f.c var3 = E;
               f.c var10000 = var3;
               if (!var2) {
                  if (var3 == null) {
                     break label43;
                  }

                  var10000 = var3;
               }

               var5 = var10000.covers(var0.getSource());
               if (var2) {
                  break label39;
               }

               if (var5) {
                  var5 = true;
                  break label39;
               }
            }

            var5 = false;
         }

         boolean var4;
         label27: {
            var4 = var5;
            var5 = var4;
            if (!var2) {
               if (var4) {
                  break label27;
               }

               var5 = o.isEmpty();
            }

            if (var5) {
               return;
            }
         }

         var1.execute(var1x -> F(var1x, var4));
      }
   }

   private static void S(f.c var0) {
      boolean var1 = B;
      if (U) {
         int var3;
         label35: {
            label39: {
               f.c var10000 = var0;
               if (!var1) {
                  if (var0 == null) {
                     break label39;
                  }

                  var10000 = var0;
               }

               float var2 = (float)Math.clamp(var10000.frequency, 50.0, 800.0);
               EXTEfx.alEffectf(n, 1, 7.943F);
               EXTEfx.alEffectf(n, 2, var2);
               var3 = n;
               if (var1) {
                  break label35;
               }

               EXTEfx.alEffectf(n, 3, 0.126F);
               EXTEfx.alEffectf(n, 4, K(var0.frequency));
               EXTEfx.alEffectf(n, 5, 1.0F);
               EXTEfx.alEffectf(n, 6, 0.126F);
               EXTEfx.alEffectf(n, 7, 3000.0F);
               EXTEfx.alEffectf(n, 8, 1.0F);
               EXTEfx.alEffectf(n, 9, 0.126F);
               EXTEfx.alEffectf(n, 10, 4000.0F);
               EXTEfx.alAuxiliaryEffectSloti(g, 1, n);
               if (x != g) {
                  EXTEfx.alAuxiliaryEffectSloti(x, 1, n);
               }
            }

            var3 = x;
         }

         float var4;
         label25: {
            f.c var10002 = var0;
            if (!var1) {
               if (var0 == null) {
                  var4 = 0.0F;
                  break label25;
               }

               var10002 = var0;
            }

            var4 = v(var10002.boostDb, f);
         }

         EXTEfx.alAuxiliaryEffectSlotf(var3, 2, var4);
         W("retune");
      }
   }

   private static void F(Channel var0, boolean var1) {
      boolean var2 = B;
      int var10000 = (com.larpclient.DecompiledValues.integer(U));
      if (!var2) {
         if (!U) {
            return;
         }

         var10000 = ((ChannelSourceAccessor)var0).larp();
      }

      label38: {
         int var3 = var10000;
         var10000 = (com.larpclient.DecompiledValues.integer(var1));
         if (!var2) {
            if (var1 != false) {
               o.add(var3);
               AL11.alSource3i(var3, 131078, g, 0, G);
               AL10.alSourcef(var3, 131080, AL10.alGetSourcef(var3, 4129));
               if (!var2) {
                  break label38;
               }
            }

            var10000 = (com.larpclient.DecompiledValues.integer(o.remove(var3)));
         }

         if (!var2) {
            if (var10000 == 0) {
               return;
            }

            AL11.alSource3i(var3, 131078, 0, 0, 0);
            var10000 = var3;
         }

         AL10.alSourcef(var10000, 131080, 0.0F);
         if (var2) {
            return;
         }
      }

      W("source send");
   }

   private static void W(String var0) {
      int var10000 = (com.larpclient.DecompiledValues.integer(B));
      int var2 = AL10.alGetError();
      boolean var1 = com.larpclient.DecompiledValues.bool(var10000);
      var10000 = var2;
      if (!var1) {
         if (var2 == 0) {
            return;
         }

         var10000 = (com.larpclient.DecompiledValues.integer(e));
      }

      if (!var1) {
         if (var10000 != 0) {
            return;
         }

         var10000 = 1;
      }

      e = com.larpclient.DecompiledValues.bool(var10000);
      gw.b("BassBooster", "OpenAL error {} during {}; later errors are not logged", var2, var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record c(double boostDb, double frequency, boolean music, boolean game, boolean menu) {
      public c(double boostDb, double frequency, boolean music, boolean game, boolean menu) {
         boolean var10000 = com.larpclient.f.B;
         
         this.boostDb = boostDb;
         this.frequency = frequency;
         boolean var8 = var10000;
         this.music = music;
         this.game = game;
         this.menu = menu;
         if (var8) {
            Module.Z = !Module.Z;
         }
      }

      public boolean covers(SoundSource var1) {
         boolean var2 = com.larpclient.f.B;
         boolean var10000 = false;
         if (!var2) {
            switch (var1) {
               case MUSIC:
               case RECORDS:
                  var10000 = this.music;
                  break;
               case UI:
                  var10000 = this.menu;
                  break;
               default:
                  var10000 = this.game;
            }
         }

         return var10000;
      }
   }

   // Optional native API unavailable in the keyless compile classpath.
   public static class AL { public static ALCapabilities getCapabilities(Object... args) {return new ALCapabilities();}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class AL10 { public static <T> T alGetError(Object... args) {return null;}
public static <T> T alGetSourcef(Object... args) {return null;}
public static <T> T alSourcef(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class AL11 { public static <T> T alSource3i(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class ALC10 { public static <T> T alcGetInteger(Object... args) {return null;}
 }

   // Optional native API unavailable in the keyless compile classpath.
   public static class ALCapabilities { public boolean ALC_EXT_EFX=false; }

   // Optional native API unavailable in the keyless compile classpath.
   public static class EXTEfx { public static <T> T alAuxiliaryEffectSlotf(Object... args) {return null;}
public static <T> T alAuxiliaryEffectSloti(Object... args) {return null;}
public static <T> T alDeleteAuxiliaryEffectSlots(Object... args) {return null;}
public static <T> T alDeleteEffects(Object... args) {return null;}
public static <T> T alDeleteFilters(Object... args) {return null;}
public static <T> T alEffectf(Object... args) {return null;}
public static <T> T alEffecti(Object... args) {return null;}
public static <T> T alFilterf(Object... args) {return null;}
public static <T> T alFilteri(Object... args) {return null;}
public static <T> T alGenAuxiliaryEffectSlots(Object... args) {return null;}
public static <T> T alGenEffects(Object... args) {return null;}
public static <T> T alGenFilters(Object... args) {return null;}
 }
}
