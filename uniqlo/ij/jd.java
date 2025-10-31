package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellProductSizeBinding.java */
/* loaded from: classes2.dex */
public abstract class jd extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final TextView F;
    public xl.x0 G;
    public wl.i1 H;

    public jd(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, Object obj) {
        super(1, view, obj);
        this.C = imageView;
        this.D = imageView2;
        this.E = imageView3;
        this.F = textView;
    }

    public abstract void n0(xl.x0 x0Var);

    public abstract void o0();

    public abstract void p0(wl.i1 i1Var);
}
