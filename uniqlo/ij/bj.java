package ij;

import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.PriceView;

/* compiled from: DialogCartAddedCompleteBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class bj extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final Button C;

    @NonNull
    public final Button D;

    @NonNull
    public final TextView E;

    @NonNull
    public final PriceView F;

    @NonNull
    public final TextView G;
    public wl.m H;
    public wl.i1 I;

    public bj(Object obj, View view, Button button, Button button2, TextView textView, PriceView priceView, TextView textView2) {
        super(4, view, obj);
        this.C = button;
        this.D = button2;
        this.E = textView;
        this.F = priceView;
        this.G = textView2;
    }

    public abstract void n0(wl.i1 i1Var);

    public abstract void o0(wl.m mVar);
}
