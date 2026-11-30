package com.larpclient;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

final class mg {
   private final pp U;
   String E;
   String B = "";
   String e = "";
   List<JsonObject> x = List.of();
   JsonObject u;
   h7.s W;
   boolean X;
   private static  String[] a;
   private static  String[] b;

   mg(pp var1) {
      this.U = var1;
      this.E = null;
   }

   void g() {
      this.u = null;
      this.W = null;
   }

   void O() {
      this.u = null;
      this.x = List.of();
   }

   a_ D() {
      return this.U.A(a(-17574, -16027), this.e, 32, var1 -> this.e = var1);
   }

   void x() {
      this.U.b(a(-17568, 32663), this.W.name());
      this.U
         .text(
            "Larp "
               + this.W.larpVersion()
               + " · Minecraft "
               + this.W.minecraftVersion()
               + "\n"
               + this.W.modules()
               + " modules, "
               + this.W.enabled()
               + " enabled"
         );
      this.U.text(a(-17644, 17096));
      this.U.A(a(-17607, 12039), this.B, 32, var1 -> this.B = var1);
      this.U.z(a(-17643, 12504), () -> {
         this.W = null;
         this.U.b = false;
         this.U.build();
      });
      this.U.z(a(-17634, 30399), () -> this.k(false)).m = true;
   }

   void o() {
      boolean var10000 = mz.Y;
      String var2 = this.U.aN.toLowerCase(Locale.ROOT);
      boolean var1 = var10000;

      for (String var4 : this.U.al.listProfiles()) {
         if (!var1) {
            if (!var4.toLowerCase(Locale.ROOT).contains(var2)) {
               continue;
            }

            String var10002 = var4;
            if (!var1) {
               var10002 = var4.equals(this.U.al.getActiveProfile()) ? a(-17591, 358) : a(-17638, 16998);
            }

            boolean var10003;
            label73: {
               if (this.u == null) {
                  var10003 = var4.equals(this.E);
                  if (var1) {
                     break label73;
                  }

                  if (var10003) {
                     var10003 = true;
                     break label73;
                  }
               }

               var10003 = false;
            }

            label65: {
               this.U.t(var4, var10002, var10003, () -> {
                  this.u = null;
                  this.E = var4;
                  this.U.N = 0;
                  this.U.build();
               });
               boolean var5 = var4.equals(this.U.al.getActiveProfile());
               this.U.g(var5 ? a(-17601, -20334) : a(-17625, 17336), () -> {
                  boolean var3 = mz.Y;
                  if (var5) {
                     this.a(var4);
                     if (!var3) {
                        return;
                     }
                  }

                  this.Z(var4);
               });
               pp var8 = this.U;
               String var10001 = a(-17560, 9299);
               mg var9 = this;
               String var10 = var4;
               if (!var1) {
                  var8.g(var10001, () -> this.C(var4));
                  if (var5) {
                     break label65;
                  }

                  var8 = this.U;
                  var10001 = a(-17554, 26420);
                  var9 = this;
                  var10 = var4;
               }

               var8.g(var10001, () -> this.R(var10));
            }

            if (!var1) {
               continue;
            }
         }
         break;
      }

      for (JsonObject var6 : this.x) {
         String var7 = h7.w(var6, a(-17555, 28742), 32);
         if (var7.toLowerCase(Locale.ROOT).contains(var2)) {
            this.U.t(var7, this.X ? a(-17657, -5362) : "Shared · " + kd.G(var6), this.u == var6, () -> {
               this.u = var6;
               this.U.N = 0;
               this.U.build();
            });
            if (var1) {
               break;
            }
         }
      }
   }

