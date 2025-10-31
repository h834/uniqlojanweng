package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellMessageHistoryBinding.java */
/* loaded from: classes2.dex */
public abstract class w6 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;
    public kl.f H;
    public ll.d I;
    public String J;

    public w6(Object obj, View view, TextView textView, TextView textView2, ImageView imageView, TextView textView3, TextView textView4) {
        super(0, view, obj);
        this.C = textView;
        this.D = textView2;
        this.E = imageView;
        this.F = textView3;
        this.G = textView4;
    }

    public abstract void n0(String str);

    public abstract void o0(ll.d dVar);

    public abstract void p0(kl.f fVar);
}
