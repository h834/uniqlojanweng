package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellStoreHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class jg extends ig implements c.a {
    public static final SparseIntArray G;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.header, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public jg(@NonNull View view, h1.f fVar) {
        super(view, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, G);
        ImageView imageView = (ImageView) b02[1];
        this.F = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        Context context;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        pm.l0 l0Var = this.D;
        long j12 = j10 & 7;
        Drawable drawable = null;
        h1.n nVar = null;
        if (j12 != 0) {
            if (l0Var != null) {
                nVar = l0Var.O;
            }
            boolean z10 = false;
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
            boolean z11 = !z10;
            if (j12 != 0) {
                if (z11) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            if (z11) {
                context = this.C.getContext();
                i10 = R.drawable.ic_common_filter;
            } else {
                context = this.C.getContext();
                i10 = R.drawable.ic_common_filter_with_red_dot;
            }
            drawable = j.a.a(context, i10);
        }
        if ((4 & j10) != 0) {
            this.C.setOnClickListener(this.E);
        }
        if ((j10 & 7) != 0) {
            this.C.setImageDrawable(drawable);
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
            this.F = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        pm.l0 l0Var = this.D;
        if (l0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            hj.j jVar = l0Var.f27675v;
            String str = l0Var.T;
            if (str != null) {
                hj.j.t(jVar, "find_in_store", "click_location_service", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                l0Var.C0.c(an.o1.f1589a);
            } else {
                Intrinsics.k("l1Id");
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
            this.F |= 1;
        }
        return true;
    }

    @Override // ij.ig
    public final void n0(pm.l0 l0Var) {
        this.D = l0Var;
        synchronized (this) {
            this.F |= 2;
        }
        o(110);
        f0();
    }
}
