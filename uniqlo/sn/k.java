package sn;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import ij.cm;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HomeFragment.kt */
/* loaded from: classes2.dex */
public final class k extends ViewPager2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f31238a;

    public k(j jVar) {
        this.f31238a = jVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void c(int i10) {
        int i11;
        j jVar = this.f31238a;
        cm cmVar = jVar.B0;
        if (cmVar != null) {
            RecyclerView.f adapter = cmVar.I.getAdapter();
            if (adapter != null) {
                i11 = adapter.m();
            } else {
                i11 = 0;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (i10 == 0) {
                    j.z0(jVar, i12 - 1);
                    return;
                }
                if (i10 == i12) {
                    j.z0(jVar, 1);
                    return;
                }
                cm cmVar2 = jVar.B0;
                if (cmVar2 != null) {
                    int i13 = i10 - 1;
                    if (cmVar2.F.getTabCount() > i13) {
                        cm cmVar3 = jVar.B0;
                        if (cmVar3 != null) {
                            TabLayout.g g4 = cmVar3.F.g(i13);
                            cm cmVar4 = jVar.B0;
                            if (cmVar4 != null) {
                                cmVar4.F.k(g4, true);
                                return;
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            }
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
