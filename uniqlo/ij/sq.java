package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: LayoutMediaBannerBinding.java */
/* loaded from: classes2.dex */
public abstract class sq extends h1.v {
    public static final /* synthetic */ int U = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final PriceView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final TextView K;
    public rk.u0 L;
    public Boolean M;
    public String N;
    public String O;
    public String P;
    public String Q;
    public sk.m R;
    public sk.r0 S;
    public Integer T;

    public sq(Object obj, View view, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, TextView textView3, TextView textView4, PriceView priceView, TextView textView5, TextView textView6) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = imageView;
        this.F = imageView2;
        this.G = textView3;
        this.H = textView4;
        this.I = priceView;
        this.J = textView5;
        this.K = textView6;
    }

    public abstract void n0(String str);

    public abstract void o0(String str);

    public abstract void p0(sk.m mVar);

    public abstract void q0(Boolean bool);

    public abstract void r0(sk.r0 r0Var);

    public abstract void s0(String str);

    public abstract void t0(String str);

    public abstract void u0(Integer num);

    public abstract void v0(rk.u0 u0Var);
}
