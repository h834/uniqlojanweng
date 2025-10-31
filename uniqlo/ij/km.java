package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: FragmentMaintenanceModeBinding.java */
/* loaded from: classes2.dex */
public abstract class km extends h1.v {
    public static final /* synthetic */ int O = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final eu E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final ConstraintLayout H;

    @NonNull
    public final ProgressBar I;

    @NonNull
    public final TextView J;

    @NonNull
    public final ImageView K;
    public dl.h L;
    public Integer M;
    public Integer N;

    public km(Object obj, View view, ImageView imageView, TextView textView, eu euVar, TextView textView2, TextView textView3, ConstraintLayout constraintLayout, ProgressBar progressBar, TextView textView4, ImageView imageView2) {
        super(7, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = euVar;
        this.F = textView2;
        this.G = textView3;
        this.H = constraintLayout;
        this.I = progressBar;
        this.J = textView4;
        this.K = imageView2;
    }

    public abstract void n0(Integer num);

    public abstract void o0(Integer num);

    public abstract void p0(dl.h hVar);
}
