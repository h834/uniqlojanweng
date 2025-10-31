package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fastretailing.design.widget.AutoFitRecyclerView;

/* compiled from: CellStoreChangeSkuGroupBinding.java */
/* loaded from: classes2.dex */
public abstract class lf extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final AutoFitRecyclerView E;
    public pm.e F;

    public lf(Object obj, View view, TextView textView, TextView textView2, AutoFitRecyclerView autoFitRecyclerView) {
        super(2, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = autoFitRecyclerView;
    }

    public abstract void n0(pm.e eVar);
}
