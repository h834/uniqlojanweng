package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellCategoryHeaderDataBinding.java */
/* loaded from: classes2.dex */
public abstract class a1 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;
    public ek.x F;
    public ak.d G;
    public Boolean H;

    public a1(View view, TextView textView, TextView textView2, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = textView2;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(ek.x xVar);

    public abstract void q0(ak.d dVar);
}
