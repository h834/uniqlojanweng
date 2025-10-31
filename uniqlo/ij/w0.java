package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellCartFooterBinding.java */
/* loaded from: classes2.dex */
public abstract class w0 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final ConstraintLayout G;

    public w0(Object obj, View view, TextView textView, ConstraintLayout constraintLayout, TextView textView2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = textView2;
        this.F = constraintLayout2;
        this.G = constraintLayout3;
    }

    public abstract void n0(yj.k kVar);
}
