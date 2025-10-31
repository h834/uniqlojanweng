package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;
import xl.t;

/* compiled from: CellProductBannerBindingImpl.java */
/* loaded from: classes2.dex */
public final class a9 extends z8 implements c.a {
    public static final SparseIntArray I;
    public final mj.c G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.content, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public a9(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (ConstraintLayout) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, I);
        this.H = -1L;
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        t.b bVar = this.F;
        long j11 = 6 & j10;
        if (j11 != 0 && bVar != null) {
            str = bVar.f36089f;
        } else {
            str = null;
        }
        String str2 = str;
        if ((j10 & 4) != 0) {
            this.D.setOnClickListener(this.G);
        }
        if (j11 != 0) {
            ImageView imageView = this.D;
            lj.b.l(imageView, str2, false, null, false, false, j.a.a(imageView.getContext(), R.drawable.ic_noimage_height120));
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
        t.b bVar = this.F;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.H1(bVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.z8
    public final void n0(t.b bVar) {
        this.F = bVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.z8
    public final void o0(wl.i1 i1Var) {
        this.E = i1Var;
        synchronized (this) {
            this.H |= 1;
        }
        o(211);
        f0();
    }
}
