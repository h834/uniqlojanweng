package ij;

import android.view.View;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: WebNavigationBinding.java */
/* loaded from: classes2.dex */
public abstract class fz extends h1.v {

    @NonNull
    public final ImageButton C;

    @NonNull
    public final ImageButton D;

    @NonNull
    public final ImageButton E;

    @NonNull
    public final ConstraintLayout F;
    public xm.m G;

    public fz(Object obj, View view, ImageButton imageButton, ImageButton imageButton2, ImageButton imageButton3, ConstraintLayout constraintLayout) {
        super(3, view, obj);
        this.C = imageButton;
        this.D = imageButton2;
        this.E = imageButton3;
        this.F = constraintLayout;
    }

    public abstract void n0(xm.m mVar);
}
