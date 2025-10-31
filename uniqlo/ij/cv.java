package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewHomeRecommendationItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class cv extends bv implements c.a {
    public static final SparseIntArray M;

    @NonNull
    public final ConstraintLayout I;
    public final mj.c J;
    public final mj.c K;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.product_content_container, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cv(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, r10, (ImageView) r0[1], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, M);
        FavoriteCheckBox favoriteCheckBox = (FavoriteCheckBox) b02[2];
        FlagView flagView = (FlagView) b02[6];
        FlagView flagView2 = (FlagView) b02[4];
        PriceView priceView = (PriceView) b02[5];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        this.K = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        if ((55 & j10) != 0) {
            z10 = h1.v.i0(null);
            if ((j10 & 53) != 0) {
                if (z10) {
                    j10 |= 128;
                } else {
                    j10 |= 64;
                }
            }
            if ((j10 & 54) != 0) {
                z11 = !z10;
            } else {
                z11 = false;
            }
        } else {
            z10 = false;
            z11 = false;
        }
        if ((j10 & 192) != 0) {
            if ((j10 & 64) != 0) {
                z12 = h1.v.i0(null);
            } else {
                z12 = false;
            }
            if ((j10 & 128) != 0) {
                k0(0, null);
            }
        } else {
            z12 = false;
        }
        long j11 = j10 & 53;
        if (j11 == 0 || z10) {
            z12 = false;
        }
        if (j11 != 0) {
            i1.e.a(this.C, z12);
        }
        if ((j10 & 32) != 0) {
            this.C.setOnClickListener(this.K);
            this.I.setOnClickListener(this.J);
        }
        if ((34 & j10) != 0) {
            FavoriteCheckBox.c(this.C, false);
        }
        if ((36 & j10) != 0) {
            FlagView.b(this.D, null, Boolean.TRUE);
            FlagView.b(this.E, null, Boolean.FALSE);
            PriceView.e(this.F, null, null, null);
            lj.b.l(this.G, null, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
            i1.i.c(this.H, null);
        }
        if ((j10 & 54) != 0) {
            PriceView.g(this.F, null, null, false, Boolean.valueOf(z11), null, null, false, false);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                return;
            } else {
                throw null;
            }
        }
        throw null;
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
            this.L |= 1;
        }
        return true;
    }
}
