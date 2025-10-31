package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: ViewProductListContainerBinding.java */
/* loaded from: classes2.dex */
public abstract class ew extends h1.v {
    public static final /* synthetic */ int Q = 0;

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final FrameLayout D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final RecyclerView F;

    @NonNull
    public final ProgressBar G;

    @NonNull
    public final FrameLayout H;

    @NonNull
    public final FrameLayout I;

    @NonNull
    public final FrameLayout J;

    @NonNull
    public final LinearLayout K;

    @NonNull
    public final LinearLayout L;

    @NonNull
    public final SwipeRefreshLayout M;

    @NonNull
    public final SwipeRefreshLayout N;
    public zl.m1 O;
    public rk.d P;

    public ew(Object obj, View view, FrameLayout frameLayout, FrameLayout frameLayout2, RecyclerView recyclerView, RecyclerView recyclerView2, ProgressBar progressBar, FrameLayout frameLayout3, FrameLayout frameLayout4, FrameLayout frameLayout5, LinearLayout linearLayout, LinearLayout linearLayout2, SwipeRefreshLayout swipeRefreshLayout, SwipeRefreshLayout swipeRefreshLayout2) {
        super(3, view, obj);
        this.C = frameLayout;
        this.D = frameLayout2;
        this.E = recyclerView;
        this.F = recyclerView2;
        this.G = progressBar;
        this.H = frameLayout3;
        this.I = frameLayout4;
        this.J = frameLayout5;
        this.K = linearLayout;
        this.L = linearLayout2;
        this.M = swipeRefreshLayout;
        this.N = swipeRefreshLayout2;
    }

    public abstract void n0(rk.d dVar);

    public abstract void o0(zl.m1 m1Var);
}
