package com.larpclient;

import com.larpclient.module.Module;
import com.larpclient.module.d1;
import com.larpclient.module.db;
import com.larpclient.module.dd;
import com.larpclient.module.o0;
import com.larpclient.module.o8;
import com.larpclient.module.o9;
import com.larpclient.module.ob;
import com.larpclient.module.oc;
import com.larpclient.module.oi;
import com.larpclient.module.op;
import com.larpclient.module.oq;
import com.larpclient.module.os;
import com.larpclient.module.oz;
import com.larpclient.module.v5;
import com.larpclient.module.v6;
import com.larpclient.module.v9;
import com.larpclient.module.vb;
import com.larpclient.module.vf;
import com.larpclient.module.vk;
import com.larpclient.module.vq;
import com.larpclient.module.vw;
import com.larpclient.module.vy;
import com.larpclient.module.w4;
import com.larpclient.module.w7;
import com.larpclient.module.we;
import com.larpclient.module.wf;
import com.larpclient.module.wh;
import com.larpclient.module.wm;
import com.larpclient.module.wr;
import com.larpclient.module.wu;
import com.larpclient.module.wx;
import com.larpclient.module.x2;
import com.larpclient.module.x6;
import com.larpclient.module.x7;
import com.larpclient.module.x8;
import com.larpclient.module.x9;
import com.larpclient.module.xa;
import com.larpclient.module.xb;
import com.larpclient.module.xc;
import com.larpclient.module.xd;
import com.larpclient.module.xe;
import com.larpclient.module.xf;
import com.larpclient.module.xg;
import com.larpclient.module.xh;
import com.larpclient.module.xi;
import com.larpclient.module.xj;
import com.larpclient.module.xk;
import com.larpclient.module.xl;
import com.larpclient.module.xm;
import com.larpclient.module.xn;
import com.larpclient.module.xo;
import com.larpclient.module.xp;
import com.larpclient.module.xw;
import com.larpclient.module.xx;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;

public final class mr {
   private static  String[] a;
   private static  String[] b;

