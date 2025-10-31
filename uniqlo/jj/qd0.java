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
public final class qd0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final StoreActivity f19422a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f19423b;

    /* renamed from: c, reason: collision with root package name */
    public final qd0 f19424c = this;

    /* renamed from: d, reason: collision with root package name */
    public dd0 f19425d = new dd0(this);

    /* renamed from: e, reason: collision with root package name */
    public id0 f19426e = new id0(this);

    /* renamed from: f, reason: collision with root package name */
    public jd0 f19427f = new jd0(this);

    /* renamed from: i, reason: collision with root package name */
    public kd0 f19428i = new kd0(this);

    /* renamed from: p, reason: collision with root package name */
    public ld0 f19429p = new ld0(this);

    /* renamed from: q, reason: collision with root package name */
    public md0 f19430q = new md0(this);

    /* renamed from: r, reason: collision with root package name */
    public nd0 f19431r = new nd0(this);

    /* renamed from: s, reason: collision with root package name */
    public od0 f19432s = new od0(this);

    /* renamed from: t, reason: collision with root package name */
    public pd0 f19433t = new pd0(this);
    public tc0 u = new tc0(this);

    /* renamed from: v, reason: collision with root package name */
    public uc0 f19434v = new uc0(this);

    /* renamed from: w, reason: collision with root package name */
    public vc0 f19435w = new vc0(this);

    /* renamed from: x, reason: collision with root package name */
    public wc0 f19436x = new wc0(this);

    /* renamed from: y, reason: collision with root package name */
    public xc0 f19437y = new xc0(this);

    /* renamed from: z, reason: collision with root package name */
    public yc0 f19438z = new yc0(this);
    public zc0 A = new zc0(this);
    public ad0 B = new ad0(this);
    public bd0 C = new bd0(this);
    public cd0 D = new cd0(this);
    public ed0 E = new ed0(this);
    public fd0 F = new fd0(this);
    public gd0 G = new gd0(this);
    public hd0 H = new hd0(this);

    public qd0(t9 t9Var, StoreActivity storeActivity) {
        this.f19423b = t9Var;
        this.f19422a = storeActivity;
    }

    public final fn.a a() {
        StoreActivity storeActivity = this.f19422a;
        t9 t9Var = this.f19423b;
        return new fn.a(storeActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        StoreActivity storeActivity = (StoreActivity) obj;
        a();
        storeActivity.getClass();
        u.a a10 = xd.u.a(49);
        t9 t9Var = this.f19423b;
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
        a10.b(yo.j.class, this.f19425d);
        a10.b(xo.c.class, this.f19426e);
        a10.b(ap.g.class, this.f19427f);
        a10.b(wo.i.class, this.f19428i);
        a10.b(bo.a.class, this.f19429p);
        a10.b(zo.a.class, this.f19430q);
        a10.b(ho.e.class, this.f19431r);
        a10.b(yo.h.class, this.f19432s);
        a10.b(ho.c.class, this.f19433t);
        a10.b(ho.d.class, this.u);
        a10.b(fo.x2.class, this.f19434v);
        a10.b(dp.m.class, this.f19435w);
        a10.b(tn.a.class, this.f19436x);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.f19437y);
        a10.b(ap.a.class, this.f19438z);
        a10.b(jn.e.class, this.A);
        a10.b(co.d.class, this.B);
        a10.b(co.n.class, this.C);
        a10.b(co.b.class, this.D);
        a10.b(co.c.class, this.E);
        a10.b(jn.a.class, this.F);
        a10.b(jn.h.class, this.G);
        a10.b(co.a.class, this.H);
        storeActivity.f11092a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
        t9.d(t9Var);
    }
}
