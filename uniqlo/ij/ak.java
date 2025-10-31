package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogPickupStoreChangeBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class ak extends zj implements c.a {
    public static final SparseIntArray K;
    public final mj.c H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.title, 4);
        sparseIntArray.put(R.id.annotation, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ak(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, K);
        TextView textView = (TextView) b02[1];
        Button button = (Button) b02[3];
        Button button2 = (Button) b02[2];
        this.J = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        this.I = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        String str;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        wl.s sVar = this.F;
        long j11 = 15 & j10;
        String str2 = null;
        if (j11 != 0) {
            if (sVar != null) {
                oVar2 = sVar.f34770q;
                oVar = sVar.f34769p;
            } else {
                oVar = null;
                oVar2 = null;
            }
            k0(0, oVar2);
            k0(1, oVar);
            if (oVar2 != null) {
                str = oVar2.f15070b;
            } else {
                str = null;
            }
            if (oVar != null) {
                str2 = oVar.f15070b;
            }
            str2 = a0.f.h(this.C.getResources().getString(R.string.text_store_inventory_purchase_switch_cart_message_01, str2), this.C.getResources().getString(R.string.text_store_inventory_purchase_switch_cart_message_02, str));
        }
        if (j11 != 0) {
            i1.i.c(this.C, str2);
        }
        if ((j10 & 8) != 0) {
            this.D.setOnClickListener(this.I);
            this.E.setOnClickListener(this.H);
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
            this.J = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.s sVar = this.F;
                if (sVar != null) {
                    z10 = true;
                }
                if (z10) {
                    hj.j.t(sVar.f34765d, "store_inventory", "click_pickup_store_confirmation", "check_cart", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    sVar.f34767f.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        wl.s sVar2 = this.F;
        if (sVar2 != null) {
            z10 = true;
        }
        if (z10) {
            hj.j.t(sVar2.f34765d, "store_inventory", "click_pickup_store_confirmation", "change_store", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            an.o1 o1Var = an.o1.f1589a;
            sVar2.f34766e.c(o1Var);
            sVar2.f34768i.c(o1Var);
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
                this.J |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.zj
    public final void n0(wl.s sVar) {
        this.F = sVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(207);
        f0();
    }
}
