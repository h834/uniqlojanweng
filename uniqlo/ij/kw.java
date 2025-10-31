package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: ViewProductListStoreInventoryBinding.java */
/* loaded from: classes2.dex */
public abstract class kw extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;
    public zl.m1 F;

    public kw(View view, ImageView imageView, TextView textView, TextView textView2, Object obj) {
        super(1, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
    }

    public abstract void n0(zl.m1 m1Var);
}
