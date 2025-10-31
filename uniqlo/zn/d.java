package zn;

import android.app.NotificationManager;
import android.os.Build;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: NewOnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class d extends ViewPager2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NewOnboardingActivity f39125a;

    public d(NewOnboardingActivity newOnboardingActivity) {
        this.f39125a = newOnboardingActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void c(int i10) {
        NewOnboardingActivity newOnboardingActivity = this.f39125a;
        newOnboardingActivity.u().A(i10, true);
        NewOnboardingActivity.t(newOnboardingActivity);
        k kVar = newOnboardingActivity.f10996i;
        if (kVar != null) {
            if (i10 != kVar.m() - 1) {
                ij.i iVar = newOnboardingActivity.f10995f;
                if (iVar != null) {
                    iVar.D.setText(newOnboardingActivity.getString(R.string.text_return_form_continue));
                    newOnboardingActivity.u().C.s(false);
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            }
            if (Build.VERSION.SDK_INT < 33) {
                ij.i iVar2 = newOnboardingActivity.f10995f;
                if (iVar2 != null) {
                    iVar2.D.setText(newOnboardingActivity.getString(R.string.text_get_started));
                    newOnboardingActivity.u().C.s(false);
                    return;
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            Object systemService = newOnboardingActivity.getSystemService("notification");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            if (((NotificationManager) systemService).areNotificationsEnabled()) {
                ij.i iVar3 = newOnboardingActivity.f10995f;
                if (iVar3 != null) {
                    iVar3.D.setText(newOnboardingActivity.getString(R.string.text_get_started));
                    newOnboardingActivity.u().C.s(false);
                    return;
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            ij.i iVar4 = newOnboardingActivity.f10995f;
            if (iVar4 != null) {
                iVar4.D.setText(newOnboardingActivity.getString(R.string.text_allow));
                newOnboardingActivity.u().C.s(true);
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("pagerAdapter");
        throw null;
    }
}
