package jj;

import com.fastretailing.uqpay.screens.cardlist.CardListActivity;
import com.fastretailing.uqpay.screens.registration.bankaccount.BankRegistrationActivity;
import com.fastretailing.uqpay.screens.registration.bankaccount.DPayRegistrationActivity;
import com.fastretailing.uqpay.screens.registration.creditcard.CardRegistrationActivity;
import com.fastretailing.uqpay.service.NotificationRegistrationService;
import com.uniqlo.ja.catalogue.notification.FcmService;
import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;
import com.uniqlo.ja.catalogue.view.mobile.cart.CartActivity;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.ja.catalogue.view.mobile.forceupdate.ForceUpdateActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import com.uniqlo.ja.catalogue.view.mobile.maintenance.MaintenanceModeActivity;
import com.uniqlo.ja.catalogue.view.mobile.nativelogin.NativeLoginActivity;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;
import com.uniqlo.ja.catalogue.view.mobile.product.styling.StylingDetailActivity;
import com.uniqlo.ja.catalogue.view.mobile.productsearch.ProductSearchActivity;
import com.uniqlo.ja.catalogue.view.mobile.reviewlist.ReviewListActivity;
import com.uniqlo.ja.catalogue.view.mobile.startup.StartupActivity;
import com.uniqlo.ja.catalogue.view.mobile.startupconsent.StartupConsentActivity;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.ja.catalogue.view.mobile.web.WebViewActivity;
import dagger.android.DispatchingAndroidInjector;
import xd.u;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class d60 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final NewWebLoginActivity f18306a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f18308b;

    /* renamed from: c, reason: collision with root package name */
    public final d60 f18310c = this;

    /* renamed from: d, reason: collision with root package name */
    public i30 f18312d = new i30(this);

    /* renamed from: e, reason: collision with root package name */
    public t30 f18314e = new t30(this);

    /* renamed from: f, reason: collision with root package name */
    public e40 f18315f = new e40(this);

    /* renamed from: i, reason: collision with root package name */
    public p40 f18318i = new p40(this);

    /* renamed from: p, reason: collision with root package name */
    public a50 f18326p = new a50(this);

    /* renamed from: q, reason: collision with root package name */
    public l50 f18328q = new l50(this);

    /* renamed from: r, reason: collision with root package name */
    public w50 f18330r = new w50(this);

    /* renamed from: s, reason: collision with root package name */
    public b60 f18332s = new b60(this);

    /* renamed from: t, reason: collision with root package name */
    public c60 f18334t = new c60(this);
    public y20 u = new y20(this);

    /* renamed from: v, reason: collision with root package name */
    public z20 f18337v = new z20(this);

    /* renamed from: w, reason: collision with root package name */
    public a30 f18339w = new a30(this);

    /* renamed from: x, reason: collision with root package name */
    public b30 f18341x = new b30(this);

    /* renamed from: y, reason: collision with root package name */
    public c30 f18343y = new c30(this);

    /* renamed from: z, reason: collision with root package name */
    public d30 f18345z = new d30(this);
    public e30 A = new e30(this);
    public f30 B = new f30(this);
    public g30 C = new g30(this);
    public h30 D = new h30(this);
    public j30 E = new j30(this);
    public k30 F = new k30(this);
    public l30 G = new l30(this);
    public m30 H = new m30(this);
    public n30 I = new n30(this);
    public o30 J = new o30(this);
    public p30 K = new p30(this);
    public q30 L = new q30(this);
    public r30 M = new r30(this);
    public s30 N = new s30(this);
    public u30 O = new u30(this);
    public v30 P = new v30(this);
    public w30 Q = new w30(this);
    public x30 R = new x30(this);
    public y30 S = new y30(this);
    public z30 T = new z30(this);
    public a40 U = new a40(this);
    public b40 V = new b40(this);
    public c40 W = new c40(this);
    public d40 X = new d40(this);
    public f40 Y = new f40(this);
    public g40 Z = new g40(this);

    /* renamed from: a0, reason: collision with root package name */
    public h40 f18307a0 = new h40(this);

    /* renamed from: b0, reason: collision with root package name */
    public i40 f18309b0 = new i40(this);

    /* renamed from: c0, reason: collision with root package name */
    public j40 f18311c0 = new j40(this);

    /* renamed from: d0, reason: collision with root package name */
    public k40 f18313d0 = new k40(this);
    public l40 e0 = new l40(this);

    /* renamed from: f0, reason: collision with root package name */
    public m40 f18316f0 = new m40(this);
    public n40 g0 = new n40(this);

    /* renamed from: h0, reason: collision with root package name */
    public o40 f18317h0 = new o40(this);

    /* renamed from: i0, reason: collision with root package name */
    public q40 f18319i0 = new q40(this);

    /* renamed from: j0, reason: collision with root package name */
    public r40 f18320j0 = new r40(this);

    /* renamed from: k0, reason: collision with root package name */
    public s40 f18321k0 = new s40(this);

    /* renamed from: l0, reason: collision with root package name */
    public t40 f18322l0 = new t40(this);

    /* renamed from: m0, reason: collision with root package name */
    public u40 f18323m0 = new u40(this);

    /* renamed from: n0, reason: collision with root package name */
    public v40 f18324n0 = new v40(this);

    /* renamed from: o0, reason: collision with root package name */
    public w40 f18325o0 = new w40(this);

    /* renamed from: p0, reason: collision with root package name */
    public x40 f18327p0 = new x40(this);

    /* renamed from: q0, reason: collision with root package name */
    public y40 f18329q0 = new y40(this);

    /* renamed from: r0, reason: collision with root package name */
    public z40 f18331r0 = new z40(this);

    /* renamed from: s0, reason: collision with root package name */
    public b50 f18333s0 = new b50(this);

    /* renamed from: t0, reason: collision with root package name */
    public c50 f18335t0 = new c50(this);

    /* renamed from: u0, reason: collision with root package name */
    public d50 f18336u0 = new d50(this);

    /* renamed from: v0, reason: collision with root package name */
    public e50 f18338v0 = new e50(this);

    /* renamed from: w0, reason: collision with root package name */
    public f50 f18340w0 = new f50(this);

    /* renamed from: x0, reason: collision with root package name */
    public g50 f18342x0 = new g50(this);

    /* renamed from: y0, reason: collision with root package name */
    public h50 f18344y0 = new h50(this);

    /* renamed from: z0, reason: collision with root package name */
    public i50 f18346z0 = new i50(this);
    public j50 A0 = new j50(this);
    public k50 B0 = new k50(this);
    public m50 C0 = new m50(this);
    public n50 D0 = new n50(this);
    public o50 E0 = new o50(this);
    public p50 F0 = new p50(this);
    public q50 G0 = new q50(this);
    public r50 H0 = new r50(this);
    public s50 I0 = new s50(this);
    public t50 J0 = new t50(this);
    public u50 K0 = new u50(this);
    public v50 L0 = new v50(this);
    public x50 M0 = new x50(this);
    public y50 N0 = new y50(this);
    public z50 O0 = new z50(this);
    public a60 P0 = new a60(this);

    public d60(t9 t9Var, NewWebLoginActivity newWebLoginActivity) {
        this.f18308b = t9Var;
        this.f18306a = newWebLoginActivity;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        u.a a10 = xd.u.a(109);
        t9 t9Var = this.f18308b;
        a10.b(HomeActivity.class, t9Var.f19700c);
        a10.b(StoreActivity.class, t9Var.f19707d);
        a10.b(CartActivity.class, t9Var.f19713e);
        a10.b(NewWebLoginActivity.class, t9Var.f19719f);
        a10.b(AccountRegistrationActivity.class, t9Var.f19726g);
        a10.b(NativeLoginActivity.class, t9Var.h);
        a10.b(DeepLinkActivity.class, t9Var.f19737i);
        a10.b(OnboardingActivity.class, t9Var.f19744j);
        a10.b(ForceUpdateActivity.class, t9Var.f19751k);
        a10.b(WithdrawnActivity.class, t9Var.f19758l);
        a10.b(MaintenanceModeActivity.class, t9Var.f19765m);
        a10.b(StartupConsentActivity.class, t9Var.f19771n);
        a10.b(WebViewActivity.class, t9Var.f19778o);
        a10.b(StylingDetailActivity.class, t9Var.f19785p);
        a10.b(PersonalizedStoreActivity.class, t9Var.f19792q);
        a10.b(ProductSearchActivity.class, t9Var.f19799r);
        a10.b(StartupActivity.class, t9Var.f19805s);
        a10.b(NewOnboardingActivity.class, t9Var.f19812t);
        a10.b(ReviewListActivity.class, t9Var.u);
        a10.b(FcmService.class, t9Var.f19824v);
        a10.b(BankRegistrationActivity.class, t9Var.f19829w);
        a10.b(CardListActivity.class, t9Var.f19835x);
        a10.b(CardRegistrationActivity.class, t9Var.f19841y);
        a10.b(com.fastretailing.uqpay.screens.onboarding.OnboardingActivity.class, t9Var.f19847z);
        a10.b(DPayRegistrationActivity.class, t9Var.A);
        a10.b(NotificationRegistrationService.class, t9Var.B);
        a10.b(dp.m.class, this.f18312d);
        a10.b(bo.a.class, this.f18314e);
        a10.b(fo.g2.class, this.f18315f);
        a10.b(ko.e.class, this.f18318i);
        a10.b(ho.b.class, this.f18326p);
        a10.b(ho.a.class, this.f18328q);
        a10.b(go.a.class, this.f18330r);
        a10.b(fo.o1.class, this.f18332s);
        a10.b(bp.m.class, this.f18334t);
        a10.b(fo.t0.class, this.u);
        a10.b(ho.h.class, this.f18337v);
        a10.b(to.a.class, this.f18339w);
        a10.b(kn.a.class, this.f18341x);
        a10.b(fo.k2.class, this.f18343y);
        a10.b(ho.f.class, this.f18345z);
        a10.b(co.a.class, this.A);
        a10.b(pn.a.class, this.B);
        a10.b(go.b.class, this.C);
        a10.b(ko.p0.class, this.D);
        a10.b(ho.e.class, this.E);
        a10.b(yo.h.class, this.F);
        a10.b(ho.c.class, this.G);
        a10.b(fo.x2.class, this.H);
        a10.b(ho.d.class, this.I);
        a10.b(tn.a.class, this.J);
        a10.b(fo.i3.class, this.K);
        a10.b(bp.b.class, this.L);
        a10.b(bp.g.class, this.M);
        a10.b(cp.o.class, this.N);
        a10.b(cp.a.class, this.O);
        a10.b(ho.g.class, this.P);
        a10.b(ap.g.class, this.Q);
        a10.b(fo.v2.class, this.R);
        a10.b(xn.g.class, this.S);
        a10.b(vo.b.class, this.T);
        a10.b(vo.a.class, this.U);
        a10.b(in.a.class, this.V);
        a10.b(ln.c.class, this.W);
        a10.b(ln.b.class, this.X);
        a10.b(ln.j.class, this.Y);
        a10.b(sn.l.class, this.Z);
        a10.b(in.v.class, this.f18307a0);
        a10.b(ln.a.class, this.f18309b0);
        a10.b(p003do.a.class, this.f18311c0);
        a10.b(ao.m.class, this.f18313d0);
        a10.b(ko.f0.class, this.e0);
        a10.b(ko.d0.class, this.f18316f0);
        a10.b(ko.o0.class, this.g0);
        a10.b(lo.b.class, this.f18317h0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.f18319i0);
        a10.b(xo.c.class, this.f18320j0);
        a10.b(qn.a.class, this.f18321k0);
        a10.b(go.d.class, this.f18322l0);
        a10.b(fo.p.class, this.f18323m0);
        a10.b(ko.j.class, this.f18324n0);
        a10.b(ko.w.class, this.f18325o0);
        a10.b(jn.e.class, this.f18327p0);
        a10.b(co.d.class, this.f18329q0);
        a10.b(co.n.class, this.f18331r0);
        a10.b(co.b.class, this.f18333s0);
        a10.b(co.c.class, this.f18335t0);
        a10.b(jn.a.class, this.f18336u0);
        a10.b(jn.h.class, this.f18338v0);
        a10.b(nn.f.class, this.f18340w0);
        a10.b(nn.a.class, this.f18342x0);
        a10.b(in.l.class, this.f18344y0);
        a10.b(on.a.class, this.f18346z0);
        a10.b(xn.c.class, this.A0);
        a10.b(xn.b.class, this.B0);
        a10.b(on.d.class, this.C0);
        a10.b(vn.b.class, this.D0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.productsearch.a.class, this.E0);
        a10.b(po.p.class, this.F0);
        a10.b(po.u.class, this.G0);
        a10.b(qo.h1.class, this.H0);
        a10.b(hn.e.class, this.I0);
        a10.b(ro.a.class, this.J0);
        a10.b(qo.a.class, this.K0);
        a10.b(hn.a.class, this.L0);
        a10.b(sn.j.class, this.M0);
        a10.b(qj.a.class, this.N0);
        a10.b(so.b.class, this.O0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.cart.a.class, this.P0);
        ((NewWebLoginActivity) obj).f10959a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
    }
}
