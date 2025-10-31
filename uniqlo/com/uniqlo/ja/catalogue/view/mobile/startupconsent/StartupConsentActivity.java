package com.uniqlo.ja.catalogue.view.mobile.startupconsent;

import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qf.o;
import zr.p;

/* compiled from: StartupConsentActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class StartupConsentActivity extends c implements kp.a, he0 {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11068a;

    /* renamed from: b, reason: collision with root package name */
    public wi.a f11069b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11068a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f11069b;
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
        wi.a aVar = this.f11069b;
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
        setContentView(R.layout.activity_startup_consent);
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar = new wi.a(supportFragmentManager, R.id.fragment_container);
        a.f11070m0.getClass();
        b.f11081m0.getClass();
        aVar.p(p.e(new a(), new b()));
        wi.a.k(aVar, bundle);
        this.f11069b = aVar;
        o.a().b(Boolean.TRUE);
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        o.a().b(Boolean.FALSE);
        super.onDestroy();
    }
}
