package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

/* compiled from: CellStoremodeProductBinding.java */
/* loaded from: classes2.dex */
public abstract class nh extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final CardView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final ImageView H;

    @NonNull
    public final TextView I;
    public tl.a J;
    public tl.j K;

    public nh(Object obj, View view, TextView textView, CardView cardView, ImageView imageView, TextView textView2, TextView textView3, ImageView imageView2, TextView textView4) {
        super(0, view, obj);
        this.C = textView;
        this.D = cardView;
        this.E = imageView;
        this.F = textView2;
        this.G = textView3;
        this.H = imageView2;
        this.I = textView4;
    }

    public abstract void n0(tl.a aVar);

    public abstract void o0(tl.j jVar);
}