   void J() {
      boolean var1 = mz.Y;
      mg var10000 = this;
      if (!var1) {
         if (this.u != null) {
            this.b();
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.E == null) {
            return;
         }

         var10000 = this;
      }

      String var2 = var10000.E;
      boolean var3 = var2.equals(this.U.al.getActiveProfile());
      Optional var4 = this.x.stream().filter(var1x -> h7.w(var1x, a(-17646, 6392), 32).equals(var2)).findFirst();
      String var5 = var3 ? a(-17621, -1849) : a(-17587, 31176);
      if (!var1) {
         if (var4.isPresent()) {
            String var9;
            label71: {
               Object var10001 = this;
               if (!var1) {
                  if (this.X) {
                     var9 = a(-17651, 6290);
                     break label71;
                  }

                  var10001 = var4.get();
               }

               var9 = " · Shared, " + kd.G((JsonObject)var10001).toLowerCase(Locale.ROOT);
            }

            var5 = var5 + var9;
         }

         this.U.b(var2, var5);
      }

      label83: {
         pp var6 = this.U;
         if (!var1) {
            if (!this.U.aD.isEmpty()) {
               this.U.option(a(-17563, -25145), this.U.aD, () -> {
                  this.U.I().keyboardHandler.setClipboard(this.U.aD);
                  this.U.aU = a(-17603, -25924);
               });
            }

            this.U.option(a(-17625, 17336), a(-17470, 23345), () -> this.Z(var2));
            this.U.option(a(-17553, -16585), a(-17547, 6595), () -> this.a(var2));
            var10000 = this;
            if (var1) {
               break label83;
            }

            var6 = this.U;
         }

         if (var6.aE.C()) {
            var10000 = this;
            if (var1) {
               break label83;
            }

            if (this.X) {
               this.U
                  .option(
                     a(-17614, 28995),
                     a(-17652, 25285),
                     () -> this.U
                        .u("Upload an experimental copy?\nSaved “" + var2 + "” goes to experimental storage.", a(-17664, -32615), () -> this.T(var2, true))
                  );
            }
         }

         this.U.option(a(-17635, 8091), a(-17561, -14933), () -> this.C(var2));
         this.U.option(a(-17650, -17886), a(-17590, 6512), () -> this.U.U(a(-17466, 30772), var2 + " copy"));
         var10000 = this;
      }

      pp var8 = var10000.U;
      String var10 = a(-17649, 28637);
      String var10002 = a(-17565, 8872);
      Runnable var10003 = () -> this.U.U(a(-17592, 32129), var2);
      if (!var1) {
         var8.option(var10, var10002, var10003);
         if (var3) {
            return;
         }

         this.U.c();
         var8 = this.U;
         var10 = a(-17554, 26420);
         var10002 = a(-17573, -28222);
         var10003 = () -> this.R(var2);
      }

      var8.option(var10, var10002, var10003);
   }

   private void Z(String var1) {
      this.U.u("Load “" + var1 + "”?\nYour live settings are replaced with this config.", a(-17619, 14191), () -> {
         this.U.aU = this.U.al.loadProfile(var1) ? "Loaded " + var1 : a(-17597, 8602);
         this.U.build();
      });
   }

   private void a(String var1) {
      this.U.u("Save changes to “" + var1 + "”?\nThe saved config is replaced with your current settings.", a(-17559, 25004), () -> {
         this.U.x.rememberView();

         try {
            this.U.al.saveCurrentAs(var1, true);
            this.U.aU = "Saved " + var1;
         } catch (IOException var3) {
            gw.b(a(-17645, 15002), a(-17632, 10429), var3.toString());
            this.U.aU = "Save failed: " + var3.getMessage();
         }

         this.U.build();
      });
   }

   void q() {
      String var1 = this.U.al.getActiveProfile();
      this.U
         .x(
            "Reset “"
               + var1
               + "” to defaults?\nEvery module, setting, keybind, HUD position and theme color in your active config goes back to how a fresh install starts. Other saved configs stay. This cannot be undone.",
            a(-17556, 16505),
            () -> {
               try {
                  this.U.al.resetActiveProfile();
                  this.U.aU = "Reset " + var1 + " to defaults";
               } catch (IOException var3) {
                  gw.b(a(-17544, 12465), a(-17596, -9583), var1, var3.toString());
                  this.U.aU = "Settings reset, but saving failed: " + var3.getMessage();
               }

               this.U.build();
            }
         );
   }

   private void R(String var1) {
      this.U.x("Delete “" + var1 + "”?\nThe saved file is removed from this computer. This cannot be undone.", a(-17554, 26420), () -> {
         try {
            this.U.al.deleteSavedProfile(var1);
            this.E = null;
            this.U.aU = a(-17546, -15665);
         } catch (IOException var3) {
            gw.b(a(-17645, 15002), a(-17469, -31567), var3.toString());
            this.U.aU = "Delete failed: " + var3.getMessage();
         }

         this.U.build();
      });
   }

