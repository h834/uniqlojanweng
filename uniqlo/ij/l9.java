package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductCollectionItemBinding.java */
/* loaded from: classes2.dex */
public abstract class l9 extends h1.v {

    @NonNull
    public final RecyclerView C;
    public Boolean D;

    public l9(Object obj, View view, RecyclerView recyclerView) {
        super(0, view, obj);
        this.C = recyclerView;
    }

    public abstract void n0();

    public abstract void o0(Boolean bool);

    public abstract void p0(wl.i1 i1Var);
}
