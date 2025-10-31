package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: DialogFavoriteActionMenuBindingImpl.java */
/* loaded from: classes2.dex */
public final class ij extends hj {
    public static final SparseIntArray I;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.title, 2);
        sparseIntArray.put(R.id.shadow, 3);
        sparseIntArray.put(R.id.favorites, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ij(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, I);
        LinearLayout linearLayout = (LinearLayout) b02[0];
        RecyclerView recyclerView = (RecyclerView) b02[4];
        TextView textView = (TextView) b02[1];
        this.H = -1L;
        this.C.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        int i11;
        h1.o<Integer> oVar;
        h1.o<Integer> oVar2;
        Integer num;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ok.d dVar = this.F;
        int i12 = 0;
        if ((15 & j10) != 0) {
            Integer num2 = null;
            if ((j10 & 13) != 0) {
                if (dVar != null) {
                    oVar2 = dVar.f25875w;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    num = oVar2.f15070b;
                } else {
                    num = null;
                }
                i11 = j0.a.getColor(this.f15082e.getContext(), h1.v.h0(num));
            } else {
                i11 = 0;
            }
            if ((j10 & 14) != 0) {
                if (dVar != null) {
                    oVar = dVar.f25874v;
                } else {
                    oVar = null;
                }
                k0(1, oVar);
                if (oVar != null) {
                    num2 = oVar.f15070b;
                }
                i12 = h1.v.h0(num2);
            }
            i10 = i12;
            i12 = i11;
        } else {
            i10 = 0;
        }
        if ((13 & j10) != 0) {
            this.E.setTextColor(i12);
        }
        if ((j10 & 14) != 0) {
            this.E.setText(i10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.hj
    public final void n0(ok.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.H |= 4;
        }
        o(211);
        f0();
    }
}
