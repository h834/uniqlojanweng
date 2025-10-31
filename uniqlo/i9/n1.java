package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import g9.h;
import kotlin.jvm.internal.Intrinsics;
import m9.b;

/* compiled from: LibPaymentFragmentCardDeactivateBindingImpl.java */
/* loaded from: classes.dex */
public final class n1 extends m1 implements b.a {
    public static final SparseIntArray K;
    public final m9.b H;
    public final m9.b I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.payment_introduction, 4);
        sparseIntArray.put(R.id.app_bar, 5);
        sparseIntArray.put(R.id.toolbar, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n1(@NonNull View view, h1.f fVar) {
        super(fVar, view, (Button) r0[2], (Button) r0[3], (Toolbar) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, K);
        this.J = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[1]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new m9.b(this, 1);
        this.I = new m9.b(this, 2);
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
            this.C.setOnClickListener(this.H);
            this.D.setOnClickListener(this.I);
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

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                p9.h hVar = this.F;
                if (hVar != null) {
                    z10 = true;
                }
                if (z10) {
                    hVar.getClass();
                    if (!aj.t.U()) {
                        hVar.u.c(y9.g.f36739a);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        p9.h hVar2 = this.F;
        if (hVar2 != null) {
            z10 = true;
        }
        if (z10) {
            hVar2.getClass();
            if (!aj.t.U()) {
                g9.h hVar3 = hVar2.f27256r;
                hVar3.c("UqpayDisable");
                h.a aVar = hVar3.f14694b;
                if (aVar != null) {
                    aVar.a("uniqlo_pay", "uniqlo_pay_suspension", "suspension");
                }
                dr.s o10 = hVar2.f27254p.y(n9.j.DISABLE).o(sr.a.f31337c);
                Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
                or.a.a(or.c.f(o10, new p9.f(hVar2), new p9.g(hVar2)), hVar2.f14664d);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.m1
    public final void n0(p9.h hVar) {
        this.F = hVar;
        synchronized (this) {
            this.J |= 1;
        }
        o(211);
        f0();
    }
}
