package ij;

import android.graphics.drawable.ColorDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.b;
import mj.c;

/* compiled from: ViewWithdrawalFromAppMembershipBindingImpl.java */
/* loaded from: classes2.dex */
public final class ez extends dz implements b.a, c.a {
    public static final SparseIntArray K;
    public final mj.b G;
    public final mj.c H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.appdelete, 4);
        sparseIntArray.put(R.id.message, 5);
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ez(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, (Button) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, K);
        TextView textView = (TextView) b02[1];
        CheckBox checkBox = (CheckBox) b02[2];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ScrollView) b02[0]).setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.b(this, 2);
        this.H = new mj.c(this, 3);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        h1.n nVar;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        pj.g gVar = this.F;
        long j12 = j10 & 7;
        int i11 = 0;
        boolean z11 = false;
        if (j12 != 0) {
            if (gVar != null) {
                nVar = gVar.f27539t;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z11 = nVar.f15069b;
            }
            if (j12 != 0) {
                if (z11) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            Button button = this.E;
            if (z11) {
                i10 = R.color.primary_black;
            } else {
                i10 = R.color.tertiary_gray_150;
            }
            boolean z12 = z11;
            i11 = h1.v.I(button, i10);
            z10 = z12;
        } else {
            z10 = false;
        }
        if ((4 & j10) != 0) {
            this.C.setOnClickListener(this.I);
            i1.e.b(this.D, this.G, null);
            this.E.setOnClickListener(this.H);
        }
        if ((j10 & 7) != 0) {
            this.E.setBackground(new ColorDrawable(i11));
            this.E.setEnabled(z10);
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
        if (i10 != 1) {
            if (i10 == 3) {
                pj.g gVar = this.F;
                if (gVar != null) {
                    z10 = true;
                }
                if (z10) {
                    hj.j.t(gVar.f27536q, "membership", "click_button", "withdrawal", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    or.a.a(or.c.f(gVar.f27535p.M4(), pj.e.f27533a, new pj.f(gVar)), gVar.f29715i);
                    return;
                }
                return;
            }
            return;
        }
        pj.g gVar2 = this.F;
        if (gVar2 != null) {
            z10 = true;
        }
        if (z10) {
            gVar2.f27538s.c(an.o1.f1589a);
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

    @Override // mj.b.a
    public final void g(CompoundButton compoundButton, boolean z10) {
        boolean z11;
        pj.g gVar = this.F;
        if (gVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            gVar.f27539t.s(z10);
        }
    }

    @Override // ij.dz
    public final void n0(pj.g gVar) {
        this.F = gVar;
        synchronized (this) {
            this.J |= 2;
        }
        o(211);
        f0();
    }
}
