package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogBackInStockRegisterCompletedBindingImpl.java */
/* loaded from: classes2.dex */
public final class wi extends vi implements c.a {
    public static final SparseIntArray H;
    public final mj.c F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.bis_action, 2);
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.shadow, 4);
        sparseIntArray.put(R.id.message, 5);
        sparseIntArray.put(R.id.sub_message, 6);
        sparseIntArray.put(R.id.bis_text_notification, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wi(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, H);
        Button button = (Button) b02[1];
        this.G = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        if ((j10 & 2) != 0) {
            lj.b.a(this.F, this.C);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.c cVar = this.D;
        if (cVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.f34387d.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.vi
    public final void n0(wl.c cVar) {
        this.D = cVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(207);
        f0();
    }
}
