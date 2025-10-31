package zn;

import android.app.NotificationManager;
import android.util.SparseArray;
import android.widget.Button;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import com.uniqlo.sg.catalogue.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import ms.y;

/* compiled from: OnboardingActivity.kt */
/* loaded from: classes2.dex */
public final class r extends ViewPager.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y<t> f39167a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ OnboardingActivity f39168b;

    public r(y<t> yVar, OnboardingActivity onboardingActivity) {
        this.f39167a = yVar;
        this.f39168b = onboardingActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.viewpager.widget.ViewPager.i
    public final void a(int i10) {
        T t7;
        WeakReference<t> weakReference;
        OnboardingActivity onboardingActivity = this.f39168b;
        u uVar = onboardingActivity.f11011q;
        if (uVar != null) {
            SparseArray<WeakReference<t>> sparseArray = uVar.f39176k;
            if (sparseArray.size() > i10 && (weakReference = sparseArray.get(i10)) != null) {
                t7 = weakReference.get();
            } else {
                t7 = 0;
            }
            this.f39167a.f23716a = t7;
            u uVar2 = onboardingActivity.f11011q;
            if (uVar2 != null) {
                if (i10 != uVar2.c() - 1) {
                    ij.k kVar = onboardingActivity.f11010p;
                    if (kVar != null) {
                        Button buttonContinue = kVar.C.C;
                        Intrinsics.checkNotNullExpressionValue(buttonContinue, "buttonContinue");
                        s0.f(buttonContinue, true);
                        ij.k kVar2 = onboardingActivity.f11010p;
                        if (kVar2 != null) {
                            kVar2.C.C.setText(onboardingActivity.getString(R.string.text_return_form_continue_button));
                            ij.k kVar3 = onboardingActivity.f11010p;
                            if (kVar3 != null) {
                                kVar3.C.D.setText(onboardingActivity.getString(R.string.text_skip));
                                return;
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                ij.k kVar4 = onboardingActivity.f11010p;
                if (kVar4 != null) {
                    kVar4.C.D.setText(onboardingActivity.getString(R.string.text_get_started));
                    Object systemService = onboardingActivity.getSystemService("notification");
                    Intrinsics.d(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                    if (((NotificationManager) systemService).areNotificationsEnabled()) {
                        ij.k kVar5 = onboardingActivity.f11010p;
                        if (kVar5 != null) {
                            Button buttonContinue2 = kVar5.C.C;
                            Intrinsics.checkNotNullExpressionValue(buttonContinue2, "buttonContinue");
                            s0.f(buttonContinue2, false);
                            return;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    ij.k kVar6 = onboardingActivity.f11010p;
                    if (kVar6 != null) {
                        kVar6.C.C.setText(onboardingActivity.getString(R.string.text_receive_push_notification));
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
        Intrinsics.k("pagerAdapter");
        throw null;
    }

    @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
    public final void k(int i10) {
        t tVar;
        y<t> yVar = this.f39167a;
        if (i10 != 0) {
            if (i10 == 1 && (tVar = yVar.f23716a) != null) {
                tVar.s0().C.f();
                return;
            }
            return;
        }
        t tVar2 = yVar.f23716a;
        if (tVar2 != null) {
            tVar2.s0().C.h();
        }
    }
}
