package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: CellFavoriteProductBinding.java */
/* loaded from: classes2.dex */
public abstract class g2 extends h1.v {

    @NonNull
    public final Button C;

    @NonNull
    public final Button D;

    @NonNull
    public final TextView E;

    @NonNull
    public final FavoriteButton F;

    @NonNull
    public final FlagView G;

    @NonNull
    public final FlagView H;

    @NonNull
    public final LinearLayout I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;

    @NonNull
    public final TextView L;

    @NonNull
    public final TextView M;

    @NonNull
    public final PriceView N;

    @NonNull
    public final ImageView O;

    @NonNull
    public final TextView P;

    @NonNull
    public final TextView Q;

    @NonNull
    public final TextView R;
    public mk.v S;
    public nk.b T;
    public String U;

    public g2(Object obj, View view, Button button, Button button2, TextView textView, FavoriteButton favoriteButton, FlagView flagView, FlagView flagView2, LinearLayout linearLayout, TextView textView2, TextView textView3, TextView textView4, TextView textView5, PriceView priceView, ImageView imageView, TextView textView6, TextView textView7, TextView textView8) {
        super(1, view, obj);
        this.C = button;
        this.D = button2;
        this.E = textView;
        this.F = favoriteButton;
        this.G = flagView;
        this.H = flagView2;
        this.I = linearLayout;
        this.J = textView2;
        this.K = textView3;
        this.L = textView4;
        this.M = textView5;
        this.N = priceView;
        this.O = imageView;
        this.P = textView6;
        this.Q = textView7;
        this.R = textView8;
    }

    public abstract void n0(String str);

    public abstract void o0(nk.b bVar);

    public abstract void p0(mk.v vVar);
}
