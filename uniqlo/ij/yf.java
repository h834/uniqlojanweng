package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellStoreDetailTextIconBindingImpl.java */
/* loaded from: classes2.dex */
public final class yf extends xf implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.store_info_layout, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yf(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, N);
        TextView textView = (TextView) b02[3];
        View view2 = (View) b02[4];
        TextView textView2 = (TextView) b02[2];
        ImageView imageView = (ImageView) b02[1];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        String str = this.G;
        String str2 = this.H;
        Integer num = this.I;
        long j11 = 17 & j10;
        long j12 = 18 & j10;
        boolean z11 = true;
        boolean z12 = false;
        if (j12 != 0 && str2 != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j13 = 20 & j10;
        if (j13 != 0) {
            if (num == null) {
                z11 = false;
            }
            z12 = z11;
        }
        if (j12 != 0) {
            i1.i.c(this.C, str2);
            lj.b.w(this.C, z10, null, null);
        }
        if (j13 != 0) {
            lj.b.w(this.D, z12, null, null);
            lj.b.f(this.F, num);
            lj.b.w(this.F, z12, null, null);
        }
        if ((j10 & 16) != 0) {
            this.K.setOnClickListener(this.L);
        }
        if (j11 != 0) {
            i1.i.c(this.E, str);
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
            this.M = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        Runnable runnable = this.J;
        if (runnable != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            runnable.run();
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.xf
    public final void n0(String str) {
        this.H = str;
        synchronized (this) {
            this.M |= 2;
        }
        o(5);
        f0();
    }

    @Override // ij.xf
    public final void o0(String str) {
        this.G = str;
        synchronized (this) {
            this.M |= 1;
        }
        o(26);
        f0();
    }

    @Override // ij.xf
    public final void p0(Integer num) {
        this.I = num;
        synchronized (this) {
            this.M |= 4;
        }
        o(60);
        f0();
    }

    @Override // ij.xf
    public final void q0(androidx.activity.e eVar) {
        this.J = eVar;
        synchronized (this) {
            this.M |= 8;
        }
        o(129);
        f0();
    }
}
