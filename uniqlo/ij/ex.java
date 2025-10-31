package ij;

import am.e;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.fastretailing.design.widget.rangeview.SimpleRangeView;

/* compiled from: ViewSearchFilterPriceBinding.java */
/* loaded from: classes2.dex */
public abstract class ex extends h1.v {

    @NonNull
    public final SimpleRangeView C;

    @NonNull
    public final RelativeLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;
    public e.d H;
    public e.d I;
    public an.s1 J;
    public String K;

    public ex(Object obj, View view, SimpleRangeView simpleRangeView, RelativeLayout relativeLayout, TextView textView, TextView textView2, TextView textView3) {
        super(0, view, obj);
        this.C = simpleRangeView;
        this.D = relativeLayout;
        this.E = textView;
        this.F = textView2;
        this.G = textView3;
    }

    public abstract void n0(e.d dVar);

    public abstract void o0(e.d dVar);

    public abstract void p0(String str);

    public abstract void q0(an.s1 s1Var);
}
