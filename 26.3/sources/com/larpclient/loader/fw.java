package com.larpclient.loader;

import java.io.IOException;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class fw<T extends AutoCloseable> implements AutoCloseable {
   private final Thread p = Thread.currentThread();
   private final String C;
   private final ExecutorService v;
   private final Supplier<fw.w> d;
   private final fw.m l;
   private final fw.c<T> X;
   private final Consumer<fw.g> a;
   private fw.s U = fw.s.Y;
   private long w;
   private CompletableFuture<u6> j;
   private Future<?> G;
   private u6 m;
   private T M;
   public static int x;
   private static  String[] b;
   private static  String[] c;

   public fw(String var1, ExecutorService var2, Supplier<fw.w> var3, fw.m var4, fw.c<T> var5, Consumer<fw.g> var6) {
      this.C = Objects.requireNonNull(var1);
      this.v = Objects.requireNonNull(var2);
      this.d = Objects.requireNonNull(var3);
      this.l = Objects.requireNonNull(var4);
      this.X = Objects.requireNonNull(var5);
      this.a = Objects.requireNonNull(var6);
   }

   public void p(boolean var1) {
      boolean var7 = false;
      int var10000 = x;
      this.i();
      int var2 = var10000;
      fw.w var4 = this;
      if (var2 == 0) {
         if (this.U == fw.s.v) {
            return;
         }

         var4 = this.d.get();
      }

      fw.w var3;
      label79: {
         label78: {
            label83: {
               label84: {
                  var3 = var4;
                  byte var5 = (byte)(com.larpclient.DecompiledValues.byteValue(var1));
                  if (var2 == 0) {
                     if (!var1) {
                        break label83;
                     }

                     var4 = var3;
                     if (var2 != 0) {
                        break label84;
                     }

                     var5 = (byte)(com.larpclient.DecompiledValues.byteValue(var3.allowed()));
                  }

                  if (!(var5 != 0)) {
                     break label83;
                  }

                  var4 = var3;
               }

               long var9;
               var7 = ((var9 = var4.generation() - this.w) == 0L ? (0 != 0) : (var9 < 0L ? -1 : 1) != 0);
               if (var2 != 0) {
                  break label79;
               }

               if (!var7) {
                  break label78;
               }
            }

            this.I(fw.s.Y);
         }

         var7 = var1;
      }

      if (var2 == 0) {
         if (!var7) {
            return;
         }

         var7 = var3.allowed();
      }

      if (var7) {
         fw var8 = this;
         if (var2 == 0) {
            if (this.U == fw.s.Y) {
               this.w = var3.generation();
               this.O();
               if (var2 == 0) {
                  return;
               }
            }

            var8 = this;
         }

         if (var2 == 0) {
            if (var8.U != fw.s.R) {
               return;
            }

            var8 = this;
         }

         if (var2 == 0) {
            if (!var8.j.isDone()) {
               return;
            }

            var8 = this;
         }

         var8.p();
      }
   }

   public fw.s W() {
      this.i();
      return this.U;
   }

   public T l() {
      int var1 = x;
      fw var10000 = this;
      if (var1 == 0) {
         this.i();
         if (this.U != fw.s.n) {
            return null;
         }

         var10000 = this;
      }

      if (var1 != 0) {
         return (T)var10000;
      } else {
         return var10000.H() ? this.M : null;
      }
   }

   public void W$V() {
      int var1 = x;
      fw var10000 = this;
      if (var1 == 0) {
         this.i();
         if (this.U != fw.s.S) {
            return;
         }

         var10000 = this;
      }

      var10000.U = fw.s.Y;
   }

   @Override
   public void close() {
      this.i();
      this.I(fw.s.v);
   }

   private boolean H() {
      int var10000 = x;
      fw.w var2 = this.d.get();
      int var1 = var10000;
      fw.w var3 = var2;
      if (var1 == 0) {
         if (!var2.allowed()) {
            return false;
         }

         var3 = var2;
      }

      long var5;
      var10000 = (var5 = var3.generation() - this.w) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      return com.larpclient.DecompiledValues.bool((var1 != 0 ? (var10000 != 0) : (var10000 == 0)));
   }

   private void O() {
      CompletableFuture var1 = new CompletableFuture();
      long var2 = this.w;

      try {
         this.G = this.v.submit(() -> this.n(var1, var2));
         this.j = var1;
         this.U = fw.s.R;
      } catch (RejectedExecutionException var5) {
         this.U = fw.s.S;
         this.a.accept(new fw.g(fw.o.n, var5));
      }
   }

   private void n(CompletableFuture<u6> var1, long var2) {
      int var4 = x;

      try {
         u6 var5 = this.l.i(this.C, var2);
         boolean var10000 = var5.i().equals(this.C);
         if (var4 == 0) {
            if (!var10000) {
               var5.close();
               throw new IOException("Delivery returned a different feature group");
            }

            var10000 = var1.complete(var5);
         }

         if (!var10000) {
            var5.close();
         }
      } catch (InterruptedException var6) {
         Thread.currentThread().interrupt();
         var1.completeExceptionally(var6);
      } catch (IOException | RuntimeException | LinkageError var7) {
         var1.completeExceptionally(var7);
      }
   }

   private void p() {
      CompletableFuture var2 = this.j;
      int var1 = x;
      this.j = null;
      this.G = null;

      try {
         this.m = (u6)var2.join();
      } catch (CompletionException | CancellationException var5) {
         this.U = fw.s.S;
         Throwable var10000 = var5;
         if (var1 == 0) {
            var10000 = var5 instanceof CompletionException ? var5.getCause() : var5;
         }

         Throwable var4 = var10000;
         this.a.accept(new fw.g(fw.o.n, var4));
         return;
      }

      try {
         label52: {
            fw var7 = this;
            if (var1 == 0) {
               if (!this.H()) {
                  break label52;
               }

               var7 = this;
            }

            var7.M = Objects.requireNonNull(this.X.j(this.m));
         }
      } catch (Exception | LinkageError var6) {
         this.I(fw.s.S);
         this.a.accept(new fw.g(fw.o.A, var6));
         return;
      }

      fw var8;
      var8 = this;
      label45:
      if (var1 == 0) {
         if (this.M != null) {
            var8 = this;
            if (var1 != 0) {
               break label45;
            }

            if (this.H()) {
               this.U = fw.s.n;
               if (var1 == 0) {
                  return;
               }
            }
         }

         var8 = this;
      }

      var8.I(fw.s.Y);
   }

   private void I(fw.s param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:174)
      //
      // Bytecode:
      // 00: getstatic com/larpclient/loader/fw.x I
      // 03: istore 2
      // 04: aload 0
      // 05: iload 2
      // 06: ifne 4c
      // 09: aload 1
      // 0a: putfield com/larpclient/loader/fw.U Lcom/larpclient/loader/fw$s;
      // 0d: aload 0
      // 0e: getfield com/larpclient/loader/fw.j Ljava/util/concurrent/CompletableFuture;
      // 11: ifnull 48
      // 14: aload 0
      // 15: getfield com/larpclient/loader/fw.j Ljava/util/concurrent/CompletableFuture;
      // 18: astore 3
      // 19: aload 0
      // 1a: getfield com/larpclient/loader/fw.G Ljava/util/concurrent/Future;
      // 1d: astore 4
      // 1f: aload 0
      // 20: aconst_null
      // 21: putfield com/larpclient/loader/fw.j Ljava/util/concurrent/CompletableFuture;
      // 24: aload 0
      // 25: aconst_null
      // 26: putfield com/larpclient/loader/fw.G Ljava/util/concurrent/Future;
      // 29: aload 3
      // 2a: iload 2
      // 2b: ifne 41
      // 2e: bipush 0
      // 2f: invokevirtual java/util/concurrent/CompletableFuture.cancel (Z)Z
      // 32: ifne 3f
      // 35: aload 3
      // 36: invokedynamic accept ()Ljava/util/function/Consumer; bsm=java/lang/invoke/LambdaMetafactory.metafactory (Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodType;Ljava/lang/invoke/MethodHandle;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite; args=[ (Ljava/lang/Object;)V, com/larpclient/loader/u6.close ()V, (Lcom/larpclient/loader/u6;)V ]
      // 3b: invokevirtual java/util/concurrent/CompletableFuture.thenAccept (Ljava/util/function/Consumer;)Ljava/util/concurrent/CompletableFuture;
      // 3e: pop
      // 3f: aload 4
      // 41: bipush 1
      // 42: invokeinterface java/util/concurrent/Future.cancel (Z)Z 2
      // 47: pop
      // 48: aload 0
      // 49: getfield com/larpclient/loader/fw.M Ljava/lang/AutoCloseable;
      // 4c: astore 3
      // 4d: aload 0
      // 4e: getfield com/larpclient/loader/fw.m Lcom/larpclient/loader/u6;
      // 51: astore 4
      // 53: aload 0
      // 54: iload 2
      // 55: ifne 66
      // 58: aconst_null
      // 59: putfield com/larpclient/loader/fw.M Ljava/lang/AutoCloseable;
      // 5c: aload 0
      // 5d: aconst_null
      // 5e: putfield com/larpclient/loader/fw.m Lcom/larpclient/loader/u6;
      // 61: aload 3
      // 62: ifnull 6b
      // 65: aload 3
      // 66: invokeinterface java/lang/AutoCloseable.close ()V 1
      // 6b: aload 4
      // 6d: iload 2
      // 6e: ifne 76
      // 71: ifnull b7
      // 74: aload 4
      // 76: invokevirtual com/larpclient/loader/u6.close ()V
      // 79: goto b7
      // 7c: astore 5
      // 7e: iload 2
      // 7f: aload 0
      // 80: getfield com/larpclient/loader/fw.a Ljava/util/function/Consumer;
      // 83: new com/larpclient/loader/fw$g
      // 86: dup
      // 87: getstatic com/larpclient/loader/fw$o.W Lcom/larpclient/loader/fw$o;
      // 8a: aload 5
      // 8c: invokespecial com/larpclient/loader/fw$g.<init> (Lcom/larpclient/loader/fw$o;Ljava/lang/Throwable;)V
      // 8f: invokeinterface java/util/function/Consumer.accept (Ljava/lang/Object;)V 2
      // 94: ifne a1
      // 97: aload 4
      // 99: ifnull b7
      // 9c: aload 4
      // 9e: invokevirtual com/larpclient/loader/u6.close ()V
      // a1: goto b7
      // a4: astore 6
      // a6: aload 4
      // a8: iload 2
      // a9: ifne b1
      // ac: ifnull b4
      // af: aload 4
      // b1: invokevirtual com/larpclient/loader/u6.close ()V
      // b4: aload 6
      // b6: athrow
      // b7: return
      // try (50 -> 54): 61 java/lang/Exception
      // try (50 -> 54): 61 java/lang/LinkageError
      // try (50 -> 54): 77 null
      // try (61 -> 72): 77 null
      // try (77 -> 78): 77 null
   }

   private void i() {
      if (Thread.currentThread() != this.p) {
         throw new IllegalStateException("Feature lifecycle must run on the client thread");
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   @FunctionalInterface
   public interface c<T> {
      T j(u6 var1) throws Exception;
   }

   public record g(fw.o stage, Throwable cause) {
   }

   @FunctionalInterface
   public interface m {
      u6 i(String var1, long var2) throws IOException, InterruptedException;
   }

   public enum o {
      n(),
      A(),
      W();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public enum s {
      Y(),
      R(),
      n(),
      S(),
      v();

      // $VF: Irreducible bytecode was duplicated to produce valid code
      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      
   }

   public record w(long generation, boolean allowed) {
   }
}
