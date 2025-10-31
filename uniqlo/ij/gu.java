package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

/* compiled from: ViewAppToolbarBinding.java */
/* loaded from: classes2.dex */
public abstract class gu extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final LinearLayout G;

    @NonNull
    public final Toolbar H;
    public View.OnClickListener I;
    public rk.u0 J;

    public gu(Object obj, View view, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2, LinearLayout linearLayout, Toolbar toolbar) {
        super(2, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
        this.F = imageView2;
        this.G = linearLayout;
        this.H = toolbar;
    }

    public abstract void n0(mj.c cVar);

    public abstract void o0(rk.u0 u0Var);
}
