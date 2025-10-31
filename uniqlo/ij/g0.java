package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellAppSettingMenuItemBinding.java */
/* loaded from: classes2.dex */
public abstract class g0 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final View F;
    public uj.b G;
    public uj.a H;
    public Boolean I;
    public Boolean J;

    public g0(Object obj, View view, View view2, TextView textView, TextView textView2, View view3) {
        super(0, view, obj);
        this.C = view2;
        this.D = textView;
        this.E = textView2;
        this.F = view3;
    }

    public abstract void n0(uj.a aVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(uj.b bVar);
}
