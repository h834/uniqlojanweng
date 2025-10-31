package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q4 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19398a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19399b;

    public q4(t9 t9Var, s8 s8Var) {
        this.f19398a = t9Var;
        this.f19399b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        yo.h hVar = (yo.h) obj;
        t9 t9Var = this.f19398a;
        hVar.f37640v0 = t9.d(t9Var);
        hVar.f37641w0 = new an.r();
        AccountRegistrationActivity activity = this.f19399b.f19570a;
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
    }
}
