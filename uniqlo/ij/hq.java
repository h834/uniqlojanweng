package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: LayoutBottomSearchBarBindingImpl.java */
/* loaded from: classes2.dex */
public final class hq extends gq implements c.a {
    public static final SparseIntArray J;
    public final mj.c G;
    public final mj.c H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.search_icon, 3);
        sparseIntArray.put(R.id.search_hint, 4);
        sparseIntArray.put(R.id.search_bar_additional_buttons, 5);
        sparseIntArray.put(R.id.iq_icon, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hq(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, (Toolbar) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, J);
        ImageView imageView = (ImageView) b02[2];
        LinearLayout linearLayout = (LinearLayout) b02[1];
        this.I = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 2);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.G);
            this.D.setOnClickListener(this.H);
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

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                rk.d dVar = this.F;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.f29752y.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        rk.d dVar2 = this.F;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.f29751x.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.gq
    public final void n0(rk.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.I |= 1;
        }
        o(207);
        f0();
    }
}
