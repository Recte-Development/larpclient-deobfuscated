package com.larpclient.account;

import com.larpclient.gw;
import com.larpclient.auth.v;
import com.mojang.authlib.minecraft.UserApiService;
import com.mojang.authlib.minecraft.UserApiService.UserFlag;
import com.mojang.authlib.minecraft.UserApiService.UserProperties;
import com.mojang.authlib.services.ProfileResult;
import com.mojang.realmsclient.RealmsAvailability;
import com.mojang.realmsclient.client.RealmsClient;
import com.mojang.realmsclient.gui.RealmsDataFetcher;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.gui.screens.social.PlayerSocialManager;
import net.minecraft.client.gui.screens.social.RemoteFriendListUpdateHandler;
import net.minecraft.client.multiplayer.ProfileKeyPairManager;
import net.minecraft.client.multiplayer.chat.report.ReportEnvironment;
import net.minecraft.client.multiplayer.chat.report.ReportingContext;
import net.minecraft.client.telemetry.ClientTelemetryManager;
import net.minecraft.server.Services;

final class ClientAccountState implements AutoCloseable {
   private final User user;
   private final Services services;
   private final ProfileResult profile;
   private final UserApiService api;
   private final UserProperties properties;
   private final RemoteFriendListUpdateHandler friends;
   private final PlayerSocialManager social;
   private final ClientTelemetryManager telemetry;
   private final ProfileKeyPairManager keys;
   private final ReportingContext reporting;
   private final RealmsClient realms;
   private final RealmsDataFetcher realmsData;
   private boolean installed;
   private static  String[] a;
   private static  String[] b;

   private ClientAccountState(
      Minecraft var1,
      User var2,
      Services var3,
      ProfileResult var4,
      UserApiService var5,
      UserProperties var6,
      RemoteFriendListUpdateHandler var7,
      PlayerSocialManager var8,
      ClientTelemetryManager var9
   ) {
      this.user = var2;
      this.services = var3;
      this.profile = var4;
      this.api = var5;
      this.properties = var6;
      this.friends = var7;
      this.social = var8;
      this.telemetry = var9;
      this.keys = ProfileKeyPairManager.create(var5, var2, var1.gameDirectory.toPath());
      this.reporting = ReportingContext.create(ReportEnvironment.local(), var5);
      this.realms = new RealmsClient(var2.getSessionId(), var2.getName(), var1);
      this.realmsData = new RealmsDataFetcher(this.realms);
   }

