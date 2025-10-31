package jj;

import com.fastretailing.uqpay.screens.cardlist.CardListActivity;
import com.fastretailing.uqpay.screens.paycard.PaymentCardFragment;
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
public final class dv implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final HomeActivity f18400a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f18402b;

    /* renamed from: c, reason: collision with root package name */
    public final dv f18404c = this;

    /* renamed from: d, reason: collision with root package name */
    public rs f18406d = new rs(this);

    /* renamed from: e, reason: collision with root package name */
    public ct f18408e = new ct(this);

    /* renamed from: f, reason: collision with root package name */
    public ot f18409f = new ot(this);

    /* renamed from: i, reason: collision with root package name */
    public zt f18412i = new zt(this);

    /* renamed from: p, reason: collision with root package name */
    public ku f18420p = new ku(this);

    /* renamed from: q, reason: collision with root package name */
    public vu f18422q = new vu(this);

    /* renamed from: r, reason: collision with root package name */
    public av f18424r = new av(this);

    /* renamed from: s, reason: collision with root package name */
    public bv f18426s = new bv(this);

    /* renamed from: t, reason: collision with root package name */
    public cv f18428t = new cv(this);
    public hs u = new hs(this);

    /* renamed from: v, reason: collision with root package name */
    public is f18431v = new is(this);

    /* renamed from: w, reason: collision with root package name */
    public js f18433w = new js(this);

    /* renamed from: x, reason: collision with root package name */
    public ks f18435x = new ks(this);

    /* renamed from: y, reason: collision with root package name */
    public ls f18437y = new ls(this);

    /* renamed from: z, reason: collision with root package name */
    public ms f18439z = new ms(this);
    public ns A = new ns(this);
    public os B = new os(this);
    public ps C = new ps(this);
    public qs D = new qs(this);
    public ss E = new ss(this);
    public ts F = new ts(this);
    public us G = new us(this);
    public vs H = new vs(this);
    public ws I = new ws(this);
    public xs J = new xs(this);
    public ys K = new ys(this);
    public zs L = new zs(this);
    public at M = new at(this);
    public bt N = new bt(this);
    public dt O = new dt(this);
    public et P = new et(this);
    public ft Q = new ft(this);
    public gt R = new gt(this);
    public ht S = new ht(this);
    public jt T = new jt(this);
    public kt U = new kt(this);
    public lt V = new lt(this);
    public mt W = new mt(this);
    public nt X = new nt(this);
    public pt Y = new pt(this);
    public qt Z = new qt(this);

    /* renamed from: a0, reason: collision with root package name */
    public rt f18401a0 = new rt(this);

    /* renamed from: b0, reason: collision with root package name */
    public st f18403b0 = new st(this);

    /* renamed from: c0, reason: collision with root package name */
    public tt f18405c0 = new tt(this);

    /* renamed from: d0, reason: collision with root package name */
    public ut f18407d0 = new ut(this);
    public vt e0 = new vt(this);

    /* renamed from: f0, reason: collision with root package name */
    public wt f18410f0 = new wt(this);
    public xt g0 = new xt(this);

    /* renamed from: h0, reason: collision with root package name */
    public yt f18411h0 = new yt(this);

    /* renamed from: i0, reason: collision with root package name */
    public au f18413i0 = new au(this);

    /* renamed from: j0, reason: collision with root package name */
    public bu f18414j0 = new bu(this);

    /* renamed from: k0, reason: collision with root package name */
    public cu f18415k0 = new cu(this);

    /* renamed from: l0, reason: collision with root package name */
    public du f18416l0 = new du(this);

    /* renamed from: m0, reason: collision with root package name */
    public eu f18417m0 = new eu(this);

    /* renamed from: n0, reason: collision with root package name */
    public fu f18418n0 = new fu(this);

    /* renamed from: o0, reason: collision with root package name */
    public gu f18419o0 = new gu(this);

    /* renamed from: p0, reason: collision with root package name */
    public hu f18421p0 = new hu(this);

    /* renamed from: q0, reason: collision with root package name */
    public iu f18423q0 = new iu(this);

    /* renamed from: r0, reason: collision with root package name */
    public ju f18425r0 = new ju(this);

    /* renamed from: s0, reason: collision with root package name */
    public lu f18427s0 = new lu(this);

    /* renamed from: t0, reason: collision with root package name */
    public mu f18429t0 = new mu(this);

    /* renamed from: u0, reason: collision with root package name */
    public nu f18430u0 = new nu(this);

    /* renamed from: v0, reason: collision with root package name */
    public ou f18432v0 = new ou(this);

    /* renamed from: w0, reason: collision with root package name */
    public pu f18434w0 = new pu(this);

    /* renamed from: x0, reason: collision with root package name */
    public qu f18436x0 = new qu(this);

    /* renamed from: y0, reason: collision with root package name */
    public ru f18438y0 = new ru(this);

    /* renamed from: z0, reason: collision with root package name */
    public su f18440z0 = new su(this);
    public tu A0 = new tu(this);
    public uu B0 = new uu(this);
    public wu C0 = new wu(this);
    public xu D0 = new xu(this);
    public yu E0 = new yu(this);
    public zu F0 = new zu(this);

    public dv(t9 t9Var, HomeActivity homeActivity) {
        this.f18402b = t9Var;
        this.f18400a = homeActivity;
    }

    public final fn.a a() {
        HomeActivity homeActivity = this.f18400a;
        t9 t9Var = this.f18402b;
        return new fn.a(homeActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        HomeActivity homeActivity = (HomeActivity) obj;
        u.a a10 = xd.u.a(99);
        t9 t9Var = this.f18402b;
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
        a10.b(sn.j.class, this.f18406d);
        a10.b(ko.e.class, this.f18408e);
        a10.b(ho.b.class, this.f18409f);
        a10.b(ho.a.class, this.f18412i);
        a10.b(go.a.class, this.f18420p);
        a10.b(fo.o1.class, this.f18422q);
        a10.b(fo.g2.class, this.f18424r);
        a10.b(bp.m.class, this.f18426s);
        a10.b(fo.t0.class, this.f18428t);
        a10.b(ho.h.class, this.u);
        a10.b(sn.l.class, this.f18431v);
        a10.b(ko.w.class, this.f18433w);
        a10.b(ko.j.class, this.f18435x);
        a10.b(ap.g.class, this.f18437y);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.productsearch.a.class, this.f18439z);
        a10.b(qo.h1.class, this.A);
        a10.b(qo.a.class, this.B);
        a10.b(jn.e.class, this.C);
        a10.b(on.a.class, this.D);
        a10.b(on.d.class, this.E);
        a10.b(qn.a.class, this.F);
        a10.b(vn.b.class, this.G);
        a10.b(so.b.class, this.H);
        a10.b(nn.f.class, this.I);
        a10.b(nn.a.class, this.J);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.cart.a.class, this.K);
        a10.b(jn.a.class, this.L);
        a10.b(jn.h.class, this.M);
        a10.b(dp.m.class, this.N);
        a10.b(bo.a.class, this.O);
        a10.b(hn.e.class, this.P);
        a10.b(in.a.class, this.Q);
        a10.b(in.v.class, this.R);
        a10.b(in.f.class, this.S);
        a10.b(hn.a.class, this.T);
        a10.b(qj.a.class, this.U);
        a10.b(ro.a.class, this.V);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.W);
        a10.b(xn.c.class, this.X);
        a10.b(xn.b.class, this.Y);
        a10.b(ao.m.class, this.Z);
        a10.b(kn.a.class, this.f18401a0);
        a10.b(go.d.class, this.f18403b0);
        a10.b(go.b.class, this.f18405c0);
        a10.b(fo.p.class, this.f18407d0);
        a10.b(ko.p0.class, this.e0);
        a10.b(ko.f0.class, this.f18410f0);
        a10.b(ko.d0.class, this.g0);
        a10.b(ko.o0.class, this.f18411h0);
        a10.b(vo.a.class, this.f18413i0);
        a10.b(po.p.class, this.f18414j0);
        a10.b(ln.c.class, this.f18415k0);
        a10.b(ln.b.class, this.f18416l0);
        a10.b(ln.j.class, this.f18417m0);
        a10.b(xo.c.class, this.f18418n0);
        a10.b(PaymentCardFragment.class, this.f18419o0);
        a10.b(s9.c0.class, this.f18421p0);
        a10.b(s9.d0.class, this.f18423q0);
        a10.b(s9.e0.class, this.f18425r0);
        a10.b(s9.f0.class, this.f18427s0);
        a10.b(co.d.class, this.f18429t0);
        a10.b(co.n.class, this.f18430u0);
        a10.b(co.b.class, this.f18432v0);
        a10.b(co.c.class, this.f18434w0);
        a10.b(co.a.class, this.f18436x0);
        a10.b(xn.g.class, this.f18438y0);
        a10.b(po.u.class, this.f18440z0);
        a10.b(p003do.a.class, this.A0);
        a10.b(in.l.class, this.B0);
        a10.b(ho.g.class, this.C0);
        a10.b(lo.b.class, this.D0);
        a10.b(vo.b.class, this.E0);
        a10.b(ln.a.class, this.F0);
        homeActivity.f10901a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
        homeActivity.f10902b = t9.d(t9Var);
        homeActivity.f10903c = a();
        homeActivity.f10904d = t9Var.I.get();
        homeActivity.f10905e = t9Var.R.get();
        homeActivity.f10906f = t9Var.S.get();
        homeActivity.f10907i = t9Var.H.get();
        homeActivity.f10908p = t9Var.J.get();
        homeActivity.f10909q = t9Var.O0.get();
        homeActivity.f10910r = t9Var.f19791p5.get();
        homeActivity.f10911s = t9Var.D.get();
        homeActivity.f10912t = t9Var.N0.get();
        homeActivity.u = t9Var.q();
        homeActivity.f10913v = t9Var.P0.get();
    }
}
