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
public final class da0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final ProductSearchActivity f18355a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f18356b;

    /* renamed from: c, reason: collision with root package name */
    public final da0 f18357c = this;

    /* renamed from: d, reason: collision with root package name */
    public u90 f18358d = new u90(this);

    /* renamed from: e, reason: collision with root package name */
    public v90 f18359e = new v90(this);

    /* renamed from: f, reason: collision with root package name */
    public w90 f18360f = new w90(this);

    /* renamed from: i, reason: collision with root package name */
    public x90 f18361i = new x90(this);

    /* renamed from: p, reason: collision with root package name */
    public y90 f18362p = new y90(this);

    /* renamed from: q, reason: collision with root package name */
    public z90 f18363q = new z90(this);

    /* renamed from: r, reason: collision with root package name */
    public aa0 f18364r = new aa0(this);

    /* renamed from: s, reason: collision with root package name */
    public ba0 f18365s = new ba0(this);

    /* renamed from: t, reason: collision with root package name */
    public ca0 f18366t = new ca0(this);
    public q90 u = new q90(this);

    /* renamed from: v, reason: collision with root package name */
    public r90 f18367v = new r90(this);

    /* renamed from: w, reason: collision with root package name */
    public s90 f18368w = new s90(this);

    /* renamed from: x, reason: collision with root package name */
    public t90 f18369x = new t90(this);

    public da0(t9 t9Var, ProductSearchActivity productSearchActivity) {
        this.f18356b = t9Var;
        this.f18355a = productSearchActivity;
    }

    public final fn.a a() {
        ProductSearchActivity productSearchActivity = this.f18355a;
        t9 t9Var = this.f18356b;
        return new fn.a(productSearchActivity, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        u.a a10 = xd.u.a(39);
        t9 t9Var = this.f18356b;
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
        a10.b(com.uniqlo.ja.catalogue.view.mobile.productsearch.a.class, this.f18358d);
        a10.b(po.p.class, this.f18359e);
        a10.b(po.u.class, this.f18360f);
        a10.b(qo.h1.class, this.f18361i);
        a10.b(qo.a.class, this.f18362p);
        a10.b(ro.a.class, this.f18363q);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.f18364r);
        a10.b(dp.m.class, this.f18365s);
        a10.b(ln.c.class, this.f18366t);
        a10.b(ln.b.class, this.u);
        a10.b(ko.w.class, this.f18367v);
        a10.b(ko.j.class, this.f18368w);
        a10.b(ln.j.class, this.f18369x);
        ((ProductSearchActivity) obj).f11032a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
        t9.d(t9Var);
        a();
    }
}
