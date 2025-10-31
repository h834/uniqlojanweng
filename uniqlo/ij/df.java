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

/* compiled from: CellSetupProductionItemBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class df extends h1.v {

    @NonNull
    public final ChipImagesView C;

    @NonNull
    public final FavoriteButton D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final FlagView F;

    @NonNull
    public final FlagView G;

    @NonNull
    public final PriceView H;

    @NonNull
    public final ImageView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;
    public zl.m1 L;
    public xl.b0 M;
    public String N;
    public String O;

    public df(Object obj, View view, ChipImagesView chipImagesView, FavoriteButton favoriteButton, ConstraintLayout constraintLayout, FlagView flagView, FlagView flagView2, PriceView priceView, ImageView imageView, TextView textView, TextView textView2) {
        super(1, view, obj);
        this.C = chipImagesView;
        this.D = favoriteButton;
        this.E = constraintLayout;
        this.F = flagView;
        this.G = flagView2;
        this.H = priceView;
        this.I = imageView;
        this.J = textView;
        this.K = textView2;
    }

    public abstract void n0(String str);

    public abstract void o0(String str);

    public abstract void p0(xl.b0 b0Var);

    public abstract void q0(zl.m1 m1Var);
}
