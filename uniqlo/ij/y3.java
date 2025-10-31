package ij;

import android.view.View;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellHomeEmergencyBinding.java */
/* loaded from: classes2.dex */
public abstract class y3 extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final ImageButton D;
    public rk.u0 E;
    public sk.m F;

    public y3(Object obj, View view, ConstraintLayout constraintLayout, ImageButton imageButton) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = imageButton;
    }

    public abstract void n0(sk.m mVar);

    public abstract void o0(sk.p pVar);

    public abstract void p0(rk.u0 u0Var);
}
