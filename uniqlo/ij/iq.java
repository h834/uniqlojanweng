package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: LayoutButtonErViewBinding.java */
/* loaded from: classes2.dex */
public abstract class iq extends h1.v {
    public static final /* synthetic */ int I = 0;

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final TextView D;
    public ek.d E;
    public ek.t F;
    public zl.m1 G;
    public boolean H;

    public iq(View view, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = textView;
    }

    public abstract void n0(ek.d dVar);

    public abstract void o0(ek.t tVar);

    public abstract void p0(boolean z10);

    public abstract void q0(zl.m1 m1Var);
}
