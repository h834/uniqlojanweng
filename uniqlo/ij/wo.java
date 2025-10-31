package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: FragmentStoreListBinding.java */
/* loaded from: classes2.dex */
public abstract class wo extends h1.v {
    public static final /* synthetic */ int L = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final my D;

    @NonNull
    public final ow E;

    @NonNull
    public final RecyclerView F;

    @NonNull
    public final NestedScrollView G;

    @NonNull
    public final Toolbar H;
    public sm.d I;
    public pm.l0 J;
    public String K;

    public wo(Object obj, View view, AppBarLayout appBarLayout, my myVar, ow owVar, RecyclerView recyclerView, NestedScrollView nestedScrollView, Toolbar toolbar) {
        super(3, view, obj);
        this.C = appBarLayout;
        this.D = myVar;
        this.E = owVar;
        this.F = recyclerView;
        this.G = nestedScrollView;
        this.H = toolbar;
    }

    public abstract void n0(String str);

    public abstract void o0(sm.d dVar);

    public abstract void p0(pm.l0 l0Var);

    public abstract void q0(wl.i1 i1Var);
}
