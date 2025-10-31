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
public final class mm implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final DeepLinkActivity f19099a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f19101b;

    /* renamed from: c, reason: collision with root package name */
    public final mm f19103c = this;

    /* renamed from: d, reason: collision with root package name */
    public mj f19105d = new mj(this);

    /* renamed from: e, reason: collision with root package name */
    public xj f19107e = new xj(this);

    /* renamed from: f, reason: collision with root package name */
    public ik f19108f = new ik(this);

    /* renamed from: i, reason: collision with root package name */
    public tk f19111i = new tk(this);

    /* renamed from: p, reason: collision with root package name */
    public el f19119p = new el(this);

    /* renamed from: q, reason: collision with root package name */
    public pl f19121q = new pl(this);

    /* renamed from: r, reason: collision with root package name */
    public am f19123r = new am(this);

    /* renamed from: s, reason: collision with root package name */
    public km f19125s = new km(this);

    /* renamed from: t, reason: collision with root package name */
    public lm f19127t = new lm(this);
    public cj u = new cj(this);

    /* renamed from: v, reason: collision with root package name */
    public dj f19130v = new dj(this);

    /* renamed from: w, reason: collision with root package name */
    public ej f19132w = new ej(this);

    /* renamed from: x, reason: collision with root package name */
    public fj f19134x = new fj(this);

    /* renamed from: y, reason: collision with root package name */
    public gj f19136y = new gj(this);

    /* renamed from: z, reason: collision with root package name */
    public hj f19138z = new hj(this);
    public ij A = new ij(this);
    public jj B = new jj(this);
    public kj C = new kj(this);
    public lj D = new lj(this);
    public nj E = new nj(this);
    public oj F = new oj(this);
    public pj G = new pj(this);
    public qj H = new qj(this);
    public rj I = new rj(this);
    public sj J = new sj(this);
    public tj K = new tj(this);
    public uj L = new uj(this);
    public vj M = new vj(this);
    public wj N = new wj(this);
    public yj O = new yj(this);
    public zj P = new zj(this);
    public ak Q = new ak(this);
    public bk R = new bk(this);
    public ck S = new ck(this);
    public dk T = new dk(this);
    public ek U = new ek(this);
    public fk V = new fk(this);
    public gk W = new gk(this);
    public hk X = new hk(this);
    public jk Y = new jk(this);
    public kk Z = new kk(this);

    /* renamed from: a0, reason: collision with root package name */
    public lk f19100a0 = new lk(this);

    /* renamed from: b0, reason: collision with root package name */
    public mk f19102b0 = new mk(this);

    /* renamed from: c0, reason: collision with root package name */
    public nk f19104c0 = new nk(this);

    /* renamed from: d0, reason: collision with root package name */
    public ok f19106d0 = new ok(this);
    public pk e0 = new pk(this);

    /* renamed from: f0, reason: collision with root package name */
    public qk f19109f0 = new qk(this);
    public rk g0 = new rk(this);

    /* renamed from: h0, reason: collision with root package name */
    public sk f19110h0 = new sk(this);

    /* renamed from: i0, reason: collision with root package name */
    public uk f19112i0 = new uk(this);

    /* renamed from: j0, reason: collision with root package name */
    public vk f19113j0 = new vk(this);

    /* renamed from: k0, reason: collision with root package name */
    public wk f19114k0 = new wk(this);

    /* renamed from: l0, reason: collision with root package name */
    public xk f19115l0 = new xk(this);

    /* renamed from: m0, reason: collision with root package name */
    public yk f19116m0 = new yk(this);

    /* renamed from: n0, reason: collision with root package name */
    public zk f19117n0 = new zk(this);

    /* renamed from: o0, reason: collision with root package name */
    public al f19118o0 = new al(this);

    /* renamed from: p0, reason: collision with root package name */
    public bl f19120p0 = new bl(this);

    /* renamed from: q0, reason: collision with root package name */
    public cl f19122q0 = new cl(this);

    /* renamed from: r0, reason: collision with root package name */
    public dl f19124r0 = new dl(this);

    /* renamed from: s0, reason: collision with root package name */
    public fl f19126s0 = new fl(this);

    /* renamed from: t0, reason: collision with root package name */
    public gl f19128t0 = new gl(this);

    /* renamed from: u0, reason: collision with root package name */
    public hl f19129u0 = new hl(this);

    /* renamed from: v0, reason: collision with root package name */
    public il f19131v0 = new il(this);

    /* renamed from: w0, reason: collision with root package name */
    public jl f19133w0 = new jl(this);

    /* renamed from: x0, reason: collision with root package name */
    public kl f19135x0 = new kl(this);

    /* renamed from: y0, reason: collision with root package name */
    public ll f19137y0 = new ll(this);

    /* renamed from: z0, reason: collision with root package name */
    public ml f19139z0 = new ml(this);
    public nl A0 = new nl(this);
    public ol B0 = new ol(this);
    public ql C0 = new ql(this);
    public rl D0 = new rl(this);
    public sl E0 = new sl(this);
    public tl F0 = new tl(this);
    public ul G0 = new ul(this);
    public vl H0 = new vl(this);
    public wl I0 = new wl(this);
    public xl J0 = new xl(this);
    public yl K0 = new yl(this);
    public zl L0 = new zl(this);
    public bm M0 = new bm(this);
    public cm N0 = new cm(this);
    public dm O0 = new dm(this);
    public em P0 = new em(this);
    public fm Q0 = new fm(this);
    public gm R0 = new gm(this);
    public hm S0 = new hm(this);
    public im T0 = new im(this);
    public jm U0 = new jm(this);

    public mm(t9 t9Var, DeepLinkActivity deepLinkActivity) {
        this.f19101b = t9Var;
        this.f19099a = deepLinkActivity;
    }

    public final fn.a a() {
        DeepLinkActivity deepLinkActivity = this.f19099a;
        t9 t9Var = this.f19101b;
        return new fn.a(deepLinkActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        DeepLinkActivity deepLinkActivity = (DeepLinkActivity) obj;
        u.a a10 = xd.u.a(114);
        t9 t9Var = this.f19101b;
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
        a10.b(sn.j.class, this.f19105d);
        a10.b(fo.g2.class, this.f19107e);
        a10.b(ko.e.class, this.f19108f);
        a10.b(ho.b.class, this.f19111i);
        a10.b(ho.a.class, this.f19119p);
        a10.b(go.a.class, this.f19121q);
        a10.b(fo.o1.class, this.f19123r);
        a10.b(bp.m.class, this.f19125s);
        a10.b(fo.t0.class, this.f19127t);
        a10.b(ho.h.class, this.u);
        a10.b(to.a.class, this.f19130v);
        a10.b(kn.a.class, this.f19132w);
        a10.b(fo.k2.class, this.f19134x);
        a10.b(ho.f.class, this.f19136y);
        a10.b(co.a.class, this.f19138z);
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
        a10.b(ln.a.class, this.f19100a0);
        a10.b(p003do.a.class, this.f19102b0);
        a10.b(ao.m.class, this.f19104c0);
        a10.b(ko.f0.class, this.f19106d0);
        a10.b(ko.d0.class, this.e0);
        a10.b(ko.o0.class, this.f19109f0);
        a10.b(lo.b.class, this.g0);
        a10.b(ko.w.class, this.f19110h0);
        a10.b(ko.j.class, this.f19112i0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.productsearch.a.class, this.f19113j0);
        a10.b(qo.h1.class, this.f19114k0);
        a10.b(xo.c.class, this.f19115l0);
        a10.b(jn.e.class, this.f19116m0);
        a10.b(on.a.class, this.f19117n0);
        a10.b(on.d.class, this.f19118o0);
        a10.b(qn.a.class, this.f19120p0);
        a10.b(vn.b.class, this.f19122q0);
        a10.b(so.b.class, this.f19124r0);
        a10.b(nn.f.class, this.f19126s0);
        a10.b(nn.a.class, this.f19128t0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.cart.a.class, this.f19129u0);
        a10.b(jn.a.class, this.f19131v0);
        a10.b(jn.h.class, this.f19133w0);
        a10.b(dp.m.class, this.f19135x0);
        a10.b(bo.a.class, this.f19137y0);
        a10.b(hn.e.class, this.f19139z0);
        a10.b(qj.a.class, this.A0);
        a10.b(hn.a.class, this.B0);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.C0);
        a10.b(xn.b.class, this.D0);
        a10.b(xn.c.class, this.E0);
        a10.b(ro.a.class, this.F0);
        a10.b(qo.a.class, this.G0);
        a10.b(go.d.class, this.H0);
        a10.b(fo.p.class, this.I0);
        a10.b(co.n.class, this.J0);
        a10.b(co.d.class, this.K0);
        a10.b(co.b.class, this.L0);
        a10.b(co.c.class, this.M0);
        a10.b(po.u.class, this.N0);
        a10.b(PaymentCardFragment.class, this.O0);
        a10.b(s9.c0.class, this.P0);
        a10.b(s9.d0.class, this.Q0);
        a10.b(s9.e0.class, this.R0);
        a10.b(s9.f0.class, this.S0);
        a10.b(po.p.class, this.T0);
        a10.b(in.l.class, this.U0);
        deepLinkActivity.f10861a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
        deepLinkActivity.f10862b = a();
        deepLinkActivity.f10863c = t9.d(t9Var);
        deepLinkActivity.f10864d = t9Var.S.get();
        deepLinkActivity.f10865e = t9Var.I.get();
        deepLinkActivity.f10866f = t9Var.J.get();
    }
}
