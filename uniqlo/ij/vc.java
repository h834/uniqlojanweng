package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: CellProductPlaceholderBinding.java */
/* loaded from: classes2.dex */
public abstract class vc extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final ImageView G;
    public String H;

    public vc(Object obj, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5) {
        super(0, view, obj);
        this.C = imageView;
        this.D = imageView2;
        this.E = imageView3;
        this.F = imageView4;
        this.G = imageView5;
    }

    public abstract void n0(String str);
}
