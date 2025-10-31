package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentSingleFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class oo extends h1.v {
    public static final /* synthetic */ int L = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final LinearLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ProgressBar F;

    @NonNull
    public final RecyclerView G;

    @NonNull
    public final TextView H;
    public dm.y I;
    public zl.m1 J;
    public em.b K;

    public oo(Object obj, View view, ImageView imageView, LinearLayout linearLayout, TextView textView, ProgressBar progressBar, RecyclerView recyclerView, TextView textView2) {
        super(2, view, obj);
        this.C = imageView;
        this.D = linearLayout;
        this.E = textView;
        this.F = progressBar;
        this.G = recyclerView;
        this.H = textView2;
    }

    public abstract void n0(zl.m1 m1Var);

    public abstract void o0(em.b bVar);

    public abstract void p0(dm.y yVar);
}
