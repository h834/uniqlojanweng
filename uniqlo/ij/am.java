package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: FragmentForceUpdateBinding.java */
/* loaded from: classes2.dex */
public abstract class am extends h1.v {
    public static final /* synthetic */ int O = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final eu E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final ProgressBar G;

    @NonNull
    public final TextView H;

    @NonNull
    public final TextView I;

    @NonNull
    public final Button J;

    @NonNull
    public final ImageView K;
    public qk.h L;
    public Integer M;
    public Integer N;

    public am(Object obj, View view, ImageView imageView, TextView textView, eu euVar, ConstraintLayout constraintLayout, ProgressBar progressBar, TextView textView2, TextView textView3, Button button, ImageView imageView2) {
        super(5, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = euVar;
        this.F = constraintLayout;
        this.G = progressBar;
        this.H = textView2;
        this.I = textView3;
        this.J = button;
        this.K = imageView2;
    }

    public abstract void n0(Integer num);

    public abstract void o0(Integer num);

    public abstract void p0(qk.h hVar);
}
