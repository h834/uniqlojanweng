package zn;

import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class n<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnboardingActivity f39163a;

    public n(OnboardingActivity onboardingActivity) {
        this.f39163a = onboardingActivity;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        int i10 = OnboardingActivity.f11002t;
        OnboardingActivity onboardingActivity = this.f39163a;
        if (!onboardingActivity.getIntent().getBooleanExtra("is_onboarding_completed", true)) {
            hj.b bVar = onboardingActivity.f11006d;
            if (bVar != null) {
                bVar.i();
                ol.s sVar = onboardingActivity.f11009i;
                if (sVar != null) {
                    sVar.f26674p.w0();
                    fn.a aVar = onboardingActivity.f11003a;
                    if (aVar != null) {
                        fn.a.j(aVar, null, true, null, 5);
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("appsFlyerManager");
                throw null;
            }
        }
        onboardingActivity.finish();
    }
}
