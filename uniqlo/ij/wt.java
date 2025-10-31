package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: SortPopupItemBinding.java */
/* loaded from: classes2.dex */
public abstract class wt extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;
    public String E;
    public Boolean F;
    public Boolean G;
    public zl.m1 H;
    public gk.w I;

    public wt(View view, ImageView imageView, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(Boolean bool);

    public abstract void p0(zl.m1 m1Var);

    public abstract void q0(String str);

    public abstract void r0(gk.w wVar);
}
