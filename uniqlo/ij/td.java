package ij;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import xl.t;

/* compiled from: CellProductTickerBinding.java */
/* loaded from: classes2.dex */
public abstract class td extends h1.v {

    @NonNull
    public final ImageButton C;

    @NonNull
    public final ImageButton D;

    @NonNull
    public final TextView E;
    public wl.i1 F;
    public t.e G;
    public Boolean H;
    public Boolean I;

    public td(Object obj, View view, ImageButton imageButton, ImageButton imageButton2, TextView textView) {
        super(0, view, obj);
        this.C = imageButton;
        this.D = imageButton2;
        this.E = textView;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(Boolean bool);

    public abstract void p0(t.e eVar);

    public abstract void q0(wl.i1 i1Var);
}
