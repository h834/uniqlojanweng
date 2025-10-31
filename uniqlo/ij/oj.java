package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogGenderSwitchBindingImpl.java */
/* loaded from: classes2.dex */
public final class oj extends nj implements c.a {
    public static final SparseIntArray I;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.gendersContainer, 2);
        sparseIntArray.put(R.id.divider, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oj(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, (LinearLayout) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, I);
        TextView textView = (TextView) b02[1];
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.G);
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
            this.H = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        rk.u0 u0Var = this.E;
        if (u0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            u0Var.P.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.nj
    public final void n0(rk.u0 u0Var) {
        this.E = u0Var;
        synchronized (this) {
            this.H |= 1;
        }
        o(207);
        f0();
    }
}
