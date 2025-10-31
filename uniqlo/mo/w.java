package mo;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ek.u0;
import ij.ct;
import java.util.List;

/* compiled from: MediaCarouselPagerList.kt */
/* loaded from: classes2.dex */
public final class w extends ViewPager2.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewPager2 f23454a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ct f23455b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f23456c;

    public w(ViewPager2 viewPager2, ct ctVar, x xVar) {
        this.f23454a = viewPager2;
        this.f23455b = ctVar;
        this.f23456c = xVar;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void a(int i10) {
        x xVar = this.f23456c;
        List<ek.o> list = xVar.f23458d.f13239p;
        if (list != null && list.size() > 1 && i10 == 0) {
            ct ctVar = this.f23455b;
            int currentItem = ctVar.I.getCurrentItem();
            u0 u0Var = xVar.f23458d;
            int size = u0Var.f13239p.size() + 1;
            ViewPager2 viewPager2 = ctVar.I;
            if (currentItem == size) {
                viewPager2.c(1, false);
            } else if (currentItem == 0) {
                viewPager2.c(u0Var.f13239p.size(), false);
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.e
    public final void c(int i10) {
        int i11;
        boolean z10;
        boolean z11;
        ct ctVar = this.f23455b;
        try {
            RecyclerView.f adapter = this.f23454a.getAdapter();
            boolean z12 = false;
            if (adapter != null) {
                i11 = adapter.m();
            } else {
                i11 = 0;
            }
            if (i10 == i11 - 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (i10 != 0 && i11 > 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            ctVar.o0(Boolean.valueOf(z11));
            if (!z10 && i11 > 1) {
                z12 = true;
            }
            ctVar.q0(Boolean.valueOf(z12));
        } catch (Exception e10) {
            te.c.a().c(e10);
        }
    }
}
