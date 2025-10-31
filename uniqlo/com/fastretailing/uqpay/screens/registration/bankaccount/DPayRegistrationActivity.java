package com.fastretailing.uqpay.screens.registration.bankaccount;

import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import o9.s;
import org.jetbrains.annotations.NotNull;
import q9.b;

/* compiled from: DPayRegistrationActivity.kt */
@Metadata
/* loaded from: classes.dex */
public final class DPayRegistrationActivity extends c implements a, s {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f8320a;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f8320a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // o9.s
    public final int j() {
        return R.id.bank_registration_container;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.lib_payment_activity_dpay_registration);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        if (bundle == null) {
            int i10 = b.f28284m0;
            String title = getResources().getString(R.string.text_uqpay_register_d_pay);
            Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
            Intrinsics.checkNotNullParameter("https://id.smt.docomo.ne.jp/cgi8/oidc/authorize?response_type=code&scope=openid&client_id=6483rgvh001&state=adsjkhals&redirect_uri=https://www.uniqlo.com/jp/ja/uqpay/dpay/interface/authentication_result_acquisition&nonce=hjhkj", "url");
            Intrinsics.checkNotNullParameter(title, "title");
            b bVar = new b();
            Bundle bundle2 = new Bundle(2);
            bundle2.putString("url", "https://id.smt.docomo.ne.jp/cgi8/oidc/authorize?response_type=code&scope=openid&client_id=6483rgvh001&state=adsjkhals&redirect_uri=https://www.uniqlo.com/jp/ja/uqpay/dpay/interface/authentication_result_acquisition&nonce=hjhkj");
            bundle2.putString("title", title);
            bVar.k0(bundle2);
            y9.c.a(this, R.id.bank_registration_container, bVar);
            return;
        }
        vt.a.f33658a.a("Activity has been recreated", new Object[0]);
        finish();
    }
}
