package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import xl.t;

/* compiled from: CellProductImagePlusTextBinding.java */
/* loaded from: classes2.dex */
public abstract class x9 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final ConstraintLayout G;
    public wl.i1 H;
    public t.a I;

    public x9(Object obj, View view, TextView textView, TextView textView2, ImageView imageView, TextView textView3, ConstraintLayout constraintLayout) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = imageView;
        this.F = textView3;
        this.G = constraintLayout;
    }

    public abstract void n0(t.a aVar);

    public abstract void o0(wl.i1 i1Var);
}
