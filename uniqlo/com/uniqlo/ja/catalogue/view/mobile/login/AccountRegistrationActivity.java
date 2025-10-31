package com.uniqlo.ja.catalogue.view.mobile.login;

import an.a0;
import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import dp.m;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: AccountRegistrationActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AccountRegistrationActivity extends c implements a, he0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f10954d = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10955a;

    /* renamed from: b, reason: collision with root package name */
    public a0 f10956b;

    /* renamed from: c, reason: collision with root package name */
    public wi.a f10957c;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10955a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10957c;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("fragNavController");
        throw null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        if (getOnBackPressedDispatcher().h) {
            super.onBackPressed();
            return;
        }
        wi.a aVar = this.f10957c;
        if (aVar != null) {
            if (aVar.l()) {
                super.onBackPressed();
                return;
            }
            wi.a f10 = f();
            f10.f34280n.d(f10.f34271d);
            return;
        }
        Intrinsics.k("fragNavController");
        throw null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_login);
        String string = getResources().getString(R.string.text_register);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar = new wi.a(supportFragmentManager, R.id.fragment_container);
        int i10 = m.X0;
        a0 a0Var = this.f10956b;
        if (a0Var != null) {
            aVar.p(o.b(m.a.b(a0Var.o(), string)));
            wi.a.k(aVar, bundle);
            this.f10957c = aVar;
            return;
        }
        Intrinsics.k("featureFlagsConfiguration");
        throw null;
    }
}
