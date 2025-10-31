package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: LayoutProductListSearchByOtherBinding.java */
/* loaded from: classes2.dex */
public abstract class cs extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;
    public zl.m1 H;
    public boolean I;

    public cs(Object obj, View view, View view2, ImageView imageView, TextView textView, TextView textView2, TextView textView3) {
        super(1, view, obj);
        this.C = view2;
        this.D = imageView;
        this.E = textView;
        this.F = textView2;
        this.G = textView3;
    }

    public abstract void n0(zl.m1 m1Var);

    public abstract void o0(boolean z10);
}
