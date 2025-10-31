package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

/* compiled from: LayoutBottomSearchBarBinding.java */
/* loaded from: classes2.dex */
public abstract class gq extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final LinearLayout D;

    @NonNull
    public final Toolbar E;
    public rk.d F;

    public gq(Object obj, View view, ImageView imageView, LinearLayout linearLayout, Toolbar toolbar) {
        super(0, view, obj);
        this.C = imageView;
        this.D = linearLayout;
        this.E = toolbar;
    }

    public abstract void n0(rk.d dVar);
}
