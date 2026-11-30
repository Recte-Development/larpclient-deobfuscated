package com.larpclient.loader;

import com.larpclient.ge;
import com.larpclient.gw;
import com.larpclient.s0;
import com.larpclient.s2;
import com.larpclient.s3;
import com.larpclient.s4;
import com.larpclient.s6;
import com.larpclient.s7;
import com.larpclient.s_;
import com.larpclient.sc;
import com.larpclient.sf;
import com.larpclient.sg;
import com.larpclient.si;
import com.larpclient.so;
import com.larpclient.sp;
import com.larpclient.su;
import com.larpclient.module.Module;
import com.larpclient.module.d0;
import com.larpclient.module.d1;
import com.larpclient.module.d2;
import com.larpclient.module.d3;
import com.larpclient.module.d4;
import com.larpclient.module.d6;
import com.larpclient.module.d7;
import com.larpclient.module.d8;
import com.larpclient.module.d9;
import com.larpclient.module.d_;
import com.larpclient.module.da;
import com.larpclient.module.db;
import com.larpclient.module.dc;
import com.larpclient.module.dd;
import com.larpclient.module.de;
import com.larpclient.module.dg;
import com.larpclient.module.dh;
import com.larpclient.module.di;
import com.larpclient.module.dj;
import com.larpclient.module.dk;
import com.larpclient.module.dm;
import com.larpclient.module.dn;
import com.larpclient.module.dp;
import com.larpclient.module.dr;
import com.larpclient.module.ds;
import com.larpclient.module.dt;
import com.larpclient.module.du;
import com.larpclient.module.dv;
import com.larpclient.module.dw;
import com.larpclient.module.dy;
import com.larpclient.module.dz;
import com.larpclient.module.o0;
import com.larpclient.module.o8;
import com.larpclient.module.oa;
import com.larpclient.module.ob;
import com.larpclient.module.oc;
import com.larpclient.module.oi;
import com.larpclient.module.ok;
import com.larpclient.module.ol;
import com.larpclient.module.oo;
import com.larpclient.module.op;
import com.larpclient.module.oq;
import com.larpclient.module.os;
import com.larpclient.module.ow;
import com.larpclient.module.oz;
import com.larpclient.module.v0;
import com.larpclient.module.v1;
import com.larpclient.module.v2;
import com.larpclient.module.v3;
import com.larpclient.module.v4;
import com.larpclient.module.v5;
import com.larpclient.module.v6;
import com.larpclient.module.v7;
import com.larpclient.module.v8;
import com.larpclient.module.v9;
import com.larpclient.module.v_;
import com.larpclient.module.va;
import com.larpclient.module.vb;
import com.larpclient.module.vc;
import com.larpclient.module.ve;
import com.larpclient.module.vg;
import com.larpclient.module.vh;
import com.larpclient.module.vi;
import com.larpclient.module.vj;
import com.larpclient.module.vk;
import com.larpclient.module.vl;
import com.larpclient.module.vm;
import com.larpclient.module.vn;
import com.larpclient.module.vo;
import com.larpclient.module.vq;
import com.larpclient.module.vr;
import com.larpclient.module.vs;
import com.larpclient.module.vt;
import com.larpclient.module.vu;
import com.larpclient.module.vv;
import com.larpclient.module.vw;
import com.larpclient.module.vx;
import com.larpclient.module.vy;
import com.larpclient.module.vz;
import com.larpclient.module.w1;
import com.larpclient.module.w3;
import com.larpclient.module.w5;
import com.larpclient.module.w6;
import com.larpclient.module.w7;
import com.larpclient.module.w8;
import com.larpclient.module.w9;
import com.larpclient.module.wb;
import com.larpclient.module.wd;
import com.larpclient.module.we;
import com.larpclient.module.wf;
import com.larpclient.module.wg;
import com.larpclient.module.wi;
import com.larpclient.module.wk;
import com.larpclient.module.wm;
import com.larpclient.module.wn;
import com.larpclient.module.wo;
import com.larpclient.module.wp;
import com.larpclient.module.wq;
import com.larpclient.module.wr;
import com.larpclient.module.ws;
import com.larpclient.module.ww;
import com.larpclient.module.wx;
import com.larpclient.module.wy;
import com.larpclient.module.wz;
import com.larpclient.module.x1;
import com.larpclient.module.x2;
import com.larpclient.module.x3;
import com.larpclient.module.x5;
import com.larpclient.module.x6;
import com.larpclient.module.x7;
import com.larpclient.module.x8;
import com.larpclient.module.x9;
import com.larpclient.module.xa;
import com.larpclient.module.xc;
import com.larpclient.module.xd;
import com.larpclient.module.xe;
import com.larpclient.module.xf;
import com.larpclient.module.xg;
import com.larpclient.module.xh;
import com.larpclient.module.xi;
import com.larpclient.module.xm;
import com.larpclient.module.xn;
import com.larpclient.module.xo;
import com.larpclient.module.xp;
import com.larpclient.module.xq;
import com.larpclient.module.xr;
import com.larpclient.module.xs;
import com.larpclient.module.xt;
import com.larpclient.module.xu;
import com.larpclient.module.xv;
import com.larpclient.module.xx;
import com.larpclient.module.xz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.function.BooleanSupplier;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents.ClientStopping;
import net.minecraft.client.Minecraft;

public final class nj implements AutoCloseable {
   private final ScheduledThreadPoolExecutor t;
   private final List<nj.h<?>> K = new ArrayList<>();
   private final List<nj.t> k = new ArrayList<>();
   private Object E;
   private nj.b<u0> Z;
   private static volatile long H;
   private static  String[] a;
   private static  String[] b;

