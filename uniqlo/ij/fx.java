package ij;

import am.e;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewSearchFilterPriceBindingImpl.java */
/* loaded from: classes2.dex */
public final class fx extends ex {
    public static final SparseIntArray M;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.divider, 4);
        sparseIntArray.put(R.id.price_rangeBar, 5);
        sparseIntArray.put(R.id.defaultPriceRange, 6);
        sparseIntArray.put(R.id.tv_maxValue, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fx(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (TextView) r0[1], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, M);
        SimpleRangeView simpleRangeView = (SimpleRangeView) b02[5];
        RelativeLayout relativeLayout = (RelativeLayout) b02[0];
        TextView textView = (TextView) b02[2];
        this.L = -1L;
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        float f10;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        e.d dVar = this.I;
        String str3 = this.K;
        an.s1 s1Var = this.J;
        e.d dVar2 = this.H;
        long j11 = j10 & 21;
        boolean z10 = false;
        if (j11 != 0) {
            if (dVar != null) {
                f10 = dVar.f1249b;
            } else {
                f10 = 0.0f;
            }
            if (f10 == Float.MAX_VALUE) {
                z10 = true;
            }
            if (j11 != 0) {
                j10 = z10 ? j10 | 64 : j10 | 32;
            }
        }
        long j12 = 18 & j10;
        long j13 = 28 & j10;
        String str4 = null;
        if (j13 != 0 && dVar2 != null) {
            str = dVar2.a(s1Var);
        } else {
            str = null;
        }
        if ((32 & j10) != 0 && dVar != null) {
            str2 = dVar.a(s1Var);
        } else {
            str2 = null;
        }
        long j14 = j10 & 21;
        if (j14 != 0) {
            if (z10) {
                str2 = this.E.getResources().getString(R.string.text_app_price_max);
            }
            str4 = str2;
        }
        String str5 = str4;
        if (j14 != 0) {
            i1.i.c(this.E, str5);
        }
        if (j13 != 0) {
            i1.i.c(this.F, str);
        }
        if (j12 != 0) {
            i1.i.c(this.G, str3);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ex
    public final void n0(e.d dVar) {
        this.I = dVar;
        synchronized (this) {
            this.L |= 1;
        }
        o(117);
        f0();
    }

    @Override // ij.ex
    public final void o0(e.d dVar) {
        this.H = dVar;
        synchronized (this) {
            this.L |= 8;
        }
        o(122);
        f0();
    }

    @Override // ij.ex
    public final void p0(String str) {
        this.K = str;
        synchronized (this) {
            this.L |= 2;
        }
        o(123);
        f0();
    }

    @Override // ij.ex
    public final void q0(an.s1 s1Var) {
        this.J = s1Var;
        synchronized (this) {
            this.L |= 4;
        }
        o(156);
        f0();
    }
}
