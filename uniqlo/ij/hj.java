package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: DialogFavoriteActionMenuBinding.java */
/* loaded from: classes2.dex */
public abstract class hj extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final LinearLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final TextView E;
    public ok.d F;

    public hj(Object obj, View view, LinearLayout linearLayout, RecyclerView recyclerView, TextView textView) {
        super(2, view, obj);
        this.C = linearLayout;
        this.D = recyclerView;
        this.E = textView;
    }

    public abstract void n0(ok.d dVar);
}