   public nj(pv var1) {
      this.t = new ScheduledThreadPoolExecutor(2, var0 -> {
         Thread var1x = new Thread(var0, "Larp-visual-delivery");
         var1x.setDaemon(true);
         return var1x;
      });
      this.t.setRemoveOnCancelPolicy(true);
      int var10000 = fw.x;
      nj.h<n0> var3 = this.R(var1.n(w5.class), "custom-fov", n0.class);
      nj.h<nx> var4 = this.R(var1.n(xv.class), "no-weather", nx.class);
      nj.h<pk> var5 = this.R(var1.n(xs.class), "fullbright", pk.class);
      w5.x(var3::U);
      int var2 = var10000;
      xv.A(var4::U);
      xs.L(var5::U, var5::P);
      nj.t var6 = this.K("visuals");
      xt.i(var6.D(var1.n(xt.class), us.class)::Q);
      oa.v(var6.D(var1.n(oa.class), fh.class)::Q);
      xh.W(var6.D(var1.n(xh.class), com.larpclient.loader.h.class)::Q);
      xq.H(var6.D(var1.n(xq.class), pc.class)::Q);
      wi.t(var6.D(var1.n(wi.class), ue.class)::Q);
      ww.J(var6.D(var1.n(ww.class), pb.class)::Q);
      oc.g(var6.D(var1.n(oc.class), fv.class)::Q);
      wg.K(var6.D(var1.n(wg.class), n2.class)::Q);
      xz.F(var6.D(var1.n(xz.class), s.class)::Q);
      wn.f(var6.D(var1.n(wn.class), pp.class)::Q);
      nj.t var7 = this.K("gameplay");
      vm.D(var7.D(var1.n(vm.class), pj.class)::Q);
      d4.v(var7.D(var1.n(d4.class), m9.class)::Q);
      ds.M(var7.D(var1.n(ds.class), nn.class)::Q);
      d_.L(var7.D(var1.n(d_.class), pu.class)::Q);
      dr.B(var7.D(var1.n(dr.class), u3.class)::Q);
      d2.s(var7.D(var1.n(d2.class), u4.class)::Q);
      nj.b<ui> var8 = var7.D(var1.n(dc.class), ui.class);
      dc.Y(var8::Q, var8::U);
      wq.m(var7.D(var1.n(wq.class), uf.class)::Q);
      vs.A(var7.D(var1.n(vs.class), nz.class)::Q);
      this.R(var1, var7);
      nj.t var9 = this.K("combat");
      this.t(var1, var9);
      this.w(var1, this.K("render"));
      this.q(var1, this.K("automation"));
      this.n(var1, this.K("donut"));
      ClientLifecycleEvents.CLIENT_STOPPING.register((ClientStopping)var1x -> this.close());
      if (var2 != 0) {
         Module.Z = !Module.Z;
      }
   }

   private void R(pv var1, nj.t var2) {
      nj.b<uu> var3 = var2.D(var1.n(de.class), uu.class);
      de.u(var3::Q, var3::U);
      nj.b<p2> var4 = var2.D(var1.n(dt.class), p2.class);
      dt.J(var4::Q, var4::U);
      nj.b<nw> var5 = var2.D(var1.n(dy.class), nw.class);
      dy.l(var5::Q, var5::U);
      nj.b<mz> var6 = var2.D(var1.n(d7.class), mz.class);
      d7.k(var6::Q, var6::U);
      nj.b<fc> var7 = var2.D(var1.n(du.class), fc.class);
      du.Q(var7::Q, var7::U);
      nj.b<fp> var8 = var2.D(var1.n(dn.class), fp.class);
      dn.W(var8::Q, var8::U);
      nj.b<ut> var9 = var2.D(var1.n(d8.class), ut.class);
      d8.h(var9::Q, var9::U);
      nj.b<nd> var10 = var2.D(var1.n(d0.class), nd.class);
      d0.n(var10::Q, var10::U);
      nj.b<f0> var11 = var2.D(var1.n(dj.class), f0.class);
      dj.n(var11::Q, var11::U);
      nj.b<y> var12 = var2.D(var1.n(d9.class), y.class);
      d9.a(var12::Q, var12::U);
      nj.b<m> var13 = var2.D(var1.n(dk.class), m.class);
      dk.f(var13::Q, var13::U);
      nj.b<pq> var14 = var2.D(var1.n(dv.class), pq.class);
      dv.d(var14::Q, var14::U);
      nj.b<nt> var15 = var2.D(var1.n(dw.class), nt.class);
      dw.e(var15::Q, var15::U);
      nj.b<pr> var16 = var2.D(var1.n(w8.class), pr.class);
      w8.j(var16::Q, var16::U);
      nj.b<fj> var17 = var2.D(var1.n(wo.class), fj.class);
      wo.n(var17::Q, var17::U);
      nj.b<x> var18 = var2.D(var1.n(dh.class), x.class);
      dh.Y(var18::Q, var18::U);
      nj.b<fr> var19 = var2.D(var1.n(dg.class), fr.class);
      dg.j(var19::Q);
      nj.b<nq> var20 = var2.D(var1.n(d3.class), nq.class);
      d3.G(var20::Q);
      nj.b<ub> var21 = var2.D(var1.n(dm.class), ub.class);
      dm.h(var21::Q, var21::U);
   }

