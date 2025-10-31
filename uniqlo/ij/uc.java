package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductItemUserStylingsBindingImpl.java */
/* loaded from: classes2.dex */
public final class uc extends tc implements c.a {
    public static final SparseIntArray O;
    public final mj.c M;
    public long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.model_info_layout, 7);
        sparseIntArray.put(R.id.size, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uc(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, r11, r12);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, O);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[4];
        ImageView imageView = (ImageView) b02[2];
        ImageView imageView2 = (ImageView) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[7];
        TextView textView3 = (TextView) b02[3];
        TextView textView4 = (TextView) b02[6];
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z11;
        boolean z12;
        xl.q1 q1Var;
        String str5;
        String str6;
        boolean z13;
        Resources resources;
        int i11;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        xl.s1 s1Var = this.J;
        wl.i1 i1Var = this.L;
        long j13 = j10 & 9;
        String str7 = null;
        if (j13 != 0) {
            if (s1Var != null) {
                str3 = s1Var.f36076b;
                q1Var = s1Var.f36077c;
            } else {
                q1Var = null;
                str3 = null;
            }
            boolean isEmpty = TextUtils.isEmpty(str3);
            if (j13 != 0) {
                if (isEmpty) {
                    j12 = 32;
                } else {
                    j12 = 16;
                }
                j10 |= j12;
            }
            if (q1Var != null) {
                str7 = q1Var.f36048d;
                str5 = q1Var.f36045a;
                str6 = q1Var.a();
                str = q1Var.f36046b;
            } else {
                str = null;
                str5 = null;
                str6 = null;
            }
            if (isEmpty) {
                i10 = 4;
            } else {
                i10 = 0;
            }
            z10 = !isEmpty;
            String k10 = a0.a.k(" ", str7);
            if (str6 == "-") {
                z13 = true;
            } else {
                z13 = false;
            }
            if ((j10 & 9) != 0) {
                if (z13) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
            if (z13) {
                resources = this.D.getResources();
                i11 = R.dimen.xxs_spacing;
            } else {
                resources = this.D.getResources();
                i11 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i11);
            str4 = str5;
            str2 = k10;
            str7 = str6;
        } else {
            f10 = 0.0f;
            i10 = 0;
            z10 = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        long j14 = j10 & 12;
        if (j14 != 0) {
            if (i1Var != null) {
                z12 = i1Var.L.c0();
            } else {
                z12 = false;
            }
            z11 = !z12;
        } else {
            z11 = false;
        }
        if (j14 != 0) {
            lj.b.m(this.C, z11);
        }
        if ((j10 & 9) != 0) {
            i1.i.c(this.D, str7);
            i1.j.d(this.D, f10);
            lj.b.l(this.E, str4, false, lj.m0.PRODUCT_DETAIL_CHIP, true, false, null);
            this.F.setVisibility(i10);
            lj.b.l(this.F, str3, false, lj.m0.THUMBNAIL, false, false, null);
            i1.j.b(this.F, this.M, z10);
            i1.i.c(this.H, str);
            i1.i.c(this.I, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.s1 s1Var = this.J;
        xl.e1 e1Var = this.K;
        wl.i1 i1Var = this.L;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.O1(s1Var, e1Var);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.tc
    public final void n0(xl.s1 s1Var) {
        this.J = s1Var;
        synchronized (this) {
            this.N |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.tc
    public final void o0(xl.e1 e1Var) {
        this.K = e1Var;
        synchronized (this) {
            this.N |= 2;
        }
        o(202);
        f0();
    }

    @Override // ij.tc
    public final void p0(wl.i1 i1Var) {
        this.L = i1Var;
        synchronized (this) {
            this.N |= 4;
        }
        o(207);
        f0();
    }
}
