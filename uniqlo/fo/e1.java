package fo;

import androidx.viewpager.widget.ViewPager;
import ij.mn;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductFragment.kt */
/* loaded from: classes2.dex */
public final class e1 extends ViewPager.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t0 f14066a;

    public e1(t0 t0Var) {
        this.f14066a = t0Var;
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public final void a(int i10) {
        int i11;
        boolean z10;
        String str;
        t0 t0Var = this.f14066a;
        wl.i1 i1Var = t0Var.A0;
        if (i1Var != null) {
            i1Var.f34549f3 = i10;
            if (i1Var.f34571k2.size() > 1) {
                i11 = i10 - 1;
            } else {
                i11 = i10;
            }
            if (i11 != -1) {
                wl.i1 i1Var2 = t0Var.A0;
                if (i1Var2 != null) {
                    if (i11 < i1Var2.f34571k2.size()) {
                        wl.i1 i1Var3 = t0Var.A0;
                        if (i1Var3 != null) {
                            i1Var3.J(i11);
                            wl.i1 i1Var4 = t0Var.A0;
                            if (i1Var4 != null) {
                                hj.j jVar = i1Var4.I;
                                if (i1Var4.f34530b3.f15069b) {
                                    str = "video";
                                } else {
                                    str = "image";
                                }
                                String str2 = str + "_" + (i11 + 1);
                                String str3 = i1Var4.f34557h3;
                                if (str3 != null) {
                                    hj.j.t(jVar, "L4", str2, null, null, null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048540);
                                } else {
                                    Intrinsics.k("productId");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("productViewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("productViewModel");
                            throw null;
                        }
                    }
                } else {
                    Intrinsics.k("productViewModel");
                    throw null;
                }
            }
            wl.i1 i1Var5 = t0Var.A0;
            if (i1Var5 != null) {
                h1.n nVar = i1Var5.G3;
                if (i10 <= 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                nVar.s(z10);
                v1 v1Var = t0Var.J0;
                if (v1Var != null && i10 != v1Var.h && v1Var.f14367g.size() > i10) {
                    v1Var.f14373n = true;
                    int i12 = v1Var.h;
                    if (i10 != i12) {
                        v1Var.s(i12);
                    }
                    v1Var.h = i10;
                    v1Var.o();
                    return;
                }
                return;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }

    @Override // androidx.viewpager.widget.ViewPager.l, androidx.viewpager.widget.ViewPager.i
    public final void k(int i10) {
        t0 t0Var = this.f14066a;
        wl.i1 i1Var = t0Var.A0;
        if (i1Var != null) {
            if (i1Var.f34571k2.size() > 1 && i10 == 0) {
                mn mnVar = t0Var.H0;
                if (mnVar != null) {
                    int currentItem = mnVar.E.F.getCurrentItem();
                    wl.i1 i1Var2 = t0Var.A0;
                    if (i1Var2 != null) {
                        if (currentItem == i1Var2.f34571k2.size() + 1) {
                            mn mnVar2 = t0Var.H0;
                            if (mnVar2 != null) {
                                mnVar2.E.F.v(1, false);
                                return;
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        if (currentItem == 0) {
                            mn mnVar3 = t0Var.H0;
                            if (mnVar3 != null) {
                                ViewPager viewPager = mnVar3.E.F;
                                wl.i1 i1Var3 = t0Var.A0;
                                if (i1Var3 != null) {
                                    viewPager.v(i1Var3.f34571k2.size(), false);
                                    return;
                                } else {
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                        return;
                    }
                    Intrinsics.k("productViewModel");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            return;
        }
        Intrinsics.k("productViewModel");
        throw null;
    }
}
