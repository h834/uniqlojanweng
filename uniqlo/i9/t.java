package i9;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import m9.b;

/* compiled from: LibPaymentCellBankSelectionBindingImpl.java */
/* loaded from: classes.dex */
public final class t extends s implements b.a {

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final View H;
    public final m9.b I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) b02[2];
        this.H = view2;
        view2.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new m9.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        Boolean bool = this.F;
        n9.d dVar = this.E;
        long j11 = 10 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j12 = 12 & j10;
        if (j12 != 0 && dVar != null) {
            str = dVar.f24310c;
        } else {
            str = null;
        }
        if ((j10 & 8) != 0) {
            this.G.setOnClickListener(this.I);
        }
        if (j11 != 0) {
            l9.c.a(this.H, z10, null, null);
        }
        if (j12 != 0) {
            i1.i.c(this.C, str);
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

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        u9.x0 x0Var = this.D;
        n9.d bank = this.E;
        if (x0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            x0Var.getClass();
            Intrinsics.checkNotNullParameter(bank, "bank");
            x0Var.f32462v.c(bank);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.s
    public final void n0(n9.d dVar) {
        this.E = dVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(10);
        f0();
    }

    @Override // i9.s
    public final void o0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.J |= 2;
        }
        o(167);
        f0();
    }

    @Override // i9.s
    public final void p0(u9.x0 x0Var) {
        this.D = x0Var;
        synchronized (this) {
            this.J |= 1;
        }
        o(211);
        f0();
    }
}
