package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.ja.catalogue.view.widget.QuantityView;

/* compiled from: CellProductItemBasketBinding.java */
/* loaded from: classes2.dex */
public abstract class ja extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final TextView G;

    @NonNull
    public final ImageView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final QuantityView J;

    @NonNull
    public final TextView K;

    @NonNull
    public final ConstraintLayout L;

    @NonNull
    public final TextView M;

    @NonNull
    public final TextView N;
    public wl.i1 O;

    public ja(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, RecyclerView recyclerView, ConstraintLayout constraintLayout2, TextView textView, ImageView imageView2, TextView textView2, QuantityView quantityView, TextView textView3, ConstraintLayout constraintLayout3, TextView textView4, TextView textView5) {
        super(10, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = recyclerView;
        this.F = constraintLayout2;
        this.G = textView;
        this.H = imageView2;
        this.I = textView2;
        this.J = quantityView;
        this.K = textView3;
        this.L = constraintLayout3;
        this.M = textView4;
        this.N = textView5;
    }

    public abstract void n0(wl.i1 i1Var);
}
