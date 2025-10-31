package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellFavoriteProductEmptyBinding.java */
/* loaded from: classes2.dex */
public abstract class i2 extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final LinearLayout E;
    public Boolean F;

    public i2(Object obj, View view, ImageView imageView, TextView textView, LinearLayout linearLayout) {
        super(0, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = linearLayout;
    }

    public abstract void n0(Boolean bool);
}
