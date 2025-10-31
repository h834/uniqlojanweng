package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: RecommendationItemWidgetBinding.java */
/* loaded from: classes2.dex */
public abstract class pt extends h1.v {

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
    public xk.j L;
    public xl.p M;
    public String N;

    public pt(Object obj, View view, ChipImagesView chipImagesView, FavoriteCheckBox favoriteCheckBox, FlagView flagView, FlagView flagView2, TextView textView, PriceView priceView, ImageView imageView, TextView textView2, TextView textView3) {
        super(0, view, obj);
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

    public abstract void n0(String str);

    public abstract void o0(Boolean bool);

    public abstract void p0(xl.p pVar);

    public abstract void q0(xk.j jVar);
}
