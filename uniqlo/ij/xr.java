package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LayoutPlpMediaBannerErSubcategoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class xr extends wr {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.linearLayout, 4);
        sparseIntArray.put(R.id.guidelineEnd, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xr(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (TextView) r0[3], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, J);
        TextView textView = (TextView) b02[2];
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        boolean z10;
        String str;
        String str2;
        String str3;
        Integer num;
        Integer num2;
        boolean z11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        ek.t0 t0Var = this.F;
        Integer num3 = this.G;
        long j11 = 5 & j10;
        int i12 = 0;
        if (j11 != 0) {
            if (t0Var != null) {
                str2 = t0Var.f13220f;
                num = t0Var.f13224r;
                str3 = t0Var.f13226t;
                num2 = t0Var.f13221i;
                str = t0Var.f13219e;
            } else {
                str = null;
                str2 = null;
                num = null;
                str3 = null;
                num2 = null;
            }
            if (str2 != null) {
                z11 = str2.isEmpty();
            } else {
                z11 = false;
            }
            int h02 = h1.v.h0(num);
            int h03 = h1.v.h0(num2);
            z10 = !z11;
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
        } else {
            i10 = 0;
            i11 = 0;
            z10 = false;
            str = null;
            str2 = null;
            str3 = null;
        }
        long j12 = j10 & 6;
        if (j12 != 0) {
            i12 = h1.v.h0(num3);
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            this.C.setTextColor(i10);
            i1.i.c(this.D, str2);
            this.D.setTextColor(i11);
            lj.b.w(this.D, z10, null, null);
            i1.i.c(this.E, str3);
            this.E.setTextColor(i10);
        }
        if (j12 != 0) {
            lj.b.n(this.D, i12);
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
            this.I = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.wr
    public final void n0(ek.t0 t0Var) {
        this.F = t0Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.wr
    public final void o0(Integer num) {
        this.G = num;
        synchronized (this) {
            this.I |= 2;
        }
        o(126);
        f0();
    }
}
