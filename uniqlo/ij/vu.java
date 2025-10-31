package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: ViewHomeProductCollectionItemBinding.java */
/* loaded from: classes2.dex */
public abstract class vu extends h1.v {

    @NonNull
    public final AutoFitChipImagesView C;

    @NonNull
    public final FavoriteButton D;

    @NonNull
    public final FlagView E;

    @NonNull
    public final FlagView F;

    @NonNull
    public final PriceView G;

    @NonNull
    public final ImageView H;

    @NonNull
    public final TextView I;

    public vu(Object obj, View view, AutoFitChipImagesView autoFitChipImagesView, FavoriteButton favoriteButton, FlagView flagView, FlagView flagView2, PriceView priceView, ImageView imageView, TextView textView) {
        super(0, view, obj);
        this.C = autoFitChipImagesView;
        this.D = favoriteButton;
        this.E = flagView;
        this.F = flagView2;
        this.G = priceView;
        this.H = imageView;
        this.I = textView;
    }
}
