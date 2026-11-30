package com.larpclient.loader.features.q8;

import com.larpclient.gw;
import com.larpclient.p6;
import com.larpclient.loader.uq;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Pattern;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.GameType;
import net.minecraft.world.scores.PlayerTeam;

public final class b9 implements uq {
   private static  Pattern f;
   private final b9.y I = new b9.y();
   private final Set<String> s = new HashSet<>();
   private static final int z = 32;
   private static final int N = 20;
   private final Set<String> E = new HashSet<>();
   private static  String L;
   private int l;
   private static  String[] a;
   private static  String[] b;

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public List<com.larpclient.module.x5.x> snapshot(Set<String> var1) {
      Minecraft var3 = Minecraft.getInstance();
      ArrayList var4 = new ArrayList();
      int var10000 = __$h.e;
      ClientPacketListener var5 = var3.getConnection();
      int var2 = var10000;
      if (var5 != null && var3.level != null) {
         HashSet var6 = new HashSet();
         Iterator var7 = var5.getOnlinePlayers().iterator();

         label154: {
            Iterator var17;
            while (true) {
               Iterator var22;
               if (var7.hasNext()) {
                  PlayerInfo var8 = (PlayerInfo)var7.next();
                  if (var2 != 0) {
                     PlayerTeam var12 = (PlayerTeam)var8;
                     if (var2 != 0) {
                        return var4;
                     }

                     var17 = var12.getPlayers().iterator();
                     break;
                  }

                  String var9 = var8.getProfile().name();
                  boolean var19 = var6.add(var9.toLowerCase(Locale.ROOT));
                  PlayerInfo var20;
                  if (var2 == 0) {
                     if (!f.matcher(var9).matches()) {
                        continue;
                     }

                     var20 = var8;
                     if (var2 == 0) {
                        if (!V(var8, var1)) {
                           continue;
                        }

                        var20 = var8;
                     }
                  } else {
                     if (!var19) {
                        continue;
                     }

                     var20 = var8;
                  }

                  com.larpclient.module.x5.l var10 = var20.getGameMode() == GameType.SPECTATOR
                     ? com.larpclient.module.x5.l.k
                     : (var3.level.getPlayerByUUID(var8.getProfile().id()) != null ? com.larpclient.module.x5.l.R : com.larpclient.module.x5.l.r);
                  var4.add(new com.larpclient.module.x5.x(var9, var8, var10));
                  if (var2 == 0) {
                     continue;
                  }

                  Collection var21 = var1;
                  if (var2 == 0) {
                     if (var1.isEmpty()) {
                        break label154;
                     }

                     var21 = var3.level.getScoreboard().getPlayerTeams();
                  }

                  var7 = var21.iterator();
                  var22 = var7;
               } else {
                  Collection var23 = var1;
                  if (var2 == 0) {
                     if (var1.isEmpty()) {
                        break label154;
                     }

                     var23 = var3.level.getScoreboard().getPlayerTeams();
                  }

                  var7 = var23.iterator();
                  var22 = var7;
               }

               if (!var22.hasNext()) {
                  break label154;
               }

               PlayerTeam var13 = (PlayerTeam)var7.next();
               if (var2 != 0) {
                  return var4;
               }

               var17 = var13.getPlayers().iterator();
               break;
            }

            label147:
            while (true) {
               while (!var17.hasNext()) {
                  if (var2 != 0 || !var7.hasNext()) {
                     break label147;
                  }

                  PlayerTeam var14 = (PlayerTeam)var7.next();
                  if (var2 != 0) {
                     return var4;
                  }

                  var17 = var14.getPlayers().iterator();
               }

               if (var2 == 0) {
                  String var18 = (String)var17.next();
                  String var11 = var18.toLowerCase(Locale.ROOT);
                  boolean var24 = var1.contains(var11);
                  if (var2 == 0) {
                     if (var24) {
                        var24 = var6.add(var11);
                        if (var2 == 0) {
                           if (var24) {
                              var4.add(new com.larpclient.module.x5.x(var18, null, com.larpclient.module.x5.l.f));
                           }
                        }
                     }
                  } else if (var2 == 0) {
                     if (var24) {
                        var4.add(new com.larpclient.module.x5.x(var18, null, com.larpclient.module.x5.l.f));
                     }
                  }

                  if (var2 != 0) {
                     if (var2 != 0 || !var7.hasNext()) {
                        break;
                     }

                     PlayerTeam var15 = (PlayerTeam)var7.next();
                     if (var2 != 0) {
                        return var4;
                     }

                     var17 = var15.getPlayers().iterator();
                  }
               } else {
                  if (!var17.hasNext()) {
                     break;
                  }

                  PlayerTeam var16 = (PlayerTeam)var7.next();
                  if (var2 != 0) {
                     return var4;
                  }

                  var17 = var16.getPlayers().iterator();
               }
            }
         }

         var4.sort(Comparator.comparing(com.larpclient.module.x5.x::name, String.CASE_INSENSITIVE_ORDER));
         return var4;
      } else {
         return var4;
      }
   }