   private void C(String var1) {
      this.U.aD = "";
      this.U
         .u(
            "Share “" + var1 + "”\nIt gets uploaded to larpclient.com and the code is copied to your clipboard. Only people with the code can open it.",
            a(-17635, 8091),
            () -> this.T(var1, false)
         );
   }

   private void T(String var1, boolean var2) {
      boolean var3 = mz.Y;

      try {
         JsonObject var4 = h7.t(var1, this.U.al.readSavedProfile(var1), this.U.f());
         this.U.aD = "";
         this.U
            .S(
               a(-17585, 27969),
               var2 ? this.U.aE.C(a(-17576, -25667), a(-17581, -8517), var4, null) : this.U.aE.X.E(a(-17609, -22406), a(-17659, 23494), var4, true, null),
               var2x -> {
                  boolean var3x = mz.Y;
                  String var10000x = kd.W(var2x, a(-17631, 11110));
                  if (!var3x) {
                     kd.W(var2x, a(-17586, -10761));
                     if (var2) {
                        this.U.aU = a(-17463, 5304);
                        if (!var3x) {
                           return;
                        }
                     }

                     this.U.aD = kd.O(var2x);

                     try {
                        this.U.I().keyboardHandler.setClipboard(this.U.aD);
                        this.U.aU = a(-17661, 800);
                        var10000x = a(-17645, 15002);
                     } catch (RuntimeException var6x) {
                        this.U.aU = a(-17564, -1111);
                        gw.b(a(-17645, 15002), a(-17648, -2494), var6x.toString());
                        return;
                     }
                  }

                  try {
                     gw.C(var10000x, a(-17620, -840));
                  } catch (RuntimeException var5x) {
                     this.U.aU = a(-17564, -1111);
                     gw.b(a(-17645, 15002), a(-17648, -2494), var5x.toString());
                  }
               }
            );
      } catch (IOException var5) {
         gw.b(a(-17645, 15002), a(-17542, -26156), var5.toString());
         this.U.aU = a(-17464, -17308);
         this.U.build();
      } catch (IllegalArgumentException var6) {
         String var7;
         pp var10000;
         label27: {
            gw.b(a(-17645, 15002), a(-17548, 14422), var1, var6.getMessage());
            var10000 = this.U;
            IllegalArgumentException var10001 = var6;
            if (!var3) {
               if (var6.getMessage() == null) {
                  var7 = a(-17588, 25761);
                  break label27;
               }

               var10001 = var6;
            }

            var7 = var10001.getMessage();
         }

         var10000.aU = var7;
         this.U.build();
      }
   }

