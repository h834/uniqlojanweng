package zn;

import androidx.fragment.app.h0;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class p<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnboardingActivity f39165a;

    public p(OnboardingActivity onboardingActivity) {
        this.f39165a = onboardingActivity;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List list = (List) obj;
        OnboardingActivity onboardingActivity = this.f39165a;
        h0 supportFragmentManager = onboardingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Intrinsics.c(list);
        u uVar = new u(supportFragmentManager, list);
        onboardingActivity.f11011q = uVar;
        ij.k kVar = onboardingActivity.f11010p;
        if (kVar != null) {
            kVar.E.setAdapter(uVar);
            ij.k kVar2 = onboardingActivity.f11010p;
            if (kVar2 != null) {
                int intExtra = onboardingActivity.getIntent().getIntExtra("page_number", 0);
                if (onboardingActivity.f11011q != null) {
                    kVar2.E.setCurrentItem(Math.min(intExtra, r4.c()) - 1);
                    ij.k kVar3 = onboardingActivity.f11010p;
                    if (kVar3 != null) {
                        kVar3.D.C.setViewPager(kVar3.E);
                        ij.k kVar4 = onboardingActivity.f11010p;
                        if (kVar4 != null) {
                            kVar4.C.E.setViewPager(kVar4.E);
                            return;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("pagerAdapter");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
