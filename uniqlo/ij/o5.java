package ij;

import android.content.res.Resources;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellHorizontalRulerItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class o5 extends n5 {
    public long E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public o5(@NonNull View view, h1.f fVar) {
        super(fVar, view, (View) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        fk.h hVar;
        int i10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        ek.z zVar = this.D;
        long j11 = j10 & 3;
        if (j11 != 0) {
            Resources resources = this.f15082e.getContext().getResources();
            if (zVar != null) {
                hVar = zVar.f13282a;
            } else {
                hVar = null;
            }
            if (hVar != null) {
                i10 = hVar.getHorizontalMargin();
            } else {
                i10 = 0;
            }
            if (resources != null) {
                f10 = resources.getDimension(i10);
                if (j11 == 0) {
                    lj.b.q(this.C, f10);
                    lj.b.o(this.C, f10);
                    return;
                }
                return;
            }
        }
        f10 = 0.0f;
        if (j11 == 0) {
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

    @Override // ij.n5
    public final void n0(ek.z zVar) {
        this.D = zVar;
        synchronized (this) {
            this.E |= 1;
        }
        o(59);
        f0();
    }
}