   static ClientAccountState prepare(Minecraft param0, User param1) throws Exception {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.IndexOutOfBoundsException: Index 1 out of bounds for length 1
      //   at java.base/jdk.internal.util.Preconditions.outOfBounds(Preconditions.java:100)
      //   at java.base/jdk.internal.util.Preconditions.outOfBoundsCheckIndex(Preconditions.java:106)
      //   at java.base/jdk.internal.util.Preconditions.checkIndex(Preconditions.java:302)
      //   at java.base/java.util.Objects.checkIndex(Objects.java:385)
      //   at java.base/java.util.ArrayList.get(ArrayList.java:427)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryWithResourcesProcessor.makeTryWithResourceJ11(TryWithResourcesProcessor.java:166)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:33)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.makeTryWithResourceRec(TryHelper.java:43)
      //   at org.jetbrains.java.decompiler.modules.decompiler.TryHelper.enhanceTryStats(TryHelper.java:14)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:363)
      //
      // Bytecode:
      // 00: aload 0
      // 01: invokevirtual net/minecraft/client/Minecraft.getProxy ()Ljava/net/Proxy;
      // 04: invokestatic com/mojang/authlib/services/MinecraftServicesDiscoveryService.create (Ljava/net/Proxy;)Lcom/mojang/authlib/services/MinecraftServicesDiscoveryService;
      // 07: astore 3
      // 08: getstatic com/larpclient/account/AccountVault.j Z
      // 0b: aload 3
      // 0c: aload 0
      // 0d: getfield net/minecraft/client/Minecraft.gameDirectory Ljava/io/File;
      // 10: invokestatic net/minecraft/server/Services.create (Lcom/mojang/authlib/services/MinecraftServicesDiscoveryService;Ljava/io/File;)Lnet/minecraft/server/Services;
      // 13: astore 4
      // 15: aload 4
      // 17: invokevirtual net/minecraft/server/Services.sessionService ()Lcom/mojang/authlib/minecraft/SessionService;
      // 1a: aload 1
      // 1b: invokevirtual net/minecraft/client/User.getProfileId ()Ljava/util/UUID;
      // 1e: bipush 1
      // 1f: invokeinterface com/mojang/authlib/minecraft/SessionService.fetchProfile (Ljava/util/UUID;Z)Lcom/mojang/authlib/services/ProfileResult; 3
      // 24: astore 5
      // 26: istore 2
      // 27: aload 5
      // 29: ifnonnull 3d
      // 2c: new java/io/IOException
      // 2f: dup
      // 30: sipush 23643
      // 33: sipush 21498
      // 36: invokestatic com/larpclient/account/ClientAccountState.a (II)Ljava/lang/String;
      // 39: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 3c: athrow
      // 3d: aload 3
      // 3e: aload 1
      // 3f: invokevirtual net/minecraft/client/User.getAccessToken ()Ljava/lang/String;
      // 42: invokevirtual com/mojang/authlib/services/MinecraftServicesDiscoveryService.createUserApiService (Ljava/lang/String;)Lcom/mojang/authlib/minecraft/UserApiService;
      // 45: astore 6
      // 47: aload 6
      // 49: invokeinterface com/mojang/authlib/minecraft/UserApiService.fetchProperties ()Lcom/mojang/authlib/minecraft/UserApiService$UserProperties; 1
      // 4e: astore 7
      // 50: invokestatic java/lang/Thread.currentThread ()Ljava/lang/Thread;
      // 53: invokevirtual java/lang/Thread.isInterrupted ()Z
      // 56: ifeq 61
      // 59: new java/lang/InterruptedException
      // 5c: dup
      // 5d: invokespecial java/lang/InterruptedException.<init> ()V
      // 60: athrow
      // 61: aload 3
      // 62: aload 1
      // 63: invokevirtual net/minecraft/client/User.getAccessToken ()Ljava/lang/String;
      // 66: invokevirtual com/mojang/authlib/services/MinecraftServicesDiscoveryService.createFriendsService (Ljava/lang/String;)Lcom/mojang/authlib/services/FriendsService;
      // 69: astore 8
      // 6b: new net/minecraft/client/gui/screens/social/RemoteFriendListUpdateHandler
      // 6e: dup
      // 6f: aload 8
      // 71: aload 0
      // 72: invokespecial net/minecraft/client/gui/screens/social/RemoteFriendListUpdateHandler.<init> (Lcom/mojang/authlib/services/FriendsService;Lnet/minecraft/client/Minecraft;)V
      // 75: astore 9
      // 77: aconst_null
      // 78: astore 10
      // 7a: new net/minecraft/client/gui/screens/social/PlayerSocialManager
      // 7d: dup
      // 7e: aload 0
      // 7f: aload 6
      // 81: aload 8
      // 83: aload 9
      // 85: invokespecial net/minecraft/client/gui/screens/social/PlayerSocialManager.<init> (Lnet/minecraft/client/Minecraft;Lcom/mojang/authlib/minecraft/UserApiService;Lcom/mojang/authlib/services/FriendsService;Lnet/minecraft/client/gui/screens/social/RemoteFriendListUpdateHandler;)V
      // 88: astore 11
      // 8a: new net/minecraft/client/telemetry/ClientTelemetryManager
      // 8d: dup
      // 8e: aload 0
      // 8f: aload 6
      // 91: aload 1
      // 92: invokespecial net/minecraft/client/telemetry/ClientTelemetryManager.<init> (Lnet/minecraft/client/Minecraft;Lcom/mojang/authlib/minecraft/UserApiService;Lnet/minecraft/client/User;)V
      // 95: astore 10
      // 97: new com/larpclient/account/ClientAccountState
      // 9a: dup
      // 9b: aload 0
      // 9c: aload 1
      // 9d: aload 4
      // 9f: aload 5
      // a1: aload 6
      // a3: aload 7
      // a5: aload 9
      // a7: aload 11
      // a9: aload 10
      // ab: invokespecial com/larpclient/account/ClientAccountState.<init> (Lnet/minecraft/client/Minecraft;Lnet/minecraft/client/User;Lnet/minecraft/server/Services;Lcom/mojang/authlib/services/ProfileResult;Lcom/mojang/authlib/minecraft/UserApiService;Lcom/mojang/authlib/minecraft/UserApiService$UserProperties;Lnet/minecraft/client/gui/screens/social/RemoteFriendListUpdateHandler;Lnet/minecraft/client/gui/screens/social/PlayerSocialManager;Lnet/minecraft/client/telemetry/ClientTelemetryManager;)V
      // ae: areturn
      // af: astore 11
      // b1: aload 9
      // b3: invokevirtual net/minecraft/client/gui/screens/social/RemoteFriendListUpdateHandler.close ()V
      // b6: aload 10
      // b8: iload 2
      // b9: ifne c1
      // bc: ifnull c4
      // bf: aload 10
      // c1: invokevirtual net/minecraft/client/telemetry/ClientTelemetryManager.close ()V
      // c4: aload 11
      // c6: athrow
      // try (55 -> 82): 83 java/lang/Throwable
   }

