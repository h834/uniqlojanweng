package com.fastretailing.uqpay.screens.onboarding;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import g9.h;
import h1.g;
import h1.v;
import i.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import o9.s;
import o9.u;
import org.jetbrains.annotations.NotNull;
import r9.f;

/* compiled from: OnboardingActivity.kt */
@Metadata
/* loaded from: classes.dex */
public final class OnboardingActivity extends c implements a, s {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8285c = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f8286a;

    /* renamed from: b, reason: collision with root package name */
    public h f8287b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f8286a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // o9.s
    public final int j() {
        return R.id.onboarding_container;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z10;
        boolean z11;
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.lib_payment_activity_onboarding);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        boolean z12 = false;
        if (bundle != null) {
            vt.a.f33658a.a("Activity has been recreated", new Object[0]);
            finish();
            return;
        }
        Intent intent = getIntent();
        if (intent != null) {
            z10 = intent.getBooleanExtra("isOnboardingPage", false);
        } else {
            z10 = false;
        }
        if (z10) {
            y9.c.a(this, R.id.onboarding_container, new f());
            return;
        }
        Intent intent2 = getIntent();
        if (intent2 != null) {
            z11 = intent2.getBooleanExtra("isLandingPage", false);
        } else {
            z11 = false;
        }
        if (z11) {
            String string = getString(R.string.lib_payment_membership_payment_tutorial_details_web_url);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getString(R.string.text_uqpay_lp_title);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            int i10 = u.f25751l0;
            y9.c.a(this, R.id.onboarding_container, u.a.a(string, string2, true));
            return;
        }
        Intent intent3 = getIntent();
        if (intent3 != null) {
            z12 = intent3.getBooleanExtra("isSmsAuthPage", false);
        }
        if (z12) {
            t().f14693a.x(true);
            h.c cVar = t().f14696d;
            if (cVar != null) {
                cVar.M();
            }
            if (t().f14693a.q().isBlocked()) {
                t().f14693a.f15707r.c(y9.g.f36739a);
                finish();
                return;
            }
            t().c("UqpayStartSms");
            h0 supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
            aVar.e(R.id.onboarding_container, new r9.s(), null);
            aVar.g();
            return;
        }
        y9.c.a(this, R.id.onboarding_container, new f());
    }

    @NotNull
    public final h t() {
        h hVar = this.f8287b;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }
}
