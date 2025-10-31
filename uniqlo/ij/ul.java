package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentCouponListBinding.java */
/* loaded from: classes2.dex */
public abstract class ul extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final ow C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final Toolbar E;
    public jk.w F;

    public ul(Object obj, View view, ow owVar, RecyclerView recyclerView, Toolbar toolbar) {
        super(3, view, obj);
        this.C = owVar;
        this.D = recyclerView;
        this.E = toolbar;
    }

    public abstract void n0(rk.d dVar);

    public abstract void o0(jk.w wVar);
}
