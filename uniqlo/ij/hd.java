package ij;

import android.view.View;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: CellProductSimilarBinding.java */
/* loaded from: classes2.dex */
public abstract class hd extends h1.v {

    @NonNull
    public final PriceView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final RatingBar F;

    public hd(Object obj, View view, PriceView priceView, TextView textView, TextView textView2, RatingBar ratingBar) {
        super(0, view, obj);
        this.C = priceView;
        this.D = textView;
        this.E = textView2;
        this.F = ratingBar;
    }
}
