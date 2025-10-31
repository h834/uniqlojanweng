package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellItemBulletTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class e6 extends d6 implements c.a {
    public static final SparseIntArray L;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.spacerView, 2);
        sparseIntArray.put(R.id.bulletPoint, 3);
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e6(@NonNull View view, h1.f fVar) {
        super(view, r5, (View) r0[2], (TextView) r0[1], r8, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, L);
        View view2 = (View) b02[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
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
            j10 = this.K;
            this.K = 0L;
        }
        String str = this.G;
        Boolean bool = this.I;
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
            TextView textView = this.E;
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
        if ((10 & j10) != 0) {
            this.E.setTextColor(i10);
            i1.j.b(this.E, this.J, z10);
        }
        if ((j10 & 9) != 0) {
            i1.i.c(this.E, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.H;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.getClass();
            i1Var.V.c(new fo.l());
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.d6
    public final void n0(String str) {
        this.G = str;
        synchronized (this) {
            this.K |= 1;
        }
        o(26);
        f0();
    }

    @Override // ij.d6
    public final void o0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.K |= 2;
        }
        o(88);
        f0();
    }

    @Override // ij.d6
    public final void p0(wl.i1 i1Var) {
        this.H = i1Var;
        synchronized (this) {
            this.K |= 4;
        }
        o(207);
        f0();
    }
}
