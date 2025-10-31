package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellBodyLayoutDataBindingImpl.java */
/* loaded from: classes2.dex */
public final class p0 extends o0 {
    public long E;

    public p0(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppCompatTextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.E = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        Integer num;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        ek.q1 q1Var = this.D;
        long j11 = j10 & 3;
        int i11 = 0;
        fk.i iVar = null;
        if (j11 != 0) {
            if (q1Var != null) {
                String str2 = q1Var.f13189b;
                fk.i iVar2 = q1Var.f13191d;
                num = q1Var.f13190c;
                str = str2;
                iVar = iVar2;
            } else {
                str = null;
                num = null;
            }
            if (iVar != null) {
                i11 = iVar.getGravity();
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h1.v.h0(num));
        } else {
            str = null;
            i10 = 0;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            this.C.setGravity(i11);
            this.C.setTextColor(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.o0
    public final void n0(ek.q1 q1Var) {
        this.D = q1Var;
        synchronized (this) {
            this.E |= 1;
        }
        o(103);
        f0();
    }
}
