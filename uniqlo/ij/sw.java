package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: ViewQueryRelaxationItemBinding.java */
/* loaded from: classes2.dex */
public abstract class sw extends h1.v {

    @NonNull
    public final AutoFitChipImagesView C;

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
    public zl.m1 J;
    public zl.g0 K;
    public String L;
    public Integer M;

    public sw(Object obj, View view, AutoFitChipImagesView autoFitChipImagesView, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, PriceView priceView, TextView textView, ImageView imageView) {
        super(1, view, obj);
        this.C = autoFitChipImagesView;
        this.D = favoriteCheckBox;
        this.E = flagView;
        this.F = flagView2;
        this.G = priceView;
        this.H = textView;
        this.I = imageView;
    }

    public abstract void n0(zl.g0 g0Var);

    public abstract void o0(zl.m1 m1Var);

    public abstract void p0(String str);

    public abstract void q0(Integer num);
}
