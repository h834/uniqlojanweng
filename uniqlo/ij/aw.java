package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: ViewPriceBinding.java */
/* loaded from: classes2.dex */
public abstract class aw extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public an.k1 G;

    public aw(View view, TextView textView, TextView textView2, TextView textView3, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = textView2;
        this.F = textView3;
    }

    public abstract void n0(an.k1 k1Var);
}
