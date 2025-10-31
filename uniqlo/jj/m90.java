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
public final class m90 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final PersonalizedStoreActivity f19058a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f19059b;

    /* renamed from: c, reason: collision with root package name */
    public final m90 f19060c = this;

    /* renamed from: d, reason: collision with root package name */
    public d90 f19061d = new d90(this);

    /* renamed from: e, reason: collision with root package name */
    public e90 f19062e = new e90(this);

    /* renamed from: f, reason: collision with root package name */
    public f90 f19063f = new f90(this);

    /* renamed from: i, reason: collision with root package name */
    public g90 f19064i = new g90(this);

    /* renamed from: p, reason: collision with root package name */
    public h90 f19065p = new h90(this);

    /* renamed from: q, reason: collision with root package name */
    public i90 f19066q = new i90(this);

    /* renamed from: r, reason: collision with root package name */
    public j90 f19067r = new j90(this);

    /* renamed from: s, reason: collision with root package name */
    public k90 f19068s = new k90(this);

    /* renamed from: t, reason: collision with root package name */
    public l90 f19069t = new l90(this);
    public z80 u = new z80(this);

    /* renamed from: v, reason: collision with root package name */
    public a90 f19070v = new a90(this);

    /* renamed from: w, reason: collision with root package name */
    public b90 f19071w = new b90(this);

    /* renamed from: x, reason: collision with root package name */
    public c90 f19072x = new c90(this);

    public m90(t9 t9Var, PersonalizedStoreActivity personalizedStoreActivity) {
        this.f19059b = t9Var;
        this.f19058a = personalizedStoreActivity;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        u.a a10 = xd.u.a(39);
        t9 t9Var = this.f19059b;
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
        a10.b(com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.a.class, this.f19061d);
        a10.b(eo.a.class, this.f19062e);
        a10.b(dp.m.class, this.f19063f);
        a10.b(ko.w.class, this.f19064i);
        a10.b(ko.j.class, this.f19065p);
        a10.b(com.uniqlo.ja.catalogue.view.mobile.web.a.class, this.f19066q);
        a10.b(qo.h1.class, this.f19067r);
        a10.b(qo.a.class, this.f19068s);
        a10.b(ap.g.class, this.f19069t);
        a10.b(ro.a.class, this.u);
        a10.b(ko.p0.class, this.f19070v);
        a10.b(ko.f0.class, this.f19071w);
        a10.b(ko.d0.class, this.f19072x);
        ((PersonalizedStoreActivity) obj).f11018a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
    }
}
