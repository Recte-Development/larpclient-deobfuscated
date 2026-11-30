package com.larpclient.loader.features.q8;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.larpclient.gw;
import com.larpclient.kr;
import com.larpclient.loader.uo;
import com.larpclient.mixin.SkinTextureProcessInvoker;
import com.larpclient.module.x3;
import com.mojang.blaze3d.platform.NativeImage;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.core.ClientAsset.ResourceTexture;
import net.minecraft.core.ClientAsset.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;

public final class bw implements uo {
   private final AtomicLong k = new AtomicLong();
   private Identifier m;
   private boolean B;
   private volatile boolean P;
   private volatile String o = "Select a skin or enter a username";
   private String i = "";
   private String J = "";
   private long E;
   private long h;
   private String H = "";
   private boolean M;
   private static  String[] a;
   private static  String[] b;

   public String status() {
      return this.o;
   }

   public void report(String var1) {
      this.o = var1;
   }

   public boolean holdsTexture() {
      return this.m != null;
   }

   public void forget(boolean var1) {
      int var2 = __$h.e;
      bw var10000 = this;
      if (var2 == 0) {
         this.J = "";
         if (var1) {
            this.H = "";
         }

         var10000 = this;
      }

      var10000.h = 0L;
   }

   public void edited(String var1) {
      this.k.incrementAndGet();
      this.M = true;
      this.h = 0L;
      this.i = var1.strip();
      this.E = System.nanoTime();
   }

   public void chosen() {
      this.h = 0L;
   }

   public void release() {
      this.k.incrementAndGet();
      this.m();
      this.J = this.H = "";
   }

   public void restore() {
      this.release();
      this.o = "Original skin restored";
   }

   public void tick(com.larpclient.loader.uo.n var1) {
      byte var8 = 0;
      long var9 = 0;
      int var2;
      String var3;
      long var4;
      bw var7;
      label56: {
         int var10000 = __$h.e;
         var3 = var1.copyPlayer().strip();
         var2 = var10000;
         var4 = System.nanoTime();
         boolean var6 = var3.equals(this.i);
         if (var2 == 0) {
            if (!var6) {
               this.i = var3;
               this.E = var4;
            }

            var7 = this;
            if (var2 != 0) {
               break label56;
            }

            var6 = this.P;
         }

         if (var6) {
            return;
         }

         var7 = this;
      }

      long var10001;
      label58: {
         var8 = (byte)(var7.M ? 1 : 0);
         label41:
         if (var2 == 0) {
            if (!var7.M) {
               var8 = (byte)(var3.equals(this.J) ? 1 : 0);
               if (var2 != 0) {
                  break label41;
               }

               if (var8 != 0) {
                  var8 = (byte)(var1.skin().equals(this.H) ? 1 : 0);
                  if (var2 != 0) {
                     break label41;
                  }

                  if (var8 != 0) {
                     return;
                  }
               }
            }

            var9 = var4 - this.E;
            var10001 = 600000000L;
            if (var2 != 0) {
               break label58;
            }

            long var10;
            var8 = (byte)((var10 = var9 - 600000000L) == 0L ? 0 : (var10 < 0L ? -1 : 1));
         }

         if (var8 < 0) {
            return;
         }

         var9 = var4;
         var10001 = this.h;
      }

      if (var9 >= var10001) {
         this.applySelection(var1);
      }
   }

