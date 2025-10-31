package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: TextErBindingImpl.java */
/* loaded from: classes2.dex */
public final class zt extends yt {
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zt(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        fk.i iVar;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        ek.q1 q1Var = this.E;
        long j11 = j10 & 3;
        int i11 = 0;
        Integer num = null;
        if (j11 != 0) {
            if (q1Var != null) {
                num = q1Var.f13190c;
                iVar = q1Var.f13191d;
                str = q1Var.f13189b;
            } else {
                iVar = null;
                str = null;
            }
            int h02 = h1.v.h0(num);
            if (iVar != null) {
                i11 = iVar.getGravity();
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
        } else {
            str = null;
            i10 = 0;
        }
        if (j11 != 0) {
            this.C.setGravity(i11);
            this.C.setTextColor(i10);
            i1.i.c(this.C, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.yt
    public final void n0(ek.q1 q1Var) {
        this.E = q1Var;
        synchronized (this) {
            this.G |= 1;
        }
        o(195);
        f0();
    }
}
