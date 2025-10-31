package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: CellFilterExpandableBindingImpl.java */
/* loaded from: classes2.dex */
public final class z2 extends y2 {
    public static final SparseIntArray G;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.content, 1);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z2(@NonNull View view, h1.f fVar) {
        super(fVar, view, new h1.x((ViewStub) r0[1]), (ExpandableLayout) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, G);
        this.F = -1L;
        this.C.f15103d = this;
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        a1.g gVar;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        dm.w wVar = this.E;
        long j11 = j10 & 3;
        if (j11 != 0 && wVar != null) {
            gVar = wVar.f12105v;
        } else {
            gVar = null;
        }
        if (j11 != 0) {
            this.D.setOnExpansionUpdateListener(gVar);
        }
        h1.v vVar = this.C.f15101b;
        if (vVar != null) {
            vVar.D();
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.y2
    public final void n0(dm.w wVar) {
        this.E = wVar;
        synchronized (this) {
            this.F |= 1;
        }
        o(211);
        f0();
    }
}
