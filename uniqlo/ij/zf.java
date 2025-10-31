package ij;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: CellStoreDetailTextIconPlaceholderBinding.java */
/* loaded from: classes2.dex */
public abstract class zf extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;
    public Drawable E;

    public zf(Object obj, View view, ImageView imageView, ImageView imageView2) {
        super(0, view, obj);
        this.C = imageView;
        this.D = imageView2;
    }

    public abstract void n0(Drawable drawable);
}
