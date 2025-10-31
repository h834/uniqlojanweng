package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class my implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19157a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19158b;

    public my(t9 t9Var, d60 d60Var) {
        this.f19157a = t9Var;
        this.f19158b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        vo.b bVar = (vo.b) obj;
        NewWebLoginActivity activity = this.f19158b.f18306a;
        t9 t9Var = this.f19157a;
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
        bVar.getClass();
        bVar.f33617w0 = t9.d(t9Var);
        bVar.f33618x0 = t9Var.N0.get();
    }
}