   void b() {
      boolean var1;
      mg var10000;
      var1 = mz.Y;
      var10000 = this;
      label65:
      if (!var1) {
         if (this.X) {
            var10000 = this;
            if (var1) {
               break label65;
            }

            if (!this.U.aE.C()) {
               this.U.b(a(-17537, 27461), "");
               this.U.text(a(-17545, 22534));
               return;
            }
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.u == null) {
            return;
         }

         var10000 = this;
      }

      label68: {
         String var2 = h7.w(var10000.u, a(-17555, 28742), 32);
         String var3 = "Updated " + h7.w(this.u, a(-17578, -2717), 40);
         if (!var1) {
            if (!this.X) {
               this.U.b(var2, kd.G(this.u) + " · " + var3);
               String var4 = h7.w(this.u, a(-17543, -30450), 500);
               if (!var1) {
                  if (!var4.isBlank()) {
                     this.U.text("Review reason: " + var4);
                  }

                  this.U.option(a(-17599, 19052), kd.O(this.u), () -> {
                     this.U.I().keyboardHandler.setClipboard(kd.O(this.u));
                     this.U.aU = a(-17540, -16800);
                  });
                  this.U.option(a(-17605, 9600), a(-17616, -14078), () -> this.s(kd.O(this.u)));
                  this.U.option(a(-17557, 23406), a(-17630, 14118), () -> this.t(a(-17569, 9993), a(-17580, 29375), a(-17562, -6135)));
               }

               String var5 = this.u.get(a(-17549, -3144)).getAsString();
               Set var6 = Set.of(a(-17571, -30099), a(-17465, 8147));
               if (!var1) {
                  if (var6.contains(var5)) {
                     this.U.option(a(-17550, 29503), a(-17608, 32478), () -> this.t(a(-17655, 12119), a(-17558, -18303), a(-17624, -27108)));
                  }

                  var6 = Set.of(a(-17602, 16127), a(-17468, 11341), a(-17567, -22311));
               }

               if (var6.contains(var5)) {
                  this.U.option(a(-17600, -5985), a(-17653, -5533), () -> this.t(a(-17611, 13660), a(-17589, 23632), a(-17539, -13245)));
               }

               this.U.c();
               this.U
                  .option(
                     a(-17639, -6906),
                     a(-17637, 1153),
                     () -> this.t(
                        a(-17593, -15949), "Delete “" + var2 + "” from the cloud?\nIts share code is revoked. This cannot be undone.", a(-17554, 26420)
                     )
                  );
               if (!var1) {
                  return;
               }
            }

            this.U.b(var2, "Experimental storage · " + var3);
            this.U.option(a(-17583, -16237), a(-17582, -29170), () -> this.U.S(a(-17654, -27876), this.U.aE.C(a(-17628, 4960), this.w(), null, null), this::k));
            this.U.option(a(-17595, -31532), a(-17642, -20590), () -> {
               String var1x = kd.W(this.u, a(-17586, -10761));
               this.U.S(a(-17538, 27630), this.U.aE.C(a(-17584, 9417), this.w() + "/revision", null, null), var2x -> {
                  boolean var3x = mz.Y;
                  if (!var1x.equals(kd.W(var2x, a(-17610, -23907)))) {
                     this.U.aU = a(-17641, 14973);
                     this.K(true);
                     if (!var3x) {
                        return;
                     }
                  }

                  this.U.aU = a(-17633, 27587);
               });
            });
            if (var1) {
               break label68;
            }
         }

         if (this.E == null) {
            this.E = this.U.al.getActiveProfile();
         }

         this.U
            .option(
               a(-17618, -25973),
               "From saved “" + this.E + "” (choose it in My Configs)",
               () -> this.U
                  .u("Replace the server copy?\nThe experimental copy is replaced with saved local config “" + this.E + "”.", a(-17606, -8775), this::j)
            );
         this.U.c();
      }

      this.U
         .option(
            a(-17647, -10978),
            a(-17472, 13943),
            () -> this.U
               .x(
                  a(-17572, -29547),
                  a(-17627, 27775),
                  () -> this.U.S(a(-17579, 12825), this.U.aE.C(a(-17566, -25424), this.w(), null, kd.W(this.u, a(-17586, -10761))), var1x -> {
                     j(var1x);
                     this.K(false);
                  })
               )
         );
   }

   private String w() {
      return "/api/profiles/" + kd.W(this.u, a(-17631, 11110));
   }

   private void j() {
      boolean var1 = mz.Y;

      try {
         JsonObject var2 = h7.t(this.E, this.U.al.readSavedProfile(this.E), this.U.f());
         var2.addProperty(a(-17586, -10761), kd.W(this.u, a(-17586, -10761)));
         this.U.S(a(-17577, 17618), this.U.aE.C(a(-17622, 24606), this.w(), var2, null), var1x -> {
            kd.W(var1x, a(-17586, -10761));
            this.K(false);
         });
      } catch (IOException var3) {
         gw.b(a(-17645, 15002), a(-17663, -2385), var3.toString());
         this.U.aU = a(-17656, -5477);
         this.U.build();
      } catch (IllegalArgumentException var4) {
         String var5;
         pp var10000;
         label22: {
            gw.b(a(-17645, 15002), a(-17598, -9098), this.E, var4.getMessage());
            var10000 = this.U;
            IllegalArgumentException var10001 = var4;
            if (!var1) {
               if (var4.getMessage() == null) {
                  var5 = a(-17660, 6598);
                  break label22;
               }

               var10001 = var4;
            }

            var5 = var10001.getMessage();
         }

         var10000.aU = var5;
         this.U.build();
      }
   }

   private CompletableFuture<JsonObject> F(JsonObject var1, String var2) {
      if (!Set.of(a(-17612, 6350), a(-17629, -17284), a(-17658, 7800), a(-17593, -15949)).contains(var2)) {
         throw new IllegalArgumentException(a(-17541, -6478));
      }

      JsonObject var3 = new JsonObject();
      var3.addProperty(a(-17467, -26506), var2);
      var3.addProperty(a(-17586, -10761), kd.W(var1, a(-17586, -10761)));
      return this.U.aE.X.E(a(-17609, -22406), "/api/configs/" + kd.W(var1, a(-17631, 11110)) + "/actions", var3, true, null);
   }

