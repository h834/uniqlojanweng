package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentStoreDetailsBinding.java */
/* loaded from: classes2.dex */
public abstract class uo extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final CollapsingToolbarLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final View E;

    @NonNull
    public final zx F;

    @NonNull
    public final Toolbar G;
    public nm.j H;
    public xo.h I;

    public uo(Object obj, View view, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, View view2, zx zxVar, Toolbar toolbar) {
        super(5, view, obj);
        this.C = collapsingToolbarLayout;
        this.D = recyclerView;
        this.E = view2;
        this.F = zxVar;
        this.G = toolbar;
    }

    public abstract void n0(xo.h hVar);

    public abstract void o0(nm.j jVar);
}
