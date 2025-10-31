package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellCouponSectionHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class v1 extends u1 {
    public static final SparseIntArray L;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.coupon_type_title_divider, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public v1(@NonNull View view, h1.f fVar) {
        super(view, (View) r0[4], (TextView) r0[3], (TextView) r0[2], (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, L);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        String str2 = this.G;
        Integer num = this.H;
        Integer num2 = this.I;
        String str3 = this.J;
        long j11 = 17 & j10;
        long j12 = 18 & j10;
        int i10 = 0;
        if (j12 != 0) {
            str = this.D.getResources().getString(R.string.text_retain_coupon_num, num);
        } else {
            str = null;
        }
        long j13 = 20 & j10;
        if (j13 != 0) {
            i10 = h1.v.h0(num2);
        }
        if ((j10 & 24) != 0) {
            i1.i.c(this.C, str3);
        }
        if (j12 != 0) {
            i1.i.c(this.D, str);
        }
        if (j13 != 0) {
            this.E.setMaxWidth(i10);
        }
        if (j11 != 0) {
            i1.i.c(this.E, str2);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.u1
    public final void n0(Integer num) {
        this.H = num;
        synchronized (this) {
            this.K |= 2;
        }
        o(30);
        f0();
    }

    @Override // ij.u1
    public final void o0(String str) {
        this.J = str;
        synchronized (this) {
            this.K |= 8;
        }
        o(34);
        f0();
    }

    @Override // ij.u1
    public final void p0(String str) {
        this.G = str;
        synchronized (this) {
            this.K |= 1;
        }
        o(198);
        f0();
    }

    @Override // ij.u1
    public final void q0(Integer num) {
        this.I = num;
        synchronized (this) {
            this.K |= 4;
        }
        o(HttpStatus.HTTP_OK);
        f0();
    }
}
