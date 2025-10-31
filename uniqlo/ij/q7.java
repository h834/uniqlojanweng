package ij;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: CellNewHomeImagePlusTextContainerBindingImpl.java */
/* loaded from: classes2.dex */
public final class q7 extends p7 {
    public static final v.f H;
    public long G;

    static {
        v.f fVar = new v.f(4);
        H = fVar;
        fVar.a(0, new int[]{1, 2, 3}, new int[]{R.layout.cell_new_home_image_plus_text_collection_header, R.layout.cell_new_home_image_plus_text_3_column_small_item, R.layout.cell_new_home_image_plus_text_3_column_item}, new String[]{"cell_new_home_image_plus_text_collection_header", "cell_new_home_image_plus_text_3_column_small_item", "cell_new_home_image_plus_text_3_column_item"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public q7(@NonNull View view, h1.f fVar) {
        super(fVar, view, (n7) r0[1], (LinearLayout) r0[0], (j7) r0[3], (l7) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, H, null);
        this.G = -1L;
        n7 n7Var = this.C;
        if (n7Var != null) {
            n7Var.f15088s = this;
        }
        this.D.setTag(null);
        j7 j7Var = this.E;
        if (j7Var != null) {
            j7Var.f15088s = this;
        }
        l7 l7Var = this.F;
        if (l7Var != null) {
            l7Var.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        long j11 = 136 & j10;
        long j12 = 144 & j10;
        long j13 = 160 & j10;
        long j14 = j10 & 192;
        if (j11 != 0) {
            this.C.q0(null);
            this.E.q0(null);
            this.F.q0(null);
        }
        if (j12 != 0) {
            this.C.o0();
            j7 j7Var = this.E;
            Boolean bool = Boolean.FALSE;
            j7Var.o0(bool);
            this.E.p0();
            this.F.o0(bool);
            this.F.p0();
        }
        if (j13 != 0) {
            this.C.n0(null);
            this.E.n0(null);
            this.F.n0(null);
        }
        if (j14 != 0) {
            this.C.p0();
        }
        this.C.D();
        this.F.D();
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            if (this.C.X() || this.F.X() || this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 128L;
        }
        this.C.Z();
        this.F.Z();
        this.E.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.G |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.G |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }
}
