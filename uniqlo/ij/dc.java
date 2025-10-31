package ij;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellProductItemStoreInventoryStatusBinding.java */
/* loaded from: classes2.dex */
public abstract class dc extends h1.v {

    @NonNull
    public final Button C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final LinearLayout E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;
    public String I;
    public String J;
    public Drawable K;
    public View.OnClickListener L;
    public View.OnClickListener M;
    public View.OnClickListener N;
    public Boolean O;
    public Boolean P;

    public dc(Object obj, View view, Button button, ImageView imageView, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3) {
        super(0, view, obj);
        this.C = button;
        this.D = imageView;
        this.E = linearLayout;
        this.F = textView;
        this.G = textView2;
        this.H = textView3;
    }

    public abstract void n0(String str);

    public abstract void o0(Boolean bool);

    public abstract void p0(Drawable drawable);

    public abstract void q0(mj.c cVar);

    public abstract void r0(mj.c cVar);

    public abstract void s0(mj.c cVar);

    public abstract void t0(Boolean bool);

    public abstract void u0(String str);
}
