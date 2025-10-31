package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewHomeProductCollectionItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class wu extends vu implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final ConstraintLayout J;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.product_content_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wu(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, (ImageView) r13[1], (TextView) r13[4]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, N);
        AutoFitChipImagesView autoFitChipImagesView = (AutoFitChipImagesView) b02[3];
        FavoriteButton favoriteButton = (FavoriteButton) b02[2];
        FlagView flagView = (FlagView) b02[7];
        FlagView flagView2 = (FlagView) b02[5];
        PriceView priceView = (PriceView) b02[6];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.J = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 2);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        long j11 = 19 & j10;
        boolean z11 = false;
        if (j11 != 0 && (j10 & 18) != 0 && h1.v.i0(null)) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j12 = 20 & j10;
        if (j12 != 0) {
            z11 = h1.v.i0(Boolean.valueOf(true ^ h1.v.i0(null)));
        }
        if ((18 & j10) != 0) {
            this.C.setChipList(null);
            this.D.setFavorite(z10);
            FlagView.b(this.E, null, Boolean.TRUE);
            FlagView.b(this.F, null, Boolean.FALSE);
            PriceView.e(this.G, null, null, null);
            lj.b.l(this.H, null, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
            i1.i.c(this.I, null);
        }
        if ((j10 & 16) != 0) {
            lj.b.a(this.K, this.D);
            this.J.setOnClickListener(this.L);
        }
        if (j12 != 0) {
            lj.b.w(this.D, z11, null, null);
        }
        if (j11 != 0) {
            PriceView.g(this.G, null, null, false, Boolean.FALSE, null, null, false, false);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
