package zn;

import androidx.fragment.app.h0;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewOnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class e<T> implements yq.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewOnboardingActivity f39126a;

    public e(NewOnboardingActivity newOnboardingActivity) {
        this.f39126a = newOnboardingActivity;
    }

    @Override // yq.e
    public final void accept(Object obj) {
        List list = (List) obj;
        NewOnboardingActivity newOnboardingActivity = this.f39126a;
        h0 supportFragmentManager = newOnboardingActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        androidx.lifecycle.k lifecycle = newOnboardingActivity.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
        Intrinsics.c(list);
        k kVar = new k(supportFragmentManager, lifecycle, list);
        newOnboardingActivity.f10996i = kVar;
        ij.i iVar = newOnboardingActivity.f10995f;
        if (iVar != null) {
            ViewPager2 viewPager2 = iVar.E;
            viewPager2.setAdapter(kVar);
            viewPager2.setUserInputEnabled(false);
            viewPager2.a(new d(newOnboardingActivity));
            newOnboardingActivity.u().A(0, false);
            NewOnboardingActivity.t(newOnboardingActivity);
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
