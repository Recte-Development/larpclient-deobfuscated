package com.larpclient.account;

import com.larpclient.gw;
import com.larpclient.rd;
import com.larpclient.proxy.a;
import com.larpclient.proxy.i;
import com.larpclient.proxy.w;
import com.mojang.blaze3d.Blaze3D;
import java.io.IOException;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Consumer;
import net.fabricmc.loader.api.FabricLoader;
import net.lenni0451.commons.httpclient.HttpClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.User;
import net.minecraft.client.gui.screens.Screen;
import net.raphimc.minecraftauth.MinecraftAuth;
import net.raphimc.minecraftauth.java.JavaAuthManager;
import net.raphimc.minecraftauth.java.model.MinecraftProfile;
import net.raphimc.minecraftauth.msa.service.impl.DeviceCodeMsaAuthService;

public final class MicrosoftAccounts {
   public static  MicrosoftAccounts INSTANCE;
   private AccountVault vault;
   private final ThreadPoolExecutor worker = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new ArrayBlockingQueue<>(4), var0 -> {
      Thread var1 = new Thread(var0, "Larp Microsoft accounts");
      var1.setDaemon(true);
      return var1;
   });
   private final AtomicLong generation = new AtomicLong();
   private User launcherUser;
   private Path proxyMarker;
   private Future<?> pending;
   private Screen owner;
   private volatile boolean stopped;
   private boolean busy;
   private boolean error;
   private boolean ready;
   private boolean legacy;
   private boolean stored;
   private List<AccountVault.Entry> snapshot = List.of();
   private List<i> proxySnapshot = List.of();
   private UUID activeProxyId;
   private String status = "";
   private String code = "";
   private URI verification;
   private int revision;
   private static  String[] a;
   private static  String[] b;

   private MicrosoftAccounts() {
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void start(Minecraft var1) {
      boolean var2 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var2) {
         if (this.launcherUser == null) {
            this.launcherUser = var1.getUser();
         }

         var10000 = this;
      }

      if (var10000.vault == null) {
         Path var3 = FabricLoader.getInstance().getConfigDir().resolve("larp-client/accounts");
         var10000 = this;
         if (!var2) {
            this.vault = new AccountVault(var3);
            this.proxyMarker = var3.resolve("proxy-enabled");
            if (!Files.exists(this.proxyMarker, LinkOption.NOFOLLOW_LINKS)) {
               return;
            }

            w.H("The saved proxy is still loading. Try again in a moment.");

            try {
               var10000 = this;
            } catch (RejectedExecutionException var6) {
               w.H("The saved proxy could not be loaded. Open the account list to retry or turn the proxy off.");
               return;
            }
         }

         try {
            var10000.worker.execute(this::restoreProxy);
         } catch (RejectedExecutionException var5) {
            w.H("The saved proxy could not be loaded. Open the account list to retry or turn the proxy off.");
         }
      }
   }

   public boolean unlocked() {
      return this.ready;
   }

   public boolean exists() {
      return this.stored;
   }

   public boolean busy() {
      return this.busy;
   }

   public boolean error() {
      return this.error;
   }

   public String status() {
      return this.status;
   }

   public String code() {
      return this.code;
   }

   public int revision() {
      return this.revision;
   }

   public List<AccountVault.Entry> entries() {
      return this.snapshot;
   }

   public List<i> proxies() {
      return this.proxySnapshot;
   }

   public UUID activeProxyId() {
      return this.activeProxyId;
   }

   public boolean canReturn(Minecraft var1) {
      boolean var2 = AccountVault.j;
      User var10000 = this.launcherUser;
      if (!var2) {
         if (this.launcherUser == null) {
            return false;
         }

         var10000 = var1.getUser();
      }

      if (!var2) {
         if (var10000 == this.launcherUser) {
            return false;
         }

         var10000 = this.launcherUser;
      }

      boolean var3 = var10000.getAccessToken().equals("0");
      return var2 ? var3 : !var3;
   }

   public User launcher() {
      return this.launcherUser;
   }

   public boolean legacy() {
      return this.legacy;
   }

   public void open(Screen var1) {
      this.start(Minecraft.getInstance());
      this.run(var1, "Loading saved accounts...", () -> {
         this.vault.open();
         this.syncProxy();
         return this.vault.legacyExists();
      }, var1x -> {
         String var3;
         MicrosoftAccounts var10000;
         label18: {
            label17: {
               boolean var2 = AccountVault.j;
               var10000 = this;
               boolean var10001 = var1x;
               if (!var2) {
                  this.legacy = var10001;
                  var10000 = this;
                  if (!var1x) {
                     break label17;
                  }

                  var10001 = this.snapshot.isEmpty();
               }

               if (var10001) {
                  var3 = "Previous list kept. Add your accounts again.";
                  break label18;
               }
            }

            var3 = "";
         }

         var10000.message(var3, false);
      });
   }

   public void add(Screen var1) {
      boolean var2 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var2) {
         if (!this.unlocked()) {
            return;
         }

         var10000 = this;
      }

      long var3 = var10000.generation.get() + 1L;
      this.run(var1, "Requesting Microsoft sign-in...", () -> {
         boolean var4 = AccountVault.j;
         if (this.generation.get() != var3) {
            throw new InterruptedException();
         }

         HttpClient var5 = MinecraftAuth.createHttpClient("LarpClient/" + rd.p + " MinecraftAuth/5.0.2");
         JavaAuthManager var6 = JavaAuthManager.create(var5).login(DeviceCodeMsaAuthService::new, var4x -> {
            boolean var5x = AccountVault.j;
            URI var6x = verificationLink(var4x.getDirectVerificationUri());
            if (!var5x) {
               if (!var4x.getUserCode().matches("[A-Za-z0-9-]{4,16}")) {
                  throw new IllegalArgumentException("Unexpected Microsoft verification code");
               }

               Minecraft.getInstance().execute(() -> {
                  boolean var6xx = AccountVault.j;
                  MicrosoftAccounts var10000x = this;
                  if (!var6xx) {
                     if (!this.current(var3, var1)) {
                        return;
                     }

                     this.code = var4x.getUserCode();
                     this.verification = var6x;
                     this.message("Approve this code on Microsoft's website.", false);
                     var10000x = this;
                  }

                  var10000x.openBrowser();
               });
            }
         });
         interrupted();
         MinecraftProfile var7 = var6.getMinecraftProfile().getUpToDate();
         if (!var4) {
            var6.getMinecraftToken().getUpToDate();
            interrupted();
            if (this.generation.get() != var3) {
               throw new InterruptedException();
            }

            this.vault.put(new AccountVault.Entry(var7.getId(), var7.getName(), JavaAuthManager.toJson(var6)));
         }

         return var7.getId();
      }, var1x -> this.message("Microsoft account saved. Select it and choose Switch.", false));
   }

   public void addToken(Screen var1, String var2, Runnable var3) {
      boolean var4 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var4) {
         if (!this.unlocked()) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.busy) {
         String var5;
         try {
            var5 = TokenLogin.normalize(var2);
         } catch (IllegalArgumentException var8) {
            this.message(var8.getMessage(), true);
            return;
         }

         Minecraft var6 = Minecraft.getInstance();
         User var7 = var6.getUser();
         this.run(var1, "Checking the access token...", () -> {
            boolean var10000x = AccountVault.j;
            TokenLogin.Profile var4x = TokenLogin.profile(var5, var6.getProxy());
            boolean var3x = var10000x;
            interrupted();
            AccountVault.Entry var5x = this.vault.entry(var4x.id());
            if (!var3x) {
               if (var5x != null && !TokenLogin.saved(var5x.authentication())) {
                  throw new AccountVault.Failure(var4x.name() + " is already saved with Microsoft sign-in. Choose Switch on that row.");
               }

               this.vault.put(new AccountVault.Entry(var4x.id(), var4x.name(), TokenLogin.state(var5, TokenLogin.expiry(var5))));
               interrupted();
            }

            return ClientAccountState.prepare(var6, new User(var4x.name(), var4x.id(), var5, Optional.empty(), Optional.empty()));
         }, var4x -> {
            var3.run();
            this.apply(var1, var7, var4x);
         });
      }
   }

   public void switchTo(Screen var1, UUID var2) {
      boolean var3 = AccountVault.j;
      Object var10000 = this;
      if (!var3) {
         if (!this.ready) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (((MicrosoftAccounts)var10000).busy) {
            return;
         }

         var10000 = this.snapshot.stream().filter(var1x -> var1x.id().equals(var2)).findFirst().orElse(null);
      }

      AccountVault.Entry var4 = (AccountVault.Entry)var10000;
      if (var4 != null) {
         User var5 = Minecraft.getInstance().getUser();
         if (!var3) {
            if (TokenLogin.saved(var4.authentication())) {
               this.run(var1, "Checking the saved token...", () -> {
                  Minecraft var4x = Minecraft.getInstance();
                  String var5x = TokenLogin.token(var4.authentication());
                  boolean var10000x = AccountVault.j;
                  TokenLogin.Profile var6 = TokenLogin.profile(var5x, var4x.getProxy());
                  boolean var3x = var10000x;
                  var10000x = var2.equals(var6.id());
                  if (!var3x) {
                     if (!var10000x) {
                        throw new AccountVault.Failure("This token now belongs to another account. Remove it and add it again.");
                     }

                     var10000x = var6.name().equals(var4.name());
                  }

                  if (!var10000x) {
                     this.vault.put(new AccountVault.Entry(var2, var6.name(), var4.authentication()));
                  }

                  interrupted();
                  return ClientAccountState.prepare(var4x, new User(var6.name(), var2, var5x, Optional.empty(), Optional.empty()));
               }, var3x -> this.apply(var1, var5, var3x));
               return;
            }

            this.run(
               var1,
               "Refreshing Microsoft account...",
               () -> {
                  boolean var10000x = AccountVault.j;
                  HttpClient var4x = MinecraftAuth.createHttpClient("LarpClient/" + rd.p + " MinecraftAuth/5.0.2");
                  JavaAuthManager var5x = JavaAuthManager.fromJson(var4x, var4.authentication());
                  boolean var3x = var10000x;

                  try {
                     var5x.getMinecraftToken().refresh();
                     MinecraftProfile var6 = var5x.getMinecraftProfile().refresh();
                     if (!var3x) {
                        if (!var2.equals(var6.getId())) {
                           throw new IOException("The saved account identity changed. Add it again.");
                        }

                        this.vault.put(new AccountVault.Entry(var2, var6.getName(), JavaAuthManager.toJson(var5x)));
                        interrupted();
                     }

                     return ClientAccountState.prepare(
                        Minecraft.getInstance(),
                        new User(var6.getName(), var6.getId(), var5x.getMinecraftToken().getUpToDate().getToken(), Optional.empty(), Optional.empty())
                     );
                  } catch (Exception var9) {
                     try {
                        MinecraftProfile var7 = var5x.getMinecraftProfile().getCached();
                        if (var7 != null && var2.equals(var7.getId())) {
                           this.vault.put(new AccountVault.Entry(var2, var7.getName(), JavaAuthManager.toJson(var5x)));
                        }
                     } catch (Exception var8) {
                        gw.b("Accounts", "Could not retain refreshed account state; sign in again if refresh fails");
                     }

                     throw var9;
                  }
               },
               var3x -> this.apply(var1, var5, var3x)
            );
         }
      }
   }

   public void returnToLauncher(Screen var1) {
      Minecraft var2 = Minecraft.getInstance();
      if (this.canReturn(var2)) {
         User var3 = var2.getUser();
         this.run(var1, "Preparing the launcher account...", () -> ClientAccountState.prepare(var2, this.launcherUser), var3x -> this.apply(var1, var3, var3x));
      }
   }

   private void apply(Screen var1, User var2, ClientAccountState var3) {
      boolean var4;
      ClientAccountState var6;
      boolean var10000 = AccountVault.j;
      Minecraft var5 = Minecraft.getInstance();
      var4 = var10000;
      var6 = var3;
      label49:
      if (!var4) {
         try {
            label72: {
               label58:
               if (var5.gui.screen() == var1) {
                  Minecraft var11 = var5;
                  if (!var4) {
                     if (var5.getUser() != var2) {
                        break label58;
                     }

                     var11 = var5;
                  }

                  if (ClientAccountState.outsideWorld(var11)) {
                     var3.install(var5);
                     if (var4) {
                        return;
                     }

                     this.message("Account switched.", false);
                     break label72;
                  }
               }

               this.message("Minecraft changed while signing in. Your current account was retained.", true);
               break label49;
            }
         } catch (Throwable var10) {
            if (!var4 && var6 != null) {
               try {
                  var6.close();
               } catch (Throwable var9) {
                  var10.addSuppressed(var9);
               }
            }

            throw var10;
         }

         if (var6 != null) {
            var6.close();
         }

         return;
      }

      ClientAccountState var12 = var6;
      if (!var4) {
         if (var6 == null) {
            return;
         }

         var12 = var6;
      }

      var12.close();
   }

   public void remove(Screen var1, UUID var2) {
      this.run(var1, "Removing saved account...", () -> {
         this.vault.remove(var2);
         return null;
      }, var1x -> this.message("Saved account removed. Its current Minecraft login, if active, stays signed in.", false));
   }

   public void archive(Screen var1) {
      boolean var2 = w.K() != null || w.v() != null;
      this.run(var1, "Starting a new saved list...", () -> {
         this.vault.archive();
         this.vault.open();
         this.syncProxy();
         return null;
      }, var2x -> this.message("Previous list kept for recovery. Add your accounts again." + (var2 ? " The proxy is off." : ""), false));
   }

   public void saveProxy(Screen var1, i var2, Runnable var3) {
      boolean var4 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var4) {
         if (!this.unlocked()) {
            return;
         }

         var10000 = this;
      }

      if (!var4) {
         if (var10000.busy) {
            return;
         }

         var10000 = this;
      }

      var10000.run(var1, "Testing the proxy...", () -> {
         MicrosoftAccounts.Tested var2x = this.test(var2);
         this.vault.putProxy(var2, true);
         this.marker(true);
         return var2x;
      }, var2x -> {
         var3.run();
         this.activate(var2x);
      });
   }

   public void useProxy(Screen var1, UUID var2) {
      boolean var3 = AccountVault.j;
      Object var10000 = this;
      if (!var3) {
         if (!this.unlocked()) {
            return;
         }

         var10000 = this;
      }

      if (!var3) {
         if (((MicrosoftAccounts)var10000).busy) {
            return;
         }

         var10000 = this.proxySnapshot.stream().filter(var1x -> var1x.id().equals(var2)).findFirst().orElse(null);
      }

      i var4 = (i)var10000;
      if (!var3) {
         if (var4 == null) {
            return;
         }

         this.run(var1, "Testing the proxy...", () -> {
            MicrosoftAccounts.Tested var3x = this.test(var4);
            this.vault.selectProxy(var2);
            this.marker(true);
            return var3x;
         }, this::activate);
      }
   }

   public void proxyOff(Screen var1) {
      boolean var2 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var2) {
         if (this.busy) {
            return;
         }

         var10000 = this;
      }

      if (!var2) {
         if (!var10000.ready) {
            w.V();

            try {
               this.marker(false);
            } catch (IOException var4) {
               gw.b("Proxy", "Could not clear the proxy marker ({})", var4.getClass().getSimpleName());
            }

            this.message("Proxy off for this session. The saved choice returns once the account list opens.", false);
            return;
         }

         var10000 = this;
      }

      var10000.run(var1, "Turning the proxy off...", () -> {
         this.vault.selectProxy(null);
         this.marker(false);
         return null;
      }, var1x -> {
         w.V();
         this.message("Proxy off. Server traffic connects directly.", false);
      });
   }

   public void removeProxy(Screen var1, UUID var2) {
      boolean var3 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var3) {
         if (!this.unlocked()) {
            return;
         }

         var10000 = this;
      }

      boolean var5 = var10000.busy;
      if (!var3) {
         if (var10000.busy) {
            return;
         }

         var5 = var2.equals(this.activeProxyId);
      }

      boolean var4 = var5;
      this.run(var1, "Removing the saved proxy...", () -> {
         boolean var3x = AccountVault.j;
         MicrosoftAccounts var10000x = this;
         if (!var3x) {
            this.vault.removeProxy(var2);
            if (!var4) {
               return null;
            }

            var10000x = this;
         }

         var10000x.marker(false);
         return null;
      }, var2x -> {
         if (var4) {
            w.V();
         }

         this.message(var4 ? "Proxy removed and turned off. Server traffic connects directly." : "Saved proxy removed.", false);
      });
   }

   private MicrosoftAccounts.Tested test(i var1) throws Exception {
      i.o var2;
      try {
         var2 = var1.resolve();
      } catch (UnknownHostException var5) {
         throw new a.z("Proxy " + var1.label() + ": the proxy host could not be found");
      }

      long var3 = w.b(var2);
      interrupted();
      return new MicrosoftAccounts.Tested(var2, var3);
   }

   private void activate(MicrosoftAccounts.Tested var1) {
      w.m(var1.proxy());
      this.message("Proxy on: " + var1.proxy().settings().label() + " (" + var1.millis() + " ms). Server traffic now uses it.", false);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   private void syncProxy() throws IOException {
      boolean var1 = AccountVault.j;
      i var2 = this.vault.activeProxy();
      if (!var1) {
         if (var2 != null) {
            i.o var3 = w.K();
            if (!var1) {
               i.o var10000;
               label29: {
                  if (var3 != null) {
                     var10000 = var3;
                     if (var1) {
                        break label29;
                     }

                     if (var3.settings().equals(var2)) {
                        this.marker(true);
                        return;
                     }
                  }

                  try {
                     var10000 = var2.resolve();
                  } catch (UnknownHostException var6) {
                     w.H("Proxy " + var2.label() + " could not be found. Choose another proxy or turn it off in the account list.");
                     return;
                  }
               }

               try {
                  w.m(var10000);
                  this.marker(true);
               } catch (UnknownHostException var5) {
                  w.H("Proxy " + var2.label() + " could not be found. Choose another proxy or turn it off in the account list.");
               }
            }

            return;
         }

         w.V();
         this.marker(false);
      }
   }

   private void restoreProxy() {
      try {
         this.vault.open();
         this.syncProxy();
      } catch (Exception var2) {
         gw.b("Proxy", "Saved proxy could not be loaded ({}); server connections stay paused", var2.getClass().getSimpleName());
         w.H("The saved proxy could not be loaded. Open the account list to retry or turn the proxy off.");
      }
   }

   private void marker(boolean var1) throws IOException {
      java.nio.file.Path var3 = null;
      boolean var2 = AccountVault.j;
      if (this.proxyMarker != null) {
         MicrosoftAccounts var4;
         label40: {
            label41: {
               boolean var10000 = var1;
               if (!var2) {
                  if (!var1) {
                     Files.deleteIfExists(this.proxyMarker);
                     return;
                  }

                  var3 = this.proxyMarker;
                  if (var2) {
                     break label41;
                  }

                  var10000 = Files.isSymbolicLink(this.proxyMarker);
               }

               if (var10000) {
                  throw new AccountVault.Failure("Unsafe proxy marker file.");
               }

               var4 = this;
               if (var2) {
                  break label40;
               }

               var3 = this.proxyMarker;
            }

            if (Files.exists(var3, LinkOption.NOFOLLOW_LINKS)) {
               return;
            }

            var4 = this;
         }

         Files.createFile(var4.proxyMarker);
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void openBrowser() {
      boolean var1 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var1) {
         if (this.verification == null) {
            return;
         }

         var10000 = this;
      }

      if (var1) {
         try {
            Blaze3D.openUri(var10000.verification);
         } catch (RuntimeException var3) {
            this.message("Open microsoft.com/link in your browser and enter the code shown here.", true);
         }
      } else if (var10000.busy) {
         label25:
         try {
            var10000 = this;
            break label25;
         } catch (RuntimeException var4) {
            this.message("Open microsoft.com/link in your browser and enter the code shown here.", true);
         }
      }
   }

   public void copyCode() {
      boolean var1 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var1) {
         if (!this.busy) {
            return;
         }

         var10000 = this;
      }

      if (!var10000.code.isBlank()) {
         Minecraft.getInstance().keyboardHandler.setClipboard(this.code);
      }
   }

   public void clearMessage() {
      boolean var1 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var1) {
         if (this.busy) {
            return;
         }

         var10000 = this;
      }

      if (!var1) {
         if (var10000.status.isEmpty()) {
            return;
         }

         var10000 = this;
      }

      var10000.message("", false);
   }

   static URI verificationLink(String var0) {
      String var10000 = null;
      URI var11 = null;
      boolean var1;
      URI var2;
      String var3;
      String var4;
      boolean var7;
      label88: {
         label91: {
            String var10001;
            var2 = URI.create(var0);
            boolean var10002 = AccountVault.j;
            var3 = var2.getHost();
            var4 = var2.getPath();
            var1 = var10002;
            var10000 = a(19980, 15376);
            var10001 = var3;
            label86:
            if (!var1) {
               if (!var10000.equals(var3)) {
                  var10000 = "www.microsoft.com";
                  var10001 = var3;
                  if (var1) {
                     break label86;
                  }

                  if (!var10000.equals(var3)) {
                     break label91;
                  }
               }

               var10000 = "/link";
               var10001 = var4;
            }

            var7 = var10000.equals(var10001);
            if (var1) {
               break label88;
            }

            if (var7) {
               var7 = true;
               break label88;
            }
         }

         var7 = false;
      }

      boolean var5;
      label73: {
         label92: {
            var5 = var7;
            String var8 = "login.live.com";
            String var13 = var3;
            if (!var1) {
               if (!var8.equals(var3)) {
                  break label92;
               }

               var8 = "/oauth20_remoteconnect.srf";
               var13 = var4;
            }

            var7 = var8.equals(var13);
            if (var1) {
               break label73;
            }

            if (var7) {
               var7 = true;
               break label73;
            }
         }

         var7 = false;
      }

      boolean var6;
      label94: {
         var6 = var7;
         String var10 = "https";
         if (!var1) {
            if (!var10.equals(var2.getScheme())) {
               throw new IllegalArgumentException("Unexpected Microsoft verification address");
            }

            var11 = var2;
            if (var1) {
               break label94;
            }

            var10 = var2.getUserInfo();
         }

         if (var10 != null) {
            throw new IllegalArgumentException("Unexpected Microsoft verification address");
         }

         var11 = var2;
      }

      if (!var1) {
         if (var11.getPort() != -1) {
            throw new IllegalArgumentException("Unexpected Microsoft verification address");
         }

         var11 = var2;
      }

      if (var11.getFragment() == null) {
         var7 = var5;
         if (!var1) {
            if (var5) {
               return var2;
            }

            var7 = var6;
         }

         if (!var7) {
            throw new IllegalArgumentException("Unexpected Microsoft verification address");
         } else {
            return var2;
         }
      } else {
         throw new IllegalArgumentException("Unexpected Microsoft verification address");
      }
   }

   private boolean current(long var1, Screen var3) {
      boolean var4 = AccountVault.j;
      boolean var10000 = this.stopped;
      if (!var4) {
         var10000 = !this.stopped;
      }

      return validRequest(var10000, this.generation.get(), var1, this.owner, var3, Minecraft.getInstance().gui.screen());
   }

   static boolean validRequest(boolean var0, long var1, long var3, Object var5, Object var6, Object var7) {
      boolean var8 = AccountVault.j;
      int var10000 = (com.larpclient.DecompiledValues.integer(var0));
      if (!var8) {
         if (!var0) {
            return false;
         }

         long var11;
         var10000 = (var11 = var1 - var3) == 0L ? 0 : (var11 < 0L ? -1 : 1);
      }

      if ((var10000 == 0)) {
         var10000 = (int)var5;
         if (!var8) {
            if (var5 != var6) {
               return false;
            }

            var10000 = (int)var7;
         }

         if (var10000 == var6) {
            return true;
         }
      }

      return false;
   }

   private static void interrupted() throws InterruptedException {
      if (Thread.currentThread().isInterrupted()) {
         throw new InterruptedException();
      }
   }

   private <T> void run(Screen var1, String var2, Callable<T> var3, Consumer<T> var4) {
      boolean var10000 = AccountVault.j;
      Minecraft var6 = Minecraft.getInstance();
      boolean var5 = var10000;
      MicrosoftAccounts var11 = this;
      if (!var5) {
         if (this.stopped) {
            return;
         }

         var11 = this;
      }

      if (!var11.busy) {
         Minecraft var12 = var6;
         if (!var5) {
            if (var6.gui.screen() != var1) {
               return;
            }

            var12 = var6;
         }

         if (ClientAccountState.outsideWorld(var12)) {
            long var7 = this.generation.incrementAndGet();
            this.owner = var1;
            this.busy = true;
            this.code = "";
            this.verification = null;
            this.message(var2, false);
            gw.C("Accounts", "Starting {}; explicit user request, local encrypted storage", var2);

            try {
               this.pending = this.worker.submit(() -> {
                  Object var9 = null;
                  boolean var8 = AccountVault.j;

                  try {
                     Object var10000x;
                     label27: {
                        var9 = var3.call();
                        if (!var8) {
                           if (!this.stopped) {
                              var10000x = this;
                              if (var8) {
                                 break label27;
                              }

                              if (this.generation.get() == var7) {
                                 var10000x = var9;
                                 break label27;
                              }
                           }

                           discard(var9);
                        }

                        return;
                     }

                     Object var10x = var10000x;
                     var6.execute(() -> {
                        boolean var7xx = AccountVault.j;
                        MicrosoftAccounts var10000xx = this;
                        if (!var7xx) {
                           if (!this.current(var7, var1)) {
                              discard(var10x);
                              return;
                           }

                           this.busy = false;
                           this.code = "";
                           this.verification = null;
                           var10000xx = this;
                        }

                        var10000xx.refreshSnapshot();

                        try {
                           var4.accept(var10x);
                        } catch (RuntimeException var9x) {
                           discard(var10x);
                           this.failed(var2, var9x);
                        }

                        this.revision++;
                     });
                  } catch (Exception var11x) {
                     discard(var9);
                     var6.execute(() -> {
                        boolean var6xx = AccountVault.j;
                        MicrosoftAccounts var10000xx = this;
                        if (!var6xx) {
                           if (!this.current(var7, var1)) {
                              return;
                           }

                           this.busy = false;
                           this.code = "";
                           this.verification = null;
                           var10000xx = this;
                        }

                        var10000xx.failed(var2, var11x);
                     });
                  }
               });
            } catch (RejectedExecutionException var10) {
               this.busy = false;
               this.message("A cancelled request is finishing. Retry in a moment.", true);
            }

            return;
         }
      }
   }

   private void failed(String var1, Exception var2) {
      boolean var3;
      String var7;
      label79: {
         this.refreshSnapshot();
         boolean var10000 = AccountVault.j;
         gw.b("Accounts", "stage={} failed ({}); current Minecraft account retained", var1, var2.getClass().getSimpleName());
         var3 = var10000;
         Exception var5 = var2;
         if (!var3) {
            if (var2 instanceof TimeoutException) {
               var7 = "Microsoft sign-in expired. Choose Add to try again.";
               break label79;
            }

            var5 = var2;
         }

         if (!var3) {
            if (var5 instanceof FileAlreadyExistsException) {
               var7 = "Another instance created the saved list. Choose Retry.";
               break label79;
            }

            var5 = var2;
         }

         if (!var3) {
            label48:
            if (!(var5 instanceof AccountVault.Failure)) {
               String var10001;
               label75: {
                  boolean var6 = var2 instanceof a.z;
                  if (!var3) {
                     if (var6) {
                        break label48;
                     }

                     var7 = var1;
                     var10001 = "token";
                     if (var3) {
                        break label75;
                     }

                     var6 = var1.contains(var10001);
                  }

                  if (var6) {
                     var7 = "Token sign-in could not finish. Check your connection and that the token still works, then retry.";
                     break label79;
                  }

                  var7 = var1;
                  if (var3) {
                     break label79;
                  }

                  var10001 = "proxy";
               }

               var7 = var7.contains(var10001) ? "The proxy could not be used. Check its address and login, then retry." : "Microsoft sign-in could not finish. Check your connection, Xbox account and Minecraft ownership, then retry.";
               break label79;
            }

            var5 = var2;
         }

         var7 = var5.getMessage();
      }

      String var4 = var7;
      String var8 = var4;
      if (!var3) {
         var8 = var4 == null ? "Account operation failed. Retry or sign in again." : var4;
      }

      this.message(var8, true);
   }

   private static void discard(Object var0) {
      boolean var1 = AccountVault.j;
      Object var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof ClientAccountState)) {
            return;
         }

         var10000 = var0;
      }

      ClientAccountState var2 = (ClientAccountState)var10000;
      var2.close();
   }

   private void message(String var1, boolean var2) {
      this.status = var1;
      this.error = var2;
      this.revision++;
   }

   private void refreshSnapshot() {
      java.util.UUID var12 = null;
      boolean var1;
      boolean var4;
      label85: {
         label88: {
            var1 = AccountVault.j;
            MicrosoftAccounts var10001 = this;
            if (!var1) {
               if (this.vault == null) {
                  break label88;
               }

               var10001 = this;
            }

            var4 = var10001.vault.unlocked();
            if (var1) {
               break label85;
            }

            if (var4) {
               var4 = true;
               break label85;
            }
         }

         var4 = false;
      }

      label74: {
         label89: {
            this.ready = var4;
            MicrosoftAccounts var5 = this;
            if (!var1) {
               if (this.vault == null) {
                  break label89;
               }

               var5 = this;
            }

            var4 = var5.vault.exists();
            if (var1) {
               break label74;
            }

            if (var4) {
               var4 = true;
               break label74;
            }
         }

         var4 = false;
      }

      label63: {
         this.stored = var4;
         MicrosoftAccounts var7 = this;
         if (!var1) {
            if (!this.ready) {
               var8 = List.of();
               break label63;
            }

            var7 = this;
         }

         var8 = var7.vault.entries();
      }

      label57: {
         this.snapshot = var8;
         MicrosoftAccounts var9 = this;
         if (!var1) {
            if (!this.ready) {
               var10 = List.of();
               break label57;
            }

            var9 = this;
         }

         var10 = var9.vault.proxies();
      }

      i var3;
      label51: {
         this.proxySnapshot = var10;
         MicrosoftAccounts var10000 = this;
         if (!var1) {
            if (!this.ready) {
               var3 = null;
               break label51;
            }

            var10000 = this;
         }

         var3 = var10000.vault.activeProxy();
      }

      label45: {
         i var2 = var3;
         i var11 = var2;
         if (!var1) {
            if (var2 == null) {
               var12 = null;
               break label45;
            }

            var11 = var2;
         }

         var12 = var11.id();
      }

      this.activeProxyId = var12;
   }

   public void cancel(Screen var1) {
      boolean var2 = AccountVault.j;
      MicrosoftAccounts var10000 = this;
      if (!var2) {
         if (this.owner != var1) {
            return;
         }

         var10000 = this;
      }

      label33: {
         if (!var2) {
            if (!var10000.busy) {
               return;
            }

            var10000 = this;
            if (var2) {
               break label33;
            }

            this.generation.incrementAndGet();
            var10000 = this;
         }

         if (var10000.pending != null) {
            this.pending.cancel(true);
         }

         this.worker.purge();
         this.busy = false;
         this.code = "";
         this.verification = null;
         var10000 = this;
      }

      var10000.message("Cancelled. Your current Minecraft account was retained.", false);
      gw.C("Accounts", "Pending account operation cancelled; late results will be discarded");
   }

   public void stop() {
      boolean var10000 = AccountVault.j;
      this.stopped = true;
      boolean var1 = var10000;
      MicrosoftAccounts var3 = this;
      if (!var1) {
         this.generation.incrementAndGet();
         if (this.pending != null) {
            this.pending.cancel(true);
         }

         var3 = this;
      }

      var3.worker.shutdownNow();
      Thread var2 = new Thread(() -> {
         boolean var1x = AccountVault.j;

         try {
            this.worker.awaitTermination(35L, TimeUnit.SECONDS);
         } catch (InterruptedException var3x) {
            Thread.currentThread().interrupt();
         }

         MicrosoftAccounts var10000x = this;
         if (!var1x) {
            if (this.vault == null) {
               return;
            }

            var10000x = this;
         }

         var10000x.vault.close();
      }, "Larp account cleanup");
      var2.setDaemon(true);
      var2.start();
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private record Tested(i.o proxy, long millis) {
   }
}
