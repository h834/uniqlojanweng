package ij;

import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DialogFavoriteSelectionBinding.java */
/* loaded from: classes2.dex */
public abstract class jj extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final ow C;

    @NonNull
    public final Button D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final CoordinatorLayout H;
    public pk.k I;

    public jj(Object obj, View view, ow owVar, Button button, RecyclerView recyclerView, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, CoordinatorLayout coordinatorLayout) {
        super(2, view, obj);
        this.C = owVar;
        this.D = button;
        this.E = recyclerView;
        this.F = constraintLayout;
        this.G = constraintLayout2;
        this.H = coordinatorLayout;
    }

    public abstract void n0(pk.k kVar);
}
