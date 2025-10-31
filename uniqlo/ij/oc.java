package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemStyleHintViewBindingImpl.java */
/* loaded from: classes2.dex */
public final class oc extends nc implements c.a {
    public static final v.f L;
    public static final SparseIntArray M;

    @NonNull
    public final Button I;
    public final mj.c J;
    public long K;

    static {
        v.f fVar = new v.f(10);
        L = fVar;
        fVar.a(1, new int[]{3}, new int[]{R.layout.cell_style_hint_result_empty_description}, new String[]{"cell_style_hint_result_empty_description"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.header_layout, 4);
        sparseIntArray.put(R.id.title_text, 5);
        sparseIntArray.put(R.id.subtitle_text, 6);
        sparseIntArray.put(R.id.sub_filter_chips, 7);
        sparseIntArray.put(R.id.content_layout, 8);
        sparseIntArray.put(R.id.space, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public oc(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 10, L, M);
        zh zhVar = (zh) b02[3];
        RecyclerView recyclerView = (RecyclerView) b02[8];
        RelativeLayout relativeLayout = (RelativeLayout) b02[1];
        RecyclerView recyclerView2 = (RecyclerView) b02[7];
        this.K = -1L;
        zh zhVar2 = this.C;
        if (zhVar2 != null) {
            zhVar2.f15088s = this;
        }
        ((ConstraintLayout) b02[0]).setTag(null);
        Button button = (Button) b02[2];
        this.I = button;
        button.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        Boolean bool = this.G;
        long j11 = 10 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if ((j10 & 8) != 0) {
            this.I.setOnClickListener(this.J);
        }
        if (j11 != 0) {
            lj.b.w(this.I, z10, null, null);
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            if (this.C.X()) {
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
        this.C.Z();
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
            hj.j.t(i1Var.I, "stylehint", "click_view_more", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
            String str = i1Var.f34557h3;
            if (str != null) {
                i1Var.E0.c(new Pair<>(str, i1Var.D3));
            } else {
                Intrinsics.k("productId");
                throw null;
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.nc
    public final void n0(Boolean bool) {
        this.G = bool;
        synchronized (this) {
            this.K |= 2;
        }
        o(41);
        f0();
    }

    @Override // ij.nc
    public final void o0(wl.i1 i1Var) {
        this.H = i1Var;
        synchronized (this) {
            this.K |= 4;
        }
        o(207);
        f0();
    }
}
