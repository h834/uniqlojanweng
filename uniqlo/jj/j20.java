package jj;

import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import dagger.android.a;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j20 implements a.InterfaceC0159a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18840a;

    public j20(t9 t9Var) {
        this.f18840a = t9Var;
    }

    @Override // dagger.android.a.InterfaceC0159a
    public final dagger.android.a a(Object obj) {
        NewOnboardingActivity newOnboardingActivity = (NewOnboardingActivity) obj;
        newOnboardingActivity.getClass();
        return new o20(this.f18840a, newOnboardingActivity);
    }
}