   public static List<mr.w> z(Module var0) {
      String var83 = null;
      boolean var1 = mz.Y;
      Module var10000 = var0;
      if (!var1) {
         if (!(var0 instanceof sz)) {
            ArrayList var7 = new ArrayList();
            Set var8 = Collections.newSetFromMap(new IdentityHashMap());
            var10000 = var0;
            if (!var1) {
               if (var0.keybindMode() != null) {
                  var8.add(var0.keybindMode());
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof v9) {
                  v9 var9 = (v9)var0;
                  var7.add(new mr.w("Click controls", var9.i()));
                  var7.add(new mr.w("Timing", var9.N()));
                  var7.add(new mr.w("Targets and mining", var9.v()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof vy) {
                  vy var10 = (vy)var0;
                  var7.add(new mr.w("Rod controls", var10.m()));
                  var7.add(new mr.w("Range and timing", var10.W()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof oc) {
                  oc var11 = (oc)var0;
                  var7.add(new mr.w("Zoom controls", var11.s()));
                  var7.add(new mr.w("View", var11.D()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xg) {
                  xg var12 = (xg)var0;
                  var7.add(new mr.w("Effects", var12.u(), true));
                  var7.add(new mr.w("Sounds", var12.P(), true));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xh) {
                  xh var13 = (xh)var0;
                  var7.add(new mr.w("Particles", var13.k(), true));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof vq) {
                  vq var14 = (vq)var0;
                  var7.add(new mr.w("Targets", var14.F()));
                  var7.add(new mr.w("Damage and safety", var14.V()));
                  var7.add(new mr.w("Placing and breaking", var14.I()));
                  var7.add(new mr.w("Switching", var14.e()));
                  var7.add(new mr.w("Kill Aura", var14.a()));
                  var7.add(new mr.w("Aim", var14.J()));
                  var7.add(new mr.w("Pauses", var14.C()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof vk) {
                  vk var15 = (vk)var0;
                  var7.add(new mr.w("Actions", var15.f()));
                  var7.add(new mr.w("Targets", var15.O()));
                  var7.add(new mr.w("Aim", var15.B()));
                  var7.add(new mr.w("Damage and pauses", var15.L()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof vw) {
                  vw var16 = (vw)var0;
                  var7.add(new mr.w("Aim", var16.n()));
                  var7.add(new mr.w("Shot", var16.M()));
                  var7.add(new mr.w("Targets", var16.j()));
                  var7.add(new mr.w("Damage", var16.q()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof v6) {
                  v6 var17 = (v6)var0;
                  var7.add(new mr.w("Rotation", var17.e()));
                  var7.add(new mr.w("Attack", var17.A()));
                  var7.add(new mr.w("Targets", var17.W(), true));
                  var7.add(new mr.w("Selection", var17.y()));
                  var7.add(new mr.w("Utils", var17.h(), true));
                  var7.add(new mr.w("No Attack When", var17.j(), true));
                  var7.add(new mr.w("Indicators", var17.w()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xl) {
                  xl var18 = (xl)var0;
                  var7.add(new mr.w("Custom sound", var18.d()));
                  var7.add(new mr.w("Behavior", var18.A()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof x8) {
                  x8 var19 = (x8)var0;
                  var7.add(new mr.w("Impact style", var19.j$Listp()));
                  var7.add(new mr.w("Hit rings", var19.z()));
                  var7.add(new mr.w("Colors", var19.X()));
                  var7.add(mr.w.advanced("Advanced", var19.f()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof x2) {
                  x2 var20 = (x2)var0;
                  var7.add(new mr.w("Finisher", var20.d()));
                  var7.add(new mr.w("Feedback", var20.t()));
                  var7.add(mr.w.advanced("Distance", var20.F()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xp) {
                  xp var21 = (xp)var0;
                  var7.add(new mr.w("Sky", List.of(var21.C())));
                  var7.addAll(W(var21));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xf) {
                  xf var22 = (xf)var0;
                  var7.add(new mr.w("Sky", List.of(var22.H())));
                  var7.addAll(M(var22));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof o8) {
                  o8 var23 = (o8)var0;
                  var7.add(new mr.w("World ambience", List.of(var23.p, var23.q)));
                  var7.add(new mr.w("Color grading", List.of(var23.d, var23.o, var23.k)));
                  var7.add(mr.w.advanced("Fine grading", List.of(var23.W, var23.n, var23.z, var23.I, var23.s)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof x7) {
                  x7 var24 = (x7)var0;
                  var7.add(new mr.w("Motion blur", List.of(var24.i, var24.k)));
                  var7.add(mr.w.advanced("Streaks", List.of(var24.B, var24.m)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof wu) {
                  wu var25 = (wu)var0;
                  var7.add(new mr.w("World particles", List.of(var25.N, var25.P, var25.c, var25.z, var25.r, var25.R)));
                  var7.add(new mr.w("Floating motion", List.of(var25.u, var25.M, var25.b, var25.F)));
                  var7.add(new mr.w("Flying comets", List.of(var25.G, var25.E, var25.I)));
                  var7.add(new mr.w("Appearance", List.of(var25.o, var25.J, var25.Y, var25.q, var25.p)));
                  var7.add(mr.w.advanced("Particle limit", List.of(var25.d)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof oq) {
                  oq var26 = (oq)var0;
                  var7.add(new mr.w("Wearers", var26.W(), true));
                  var7.add(new mr.w("Appearance", var26.y()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof x9) {
                  x9 var27 = (x9)var0;
                  var7.add(new mr.w("Wearers", List.of(var27.d, var27.x), true));
                  var7.add(new mr.w("Headless head", List.of(var27.q, var27.T)));
                  var7.add(new mr.w("Korblox leg", List.of(var27.V, var27.Y, var27.J, var27.w)));
                  var7.add(new mr.w("Spike colors", List.of(var27.I, var27.y, var27.D)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof wm) {
                  wm var28 = (wm)var0;
                  var7.add(new mr.w("Hats", var28.A(), true));
                  var7.add(new mr.w("Wearers", var28.u(), true));
                  var7.add(new mr.w("Appearance", var28.d$Listp()));
                  var7.add(mr.w.advanced("Shape", var28.Z$Listp()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof os) {
                  os var29 = (os)var0;
                  var7.add(new mr.w("Trail", var29.G()));
                  var7.add(new mr.w("Appearance", var29.p()));
                  var7.add(new mr.w("Motion", var29.M()));
                  var7.add(mr.w.advanced("History and limits", var29.X()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof w4) {
                  w4 var30 = (w4)var0;
                  var7.add(new mr.w("Effect", var30.D()));
                  var7.add(new mr.w("Appearance", var30.c()));
                  var7.add(mr.w.advanced("Advanced", var30.s()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof wh) {
                  wh var31 = (wh)var0;
                  var7.add(new mr.w("Effect", var31.M()));
                  var7.add(new mr.w("Appearance", var31.o()));
                  var7.add(mr.w.advanced("Advanced", var31.I()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xb) {
                  xb var32 = (xb)var0;
                  var7.add(new mr.w("Distance", var32.r()));
                  var7.add(new mr.w("Atmosphere", var32.E()));
                  var7.add(new mr.w("Sky", var32.A()));
                  var7.add(mr.w.advanced("Where", var32.G()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof x6) {
                  x6 var33 = (x6)var0;
                  var7.add(new mr.w("Body effect", var33.u()));
                  var7.add(new mr.w("Appearance", var33.y$Listp()));
                  var7.add(new mr.w("Motion", var33.O()));
                  var7.add(mr.w.advanced("Refraction", var33.F()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xn) {
                  xn var34 = (xn)var0;
                  var7.add(new mr.w("Jump effect", var34.q()));
                  var7.add(new mr.w("Shape and timing", var34.l()));
                  var7.add(new mr.w("Appearance", var34.c()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof oi) {
                  oi var35 = (oi)var0;
                  var7.add(new mr.w("Target effect", var35.f()));
                  var7.add(new mr.w("Colors", var35.I()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof wf) {
                  wf var36 = (wf)var0;
                  var7.add(new mr.w("Shape", var36.U()));
                  var7.add(new mr.w("Appearance", var36.i()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xd) {
                  xd var37 = (xd)var0;
                  var7.add(new mr.w("Hand effect", var37.s()));
                  var7.add(new mr.w("Appearance", var37.n()));
                  var7.add(mr.w.advanced("History and motion", var37.k()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xo) {
                  xo var38 = (xo)var0;
                  var7.add(new mr.w("Hand flames", var38.c()));
                  var7.add(new mr.w("Colors", var38.x()));
                  var7.add(new mr.w("Motion", var38.E()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xx) {
                  xx var39 = (xx)var0;
                  var7.add(new mr.w("Pearl trail", var39.G()));
                  var7.add(new mr.w("Colors", var39.U()));
                  var7.add(mr.w.advanced("Drift and fade", var39.q()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xa) {
                  xa var40 = (xa)var0;
                  var7.add(new mr.w("Damage sources", var40.o(), true));
                  var7.add(new mr.w("Labels", var40.N$Listp()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xm) {
                  xm var41 = (xm)var0;
                  var7.add(new mr.w("Character", var41.l()));
                  var7.add(mr.w.advanced("Diagnostics", var41.F()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xk) {
                  xk var42 = (xk)var0;
                  var7.add(new mr.w("Interface", var42.Q(), true));
                  var7.add(new mr.w("Camera", var42.D(), true));
                  var7.add(new mr.w("World and timing", var42.j()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof wx) {
                  wx var43 = (wx)var0;
                  var7.add(new mr.w("Entities", var43.N(), true));
                  var7.add(new mr.w("Style", List.of(var43.D, var43.V, var43.P)));
                  var7.add(new mr.w("Colors", var43.x()));
                  var7.add(new mr.w("Outline and fill", var43.j.o()));
                  var7.add(new mr.w("Glow", var43.j.g()));
                  var7.add(new mr.w("Motion", var43.j.G()));
                  var7.add(new mr.w("Occlusion", var43.s()));
                  var7.add(mr.w.advanced("Distance and limits", var43.y()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xw) {
                  xw var44 = (xw)var0;
                  var7.add(new mr.w("Colors", var44.X.c()));
                  var7.add(new mr.w("Outline and fill", var44.X.o()));
                  var7.add(new mr.w("Glow", var44.X.g()));
                  var7.add(new mr.w("Gradient motion", var44.X.G()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xi) {
                  xi var45 = (xi)var0;
                  var7.add(new mr.w("Entities", var45.f(), true));
                  var7.add(new mr.w("Highlight", var45.N()));
                  var7.add(new mr.w("Colors", var45.H()));
                  var7.add(new mr.w("Stroke", var45.x()));
                  var7.add(new mr.w("Health", var45.Q()));
                  var7.add(mr.w.advanced("Limits and alerts", var45.c()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xc) {
                  xc var46 = (xc)var0;
                  var7.add(new mr.w("Drops", var46.v()));
                  var7.add(new mr.w("Appearance", var46.L()));
                  var7.add(mr.w.advanced("Item limit", var46.V()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof oz) {
                  oz var47 = (oz)var0;
                  var7.add(new mr.w("Entities", var47.g(), true));
                  var7.add(new mr.w("Lines", var47.y()));
                  var7.add(mr.w.advanced("Entity limit", var47.N()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xe) {
                  xe var48 = (xe)var0;
                  var7.add(new mr.w("Entities", var48.r(), true));
                  var7.add(new mr.w("Label content", var48.O(), true));
                  var7.add(new mr.w("Placement", var48.Z()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof o0) {
                  o0 var49 = (o0)var0;
                  var7.add(new mr.w("Ore view", var49.S()));
                  var7.add(new mr.w("Show", var49.k(), true));
                  var7.add(new mr.w("Markers", var49.a()));
                  var7.add(mr.w.advanced("Marker limit", var49.L()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof sp) {
                  sp var50 = (sp)var0;
                  var7.add(new mr.w("Crystal", var50.d()));
                  var7.add(new mr.w("Appearance", var50.N()));
                  var7.add(new mr.w("Motion", var50.C()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof sc) {
                  sc var51 = (sc)var0;
                  var7.add(new mr.w("Companion", var51.q()));
                  var7.add(new mr.w("Follow", var51.C()));
                  var7.add(new mr.w("Finish", var51.N()));
                  var7.add(new mr.w("Glow", var51.y()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof s0) {
                  s0 var52 = (s0)var0;
                  var7.add(new mr.w("Coins", var52.y(), true));
                  var7.add(new mr.w("Ring", var52.C()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof sx) {
                  sx var53 = (sx)var0;
                  var7.add(new mr.w("Surface", List.of(var53.J, var53.T, var53.m, var53.z, var53.g)));
                  var7.add(new mr.w("Water view", List.of(var53.e, var53.E)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof sr) {
                  sr var54 = (sr)var0;
                  var7.add(new mr.w("Foliage", List.of(var54.r, var54.B, var54.b), true));
                  var7.add(new mr.w("Wind", List.of(var54.l, var54.y, var54.t)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof sn) {
                  sn var55 = (sn)var0;
                  var7.add(new mr.w("Puddles", List.of(var55.D, var55.i, var55.l, var55.R, var55.y)));
                  var7.add(new mr.w("Rain", List.of(var55.a, var55.U), true));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof so) {
                  so var56 = (so)var0;
                  var7.add(new mr.w("Ground", List.of(var56.b, var56.R, var56.q, var56.U)));
                  var7.add(new mr.w("Snowfall", List.of(var56.l, var56.C, var56.W, var56.o)));
                  var7.add(new mr.w("Footsteps", List.of(var56.B, var56.F)));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof we) {
                  we var57 = (we)var0;
                  var7.add(new mr.w("Appearance", var57.F()));
                  var7.add(new mr.w("Animation", var57.v()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof vf) {
                  vf var58 = (vf)var0;
                  var7.add(new mr.w("Detection", var58.detectionSettings()));
                  if (!var1) {
                     if (var58 instanceof v5 var73) {
                        var7.add(new mr.w("Diagnostics", var73.G()));
                     }

                     var7.add(new mr.w("Scanning", var58.b()));
                     var7.add(new mr.w("Markers", var58.markerSettings()));
                     var7.add(new mr.w("Alerts", var58.X()));
                  }
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof d1) {
                  d1 var59 = (d1)var0;
                  var7.add(new mr.w("Detection", var59.W()));
                  var7.add(new mr.w("Alerts", var59.Q()));
                  var7.add(new mr.w("Appearance", var59.v()));
               }

               var10000 = var0;
            }

            label548: {
               label645: {
                  if (!var1) {
                     if (var10000 instanceof hu) {
                        hu var60 = (hu)var0;

                        for (hu.t var77 : var60.settingGroups()) {
                           if (var1) {
                              break label645;
                           }

                           mr.w var86;
                           label540: {
                              hu.t var10001 = var77;
                              if (!var1) {
                                 if (!var77.advanced()) {
                                    var86 = new mr.w(var77.title(), var77.settings());
                                    break label540;
                                 }

                                 var10001 = var77;
                              }

                              var86 = mr.w.advanced(var10001.title(), var77.settings());
                           }

                           var7.add(var86);
                           if (var1) {
                              break;
                           }
                        }
                     }

                     var10000 = var0;
                  }

                  if (var1) {
                     break label548;
                  }

                  if (var10000 instanceof ge) {
                     ge var61 = (ge)var0;
                     var7.add(new mr.w("Display", var61.m()));
                     var7.add(new mr.w("Shortcut", var61.L()));
                  }
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof s2) {
                  s2 var62 = (s2)var0;
                  var7.add(new mr.w("Display", var62.q()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof dd) {
                  dd var63 = (dd)var0;
                  var7.add(new mr.w("Scanning", var63.Y()));
                  var7.add(new mr.w("Appearance", var63.q()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof db) {
                  db var64 = (db)var0;
                  var7.add(new mr.w("Passage colors", var64.f()));
                  var7.add(new mr.w("Rendering", var64.z()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof w7) {
                  w7 var65 = (w7)var0;
                  var8.addAll(var65.l());
                  var7.add(new mr.w("Highlights", var65.D()));
                  var7.add(new mr.w("Labels", var65.I()));
                  var7.add(new mr.w("Tracers", var65.W()));
                  var7.add(new mr.w("Appearance", var65.i()));
                  var7.add(mr.w.advanced("Limits", var65.j()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof op) {
                  op var66 = (op)var0;
                  var7.add(new mr.w("Storage types", var66.F(), true));
                  var7.add(new mr.w("Highlights", var66.u()));
                  var7.add(new mr.w("Appearance", var66.L()));
                  var7.add(mr.w.advanced("Distance and limits", var66.w()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof xj) {
                  xj var72 = (xj)var0;
                  return List.of(new mr.w("Widgets", var72.N(), true), new mr.w("Panels", var72.J()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof wr) {
                  wr var67 = (wr)var0;
                  var7.add(new mr.w("Swing", var67.s()));
                  var7.add(mr.w.advanced("Fine tuning", var67.I()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof o9) {
                  o9 var68 = (o9)var0;
                  var7.add(new mr.w("Swing", var68.S()));
                  var7.add(new mr.w("Main hand", var68.N()));
                  var7.add(new mr.w("Offhand", var68.g()));
               }

               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof ob) {
                  ob var69 = (ob)var0;
                  var7.add(new mr.w("Appearance", List.of(var69.R, var69.w, var69.m)));
                  var7.add(new mr.w("Inspect", List.of(var69.c, var69.o, var69.W)));
                  var7.add(mr.w.advanced("Hand placement", List.of(var69.Y, var69.k, var69.S, var69.e)));
               }

               mz.j().groups(var0, var7, var8);
               var10000 = var0;
            }

            if (!var1) {
               if (var10000 instanceof vb) {
                  vb var70 = (vb)var0;
                  var7.add(new mr.w("Trap", var70.o()));
                  var7.add(mr.w.advanced("Advanced", var70.W()));
               }

               var10000 = var0;
            }

            bd var71 = bd.k(var10000);
            if (var71 != null) {
               var7.add(var0 instanceof vb ? mr.w.advanced("Highlight", var71.C()) : new mr.w("Highlight", var71.C()));
            }

            for (mr.w var78 : var7) {
               var8.addAll(var78.settings());
               if (var1) {
                  break;
               }
            }

            List var76 = var0.getSettings().stream().filter(var1x -> {
               boolean var2x = mz.Y;
               boolean var10000x = var8.contains(var1x);
               if (!var2x) {
                  var10000x = !var10000x;
               }

               return var10000x;
            }).toList();
            List var81 = var76;
            if (!var1) {
               label493:
               if (!var76.isEmpty()) {
                  label511: {
                     boolean var82 = var7.isEmpty();
                     if (!var1) {
                        if (var82) {
                           var83 = "Settings";
                           break label511;
                        }

                        var82 = var0 instanceof xp;
                     }

                     var83 = var82 ? "General" : "Defaults";
                  }

                  String var79;
                  label504: {
                     label649: {
                        var79 = var83;
                        var10000 = var0;
                        if (!var1) {
                           if (var0 instanceof v5) {
                              break label649;
                           }

                           var10000 = var0;
                        }

                        boolean var85 = var10000 instanceof op;
                        if (var1) {
                           break label493;
                        }

                        if (!var85) {
                           break label504;
                        }
                     }

                     var79 = "Appearance";
                  }

                  var7.add(new mr.w(var79, var76));
               }

               var7.addAll(mz.j().trailingGroups(var0));
               var81 = List.copyOf(var7);
            }

            return var81;
         }

         var10000 = var0;
      }

      sz var2;
      ArrayList var3;
      label650: {
         var2 = (sz)var10000;
         var3 = new ArrayList();
         var3.add(new mr.w("Sky", List.of(var2.A())));
         Module var6 = var2.i();
         if (!var1) {
            if (var6 instanceof xp var4) {
               var3.addAll(W(var4));
               if (!var1) {
                  break label650;
               }
            }

            var6 = var2.i();
         }

         if (var1) {
            return List.copyOf(var3);
         }

         if (var6 instanceof xf var5) {
            var3.addAll(M(var5));
         }
      }

      var3.add(mr.w.advanced("Existing keybinds", var2.b()));
      return List.copyOf(var3);
   }

   private static List<mr.w> W(xp var0) {
      return List.of(
         new mr.w("Appearance", var0.w()),
         new mr.w("Motion", var0.l()),
         new mr.w("Atmosphere", var0.A()),
         mr.w.advanced("Detail and placement", var0.d())
      );
   }

   private static List<mr.w> M(xf var0) {
      return List.of(new mr.w("Appearance", var0.Z()), new mr.w("Motion and pattern", var0.A()));
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   public record w(String title, List<com.larpclient.module.p<?>> settings, boolean chips, boolean collapsed) {
      public w(String var1, List<com.larpclient.module.p<?>> var2) {
         this(var1, var2, false, false);
      }

      public w(String var1, List<com.larpclient.module.p<?>> var2, boolean var3) {
         this(var1, var2, var3, false);
      }

      public static mr.w advanced(String var0, List<com.larpclient.module.p<?>> var1) {
         return new mr.w(var0, var1, false, true);
      }
   }
}
