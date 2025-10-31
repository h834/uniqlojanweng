package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreDetailNameBindingImpl.java */
/* loaded from: classes2.dex */
public final class sf extends rf {
    public long E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sf(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        h1.o<om.b> oVar;
        om.b bVar;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        nm.j jVar = this.D;
        long j11 = j10 & 7;
        String str = null;
        if (j11 != 0) {
            if (jVar != null) {
                oVar = jVar.f24530s;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                bVar = oVar.f15070b;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                str = bVar.T;
            }
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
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
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 1;
        }
        return true;
    }

    @Override // ij.rf
    public final void n0(nm.j jVar) {
        this.D = jVar;
        synchronized (this) {
            this.E |= 2;
        }
        o(211);
        f0();
    }
}
