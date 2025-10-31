package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

/* compiled from: ViewMemberBarcodeCardBinding.java */
/* loaded from: classes2.dex */
public abstract class qv extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final CardView E;
    public gl.j F;
    public Integer G;
    public Integer H;
    public Boolean I;

    public qv(Object obj, View view, ImageView imageView, TextView textView, CardView cardView) {
        super(1, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = cardView;
    }

    public abstract void n0(Integer num);

    public abstract void o0(Integer num);

    public abstract void p0(Boolean bool);

    public abstract void q0(gl.j jVar);
}
