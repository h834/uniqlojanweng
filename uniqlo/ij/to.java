package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FragmentStickyBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class to extends so {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.imgLineBar, 2);
        sparseIntArray.put(R.id.sections, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public to(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2], (RecyclerView) r0[3], (LinearLayout) r0[0], (AppCompatTextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        String str = this.G;
        long j12 = j10 & 3;
        int i10 = 0;
        if (j12 != 0) {
            if (str != null) {
                z10 = str.isEmpty();
            } else {
                z10 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 8;
                } else {
                    j11 = 4;
                }
                j10 |= j11;
            }
            if (z10) {
                i10 = 8;
            }
        }
        if ((j10 & 3) != 0) {
            i1.i.c(this.F, str);
            this.F.setVisibility(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.so
    public final void n0(String str) {
        this.G = str;
        synchronized (this) {
            this.I |= 1;
        }
        o(198);
        f0();
    }
}
