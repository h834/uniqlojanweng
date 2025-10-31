package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellQueryRelaxationContentBinding.java */
/* loaded from: classes2.dex */
public abstract class de extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public Boolean G;

    public de(Object obj, View view, TextView textView, RecyclerView recyclerView, TextView textView2, TextView textView3) {
        super(0, view, obj);
        this.C = textView;
        this.D = recyclerView;
        this.E = textView2;
        this.F = textView3;
    }

    public abstract void n0(Boolean bool);
}
