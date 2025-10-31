package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductsTableView;

/* compiled from: CellProductItemSimilarProductsBinding.java */
/* loaded from: classes2.dex */
public abstract class vb extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final SimilarProductsTableView E;
    public wl.i1 F;

    public vb(Object obj, View view, TextView textView, ConstraintLayout constraintLayout, SimilarProductsTableView similarProductsTableView) {
        super(2, view, obj);
        this.C = textView;
        this.D = constraintLayout;
        this.E = similarProductsTableView;
    }

    public abstract void n0(wl.i1 i1Var);
}
