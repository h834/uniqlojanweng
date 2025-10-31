package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellFavoriteActionMenuBinding.java */
/* loaded from: classes2.dex */
public abstract class a2 extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final c2 E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final TextView G;
    public ok.d H;
    public ok.j I;

    public a2(Object obj, View view, ImageView imageView, ImageView imageView2, c2 c2Var, ImageView imageView3, TextView textView) {
        super(2, view, obj);
        this.C = imageView;
        this.D = imageView2;
        this.E = c2Var;
        this.F = imageView3;
        this.G = textView;
    }

    public abstract void n0();

    public abstract void o0(ok.j jVar);

    public abstract void p0(ok.d dVar);
}
