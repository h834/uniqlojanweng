package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellProductFeatureItemBinding.java */
/* loaded from: classes2.dex */
public abstract class t9 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;
    public String E;
    public wl.i1 F;
    public Integer G;

    public t9(View view, ImageView imageView, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
    }

    public abstract void n0(Integer num);

    public abstract void o0(String str);

    public abstract void p0(wl.i1 i1Var);
}
