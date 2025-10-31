package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellProductItemCommentHeaderBinding.java */
/* loaded from: classes2.dex */
public abstract class ra extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final LinearLayout F;

    @NonNull
    public final TextView G;

    @NonNull
    public final RatingBar H;

    @NonNull
    public final TextView I;
    public wl.i1 J;

    public ra(Object obj, View view, View view2, TextView textView, TextView textView2, LinearLayout linearLayout, TextView textView3, RatingBar ratingBar, TextView textView4) {
        super(5, view, obj);
        this.C = view2;
        this.D = textView;
        this.E = textView2;
        this.F = linearLayout;
        this.G = textView3;
        this.H = ratingBar;
        this.I = textView4;
    }

    public abstract void n0(wl.i1 i1Var);
}
