package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellItemBulletTextBinding.java */
/* loaded from: classes2.dex */
public abstract class d6 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final View F;
    public String G;
    public wl.i1 H;
    public Boolean I;

    public d6(View view, View view2, View view3, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = view2;
        this.D = constraintLayout;
        this.E = textView;
        this.F = view3;
    }

    public abstract void n0(String str);

    public abstract void o0(Boolean bool);

    public abstract void p0(wl.i1 i1Var);
}
