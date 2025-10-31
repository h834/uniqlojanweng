package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductItemPldsBinding.java */
/* loaded from: classes2.dex */
public abstract class nb extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final RecyclerView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;
    public wl.i1 J;
    public Boolean K;

    public nb(Object obj, View view, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout, RecyclerView recyclerView, TextView textView4, TextView textView5) {
        super(8, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = textView3;
        this.F = constraintLayout;
        this.G = recyclerView;
        this.H = textView4;
        this.I = textView5;
    }

    public abstract void n0(wl.i1 i1Var);

    public abstract void o0(Boolean bool);
}
