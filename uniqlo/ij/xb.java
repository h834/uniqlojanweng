package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductItemSizesBinding.java */
/* loaded from: classes2.dex */
public abstract class xb extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final LinearLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final RecyclerView G;
    public wl.i1 H;

    public xb(Object obj, View view, TextView textView, LinearLayout linearLayout, TextView textView2, TextView textView3, RecyclerView recyclerView) {
        super(8, view, obj);
        this.C = textView;
        this.D = linearLayout;
        this.E = textView2;
        this.F = textView3;
        this.G = recyclerView;
    }

    public abstract void n0(wl.i1 i1Var);
}
