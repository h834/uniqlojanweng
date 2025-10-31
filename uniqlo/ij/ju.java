package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewBarcodeBindingImpl.java */
/* loaded from: classes2.dex */
public final class ju extends iu {
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ju(h1.f fVar, @NonNull View[] viewArr) {
        super(viewArr[0], (ImageView) r0[1], (TextView) r0[2], (TextView) r0[0], fVar);
        Object[] c02 = h1.v.c0(fVar, viewArr, 3, null);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        for (View view : viewArr) {
            view.setTag(R.id.dataBinding, this);
        }
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        Integer num = this.H;
        String str = this.F;
        Integer num2 = this.I;
        String str2 = this.G;
        long j11 = 29 & j10;
        if (j11 != 0) {
            i10 = h1.v.h0(num);
            i11 = h1.v.h0(num2);
        } else {
            i10 = 0;
            i11 = 0;
        }
        long j12 = 18 & j10;
        if ((j10 & 24) != 0) {
            lj.b.s(this.C, str2);
        }
        if (j11 != 0) {
            lj.b.d(this.D, str2, i10, i11);
        }
        if (j12 != 0) {
            i1.i.c(this.E, str);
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

    @Override // ij.iu
    public final void n0(Integer num) {
        this.I = num;
        synchronized (this) {
            this.K |= 4;
        }
        o(12);
        f0();
    }

    @Override // ij.iu
    public final void o0(Integer num) {
        this.H = num;
        synchronized (this) {
            this.K |= 1;
        }
        o(13);
        f0();
    }

    @Override // ij.iu
    public final void p0(String str) {
        this.G = str;
        synchronized (this) {
            this.K |= 8;
        }
        o(31);
        f0();
    }

    @Override // ij.iu
    public final void q0(String str) {
        this.F = str;
        synchronized (this) {
            this.K |= 2;
        }
        o(125);
        f0();
    }
}
