package com.fastretailing.uqpay.screens.registration.creditcard;

import android.os.Bundle;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import org.jetbrains.annotations.NotNull;
import v9.d0;
import v9.e;
import vt.a;

/* compiled from: CardRegistrationActivity.kt */
@Metadata
/* loaded from: classes.dex */
public final class CardRegistrationActivity extends c implements a {

    /* renamed from: a, reason: collision with root package name */
    public e f8321a;

    /* renamed from: b, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f8322b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f8322b;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if ((!r0.L.f15069b) == true) goto L23;
     */
    @Override // androidx.activity.k, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onBackPressed() {
        boolean z10;
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder sb2 = new StringBuilder("onBackPressed : ");
        boolean z11 = true;
        if (this.f8321a != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb2.append(z10);
        c0488a.a(sb2.toString(), new Object[0]);
        e eVar = this.f8321a;
        if (eVar == null) {
            super.onBackPressed();
            return;
        }
        if (eVar != null) {
            StringBuilder sb3 = new StringBuilder("Back Key input : ");
            d0 d0Var = eVar.f33216i0;
            if (d0Var != null) {
                sb3.append(d0Var.L.f15069b);
                c0488a.a(sb3.toString(), new Object[0]);
                if (eVar.f33216i0 == null) {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        z11 = false;
        if (z11) {
            super.onBackPressed();
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.lib_payment_activity_card_registration);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        e eVar = new e();
        this.f8321a = eVar;
        if (bundle == null) {
            y9.c.a(this, R.id.card_registration_container, eVar);
        } else {
            vt.a.f33658a.a("Activity has been recreated", new Object[0]);
            finish();
        }
    }
}
