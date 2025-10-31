package jj;

import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class e implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18449a;

    public e(t9 t9Var) {
        this.f18449a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        OnboardingActivity onboardingActivity = (OnboardingActivity) obj;
        onboardingActivity.getClass();
        return new g(this.f18449a, onboardingActivity);
    }
}
