package zn;

import android.os.Bundle;
import android.util.SparseArray;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zn.g;
import zn.h;
import zn.i;
import zn.l;

/* compiled from: NewOnboardingPagerAdapter.kt */
/* loaded from: classes2.dex */
public final class k extends e5.b {

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final List<ol.a> f39155l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final SparseArray<WeakReference<Fragment>> f39156m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public k(@NotNull h0 fm2, @NotNull androidx.lifecycle.k lifecycle, @NotNull List<? extends ol.a> allOnboardings) {
        super(fm2, lifecycle);
        Intrinsics.checkNotNullParameter(fm2, "fm");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(allOnboardings, "allOnboardings");
        this.f39155l = allOnboardings;
        this.f39156m = new SparseArray<>();
    }

    @Override // e5.b
    @NotNull
    public final Fragment E(int i10) {
        Fragment iVar;
        List<ol.a> list = this.f39155l;
        if (list.size() == 1) {
            l.a aVar = l.f39157i0;
            ol.a newOnboarding = list.get(i10);
            aVar.getClass();
            Intrinsics.checkNotNullParameter(newOnboarding, "newOnboarding");
            iVar = new l();
            Bundle bundle = new Bundle();
            bundle.putSerializable("onboarding", newOnboarding);
            iVar.k0(bundle);
        } else if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    l.a aVar2 = l.f39157i0;
                    ol.a newOnboarding2 = list.get(i10);
                    aVar2.getClass();
                    Intrinsics.checkNotNullParameter(newOnboarding2, "newOnboarding");
                    iVar = new l();
                    Bundle bundle2 = new Bundle();
                    bundle2.putSerializable("onboarding", newOnboarding2);
                    iVar.k0(bundle2);
                } else {
                    h.a aVar3 = h.f39136k0;
                    ol.a onboarding = list.get(i10);
                    aVar3.getClass();
                    Intrinsics.checkNotNullParameter(onboarding, "onboarding");
                    iVar = new h();
                    Bundle bundle3 = new Bundle();
                    bundle3.putSerializable(h.f39138m0, onboarding);
                    iVar.k0(bundle3);
                }
            } else {
                g.a aVar4 = g.f39128k0;
                ol.a onboarding2 = list.get(i10);
                aVar4.getClass();
                Intrinsics.checkNotNullParameter(onboarding2, "onboarding");
                iVar = new g();
                Bundle bundle4 = new Bundle();
                bundle4.putSerializable("onboarding", onboarding2);
                iVar.k0(bundle4);
            }
        } else {
            i.a aVar5 = i.f39145k0;
            ol.a onboarding3 = list.get(i10);
            aVar5.getClass();
            Intrinsics.checkNotNullParameter(onboarding3, "onboarding");
            iVar = new i();
            Bundle bundle5 = new Bundle();
            bundle5.putSerializable("onboarding", onboarding3);
            iVar.k0(bundle5);
        }
        this.f39156m.put(i10, new WeakReference<>(iVar));
        return iVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int m() {
        return this.f39155l.size();
    }
}
