package ij;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import i1.i;
import kotlin.jvm.internal.Intrinsics;
import lj.b;

/* compiled from: ViewSearchToolbarBindingImpl.java */
/* loaded from: classes2.dex */
public final class rx extends qx {
    public static final SparseIntArray U;

    @NonNull
    public final ImageView Q;

    @NonNull
    public final ImageButton R;
    public final a S;
    public long T;

    /* compiled from: ViewSearchToolbarBindingImpl.java */
    /* loaded from: classes2.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            rx rxVar = rx.this;
            rxVar.t0(i1.i.a(rxVar.D));
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        U = sparseIntArray;
        sparseIntArray.put(R.id.search_view_inner, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rx(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, U);
        ImageButton imageButton = (ImageButton) b02[6];
        EditText editText = (EditText) b02[4];
        ImageView imageView = (ImageView) b02[2];
        LinearLayout linearLayout = (LinearLayout) b02[1];
        this.S = new a();
        this.T = -1L;
        this.C.setTag(null);
        ((FrameLayout) b02[0]).setTag(null);
        ImageView imageView2 = (ImageView) b02[3];
        this.Q = imageView2;
        imageView2.setTag(null);
        ImageButton imageButton2 = (ImageButton) b02[5];
        this.R = imageButton2;
        imageButton2.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        boolean z10;
        long j11;
        boolean z11;
        boolean z12;
        int i10;
        boolean z13;
        int i11;
        boolean z14;
        Integer num;
        h1.o<Boolean> oVar;
        Boolean bool;
        long j12;
        synchronized (this) {
            j10 = this.T;
            this.T = 0L;
        }
        Boolean bool2 = this.N;
        View.OnFocusChangeListener onFocusChangeListener = this.J;
        Boolean bool3 = this.H;
        b.a listener = this.L;
        View.OnClickListener onClickListener = this.K;
        String str = this.G;
        i.c cVar = this.I;
        View.OnClickListener onClickListener2 = this.M;
        View.OnClickListener onClickListener3 = this.O;
        dm.o oVar2 = this.P;
        long j13 = j10 & 2056;
        if (j13 != 0) {
            z10 = h1.v.i0(bool3);
            if (j13 != 0) {
                if (z10) {
                    j12 = 8192;
                } else {
                    j12 = 4096;
                }
                j10 |= j12;
            }
            if (z10) {
                f10 = this.F.getResources().getDimension(R.dimen.no_space);
            } else {
                f10 = this.F.getResources().getDimension(R.dimen.m_spacing);
            }
        } else {
            f10 = 0.0f;
            z10 = false;
        }
        long j14 = j10 & 2114;
        if (j14 != 0) {
            z12 = TextUtils.isEmpty(str);
            if (j14 != 0) {
                if (z12) {
                    j10 |= 32768;
                } else {
                    j10 |= 16384;
                }
            }
            j11 = 0;
            if ((j10 & 2112) != 0) {
                z11 = !z12;
            } else {
                z11 = false;
            }
        } else {
            j11 = 0;
            z11 = false;
            z12 = false;
        }
        long j15 = j10 & 2176;
        long j16 = j10 & 2304;
        long j17 = j10 & 2560;
        long j18 = j10 & 3073;
        float f11 = f10;
        if (j18 != j11) {
            if (oVar2 != null) {
                oVar = oVar2.f12070r;
                i10 = 0;
            } else {
                i10 = 0;
                oVar = null;
            }
            k0(i10, oVar);
            if (oVar != null) {
                bool = oVar.f15070b;
            } else {
                bool = null;
            }
            z13 = h1.v.i0(bool);
        } else {
            i10 = 0;
            z13 = false;
        }
        if ((j10 & 32768) != 0) {
            i11 = h1.v.i0(bool2);
        } else {
            i11 = i10;
        }
        long j19 = j10 & 2114;
        if (j19 != 0 && z12) {
            z14 = i11;
        } else {
            z14 = i10;
        }
        if (j17 != j11) {
            this.C.setOnClickListener(onClickListener3);
        }
        if (j19 != 0) {
            num = null;
            lj.b.w(this.C, z14, null, null);
        } else {
            num = null;
        }
        if (j18 != j11) {
            lj.b.w(this.Q, z13, num, num);
        }
        if (j16 != j11) {
            this.R.setOnClickListener(onClickListener2);
        }
        if ((j10 & 2112) != 0) {
            lj.b.w(this.R, z11, null, null);
            i1.i.c(this.D, str);
        }
        if ((2052 & j10) != 0) {
            this.D.setOnFocusChangeListener(onFocusChangeListener);
        }
        if ((2064 & j10) != 0) {
            EditText editText = this.D;
            Intrinsics.checkNotNullParameter(editText, "<this>");
            Intrinsics.checkNotNullParameter(listener, "listener");
            editText.setOnKeyListener(new o9.p(listener, 1));
        }
        if (j15 != j11) {
            i1.i.d(this.D, cVar, this.S);
        }
        if ((2080 & j10) != 0) {
            this.E.setOnClickListener(onClickListener);
        }
        if ((j10 & 2056) != 0) {
            lj.b.w(this.E, z10, null, null);
            lj.b.q(this.F, f11);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.T != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.T = 2048L;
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
            this.T |= 1;
        }
        return true;
    }

    @Override // ij.qx
    public final void n0(mj.c cVar) {
        this.K = cVar;
        synchronized (this) {
            this.T |= 32;
        }
        o(128);
        f0();
    }

    @Override // ij.qx
    public final void o0(mj.d dVar) {
        this.L = dVar;
        synchronized (this) {
            this.T |= 16;
        }
        o(131);
        f0();
    }

    @Override // ij.qx
    public final void p0(mj.c cVar) {
        this.O = cVar;
        synchronized (this) {
            this.T |= 512;
        }
        o(132);
        f0();
    }

    @Override // ij.qx
    public final void q0(mj.e eVar) {
        this.J = eVar;
        synchronized (this) {
            this.T |= 4;
        }
        o(135);
        f0();
    }

    @Override // ij.qx
    public final void r0(mj.k kVar) {
        this.I = kVar;
        synchronized (this) {
            this.T |= 128;
        }
        o(136);
        f0();
    }

    @Override // ij.qx
    public final void s0(mj.c cVar) {
        this.M = cVar;
        synchronized (this) {
            this.T |= 256;
        }
        o(139);
        f0();
    }

    @Override // ij.qx
    public final void t0(String str) {
        this.G = str;
        synchronized (this) {
            this.T |= 64;
        }
        o(152);
        f0();
    }

    @Override // ij.qx
    public final void u0(Boolean bool) {
        this.N = bool;
        synchronized (this) {
            this.T |= 2;
        }
        o(169);
        f0();
    }

    @Override // ij.qx
    public final void v0(dm.o oVar) {
        this.P = oVar;
        synchronized (this) {
            this.T |= 1024;
        }
        o(207);
        f0();
    }

    @Override // ij.qx
    public final void w0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.T |= 8;
        }
        o(210);
        f0();
    }
}
