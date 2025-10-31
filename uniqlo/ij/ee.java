package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellQueryRelaxationContentBindingImpl.java */
/* loaded from: classes2.dex */
public final class ee extends de {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.result_heading, 2);
        sparseIntArray.put(R.id.result_description, 3);
        sparseIntArray.put(R.id.result_description_label, 4);
        sparseIntArray.put(R.id.query_relaxation_content, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ee(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, I);
        TextView textView = (TextView) b02[1];
        RecyclerView recyclerView = (RecyclerView) b02[5];
        TextView textView2 = (TextView) b02[3];
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        Boolean bool = this.G;
        long j11 = j10 & 3;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if (j11 != 0) {
            lj.b.w(this.C, z10, null, null);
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

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.de
    public final void n0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.H |= 1;
        }
        o(173);
        f0();
    }
}
