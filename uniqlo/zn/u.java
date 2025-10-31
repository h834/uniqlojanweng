package zn;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import androidx.fragment.app.q0;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zn.t;

/* compiled from: OnboardingPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class u extends q0 {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<ol.m> f39175j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final SparseArray<WeakReference<t>> f39176k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u(@NotNull h0 fm2, @NotNull List<? extends ol.m> allOnboardings) {
        super(fm2, 0);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(allOnboardings, "allOnboardings");
        this.f39175j = allOnboardings;
        this.f39176k = new SparseArray<>();
    }

    @Override // c5.a
    public final int c() {
        return this.f39175j.size();
    }

    @Override // androidx.fragment.app.q0
    @NotNull
    public final Fragment m(int i10) {
        boolean z10;
        t.a aVar = t.f39171i0;
        ol.m onboarding = this.f39175j.get(i10);
        aVar.getClass();
        Intrinsics.checkNotNullParameter(onboarding, "onboarding");
        t tVar = new t();
        Bundle bundle = new Bundle();
        bundle.putSerializable("onboarding", onboarding);
        tVar.k0(bundle);
        SparseArray<WeakReference<t>> sparseArray = this.f39176k;
        if (sparseArray.size() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.f39174h0 = true;
        }
        sparseArray.put(i10, new WeakReference<>(tVar));
        return tVar;
    }
}