   private void t(String var1, String var2, String var3) {
      Runnable var5;
      label16: {
         boolean var4 = mz.Y;
         var5 = () -> this.U.S(a(-17613, 16590), this.F(this.u, var1), var2x -> {
            boolean var3x = mz.Y;
            label18:
            if (!var3x) {
               if (var1.equals(a(-17593, -15949))) {
                  j(var2x);
                  if (!var3x) {
                     break label18;
                  }
               }

               kd.O(var2x);
               kd.G(var2x);
               kd.W(var2x, a(-17586, -10761));
            }

            if (var1.equals(a(-17612, 6350))) {
               this.U.aD = kd.O(var2x);
            }

            this.K(false);
         });
         if (!var4) {
            if (!var1.equals(a(-17662, -15980))) {
               break label16;
            }

            this.U.x(var2, var3, var5);
         }

         if (!var4) {
            return;
         }
      }

      this.U.u(var2, var3, var5);
   }

   private static void j(JsonObject var0) {
      if (!h7.k(var0.get(a(-17471, -3668)))) {
         throw h9.m();
      }
   }

   void K(boolean var1) {
      com.larpclient.pp var6 = null;
      boolean var2;
      String var3;
      String var5;
      label25: {
         var3 = this.U.aU;
         var2 = mz.Y;
         mg var10000 = this;
         if (!var2) {
            if (this.u == null) {
               var5 = "";
               break label25;
            }

            var10000 = this;
         }

         var5 = kd.W(var10000.u, a(-17631, 11110));
      }

      String var4;
      CompletableFuture var7;
      String var10001;
      label19: {
         var4 = var5;
         var6 = this.U;
         var10001 = a(-17640, -22254);
         mg var10002 = this;
         if (!var2) {
            if (this.X) {
               var7 = this.U.aE.z();
               break label19;
            }

            var10002 = this;
         }

         var7 = var10002.U.aE.X.y(a(-17626, 998), true);
      }

      var6.S(var10001, var7, var4x -> {
         this.x = kd.L(var4x, this.X);
         this.u = this.x.stream().filter(var1xx -> kd.W(var1xx, a(-17604, 27000)).equals(var4)).findFirst().orElse(null);
         this.U.aU = var1 ? var3 : a(-17551, -3329);
      });
   }

   void s(String var1) {
      this.U.S(a(-17594, 6114), this.U.aE.X.y("/api/configs/import/" + var1, false), this::k);
   }

   private void k(JsonObject var1) {
      try {
         this.W = h7.e(var1, this.U.f());
         this.B = this.W.name();
         this.U.N = 0;
         hg.m(a(-17645, 15002), hg.l.t);
         this.U.aU = a(-17615, -14221);
      } catch (IllegalArgumentException var3) {
         hg.m(a(-17645, 15002), hg.l.g);
         gw.b(a(-17645, 15002), a(-17552, 19437), var3.getMessage());
         this.U.aU = var3.getMessage();
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   void k(boolean var1) {
      boolean var10000 = mz.Y;
      h7.r(this.B);
      boolean var2 = var10000;
      kn var6 = this.U.al;
      mg var10001 = this;
      if (var2) {
         try {
            var6.importProfile(var10001.B, this.W.config(), var1, this.U.f());
            String var3 = this.B;
            this.W = null;
            this.U.b = false;
            this.E = var3;
            this.U.D("Saved as “" + var3 + "”\nLoad it now and replace your live settings?", a(-17625, 17336), () -> {
               this.U.aU = this.U.al.loadProfile(var3) ? a(-17570, 17072) : a(-17636, -539);
               this.U.build();
            }, a(-17623, -20587));
         } catch (IOException var4) {
            gw.b(a(-17645, 15002), a(-17663, -2385), var4.toString());
            this.U.aU = a(-17617, -32300);
            this.U.build();
         }
      } else if (this.U.al.profileExists(this.B) && !var1) {
         this.U.u("Replace local “" + this.B + "”?\nYour live settings stay unchanged until you load it.", a(-17575, 23953), () -> this.k(true));
      } else {
         label19:
         try {
            var6 = this.U.al;
            var10001 = this;
            break label19;
         } catch (IOException var5) {
            gw.b(a(-17645, 15002), a(-17663, -2385), var5.toString());
            this.U.aU = a(-17617, -32300);
            this.U.build();
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
