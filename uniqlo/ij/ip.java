package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentStyleHintSingleFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class ip extends h1.v {
    public static final /* synthetic */ int L = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final TextView F;

    @NonNull
    public final ProgressBar G;

    @NonNull
    public final RecyclerView H;

    @NonNull
    public final TextView I;
    public vm.f J;
    public wm.f K;

    public ip(Object obj, View view, Button button, TextView textView, ConstraintLayout constraintLayout, TextView textView2, ProgressBar progressBar, RecyclerView recyclerView, TextView textView3) {
        super(3, view, obj);
        this.C = button;
        this.D = textView;
        this.E = constraintLayout;
        this.F = textView2;
        this.G = progressBar;
        this.H = recyclerView;
        this.I = textView3;
    }

    public abstract void n0(wm.f fVar);

    public abstract void o0(vm.f fVar);
}
