package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import com.fastretailing.design.widget.AutoFitRecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellStoreChangeSkuGroupBindingImpl.java */
/* loaded from: classes2.dex */
public final class mf extends lf {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.card_content, 4);
        sparseIntArray.put(R.id.title_border, 5);
        sparseIntArray.put(R.id.items_layout, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mf(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, H);
        TextView textView = (TextView) b02[2];
        TextView textView2 = (TextView) b02[1];
        AutoFitRecyclerView autoFitRecyclerView = (AutoFitRecyclerView) b02[3];
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((CardView) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        pm.e eVar = this.F;
        String str2 = null;
        if ((15 & j10) != 0) {
            if ((j10 & 13) != 0) {
                if (eVar != null) {
                    oVar2 = eVar.f27611d;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                    if ((j10 & 14) != 0) {
                        if (eVar != null) {
                            oVar = eVar.f27612e;
                        } else {
                            oVar = null;
                        }
                        k0(1, oVar);
                        if (oVar != null) {
                            str2 = oVar.f15070b;
                        }
                    }
                }
            }
            str = null;
            if ((j10 & 14) != 0) {
            }
        } else {
            str = null;
        }
        if ((14 & j10) != 0) {
            i1.i.c(this.C, str2);
        }
        if ((13 & j10) != 0) {
            i1.i.c(this.D, str);
        }
        if ((j10 & 8) != 0) {
            this.E.setHasFixedSize(false);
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
            this.G = 8L;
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
                this.G |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.G |= 1;
        }
        return true;
    }

    @Override // ij.lf
    public final void n0(pm.e eVar) {
        this.F = eVar;
        synchronized (this) {
            this.G |= 4;
        }
        o(207);
        f0();
    }
}
