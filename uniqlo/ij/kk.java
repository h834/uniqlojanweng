package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogSimpleMessageBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class kk extends jk implements c.a {
    public static final SparseIntArray J;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.DialogAction, 2);
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.message, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kk(@NonNull View view, h1.f fVar) {
        super(view, (Button) r0[1], (TextView) r0[4], (TextView) r0[3], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        this.I = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        if ((j10 & 2) != 0) {
            this.D.setOnClickListener(this.H);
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
            this.I = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.h2 h2Var = this.F;
        if (h2Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            h2Var.f34518d.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.jk
    public final void n0(wl.h2 h2Var) {
        this.F = h2Var;
        synchronized (this) {
            this.I |= 1;
        }
        o(207);
        f0();
    }
}
