package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: ViewRankingListContainerBinding.java */
/* loaded from: classes2.dex */
public abstract class uw extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final SwipeRefreshLayout D;
    public zl.m1 E;
    public rk.d F;

    public uw(Object obj, View view, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout) {
        super(3, view, obj);
        this.C = recyclerView;
        this.D = swipeRefreshLayout;
    }

    public abstract void n0(rk.d dVar);

    public abstract void o0(zl.m1 m1Var);
}
