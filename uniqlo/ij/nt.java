package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: ProductRecommendationItemBinding.java */
/* loaded from: classes2.dex */
public abstract class nt extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final TextView E;
    public xk.j F;
    public String G;
    public Boolean H;
    public Boolean I;

    public nt(View view, TextView textView, TextView textView2, RecyclerView recyclerView, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = recyclerView;
        this.E = textView2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(xk.j jVar);

    public abstract void p0(Boolean bool);

    public abstract void q0(String str);

    public abstract void r0(Boolean bool);
}
