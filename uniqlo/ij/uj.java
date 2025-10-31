package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: DialogLoginPromotionBindingImpl.java */
/* loaded from: classes2.dex */
public final class uj extends tj implements c.a {
    public static final SparseIntArray J;
    public final mj.c G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.shadow, 4);
        sparseIntArray.put(R.id.image, 5);
        sparseIntArray.put(R.id.message, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public uj(@NonNull View view, h1.f fVar) {
        super(view, r3, r5, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, J);
        Button button = (Button) b02[1];
        Button button2 = (Button) b02[2];
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        this.H = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.G);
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
            this.I = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                bl.a aVar = this.E;
                if (aVar != null) {
                    z10 = true;
                }
                if (z10) {
                    aVar.f6850e.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        bl.a aVar2 = this.E;
        if (aVar2 != null) {
            z10 = true;
        }
        if (z10) {
            aVar2.f6849d.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.tj
    public final void n0(bl.a aVar) {
        this.E = aVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(207);
        f0();
    }
}