   private void t(pv var1, nj.t var2) {
      nj.b<ul> var3 = var2.D(var1.n(v6.class), ul.class);
      v6.G(var3::Q, var3::U);
      nj.b<nk> var4 = var2.D(var1.n(vl.class), nk.class);
      vl.d(var4::Q, var4::U);
      v0.K(var2.D(var1.n(v0.class), fb.class)::Q);
      nj.b<u8> var5 = var2.D(var1.n(v8.class), u8.class);
      v8.C(var5::Q, var5::U);
      v2.Z(var2.D(var1.n(v2.class), na.class)::Q);
      nj.b<n5> var6 = var2.D(var1.n(v4.class), n5.class);
      v4.W(var6::Q, var6::U);
      nj.b<u_> var7 = var2.D(var1.n(vt.class), u_.class);
      vt.k(var7::Q, var7::U);
      nj.b<ms> var8 = var2.D(var1.n(vr.class), ms.class);
      vr.C(var8::Q, var8::U);
      vx.q(var2.D(var1.n(vx.class), pg.class)::Q);
      nj.b<com.larpclient.loader.b> var9 = var2.D(var1.n(vv.class), com.larpclient.loader.b.class);
      vv.w(var9::Q, var9::U);
      nj.b<f6> var10 = var2.D(var1.n(vy.class), f6.class);
      vy.r(var10::Q, var10::U);
      nj.b<po> var11 = var2.D(var1.n(ve.class), po.class);
      ve.w(var11::Q, var11::U);
      vn.c(var2.D(var1.n(vn.class), n.class)::Q);
      nj.b<f9> var12 = var2.D(var1.n(v9.class), f9.class);
      v9.q(var12::Q, var12::U);
      nj.b<pm> var13 = var2.D(var1.n(vq.class), pm.class);
      vq.U(var13::Q, var13::U);
      v_.u(var2.D(var1.n(v_.class), pi.class)::Q);
      nj.b<d> var14 = var2.D(var1.n(vz.class), d.class);
      vz.m(var14::Q, var14::U);
      nj.b<px> var15 = var2.D(var1.n(vo.class), px.class);
      vo.U(var15::Q, var15::U);
      nj.b<fy> var16 = var2.D(var1.n(vk.class), fy.class);
      vk.M(var16::Q, var16::U);
      nj.b<c> var17 = var2.D(var1.n(vw.class), c.class);
      vw.o(var17::Q, var17::U);
      nj.b<n4> var18 = var2.D(var1.n(vj.class), n4.class);
      vj.g(var18::Q, var18::U);
      va.o(var2.D(var1.n(va.class), ns.class)::Q);
      vi.Q(var2.D(var1.n(vi.class), g.class)::Q);
      nj.b<uy> var19 = var2.D(var1.n(vb.class), uy.class);
      vb.d(var19::Q, var19::U);
      vu.E(var2.D(var1.n(vu.class), pe.class)::Q);
      nj.b<nv> var20 = var2.D(var1.n(v1.class), nv.class);
      v1.V(var20::Q, var20::U);
      nj.b<p1> var21 = var2.D(var1.n(vg.class), p1.class);
      vg.N(var21::Q, var21::U);
      v7.y(var2.D(var1.n(v7.class), ps.class)::Q);
      vh.v(var2.D(var1.n(vh.class), nu.class)::Q);
      nj.b<uc> var22 = var2.D(var1.n(vc.class), uc.class);
      vc.g(var22::Q, var22::U);
   }

