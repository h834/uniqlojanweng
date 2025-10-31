package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: ViewProductListSortBinding.java */
/* loaded from: classes2.dex */
public abstract class iw extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final View F;
    public zl.m1 G;

    public iw(Object obj, View view, ConstraintLayout constraintLayout, TextView textView, TextView textView2, View view2) {
        super(8, view, obj);
        this.C = constraintLayout;
        this.D = textView;
        this.E = textView2;
        this.F = view2;
    }

    public abstract void n0(zl.m1 m1Var);
}
