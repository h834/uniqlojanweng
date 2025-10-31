package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewMemberBarcodeCardBindingImpl.java */
/* loaded from: classes2.dex */
public final class rv extends qv {
    public static final SparseIntArray K;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.icon_kana, 3);
        sparseIntArray.put(R.id.icon_en, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rv(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, K);
        ImageView imageView = (ImageView) b02[1];
        TextView textView = (TextView) b02[2];
        CardView cardView = (CardView) b02[0];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        int i11;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        Integer num = this.H;
        Integer num2 = this.G;
        gl.j jVar = this.F;
        Boolean bool = this.I;
        long j11 = 47 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            i10 = h1.v.h0(num);
            i11 = h1.v.h0(num2);
            if (jVar != null) {
                oVar = jVar.D;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                str = oVar.f15070b;
            } else {
                str = null;
            }
        } else {
            str = null;
            i10 = 0;
            i11 = 0;
        }
        long j12 = 48 & j10;
        if (j12 != 0) {
            z10 = h1.v.i0(Boolean.valueOf(!h1.v.i0(bool)));
        }
        if (j11 != 0) {
            lj.b.d(this.C, str, i11, i10);
        }
        if ((j10 & 41) != 0) {
            lj.b.s(this.D, str);
        }
        if (j12 != 0) {
            lj.b.w(this.E, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 32L;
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
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.qv
    public final void n0(Integer num) {
        this.H = num;
        synchronized (this) {
            this.J |= 2;
        }
        o(12);
        f0();
    }

    @Override // ij.qv
    public final void o0(Integer num) {
        this.G = num;
        synchronized (this) {
            this.J |= 4;
        }
        o(13);
        f0();
    }

    @Override // ij.qv
    public final void p0(Boolean bool) {
        this.I = bool;
        synchronized (this) {
            this.J |= 16;
        }
        o(99);
        f0();
    }

    @Override // ij.qv
    public final void q0(gl.j jVar) {
        this.F = jVar;
        synchronized (this) {
            this.J |= 8;
        }
        o(211);
        f0();
    }
}
