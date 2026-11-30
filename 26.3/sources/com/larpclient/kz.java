package com.larpclient;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.larpclient.module.Module;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.stream.Stream;

public final class kz {
   public static final int Zn = 47;
   public hz C = hz.z;
   public boolean a = true;
   public boolean d = true;
   public String P = "";
   public String B = "";
   public boolean Y = true;
   public boolean s;
   public int H = 47;
   public pi.s c = pi.s.Y;
   public pi.p D = pi.p.m;
   public double R = 0.33;
   public boolean T = true;
   public boolean b = true;
   public boolean h;
   public boolean i;
   public String M = "Fade";
   public static  List<String> y;
   public String I = "Reverse";
   public int ZF = 280;
   public static final double o = 0.88;
   public static final double A = 0.67;
   public double N = 0.88;
   public static final double E = 0.5;
   public static final double S = 2.0;
   public static final double q = 0.8;
   public double v = 0.8;
   public static  List<String> r;
   public String X = "None";
   public static final double t = 0.9;
   public double J = 0.42;
   public static final int n = 4;
   public int Zr = 2;
   public static  List<String> Zz;
   public String F = "Window";
   public static  List<String> f;
   public static  List<String> p;
   public static  List<String> k;
   public static  List<String> g;
   public static final double L = 2.0;
   public String Q = "Filled";
   public String W = "Glow";
   public String j = "Pill";
   public String Zb = "Pill";
   public double Zg = 1.0;
   public boolean G = true;
   public boolean ZR = true;
   public boolean Z = true;
   private static final int e = 2;
   static final int l = 1;
   public boolean m = true;
   public bk.z Zu = bk.z.l;
   public String V = "World";
   public qp O = new qp();
   public g U = new g();
   public w x = new w();
   private final Set<String> Zo = new LinkedHashSet<>();
   private final Set<String> ZX = new LinkedHashSet<>();
   private final Set<String> K = new LinkedHashSet<>();
   public boolean w;
   private final Map<String, Long> u = new LinkedHashMap<>();
   public static int z;
   private static  String[] ab;
   private static  String[] bb;

   public mk.v R() {
      return new mk.v(this.Q, this.W, this.j, this.Zb, this.Zg, this.G, this.ZR, this.Z);
   }

   public boolean G(String var1) {
      return this.K.contains(var1);
   }

   public void i(String var1, boolean var2) {
      int var3 = z;
      String var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            throw new IllegalArgumentException("Invalid HUD identifier");
         }

