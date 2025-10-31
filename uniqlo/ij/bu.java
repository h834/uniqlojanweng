package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewAccountLoggedOutBindingImpl.java */
/* loaded from: classes2.dex */
public final class bu extends au implements c.a {
    public static final SparseIntArray K;
    public final mj.c G;
    public final mj.c H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.user_benefit_image, 4);
        sparseIntArray.put(R.id.login_promote_text, 5);
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bu(@NonNull View view, h1.f fVar) {
        super(view, r6, r7, (TextView) r0[3], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, K);
        Button button = (Button) b02[1];
        Button button2 = (Button) b02[2];
        this.J = -1L;
        this.C.setTag(null);
        ((ScrollView) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 2);
        this.H = new mj.c(this, 3);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.I);
            this.D.setOnClickListener(this.G);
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
            this.J = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    sj.f fVar = this.F;
                    if (fVar != null) {
                        z10 = true;
                    }
                    if (z10) {
                        fVar.D.c(an.o1.f1589a);
                        return;
                    }
                    return;
                }
                return;
            }
            sj.f fVar2 = this.F;
            if (fVar2 != null) {
                z10 = true;
            }
            if (z10) {
                fVar2.f30856y.c(an.o1.f1589a);
                return;
            }
            return;
        }
        sj.f fVar3 = this.F;
        if (fVar3 != null) {
            z10 = true;
        }
        if (z10) {
            fVar3.f30855x.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.au
    public final void n0(sj.f fVar) {
        this.F = fVar;
        synchronized (this) {
            this.J |= 1;
        }
        o(211);
        f0();
    }
}
