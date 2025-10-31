package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: CellProductItemNextModelItemBinding.java */
/* loaded from: classes2.dex */
public abstract class fb extends h1.v {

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
    public final ImageView H;

    @NonNull
    public final TextView I;
    public wl.i1 J;
    public xl.m0 K;
    public Boolean L;
    public String M;

    public fb(Object obj, View view, AutoFitChipImagesView autoFitChipImagesView, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, PriceView priceView, ImageView imageView, TextView textView) {
        super(0, view, obj);
        this.C = autoFitChipImagesView;
        this.D = favoriteCheckBox;
        this.E = flagView;
        this.F = flagView2;
        this.G = priceView;
        this.H = imageView;
        this.I = textView;
    }

    public abstract void n0(String str);

    public abstract void o0(Boolean bool);

    public abstract void p0(xl.m0 m0Var);

    public abstract void q0(wl.i1 i1Var);
}