   static boolean outsideWorld(Minecraft var0) {
      boolean var1 = AccountVault.j;
      Minecraft var10000 = var0;
      if (!var1) {
         if (var0.level != null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.player != null) {
            return false;
         }

         var10000 = var0;
      }

      label52: {
         if (!var1) {
            if (var10000.getConnection() != null) {
               return false;
            }

            var10000 = var0;
            if (var1) {
               break label52;
            }
         }

         if (var10000.getSingleplayerServer() != null) {
            return false;
         }

         var10000 = var0;
      }

      if (!var1) {
         if (var10000.gameMode != null) {
            return false;
         }

         var10000 = var0;
      }

      return var10000.getCameraEntity() == null;
   }

   void install(Minecraft var1) {
      boolean var2 = AccountVault.j;
      Minecraft var10000 = var1;
      if (!var2) {
         if (!var1.isSameThread()) {
            throw new IllegalStateException("Account switching requires the main menu.");
         }

         var10000 = var1;
      }

      if (!var2) {
         if (!outsideWorld(var10000)) {
            throw new IllegalStateException("Account switching requires the main menu.");
         }

         var10000 = var1;
      }

      RemoteFriendListUpdateHandler var3 = var10000.remoteFriendListUpdateHandler;
      ClientTelemetryManager var4 = var1.telemetryManager;
      var1.services = this.services;
      var1.profileFuture = CompletableFuture.completedFuture(this.profile);
      var1.userApiService = this.api;
      var1.userPropertiesFuture = CompletableFuture.completedFuture(this.properties);
      var1.playerSocialManager = this.social;
      var1.remoteFriendListUpdateHandler = this.friends;
      var1.telemetryManager = this.telemetry;
      var1.profileKeyPairManager = this.keys;
      var1.reportingContext = this.reporting;
      var1.realmsDataFetcher = this.realmsData;
      RealmsClient.realmsClientInstance = this.realms;
      RealmsAvailability.future = null;
      var1.user = this.user;
      this.installed = true;

      try {
         var3.close();
         var4.close();
      } catch (RuntimeException var8) {
         gw.b("Accounts", "Previous account service cleanup failed ({}); new account remains active", var8.getClass().getSimpleName());
      }

      try {
         this.social.setAllowFriendRequests(this.properties.flag(UserFlag.ACCEPT_FRIEND_INVITES));
         this.social.setFriendListEnabled(this.properties.flag(UserFlag.FRIENDS_ENABLED));
      } catch (RuntimeException var7) {
         gw.b("Accounts", "Friend-list startup failed ({}); reopen the social screen to retry", var7.getClass().getSimpleName());
      }

      v.u();
      gw.C("Accounts", "Game account changed; existing client license retained, authenticated={}", v.I());

      try {
         var1.updateTitle();
      } catch (RuntimeException var6) {
         gw.b("Accounts", "Window title refresh failed ({}); account switch completed", var6.getClass().getSimpleName());
      }

      gw.C("Accounts", "Account applied; profile, signing, privacy, friends and Realms refreshed");
   }

   @Override
   public void close() {
      boolean var1 = AccountVault.j;
      ClientAccountState var10000 = this;
      if (!var1) {
         if (this.installed) {
            return;
         }

         this.friends.close();
         var10000 = this;
      }

      var10000.telemetry.close();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }
}
