package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellCouponSectionHeaderBinding.java */
/* loaded from: classes2.dex */
public abstract class u1 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final View F;
    public String G;
    public Integer H;
    public Integer I;
    public String J;

    public u1(View view, View view2, TextView textView, TextView textView2, TextView textView3, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = textView3;
        this.F = view2;
    }

    public abstract void n0(Integer num);

    public abstract void o0(String str);

    public abstract void p0(String str);

    public abstract void q0(Integer num);
}
