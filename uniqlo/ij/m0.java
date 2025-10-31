package ij;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

/* compiled from: CellBarcodeProductBinding.java */
/* loaded from: classes2.dex */
public abstract class m0 extends h1.v {

    @NonNull
    public final CardView C;

    @NonNull
    public final CheckBox D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final ImageView G;

    @NonNull
    public final TextView H;
    public wj.a I;
    public wj.y J;
    public String K;

    public m0(Object obj, View view, CardView cardView, CheckBox checkBox, TextView textView, TextView textView2, ImageView imageView, TextView textView3) {
        super(0, view, obj);
        this.C = cardView;
        this.D = checkBox;
        this.E = textView;
        this.F = textView2;
        this.G = imageView;
        this.H = textView3;
    }

    public abstract void n0(String str);

    public abstract void o0(wj.a aVar);

    public abstract void p0(wj.y yVar);
}
