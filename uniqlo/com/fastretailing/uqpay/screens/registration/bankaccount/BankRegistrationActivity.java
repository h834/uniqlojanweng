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
import u9.e;
import u9.i0;
import u9.o0;
import vt.a;

/* compiled from: BankRegistrationActivity.kt */
@Metadata
/* loaded from: classes.dex */
public final class BankRegistrationActivity extends c implements a, s {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f8319a;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f8319a;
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

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        boolean z10;
        e eVar = (e) getSupportFragmentManager().z("BankInputForm");
        a.C0488a c0488a = vt.a.f33658a;
        StringBuilder sb2 = new StringBuilder("onBackPressed : ");
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        sb2.append(z10);
        c0488a.a(sb2.toString(), new Object[0]);
        if (eVar == null) {
            super.onBackPressed();
            return;
        }
        StringBuilder sb3 = new StringBuilder("Back Key input : ");
        i0 i0Var = eVar.f32379i0;
        if (i0Var != null) {
            sb3.append(i0Var.F.f15069b);
            c0488a.a(sb3.toString(), new Object[0]);
            if (eVar.f32379i0 != null) {
                if (!r0.F.f15069b) {
                    super.onBackPressed();
                    return;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.lib_payment_activity_bank_registration);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        if (bundle == null) {
            y9.c.a(this, R.id.bank_registration_container, new o0());
        } else {
            vt.a.f33658a.a("Activity has been recreated", new Object[0]);
            finish();
        }
    }
}
