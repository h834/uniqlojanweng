package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: ViewHomeRecommendationItemBinding.java */
/* loaded from: classes2.dex */
public abstract class bv extends h1.v {

    @NonNull
    public final FavoriteCheckBox C;

    @NonNull
    public final FlagView D;

    @NonNull
    public final FlagView E;

    @NonNull
    public final PriceView F;

    @NonNull
    public final ImageView G;

    @NonNull
    public final TextView H;

    public bv(Object obj, View view, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, PriceView priceView, ImageView imageView, TextView textView) {
        super(1, view, obj);
        this.C = favoriteCheckBox;
        this.D = flagView;
        this.E = flagView2;
        this.F = priceView;
        this.G = imageView;
        this.H = textView;
    }
}
