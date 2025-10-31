package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: LayoutPlpMediaBannerErWithPriceBinding.java */
/* loaded from: classes2.dex */
public abstract class yr extends h1.v {
    public static final /* synthetic */ int S = 0;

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
    public Boolean L;
    public String M;
    public String N;
    public String O;
    public String P;
    public ek.t0 Q;
    public Integer R;

    public yr(Object obj, View view, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, TextView textView3, TextView textView4, PriceView priceView, TextView textView5, TextView textView6) {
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

    public abstract void p0(Boolean bool);

    public abstract void q0(ek.t0 t0Var);

    public abstract void r0(String str);

    public abstract void s0(String str);

    public abstract void t0(Integer num);
}
