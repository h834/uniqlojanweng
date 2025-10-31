package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.b;
import mj.c;

/* compiled from: DialogStoreInventoryPurchaseBindingImpl.java */
/* loaded from: classes2.dex */
public final class sk extends rk implements b.a, c.a {
    public static final SparseIntArray J;
    public final mj.b G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.service_description, 4);
        sparseIntArray.put(R.id.receipt, 5);
        sparseIntArray.put(R.id.receipt_icon, 6);
        sparseIntArray.put(R.id.notification, 7);
        sparseIntArray.put(R.id.notification_icon, 8);
        sparseIntArray.put(R.id.credit, 9);
        sparseIntArray.put(R.id.credit_icon, 10);
        sparseIntArray.put(R.id.credit_text, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sk(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r5);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, J);
        CheckBox checkBox = (CheckBox) b02[1];
        Button button = (Button) b02[2];
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.b(this, 1);
        this.H = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        pm.n nVar2 = this.E;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (nVar2 != null) {
                nVar = nVar2.f27690r;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        if (j11 != 0) {
            i1.e.a(this.C, z10);
        }
        if ((j10 & 4) != 0) {
            i1.e.b(this.C, this.G, null);
            this.D.setOnClickListener(this.H);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        pm.n nVar = this.E;
        if (nVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            nVar.f27689q.c(an.o1.f1589a);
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
            this.I |= 1;
        }
        return true;
    }

    @Override // mj.b.a
    public final void g(CompoundButton compoundButton, boolean z10) {
        boolean z11;
        pm.n nVar = this.E;
        if (nVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            h1.n nVar2 = nVar.f27690r;
            boolean z12 = true ^ nVar2.f15069b;
            nVar2.s(z12);
            nVar.f27688p.k(z12);
        }
    }

    @Override // ij.rk
    public final void n0(pm.n nVar) {
        this.E = nVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
