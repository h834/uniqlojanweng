package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentReviewBinding.java */
/* loaded from: classes2.dex */
public abstract class eo extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final ow D;

    @NonNull
    public final CollapsingToolbarLayout E;

    @NonNull
    public final RecyclerView F;

    @NonNull
    public final yw G;

    @NonNull
    public final Toolbar H;
    public gm.l I;

    public eo(Object obj, View view, AppBarLayout appBarLayout, ow owVar, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, yw ywVar, Toolbar toolbar) {
        super(3, view, obj);
        this.C = appBarLayout;
        this.D = owVar;
        this.E = collapsingToolbarLayout;
        this.F = recyclerView;
        this.G = ywVar;
        this.H = toolbar;
    }

    public abstract void n0(gm.l lVar);
}
