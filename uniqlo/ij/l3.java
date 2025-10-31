package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellFlowerAddToCartDescriptionItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class l3 extends k3 implements c.a {
    public static final SparseIntArray I;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.iv_content, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l3(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, I);
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        String str = this.D;
        Boolean bool = this.E;
        long j12 = j10 & 10;
        if (j12 != 0) {
            z10 = h1.v.i0(bool);
            if (j12 != 0) {
                if (z10) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            TextView textView = this.C;
            if (z10) {
                i11 = R.color.noticeable;
            } else {
                i11 = R.color.primary_black;
            }
            i10 = h1.v.I(textView, i11);
        } else {
            z10 = false;
            i10 = 0;
        }
        if ((9 & j10) != 0) {
            i1.i.c(this.C, str);
        }
        if ((j10 & 10) != 0) {
            this.C.setTextColor(i10);
            i1.j.b(this.C, this.G, z10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        yj.b bVar = this.F;
        if (bVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            bVar.u.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.k3
    public final void n0(String str) {
        this.D = str;
        synchronized (this) {
            this.H |= 1;
        }
        o(26);
        f0();
    }

    @Override // ij.k3
    public final void o0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.H |= 2;
        }
        o(87);
        f0();
    }

    @Override // ij.k3
    public final void p0(yj.b bVar) {
        this.F = bVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
