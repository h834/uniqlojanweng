package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: CellProductItemPriceBinding.java */
/* loaded from: classes2.dex */
public abstract class pb extends h1.v {

    @NonNull
    public final FlagView C;

    @NonNull
    public final PriceView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final LinearLayout F;

    @NonNull
    public final TextView G;

    @NonNull
    public final RatingBar H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView J;
    public wl.i1 K;

    public pb(Object obj, View view, FlagView flagView, PriceView priceView, TextView textView, LinearLayout linearLayout, TextView textView2, RatingBar ratingBar, TextView textView3, TextView textView4) {
        super(13, view, obj);
        this.C = flagView;
        this.D = priceView;
        this.E = textView;
        this.F = linearLayout;
        this.G = textView2;
        this.H = ratingBar;
        this.I = textView3;
        this.J = textView4;
    }

    public abstract void n0(wl.i1 i1Var);
}
