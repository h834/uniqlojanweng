package ij;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;

/* compiled from: CellProductItemSimilarProductTheProductYouAreViewingBinding.java */
/* loaded from: classes2.dex */
public abstract class tb extends h1.v {
    public static final /* synthetic */ int T = 0;

    @NonNull
    public final AutoFitChipImagesView C;

    @NonNull
    public final CheckBox D;

    @NonNull
    public final TextView E;

    @NonNull
    public final FlagView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;

    @NonNull
    public final TextView L;

    @NonNull
    public final ImageView M;

    @NonNull
    public final TextView N;

    @NonNull
    public final PriceView O;

    @NonNull
    public final TextView P;

    @NonNull
    public final ConstraintLayout Q;
    public SimilarProductHorizontalScrollView.a R;
    public xl.j1 S;

    public tb(Object obj, View view, AutoFitChipImagesView autoFitChipImagesView, CheckBox checkBox, TextView textView, FlagView flagView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, TextView textView6, TextView textView7, ImageView imageView, TextView textView8, PriceView priceView, TextView textView9, ConstraintLayout constraintLayout) {
        super(1, view, obj);
        this.C = autoFitChipImagesView;
        this.D = checkBox;
        this.E = textView;
        this.F = flagView;
        this.G = textView2;
        this.H = textView3;
        this.I = textView4;
        this.J = textView5;
        this.K = textView6;
        this.L = textView7;
        this.M = imageView;
        this.N = textView8;
        this.O = priceView;
        this.P = textView9;
        this.Q = constraintLayout;
    }

    public abstract void n0(SimilarProductHorizontalScrollView.a aVar);

    public abstract void o0(xl.j1 j1Var);
}
