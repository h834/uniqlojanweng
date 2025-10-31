package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: FragmentOrderStatusListBindingImpl.java */
/* loaded from: classes2.dex */
public final class hn extends gn {
    public static final v.f H;
    public static final SparseIntArray I;
    public final yv F;
    public long G;

    static {
        v.f fVar = new v.f(3);
        H = fVar;
        fVar.a(0, new int[]{1}, new int[]{R.layout.view_order_status_require_login}, new String[]{"view_order_status_require_login"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.order_status_list, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hn(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 3, H, I);
        this.G = -1L;
        yv yvVar = (yv) b02[1];
        this.F = yvVar;
        if (yvVar != null) {
            yvVar.f15088s = this;
        }
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        ql.i iVar = this.D;
        if ((j10 & 3) != 0) {
            this.F.n0(iVar);
        }
        this.F.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            if (this.F.X()) {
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
        this.F.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.gn
    public final void n0(ql.i iVar) {
        this.D = iVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(207);
        f0();
    }
}
