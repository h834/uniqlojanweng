package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.BarcodeView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogCouponBarcodeBindingImpl.java */
/* loaded from: classes2.dex */
public final class ej extends dj implements c.a {
    public static final SparseIntArray M;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.coupon_used, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ej(@NonNull View view, h1.f fVar) {
        super(fVar, view, (LinearLayout) r0[1], (Button) r0[5], (BarcodeView) r0[2], (ProgressBar) r0[3], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, M);
        this.L = -1L;
        this.C.setTag(null);
        ((ScrollView) b02[0]).setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        int i11;
        h1.n nVar;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        String str = this.I;
        jk.a aVar = this.H;
        int i12 = 0;
        if ((83 & j10) != 0) {
            long j12 = j10 & 81;
            h1.q qVar = null;
            if (j12 != 0) {
                if (aVar != null) {
                    nVar = aVar.f20334f;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z10 = nVar.f15069b;
                } else {
                    z10 = false;
                }
                if (j12 != 0) {
                    if (z10) {
                        j11 = 256;
                    } else {
                        j11 = 128;
                    }
                    j10 |= j11;
                }
                if (!z10) {
                    i11 = 4;
                    if ((j10 & 82) != 0) {
                        if (aVar != null) {
                            qVar = aVar.f20333e;
                        }
                        k0(1, qVar);
                        if (qVar != null) {
                            i12 = qVar.f15072b;
                        }
                    }
                    i10 = i12;
                    i12 = i11;
                }
            }
            i11 = 0;
            if ((j10 & 82) != 0) {
            }
            i10 = i12;
            i12 = i11;
        } else {
            i10 = 0;
        }
        if ((64 & j10) != 0) {
            this.C.setOnClickListener(this.K);
            BarcodeView barcodeView = this.E;
            barcodeView.setName(barcodeView.getResources().getString(R.string.text_membership_title_barcode));
        }
        if ((68 & j10) != 0) {
            this.E.setCouponId(str);
        }
        if ((81 & j10) != 0) {
            this.F.setVisibility(i12);
        }
        if ((j10 & 82) != 0) {
            this.G.setText(i10);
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
            this.L = 64L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        jk.a aVar = this.H;
        if (aVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            aVar.s();
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.dj
    public final void p0(String str) {
        this.I = str;
        synchronized (this) {
            this.L |= 4;
        }
        o(119);
        f0();
    }

    @Override // ij.dj
    public final void q0(jk.a aVar) {
        this.H = aVar;
        synchronized (this) {
            this.L |= 16;
        }
        o(207);
        f0();
    }

    @Override // ij.dj
    public final void o0() {
    }

    @Override // ij.dj
    public final void n0(String str) {
    }
}
