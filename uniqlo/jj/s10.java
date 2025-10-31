package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class s10 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19554a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19555b;

    public s10(t9 t9Var, d60 d60Var) {
        this.f19554a = t9Var;
        this.f19555b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.v vVar = (in.v) obj;
        NewWebLoginActivity activity = this.f19555b.f18306a;
        t9 t9Var = this.f19554a;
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
