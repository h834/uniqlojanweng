package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductFailureBindingImpl.java */
/* loaded from: classes2.dex */
public final class s9 extends r9 implements c.a {
    public static final SparseIntArray G;

    @NonNull
    public final Button D;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.errorText, 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, G);
        this.F = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        Button button = (Button) b02[1];
        this.D = button;
        button.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        if ((j10 & 2) != 0) {
            this.D.setOnClickListener(this.E);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        zl.m1 m1Var = this.C;
        if (m1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            m1Var.v();
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.r9
    public final void n0(zl.m1 m1Var) {
        this.C = m1Var;
        synchronized (this) {
            this.F |= 1;
        }
        o(207);
        f0();
    }
}
