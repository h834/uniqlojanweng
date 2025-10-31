package jj;

import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b2 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18157a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18158b;

    public b2(t9 t9Var, s8 s8Var) {
        this.f18157a = t9Var;
        this.f18158b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        vo.b bVar = (vo.b) obj;
        AccountRegistrationActivity activity = this.f18158b.f19570a;
        t9 t9Var = this.f18157a;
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
