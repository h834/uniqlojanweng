package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import em.e;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellCategorySuggestionBindingImpl.java */
/* loaded from: classes2.dex */
public final class h1 extends g1 implements c.a {

    @NonNull
    public final ConstraintLayout G;
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h1(@NonNull View view, h1.f fVar) {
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
        CharSequence charSequence;
        String str;
        CharSequence charSequence2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        e.a aVar = this.E;
        dm.q qVar = this.F;
        long j11 = 7 & j10;
        CharSequence charSequence3 = null;
        if (j11 != 0) {
            if (aVar != null) {
                str = aVar.h();
            } else {
                str = null;
            }
            if (qVar != null) {
                charSequence2 = dm.q.y(aVar);
            } else {
                charSequence2 = null;
            }
            if (qVar != null) {
                charSequence3 = qVar.z(str);
            }
            CharSequence charSequence4 = charSequence3;
            charSequence3 = charSequence2;
            charSequence = charSequence4;
        } else {
            charSequence = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, charSequence3);
            i1.i.c(this.D, charSequence);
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
        e.a suggestion = this.E;
        dm.q qVar = this.F;
        if (qVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            qVar.getClass();
            Intrinsics.checkNotNullParameter(suggestion, "suggestion");
            qVar.M.c(suggestion);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.g1
    public final void n0(e.a aVar) {
        this.E = aVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(192);
        f0();
    }

    @Override // ij.g1
    public final void o0(dm.q qVar) {
        this.F = qVar;
        synchronized (this) {
            this.I |= 2;
        }
        o(207);
        f0();
    }
}
