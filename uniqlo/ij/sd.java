package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import em.e;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductSuggestionBindingImpl.java */
/* loaded from: classes2.dex */
public final class sd extends rd implements c.a {

    @NonNull
    public final ConstraintLayout G;
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sd(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[2], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.I = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.G = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        e.c cVar = this.E;
        long j11 = 5 & j10;
        if (j11 != 0 && cVar != null) {
            str = cVar.h;
            str2 = cVar.f13310f;
        } else {
            str = null;
            str2 = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            i1.i.c(this.D, str2);
        }
        if ((j10 & 4) != 0) {
            this.G.setOnClickListener(this.H);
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
            this.I = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        e.c suggestion = this.E;
        dm.q qVar = this.F;
        if (qVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            qVar.getClass();
            Intrinsics.checkNotNullParameter(suggestion, "suggestion");
            qVar.J.c(suggestion);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.rd
    public final void n0(e.c cVar) {
        this.E = cVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(192);
        f0();
    }

    @Override // ij.rd
    public final void o0(dm.q qVar) {
        this.F = qVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
