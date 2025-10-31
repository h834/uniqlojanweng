package ij;

import android.text.SpannableString;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import em.e;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellFeatureSuggestionBindingImpl.java */
/* loaded from: classes2.dex */
public final class t2 extends s2 implements c.a {

    @NonNull
    public final ConstraintLayout F;
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.H = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        e.b bVar = this.D;
        dm.q qVar = this.E;
        long j11 = 7 & j10;
        SpannableString spannableString = null;
        if (j11 != 0) {
            if (bVar != null) {
                str = bVar.a();
            } else {
                str = null;
            }
            if (qVar != null) {
                spannableString = qVar.z(str);
            }
        }
        if ((j10 & 4) != 0) {
            this.F.setOnClickListener(this.G);
        }
        if (j11 != 0) {
            i1.i.c(this.C, spannableString);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        e.b suggestion = this.D;
        dm.q qVar = this.E;
        if (qVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            qVar.getClass();
            Intrinsics.checkNotNullParameter(suggestion, "suggestion");
            qVar.L.c(suggestion);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.s2
    public final void n0(e.b bVar) {
        this.D = bVar;
        synchronized (this) {
            this.H |= 1;
        }
        o(192);
        f0();
    }

    @Override // ij.s2
    public final void o0(dm.q qVar) {
        this.E = qVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(207);
        f0();
    }
}
