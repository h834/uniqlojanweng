package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: ViewHomeProductRecentlyViewedItemBinding.java */
/* loaded from: classes2.dex */
public abstract class xu extends h1.v {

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
    public final ImageView H;

    @NonNull
    public final TextView I;

    public xu(Object obj, View view, ChipImagesView chipImagesView, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, PriceView priceView, ImageView imageView, TextView textView) {
        super(1, view, obj);
        this.C = chipImagesView;
        this.D = favoriteCheckBox;
        this.E = flagView;
        this.F = flagView2;
        this.G = priceView;
        this.H = imageView;
        this.I = textView;
    }
}