         var10000 = var1;
      }

      int var4 = (com.larpclient.DecompiledValues.integer(var10000.matches("[a-z][a-z0-9_-]{0,63}")));
      if (var3 == 0) {
         if (var4 == 0) {
            throw new IllegalArgumentException("Invalid HUD identifier");
         }

         var4 = (com.larpclient.DecompiledValues.integer(var2));
      }

      label35:
      if (var3 == 0) {
         if (var4 != 0) {
            var4 = this.K.size();
            if (var3 != 0) {
               break label35;
            }

            if (var4 < 128) {
               this.K.add(var1);
               if (var3 == 0) {
                  return;
               }
            }
         }

         var4 = (com.larpclient.DecompiledValues.integer(var2));
      }

      if (var3 == 0 && var4 == 0) {
         this.K.remove(var1);
      }
   }

   public boolean x(String var1) {
      int var2 = z;
      boolean var10000 = this.ZX.contains(var1);
      if (var2 == 0) {
         if (!var10000) {
            var10000 = "CustomSky".equals(var1);
            if (var2 == 0) {
               if (!var10000) {
                  return false;
               }

               var10000 = this.ZX.contains("Sky Shader");
            }

            if (var2 != 0) {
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

   public void w(String var1, boolean var2) {
      kz var6 = null;
      int var3 = z;
      String var10000 = var1;
      if (var3 == 0) {
         if (var1 == null) {
            throw new IllegalArgumentException("Invalid module identifier");
         }

         var10000 = var1;
      }

      if (var3 == 0) {
         if (!var10000.matches("[A-Za-z0-9 _-]{1,128}")) {
            throw new IllegalArgumentException("Invalid module identifier");
         }

         var10000 = var1;
      }

      boolean var4 = var10000.isBlank();
      if (var3 == 0) {
         if (var4) {
            throw new IllegalArgumentException("Invalid module identifier");
         }

         var4 = var2;
      }

      if (var3 == 0) {
         if (var4) {
            Set var5 = this.ZX;
            if (var3 == 0) {
               label44: {
                  if (this.ZX.size() >= 1000) {
                     var6 = this;
                     if (var3 != 0) {
                        break label44;
                     }

                     if (!this.ZX.contains(var1)) {
                        return;
                     }
                  }

                  var6 = this;
               }

               var5 = var6.ZX;
            }

            var5.add(var1);
            if (var3 == 0) {
               return;
            }
         }

         this.ZX.remove(var1);
         if (var3 != 0) {
            return;
         }

         var4 = var1.equals("CustomSky");
      }

      if (var4) {
         this.ZX.remove("Sky Shader");
      }
   }

   public boolean Q(String var1) {
      return this.Zo.contains(var1);
   }

   public void M(String var1, boolean var2) {
      int var10000 = z;
      h7.r(var1);
      int var3 = var10000;
      if (var3 == 0) {
         if (var2) {
            this.Zo.add(var1);
            if (var3 == 0) {
               return;
            }
         }

         this.Zo.remove(var1);
      }
   }

   public long A(String var1) {
      return this.u.getOrDefault(var1, 0L);
   }

   public void C(String var1, long var2) {
      int var4 = z;
      if (var4 == 0) {
         h7.r(var1);
         if (var2 > 0L) {
            this.u.put(var1, var2);
         }
      }
   }

   public void G$V(String var1) {
      this.Zo.remove(var1);
      this.u.remove(var1);
   }

   public void Y(String var1, String var2) {
      int var3 = z;
      Object var10000 = h7.r(var2);
      if (var3 == 0) {
         this.O.O(var1, var2);
         this.U.J(var1, var2);
         if (this.Zo.remove(var1)) {
            this.Zo.add(var2);
         }

         var10000 = this.u.remove(var1);
      }

      Long var4 = (Long)var10000;
      if (var3 == 0 && var4 != null) {
         this.u.put(var2, var4);
      }
   }

   public List<String> E(List<String> var1, String var2, String var3) {
      int var10000 = z;
      Stream var5 = var1.stream().filter(var1x -> var1x.toLowerCase(Locale.ROOT).contains(var2.toLowerCase(Locale.ROOT)));
      int var4 = var10000;
      String var6 = var3;
      if (var4 == 0) {
         if (var3.equals("Favorites")) {
            var5 = var5.filter(this::Q);
         }

         var6 = var3;
      }

      if (var6.equals("Recent")) {
         var5 = var5.filter(var1x -> {
            int var2x = z;
            long var3x;
            int var10000x = (var3x = this.A(var1x) - 0L) == 0L ? 0 : (var3x < 0L ? -1 : 1);
            if (var2x == 0) {
               var10000x = var10000x > 0 ? 1 : 0;
            }

            return com.larpclient.DecompiledValues.bool(var10000x);
         }).sorted(Comparator.comparingLong(this::A).reversed().thenComparing(Comparator.naturalOrder()));
      }

      return var5.toList();
   }

   public JsonObject g() {
      JsonObject var2 = new JsonObject();
      var2.addProperty("background", this.C.W);
      var2.addProperty("motion", this.a);
      var2.addProperty("updateAutoCheck", this.d);
      var2.addProperty("updateSkippedRelease", this.P);
      var2.addProperty("updateSeenReceipt", this.B);
      var2.addProperty("menuSeason", this.c.name());
      var2.addProperty("menuQuality", this.D.name());
      var2.addProperty("menuTime", this.R);
      var2.addProperty("cinematicMenu", this.T);
      var2.addProperty("customMenu", this.b);
      var2.addProperty("discordPresence", this.Y);
      var2.addProperty("legitMode", this.s);
      var2.addProperty("legitModeKey", this.H);
      var2.addProperty("softParticles", this.m);
      var2.addProperty("effectsQuality", this.Zu.name());
      var2.addProperty("skySource", this.V);
      var2.addProperty("clickGuiLight", this.h);
      var2.addProperty("clickGuiGradient", this.i);
      var2.addProperty("clickGuiAnimation", this.M);
      var2.addProperty("clickGuiCloseAnimation", this.I);
      var2.addProperty("clickGuiDuration", this.ZF);
      var2.addProperty("clickGuiOpacity", this.N);
      int var10000 = z;
      var2.addProperty("clickGuiGlassRevision", 1);
      var2.addProperty("clickGuiScale", this.v);
      var2.addProperty("clickGuiBackdrop", this.X);
      var2.addProperty("clickGuiBackdropRevision", 2);
      var2.addProperty("clickGuiDim", this.J);
      var2.addProperty("clickGuiBlur", this.Zr);
      var2.addProperty("clickGuiBlurArea", this.F);
      var2.addProperty("clickGuiCardStyle", this.Q);
      var2.addProperty("clickGuiEnabledStyle", this.W);
      var2.addProperty("clickGuiSwitchStyle", this.j);
      var2.addProperty("clickGuiSliderStyle", this.Zb);
      var2.addProperty("clickGuiRounding", this.Zg);
      var2.addProperty("clickGuiAccentGlow", this.G);
      var2.addProperty("clickGuiRipple", this.ZR);
      var2.addProperty("clickGuiHoverLift", this.Z);
      JsonArray var3 = new JsonArray();
      this.Zo.forEach(var3::add);
      var2.add("favorites", var3);
      JsonObject var4 = new JsonObject();
      this.u.forEach(var4::addProperty);
      var2.add("recent", var4);
      JsonArray var5 = new JsonArray();
      this.ZX.forEach(var5::add);
      var2.add("moduleFavorites", var5);
      int var1 = var10000;
      var2.addProperty("moduleFavoritesOpen", this.w);
      JsonArray var6 = new JsonArray();
      this.K.forEach(var6::add);
      var2.add("hudLocks", var6);
      var2.add("israelMode", this.O.I());
      var2.add("larpPreset", this.U.n());
      var2.add("settingBinds", this.x.k());
      if (var1 != 0) {
         Module.Z = !Module.Z;
      }

      return var2;
   }

   public static kz j(JsonObject param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 000: getstatic com/larpclient/kz.z I
      // 003: new com/larpclient/kz
      // 006: dup
      // 007: invokespecial com/larpclient/kz.<init> ()V
      // 00a: astore 2
      // 00b: istore 1
      // 00c: aload 0
      // 00d: sipush -8054
      // 010: sipush 13772
      // 013: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 016: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 019: ifeq 030
      // 01c: aload 2
      // 01d: aload 0
      // 01e: sipush -8029
      // 021: sipush 22536
      // 024: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 027: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 02a: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 02d: putfield com/larpclient/kz.d Z
      // 030: goto 034
      // 033: astore 3
      // 034: aload 0
      // 035: sipush -7999
      // 038: sipush 22199
      // 03b: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 03e: sipush 128
      // 041: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 044: astore 3
      // 045: aload 3
      // 046: iload 1
      // 047: ifne 051
      // 04a: invokevirtual java/lang/String.isEmpty ()Z
      // 04d: ifne 060
      // 050: aload 3
      // 051: sipush -8057
      // 054: sipush 6742
      // 057: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 05a: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 05d: ifeq 065
      // 060: aload 2
      // 061: aload 3
      // 062: putfield com/larpclient/kz.P Ljava/lang/String;
      // 065: goto 069
      // 068: astore 3
      // 069: aload 0
      // 06a: sipush -8123
      // 06d: sipush 30529
      // 070: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 073: sipush 257
      // 076: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 079: astore 3
      // 07a: aload 3
      // 07b: iload 1
      // 07c: ifne 086
      // 07f: invokevirtual java/lang/String.isEmpty ()Z
      // 082: ifne 095
      // 085: aload 3
      // 086: sipush -7985
      // 089: sipush 14569
      // 08c: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 08f: invokevirtual java/lang/String.matches (Ljava/lang/String;)Z
      // 092: ifeq 09a
      // 095: aload 2
      // 096: aload 3
      // 097: putfield com/larpclient/kz.B Ljava/lang/String;
      // 09a: goto 09e
      // 09d: astore 3
      // 09e: aload 0
      // 09f: sipush -8024
      // 0a2: sipush -24567
      // 0a5: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 0a8: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ab: ifeq 0c2
      // 0ae: aload 2
      // 0af: aload 0
      // 0b0: sipush -7969
      // 0b3: sipush -8213
      // 0b6: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 0b9: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0bc: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 0bf: putfield com/larpclient/kz.Y Z
      // 0c2: goto 0c6
      // 0c5: astore 3
      // 0c6: aload 0
      // 0c7: sipush -8113
      // 0ca: sipush 21442
      // 0cd: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 0d0: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0d3: ifeq 0ea
      // 0d6: aload 2
      // 0d7: aload 0
      // 0d8: sipush -8121
      // 0db: sipush 32092
      // 0de: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 0e1: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 0e4: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 0e7: putfield com/larpclient/kz.s Z
      // 0ea: goto 0ee
      // 0ed: astore 3
      // 0ee: aload 0
      // 0ef: iload 1
      // 0f0: ifne 10f
      // 0f3: sipush -8003
      // 0f6: sipush -25429
      // 0f9: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 0fc: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 0ff: ifeq 12d
      // 102: aload 0
      // 103: sipush -8043
      // 106: sipush -16608
      // 109: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 10c: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 10f: ldc2_w 32.0
      // 112: ldc2_w 348.0
      // 115: bipush 1
      // 116: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 119: aload 2
      // 11a: aload 0
      // 11b: sipush -8043
      // 11e: sipush -16608
      // 121: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 124: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 127: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 12a: putfield com/larpclient/kz.H I
      // 12d: goto 131
      // 130: astore 3
      // 131: aload 0
      // 132: sipush -8042
      // 135: sipush -5568
      // 138: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 13b: bipush 16
      // 13d: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 140: astore 3
      // 141: sipush -8049
      // 144: sipush 21963
      // 147: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 14a: sipush -7964
      // 14d: sipush -32330
      // 150: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 153: invokestatic java/util/Set.of (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Set;
      // 156: aload 3
      // 157: invokeinterface java/util/Set.contains (Ljava/lang/Object;)Z 2
      // 15c: ifeq 164
      // 15f: aload 2
      // 160: aload 3
      // 161: putfield com/larpclient/kz.V Ljava/lang/String;
      // 164: goto 168
      // 167: astore 3
      // 168: aload 2
      // 169: aload 0
      // 16a: sipush -7961
      // 16d: sipush -18512
      // 170: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 173: bipush 16
      // 175: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 178: invokestatic com/larpclient/pi$s.valueOf (Ljava/lang/String;)Lcom/larpclient/pi$s;
      // 17b: putfield com/larpclient/kz.c Lcom/larpclient/pi$s;
      // 17e: goto 182
      // 181: astore 3
      // 182: aload 2
      // 183: aload 0
      // 184: sipush -7940
      // 187: sipush -32181
      // 18a: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 18d: bipush 16
      // 18f: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 192: invokestatic com/larpclient/pi$p.valueOf (Ljava/lang/String;)Lcom/larpclient/pi$p;
      // 195: putfield com/larpclient/kz.D Lcom/larpclient/pi$p;
      // 198: goto 19c
      // 19b: astore 3
      // 19c: aload 0
      // 19d: sipush -8041
      // 1a0: sipush 32075
      // 1a3: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 1a6: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1a9: dconst_0
      // 1aa: dconst_1
      // 1ab: bipush 0
      // 1ac: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 1af: aload 2
      // 1b0: aload 0
      // 1b1: sipush -8062
      // 1b4: sipush 9113
      // 1b7: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 1ba: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1bd: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 1c0: putfield com/larpclient/kz.R D
      // 1c3: goto 1c7
      // 1c6: astore 3
      // 1c7: aload 0
      // 1c8: sipush -8119
      // 1cb: sipush 26557
      // 1ce: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 1d1: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1d4: ifeq 1eb
      // 1d7: aload 2
      // 1d8: aload 0
      // 1d9: sipush -7980
      // 1dc: sipush 2634
      // 1df: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 1e2: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 1e5: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 1e8: putfield com/larpclient/kz.T Z
      // 1eb: goto 1ef
      // 1ee: astore 3
      // 1ef: aload 0
      // 1f0: sipush -8051
      // 1f3: sipush -13905
      // 1f6: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 1f9: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 1fc: ifeq 213
      // 1ff: aload 2
      // 200: aload 0
      // 201: sipush -7966
      // 204: sipush -29497
      // 207: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 20a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 20d: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 210: putfield com/larpclient/kz.b Z
      // 213: goto 217
      // 216: astore 3
      // 217: aload 0
      // 218: sipush -7988
      // 21b: sipush -17860
      // 21e: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 221: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 224: ifeq 23b
      // 227: aload 2
      // 228: aload 0
      // 229: sipush -7962
      // 22c: sipush -18864
      // 22f: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 232: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 235: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 238: putfield com/larpclient/kz.i Z
      // 23b: goto 23f
      // 23e: astore 3
      // 23f: aload 0
      // 240: sipush -7937
      // 243: sipush -24348
      // 246: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 249: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 24c: ifeq 263
      // 24f: aload 2
      // 250: aload 0
      // 251: sipush -8000
      // 254: sipush -11326
      // 257: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 25a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 25d: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 260: putfield com/larpclient/kz.h Z
      // 263: goto 267
      // 266: astore 3
      // 267: aload 0
      // 268: sipush -7997
      // 26b: sipush 21147
      // 26e: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 271: bipush 16
      // 273: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 276: astore 3
      // 277: getstatic com/larpclient/q1.v Ljava/util/List;
      // 27a: aload 3
      // 27b: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 280: ifeq 288
      // 283: aload 2
      // 284: aload 3
      // 285: putfield com/larpclient/kz.M Ljava/lang/String;
      // 288: goto 28c
      // 28b: astore 3
      // 28c: aload 0
      // 28d: sipush -8117
      // 290: sipush -12601
      // 293: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 296: bipush 16
      // 298: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 29b: astore 3
      // 29c: getstatic com/larpclient/kz.y Ljava/util/List;
      // 29f: aload 3
      // 2a0: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 2a5: ifeq 2ad
      // 2a8: aload 2
      // 2a9: aload 3
      // 2aa: putfield com/larpclient/kz.I Ljava/lang/String;
      // 2ad: goto 2b1
      // 2b0: astore 3
      // 2b1: aload 0
      // 2b2: sipush -8030
      // 2b5: sipush 19783
      // 2b8: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 2bb: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2be: ldc2_w 100.0
      // 2c1: ldc2_w 1000.0
      // 2c4: bipush 1
      // 2c5: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 2c8: aload 2
      // 2c9: aload 0
      // 2ca: sipush -7981
      // 2cd: sipush -12109
      // 2d0: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 2d3: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2d6: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 2d9: putfield com/larpclient/kz.ZF I
      // 2dc: goto 2e0
      // 2df: astore 3
      // 2e0: aload 0
      // 2e1: sipush -8111
      // 2e4: sipush -3534
      // 2e7: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 2ea: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 2ed: dconst_0
      // 2ee: dconst_1
      // 2ef: bipush 0
      // 2f0: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 2f3: aload 0
      // 2f4: sipush -7973
      // 2f7: sipush -26130
      // 2fa: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 2fd: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 300: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 303: dstore 3
      // 304: bipush 0
      // 305: istore 5
      // 307: aload 0
      // 308: sipush -8006
      // 30b: sipush -5319
      // 30e: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 311: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 314: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 317: iload 1
      // 318: ifne 320
      // 31b: bipush 1
      // 31c: if_icmplt 323
      // 31f: bipush 1
      // 320: goto 324
      // 323: bipush 0
      // 324: istore 5
      // 326: goto 32b
      // 329: astore 6
      // 32b: iload 5
      // 32d: iload 1
      // 32e: ifne 33c
      // 331: ifne 374
      // 334: aload 2
      // 335: iload 1
      // 336: ifne 375
      // 339: getfield com/larpclient/kz.h Z
      // 33c: ifne 374
      // 33f: dload 3
      // 340: ldc2_w 0.67
      // 343: dcmpl
      // 344: ifne 374
      // 347: sipush -7939
      // 34a: sipush 30898
      // 34d: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 350: sipush -8059
      // 353: sipush 13364
      // 356: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 359: bipush 2
      // 35a: anewarray 4
      // 35d: dup
      // 35e: bipush 0
      // 35f: dload 3
      // 360: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 363: aastore
      // 364: dup
      // 365: bipush 1
      // 366: ldc2_w 0.88
      // 369: invokestatic java/lang/Double.valueOf (D)Ljava/lang/Double;
      // 36c: aastore
      // 36d: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 370: iload 1
      // 371: ifeq 379
      // 374: aload 2
      // 375: dload 3
      // 376: putfield com/larpclient/kz.N D
      // 379: goto 37d
      // 37c: astore 3
      // 37d: aload 0
      // 37e: iload 1
      // 37f: ifne 39e
      // 382: sipush -7989
      // 385: sipush 7495
      // 388: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 38b: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 38e: ifeq 3bc
      // 391: aload 0
      // 392: sipush -8012
      // 395: sipush 29405
      // 398: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 39b: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 39e: ldc2_w 0.5
      // 3a1: ldc2_w 2.0
      // 3a4: bipush 0
      // 3a5: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 3a8: aload 2
      // 3a9: aload 0
      // 3aa: sipush -8012
      // 3ad: sipush 29405
      // 3b0: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 3b3: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 3b6: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 3b9: putfield com/larpclient/kz.v D
      // 3bc: goto 3c0
      // 3bf: astore 3
      // 3c0: aload 0
      // 3c1: sipush -7958
      // 3c4: sipush -10989
      // 3c7: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 3ca: bipush 16
      // 3cc: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 3cf: astore 3
      // 3d0: bipush 0
      // 3d1: istore 4
      // 3d3: aload 0
      // 3d4: sipush -8002
      // 3d7: sipush 27400
      // 3da: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 3dd: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 3e0: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 3e3: iload 1
      // 3e4: ifne 3ec
      // 3e7: bipush 2
      // 3e8: if_icmplt 3ef
      // 3eb: bipush 1
      // 3ec: goto 3f0
      // 3ef: bipush 0
      // 3f0: istore 4
      // 3f2: goto 3f7
      // 3f5: astore 5
      // 3f7: aload 3
      // 3f8: sipush -8022
      // 3fb: sipush -26853
      // 3fe: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 401: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 404: iload 1
      // 405: ifne 43a
      // 408: ifeq 431
      // 40b: iload 4
      // 40d: iload 1
      // 40e: ifne 43a
      // 411: ifne 431
      // 414: sipush -8033
      // 417: sipush -145
      // 41a: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 41d: sipush -7970
      // 420: sipush 11210
      // 423: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 426: bipush 0
      // 427: anewarray 4
      // 42a: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 42d: iload 1
      // 42e: ifeq 442
      // 431: getstatic com/larpclient/kz.r Ljava/util/List;
      // 434: aload 3
      // 435: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 43a: ifeq 442
      // 43d: aload 2
      // 43e: aload 3
      // 43f: putfield com/larpclient/kz.X Ljava/lang/String;
      // 442: goto 446
      // 445: astore 3
      // 446: aload 0
      // 447: iload 1
      // 448: ifne 467
      // 44b: sipush -8021
      // 44e: sipush 4351
      // 451: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 454: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 457: ifeq 483
      // 45a: aload 0
      // 45b: sipush -8019
      // 45e: sipush -13550
      // 461: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 464: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 467: dconst_0
      // 468: ldc2_w 0.9
      // 46b: bipush 0
      // 46c: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 46f: aload 2
      // 470: aload 0
      // 471: sipush -8019
      // 474: sipush -13550
      // 477: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 47a: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 47d: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 480: putfield com/larpclient/kz.J D
      // 483: goto 487
      // 486: astore 3
      // 487: aload 0
      // 488: iload 1
      // 489: ifne 4a8
      // 48c: sipush -8009
      // 48f: sipush 22391
      // 492: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 495: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 498: ifeq 4c4
      // 49b: aload 0
      // 49c: sipush -7942
      // 49f: sipush 22840
      // 4a2: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 4a5: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 4a8: dconst_0
      // 4a9: ldc2_w 4.0
      // 4ac: bipush 1
      // 4ad: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 4b0: aload 2
      // 4b1: aload 0
      // 4b2: sipush -7942
      // 4b5: sipush 22840
      // 4b8: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 4bb: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 4be: invokevirtual com/google/gson/JsonElement.getAsInt ()I
      // 4c1: putfield com/larpclient/kz.Zr I
      // 4c4: goto 4c8
      // 4c7: astore 3
      // 4c8: aload 0
      // 4c9: sipush -7977
      // 4cc: sipush 5656
      // 4cf: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 4d2: bipush 16
      // 4d4: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 4d7: astore 3
      // 4d8: getstatic com/larpclient/kz.Zz Ljava/util/List;
      // 4db: aload 3
      // 4dc: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 4e1: ifeq 4e9
      // 4e4: aload 2
      // 4e5: aload 3
      // 4e6: putfield com/larpclient/kz.F Ljava/lang/String;
      // 4e9: goto 4ed
      // 4ec: astore 3
      // 4ed: aload 0
      // 4ee: sipush -7959
      // 4f1: sipush 21985
      // 4f4: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 4f7: bipush 16
      // 4f9: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 4fc: astore 3
      // 4fd: getstatic com/larpclient/kz.f Ljava/util/List;
      // 500: aload 3
      // 501: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 506: ifeq 50e
      // 509: aload 2
      // 50a: aload 3
      // 50b: putfield com/larpclient/kz.Q Ljava/lang/String;
      // 50e: goto 512
      // 511: astore 3
      // 512: aload 0
      // 513: sipush -8063
      // 516: sipush 16868
      // 519: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 51c: bipush 16
      // 51e: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 521: astore 3
      // 522: getstatic com/larpclient/kz.p Ljava/util/List;
      // 525: aload 3
      // 526: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 52b: ifeq 533
      // 52e: aload 2
      // 52f: aload 3
      // 530: putfield com/larpclient/kz.W Ljava/lang/String;
      // 533: goto 537
      // 536: astore 3
      // 537: aload 0
      // 538: sipush -7992
      // 53b: sipush -1327
      // 53e: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 541: bipush 16
      // 543: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 546: astore 3
      // 547: getstatic com/larpclient/kz.k Ljava/util/List;
      // 54a: aload 3
      // 54b: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 550: ifeq 558
      // 553: aload 2
      // 554: aload 3
      // 555: putfield com/larpclient/kz.j Ljava/lang/String;
      // 558: goto 55c
      // 55b: astore 3
      // 55c: aload 0
      // 55d: sipush -7951
      // 560: sipush -32176
      // 563: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 566: bipush 16
      // 568: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 56b: astore 3
      // 56c: getstatic com/larpclient/kz.g Ljava/util/List;
      // 56f: aload 3
      // 570: invokeinterface java/util/List.contains (Ljava/lang/Object;)Z 2
      // 575: ifeq 57d
      // 578: aload 2
      // 579: aload 3
      // 57a: putfield com/larpclient/kz.Zb Ljava/lang/String;
      // 57d: goto 581
      // 580: astore 3
      // 581: aload 0
      // 582: iload 1
      // 583: ifne 5a2
      // 586: sipush -8044
      // 589: sipush -1935
      // 58c: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 58f: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 592: ifeq 5be
      // 595: aload 0
      // 596: sipush -8027
      // 599: sipush 14798
      // 59c: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 59f: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 5a2: dconst_0
      // 5a3: ldc2_w 2.0
      // 5a6: bipush 0
      // 5a7: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 5aa: aload 2
      // 5ab: aload 0
      // 5ac: sipush -8027
      // 5af: sipush 14798
      // 5b2: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 5b5: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 5b8: invokevirtual com/google/gson/JsonElement.getAsDouble ()D
      // 5bb: putfield com/larpclient/kz.Zg D
      // 5be: goto 5c2
      // 5c1: astore 3
      // 5c2: aload 0
      // 5c3: sipush -8048
      // 5c6: sipush -5615
      // 5c9: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 5cc: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 5cf: ifeq 5e6
      // 5d2: aload 2
      // 5d3: aload 0
      // 5d4: sipush -8052
      // 5d7: sipush -26519
      // 5da: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 5dd: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 5e0: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 5e3: putfield com/larpclient/kz.G Z
      // 5e6: goto 5ea
      // 5e9: astore 3
      // 5ea: aload 0
      // 5eb: sipush -8014
      // 5ee: sipush 12128
      // 5f1: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 5f4: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 5f7: ifeq 60d
      // 5fa: aload 2
      // 5fb: aload 0
      // 5fc: sipush -8018
      // 5ff: bipush -75
      // 601: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 604: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 607: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 60a: putfield com/larpclient/kz.ZR Z
      // 60d: goto 611
      // 610: astore 3
      // 611: aload 0
      // 612: sipush -8058
      // 615: sipush -24330
      // 618: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 61b: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 61e: ifeq 635
      // 621: aload 2
      // 622: aload 0
      // 623: sipush -7971
      // 626: sipush 22850
      // 629: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 62c: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 62f: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 632: putfield com/larpclient/kz.Z Z
      // 635: goto 639
      // 638: astore 3
      // 639: aload 2
      // 63a: aload 0
      // 63b: sipush -7972
      // 63e: sipush 20444
      // 641: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 644: bipush 32
      // 646: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 649: invokestatic com/larpclient/hz.z (Ljava/lang/String;)Lcom/larpclient/hz;
      // 64c: putfield com/larpclient/kz.C Lcom/larpclient/hz;
      // 64f: goto 653
      // 652: astore 3
      // 653: aload 0
      // 654: sipush -7960
      // 657: sipush -25321
      // 65a: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 65d: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 660: ifeq 677
      // 663: aload 2
      // 664: aload 0
      // 665: sipush -8004
      // 668: sipush 18059
      // 66b: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 66e: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 671: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 674: putfield com/larpclient/kz.m Z
      // 677: goto 67b
      // 67a: astore 3
      // 67b: aload 2
      // 67c: aload 0
      // 67d: sipush -7982
      // 680: sipush -15514
      // 683: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 686: bipush 16
      // 688: invokestatic com/larpclient/h7.w (Lcom/google/gson/JsonObject;Ljava/lang/String;I)Ljava/lang/String;
      // 68b: invokestatic com/larpclient/bk$z.valueOf (Ljava/lang/String;)Lcom/larpclient/bk$z;
      // 68e: putfield com/larpclient/kz.Zu Lcom/larpclient/bk$z;
      // 691: goto 695
      // 694: astore 3
      // 695: aload 2
      // 696: aload 0
      // 697: sipush -7979
      // 69a: sipush -9872
      // 69d: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 6a0: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 6a3: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 6a6: putfield com/larpclient/kz.a Z
      // 6a9: goto 6ad
      // 6ac: astore 3
      // 6ad: aload 0
      // 6ae: sipush -7990
      // 6b1: sipush 27220
      // 6b4: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 6b7: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 6ba: astore 3
      // 6bb: aload 3
      // 6bc: iload 1
      // 6bd: ifne 6ca
      // 6c0: invokevirtual com/google/gson/JsonArray.size ()I
      // 6c3: sipush 1000
      // 6c6: if_icmpgt 6ff
      // 6c9: aload 3
      // 6ca: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 6cd: astore 4
      // 6cf: aload 4
      // 6d1: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 6d6: ifeq 6ff
      // 6d9: aload 4
      // 6db: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 6e0: checkcast com/google/gson/JsonElement
      // 6e3: astore 5
      // 6e5: aload 2
      // 6e6: aload 5
      // 6e8: iload 1
      // 6e9: ifne 78c
      // 6ec: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 6ef: invokestatic com/larpclient/h7.r (Ljava/lang/String;)Ljava/lang/String;
      // 6f2: bipush 1
      // 6f3: invokevirtual com/larpclient/kz.M (Ljava/lang/String;Z)V
      // 6f6: goto 6fb
      // 6f9: astore 6
      // 6fb: iload 1
      // 6fc: ifeq 6cf
      // 6ff: goto 703
      // 702: astore 3
      // 703: aload 0
      // 704: sipush -8015
      // 707: sipush -25231
      // 70a: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 70d: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 710: astore 3
      // 711: aload 3
      // 712: iload 1
      // 713: ifne 720
      // 716: invokevirtual com/google/gson/JsonObject.size ()I
      // 719: sipush 1000
      // 71c: if_icmpgt 77a
      // 71f: aload 3
      // 720: invokevirtual com/google/gson/JsonObject.entrySet ()Ljava/util/Set;
      // 723: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 728: astore 4
      // 72a: aload 4
      // 72c: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 731: ifeq 77a
      // 734: aload 4
      // 736: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 73b: checkcast java/util/Map$Entry
      // 73e: astore 5
      // 740: aload 5
      // 742: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 747: checkcast com/google/gson/JsonElement
      // 74a: dconst_1
      // 74b: ldc2_w 9.223372036854776E18
      // 74e: bipush 1
      // 74f: invokestatic com/larpclient/h7.W (Lcom/google/gson/JsonElement;DDZ)V
      // 752: iload 1
      // 753: aload 2
      // 754: aload 5
      // 756: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 75b: checkcast java/lang/String
      // 75e: aload 5
      // 760: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 765: checkcast com/google/gson/JsonElement
      // 768: invokevirtual com/google/gson/JsonElement.getAsLong ()J
      // 76b: invokevirtual com/larpclient/kz.C (Ljava/lang/String;J)V
      // 76e: ifne 792
      // 771: goto 776
      // 774: astore 6
      // 776: iload 1
      // 777: ifeq 72a
      // 77a: goto 77e
      // 77d: astore 3
      // 77e: aload 2
      // 77f: aload 0
      // 780: sipush -8034
      // 783: sipush -21729
      // 786: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 789: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 78c: invokestatic com/larpclient/h7.k (Lcom/google/gson/JsonElement;)Z
      // 78f: putfield com/larpclient/kz.w Z
      // 792: goto 796
      // 795: astore 3
      // 796: aload 0
      // 797: sipush -8047
      // 79a: sipush -147
      // 79d: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 7a0: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 7a3: astore 3
      // 7a4: aload 3
      // 7a5: iload 1
      // 7a6: ifne 7b3
      // 7a9: invokevirtual com/google/gson/JsonArray.size ()I
      // 7ac: sipush 128
      // 7af: if_icmpgt 7fc
      // 7b2: aload 3
      // 7b3: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 7b6: astore 4
      // 7b8: aload 4
      // 7ba: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 7bf: ifeq 7fc
      // 7c2: aload 4
      // 7c4: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 7c9: checkcast com/google/gson/JsonElement
      // 7cc: iload 1
      // 7cd: ifne 836
      // 7d0: astore 5
      // 7d2: aload 5
      // 7d4: iload 1
      // 7d5: ifne 7e0
      // 7d8: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 7db: ifeq 7f3
      // 7de: aload 5
      // 7e0: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 7e3: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 7e6: ifeq 7f3
      // 7e9: aload 2
      // 7ea: aload 5
      // 7ec: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 7ef: bipush 1
      // 7f0: invokevirtual com/larpclient/kz.i (Ljava/lang/String;Z)V
      // 7f3: goto 7f8
      // 7f6: astore 6
      // 7f8: iload 1
      // 7f9: ifeq 7b8
      // 7fc: goto 800
      // 7ff: astore 3
      // 800: aload 0
      // 801: sipush -8127
      // 804: sipush 7334
      // 807: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 80a: invokevirtual com/google/gson/JsonObject.getAsJsonArray (Ljava/lang/String;)Lcom/google/gson/JsonArray;
      // 80d: astore 3
      // 80e: aload 3
      // 80f: iload 1
      // 810: ifne 81d
      // 813: invokevirtual com/google/gson/JsonArray.size ()I
      // 816: sipush 1000
      // 819: if_icmpgt 866
      // 81c: aload 3
      // 81d: invokevirtual com/google/gson/JsonArray.iterator ()Ljava/util/Iterator;
      // 820: astore 4
      // 822: aload 4
      // 824: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 829: ifeq 866
      // 82c: aload 4
      // 82e: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 833: checkcast com/google/gson/JsonElement
      // 836: astore 5
      // 838: iload 1
      // 839: ifne 86a
      // 83c: aload 5
      // 83e: iload 1
      // 83f: ifne 84a
      // 842: invokevirtual com/google/gson/JsonElement.isJsonPrimitive ()Z
      // 845: ifeq 85d
      // 848: aload 5
      // 84a: invokevirtual com/google/gson/JsonElement.getAsJsonPrimitive ()Lcom/google/gson/JsonPrimitive;
      // 84d: invokevirtual com/google/gson/JsonPrimitive.isString ()Z
      // 850: ifeq 85d
      // 853: aload 2
      // 854: aload 5
      // 856: invokevirtual com/google/gson/JsonElement.getAsString ()Ljava/lang/String;
      // 859: bipush 1
      // 85a: invokevirtual com/larpclient/kz.w (Ljava/lang/String;Z)V
      // 85d: goto 862
      // 860: astore 6
      // 862: iload 1
      // 863: ifeq 822
      // 866: goto 86a
      // 869: astore 3
      // 86a: aload 0
      // 86b: sipush -7976
      // 86e: sipush 5305
      // 871: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 874: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 877: ifeq 88e
      // 87a: aload 2
      // 87b: aload 0
      // 87c: sipush -7955
      // 87f: sipush 12643
      // 882: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 885: invokevirtual com/google/gson/JsonObject.get (Ljava/lang/String;)Lcom/google/gson/JsonElement;
      // 888: invokestatic com/larpclient/w.w (Lcom/google/gson/JsonElement;)Lcom/larpclient/w;
      // 88b: putfield com/larpclient/kz.x Lcom/larpclient/w;
      // 88e: goto 8b2
      // 891: astore 3
      // 892: sipush -8061
      // 895: sipush -8878
      // 898: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 89b: sipush -8026
      // 89e: sipush 19332
      // 8a1: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 8a4: bipush 1
      // 8a5: anewarray 4
      // 8a8: dup
      // 8a9: bipush 0
      // 8aa: aload 3
      // 8ab: invokevirtual java/lang/RuntimeException.toString ()Ljava/lang/String;
      // 8ae: aastore
      // 8af: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 8b2: aload 0
      // 8b3: sipush -8005
      // 8b6: sipush -8730
      // 8b9: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 8bc: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 8bf: ifeq 8d6
      // 8c2: aload 2
      // 8c3: aload 0
      // 8c4: sipush -8020
      // 8c7: sipush 22741
      // 8ca: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 8cd: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 8d0: invokestatic com/larpclient/qp.z (Lcom/google/gson/JsonObject;)Lcom/larpclient/qp;
      // 8d3: putfield com/larpclient/kz.O Lcom/larpclient/qp;
      // 8d6: goto 8fa
      // 8d9: astore 3
      // 8da: sipush -8064
      // 8dd: sipush -17436
      // 8e0: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 8e3: sipush -8008
      // 8e6: sipush 16744
      // 8e9: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 8ec: bipush 1
      // 8ed: anewarray 4
      // 8f0: dup
      // 8f1: bipush 0
      // 8f2: aload 3
      // 8f3: invokevirtual java/lang/RuntimeException.toString ()Ljava/lang/String;
      // 8f6: aastore
      // 8f7: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 8fa: aload 0
      // 8fb: sipush -8010
      // 8fe: sipush -22596
      // 901: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 904: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 907: ifeq 916
      // 90a: sipush -8125
      // 90d: sipush 3491
      // 910: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 913: goto 91f
      // 916: sipush -7995
      // 919: sipush -24566
      // 91c: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 91f: astore 3
      // 920: aload 0
      // 921: iload 1
      // 922: ifne 939
      // 925: aload 3
      // 926: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 929: ifeq 961
      // 92c: aload 2
      // 92d: aload 0
      // 92e: aload 3
      // 92f: invokevirtual com/google/gson/JsonObject.getAsJsonObject (Ljava/lang/String;)Lcom/google/gson/JsonObject;
      // 932: invokestatic com/larpclient/g.q (Lcom/google/gson/JsonObject;)Lcom/larpclient/g;
      // 935: putfield com/larpclient/kz.U Lcom/larpclient/g;
      // 938: aload 0
      // 939: sipush -8125
      // 93c: sipush 3491
      // 93f: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 942: invokevirtual com/google/gson/JsonObject.has (Ljava/lang/String;)Z
      // 945: ifne 961
      // 948: sipush -7946
      // 94b: sipush -30799
      // 94e: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 951: sipush -8056
      // 954: sipush -4664
      // 957: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 95a: bipush 0
      // 95b: anewarray 4
      // 95e: invokestatic com/larpclient/gw.a (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 961: goto 987
      // 964: astore 4
      // 966: sipush -8040
      // 969: sipush 17279
      // 96c: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 96f: sipush -8114
      // 972: sipush -25570
      // 975: invokestatic com/larpclient/kz.a (II)Ljava/lang/String;
      // 978: bipush 1
      // 979: anewarray 4
      // 97c: dup
      // 97d: bipush 0
      // 97e: aload 4
      // 980: invokevirtual java/lang/RuntimeException.toString ()Ljava/lang/String;
      // 983: aastore
      // 984: invokestatic com/larpclient/gw.b (Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Object;)V
      // 987: aload 2
      // 988: areturn
      // try (6 -> 20): 21 java/lang/RuntimeException
      // try (22 -> 43): 44 java/lang/RuntimeException
      // try (45 -> 66): 67 java/lang/RuntimeException
      // try (68 -> 82): 83 java/lang/RuntimeException
      // try (84 -> 98): 99 java/lang/RuntimeException
      // try (100 -> 125): 126 java/lang/RuntimeException
      // try (127 -> 147): 148 java/lang/RuntimeException
      // try (149 -> 158): 159 java/lang/RuntimeException
      // try (160 -> 169): 170 java/lang/RuntimeException
      // try (171 -> 188): 189 java/lang/RuntimeException
      // try (190 -> 204): 205 java/lang/RuntimeException
      // try (206 -> 220): 221 java/lang/RuntimeException
      // try (222 -> 236): 237 java/lang/RuntimeException
      // try (238 -> 252): 253 java/lang/RuntimeException
      // try (254 -> 268): 269 java/lang/RuntimeException
      // try (270 -> 284): 285 java/lang/RuntimeException
      // try (286 -> 303): 304 java/lang/RuntimeException
      // try (323 -> 337): 338 java/lang/RuntimeException
      // try (305 -> 376): 377 java/lang/RuntimeException
      // try (378 -> 403): 404 java/lang/RuntimeException
      // try (414 -> 428): 429 java/lang/RuntimeException
      // try (405 -> 460): 461 java/lang/RuntimeException
      // try (462 -> 487): 488 java/lang/RuntimeException
      // try (489 -> 514): 515 java/lang/RuntimeException
      // try (516 -> 530): 531 java/lang/RuntimeException
      // try (532 -> 546): 547 java/lang/RuntimeException
      // try (548 -> 562): 563 java/lang/RuntimeException
      // try (564 -> 578): 579 java/lang/RuntimeException
      // try (580 -> 594): 595 java/lang/RuntimeException
      // try (596 -> 621): 622 java/lang/RuntimeException
      // try (623 -> 637): 638 java/lang/RuntimeException
      // try (639 -> 653): 654 java/lang/RuntimeException
      // try (655 -> 669): 670 java/lang/RuntimeException
      // try (671 -> 680): 681 java/lang/RuntimeException
      // try (682 -> 696): 697 java/lang/RuntimeException
      // try (698 -> 707): 708 java/lang/RuntimeException
      // try (709 -> 717): 718 java/lang/RuntimeException
      // try (741 -> 749): 750 java/lang/RuntimeException
      // try (719 -> 753): 754 java/lang/RuntimeException
      // try (778 -> 796): 797 java/lang/RuntimeException
      // try (755 -> 800): 801 java/lang/RuntimeException
      // try (802 -> 810): 811 java/lang/RuntimeException
      // try (836 -> 850): 851 java/lang/RuntimeException
      // try (812 -> 854): 855 java/lang/RuntimeException
      // try (880 -> 894): 895 java/lang/RuntimeException
      // try (856 -> 898): 899 java/lang/RuntimeException
      // try (900 -> 914): 915 java/lang/RuntimeException
      // try (930 -> 944): 945 java/lang/RuntimeException
      // try (974 -> 1001): 1002 java/lang/RuntimeException
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
