package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.sg.catalogue.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import z0.j;

/* compiled from: FragmentProductListRecommendationBindingImpl.java */
/* loaded from: classes2.dex */
public final class tn extends sn {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 2);
        sparseIntArray.put(R.id.collapsing_toolbar, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.product_list_container, 5);
        sparseIntArray.put(R.id.view_pager, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tn(@NonNull View view, h1.f fVar) {
        super(fVar, view, (FrameLayout) r0[5], (TextView) r0[1], (Toolbar) r0[4], (ViewPager2) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, J);
        this.I = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0073 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x004a  */
    /* JADX WARN: Type inference failed for: r15v0, types: [ij.sn, h1.v, ij.tn] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.CharSequence] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        ?? r52;
        Boolean bool;
        h1.o<Boolean> oVar;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        zl.x3 x3Var = this.G;
        int i10 = 1;
        Boolean bool2 = null;
        if ((15 & j10) != 0) {
            if ((j10 & 13) != 0) {
                if (x3Var != null) {
                    oVar2 = x3Var.f39006p1;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    bool = oVar2.f15070b;
                    if ((j10 & 14) == 0) {
                        if (x3Var != null) {
                            oVar = x3Var.f39007q1;
                        } else {
                            oVar = null;
                        }
                        k0(1, oVar);
                        if (oVar != null) {
                            bool2 = oVar.f15070b;
                        }
                        z10 = h1.v.i0(bool2);
                        r52 = bool;
                        if ((13 & j10) != 0) {
                            i1.i.c(this.D, r52);
                        }
                        if ((j10 & 14) == 0) {
                            TextView textView = this.D;
                            Intrinsics.checkNotNullParameter(textView, "<this>");
                            if (!z10) {
                                if (!z10) {
                                    i10 = 0;
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            }
                            j.d.h(textView, i10);
                            return;
                        }
                        return;
                    }
                    bool2 = bool;
                }
            }
            bool = null;
            if ((j10 & 14) == 0) {
            }
        }
        z10 = false;
        r52 = bool2;
        if ((13 & j10) != 0) {
        }
        if ((j10 & 14) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.sn
    public final void n0(zl.x3 x3Var) {
        this.G = x3Var;
        synchronized (this) {
            this.I |= 4;
        }
        o(211);
        f0();
    }
}
