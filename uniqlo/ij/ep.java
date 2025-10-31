package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentStyleHintAllFilterBinding.java */
/* loaded from: classes2.dex */
public abstract class ep extends h1.v {
    public static final /* synthetic */ int J = 0;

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
    public vm.f I;

    public ep(View view, Button button, ProgressBar progressBar, TextView textView, TextView textView2, ConstraintLayout constraintLayout, RecyclerView recyclerView, Object obj) {
        super(3, view, obj);
        this.C = button;
        this.D = textView;
        this.E = constraintLayout;
        this.F = textView2;
        this.G = progressBar;
        this.H = recyclerView;
    }

    public abstract void n0(vm.f fVar);
}
