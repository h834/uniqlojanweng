package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewHomeProductRecentlyViewedItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class yu extends xu implements c.a {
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
    public yu(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, (ImageView) r13[1], (TextView) r13[4]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, N);
        ChipImagesView chipImagesView = (ChipImagesView) b02[3];
        FavoriteCheckBox favoriteCheckBox = (FavoriteCheckBox) b02[2];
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
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        long j11 = 14 & j10;
        if ((15 & j10) != 0 && (j10 & 13) != 0) {
            k0(0, null);
        }
        if ((12 & j10) == 0) {
            if ((13 & j10) != 0) {
                i1.e.a(this.D, false);
            }
            if ((8 & j10) != 0) {
                this.D.setOnClickListener(this.K);
                this.J.setOnClickListener(this.L);
            }
            if ((j10 & 10) != 0) {
                FavoriteCheckBox.c(this.D, false);
            }
            if (j11 != 0) {
                PriceView.g(this.G, null, null, false, Boolean.FALSE, null, null, false, false);
                return;
            }
            return;
        }
        ChipImagesView.a(this.C, null, Boolean.TRUE, 3);
        throw null;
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
            this.M = 8L;
        }
        f0();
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
            this.M |= 1;
        }
        return true;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
