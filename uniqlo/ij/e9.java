package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellProductCategoryItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class e9 extends d9 implements c.a {
    public static final SparseIntArray N;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.childContainer, 3);
        sparseIntArray.put(R.id.childCategory, 4);
        sparseIntArray.put(R.id.contentLayout, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e9(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageButton) r0[1], (RecyclerView) r0[4], (ConstraintLayout) r0[3], (RecyclerView) r0[5], (ConstraintLayout) r0[0], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, N);
        this.M = -1L;
        this.C.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        this.L = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.K);
            this.H.setOnClickListener(this.L);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                ak.d dVar = this.I;
                ek.t tVar = this.J;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.x(tVar);
                    return;
                }
                return;
            }
            return;
        }
        ak.d dVar2 = this.I;
        ek.t tVar2 = this.J;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.x(tVar2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.d9
    public final void n0(ek.t tVar) {
        this.J = tVar;
        synchronized (this) {
            this.M |= 2;
        }
        o(36);
        f0();
    }

    @Override // ij.d9
    public final void o0(ak.d dVar) {
        this.I = dVar;
        synchronized (this) {
            this.M |= 1;
        }
        o(211);
        f0();
    }
}