   private void w(pv var1, nj.t var2) {
      nj.b<q> var3 = var2.D(var1.n(xi.class), q.class);
      xi.p(var3::Q, var3::U);
      nj.b<i> var4 = var2.D(var1.n(o0.class), i.class);
      o0.m(var4::Q, var4::U);
      nj.b<p7> var5 = var2.D(var1.n(so.class), p7.class);
      so.W(var5::Q, var5::U);
      oz.L(var2.D(var1.n(oz.class), n3.class)::Q);
      oo.g(var2.D(var1.n(oo.class), fe.class)::Q);
      ok.P(var2.D(var1.n(ok.class), pw.class)::Q);
      nj.b<ni> var6 = var2.D(var1.n(xe.class), ni.class);
      xe.S(var6::Q, var6::U);
      nj.b<fi> var7 = var2.D(var1.n(wx.class), fi.class);
      wx.k(var7::Q, var7::U);
      nj.b<o> var8 = var2.D(var1.n(sp.class), o.class);
      sp.v(var8::Q, var8::U);
      nj.b<k> var9 = var2.D(var1.n(w6.class), k.class);
      w6.G(var9::Q, var9::U);
      nj.b<p3> var10 = var2.D(var1.n(w3.class), p3.class);
      w3.o(var10::Q, var10::U);
      s_.R(var2.D(var1.n(s_.class), n1.class)::Q);
      nj.b<e> var11 = var2.D(var1.n(x1.class), e.class);
      x1.C(var11::Q, var11::U);
      nj.b<f2> var12 = var2.D(var1.n(sc.class), f2.class);
      sc.V(var12::Q, var12::U);
      nj.b<fg> var13 = var2.D(var1.n(s0.class), fg.class);
      s0.v(var13::Q, var13::U);
      xc.p(var2.D(var1.n(xc.class), ur.class)::Q);
      nj.b<mo> var14 = var2.D(var1.n(wr.class), mo.class);
      wr.c(var14::Q, var14::U);
      xg.d(var2.D(var1.n(xg.class), u7.class)::Q);
      ow.R(var2.D(var1.n(ow.class), fo.class)::Q);
      nj.b<fx> var15 = var2.D(var1.n(xr.class), fx.class);
      xr.o(var15::Q, var15::U);
      nj.b<ny> var16 = var2.D(var1.n(xx.class), ny.class);
      xx.E(var16::Q, var16::U);
      nj.b<fz> var17 = var2.D(var1.n(xf.class), fz.class);
      xf.F(var17::Q, var17::U);
      nj.b<nr> var18 = var2.D(var1.n(ob.class), nr.class);
      ob.H(var18::Q, var18::U);
      nj.b<np> var19 = var2.D(var1.n(op.class), np.class);
      op.W(var19::Q, var19::U);
      nj.b<ft> var20 = var2.D(var1.n(w7.class), ft.class);
      w7.b(var20::Q, var20::U);
      nj.b<f8> var21 = var2.D(var1.n(os.class), f8.class);
      os.H(var21::Q, var21::U);
      nj.b<ph> var22 = var2.D(var1.n(x8.class), ph.class);
      x8.S(var22::Q, var22::U);
      nj.b<l> var23 = var2.D(var1.n(x2.class), l.class);
      x2.X(var23::Q, var23::U);
      nj.b<ng> var24 = var2.D(var1.n(xa.class), ng.class);
      xa.Y(var24::Q, var24::U);
      nj.b<ff> var25 = var2.D(var1.n(ol.class), ff.class);
      ol.O(var25::Q, var25::U);
      nj.b<ua> var26 = var2.D(var1.n(xd.class), ua.class);
      xd.P(var26::Q, var26::U);
      nj.b<py> var27 = var2.D(var1.n(xo.class), py.class);
      xo.u(var27::Q, var27::U);
      xm.f(var2.D(var1.n(xm.class), fu.class)::Q);
      nj.b var28 = var2.m(var1.n(x3.class), uo.class, false);
      x3.S(var28::Q, var28::U);
      nj.b<fm> var29 = var2.D(var1.n(xn.class), fm.class);
      xn.b(var29::Q, var29::U);
      nj.b<uj> var30 = var2.D(var1.n(we.class), uj.class);
      we.j(var30::Q, var30::U);
      nj.b<p6> var31 = var2.D(var1.n(oi.class), p6.class);
      oi.L(var31::Q, var31::U);
      nj.b<nh> var32 = var2.D(var1.n(x6.class), nh.class);
      x6.S(var32::Q, var32::U);
      nj.b<v> var33 = var2.D(var1.n(o8.class), v.class);
      o8.I(var33::Q, var33::U);
      nj.b<f_> var34 = var2.D(var1.n(x7.class), f_.class);
      x7.U(var34::Q, var34::U);
      nj.b<uq> var35 = var2.D(var1.n(x5.class), uq.class);
      x5.B(var35::Q, var35::U);
      nj.b<uk> var36 = var2.D(var1.n(wf.class), uk.class);
      wf.z(var36::Q, var36::U);
      nj.b<p9> var37 = var2.D(var1.n(xp.class), p9.class);
      xp.a(var37::Q, var37::U);
      nj.b var38 = var2.m(var1.n(wm.class), u0.class, true);
      wm.U(var38::Q, var38::U);
      this.Z = var38;
      nj.b var39 = var2.m(var1.n(oq.class), f1.class, false);
      oq.e(var39::Q, var39::U);
      x9.m(var2.m(var1.n(x9.class), f4.class, false)::Q);
      nj.b var40 = var2.m(var1.n(wy.class), p8.class, false).Z(wy::P);
      wy.c(var40::Q, var40::U);
      ge.m(var2.D(var1.n(ge.class), r.class)::Q);
      nj.b<pl> var41 = var2.D(var1.n(s2.class), pl.class);
      s2.H(var41::Q, var41::U);
      nj.b<n_> var42 = var2.D(var1.n(da.class), n_.class);
      da.o(var42::Q, var42::U);
      nj.b<f> var43 = var2.D(var1.n(dp.class), f.class);
      dp.S(var43::Q, var43::U);
      nj.b<ug> var44 = var2.D(var1.n(v5.class), ug.class);
      v5.R(var44::Q, var44::U);
      nj.b<um> var45 = var2.D(var1.n(dd.class), um.class);
      dd.j(var45::Q, var45::U);
      nj.b<ud> var46 = var2.D(var1.n(d1.class), ud.class);
      d1.l(var46::Q, var46::U);
      nj.b<p5> var47 = var2.D(var1.n(db.class), p5.class);
      db.w(var47::Q, var47::U);
      nj.b<p> var48 = var2.q(var1.n(xu.class), p.class);
      xu.T(var48::Q, var48::U);
      nj.b<f7> var49 = var2.D(var1.n(wk.class), f7.class);
      wk.J(var49::Q, var49::U);
      nj.b<nb> var50 = var2.D(var1.n(d6.class), nb.class);
      d6.H(var50::Q, var50::U);
      nj.b<un> var51 = var2.D(var1.n(ws.class), un.class);
      ws.u(var51::Q, var51::U);
      nj.b<ne> var52 = var2.D(var1.n(wd.class), ne.class);
      wd.T(var52::Q, var52::U);
      nj.b<fs> var53 = var2.D(var1.n(w1.class), fs.class);
      w1.G(var53::Q, var53::U);
   }

   private void q(pv var1, nj.t var2) {
      nj.b<nl> var3 = var2.D(var1.n(wp.class), nl.class);
      wp.w(var3::Q, var3::U);
      nj.b<uw> var4 = var2.q(var1.n(sg.class), uw.class);
      sg.Q(var4::Q, var4::U);
      nj.b<ux> var5 = var2.q(var1.n(s7.class), ux.class);
      s7.n(var5::Q, var5::U);
      nj.b<pa> var6 = var2.q(var1.n(si.class), pa.class);
      si.s(var6::Q, var6::U);
      nj.b<n6> var7 = var2.q(var1.n(s4.class), n6.class);
      s4.m(var7::Q, var7::U);
      nj.b<m3> var8 = var2.D(var1.n(s6.class), m3.class);
      s6.L(var8::Q, var8::U);
      nj.b<f3> var9 = var2.D(var1.n(sf.class), f3.class);
      sf.g(var9::Q, var9::U);
      nj.b<u> var10 = var2.D(var1.n(su.class), u.class);
      su.I(var10::Q);
      nj.b<u1> var11 = var2.D(var1.n(s3.class), u1.class);
      s3.t(var11::Q, var11::U);
   }

