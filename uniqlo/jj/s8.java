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
public final class s8 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final AccountRegistrationActivity f19570a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f19572b;

    /* renamed from: c, reason: collision with root package name */
    public final s8 f19574c = this;

    /* renamed from: d, reason: collision with root package name */
    public y5 f19576d = new y5(this);

    /* renamed from: e, reason: collision with root package name */
    public j6 f19578e = new j6(this);

    /* renamed from: f, reason: collision with root package name */
    public u6 f19579f = new u6(this);

    /* renamed from: i, reason: collision with root package name */
    public f7 f19582i = new f7(this);

    /* renamed from: p, reason: collision with root package name */
    public q7 f19590p = new q7(this);

    /* renamed from: q, reason: collision with root package name */
    public b8 f19592q = new b8(this);

    /* renamed from: r, reason: collision with root package name */
    public m8 f19594r = new m8(this);

    /* renamed from: s, reason: collision with root package name */
    public q8 f19596s = new q8(this);

    /* renamed from: t, reason: collision with root package name */
    public r8 f19598t = new r8(this);
    public o5 u = new o5(this);

    /* renamed from: v, reason: collision with root package name */
    public p5 f19601v = new p5(this);

    /* renamed from: w, reason: collision with root package name */
    public q5 f19603w = new q5(this);

    /* renamed from: x, reason: collision with root package name */
    public r5 f19605x = new r5(this);

    /* renamed from: y, reason: collision with root package name */
    public s5 f19607y = new s5(this);

    /* renamed from: z, reason: collision with root package name */
    public t5 f19609z = new t5(this);
    public u5 A = new u5(this);
    public v5 B = new v5(this);
    public w5 C = new w5(this);
    public x5 D = new x5(this);
    public z5 E = new z5(this);
    public a6 F = new a6(this);
    public b6 G = new b6(this);
    public c6 H = new c6(this);
    public d6 I = new d6(this);
    public e6 J = new e6(this);
    public f6 K = new f6(this);
    public g6 L = new g6(this);
    public h6 M = new h6(this);
    public i6 N = new i6(this);
    public k6 O = new k6(this);
    public l6 P = new l6(this);
    public m6 Q = new m6(this);
    public n6 R = new n6(this);
    public o6 S = new o6(this);
    public p6 T = new p6(this);
    public q6 U = new q6(this);
    public r6 V = new r6(this);
    public s6 W = new s6(this);
    public t6 X = new t6(this);
    public v6 Y = new v6(this);
    public w6 Z = new w6(this);

    /* renamed from: a0, reason: collision with root package name */
    public x6 f19571a0 = new x6(this);

    /* renamed from: b0, reason: collision with root package name */
    public y6 f19573b0 = new y6(this);

    /* renamed from: c0, reason: collision with root package name */
    public z6 f19575c0 = new z6(this);

    /* renamed from: d0, reason: collision with root package name */
    public a7 f19577d0 = new a7(this);
    public b7 e0 = new b7(this);

    /* renamed from: f0, reason: collision with root package name */
    public c7 f19580f0 = new c7(this);
    public d7 g0 = new d7(this);

    /* renamed from: h0, reason: collision with root package name */
    public e7 f19581h0 = new e7(this);

    /* renamed from: i0, reason: collision with root package name */
    public g7 f19583i0 = new g7(this);

    /* renamed from: j0, reason: collision with root package name */
    public h7 f19584j0 = new h7(this);

    /* renamed from: k0, reason: collision with root package name */
    public i7 f19585k0 = new i7(this);

    /* renamed from: l0, reason: collision with root package name */
    public j7 f19586l0 = new j7(this);

    /* renamed from: m0, reason: collision with root package name */
    public k7 f19587m0 = new k7(this);

    /* renamed from: n0, reason: collision with root package name */
    public l7 f19588n0 = new l7(this);

    /* renamed from: o0, reason: collision with root package name */
    public m7 f19589o0 = new m7(this);

    /* renamed from: p0, reason: collision with root package name */
    public n7 f19591p0 = new n7(this);

    /* renamed from: q0, reason: collision with root package name */
    public o7 f19593q0 = new o7(this);

    /* renamed from: r0, reason: collision with root package name */
    public p7 f19595r0 = new p7(this);

    /* renamed from: s0, reason: collision with root package name */
    public r7 f19597s0 = new r7(this);

    /* renamed from: t0, reason: collision with root package name */
    public s7 f19599t0 = new s7(this);

    /* renamed from: u0, reason: collision with root package name */
    public t7 f19600u0 = new t7(this);

    /* renamed from: v0, reason: collision with root package name */
    public u7 f19602v0 = new u7(this);

    /* renamed from: w0, reason: collision with root package name */
    public v7 f19604w0 = new v7(this);

    /* renamed from: x0, reason: collision with root package name */
    public w7 f19606x0 = new w7(this);

    /* renamed from: y0, reason: collision with root package name */
    public x7 f19608y0 = new x7(this);

    /* renamed from: z0, reason: collision with root package name */
    public y7 f19610z0 = new y7(this);
    public z7 A0 = new z7(this);
    public a8 B0 = new a8(this);
    public c8 C0 = new c8(this);
    public d8 D0 = new d8(this);
    public e8 E0 = new e8(this);
    public f8 F0 = new f8(this);
    public g8 G0 = new g8(this);
    public h8 H0 = new h8(this);
    public i8 I0 = new i8(this);
    public j8 J0 = new j8(this);
    public k8 K0 = new k8(this);
    public l8 L0 = new l8(this);
    public n8 M0 = new n8(this);
    public o8 N0 = new o8(this);
    public p8 O0 = new p8(this);

    public s8(t9 t9Var, AccountRegistrationActivity accountRegistrationActivity) {
        this.f19572b = t9Var;
        this.f19570a = accountRegistrationActivity;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        AccountRegistrationActivity accountRegistrationActivity = (AccountRegistrationActivity) obj;
        u.a a10 = xd.u.a(108);
        t9 t9Var = this.f19572b;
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
        a10.b(dp.m.class, this.f19576d);
        a10.b(fo.g2.class, this.f19578e);
        a10.b(ko.e.class, this.f19579f);
        a10.b(ho.b.class, this.f19582i);
        a10.b(ho.a.class, this.f19590p);
        a10.b(go.a.class, this.f19592q);
        a10.b(fo.o1.class, this.f19594r);
        a10.b(bp.m.class, this.f19596s);
        a10.b(fo.t0.class, this.f19598t);
        a10.b(ho.h.class, this.u);
        a10.b(to.a.class, this.f19601v);
        a10.b(kn.a.class, this.f19603w);
        a10.b(fo.k2.class, this.f19605x);
        a10.b(ho.f.class, this.f19607y);
        a10.b(co.a.class, this.f19609z);
        a10.b(pn.a.class, this.A);
        a10.b(go.b.class, this.B);
        a10.b(ko.p0.class, this.C);
        a10.b(ho.e.class, this.D);
        a10.b(yo.h.class, this.E);
        a10.b(ho.c.class, this.F);
        a10.b(fo.x2.class, this.G);
        a10.b(ho.d.class, this.H);
        a10.b(tn.a.class, this.I);
        a10.b(fo.i3.class, this.J);
        a10.b(bp.b.class, this.K);
        a10.b(bp.g.class, this.L);
        a10.b(cp.o.class, this.M);
        a10.b(cp.a.class, this.N);
        a10.b(ho.g.class, this.O);
        a10.b(ap.g.class, this.P);
        a10.b(fo.v2.class, this.Q);
        a10.b(xn.g.class, this.R);
        a10.b(vo.b.class, this.S);
        a10.b(vo.a.class, this.T);
        a10.b(in.a.class, this.U);
        a10.b(ln.c.class, this.V);
        a10.b(ln.b.class, this.W);
        a10.b(ln.j.class, this.X);
        a10.b(sn.l.class, this.Y);
        a10.b(in.v.class, this.Z);
        a10.b(ln.a.class, this.f19571a0);
        a10.b(p003do.a.class, this.f19573b0);
        a10.b(ao.m.class, this.f19575c0);
        a10.b(ko.f0.class, this.f19577d0);
        a10.b(ko.d0.class, this.e0);
        a10.b(ko.o0.class, this.f19580f0);
        a10.b(lo.b.class, this.g0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.f19581h0);
        a10.b(xo.c.class, this.f19583i0);
        a10.b(qn.a.class, this.f19584j0);
        a10.b(go.d.class, this.f19585k0);
        a10.b(fo.p.class, this.f19586l0);
        a10.b(ko.j.class, this.f19587m0);
        a10.b(ko.w.class, this.f19588n0);
        a10.b(jn.e.class, this.f19589o0);
        a10.b(co.d.class, this.f19591p0);
        a10.b(co.n.class, this.f19593q0);
        a10.b(co.b.class, this.f19595r0);
        a10.b(co.c.class, this.f19597s0);
        a10.b(jn.a.class, this.f19599t0);
        a10.b(jn.h.class, this.f19600u0);
        a10.b(nn.f.class, this.f19602v0);
        a10.b(nn.a.class, this.f19604w0);
        a10.b(in.l.class, this.f19606x0);
        a10.b(on.a.class, this.f19608y0);
        a10.b(xn.c.class, this.f19610z0);
        a10.b(xn.b.class, this.A0);
        a10.b(on.d.class, this.B0);
        a10.b(vn.b.class, this.C0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.productsearch.a.class, this.D0);
        a10.b(po.p.class, this.E0);
        a10.b(po.u.class, this.F0);
        a10.b(qo.h1.class, this.G0);
        a10.b(hn.e.class, this.H0);
        a10.b(ro.a.class, this.I0);
        a10.b(qo.a.class, this.J0);
        a10.b(hn.a.class, this.K0);
        a10.b(sn.j.class, this.L0);
        a10.b(qj.a.class, this.M0);
        a10.b(so.b.class, this.N0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.cart.a.class, this.O0);
        accountRegistrationActivity.f10955a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
        accountRegistrationActivity.f10956b = t9Var.H.get();
    }
}
