package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import xl.t;

/* compiled from: CellProductBannerBinding.java */
/* loaded from: classes2.dex */
public abstract class z8 extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final ImageView D;
    public wl.i1 E;
    public t.b F;

    public z8(View view, ImageView imageView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = imageView;
    }

    public abstract void n0(t.b bVar);

    public abstract void o0(wl.i1 i1Var);
}
