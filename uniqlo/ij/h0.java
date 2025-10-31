package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellAppSettingMenuItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class h0 extends g0 implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.linearLayout, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h0(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (TextView) r0[1], (TextView) r0[2], (View) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, N);
        View view2 = (View) b02[3];
        this.M = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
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
        int i10;
        boolean z11;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        uj.a menu = this.H;
        Boolean bool = this.I;
        Boolean bool2 = this.J;
        uj.b bVar = this.G;
        long j11 = 25 & j10;
        boolean z12 = false;
        if (j11 != 0) {
            if ((j10 & 17) != 0 && menu != null) {
                i10 = menu.getLabel();
            } else {
                i10 = 0;
            }
            if (bVar != null) {
                Intrinsics.checkNotNullParameter(menu, "menu");
                if (menu == uj.a.PUSH_NOTIFICATIONS_AND_PRIVACY_SETTINGS && !bVar.f32640e.f15069b) {
                    z10 = true;
                }
            }
            z10 = false;
        } else {
            z10 = false;
            i10 = 0;
        }
        long j12 = 18 & j10;
        if (j12 != 0) {
            z11 = h1.v.i0(bool);
        } else {
            z11 = false;
        }
        long j13 = 20 & j10;
        if (j13 != 0) {
            z12 = h1.v.i0(bool2);
        }
        if (j12 != 0) {
            lj.b.w(this.C, z11, null, null);
        }
        if ((16 & j10) != 0) {
            this.K.setOnClickListener(this.L);
        }
        if ((j10 & 17) != 0) {
            this.D.setText(i10);
        }
        if (j11 != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if (j13 != 0) {
            lj.b.w(this.F, z12, null, null);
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
        uj.a menu = this.H;
        uj.b bVar = this.G;
        if (bVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            bVar.getClass();
            Intrinsics.checkNotNullParameter(menu, "menu");
            bVar.f32639d.c(menu);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.g0
    public final void n0(uj.a aVar) {
        this.H = aVar;
        synchronized (this) {
            this.M |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.g0
    public final void o0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.M |= 2;
        }
        o(167);
        f0();
    }

    @Override // ij.g0
    public final void p0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.M |= 4;
        }
        o(176);
        f0();
    }

    @Override // ij.g0
    public final void q0(uj.b bVar) {
        this.G = bVar;
        synchronized (this) {
            this.M |= 8;
        }
        o(207);
        f0();
    }
}
