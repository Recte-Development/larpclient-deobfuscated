package com.larpclient.module;

import com.larpclient.loader.ps;
import java.util.Objects;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.world.entity.Entity;

public final class v7 extends Module {
   private static v7 C;
   private final i w = this.addSetting(
      new i(
         "Mode",
         "How the reported climb and fall are split into packets",
         "Default",
         "Default",
         "Custom",
         "Calculate",
         "Matrix",
         "Matrix NCP",
         "Sample"
      )
   );
   private final i d = this.addSetting(new i("Packet Type", "Report only the position, or the position with a look direction", "Position", "Position", "Full"));
   private final i U = this.addSetting(new i("Angles", "Look direction sent with each Full packet", "Previous", "Previous", "Aura Target", "Current"));
   private final z H = this.addSetting(new z("Fall Height", "Blocks of reported fall, limited by the free space above you", 20.0, 5.0, 150.0, 1.0));
   private final z W = this.addSetting(new z("Packet Count", "Filler packets sent before and after the climb", 2.0, 1.0, 15.0, 1.0));
   private final z Q = this.addSetting(new z("Height Separator", "Most blocks covered by one packet on the way up and down", 8.9, 0.1, 20.0, 0.1));
   private static  boolean X;
   private static Supplier<ps> r;
   private static  String[] a;
   private static  String[] b;

   public v7() {
      super("MaceExploit", "Fakes a fall of the height you set before mace hits without messing up your movement", Category.COMBAT, -1);
      C = this;
      this.U.N(() -> this.d.b("Full"));
      this.W.N(() -> this.w.b("Custom"));
      this.Q.N(() -> this.w.b("Matrix NCP"));
   }

   public static v7 A() {
      return C;
   }

   @Override
   public Set<y> getNetworkImpacts() {
      return Set.of(y.U);
   }

   public void g(Entity var1) {
      boolean var10000 = v4.d;
      ps var3 = this.P();
      boolean var2 = var10000;
      ps var4 = var3;
      if (!var2) {
         if (var3 == null) {
            return;
         }

         var4 = var3;
      }

      var4.beforeAttack(
         getMc(), var1, this.w.getValue(), this.d.getValue(), this.U.getValue(), this.H.getValue(), this.W.getValue(), this.Q.getValue().floatValue()
      );
   }

   private ps P() {
      boolean var1 = v4.d;
      if (!X) {
         return com.larpclient.loader.features.q2.h.L;
      }

      Object var10000 = r;
      if (!var1) {
         if (r == null) {
            return null;
         }

         var10000 = r.get();
      }

      return (ps)var10000;
   }

   public static void y(Supplier<ps> var0) {
      if (!X) {
         throw new IllegalStateException("The streamed MaceExploit host requires its bootstrap marker");
      }

      r = Objects.requireNonNull(var0);
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String b(int var0, int var1) { return ""; }
}
