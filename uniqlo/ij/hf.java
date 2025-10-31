package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreBinding.java */
/* loaded from: classes2.dex */
public abstract class hf extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final Button H;

    @NonNull
    public final ProgressBar I;

    @NonNull
    public final Button J;

    @NonNull
    public final TextView K;

    @NonNull
    public final TextView L;
    public qm.g M;
    public pm.l0 N;
    public Boolean O;
    public Boolean P;

    public hf(Object obj, View view, ImageView imageView, TextView textView, TextView textView2, ImageView imageView2, TextView textView3, Button button, ProgressBar progressBar, Button button2, TextView textView4, TextView textView5) {
        super(3, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = textView2;
        this.F = imageView2;
        this.G = textView3;
        this.H = button;
        this.I = progressBar;
        this.J = button2;
        this.K = textView4;
        this.L = textView5;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(qm.g gVar);

    public abstract void p0(Boolean bool);

    public abstract void q0(pm.l0 l0Var);
}
