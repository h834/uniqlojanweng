package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellMessageHistoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class x6 extends w6 implements c.a {

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x6(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[3], (TextView) r0[4], (ImageView) r0[1], (TextView) r0[5], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, null);
        this.M = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        String str2;
        Long l10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        String str3 = this.J;
        ll.d dVar = this.I;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if (j12 != 0 && dVar != null) {
            str = dVar.f22568c;
            str2 = dVar.f22567b;
            l10 = dVar.f22572g;
            z10 = dVar.f22577m;
        } else {
            z10 = false;
            str = null;
            str2 = null;
            l10 = null;
        }
        if ((j10 & 8) != 0) {
            this.K.setOnClickListener(this.L);
        }
        if (j12 != 0) {
            i1.i.c(this.C, str);
            lj.b.e(this.D, l10);
            lj.b.w(this.F, z10, null, null);
            i1.i.c(this.G, str2);
        }
        if (j11 != 0) {
            lj.b.j(this.E, str3);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        String str;
        ll.d item = this.I;
        kl.f fVar = this.H;
        if (fVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            fVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            if (item.f22570e != null) {
                String str2 = item.f22566a;
                if (str2 != null) {
                    fVar.f21440p.C0(str2);
                }
                fVar.f21443s.c(item);
                Long l10 = item.f22573i;
                if (l10 != null) {
                    hj.j jVar = fVar.f21441q;
                    String valueOf = String.valueOf(l10);
                    ll.c cVar = item.f22574j;
                    if (cVar != null) {
                        str = cVar.getDeliveryIdType();
                    } else {
                        str = null;
                    }
                    hj.j.t(jVar, "message_box", "click_message", valueOf, null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, 917496);
                }
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.w6
    public final void n0(String str) {
        this.J = str;
        synchronized (this) {
            this.M |= 1;
        }
        o(67);
        f0();
    }

    @Override // ij.w6
    public final void o0(ll.d dVar) {
        this.I = dVar;
        synchronized (this) {
            this.M |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.w6
    public final void p0(kl.f fVar) {
        this.H = fVar;
        synchronized (this) {
            this.M |= 4;
        }
        o(207);
        f0();
    }
}
