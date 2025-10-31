package ij;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreChangeSkuColorBindingImpl.java */
/* loaded from: classes2.dex */
public final class kf extends jf {
    public static final SparseIntArray I;

    @NonNull
    public final FrameLayout G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.productColorImage, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public kf(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatCheckBox) r0[2], (ImageView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, I);
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        FrameLayout frameLayout = (FrameLayout) b02[1];
        this.G = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<xl.d0> oVar;
        xl.d0 d0Var;
        long j11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        xl.d0 d0Var2 = this.F;
        pm.l lVar = this.E;
        long j12 = j10 & 15;
        boolean z10 = false;
        Drawable drawable = null;
        if (j12 != 0) {
            if (lVar != null) {
                oVar = lVar.f27644i;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                d0Var = oVar.f15070b;
            } else {
                d0Var = null;
            }
            if (d0Var2 == d0Var) {
                z10 = true;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (!z10) {
                drawable = j.a.a(this.G.getContext(), R.drawable.frame_gray);
            }
        }
        if ((j10 & 15) != 0) {
            i1.e.a(this.C, z10);
            this.G.setForeground(drawable);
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
            this.H = 8L;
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.jf
    public final void n0(xl.d0 d0Var) {
        this.F = d0Var;
        synchronized (this) {
            this.H |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.jf
    public final void o0(pm.l lVar) {
        this.E = lVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(207);
        f0();
    }
}
