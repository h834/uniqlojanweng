package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellStoreSelectionSelectedStoreBindingImpl.java */
/* loaded from: classes2.dex */
public final class lh extends kh implements c.a {
    public static final SparseIntArray J;

    @NonNull
    public final ConstraintLayout G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.current_selected_store_title, 2);
        sparseIntArray.put(R.id.selectStoreButton, 3);
        sparseIntArray.put(R.id.divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public lh(@NonNull View view, h1.f fVar) {
        super(view, (Button) r0[3], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        this.I = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        qm.g gVar = this.F;
        long j11 = 5 & j10;
        if (j11 != 0 && gVar != null) {
            str = gVar.f28567a;
        } else {
            str = null;
        }
        if ((j10 & 4) != 0) {
            this.G.setOnClickListener(this.H);
        }
        if (j11 != 0) {
            i1.i.c(this.D, str);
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        qm.g gVar = this.F;
        um.z zVar = this.E;
        if (zVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            zVar.y(gVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.kh
    public final void n0(qm.g gVar) {
        this.F = gVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.kh
    public final void o0(um.z zVar) {
        this.E = zVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
