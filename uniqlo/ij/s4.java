package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.util.NestedScrollableHost;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellHomeMediaBannerVerticalLinkTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class s4 extends s {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.recycler_view, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s4(@NonNull View view, h1.f fVar) {
        super(fVar, view);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, D);
        this.C = -1L;
        ((NestedScrollableHost) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        synchronized (this) {
            this.C = 0L;
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.C != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.C = 1L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }
}
