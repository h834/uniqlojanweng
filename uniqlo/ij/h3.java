package ij;

import am.e;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellFilterSizeCheckboxBindingImpl.java */
/* loaded from: classes2.dex */
public final class h3 extends g3 {
    public final a F;
    public long G;

    /* compiled from: CellFilterSizeCheckboxBindingImpl.java */
    /* loaded from: classes2.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            h3 h3Var = h3.this;
            boolean isChecked = h3Var.C.isChecked();
            h1.n nVar = h3Var.E;
            if (nVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                nVar.s(isChecked);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h3(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatCheckBox) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = new a();
        this.G = -1L;
        ((FrameLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        boolean z10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        e.f fVar = this.D;
        h1.n nVar = this.E;
        long j11 = 6 & j10;
        if (j11 != 0 && fVar != null) {
            str = fVar.f1253b;
        } else {
            str = null;
        }
        long j12 = 5 & j10;
        if (j12 != 0 && nVar != null) {
            z10 = nVar.f15069b;
        } else {
            z10 = false;
        }
        if (j12 != 0) {
            i1.e.a(this.C, z10);
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
        }
        if ((j10 & 4) != 0) {
            i1.e.b(this.C, null, this.F);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 4L;
        }
        f0();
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.g3
    public final void n0(h1.n nVar) {
        k0(0, nVar);
        this.E = nVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(20);
        f0();
    }

    @Override // ij.g3
    public final void o0(e.f fVar) {
        this.D = fVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(103);
        f0();
    }
}