   private void n(pv var1, nj.t var2) {
      nj.b<uz> var3 = var2.D(var1.n(wb.class), uz.class);
      wb.H(var3::Q, var3::U);
      nj.b<pn> var4 = var2.D(var1.n(v3.class), pn.class);
      v3.G(var4::Q, var4::U);
      nj.b<fl> var5 = var2.D(var1.n(di.class), fl.class);
      di.Q(var5::Q, var5::U);
      nj.b<com.larpclient.loader.t> var6 = var2.D(var1.n(dz.class), com.larpclient.loader.t.class);
      dz.U(var6::Q, var6::U);
      nj.b<pf> var7 = var2.D(var1.n(wz.class), pf.class);
      wz.e(var7::Q, var7::U);
      nj.b var8 = var2.D(var1.n(w9.class), n7.class).J(w9::H);
      w9.K(var8::Q, var8::U);
      nj.b<no> var9 = var2.q(var1.n(com.larpclient.module.x.w.class), no.class);
      com.larpclient.module.x.w.D(var9::Q, var9::U);
      nj.b<up> var10 = var2.q(var1.n(com.larpclient.module.x.g.class), up.class);
      com.larpclient.module.x.g.u(var10::Q, var10::U);
      nj.b<fk> var11 = var2.q(var1.n(com.larpclient.module.x.c.class), fk.class);
      com.larpclient.module.x.c.A(var11::Q, var11::U);
      nj.b<u9> var12 = var2.q(var1.n(com.larpclient.module.x.z.class), u9.class);
      com.larpclient.module.x.z.r(var12::Q, var12::U);
      nj.b<j> var13 = var2.q(var1.n(com.larpclient.module.x.d.class), j.class);
      com.larpclient.module.x.d.L(var13::Q, var13::U);
      nj.b<n9> var14 = var2.q(var1.n(com.larpclient.module.x.f.class), n9.class);
      com.larpclient.module.x.f.h(var14::Q, var14::U);
      nj.b<nc> var15 = var2.q(var1.n(com.larpclient.module.x.k.class), nc.class);
      com.larpclient.module.x.k.h(var15::Q, var15::U);
      nj.b<pz> var16 = var2.q(var1.n(com.larpclient.module.x.l.class), pz.class);
      com.larpclient.module.x.l.B(var16::Q, var16::U);
      nj.b<uv> var17 = var2.q(var1.n(com.larpclient.module.x.j.class), uv.class);
      com.larpclient.module.x.j.A(var17::Q, var17::U);
      nj.b<fn> var18 = var2.q(var1.n(com.larpclient.module.x.p.class), fn.class);
      com.larpclient.module.x.p.I(var18::Q, var18::U);
      nj.b<nf> var19 = var2.q(var1.n(com.larpclient.module.x.n.class), nf.class);
      com.larpclient.module.x.n.s(var19::Q, var19::U);
      nj.b<pd> var20 = var2.q(var1.n(com.larpclient.module.x.b.class), pd.class);
      com.larpclient.module.x.b.s(var20::Q, var20::U);
      nj.b<fa> var21 = var2.q(var1.n(com.larpclient.module.x.e.class), fa.class);
      com.larpclient.module.x.e.k(var21::Q, var21::U);
      nj.b<p4> var22 = var2.q(var1.n(com.larpclient.module.x.u.class), p4.class);
      com.larpclient.module.x.u.d(var22::Q, var22::U);
   }

   private <T extends AutoCloseable> nj.h<T> R(Module var1, String var2, Class<T> var3) {
      nj.h var4 = new nj.h(var1, var2, var3);
      this.K.add(var4);
      return var4;
   }

