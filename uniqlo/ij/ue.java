package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellRegionalPromotionItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class ue extends te {
    public long E;

    public ue(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.E = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0049, code lost:
    
        if (r12 != null) goto L29;
     */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        int i10;
        boolean z10;
        int i11;
        fk.i iVar;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        ek.q1 q1Var = this.D;
        long j11 = j10 & 5;
        boolean z11 = true;
        Integer num = null;
        int i12 = 0;
        if (j11 != 0) {
            if (q1Var != null) {
                iVar = q1Var.f13191d;
                str = q1Var.f13189b;
            } else {
                iVar = null;
                str = null;
            }
            if (q1Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j11 != 0) {
                if (z10) {
                    j10 |= 16;
                } else {
                    j10 |= 8;
                }
            }
            if (iVar != null) {
                i10 = iVar.getGravity();
            } else {
                i10 = 0;
            }
        } else {
            str = null;
            i10 = 0;
            z10 = false;
        }
        if ((16 & j10) != 0) {
            if (q1Var != null) {
                num = q1Var.f13190c;
            }
        }
        z11 = false;
        long j12 = j10 & 5;
        if (j12 != 0) {
            if (!z10) {
                z11 = false;
            }
            if (j12 != 0) {
                if (z11) {
                    j10 |= 64;
                } else {
                    j10 |= 32;
                }
            }
        } else {
            z11 = false;
        }
        if ((j10 & 64) != 0) {
            if (q1Var != null) {
                num = q1Var.f13190c;
            }
            i11 = j0.a.getColor(this.f15082e.getContext(), h1.v.h0(num));
        } else {
            i11 = 0;
        }
        long j13 = j10 & 5;
        if (j13 != 0) {
            if (!z11) {
                i11 = h1.v.I(this.C, R.color.text_primary_dark);
            }
            i12 = i11;
        }
        if (j13 != 0) {
            this.C.setGravity(i10);
            i1.i.c(this.C, str);
            this.C.setTextColor(i12);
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
            this.E = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.te
    public final void n0(ek.q1 q1Var) {
        this.D = q1Var;
        synchronized (this) {
            this.E |= 1;
        }
        o(157);
        f0();
    }

    @Override // ij.te
    public final void o0(wl.i1 i1Var) {
    }
}
