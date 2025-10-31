package ij;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import i1.i;
import lj.b;

/* compiled from: ViewSearchToolbarBinding.java */
/* loaded from: classes2.dex */
public abstract class qx extends h1.v {

    @NonNull
    public final ImageButton C;

    @NonNull
    public final EditText D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final LinearLayout F;
    public String G;
    public Boolean H;
    public i.c I;
    public View.OnFocusChangeListener J;
    public View.OnClickListener K;
    public b.a L;
    public View.OnClickListener M;
    public Boolean N;
    public View.OnClickListener O;
    public dm.o P;

    public qx(Object obj, View view, ImageButton imageButton, EditText editText, ImageView imageView, LinearLayout linearLayout) {
        super(1, view, obj);
        this.C = imageButton;
        this.D = editText;
        this.E = imageView;
        this.F = linearLayout;
    }

    public abstract void n0(mj.c cVar);

    public abstract void o0(mj.d dVar);

    public abstract void p0(mj.c cVar);

    public abstract void q0(mj.e eVar);

    public abstract void r0(mj.k kVar);

    public abstract void s0(mj.c cVar);

    public abstract void t0(String str);

    public abstract void u0(Boolean bool);

    public abstract void v0(dm.o oVar);

    public abstract void w0(Boolean bool);
}
