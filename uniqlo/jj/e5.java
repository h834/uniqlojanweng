package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e5 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18463a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18464b;

    public e5(t9 t9Var, s8 s8Var) {
        this.f18463a = t9Var;
        this.f18464b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.v vVar = (in.v) obj;
        AccountRegistrationActivity activity = this.f18464b.f19570a;
        t9 t9Var = this.f18463a;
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
        vVar.getClass();
        vVar.f17147f0 = t9.d(t9Var);
        t9Var.N.get();
        vVar.g0 = t9Var.O0.get();
    }
}
