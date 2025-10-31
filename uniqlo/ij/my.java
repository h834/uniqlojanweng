package ij;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: ViewStoreListProductBinding.java */
/* loaded from: classes2.dex */
public abstract class my extends h1.v {

    @NonNull
    public final Button C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final TextView G;
    public sm.d H;
    public String I;

    public my(Object obj, View view, Button button, TextView textView, TextView textView2, ImageView imageView, TextView textView3) {
        super(6, view, obj);
        this.C = button;
        this.D = textView;
        this.E = textView2;
        this.F = imageView;
        this.G = textView3;
    }

    public abstract void n0(String str);

    public abstract void o0(sm.d dVar);
}
