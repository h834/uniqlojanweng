package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellFloatingTickerBinding.java */
/* loaded from: classes2.dex */
public abstract class i3 extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;
    public sk.s0 F;
    public rk.u0 G;

    public i3(View view, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = textView;
    }

    public abstract void n0(sk.s0 s0Var);

    public abstract void o0(rk.u0 u0Var);
}
