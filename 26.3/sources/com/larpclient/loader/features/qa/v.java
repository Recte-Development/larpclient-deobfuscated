package com.larpclient.loader.features.qa;

import com.larpclient.loader.h;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class v implements h {
   public static  h T;
   private static Map<String, List<String>> v;
   private static Map<String, String> Q;
   private static  String[] a;
   private static  String[] b;

   public String group(String var1) {
      boolean var2 = p.D;
      String var10000 = var1;
      if (!var2) {
         if (var1 == null) {
            return null;
         }

         var10000 = var1;
      }

      int var10001;
      label34: {
         int var3 = var10000.indexOf(58);
         int var4 = var3;
         if (!var2) {
            if (var3 < 0) {
               return Q.get(var1);
            }

            var10000 = var1;
            var10001 = 0;
            if (var2) {
               break label34;
            }

            var4 = (var1.substring(0, var3).equals("minecraft") ? 1 : 0);
         }

         if (var4 == 0) {
            return null;
         }

         var10000 = var1;
         var10001 = var3 + 1;
      }

      var1 = var10000.substring(var10001);
      return Q.get(var1);
   }

   public static List<String> G(String var0) {
      return v.getOrDefault(var0, List.of());
   }

   private static Map<String, List<String>> d() {
      return Map.ofEntries(
         Map.entry(
            "explosions", List.of("explosion", "explosion_emitter", "gust", "small_gust", "gust_emitter_large", "gust_emitter_small", "sonic_boom")
         ),
         Map.entry("totem", List.of("totem_of_undying")),
         Map.entry("crits", List.of("crit", "enchanted_hit")),
         Map.entry("sweep", List.of("sweep_attack", "damage_indicator")),
         Map.entry("potions", List.of("effect", "entity_effect", "instant_effect", "witch")),
         Map.entry(
            "smoke", List.of("smoke", "large_smoke", "white_smoke", "campfire_cosy_smoke", "campfire_signal_smoke", "poof", "cloud")
         ),
         Map.entry("fire", List.of("flame", "small_flame", "soul_fire_flame", "copper_fire_flame", "lava")),
         Map.entry("fireworks", List.of("firework", "flash")),
         Map.entry("portal", List.of("portal", "reverse_portal")),
         Map.entry("blocks", List.of("block", "falling_dust", "dust_pillar", "block_crumble")),
         Map.entry(
            "water",
            List.of(
               "bubble",
               "bubble_pop",
               "bubble_column_up",
               "current_down",
               "splash",
               "fishing",
               "underwater",
               "dripping_water",
               "falling_water",
               "dripping_dripstone_water",
               "falling_dripstone_water"
            )
         ),
         Map.entry(
            "nature",
            List.of(
               "cherry_leaves",
               "pale_oak_leaves",
               "tinted_leaves",
               "falling_spore_blossom",
               "spore_blossom_air",
               "crimson_spore",
               "warped_spore",
               "ash",
               "white_ash",
               "mycelium",
               "firefly"
            )
         ),
         Map.entry("redstone", List.of("dust", "dust_color_transition")),
         Map.entry("mobs", List.of("heart", "angry_villager", "happy_villager", "note"))
      );
   }

   private static Map<String, String> V(Map<String, List<String>> var0) {
      HashMap var1 = new HashMap();

      for (Entry var3 : var0.entrySet()) {
         for (String var5 : (List)var3.getValue()) {
            if (var1.put(var5, (String)var3.getKey()) != null) {
               throw new IllegalStateException("Particle in two groups: " + var5);
            }
         }
      }

      return Map.copyOf(var1);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
