package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreDetailTextIconBinding.java */
/* loaded from: classes2.dex */
public abstract class xf extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final View D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView F;
    public String G;
    public String H;
    public Integer I;
    public Runnable J;

    public xf(Object obj, View view, TextView textView, View view2, TextView textView2, ImageView imageView) {
        super(0, view, obj);
        this.C = textView;
        this.D = view2;
        this.E = textView2;
        this.F = imageView;
    }

    public abstract void n0(String str);

    public abstract void o0(String str);

    public abstract void p0(Integer num);

    public abstract void q0(androidx.activity.e eVar);
}
