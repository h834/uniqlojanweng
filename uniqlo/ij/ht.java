package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: PlpMediaWithProductsItemHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class ht extends gt implements c.a {
    public static final SparseIntArray J;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.guide_line, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ht(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[2], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        boolean z10;
        String str;
        String str2;
        boolean z11;
        String str3;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        ek.b1 b1Var = this.E;
        long j12 = j10 & 9;
        boolean z12 = false;
        if (j12 != 0) {
            if (b1Var != null) {
                String str4 = b1Var.f13012c;
                boolean booleanValue = ((Boolean) b1Var.f13026z.getValue()).booleanValue();
                z11 = ((Boolean) b1Var.f13025y.getValue()).booleanValue();
                str = b1Var.f13019r;
                str3 = str4;
                z12 = booleanValue;
            } else {
                z11 = false;
                str = null;
                str3 = null;
            }
            if (j12 != 0) {
                if (z12) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            Resources resources = this.C.getResources();
            if (z12) {
                i10 = R.dimen.xm_spacing;
            } else {
                i10 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i10);
            String str5 = str3;
            z10 = z12;
            z12 = z11;
            str2 = str5;
        } else {
            f10 = 0.0f;
            z10 = false;
            str = null;
            str2 = null;
        }
        if ((9 & j10) != 0) {
            lj.b.q(this.C, f10);
            i1.i.c(this.C, str2);
            lj.b.w(this.C, z12, null, null);
            i1.i.c(this.D, str);
            lj.b.w(this.D, z10, null, null);
        }
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.H);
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ek.b1 b1Var = this.E;
        zl.m1 m1Var = this.F;
        boolean z11 = true;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (b1Var == null) {
                z11 = false;
            }
            if (z11) {
                ek.f item = (ek.f) b1Var.A.getValue();
                m1Var.getClass();
                Intrinsics.checkNotNullParameter(item, "item");
                m1Var.f38786v0.c(an.o1.f1589a);
                m1Var.f38775p0.c(item);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.gt
    public final void n0(ek.b1 b1Var) {
        this.E = b1Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(107);
        f0();
    }

    @Override // ij.gt
    public final void o0(zl.m1 m1Var) {
        this.F = m1Var;
        synchronized (this) {
            this.I |= 4;
        }
        o(207);
        f0();
    }
}
