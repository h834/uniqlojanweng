package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o3 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19247a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19248b;

    public o3(t9 t9Var, s8 s8Var) {
        this.f19247a = t9Var;
        this.f19248b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        so.b bVar = (so.b) obj;
        t9 t9Var = this.f19247a;
        bVar.f31303f0 = t9.d(t9Var);
        AccountRegistrationActivity activity = this.f19248b.f19570a;
        an.f2 urls = t9.c(t9Var);
        hj.a analyticsManager = t9Var.I.get();
        q8.a accountPreferences = t9Var.D.get();
        an.a0 featureFlagsConfiguration = t9Var.H.get();
        g9.h paymentHelper = t9Var.Q0.get();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        bVar.g0 = t9.a(t9Var);
    }
}
