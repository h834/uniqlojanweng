package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class l1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18970a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18971b;

    public l1(t9 t9Var, s8 s8Var) {
        this.f18970a = t9Var;
        this.f18971b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        fo.p pVar = (fo.p) obj;
        AccountRegistrationActivity activity = this.f18971b.f19570a;
        t9 t9Var = this.f18970a;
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
        pVar.getClass();
        pVar.f14197v0 = t9.d(t9Var);
    }
}
