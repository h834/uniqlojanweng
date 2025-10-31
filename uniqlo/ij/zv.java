package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewOrderStatusRequireLoginBindingImpl.java */
/* loaded from: classes2.dex */
public final class zv extends yv implements c.a {
    public static final SparseIntArray H;

    @NonNull
    public final ConstraintLayout E;
    public final mj.c F;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.order_status_message_textview, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zv(@NonNull View view, h1.f fVar) {
        super(view, r3, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, H);
        Button button = (Button) b02[1];
        this.G = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.E = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.n nVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        ql.i iVar = this.D;
        long j11 = 7 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (iVar != null) {
                nVar = iVar.f28547t;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
        }
        if (j11 != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.F);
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
            this.G = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ql.i iVar = this.D;
        if (iVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            iVar.F.c(an.o1.f1589a);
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
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.yv
    public final void n0(ql.i iVar) {
        this.D = iVar;
        synchronized (this) {
            this.G |= 2;
        }
        o(207);
        f0();
    }
}
