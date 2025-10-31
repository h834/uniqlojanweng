package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellProductPldBinding.java */
/* loaded from: classes2.dex */
public abstract class xc extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;
    public xl.t0 F;
    public wl.i1 G;
    public Boolean H;

    public xc(Object obj, View view, ImageView imageView, ImageView imageView2, TextView textView) {
        super(1, view, obj);
        this.C = imageView;
        this.D = imageView2;
        this.E = textView;
    }

    public abstract void n0(xl.t0 t0Var);

    public abstract void o0(Boolean bool);

    public abstract void p0(wl.i1 i1Var);
}
