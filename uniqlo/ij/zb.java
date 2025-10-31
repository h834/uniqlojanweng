package ij;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellProductItemStoreInventoriesBinding.java */
/* loaded from: classes2.dex */
public abstract class zb extends h1.v {

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final TextView D;

    @NonNull
    public final fc E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final hc G;

    @NonNull
    public final FrameLayout H;

    @NonNull
    public final Button I;
    public wl.i1 J;
    public Boolean K;

    public zb(Object obj, View view, FrameLayout frameLayout, TextView textView, fc fcVar, ConstraintLayout constraintLayout, hc hcVar, FrameLayout frameLayout2, Button button) {
        super(5, view, obj);
        this.C = frameLayout;
        this.D = textView;
        this.E = fcVar;
        this.F = constraintLayout;
        this.G = hcVar;
        this.H = frameLayout2;
        this.I = button;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(wl.i1 i1Var);
}
