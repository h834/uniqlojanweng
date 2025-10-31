package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DialogFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class lj extends h1.v {
    public static final /* synthetic */ int M = 0;

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final Button D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final TextView G;

    @NonNull
    public final ConstraintLayout H;

    @NonNull
    public final ProgressBar I;

    @NonNull
    public final RecyclerView J;

    @NonNull
    public final CoordinatorLayout K;
    public dm.y L;

    public lj(Object obj, View view, ConstraintLayout constraintLayout, Button button, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, ConstraintLayout constraintLayout3, ProgressBar progressBar, RecyclerView recyclerView, CoordinatorLayout coordinatorLayout) {
        super(3, view, obj);
        this.C = constraintLayout;
        this.D = button;
        this.E = textView;
        this.F = constraintLayout2;
        this.G = textView2;
        this.H = constraintLayout3;
        this.I = progressBar;
        this.J = recyclerView;
        this.K = coordinatorLayout;
    }

    public abstract void n0(dm.y yVar);
}
