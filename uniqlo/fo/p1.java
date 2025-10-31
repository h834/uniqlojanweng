package fo;

import androidx.viewpager.widget.ViewPager;
import fo.o1;

/* compiled from: ProductImageFragment.kt */
/* loaded from: classes2.dex */
public final class p1 extends ViewPager.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o1 f14204a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h1.r<xl.l0> f14205b;

    public p1(o1 o1Var, h1.l lVar) {
        this.f14204a = o1Var;
        this.f14205b = lVar;
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public final void a(int i10) {
        z1 z1Var = this.f14204a.f14184m0;
        if (z1Var != null && i10 != z1Var.h && z1Var.f14413i.size() > i10) {
            z1Var.f14418n = true;
            int i11 = z1Var.h;
            if (i10 != i11) {
                z1Var.q(i11);
            }
            z1Var.h = i10;
            z1Var.o();
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
    public final void k(int i10) {
        h1.r<xl.l0> rVar = this.f14205b;
        if (rVar.size() > 1 && i10 == 0) {
            o1.a aVar = o1.f14176p0;
            o1 o1Var = this.f14204a;
            int currentItem = o1Var.s0().E.getCurrentItem();
            if (currentItem == rVar.size() + 1) {
                o1Var.s0().E.v(1, false);
            } else if (currentItem == 0) {
                o1Var.s0().E.v(rVar.size(), false);
            }
        }
    }
}
