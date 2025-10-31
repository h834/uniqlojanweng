package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.data.collection.entity.BackInStock;
import com.uniqlo.sg.catalogue.R;
import mj.c;
import rj.a;

/* compiled from: DialogRegisterBackInStockBindingImpl.java */
/* loaded from: classes2.dex */
public final class gk extends fk implements c.a {
    public static final SparseIntArray K;
    public final mj.c H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.bis_action, 4);
        sparseIntArray.put(R.id.title, 5);
        sparseIntArray.put(R.id.shadow, 6);
        sparseIntArray.put(R.id.back_in_stock_des_text01, 7);
        sparseIntArray.put(R.id.back_in_stock_text03, 8);
        sparseIntArray.put(R.id.back_in_stock_email_address, 9);
        sparseIntArray.put(R.id.back_in_stock_notification_setting, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gk(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, K);
        Button button = (Button) b02[2];
        ProgressBar progressBar = (ProgressBar) b02[3];
        Button button2 = (Button) b02[1];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        this.I = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        a.b bVar;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        wl.e eVar = this.F;
        long j11 = 7 & j10;
        boolean z11 = false;
        if (j11 != 0) {
            if (eVar != null) {
                bVar = eVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z11 = bVar.f15069b;
            }
            z10 = !z11;
        } else {
            z10 = false;
        }
        if ((j10 & 4) != 0) {
            lj.b.a(this.I, this.C);
            lj.b.a(this.H, this.E);
        }
        if (j11 != 0) {
            lj.b.m(this.C, z11);
            lj.b.m(this.D, z10);
            lj.b.m(this.E, z11);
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
            this.J = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        boolean z11 = true;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.e eVar = this.F;
                if (eVar != null) {
                    z10 = true;
                }
                if (z10) {
                    eVar.f34401q.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        wl.e eVar2 = this.F;
        if (eVar2 == null) {
            z11 = false;
        }
        if (z11) {
            BackInStock backInStock = eVar2.f34403s.f15070b;
            if (backInStock != null) {
                eVar2.f34400p.s5(backInStock);
            }
            if (backInStock == null) {
                vt.a.f33658a.b("onRegistrationClick() BIS data not found", new Object[0]);
            }
        }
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

    @Override // ij.fk
    public final void n0(wl.e eVar) {
        this.F = eVar;
        synchronized (this) {
            this.J |= 2;
        }
        o(207);
        f0();
    }
}
