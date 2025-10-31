package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellBottomLinkTextBinding.java */
/* loaded from: classes2.dex */
public abstract class s0 extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final TextView D;
    public String E;
    public Float F;
    public Boolean G;
    public ek.t H;
    public zl.m1 I;

    public s0(View view, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = textView;
    }

    public abstract void n0(Float f10);

    public abstract void o0(ek.t tVar);

    public abstract void p0(Boolean bool);

    public abstract void q0(String str);

    public abstract void r0(zl.m1 m1Var);
}
