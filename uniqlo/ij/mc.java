package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemStyleBookViewBindingImpl.java */
/* loaded from: classes2.dex */
public final class mc extends lc implements c.a {
    public static final SparseIntArray I;

    @NonNull
    public final Button F;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.header_layout, 2);
        sparseIntArray.put(R.id.title_text, 3);
        sparseIntArray.put(R.id.relative_layout, 4);
        sparseIntArray.put(R.id.content_layout, 5);
        sparseIntArray.put(R.id.space, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mc(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, I);
        RecyclerView recyclerView = (RecyclerView) b02[5];
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        Button button = (Button) b02[1];
        this.F = button;
        button.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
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
        Boolean bool = this.D;
        long j11 = 5 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if ((j10 & 4) != 0) {
            this.F.setOnClickListener(this.G);
        }
        if (j11 != 0) {
            lj.b.w(this.F, z10, null, null);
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
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.E;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            hj.j.t(i1Var.I, "styling", "click_view_more", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
            String str = i1Var.f34557h3;
            if (str != null) {
                i1Var.C0.c(new Pair<>(str, i1Var.D3));
            } else {
                Intrinsics.k("productId");
                throw null;
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.lc
    public final void n0(Boolean bool) {
        this.D = bool;
        synchronized (this) {
            this.H |= 1;
        }
        o(41);
        f0();
    }

    @Override // ij.lc
    public final void o0(wl.i1 i1Var) {
        this.E = i1Var;
        synchronized (this) {
            this.H |= 2;
        }
        o(207);
        f0();
    }
}
