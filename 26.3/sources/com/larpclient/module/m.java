package com.larpclient.module;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class m {
   protected final List<Module> y = new ArrayList<>();

   protected void register(Module var1) {
      int var2 = Category.o;
      m var10000 = this;
      if (var2 == 0) {
         if (this.A(var1.getName()) != null) {
            throw new IllegalArgumentException("Duplicate module " + var1.getName());
         }

         var10000 = this;
      }

      var10000.y.add(var1);
   }

   public List<Module> E() {
      return this.y;
   }

   public List<Module> j(Category var1) {
      return this.y.stream().filter(var1x -> var1x.getCategory() == var1).toList();
   }

   public List<Module> h() {
      return this.y.stream().filter(Module::isEnabled).toList();
   }

   public Module A(String var1) {
      Module var5 = null;
      int var10000 = Category.o;
      Iterator var3 = this.y.iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            Module var4 = (Module)var3.next();
            var5 = var4;
            if (var2 != 0) {
               break;
            }

            if (var4.getName().equalsIgnoreCase(var1)) {
               var5 = var4;
               break;
            }

            if (var2 == 0) {
               continue;
            }
         }

         return null;
      }

      return var5;
   }

   public <T extends Module> T n(Class<T> var1) {
      Class<T> var5 = null;
      int var10000 = Category.o;
      Iterator var3 = this.y.iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            Module var4 = (Module)var3.next();
            var5 = var1;
            if (var2 != 0) {
               break;
            }

            if (var1.isInstance(var4)) {
               var5 = var1.cast(var4);
               break;
            }

            if (var2 == 0) {
               continue;
            }
         }

         return null;
      }

      return (T)var5;
   }
}
