package ij;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ViewSearchHistoryBinding.java */
/* loaded from: classes2.dex */
public abstract class mx extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final ProgressBar F;

    @NonNull
    public final ox G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final RecyclerView J;
    public rk.d K;
    public dm.q L;

    public mx(Object obj, View view, TextView textView, RecyclerView recyclerView, ConstraintLayout constraintLayout, ProgressBar progressBar, ox oxVar, TextView textView2, TextView textView3, RecyclerView recyclerView2) {
        super(3, view, obj);
        this.C = textView;
        this.D = recyclerView;
        this.E = constraintLayout;
        this.F = progressBar;
        this.G = oxVar;
        this.H = textView2;
        this.I = textView3;
        this.J = recyclerView2;
    }

    public abstract void n0(rk.d dVar);

    public abstract void o0(dm.q qVar);
}