   private nj.t K(String var1) {
      nj.t var2 = new nj.t(var1);
      this.k.add(var2);
      return var2;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public void L(Minecraft var1) {
      int var2 = fw.x;
      nj var10000 = this;
      if (var2 == 0) {
         if (this.E != var1.level) {
            this.K.forEach(nj.h::P);
            this.E = var1.level;
         }

         var10000 = this;
      }

      Iterator var3 = var10000.K.iterator();

      while (true) {
         if (var3.hasNext()) {
            Object var7 = var3.next();
            if (var2 == 0) {
               nj.h var4 = (nj.h)var7;
               var4.g();
               if (var2 == 0) {
                  continue;
               }

               var3 = this.k.iterator();
            } else {
               nj.t var5 = (nj.t)var7;
               var5.T();
               if (var2 != 0) {
                  return;
               }
            }
         }

         for (nj.t var6 : this.k) {
            var6.T();
            if (var2 != 0) {
               return;
            }
         }

         return;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public String s(Module var1) {
      java.lang.Object var8 = null;
      int var10000 = fw.x;
      Iterator var3 = this.K.iterator();
      int var2 = var10000;

      while (true) {
         if (var3.hasNext()) {
            var8 = (nj.h)var3.next();
            if (var2 != 0) {
               break;
            }

            Object var4 = var8;
            if (var2 != 0) {
               return h(((nj.h)var4).B.W(), false);
            }

            if (((nj.h)var4).z == var1) {
               return h(((nj.h)var4).B.W(), false);
            }

            if (var2 == 0) {
               continue;
            }

            var3 = this.k.iterator();
         } else {
            var3 = this.k.iterator();
         }

         if (!var3.hasNext()) {
            return "";
         }

         var8 = var3.next();
         break;
      }

      while (true) {
         nj.t var7 = (nj.t)var8;
         Iterator var5 = var7.d.iterator();

         while (true) {
            if (var5.hasNext()) {
               nj.b var6 = (nj.b)var5.next();
               if (var2 != 0) {
                  break;
               }

               if (var6.Z == var1) {
                  return h(var7.I.W(), var6.D);
               }

               if (var2 == 0) {
                  continue;
               }
            }

            if (var2 != 0) {
               return "";
            }
            break;
         }

         if (!var3.hasNext()) {
            return "";
         }

         var8 = var3.next();
      }
   }

   private static String h(fw.s var0, boolean var1) {
      int var2 = fw.x;
      if (var2 == 0 && var1) {
         return "Unavailable";
      }

      return switch (var0) {
         case R -> "Loading";
         case n -> "Unavailable";
         case S -> "Ready";
         default -> "";
      };
   }

   @Override
   public void close() {
      try {
         this.K.forEach(nj.h::F);
         this.k.forEach(nj.t::K);
      } finally {
         this.t.shutdownNow();
      }
   }

   private static boolean t() {
      return com.larpclient.auth.a.u().allowed();
   }

   private static boolean s$Z(Module var0) {
      int var10000 = fw.x;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      if (var0.isRuntimeActive()) {
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2.level == null) {
               return false;
            }

            var3 = var2;
         }

         if (var3.player != null) {
            return true;
         }
      }

      return false;
   }

   private static boolean i(Module var0, boolean var1) {
      int var2 = fw.x;
      boolean var10000 = com.larpclient.module.n.Q(var0);
      if (var2 == 0) {
         if (!var10000) {
            return false;
         }

         var10000 = var1;
      }

      if (var2 == 0) {
         if (var10000) {
            var10000 = X();
            if (var2 != 0) {
               return var10000 && Minecraft.getInstance().level == null;
            }

            if (var10000) {
               return true;
            }
         }

         var10000 = var0.isOperational();
      }

      return var10000 && Minecraft.getInstance().level == null;
   }

   private static boolean X() {
      long var1 = H;
      int var0 = fw.x;
      long var10000 = var1;
      long var10001 = 0L;
      if (var0 == 0) {
         if (var1 == 0L) {
            return false;
         }

         var10000 = System.nanoTime() - var1;
         var10001 = TimeUnit.SECONDS.toNanos(1L);
      }

      long var4;
      int var3 = (var4 = var10000 - var10001) == 0L ? 0 : (var4 < 0L ? -1 : 1);
      return (boolean)(var0 != 0 ? (var3 != 0) : var3 < 0);
   }

   public boolean y() {
      int var1 = fw.x;
      boolean var10000 = X();
      if (var1 == 0) {
         var10000 = !var10000;
      }

      boolean var2 = var10000;
      H = System.nanoTime();
      if (var2) {
         gw.C("Hats", "Hats catalog showing; China Hat's delivered hats stay attached while it draws");
      }

      AutoCloseable var3 = this;
      if (var1 == 0) {
         if (this.Z == null) {
            return false;
         }

         var3 = this.Z.Q();
      }

      return var3 != null;
   }

   private boolean g() {
      int var10000 = fw.x;
      Minecraft var2 = Minecraft.getInstance();
      int var1 = var10000;
      Object var3 = var2;
      if (var1 == 0) {
         if (var2 == null) {
            return false;
         }

         var3 = var2;
      }

      if (var1 == 0) {
         if (!var3.isSameThread()) {
            return false;
         }

         var3 = this.E;
      }

      return var3 == var2.level;
   }

   private static boolean r() {
      int var10000 = fw.x;
      Minecraft var1 = Minecraft.getInstance();
      int var0 = var10000;
      Minecraft var2 = var1;
      if (var0 == 0) {
         if (var1 == null) {
            return false;
         }

         var2 = var1;
      }

      boolean var3 = var2.isSameThread();
      return var0 != 0 ? var3 : var3;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   static { /* Obfuscated string initialization removed. */ }

   private static String a(int var0, int var1) { return ""; }

   private final class b<T extends AutoCloseable> {
      private final nj.t a;
      private final Module Z;
      private final Class<T> G;
      private final boolean u;
      private final boolean r;
      private u2 R;
      private T F;
      private boolean D;
      private boolean Q;
      private boolean P;
      private Runnable o;
      private BooleanSupplier A = () -> false;
      private static  String[] b;
      private static  String[] c;

      b(nj.t var2, Module var3, Class<T> var4, boolean var5, boolean var6) {
         this.a = var2;
         this.Z = var3;
         this.G = var4;
         this.u = var5;
         this.r = var6;
      }

      boolean F() {
         int var1 = fw.x;
         boolean var10000 = this.P;
         if (var1 == 0) {
            if (!this.P) {
               var10000 = this.Z.isEnabled();
               if (var1 != 0) {
                  return var10000;
               }

               label32:
               if (!var10000) {
                  nj.b var2 = this;
                  if (var1 == 0) {
                     if (this.u) {
                        var10000 = nj.i(this.Z, this.r);
                        if (var1 != 0) {
                           return var10000;
                        }

                        if (var10000) {
                           break label32;
                        }
                     }

                     var2 = this;
                  }

                  var10000 = var2.A.getAsBoolean();
                  if (var1 != 0) {
                     return var10000;
                  }

                  if (!var10000) {
                     return false;
                  }
               }
            }

            var10000 = true;
         }

         return var10000;
      }

      nj.b<T> Z(BooleanSupplier var1) {
         this.A = Objects.requireNonNull(var1);
         return this;
      }

      nj.b<T> J(Runnable var1) {
         this.o = Objects.requireNonNull(var1);
         return this;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      T Q() {
         int var1;
         nj.b var6;
         label69: {
            var1 = fw.x;
            boolean var10000 = nj.r();
            if (var1 == 0) {
               if (!var10000) {
                  return null;
               }

               var6 = this;
               if (var1 != 0) {
                  break label69;
               }

               var10000 = this.F();
            }

            if (!var10000) {
               return null;
            }

            var6 = this;
         }

         if (var1 == 0) {
            if (var6.D) {
               return null;
            }

            var6 = this;
         }

         label71: {
            u2 var2 = var6.a.I.l();
            AutoCloseable var7 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  return null;
               }

               var6 = this;
               if (var1 != 0) {
                  break label71;
               }

               var7 = this.F;
            }

            if (var7 != null) {
               if (var1 != 0) {
                  return this.F;
               }

               if (this.R == var2) {
                  return this.F;
               }
            }

            this.m(false);

            try {
               this.F = Objects.requireNonNull(var2.create(this.G), "The bundle has no " + this.G.getSimpleName());
               this.R = var2;
               var6 = this;
            } catch (RuntimeException | LinkageError var5) {
               this.D = true;
               gw.F(this.Z.getName(), "Feature attach from bundle " + this.a + " failed. Toggle to retry", var5);
               return null;
            }
         }

         try {
            gw.C(var6.Z.getName(), "Feature ready from bundle " + this.a);
         } catch (RuntimeException | LinkageError var4) {
            this.D = true;
            gw.F(this.Z.getName(), "Feature attach from bundle " + this.a + " failed. Toggle to retry", var4);
            return null;
         }

         return this.F;
      }

      T U() {
         int var10000 = fw.x;
         Minecraft var2 = Minecraft.getInstance();
         int var1 = var10000;
         Minecraft var3 = var2;
         if (var1 == 0) {
            if (var2 == null) {
               return null;
            }

            var3 = var2;
         }

         if (var1 != 0) {
            return (T)var3;
         } else {
            return var3.isSameThread() ? this.F : null;
         }
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      void m(boolean var1) {
         int var2;
         AutoCloseable var3;
         label50: {
            var3 = this.F;
            var2 = fw.x;
            nj.b var10000 = this;
            if (var2 == 0) {
               this.F = null;
               this.R = null;
               if (!var1) {
                  break label50;
               }

               var10000 = this;
            }

            var10000.D = false;
         }

         label43: {
            AutoCloseable var9 = var3;
            if (var2 == 0) {
               if (var3 == null) {
                  return;
               }

               try {
                  var9 = var3;
               } catch (Exception var8) {
                  gw.F(this.Z.getName(), "Feature cleanup failed", var8);
                  break label43;
               }
            }

            try {
               var9.close();
            } catch (Exception var6) {
               gw.F(this.Z.getName(), "Feature cleanup failed", var6);
            }
         }

         nj.b var10 = this;
         if (var2 == 0) {
            gw.a(this.Z.getName(), "Delivered instance closed from bundle {}", this.a);
            if (this.o == null) {
               return;
            }

            try {
               var10 = this;
            } catch (RuntimeException var7) {
               gw.F(this.Z.getName(), "Feature release notice failed", var7);
               return;
            }
         }

         try {
            var10.o.run();
         } catch (RuntimeException var5) {
            gw.F(this.Z.getName(), "Feature release notice failed", var5);
         }
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private final class h<T extends AutoCloseable> {
      private final Module z;
      private final Class<T> H;
      private final fw<z> B;
      private z N;
      private T n;
      private boolean I;
      private boolean d;
      private static  String[] a;
      private static  String[] b;

      h(Module var2, String var3, Class<T> var4) {
         this.z = Objects.requireNonNull(var2);
         this.H = Objects.requireNonNull(var4);
         this.B = new fw<>(var3, nj.this.t, com.larpclient.auth.a::u, com.larpclient.auth.a::H, var2x -> {
            z var3x = new z(var2x, var4);
            gw.C(a(-26769, 21272), "Feature group " + var3 + " ready; kept loaded while signed in");
            return var3x;
         }, var1x -> gw.F(var2.getName(), "Feature " + var1x.stage() + " failed. Toggle to retry", var1x.cause()));
      }

      boolean p() {
         return nj.s$Z(this.z);
      }

      void g() {
      com.larpclient.loader.nj.h<T> var4 = null;
      com.larpclient.loader.nj.h<T> var5 = null;
         int var10000 = fw.x;
         boolean var2 = this.p();
         int var1 = var10000;
         boolean var3 = var2;
         if (var1 == 0) {
            if (!var2) {
               this.O(true);
            }

            var3 = var2;
         }

         label58: {
            label59: {
               label50: {
                  if (var1 == 0) {
                     if (!var3) {
                        break label50;
                     }

                     var4 = this;
                     if (var1 != 0) {
                        break label59;
                     }

                     var3 = this.d;
                  }

                  if (!var3) {
                     var4 = this;
                     if (var1 != 0) {
                        break label59;
                     }

                     if (this.B.W() == fw.s.S) {
                        this.B.W();
                     }
                  }
               }

               var5 = this;
               if (var1 != 0) {
                  break label58;
               }

               this.d = var2;
               this.B.p(nj.t());
               var4 = this;
            }

            if (var4.n == null) {
               return;
            }

            var5 = this;
         }

         if (var1 == 0) {
            if (var5.N == this.B.l()) {
               return;
            }

            var5 = this;
         }

         var5.O(false);
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      T U() {
         int var1 = fw.x;
         nj.h var10000 = this;
         if (var1 == 0) {
            if (!nj.this.g()) {
               return null;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (!var10000.p()) {
               return null;
            }

            var10000 = this;
         }

         if (var1 == 0) {
            if (var10000.I) {
               return null;
            }

            var10000 = this;
         }

         label67: {
            z var2 = var10000.B.l();
            AutoCloseable var6 = var2;
            if (var1 == 0) {
               if (var2 == null) {
                  return null;
               }

               var10000 = this;
               if (var1 != 0) {
                  break label67;
               }

               var6 = this.n;
            }

            if (var6 != null) {
               if (var1 != 0) {
                  return this.n;
               }

               if (this.N == var2) {
                  return this.n;
               }
            }

            this.O(false);

            try {
               this.n = Objects.requireNonNull(var2.e(this.H), "The group has no " + this.H.getSimpleName());
               this.N = var2;
               var10000 = this;
            } catch (Exception | LinkageError var5) {
               this.I = true;
               gw.F(this.z.getName(), "Feature attach failed. Toggle to retry", var5);
               return null;
            }
         }

         try {
            gw.C(var10000.z.getName(), "Feature ready");
         } catch (Exception | LinkageError var4) {
            this.I = true;
            gw.F(this.z.getName(), "Feature attach failed. Toggle to retry", var4);
            return null;
         }

         return this.n;
      }

      void P() {
         this.O(true);
         this.d = false;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Duplicated exception handlers to handle obfuscated exceptions
      private void O(boolean var1) {
         int var2;
         AutoCloseable var3;
         label34: {
            var3 = this.n;
            var2 = fw.x;
            nj.h var10000 = this;
            if (var2 == 0) {
               this.n = null;
               this.N = null;
               if (!var1) {
                  break label34;
               }

               var10000 = this;
            }

            var10000.I = false;
         }

         AutoCloseable var7 = var3;
         if (var2 != 0) {
            try {
               var7.close();
            } catch (Exception var5) {
               gw.F(this.z.getName(), "Feature cleanup failed", var5);
            }
         } else if (var3 != null) {
            label24:
            try {
               var7 = var3;
               break label24;
            } catch (Exception var6) {
               gw.F(this.z.getName(), "Feature cleanup failed", var6);
            }
         }
      }

      void F() {
         this.O(true);
         this.B.close();
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }

   private final class t {
      private final String b;
      private final fw<u2> I;
      private final List<nj.b<?>> d = new ArrayList<>();
      private static  String[] a;
      private static  String[] c;

      t(String var2) {
         this.b = var2;
         this.I = new fw<>(var2, nj.this.t, com.larpclient.auth.a::u, com.larpclient.auth.a::H, var1x -> {
            u2 var2x = var1x.z(u2.class);
            gw.C(a(20239, 25935), "Feature bundle " + var2 + " ready");
            return var2x;
         }, var1x -> gw.F("Loader", "Feature bundle " + var2 + " " + var1x.stage() + " failed. Toggle a module that uses it to retry", var1x.cause()));
      }

      <T extends AutoCloseable> nj.b<T> D(Module var1, Class<T> var2) {
         return this.s(var1, var2, false, false);
      }

      <T extends AutoCloseable> nj.b<T> q(Module var1, Class<T> var2) {
         nj.b var3 = this.s(var1, var2, false, false);
         var3.P = true;
         return var3;
      }

      <T extends AutoCloseable> nj.b<T> m(Module var1, Class<T> var2, boolean var3) {
         return this.s(var1, var2, true, var3);
      }

      private <T extends AutoCloseable> nj.b<T> s(Module var1, Class<T> var2, boolean var3, boolean var4) {
         nj.b var5 = nj.this.new b(this, Objects.requireNonNull(var1), var2, var3, var4);
         this.d.add(var5);
         return var5;
      }

      void T() {
         boolean var2 = false;
         int var1 = fw.x;
         Iterator var3 = this.d.iterator();

         boolean var9;
         label91: {
            while (true) {
               if (var3.hasNext()) {
                  nj.b var4 = (nj.b)var3.next();
                  if (var1 != 0) {
                     break;
                  }

                  boolean var5 = var4.F();
                  var9 = var5;
                  if (var1 == 0) {
                     if (!var5) {
                        var4.m(true);
                     }

                     var9 = var2;
                  }

                  boolean var10001;
                  label85: {
                     label97: {
                        var10001 = var5;
                        if (var1 == 0) {
                           if (!var5) {
                              break label97;
                           }

                           var10001 = var4.Q;
                        }

                        if (var1 != 0) {
                           break label85;
                        }

                        if (!var10001) {
                           var10001 = true;
                           break label85;
                        }
                     }

                     var10001 = false;
                  }

                  var2 = var9 | var10001;
                  var4.Q = var5;
                  if (var1 == 0) {
                     continue;
                  }
               }

               var9 = var2;
               if (var1 != 0) {
                  break label91;
               }

               if (var2) {
                  nj.t var10 = this;
                  if (var1 == 0) {
                     if (this.I.W() != fw.s.S) {
                        break;
                     }

                     var10 = this;
                  }

                  var10.I.W();
               }
               break;
            }

            var9 = nj.t();
         }

         if (!var9) {
            this.d.forEach(var0 -> var0.m(true));
         }

         this.I.p(nj.t());
         u2 var6 = this.I.l();

         for (nj.b var8 : this.d) {
            label99: {
               nj.b var11 = var8;
               if (var1 == 0) {
                  if (var8.R == null) {
                     break label99;
                  }

                  var11 = var8;
               }

               if (var1 == 0) {
                  if (var11.R == var6) {
                     break label99;
                  }

                  var11 = var8;
               }

               var11.m(false);
            }

            if (var1 != 0) {
               break;
            }
         }
      }

      void K() {
         this.d.forEach(var0 -> var0.m(true));
         this.I.close();
      }

      @Override
      public String toString() {
         return this.b;
      }

      // $VF: Irreducible bytecode was duplicated to produce valid code
      static { /* Obfuscated string initialization removed. */ }

      private static String a(int var0, int var1) { return ""; }
   }
}
