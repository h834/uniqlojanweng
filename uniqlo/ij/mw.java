package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.InfinitePagerTabLayout;

/* compiled from: ViewProductTopImagesBinding.java */
/* loaded from: classes2.dex */
public abstract class mw extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final FavoriteButton D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final ViewPager F;

    @NonNull
    public final ImageView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final InfinitePagerTabLayout I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;

    @NonNull
    public final TextView L;

    @NonNull
    public final ConstraintLayout M;

    @NonNull
    public final TextView N;

    @NonNull
    public final TextView O;
    public wl.i1 P;
    public String Q;

    public mw(Object obj, View view, TextView textView, FavoriteButton favoriteButton, ConstraintLayout constraintLayout, ViewPager viewPager, ImageView imageView, TextView textView2, InfinitePagerTabLayout infinitePagerTabLayout, TextView textView3, TextView textView4, TextView textView5, ConstraintLayout constraintLayout2, TextView textView6, TextView textView7) {
        super(13, view, obj);
        this.C = textView;
        this.D = favoriteButton;
        this.E = constraintLayout;
        this.F = viewPager;
        this.G = imageView;
        this.H = textView2;
        this.I = infinitePagerTabLayout;
        this.J = textView3;
        this.K = textView4;
        this.L = textView5;
        this.M = constraintLayout2;
        this.N = textView6;
        this.O = textView7;
    }

    public abstract void n0(String str);

    public abstract void o0(wl.i1 i1Var);
}
