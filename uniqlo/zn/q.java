package zn;

import an.o1;
import android.os.Build;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class q extends ms.j implements Function1<o1, Unit> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OnboardingActivity f39166a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(OnboardingActivity onboardingActivity) {
        super(1);
        this.f39166a = onboardingActivity;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(o1 o1Var) {
        int i10 = Build.VERSION.SDK_INT;
        OnboardingActivity onboardingActivity = this.f39166a;
        if (i10 >= 33) {
            u uVar = onboardingActivity.f11011q;
            if (uVar != null) {
                int c10 = uVar.c() - 1;
                ij.k kVar = onboardingActivity.f11010p;
                if (kVar != null) {
                    if (c10 == kVar.E.getCurrentItem()) {
                        onboardingActivity.f11013s.a(new String[]{"android.permission.POST_NOTIFICATIONS"});
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            } else {
                Intrinsics.k("pagerAdapter");
                throw null;
            }
        }
        ij.k kVar2 = onboardingActivity.f11010p;
        if (kVar2 != null) {
            ViewPager viewPager = kVar2.E;
            viewPager.v(viewPager.getCurrentItem() + 1, true);
            return Unit.f21786a;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
