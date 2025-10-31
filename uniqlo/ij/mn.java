package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentProductBinding.java */
/* loaded from: classes2.dex */
public abstract class mn extends h1.v {
    public static final /* synthetic */ int P = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final CollapsingToolbarLayout D;

    @NonNull
    public final mw E;

    @NonNull
    public final RecyclerView F;

    @NonNull
    public final jv G;

    @NonNull
    public final ov H;

    @NonNull
    public final NestedScrollView I;

    @NonNull
    public final Toolbar J;

    @NonNull
    public final RecyclerView K;
    public wl.i1 L;
    public String M;
    public zl.u N;
    public zk.d O;

    public mn(Object obj, View view, AppBarLayout appBarLayout, CollapsingToolbarLayout collapsingToolbarLayout, mw mwVar, RecyclerView recyclerView, jv jvVar, ov ovVar, NestedScrollView nestedScrollView, Toolbar toolbar, RecyclerView recyclerView2) {
        super(4, view, obj);
        this.C = appBarLayout;
        this.D = collapsingToolbarLayout;
        this.E = mwVar;
        this.F = recyclerView;
        this.G = jvVar;
        this.H = ovVar;
        this.I = nestedScrollView;
        this.J = toolbar;
        this.K = recyclerView2;
    }

    public abstract void n0(String str);

    public abstract void o0(zl.u uVar);

    public abstract void p0(zk.d dVar);

    public abstract void q0(wl.i1 i1Var);
}
