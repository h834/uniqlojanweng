package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellAccountMenuItemWithSubTitleBinding.java */
/* loaded from: classes2.dex */
public abstract class c0 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final View G;
    public sj.f H;
    public sj.a I;
    public Boolean J;
    public Boolean K;

    public c0(View view, View view2, View view3, TextView textView, TextView textView2, ConstraintLayout constraintLayout, Object obj) {
        super(1, view, obj);
        this.C = view2;
        this.D = textView;
        this.E = textView2;
        this.F = constraintLayout;
        this.G = view3;
    }

    public abstract void n0(sj.a aVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(sj.f fVar);
}
