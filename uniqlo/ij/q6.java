package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellMemberItemBinding.java */
/* loaded from: classes2.dex */
public abstract class q6 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;
    public gl.c E;
    public gl.j F;
    public Boolean G;

    public q6(View view, View view2, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = view2;
        this.D = textView;
    }

    public abstract void n0(gl.c cVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(gl.j jVar);
}
