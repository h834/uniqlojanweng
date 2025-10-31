package ij;

import android.view.View;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellCartBinding.java */
/* loaded from: classes2.dex */
public abstract class u0 extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final TextView D;

    @NonNull
    public final Button E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final Spinner J;
    public yj.k K;
    public yj.l L;

    public u0(Object obj, View view, ConstraintLayout constraintLayout, TextView textView, Button button, TextView textView2, TextView textView3, TextView textView4, TextView textView5, Spinner spinner) {
        super(2, view, obj);
        this.C = constraintLayout;
        this.D = textView;
        this.E = button;
        this.F = textView2;
        this.G = textView3;
        this.H = textView4;
        this.I = textView5;
        this.J = spinner;
    }

    public abstract void n0(yj.l lVar);

    public abstract void o0(yj.k kVar);
}
