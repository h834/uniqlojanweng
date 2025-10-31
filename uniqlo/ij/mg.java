package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import net.cachapa.expandablelayout.ExpandableLayout;

/* compiled from: CellStoreListFilterGroupBinding.java */
/* loaded from: classes2.dex */
public abstract class mg extends h1.v {

    @NonNull
    public final CardView C;

    @NonNull
    public final h1.x D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final LinearLayout G;

    @NonNull
    public final ExpandableLayout H;
    public pm.o I;

    public mg(Object obj, View view, CardView cardView, h1.x xVar, TextView textView, TextView textView2, LinearLayout linearLayout, ExpandableLayout expandableLayout) {
        super(4, view, obj);
        this.C = cardView;
        this.D = xVar;
        this.E = textView;
        this.F = textView2;
        this.G = linearLayout;
        this.H = expandableLayout;
    }

    public abstract void n0(pm.o oVar);
}
