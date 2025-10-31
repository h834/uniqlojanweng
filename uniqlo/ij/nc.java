package ij;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductItemStyleHintViewBinding.java */
/* loaded from: classes2.dex */
public abstract class nc extends h1.v {

    @NonNull
    public final zh C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final RelativeLayout E;

    @NonNull
    public final RecyclerView F;
    public Boolean G;
    public wl.i1 H;

    public nc(Object obj, View view, zh zhVar, RecyclerView recyclerView, RelativeLayout relativeLayout, RecyclerView recyclerView2) {
        super(1, view, obj);
        this.C = zhVar;
        this.D = recyclerView;
        this.E = relativeLayout;
        this.F = recyclerView2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(wl.i1 i1Var);
}
