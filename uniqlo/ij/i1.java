package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import kk.a;

/* compiled from: CellCouponBinding.java */
/* loaded from: classes2.dex */
public abstract class i1 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final TextView H;

    @NonNull
    public final ImageView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final ImageView K;

    @NonNull
    public final Button L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView N;
    public a.b O;
    public jk.w P;

    public i1(Object obj, View view, TextView textView, TextView textView2, TextView textView3, TextView textView4, ConstraintLayout constraintLayout, TextView textView5, ImageView imageView, TextView textView6, ImageView imageView2, Button button, TextView textView7, TextView textView8) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = textView3;
        this.F = textView4;
        this.G = constraintLayout;
        this.H = textView5;
        this.I = imageView;
        this.J = textView6;
        this.K = imageView2;
        this.L = button;
        this.M = textView7;
        this.N = textView8;
    }

    public abstract void n0(a.b bVar);

    public abstract void o0(jk.w wVar);
}
