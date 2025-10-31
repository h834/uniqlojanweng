package jj;

import com.fastretailing.uqpay.screens.onboarding.OnboardingActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class o60 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19255a;

    public o60(t9 t9Var) {
        this.f19255a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        ((OnboardingActivity) obj).getClass();
        return new v60(this.f19255a);
    }
}
