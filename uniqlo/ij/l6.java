package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;

/* compiled from: CellListProdcutItemBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class l6 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final ChipImagesView E;

    @NonNull
    public final FavoriteButton F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final FlagView H;

    @NonNull
    public final FlagView I;

    @NonNull
    public final PriceView J;

    @NonNull
    public final RatingView K;

    @NonNull
    public final TextView L;
    public zl.m1 M;
    public xl.b0 N;
    public String O;
    public String P;
    public Boolean Q;

    public l6(Object obj, View view, TextView textView, ImageView imageView, ChipImagesView chipImagesView, FavoriteButton favoriteButton, ConstraintLayout constraintLayout, FlagView flagView, FlagView flagView2, PriceView priceView, RatingView ratingView, TextView textView2) {
        super(1, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = chipImagesView;
        this.F = favoriteButton;
        this.G = constraintLayout;
        this.H = flagView;
        this.I = flagView2;
        this.J = priceView;
        this.K = ratingView;
        this.L = textView2;
    }

    public abstract void n0(String str);

    public abstract void o0(String str);

    public abstract void p0(xl.b0 b0Var);

    public abstract void q0(Boolean bool);

    public abstract void r0(zl.m1 m1Var);
}
