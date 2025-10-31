package ij;

import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import rj.a;

/* compiled from: FragmentReviewBindingImpl.java */
/* loaded from: classes2.dex */
public final class fo extends eo {
    public static final v.f L;
    public static final SparseIntArray M;
    public long K;

    static {
        v.f fVar = new v.f(8);
        L = fVar;
        fVar.a(1, new int[]{4}, new int[]{R.layout.view_review_rating}, new String[]{"view_review_rating"});
        fVar.a(2, new int[]{3}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 5);
        sparseIntArray.put(R.id.divider, 6);
        sparseIntArray.put(R.id.review_list, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fo(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, r6, r7, (RecyclerView) r0[7], (yw) r0[4], (Toolbar) r0[5]);
        Object[] b02 = h1.v.b0(fVar, view, 8, L, M);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        ow owVar = (ow) b02[3];
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) b02[2];
        this.K = -1L;
        this.C.setTag(null);
        ow owVar2 = this.D;
        if (owVar2 != null) {
            owVar2.f15088s = this;
        }
        this.E.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        yw ywVar = this.G;
        if (ywVar != null) {
            ywVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        a.b bVar;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        gm.l lVar = this.I;
        long j11 = 25 & j10;
        boolean z10 = false;
        if (j11 != 0) {
            if (lVar != null) {
                bVar = lVar.f29714f;
            } else {
                bVar = null;
            }
            k0(0, bVar);
            if (bVar != null) {
                z10 = bVar.f15069b;
            }
        }
        if (j11 != 0) {
            this.D.n0(Boolean.valueOf(z10));
        }
        if ((j10 & 24) != 0) {
            this.G.n0(lVar);
        }
        this.D.D();
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            if (this.D.X() || this.G.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 16L;
        }
        this.D.Z();
        this.G.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // ij.eo
    public final void n0(gm.l lVar) {
        this.I = lVar;
        synchronized (this) {
            this.K |= 8;
        }
        o(159);
        f0();
    }
}
