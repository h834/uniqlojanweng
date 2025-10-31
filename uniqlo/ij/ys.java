package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: PlpHeaderBinding.java */
/* loaded from: classes2.dex */
public abstract class ys extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;
    public ek.x F;
    public zl.m1 G;
    public Boolean H;
    public Boolean I;

    public ys(View view, TextView textView, TextView textView2, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = textView2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(Boolean bool);

    public abstract void p0(ek.x xVar);

    public abstract void q0(zl.m1 m1Var);
}
