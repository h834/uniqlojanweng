package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewStyleHintListFilterBindingImpl.java */
/* loaded from: classes2.dex */
public final class zy extends yy implements c.a {
    public static final SparseIntArray L;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.subfilter_chips, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zy(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1], (ConstraintLayout) r0[0], (ImageView) r0[2], (RecyclerView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, L);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        wm.e F;
        boolean z10;
        boolean a10;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        vm.f fVar = this.H;
        long j11 = 6 & j10;
        boolean z11 = false;
        if (j11 != 0) {
            if (fVar != null && (F = fVar.f33515v.F()) != null) {
                wm.i iVar = F.f34814b;
                if (iVar.f34821a == wm.g.ALL && iVar.f34822b.f34820f) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                String str = fVar.u;
                if (str != null) {
                    if (Intrinsics.a(str, fo.t0.class.getSimpleName())) {
                        z11 = z10;
                    } else {
                        if (Intrinsics.a(str, cp.a.class.getSimpleName())) {
                            a10 = true;
                        } else {
                            a10 = Intrinsics.a(str, bp.g.class.getSimpleName());
                        }
                        if (a10 && (z10 || (!iVar.f34823c.isEmpty()) || (!iVar.f34824d.isEmpty()))) {
                            z11 = true;
                        }
                    }
                } else {
                    Intrinsics.k("requestFrom");
                    throw null;
                }
            }
            z11 = !z11;
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.J);
        }
        if (j11 != 0) {
            lj.b.m(this.E, z11);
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
            this.K = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        vm.i iVar = this.G;
        if (iVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            iVar.f33535w.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.yy
    public final void n0(vm.f fVar) {
        this.H = fVar;
        synchronized (this) {
            this.K |= 2;
        }
        o(45);
        f0();
    }

    @Override // ij.yy
    public final void o0(vm.i iVar) {
        this.G = iVar;
        synchronized (this) {
            this.K |= 1;
        }
        o(207);
        f0();
    }
}
