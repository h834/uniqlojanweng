package ij;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellSearchHistoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class af extends ze implements c.a {

    @NonNull
    public final ConstraintLayout I;

    @NonNull
    public final View J;
    public final mj.c K;
    public final mj.c L;
    public long M;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public af(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[4], (TextView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, null);
        this.M = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        View view2 = (View) b02[3];
        this.J = view2;
        view2.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 2);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        Boolean bool = this.H;
        em.g gVar = this.F;
        long j11 = 10 & j10;
        if (j11 != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        long j12 = 12 & j10;
        if (j12 != 0) {
            if (gVar != null) {
                str2 = gVar.f13330k;
                str = gVar.f13331l;
            } else {
                str = null;
                str2 = null;
            }
            z11 = !TextUtils.isEmpty(str);
        } else {
            z11 = false;
            str = null;
            str2 = null;
        }
        if ((j10 & 8) != 0) {
            this.C.setOnClickListener(this.K);
            this.I.setOnClickListener(this.L);
        }
        if (j11 != 0) {
            lj.b.w(this.J, z10, null, null);
        }
        if (j12 != 0) {
            i1.i.c(this.D, str2);
            i1.i.c(this.E, str);
            lj.b.w(this.E, z11, null, null);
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
        boolean z11 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                dm.q qVar = this.G;
                em.g gVar = this.F;
                if (qVar != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (gVar != null) {
                        z11 = true;
                    }
                    if (z11) {
                        qVar.f12073p.R(gVar.f13321a);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        dm.q qVar2 = this.G;
        em.g history = this.F;
        if (qVar2 != null) {
            z11 = true;
        }
        if (z11) {
            qVar2.getClass();
            Intrinsics.checkNotNullParameter(history, "history");
            qVar2.N.c(history);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ze
    public final void n0(em.g gVar) {
        this.F = gVar;
        synchronized (this) {
            this.M |= 4;
        }
        o(152);
        f0();
    }

    @Override // ij.ze
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.M |= 2;
        }
        o(164);
        f0();
    }

    @Override // ij.ze
    public final void p0(dm.q qVar) {
        this.G = qVar;
        synchronized (this) {
            this.M |= 1;
        }
        o(211);
        f0();
    }
}
