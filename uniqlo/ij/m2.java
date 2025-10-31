package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellFavoriteSelectionBinding.java */
/* loaded from: classes2.dex */
public abstract class m2 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final RecyclerView E;
    public pk.c F;

    public m2(Object obj, View view, TextView textView, ImageView imageView, RecyclerView recyclerView) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = recyclerView;
    }

    public abstract void n0(pk.c cVar);

    public abstract void o0(pk.k kVar);
}
