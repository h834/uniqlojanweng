package ij;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellCategoryBannerBinding.java */
/* loaded from: classes2.dex */
public abstract class y0 extends h1.v {

    @NonNull
    public final LinearLayout C;

    @NonNull
    public final RecyclerView D;
    public Integer E;

    public y0(Object obj, View view, LinearLayout linearLayout, RecyclerView recyclerView) {
        super(0, view, obj);
        this.C = linearLayout;
        this.D = recyclerView;
    }

    public abstract void n0(Integer num);
}
