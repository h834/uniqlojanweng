package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;

/* compiled from: CellRankingProductBinding.java */
/* loaded from: classes2.dex */
public abstract class he extends h1.v {

    @NonNull
    public final ChipImagesView C;

    @NonNull
    public final FavoriteCheckBox D;

    @NonNull
    public final FlagView E;

    @NonNull
    public final FlagView F;

    @NonNull
    public final PriceView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final ImageView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;

    @NonNull
    public final TextView L;

    @NonNull
    public final RatingView M;
    public zl.g0 N;
    public zl.m1 O;
    public Integer P;
    public String Q;

    public he(Object obj, View view, ChipImagesView chipImagesView, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, PriceView priceView, TextView textView, ImageView imageView, TextView textView2, TextView textView3, TextView textView4, RatingView ratingView) {
        super(0, view, obj);
        this.C = chipImagesView;
        this.D = favoriteCheckBox;
        this.E = flagView;
        this.F = flagView2;
        this.G = priceView;
        this.H = textView;
        this.I = imageView;
        this.J = textView2;
        this.K = textView3;
        this.L = textView4;
        this.M = ratingView;
    }

    public abstract void n0(String str);

    public abstract void o0(zl.g0 g0Var);

    public abstract void p0(Integer num);

    public abstract void q0(zl.m1 m1Var);
}
