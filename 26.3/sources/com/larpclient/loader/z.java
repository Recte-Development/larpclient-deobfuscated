package com.larpclient.loader;

import java.io.IOException;
import java.util.Objects;

public final class z implements AutoCloseable {
   private final u6 H;
   private final Object K;

   public z(u6 var1) {
      this.H = Objects.requireNonNull(var1);
      this.K = null;
   }

   public z(u6 var1, Class<?> var2) throws IOException, ReflectiveOperationException {
      int var10000 = fw.x;
      super();
      int var3 = var10000;
      z var4 = this;
      Object var10001 = Objects.requireNonNull(var1);
      if (var3 == 0) {
         this.H = (u6)var10001;
         var4 = this;
         var10001 = u6.u(var1.i()) ? var1.z(var2) : null;
      }

      var4.K = var10001;
   }

   public <T> T e(Class<T> var1) throws IOException, ReflectiveOperationException {
      int var2 = fw.x;
      Object var10000 = this;
      if (var2 == 0) {
         var10000 = this.K == null ? this.H.z(var1) : var1.cast(this.K);
      }

      return (T)var10000;
   }

   @Override
   public void close() {
   }
}
