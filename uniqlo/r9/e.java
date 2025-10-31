package r9;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q0;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r9.i;

/* compiled from: OnboardingPagerAdapter.kt */
/* loaded from: classes.dex */
public final class e extends q0 {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final i.b f29510j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final i.a f29511k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final SparseArray<WeakReference<c>> f29512l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(@NotNull androidx.fragment.app.h0 fm2, @NotNull m onPageCloseListener, @NotNull j onAnimationEndListener) {
        super(fm2, 1);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(onPageCloseListener, "onPageCloseListener");
        Intrinsics.checkNotNullParameter(onAnimationEndListener, "onAnimationEndListener");
        this.f29510j = onPageCloseListener;
        this.f29511k = onAnimationEndListener;
        this.f29512l = new SparseArray<>();
    }

    @Override // c5.a
    public final int c() {
        List list;
        b.Companion.getClass();
        list = b.allOnboardings;
        return list.size();
    }

    @Override // androidx.fragment.app.q0
    @NotNull
    public final Fragment m(int i10) {
        List list;
        int i11 = c.f29495k0;
        b.Companion.getClass();
        list = b.allOnboardings;
        b onboarding = (b) list.get(i10);
        Intrinsics.checkNotNullParameter(onboarding, "onboarding");
        i.b onPageCloseListener = this.f29510j;
        Intrinsics.checkNotNullParameter(onPageCloseListener, "onPageCloseListener");
        i.a onAnimationEndListener = this.f29511k;
        Intrinsics.checkNotNullParameter(onAnimationEndListener, "onAnimationEndListener");
        c cVar = new c();
        Bundle bundle = new Bundle();
        bundle.putSerializable("onboarding", onboarding);
        bundle.putParcelable("onPageEndListener", onPageCloseListener);
        bundle.putParcelable("onAnimationEndListener", onAnimationEndListener);
        cVar.k0(bundle);
        SparseArray<WeakReference<c>> sparseArray = this.f29512l;
        if (sparseArray.size() == 0) {
            cVar.g0 = true;
        }
        sparseArray.put(i10, new WeakReference<>(cVar));
        return cVar;
    }
}
