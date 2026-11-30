package com.larpclient.module;

import com.larpclient.a6;
import com.larpclient.gw;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.resources.sounds.Sound;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance.Attenuation;
import net.minecraft.client.sounds.SoundEngine.PlayResult;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public final class xl extends Module {
   private static xl W;
   public static  String[] t;
   private static  String j;
   private final i i = this.addSetting(K("Sound", "Choose the hit sound", "Attack Crit", y(false)));
   private final z k = this.addSetting(new z("Volume", "Custom hit sound loudness; 0% is silent, 100% is original volume, 200% boosts playback. Players and Master sliders also apply", 1.0, 0.0, 2.0, 0.05) {
      @Override
      public String getEditValueAsString() {
         return Long.toString(Math.round(this.getValue() * 100.0));
      }

      @Override
      public String getValueAsString() {
         return this.getEditValueAsString() + "%";
      }

      @Override
      public void setFromEditString(String var1) {
         this.Q(Double.parseDouble(var1.trim().replace("%", "")) / 100.0);
      }
   });
   private final z r = this.addSetting(new z("Pitch", "1 is the original sound; lower is deeper and higher is brighter", 1.0, 0.5, 2.0, 0.05));
   private final com.larpclient.module.q p = this.addSetting(new com.larpclient.module.q("Mob Sounds", "Also play hit sounds for mobs and other non-player entities", true));
   private final com.larpclient.module.q y = this.addSetting(new com.larpclient.module.q("Mute normal hit sounds", "Mute vanilla attack impacts, critical hits and sweeps locally; other sounds stay audible", true));
   private static  Set<Identifier> d;
   private final z F = this.addSetting(new z("Pitch Random", "Random pitch variation around the chosen pitch", 0.0, 0.0, 1.0, 0.05));
   private final com.larpclient.module.q c = this.addSetting(new com.larpclient.module.q("Only Players", "Play feedback only for player targets", false));
   private final com.larpclient.module.q S = this.addSetting(new com.larpclient.module.q("Only Crit", "Play feedback only for critical attacks", false));
   private final com.larpclient.module.q N = this.addSetting(new com.larpclient.module.q("Random Sound", "Choose a random sound on each hit", false));
   private final i E = this.addSetting(K("Second Sound", "Layer an additional hit sound", "None", y(true)));
   private SimpleSoundInstance z;
   private long q;
   private SimpleSoundInstance a;
   private ClientLevel f;
   private LocalPlayer K;
   private int s = Integer.MIN_VALUE;
   private boolean V;
   private boolean C;
   private static  String[] b;
   private static  String[] e;

   private static String[] y(boolean var0) {
      boolean var10000 = wm.h;
      ArrayList var2 = new ArrayList<>(List.of(t));
      boolean var1 = var10000;
      if (!var1) {
         if (var0) {
            var2.addFirst("None");
            if (!var1) {
               return var2.toArray(String[]::new);
            }
         }

         var2.addAll(List.of("Glass", "Round Hit", "Crisp Tick"));
      }

      return var2.toArray(String[]::new);
   }

   private static i K(String var0, String var1, String var2, String[] var3) {
      return new i(var0, var1, var2, var3) {
         private static  String[] c;
         private static  String[] d;

         @Override
         public boolean acceptsValue(String var1) {
            boolean var2x = wm.h;
            boolean var10000 = a(26582, 24212).equals(var1);
            if (!var2x) {
               if (!var10000) {
                  var10000 = super.acceptsValue(var1);
                  if (var2x) {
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
            boolean var2x = wm.h;
            String var10001 = "Impact";
            if (!var2x) {
               var10001 = var10001.equals(var1) ? "Rust Headshot" : var1;
            }

            super.setValue(var10001);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         static { /* Obfuscated string initialization removed. */ }

         private static String a(int var0x, int var1x) { return ""; }
      };
   }

   public xl() {
      super("Hit Sounds", "Plays your own sounds when you hit something", Category.VISUALS, -1);
      W = this;
      this.p.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.c.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.i.N(() -> {
         boolean var1 = wm.h;
         boolean var10000 = this.N.getValue();
         if (!var1) {
            var10000 = !var10000;
         }

         return var10000;
      });
      this.y.h(var0 -> gw.C("HitSounds", "Vanilla attack sounds muted: {}", var0));
      this.i.h(var0 -> gw.C("HitSounds", "Sound selected: {}", var0));
   }

   public static xl H() {
      return W;
   }

   public List<p<?>> d() {
      return List.of(this.k, this.i, this.r, this.F, this.N, this.E);
   }

   public List<p<?>> A() {
      return List.of(this.c, this.S, this.y, this.p);
   }

   public boolean C(SoundInstance var1) {
      int var4 = 0;
      boolean var2 = wm.h;
      Object var10000 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return false;
         }

         var10000 = this.y.getValue();
      }

      if ((Boolean)var10000) {
         SoundInstance var3 = var1;
         if (!var2) {
            if (var1 == null) {
               return false;
            }

            var3 = var1;
         }

         xl var10001 = this;
         if (!var2) {
            if (var3 == this.a) {
               return false;
            }

            var3 = var1;
            var10001 = this;
         }

         if (var3 != var10001.z) {
            var4 = (this.C ? 1 : 0);
            label37:
            if (!var2) {
               if (!this.C) {
                  long var5;
                  var4 = (var5 = System.nanoTime() - this.q) == 0L ? 0 : (var5 < 0L ? -1 : 1);
                  if (var2) {
                     break label37;
                  }

                  if (var4 > 0) {
                     return false;
                  }
               }

               var4 = (d.contains(var1.getIdentifier()) ? 1 : 0);
            }

            if (var2) {
               return (boolean)(var4 != 0);
            }

            if (var4 != 0) {
               return true;
            }
         }
      }

      return false;
   }

   public Identifier B() {
      return L(this.i.getValue());
   }

   public static Identifier L(String var0) {
      boolean var1;
      int var10000;
      String var3 = var0;
      var1 = wm.h;
      byte var4 = -1;
      var10000 = var3.hashCode();
      label161:
      if (!var1) {
         switch (var10000) {
            case 942638258:
               var10000 = (var3.equals("Attack Crit") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 0;
               if (!var1) {
                  break;
               }
            case 97446767:
               var10000 = (var3.equals("Attack Strong") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 1;
               if (!var1) {
                  break;
               }
            case 943221328:
               var10000 = (var3.equals("Attack Weak") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 2;
               if (!var1) {
                  break;
               }
            case -828063980:
               var10000 = (var3.equals("Attack Sweep") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 3;
               if (!var1) {
                  break;
               }
            case 632633315:
               var10000 = (var3.equals("Attack Knockback") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 4;
               if (!var1) {
                  break;
               }
            case 1486349085:
               var10000 = (var3.equals("Orb Pickup") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 5;
               if (!var1) {
                  break;
               }
            case -2067043081:
               var10000 = (var3.equals("Level Up") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 6;
               if (!var1) {
                  break;
               }
            case 1540557928:
               var10000 = (var3.equals("Totem Use") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 7;
               if (!var1) {
                  break;
               }
            case 175685887:
               var10000 = (var3.equals("Anvil Land") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 == 0) {
                  break;
               }

               var4 = 8;
               if (!var1) {
                  break;
               }
            case 2066723:
               var10000 = (var3.equals("Bell") ? 1 : 0);
               if (var1) {
                  break label161;
               }

               if (var10000 != 0) {
                  var4 = 9;
               }
         }

         var10000 = var4;
      }
      String var2 = switch (var10000) {
         case 0 -> "entity.player.attack.crit";
         case 1 -> "entity.player.attack.strong";
         case 2 -> "entity.player.attack.weak";
         case 3 -> "entity.player.attack.sweep";
         case 4 -> "entity.player.attack.knockback";
         case 5 -> "entity.experience_orb.pickup";
         case 6 -> "entity.player.levelup";
         case 7 -> "item.totem.use";
         case 8 -> "block.anvil.land";
         case 9 -> "block.bell.use";
         default -> null;
      };
      String var9 = var2;
      if (!var1) {
         if (var2 != null) {
            return Identifier.withDefaultNamespace(var2);
         }

         var9 = var0;
      }

      String var7 = var9;
      byte var5 = -1;
      var10000 = var7.hashCode();
      label106:
      if (!var1) {
         switch (var10000) {
            case 68884316:
               var10000 = (var7.equals("Glass") ? 1 : 0);
               if (var1) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 0;
               if (!var1) {
                  break;
               }
            case 1997341121:
               var10000 = (var7.equals("Round Hit") ? 1 : 0);
               if (var1) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 1;
               if (!var1) {
                  break;
               }
            case 360942246:
               var10000 = (var7.equals("Crisp Tick") ? 1 : 0);
               if (var1) {
                  break label106;
               }

               if (var10000 == 0) {
                  break;
               }

               var5 = 2;
               if (!var1) {
                  break;
               }
            case -937347690:
               var10000 = (var7.equals("Rust Headshot") ? 1 : 0);
               if (var1) {
                  break label106;
               }

               if (var10000 != 0) {
                  var5 = 3;
               }
         }

         var10000 = var5;
      }
      var3 = switch (var10000) {
         case 0 -> "glass";
         case 1 -> "round_hit";
         case 2 -> "crisp_tick";
         case 3 -> "impact";
         default -> "larp_" + var0.toLowerCase(Locale.ROOT).replace(" ", "");
      };
      return Identifier.fromNamespaceAndPath("larp-client", "hit." + var3);
   }

   public SimpleSoundInstance H$SimpleSoundInstance() {
      return this.u(this.i.getValue());
   }

   private SimpleSoundInstance u(String var1) {
      float var2 = (float)Math.clamp(this.r.getValue() + ThreadLocalRandom.current().nextDouble(-1.0, 1.0) * this.F.getValue(), 0.5, 2.0);
      return new SimpleSoundInstance(
         L(var1),
         SoundSource.PLAYERS,
         this.k.getValue().floatValue(),
         var2,
         SoundInstance.createUnseededRandom(),
         false,
         0,
         Attenuation.NONE,
         0.0,
         0.0,
         0.0,
         true
      );
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void A(Entity var1) {
      com.larpclient.module.xl var11 = null;
      com.larpclient.module.xl var12 = null;
      boolean var2 = wm.h;
      xl var10000 = this;
      if (!var2) {
         if (!this.isRuntimeActive()) {
            return;
         }

         var10000 = this;
      }

      if (var10000.isInGame()) {
         Object var8 = var1;
         if (!var2) {
            if (var1 == null) {
               return;
            }

            var8 = var1;
         }

         if (!var2) {
            if (var8 == this.getPlayer()) {
               return;
            }

            var8 = var1;
         }

         if (!var2) {
            if (!var8.isAlive()) {
               return;
            }

            var8 = var1;
         }

         if (!var2) {
            if (var8.isRemoved()) {
               return;
            }

            var8 = this.c.getValue();
         }

         label88: {
            label115: {
               label116: {
                  label85: {
                     boolean var9 = (Boolean)var8;
                     if (!var2) {
                        if (!var9) {
                           var8 = this.p;
                           if (var2) {
                              break label116;
                           }

                           if (this.p.getValue()) {
                              break label85;
                           }
                        }

                        var8 = var1;
                        if (var2) {
                           break label116;
                        }

                        var9 = var1 instanceof Player;
                     }

                     if (!var9) {
                        return;
                     }
                  }

                  var11 = this;
                  if (var2) {
                     break label115;
                  }

                  var8 = this.S.getValue();
               }

               if (!(Boolean)var8) {
                  break label88;
               }

               var11 = this;
            }

            if (!a6.k(var11.getPlayer(), var1)) {
               return;
            }
         }

         label118: {
            Minecraft var3 = getMc();
            this.j();
            int var4 = var3.player.tickCount;
            if (!var2) {
               if (this.s == var4) {
                  return;
               }

               this.s = var4;
               var12 = this;
               if (var2) {
                  break label118;
               }

               this.q = System.nanoTime() + 800000000L;
            }

            if (this.k.getValue() <= 0.0) {
               this.F("Muted by Hit Sounds Volume=0");
               return;
            }

            try {
               var12 = this;
            } catch (RuntimeException var7) {
               gw.F("HitSounds", "Local sound playback failed; disabling Hit Sounds", var7);
               this.setEnabled(false);
               return;
            }
         }

         try {
            var12.M(false);
         } catch (RuntimeException var6) {
            gw.F("HitSounds", "Local sound playback failed; disabling Hit Sounds", var6);
            this.setEnabled(false);
         }
      }
   }

   public void S() {
      boolean var1 = wm.h;
      Minecraft var2 = getMc();
      if (!var1) {
         if (var2 == null) {
            return;
         }

         try {
            this.j();
            this.M(true);
         } catch (RuntimeException var4) {
            gw.F("HitSounds", "Sound preview failed; reload resources and retry", var4);
         }
      }
   }

   public void J() {
      boolean var1 = wm.h;
      xl var10000 = this;
      if (!var1) {
         if (!this.C) {
            return;
         }

         var10000 = this;
      }

      var10000.p();
   }

   private void M(boolean var1) {
      java.lang.String var10 = null;
      java.lang.String var12 = null;
      java.lang.String var14 = null;
      boolean var10000 = wm.h;
      Minecraft var3 = getMc();
      boolean var2 = var10000;
      Object var8 = this;
      if (!var2) {
         if (this.a != null) {
            var3.getSoundManager().stop(this.a);
         }

         var8 = this;
      }

      label90: {
         label94: {
            if (!var2) {
               if (((xl)var8).z != null) {
                  var3.getSoundManager().stop(this.z);
               }

               var8 = this;
               if (var2) {
                  break label94;
               }

               var8 = this.N.getValue();
            }

            if ((Boolean)var8) {
               var10 = t[ThreadLocalRandom.current().nextInt(t.length)];
               break label90;
            }

            var8 = this.i.getValue();
         }

         var10 = (String)var8;
      }

      PlayResult var5;
      SimpleSoundInstance var13;
      label79: {
         String var4 = var10;
         this.a = this.u(var4);
         this.C = var1;
         var5 = var3.getSoundManager().play(this.a);
         xl var10001 = this;
         if (!var2) {
            if (this.E.b("None")) {
               var13 = null;
               break label79;
            }

            var10001 = this;
         }

         var13 = var10001.u(this.E.getValue());
      }

      this.z = var13;
      xl var11 = this;
      if (!var2) {
         if (this.z != null) {
            var3.getSoundManager().play(this.z);
         }

         var11 = this;
      }

      Sound var6;
      Sound var15;
      String var10002;
      String var10003;
      float var10004;
      label70: {
         var6 = var11.a.getSound();
         var12 = var1 ? "Preview" : "Attack received";
         var14 = String.valueOf(this.B());
         var10002 = String.valueOf(var5);
         var10003 = String.valueOf(this.k.getValue());
         var10004 = var3.options.getFinalSoundSourceVolume(SoundSource.PLAYERS);
         var15 = var6;
         if (!var2) {
            if (var6 == null) {
               var15 = "unresolved";
               break label70;
            }

            var15 = var6;
         }

         var15 = var15.getLocation();
      }

      String var7;
      label62: {
         var7 = var12
            + "; sound="
            + var14
            + ", playback="
            + var10002
            + ", moduleVolume="
            + var10003
            + ", Players/Master gain="
            + var10004
            + ", resolved sample="
            + var15
            + ", resolved volume="
            + (var6 == null ? 0.0F : this.a.getVolume())
            + ", resolved pitch="
            + (var6 == null ? 0.0F : this.a.getPitch());
         if (!var2) {
            if (!var1) {
               break label62;
            }

            gw.C("HitSounds", var7);
         }

         if (!var2) {
            return;
         }
      }

      this.F(var7);
   }

   private void F(String var1) {
      boolean var2 = wm.h;
      xl var10000 = this;
      if (!var2) {
         if (this.V) {
            return;
         }

         var10000 = this;
      }

      var10000.V = true;
      gw.C("HitSounds", var1);
   }

   @Override
   public void onEnable() {
      this.p();
      this.V = false;
      gw.C("HitSounds", "Local attack feedback enabled: sound={}, reference sample gain, paired local voices, Minecraft Players volume", this.i.getValue());
   }

   @Override
   public void onTick() {
      this.j();
   }

   @Override
   public void onDisable() {
      this.p();
   }

   private void j() {
      Minecraft var2;
      xl var10000;
      label20: {
         boolean var1 = wm.h;
         var2 = getMc();
         if (!var1) {
            if (this.f == var2.level) {
               var10000 = this;
               if (var1) {
                  break label20;
               }

               if (this.K == var2.player) {
                  return;
               }
            }

            this.p();
            this.f = var2.level;
         }

         var10000 = this;
      }

      var10000.K = var2.player;
   }

   private void p() {
      boolean var10000 = wm.h;
      Minecraft var2 = getMc();
      SimpleSoundInstance var3 = this.a;
      boolean var1 = var10000;
      xl var4 = this;
      if (!var1) {
         label29:
         if (this.z != null) {
            Minecraft var5 = var2;
            if (!var1) {
               if (var2 == null) {
                  break label29;
               }

               var5 = var2;
            }

            var5.getSoundManager().stop(this.z);
         }

         this.z = null;
         this.q = 0L;
         this.a = null;
         this.C = false;
         this.f = null;
         this.K = null;
         var4 = this;
      }

      var4.s = Integer.MIN_VALUE;
      if (var3 != null) {
         Minecraft var6 = var2;
         if (!var1) {
            if (var2 == null) {
               return;
            }

            var6 = var2;
         }

         var6.getSoundManager().stop(var3);
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
