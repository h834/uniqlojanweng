package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellUserStylingListItemsBinding.java */
/* loaded from: classes2.dex */
public abstract class ji extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final Space G;

    @NonNull
    public final ConstraintLayout H;

    @NonNull
    public final TextView I;

    @NonNull
    public final TextView J;

    @NonNull
    public final Space K;
    public xl.s1 L;
    public vm.v M;

    public ji(Object obj, View view, TextView textView, TextView textView2, ImageView imageView, ImageView imageView2, Space space, ConstraintLayout constraintLayout, TextView textView3, TextView textView4, Space space2) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = imageView;
        this.F = imageView2;
        this.G = space;
        this.H = constraintLayout;
        this.I = textView3;
        this.J = textView4;
        this.K = space2;
    }

    public abstract void n0(xl.s1 s1Var);

    public abstract void o0(vm.v vVar);
}
