package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductItemColorsBinding.java */
/* loaded from: classes2.dex */
public abstract class la extends h1.v {

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;
    public wl.i1 F;

    public la(Object obj, View view, RecyclerView recyclerView, TextView textView, TextView textView2) {
        super(2, view, obj);
        this.C = recyclerView;
        this.D = textView;
        this.E = textView2;
    }

    public abstract void n0(wl.i1 i1Var);
}
