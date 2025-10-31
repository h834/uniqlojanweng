package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.Pair;

/* compiled from: CellNewOnboardingFashionTasteHeaderItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class e8 extends d8 {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.fashionTasteSubList, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e8(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (RecyclerView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, H);
        this.G = -1L;
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        List<? extends Pair<String, ? extends List<pl.b>>> list;
        int i10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        ol.e eVar = this.E;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0) {
            if (eVar != null) {
                list = eVar.J;
            } else {
                list = null;
            }
            if (list != null) {
                i10 = list.size();
            } else {
                i10 = 0;
            }
            if (i10 > 1) {
                z10 = true;
            }
        }
        if (j11 != 0) {
            lj.b.w(this.D, z10, null, null);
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

    @Override // ij.d8
    public final void n0(ol.e eVar) {
        this.E = eVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(207);
        f0();
    }
}
