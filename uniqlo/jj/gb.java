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
public final class gb implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18633a;

    /* renamed from: b, reason: collision with root package name */
    public final gb f18634b = this;

    /* renamed from: c, reason: collision with root package name */
    public xa f18635c = new xa(this);

    /* renamed from: d, reason: collision with root package name */
    public ya f18636d = new ya(this);

    /* renamed from: e, reason: collision with root package name */
    public za f18637e = new za(this);

    /* renamed from: f, reason: collision with root package name */
    public ab f18638f = new ab(this);

    /* renamed from: i, reason: collision with root package name */
    public bb f18639i = new bb(this);

    /* renamed from: p, reason: collision with root package name */
    public cb f18640p = new cb(this);

    /* renamed from: q, reason: collision with root package name */
    public db f18641q = new db(this);

    /* renamed from: r, reason: collision with root package name */
    public eb f18642r = new eb(this);

    /* renamed from: s, reason: collision with root package name */
    public fb f18643s = new fb(this);

    /* renamed from: t, reason: collision with root package name */
    public va f18644t = new va(this);
    public wa u = new wa(this);

    public gb(t9 t9Var) {
        this.f18633a = t9Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        u.a a10 = xd.u.a(37);
        t9 t9Var = this.f18633a;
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
        a10.b(p9.c.class, this.f18635c);
        a10.b(p9.i.class, this.f18636d);
        a10.b(p9.n.class, this.f18637e);
        a10.b(p9.c0.class, this.f18638f);
        a10.b(p9.i0.class, this.f18639i);
        a10.b(p9.m0.class, this.f18640p);
        a10.b(p9.q0.class, this.f18641q);
        a10.b(p9.v0.class, this.f18642r);
        a10.b(p9.c1.class, this.f18643s);
        a10.b(p9.d1.class, this.f18644t);
        a10.b(o9.u.class, this.u);
        ((CardListActivity) obj).f8284a = new DispatchingAndroidInjector<>(a10.a(), xd.o0.f35472i);
    }
}
