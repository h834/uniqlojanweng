package zn;

import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class o<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnboardingActivity f39164a;

    public o(OnboardingActivity onboardingActivity) {
        this.f39164a = onboardingActivity;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        fn.a aVar = this.f39164a.f11003a;
        if (aVar != null) {
            aVar.m(null, 11);
        } else {
            Intrinsics.k("navigator");
            throw null;
        }
    }
}
