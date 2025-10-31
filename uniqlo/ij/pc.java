package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductItemStylingViewBinding.java */
/* loaded from: classes2.dex */
public abstract class pc extends h1.v {

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final TextView D;
    public xl.d1 E;
    public xl.e1 F;
    public wl.i1 G;

    public pc(Object obj, View view, RecyclerView recyclerView, TextView textView) {
        super(0, view, obj);
        this.C = recyclerView;
        this.D = textView;
    }

    public abstract void n0(xl.d1 d1Var);

    public abstract void o0(xl.e1 e1Var);

    public abstract void p0(wl.i1 i1Var);
}
