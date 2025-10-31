package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellProductItemUserStylingsBinding.java */
/* loaded from: classes2.dex */
public abstract class tc extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;
    public xl.s1 J;
    public xl.e1 K;
    public wl.i1 L;

    public tc(Object obj, View view, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TextView textView3, TextView textView4) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = imageView;
        this.F = imageView2;
        this.G = constraintLayout;
        this.H = textView3;
        this.I = textView4;
    }

    public abstract void n0(xl.s1 s1Var);

    public abstract void o0(xl.e1 e1Var);

    public abstract void p0(wl.i1 i1Var);
}
