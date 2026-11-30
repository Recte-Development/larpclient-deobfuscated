package com.larpclient;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.BooleanSupplier;

final class qy<T> {
   private final Executor V;
   private final BooleanSupplier Q;
   private CompletableFuture<T> S;

   qy(Executor var1, BooleanSupplier var2) {
      this.V = var1;
      this.Q = var2;
   }

   boolean Z(CompletableFuture<T> var1, BiConsumer<T, Throwable> var2) {
      boolean var3 = mz.Y;
      qy var10000 = this;
      if (!var3) {
         if (this.S != null) {
            var1.cancel(true);
            return false;
         }

         var10000 = this;
      }

      var10000.S = var1;
      var1.whenComplete((var3x, var4) -> this.V.execute(() -> {
         boolean var5 = mz.Y;
         qy var10000x = this;
         if (!var5) {
            if (this.S != var1) {
               return;
            }

            this.S = null;
            var10000x = this;
         }

         if (var10000x.Q.getAsBoolean()) {
            var2.accept(var3x, var4);
         }
      }));
      return true;
   }

   void l() {
      CompletableFuture var2 = this.S;
      boolean var10000 = mz.Y;
      this.S = null;
      boolean var1 = var10000;
      CompletableFuture var3 = var2;
      if (!var1) {
         if (var2 == null) {
            return;
         }

         var3 = var2;
      }

      var3.cancel(true);
   }
}