   private static boolean V(PlayerInfo var0, Set<String> var1) {
      int var2 = __$h.e;
      boolean var10000 = var1.contains(var0.getProfile().name().toLowerCase(Locale.ROOT));
      if (var2 == 0) {
         if (!var10000) {
            label78: {
               PlayerTeam var3 = var0.getTeam();
               PlayerTeam var5 = var3;
               if (var2 == 0) {
                  if (var3 == null) {
                     break label78;
                  }

                  var5 = var3;
               }

               var10000 = A(var5.getPlayerPrefix().getString());
               if (var2 != 0) {
                  return var10000;
               }

               if (!var10000) {
                  var10000 = A(var3.getPlayerSuffix().getString());
                  if (var2 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     break label78;
                  }
               }

               return true;
            }

            String[] var4 = Y(var0);
            String[] var7 = var4;
            if (var2 == 0) {
               if (var4 == null) {
                  return false;
               }

               var7 = var4;
            }

            var10000 = A(var7[0]);
            if (var2 != 0) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            var10000 = A(var4[1]);
            if (var2 != 0) {
               return var10000;
            }

            if (var10000) {
               return true;
            }

            return false;
         }

         var10000 = true;
      }

      return var10000;
   }

   public static boolean A(String var0) {
      int var1 = __$h.e;
      boolean var10000 = p6.n(var0);
      if (var1 == 0) {
         if (!var10000) {
            var10000 = B(var0);
            if (var1 != 0) {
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

   public static boolean B(String var0) {
      int var2 = 0;
      int var1 = __$h.e;

      while (true) {
         if (var2 < var0.length()) {
            int var10000 = var0.charAt(var2);
            if (var1 != 0) {
               return (var10000 != 0);
            }

            char var3 = (char)var10000;
            var10000 = "\u2605\u2606\u2726\u2727\u272a\u2729\u272b\u272c\u272d\u272e\u272f\u2b50\u2730\u2742\u269d\u2734\u2735\u2736\u2737\u2738\u2739\u235f".indexOf(var3);
            if (var1 != 0) {
               return (var10000 != 0);
            }

            if (var10000 >= 0) {
               break;
            }

            label48: {
               char var5 = var3;
               if (var1 == 0) {
                  if (var3 < '\ue000') {
                     break label48;
                  }

                  var5 = var3;
               }

               if (var1 != 0) {
                  return (boolean)(var5 != 0);
               }

               if (var5 <= '\uf8ff') {
                  break;
               }
            }

            var2++;
            if (var1 == 0) {
               continue;
            }
         }

         return false;
      }

      return true;
   }

   private static String[] Y(PlayerInfo var0) {
      int var10000 = __$h.e;
      Component var2 = var0.getTabListDisplayName();
      int var1 = var10000;
      Component var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return null;
         }

         var3 = var2;
      }

      return k(var3.getString(), var0.getProfile().name());
   }

   public static String[] k(String var0, String var1) {
      int var3 = 0;
      int var2 = __$h.e;

      byte var10000;
      while (true) {
         if (var3 + var1.length() <= var0.length()) {
            var10000 = (byte)(var0.regionMatches(true, var3, var1, 0, var1.length()) ? 1 : 0);
            if (var2 != 0) {
               break;
            }

            if (var10000 != 0) {
               var10000 = 2;
               break;
            }

            var3++;
            if (var2 == 0) {
               continue;
            }
         }

         return null;
      }

      String[] var4 = new String[var10000];
      var4[0] = var0.substring(0, var3);
      var4[1] = var0.substring(var3 + var1.length());
      return var4;
   }

   public static String H(String var0, String var1) {
      int var10000 = __$h.e;
      String var3 = (var0.strip() + " <name> " + var1.strip()).strip();
      int var2 = var10000;
      String var4 = var3;
      if (var2 == 0) {
         if (var3.equals("<name>")) {
            return "";
         }

         var4 = var3;
      }

      return var4.replaceAll("\\d+", "#");
   }

   private static List<String> U(PlayerInfo var0) {
      ArrayList var2 = new ArrayList(2);
      int var10000 = __$h.e;
      PlayerTeam var3 = var0.getTeam();
      int var1 = var10000;
      if (var3 != null) {
         var2.add(H(var3.getPlayerPrefix().getString(), var3.getPlayerSuffix().getString()));
      }

      String[] var4 = Y(var0);
      if (var1 == 0) {
         if (var4 != null) {
            var2.add(H(var4[0], var4[1]));
         }

         var2.removeIf(String::isEmpty);
      }

      return var2;
   }

   public void reset() {
      this.I.Y();
      this.l = 0;
      this.s.clear();
      this.E.clear();
   }

   public com.larpclient.loader.uq.s tick(List<com.larpclient.module.x5.x> var1, Set<String> var2) {
      int var3;
      label45: {
         b9 var7;
         label46: {
            var3 = __$h.e;
            int var10000 = ++this.l;
            if (var3 == 0) {
               if (var10000 == 40) {
                  this.S(var1, var2);
                  this.U(var1, var2);
                  if (var3 == 0) {
                     break label45;
                  }
               }

               var7 = this;
               if (var3 != 0) {
                  break label46;
               }

               var10000 = this.l;
            }

            if (var10000 <= 40) {
               break label45;
            }

            var7 = this;
         }

         if (var3 == 0) {
            if (var7.l % 20 != 0) {
               break label45;
            }

            this.H();
            var7 = this;
         }

         var7.U(var1, var2);
      }

      LinkedHashMap var4 = new LinkedHashMap();

      for (com.larpclient.module.x5.x var6 : var1) {
         var4.put(var6.name(), var6.vanished());
         if (var3 != 0) {
            break;
         }
      }

      return this.I.p(var4);
   }

   private void S(List<com.larpclient.module.x5.x> var1, Set<String> var2) {
      int var10000 = __$h.e;
      Minecraft var4 = Minecraft.getInstance();
      int var3 = var10000;
      Minecraft var11 = var4;
      if (var3 == 0) {
         if (var4.getConnection() == null) {
            return;
         }

         var11 = var4;
      }

      if (var11.level != null) {
         LinkedHashSet var5 = new LinkedHashSet();
         int var6 = 0;
         int var7 = 0;
         Iterator var8 = var4.getConnection().getOnlinePlayers().iterator();

         while (true) {
            if (var8.hasNext()) {
               label50: {
                  PlayerInfo var9 = (PlayerInfo)var8.next();
                  if (var3 == 0) {
                     if (var3 != 0) {
                        break;
                     }

                     if (!f.matcher(var9.getProfile().name()).matches()) {
                        continue;
                     }

                     var6++;
                     if (var3 != 0) {
                        break label50;
                     }
                  }

                  if (var9.getTabListDisplayName() != null && Y(var9) == null) {
                     var7++;
                  }

                  var5.addAll(U(var9));
               }

               if (var3 == 0) {
                  continue;
               }
            }

            this.s.addAll(var5);
            break;
         }

         List var10 = var5.stream().limit(16L).map(var0 -> {
            int var1x = __$h.e;
            String var10000x = var0;
            if (var1x == 0) {
               var10000x = t(var0) ? "+" : "-";
            }

            return var10000x + "'" + var0 + "'";
         }).toList();
         gw.C(
            "StaffList",
            "Detected {} staff ({} in Vanish) among {} players ({} real, {} with tab text that hides the name) with {} Staff Names; rank labels seen ({} total, + counts as staff): {}",
            new Object[]{
               var1.size(),
               var1.stream().filter(com.larpclient.module.x5.x::vanished).count(),
               var4.getConnection().getOnlinePlayers().size(),
               var6,
               var7,
               var2.size(),
               var5.size(),
               var10
            }
         );
      }
   }

   private void H() {
      String var9 = null;
      int var10000 = __$h.e;
      ClientPacketListener var2 = Minecraft.getInstance().getConnection();
      int var1 = var10000;
      if (var2 != null) {
         Collection var7 = this.s;
         if (var1 == 0) {
            if (this.s.size() >= 32) {
               return;
            }

            var7 = var2.getOnlinePlayers();
         }

         String var10001;
         Object[] var10002;
         label61: {
            for (Object var8 : var7) {
               label58:
               while (true) {
                  PlayerInfo var4 = (PlayerInfo)var8;
                  if (!f.matcher(var4.getProfile().name()).matches()) {
                     break;
                  }

                  for (String var6 : U(var4)) {
                     var8 = this.s;
                     if (var1 != 0) {
                        continue label58;
                     }

                     if (this.s.add(var6)) {
                        var9 = "StaffList";
                        var10001 = "New rank label '{}' on {} (tab order {}, counts as staff: {})";
                        var10002 = new Object[4];
                        Object[] var10003 = var10002;
                        byte var10004 = 0;
                        String var10005 = var6;
                        if (var1 == 0) {
                           var10002[0] = var6;
                           var10002[1] = var4.getProfile().name();
                           var10002[2] = var4.getTabListOrder();
                           var10003 = var10002;
                           var10004 = 3;
                           var10005 = t(var6) ? "yes" : "no";
                        }

                        var10003[var10004] = var10005;
                        if (var1 != 0) {
                           break label61;
                        }

                        gw.C(var9, var10001, var10002);
                        if (this.s.size() >= 32) {
                           var9 = "StaffList";
                           var10001 = "Rank label log limit of {} reached for this world";
                           var10002 = new Object[]{32};
                           break label61;
                        }

                        if (var1 != 0) {
                           break;
                        }
                     }
                  }

                  if (var1 == 0) {
                     return;
                  }

                  return;
               }
            }

            return;
         }

         gw.C(var9, var10001, var10002);
      }
   }

   private static boolean t(String var0) {
      int var10000 = __$h.e;
      String[] var2 = k(var0, "<name>");
      int var1 = var10000;
      String[] var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      boolean var4 = A(var3[0]);
      if (var1 != 0) {
         return var4;
      }

      if (var4) {
         return true;
      }

      var4 = A(var2[1]);
      return var1 != 0 ? var4 : var4;
   }

   private void U(List<com.larpclient.module.x5.x> var1, Set<String> var2) {
      String var9 = null;
      int var10000 = __$h.e;
      Iterator var4 = var1.iterator();
      int var3 = var10000;

      while (var4.hasNext()) {
         com.larpclient.module.x5.x var5 = (com.larpclient.module.x5.x)var4.next();
         if (this.E.size() >= 256) {
            return;
         }

         if (var5.info() != null && this.E.add(var5.name().toLowerCase(Locale.ROOT))) {
            label31: {
               PlayerInfo var6 = var5.info();
               Object var8 = var2;
               if (var3 == 0) {
                  if (var2.contains(var5.name().toLowerCase(Locale.ROOT))) {
                     var9 = "Staff Names";
                     break label31;
                  }

                  var8 = U(var6).stream().filter(b9::t).findFirst().map(var0 -> {
                     int var1x = __$h.e;
                     String var10000x = var0;
                     if (var1x == 0) {
                        var10000x = B(var0) ? "staff symbol in '" : "rank word in '";
                     }

                     return var10000x + var0 + "'";
                  }).orElse("rank label");
               }

               var9 = (String)var8;
            }

            String var7 = var9;
            gw.C("StaffList", "{} counts as staff by {}", new Object[]{var5.name(), var7});
            if (var3 != 0) {
               break;
            }
         }
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public static final class y {
      public static final int Z = 40;
      public static final int X = 40;
      private final Map<String, Boolean> J = new LinkedHashMap<>();
      private final Map<String, Integer> F = new HashMap<>();
      private int V;

      public void Y() {
         this.J.clear();
         this.F.clear();
         this.V = 0;
      }

      public com.larpclient.loader.uq.s p(Map<String, Boolean> var1) {
      Map<String, Boolean> var15 = null;
         int var10000 = __$h.e;
         ArrayList var3 = new ArrayList();
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         ArrayList var6 = new ArrayList();
         int var2 = var10000;
         b9.y var14 = this;
         if (var2 == 0) {
            if (this.V < 40) {
               Map var18 = this.J;
               if (var2 == 0) {
                  this.J.clear();
                  this.J.putAll(var1);
                  this.F.clear();
                  if (++this.V != 40) {
                     return new com.larpclient.loader.uq.s(var3, var4, var5, var6);
                  }

                  var18 = var1;
               }

               var18.forEach((var2x, var3x) -> (var3x ? var6 : var3).add(var2x));
               return new com.larpclient.loader.uq.s(var3, var4, var5, var6);
            }

            var14 = this;
         }

         Iterator var7 = List.copyOf(var14.J.keySet()).iterator();

         while (true) {
            if (var7.hasNext()) {
               String var8 = (String)var7.next();
               var15 = var1;
               if (var2 != 0) {
                  break;
               }

               String var10001 = var8;
               if (var2 == 0) {
                  if (var1.containsKey(var8)) {
                     continue;
                  }

                  var15 = this.J;
                  var10001 = var8;
               }

               var15.remove(var10001);
               var5.add(var8);
               if (var2 == 0) {
                  continue;
               }
            }

            this.F.keySet().retainAll(var1.keySet());
            var15 = var1;
            break;
         }

         for (Entry var13 : var15.entrySet()) {
            String var9 = (String)var13.getKey();
            boolean var10 = (Boolean)var13.getValue();
            Boolean var11 = this.J.get(var9);
            Integer var16 = var11;
            if (var2 == 0) {
               label84:
               if (var11 == null) {
                  if (var2 == 0) {
                     if (var10) {
                        break label84;
                     }

                     this.F.remove(var9);
                     this.J.put(var9, false);
                     var4.add(var9);
                  }

                  if (var2 == 0) {
                     continue;
                  }
               }

               var16 = var11;
            }

            label77:
            if (var2 == 0) {
               if (var16 != null) {
                  var16 = var11;
                  if (var2 != 0) {
                     break label77;
                  }

                  if (var11 == var10) {
                     this.F.remove(var9);
                     if (var2 == 0) {
                        continue;
                     }
                  }
               }

               var16 = this.F.merge(var9, 1, Integer::sum);
            }

            var16 = var16;
            if (var2 == 0) {
               if (var16 < 40) {
                  continue;
               }

               this.F.remove(var9);
               this.J.put(var9, var10);
            }

            if (var2 == 0 && var10) {
               var6.add(var9);
            }

            if (var2 != 0) {
               break;
            }
         }

         return new com.larpclient.loader.uq.s(var3, var4, var5, var6);
      }
   }
}
