package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: ViewHomeNewRecommendationItemBinding.java */
/* loaded from: classes2.dex */
public abstract class tu extends h1.v {

    @NonNull
    public final ChipImagesView C;

    @NonNull
    public final FavoriteCheckBox D;

    @NonNull
    public final FlagView E;

    @NonNull
    public final FlagView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final PriceView H;

    @NonNull
    public final ImageView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;
    public wl.i1 L;
    public xl.p M;
    public Boolean N;
    public Boolean O;
    public Boolean P;
    public String Q;

    public tu(Object obj, View view, ChipImagesView chipImagesView, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, TextView textView, PriceView priceView, ImageView imageView, TextView textView2, TextView textView3) {
        super(1, view, obj);
        this.C = chipImagesView;
        this.D = favoriteCheckBox;
        this.E = flagView;
        this.F = flagView2;
        this.G = textView;
        this.H = priceView;
        this.I = imageView;
        this.J = textView2;
        this.K = textView3;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(String str);

    public abstract void p0(Boolean bool);

    public abstract void q0(Boolean bool);

    public abstract void r0(xl.p pVar);

    public abstract void s0(wl.i1 i1Var);
}