   public void applySelection(com.larpclient.loader.uo.n var1) {
      String var10 = null;
      bw var11xx = null;
      JsonObject var41 = null;
      int var2;
      bw var9;
      label79: {
         var2 = __$h.e;
         boolean var10000 = var1.loading();
         if (var2 == 0) {
            if (!var10000) {
               return;
            }

            var9 = this;
            if (var2 != 0) {
               break label79;
            }

            var10000 = this.P;
         }

         if (var10000) {
            this.k.incrementAndGet();
            this.M = true;
            return;
         }

         var9 = this;
      }

      String var3;
      String var4;
      var9.M = false;
      var3 = var1.copyPlayer().strip();
      var4 = var1.skin();
      var10 = var3;
      label69:
      if (var2 == 0) {
         if (!var3.isEmpty()) {
            var10 = var3;
            if (var2 != 0) {
               break label69;
            }

            if (!x3.H(var3)) {
               this.o = "Enter a Minecraft username (1 to 16 characters)";
               return;
            }
         }

         var10 = var3;
      }

      label81: {
         label82: {
            if (var2 == 0) {
               if (!var10.isEmpty()) {
                  break label82;
               }

               var10 = var4;
            }

            String var10001 = "None";
            if (var2 == 0) {
               if (var10.equals(var10001)) {
                  break label81;
               }

               var10 = var4;
               var10001 = "Default";
            }

            if (var10.equals(var10001)) {
               break label81;
            }
         }

         long var5;
         String var14;
         label48: {
            var5 = this.k.incrementAndGet();
            this.P = true;
            var14 = var3;
            if (var2 == 0) {
               if (var3.isEmpty()) {
                  var14 = "Loading " + var4;
                  break label48;
               }

               var14 = var3;
            }

            var14 = "Looking up " + var14 + "...";
         }

         this.o = var14;
         Path var7 = var1.folder();
         Minecraft var8 = Minecraft.getInstance();
         var1.worker()
            .execute(
               () -> {
                  NativeImage var9x = null;
                  int var8x = __$h.e;
                  boolean var24 = false /* VF: Semaphore variable */;

                  Minecraft var44;
                  bw var10001x;
                  label303: {
                     label284: {
                        try {
                           byte[] var10x;
                           boolean var11x;
                           label262: {
                              label286: {
                                 label287: {
                                    var24 = true;
                                    var11x = false;
                                    String var10000x = var3;
                                    if (var8x == 0) {
                                       if (var3.isEmpty()) {
                                          break label287;
                                       }

                                       var10000x = "https://api.mojang.com/users/profiles/minecraft/" + var3;
                                    }

                                    JsonObject var12x = kr.Q(var10000x, 8192);
                                    String var13x = var12x.get("id").getAsString();
                                    String var39 = var13x;
                                    if (var8x == 0) {
                                       if (!var13x.matches("[a-fA-F0-9]{32}")) {
                                          throw new IllegalArgumentException("Invalid player profile");
                                       }

                                       var39 = "https://sessionserver.mojang.com/session/minecraft/profile/" + var13x;
                                    }

                                    JsonObject var14x = kr.Q(var39, 32768);
                                    JsonObject var15 = null;
                                    Iterator var16 = var14x.getAsJsonArray("properties").iterator();

                                    label253: {
                                       while (true) {
                                          if (var16.hasNext()) {
                                             JsonElement var17 = (JsonElement)var16.next();
                                             JsonObject var18 = var17.getAsJsonObject();
                                             if (var8x != 0) {
                                                break;
                                             }

                                             label247: {
                                                JsonElement var40 = var18.get("name");
                                                if (var8x == 0) {
                                                   if (!var40.getAsString().equals("textures")) {
                                                      break label247;
                                                   }

                                                   var40 = JsonParser.parseString(
                                                      new String(Base64.getDecoder().decode(var18.get("value").getAsString()), StandardCharsets.UTF_8)
                                                   );
                                                }

                                                var15 = var40.getAsJsonObject().getAsJsonObject("textures").getAsJsonObject("SKIN");
                                             }

                                             if (var8x == 0) {
                                                continue;
                                             }
                                          }

                                          var41 = var15;
                                          if (var8x != 0) {
                                             break label253;
                                          }

                                          if (var15 == null) {
                                             throw new IllegalArgumentException("Player has no public skin");
                                          }
                                          break;
                                       }

                                       var41 = var15.get("url");
                                    }

                                    String var33 = var41.getAsString().replace("http://", "https://");
                                    boolean var42 = var33.matches("https://textures\\.minecraft\\.net/texture/[a-fA-F0-9]+");
                                    if (var8x == 0) {
                                       if (!var42) {
                                          throw new IllegalArgumentException("Unexpected texture URL");
                                       }

                                       var42 = var15.has("metadata");
                                    }

                                    label234: {
                                       label290: {
                                          if (var8x == 0) {
                                             if (!var42) {
                                                break label290;
                                             }

                                             var42 = "slim".equals(var15.getAsJsonObject("metadata").get("model").getAsString());
                                          }

                                          if (var8x != 0) {
                                             break label234;
                                          }

                                          if (var42) {
                                             var42 = true;
                                             break label234;
                                          }
                                       }

                                       var42 = false;
                                    }

                                    var11x = var42;
                                    var10x = kr.I(var33, 131072);
                                    if (var8x == 0) {
                                       break label286;
                                    }
                                 }

                                 Path var29 = var7.resolve(var4).normalize();
                                 boolean var43 = var29.getParent().equals(var7.normalize());
                                 if (var8x == 0) {
                                    if (!var43) {
                                       throw new IllegalArgumentException("Choose a PNG from the skins folder");
                                    }

                                    var43 = var4.toLowerCase(Locale.ROOT).endsWith(".png");
                                 }

                                 if (!var43) {
                                    throw new IllegalArgumentException("Choose a PNG from the skins folder");
                                 }

                                 InputStream var31 = Files.newInputStream(var29);

                                 try {
                                    var10x = var31.readNBytes(131073);
                                    if (var8x != 0) {
                                       break label262;
                                    }
                                 } catch (Throwable var26) {
                                    if (var8x == 0 && var31 != null) {
                                       try {
                                          var31.close();
                                       } catch (Throwable var25) {
                                          var26.addSuppressed(var25);
                                       }
                                    }

                                    throw var26;
                                 }

                                 if (var31 != null) {
                                    var31.close();
                                 }
                              }

                              x3.k(var10x);
                           }

                           var9x = NativeImage.read(new ByteArrayInputStream(var10x));
                           var9x = SkinTextureProcessInvoker.larpProcessSkin(var9x, "Skin Changer");
                           NativeImage var30 = var9x;
                           var9x = null;
                           boolean var32 = var11x;
                           var44 = var8;
                           var10001x = this;
                           if (var8x != 0) {
                              var24 = false;
                              break label303;
                           }

                           var8.execute(() -> {
                              label33: {
                                 int var8xx = __$h.e;
                                 long var13xx;
                                 int var10000xx = (var13xx = var5 - this.k.get()) == 0L ? 0 : (var13xx < 0L ? -1 : 1);
                                 if (var8xx == 0) {
                                    if (var10000xx != 0) {
                                       break label33;
                                    }

                                    var10000xx = (var1.loading() ? 1 : 0);
                                 }

                                 if (var10000xx != 0) {
                                    try {
                                       String var12xx;
                                       label24: {
                                          Identifier var9xx = com.larpclient.mw.N("skin-changer-" + var5, var30);
                                          this.m();
                                          this.m = var9xx;
                                          this.B = var32;
                                          var11xx = this;
                                          var12xx = var3;
                                          if (var8xx == 0) {
                                             this.J = var3;
                                             this.H = var4;
                                             var11xx = this;
                                             if (var3.isEmpty()) {
                                                var12xx = var4;
                                                break label24;
                                             }

                                             var12xx = var3;
                                          }

                                          var12xx = "Copied " + var12xx;
                                       }

                                       var11xx.o = var12xx;
                                       gw.C("SkinChanger", "Skin applied: {}, model={}", new Object[]{this.o, var1.model()});
                                    } catch (RuntimeException var10xx) {
                                       var30.close();
                                       this.o = "Texture registration failed";
                                       gw.F("SkinChanger", "GPU registration failed; previous skin retained", var10xx);
                                    }

                                    return;
                                 }
                              }

                              var30.close();
                           });
                           var24 = false;
                        } catch (Exception var27) {
                           if (var8x != 0) {
                              var24 = false;
                              return;
                           }

                           var8.execute(() -> {
                              int var5xx = __$h.e;
                              long var6;
                              int var10000xx = (var6 = var5 - this.k.get()) == 0L ? 0 : (var6 < 0L ? -1 : 1);
                              if (var5xx == 0) {
                                 if (var10000xx != 0) {
                                    return;
                                 }

                                 var10000xx = (var1.loading() ? 1 : 0);
                              }

                              if (var10000xx != 0) {
                                 this.o = "Skin failed: " + var27.getMessage();
                                 this.h = System.nanoTime() + 30000000000L;
                                 gw.F("SkinChanger", "Resolve/decode failed; original or previous skin retained", var27);
                              }
                           });
                           var24 = false;
                           break label284;
                        } finally {
                           if (var24) {
                              if (var8x == 0) {
                                 if (var9x != null) {
                                    var9x.close();
                                 }

                                 var8.execute(() -> this.P = false);
                              }
                           }
                        }

                        if (var9x != null) {
                           var9x.close();
                        }

                        var44 = var8;
                        var10001x = this;
                        break label303;
                     }

                     if (var9x != null) {
                        var9x.close();
                     }

                     var8.execute(() -> this.P = false);
                     return;
                  }

                  var44.execute(() -> this.P = false);
               }
            );
         return;
      }

      this.k.incrementAndGet();
      this.m();
      this.J = var3;
      var9 = this;
      String var12 = var4;
      if (var2 == 0) {
         this.H = var4;
         var9 = this;
         var12 = var4.equals("Default") ? "Default Minecraft skin" : "Original skin";
      }

      var9.o = var12;
   }

