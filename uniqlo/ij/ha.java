package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: CellProductItemAlterationBinding.java */
/* loaded from: classes2.dex */
public abstract class ha extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final PriceView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public wl.i1 G;

    public ha(Object obj, View view, TextView textView, PriceView priceView, TextView textView2, TextView textView3) {
        super(7, view, obj);
        this.C = textView;
        this.D = priceView;
        this.E = textView2;
        this.F = textView3;
    }

    public abstract void n0(wl.i1 i1Var);
}
