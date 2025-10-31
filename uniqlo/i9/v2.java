package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: LibPaymentViewCardListLoadingBindingImpl.java */
/* loaded from: classes.dex */
public final class v2 extends u2 {
    public static final v.f H;
    public static final SparseIntArray I;
    public final g0 C;
    public final g0 D;
    public final g0 E;
    public final g0 F;
    public long G;

    static {
        v.f fVar = new v.f(7);
        H = fVar;
        fVar.a(0, new int[]{1, 2, 3, 4}, new int[]{R.layout.lib_payment_cell_card_list_placeholder, R.layout.lib_payment_cell_card_list_placeholder, R.layout.lib_payment_cell_card_list_placeholder, R.layout.lib_payment_cell_card_list_placeholder}, new String[]{"lib_payment_cell_card_list_placeholder", "lib_payment_cell_card_list_placeholder", "lib_payment_cell_card_list_placeholder", "lib_payment_cell_card_list_placeholder"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.border_top, 5);
        sparseIntArray.put(R.id.border, 6);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 7, H, I);
        this.G = -1L;
        g0 g0Var = (g0) b02[1];
        this.C = g0Var;
        if (g0Var != null) {
            g0Var.f15088s = this;
        }
        ((LinearLayout) b02[0]).setTag(null);
        g0 g0Var2 = (g0) b02[2];
        this.D = g0Var2;
        if (g0Var2 != null) {
            g0Var2.f15088s = this;
        }
        g0 g0Var3 = (g0) b02[3];
        this.E = g0Var3;
        if (g0Var3 != null) {
            g0Var3.f15088s = this;
        }
        g0 g0Var4 = (g0) b02[4];
        this.F = g0Var4;
        if (g0Var4 != null) {
            g0Var4.f15088s = this;
        }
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
        if ((j10 & 1) != 0) {
            this.C.n0(false);
            this.D.n0(true);
            this.E.n0(true);
            this.F.n0(false);
        }
        this.C.D();
        this.D.D();
        this.E.D();
        this.F.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            if (this.C.X() || this.D.X() || this.E.X() || this.F.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 1L;
        }
        this.C.Z();
        this.D.Z();
        this.E.Z();
        this.F.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
