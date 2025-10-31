package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DialogStoreListFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class tk extends h1.v {
    public static final /* synthetic */ int M = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final TextView D;

    @NonNull
    public final RecyclerView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final ConstraintLayout H;

    @NonNull
    public final ProgressBar I;

    @NonNull
    public final CoordinatorLayout J;

    @NonNull
    public final ConstraintLayout K;
    public pm.s L;

    public tk(View view, Button button, ProgressBar progressBar, TextView textView, TextView textView2, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, CoordinatorLayout coordinatorLayout, RecyclerView recyclerView, Object obj) {
        super(3, view, obj);
        this.C = button;
        this.D = textView;
        this.E = recyclerView;
        this.F = textView2;
        this.G = constraintLayout;
        this.H = constraintLayout2;
        this.I = progressBar;
        this.J = coordinatorLayout;
        this.K = constraintLayout3;
    }

    public abstract void n0(pm.s sVar);
}
