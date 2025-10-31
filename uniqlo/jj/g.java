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
public final class g implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final OnboardingActivity f18593a;

    /* renamed from: b, reason: collision with root package name */
    public final t9 f18594b;

    /* renamed from: c, reason: collision with root package name */
    public final g f18595c = this;

    /* renamed from: d, reason: collision with root package name */
    public f f18596d = new f(this);

    public g(t9 t9Var, OnboardingActivity onboardingActivity) {
        this.f18594b = t9Var;
        this.f18593a = onboardingActivity;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        OnboardingActivity onboardingActivity = (OnboardingActivity) obj;
        OnboardingActivity onboardingActivity2 = this.f18593a;
        t9 t9Var = this.f18594b;
        onboardingActivity.f11003a = new fn.a(onboardingActivity2, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        u.a a10 = xd.u.a(27);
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
        a10.b(zn.t.class, this.f18596d);
        onboardingActivity.f11004b = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
        onboardingActivity.f11005c = t9.d(t9Var);
        onboardingActivity.f11006d = t9Var.W0.get();
        onboardingActivity.f11007e = new an.r();
        onboardingActivity.f11008f = t9Var.J.get();
    }
}
