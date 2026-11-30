package com.larpclient.module;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;

public abstract class p<T> {
   private final String J;
   private final String y;
   private T k;
   private final T m;
   private Consumer<T> b;
   private BooleanSupplier q = () -> true;
   private String O;
   public static int E;

   public p<T> N(BooleanSupplier var1) {
      this.q = var1;
      return this;
   }

   public boolean r() {
      return this.q.getAsBoolean();
   }

   public p(String var1, String var2, T var3) {
      this.J = var1;
      this.y = var2;
      this.k = (T)var3;
      this.m = (T)var3;
   }

   public String P() {
      return this.J;
   }

   public String getDisplayName() {
      int var1 = E;
      p var10000 = this;
      if (var1 == 0) {
         if (this.O != null) {
            return this.O;
         }

         var10000 = this;
      }

      return var10000.J;
   }

   public p<T> R(String var1) {
      this.O = var1;
      return this;
   }

   public String D() {
      return this.y;
   }

   public T getValue() {
      return this.k;
   }

   public void setValue(T var1) {
      int var10000 = E;
      this.k = (T)var1;
      int var2 = var10000;
      p var3 = this;
      if (var2 == 0) {
         if (this.b == null) {
            return;
         }

         var3 = this;
      }

      var3.b.accept((T)var1);
   }

   public T M() {
      return this.m;
   }

   public void K() {
      this.setValue(this.m);
   }

   public p<T> h(Consumer<T> var1) {
      this.b = var1;
      return this;
   }

   public abstract String getValueAsString();
}
