package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: DialogSelectableBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class ik extends hk {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.img_bar, 2);
        sparseIntArray.put(R.id.divider, 3);
        sparseIntArray.put(R.id.items, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ik(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) r0[4], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, H);
        this.G = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        String str = this.E;
        if ((j10 & 3) != 0) {
            i1.i.c(this.D, str);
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

    @Override // ij.hk
    public final void n0(String str) {
        this.E = str;
        synchronized (this) {
            this.G |= 1;
        }
        o(198);
        f0();
    }
}
