package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductRecommendationBinding.java */
/* loaded from: classes2.dex */
public abstract class zc extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final TextView E;
    public wl.i1 F;
    public String G;
    public Boolean H;
    public Boolean I;
    public Boolean J;

    public zc(View view, TextView textView, TextView textView2, RecyclerView recyclerView, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = recyclerView;
        this.E = textView2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(wl.i1 i1Var);

    public abstract void p0(Boolean bool);

    public abstract void q0(String str);

    public abstract void r0(Boolean bool);
}
