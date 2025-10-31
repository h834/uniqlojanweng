package ij;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: LayoutNotificationWithBadgeBinding.java */
/* loaded from: classes2.dex */
public abstract class kr extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final View C;

    @NonNull
    public final ImageView D;
    public rk.d E;
    public Drawable F;

    public kr(Object obj, View view, View view2, ImageView imageView) {
        super(1, view, obj);
        this.C = view2;
        this.D = imageView;
    }

    public abstract void n0(Drawable drawable);

    public abstract void o0(rk.d dVar);
}
