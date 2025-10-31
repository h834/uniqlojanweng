package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellProductSimilarBindingImpl.java */
/* loaded from: classes2.dex */
public final class id extends hd {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.similarImage, 5);
        sparseIntArray.put(R.id.similarColorContainer, 6);
        sparseIntArray.put(R.id.similarPriceFlag, 7);
        sparseIntArray.put(R.id.similarFavoriteButton, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public id(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (TextView) r0[3], (RatingBar) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, H);
        PriceView priceView = (PriceView) b02[4];
        TextView textView = (TextView) b02[1];
        this.G = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        String str;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        long j11 = 3 & j10;
        if (j11 != 0) {
            f10 = h1.v.g0(null);
            str = this.E.getResources().getString(R.string.text_app_review_number_display, null);
        } else {
            f10 = 0.0f;
            str = null;
        }
        if ((j10 & 2) != 0) {
            PriceView priceView = this.C;
            PriceView.e(priceView, Integer.valueOf(h1.v.I(priceView, R.color.primary_black)), null, null);
        }
        if (j11 != 0) {
            i1.i.c(this.D, null);
            i1.i.c(this.E, str);
            RatingBar ratingBar = this.F;
            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
            if (f10 % 1 >= 0.5f) {
                ratingBar.setRating(((int) f10) + 0.5f);
            } else {
                ratingBar.setRating((int) f10);
            }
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
}