   private void m() {
      com.larpclient.mw.h(this.m);
      this.m = null;
   }

   public PlayerSkin replace(PlayerSkin var1, com.larpclient.loader.uo.n var2) {
      net.minecraft.world.entity.player.PlayerModelType var11 = null;
      PlayerModelType var13 = null;
      int var3 = __$h.e;
      if (var1 == null) {
         return null;
      }

      String var4;
      String var5;
      bw var9;
      label65: {
         label64: {
            var4 = var2.skin();
            var5 = var2.model();
            String var10000 = var4;
            if (var3 == 0) {
               if (!var4.equalsIgnoreCase("None")) {
                  break label64;
               }

               var10000 = var2.copyPlayer();
            }

            if (var10000.isBlank()) {
               var9 = this;
               if (var3 != 0) {
                  break label65;
               }

               if (this.m == null) {
                  return var1;
               }
            }
         }

         var9 = this;
      }

      Object var6;
      label53: {
         var6 = var9.m == null
            ? (var4.equalsIgnoreCase("Default") ? DefaultPlayerSkin.getDefaultSkin().body() : var1.body())
            : new ResourceTexture(this.m, this.m);
         var9 = this;
         if (var3 == 0) {
            if (this.m == null) {
               var11 = var4.equalsIgnoreCase("Default") ? DefaultPlayerSkin.getDefaultSkin().model() : var1.model();
               break label53;
            }

            var9 = this;
         }

         var11 = var9.B ? PlayerModelType.SLIM : PlayerModelType.WIDE;
      }

      label47: {
         PlayerModelType var7 = var11;
         String var12 = var5;
         if (var3 == 0) {
            if (var5.equalsIgnoreCase("Auto")) {
               var13 = var7;
               break label47;
            }

            var12 = var5;
         }

         var13 = var12.equalsIgnoreCase("Slim") ? PlayerModelType.SLIM : PlayerModelType.WIDE;
      }

      PlayerModelType var8 = var13;
      return new PlayerSkin((Texture)var6, var1.cape(), var1.elytra(), var8, var1.secure());
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
