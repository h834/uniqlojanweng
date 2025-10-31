package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: FragmentFavoriteProductListBinding.java */
/* loaded from: classes2.dex */
public abstract class yl extends h1.v {
    public static final /* synthetic */ int I = 0;

    @NonNull
    public final ow C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final SwipeRefreshLayout F;

    @NonNull
    public final TextView G;
    public mk.v H;

    public yl(Object obj, View view, ow owVar, ConstraintLayout constraintLayout, RecyclerView recyclerView, SwipeRefreshLayout swipeRefreshLayout, TextView textView) {
        super(6, view, obj);
        this.C = owVar;
        this.D = constraintLayout;
        this.E = recyclerView;
        this.F = swipeRefreshLayout;
        this.G = textView;
    }

    public abstract void n0(mk.v vVar);
}
