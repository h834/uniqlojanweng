package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ViewProductListFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class gw extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final RecyclerView F;
    public zl.m1 G;

    public gw(Object obj, View view, TextView textView, TextView textView2, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(5, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = constraintLayout;
        this.F = recyclerView;
    }

    public abstract void n0(zl.m1 m1Var);
}
