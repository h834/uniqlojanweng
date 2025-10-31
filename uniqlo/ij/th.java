package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellStyleHintFilterColorBinding.java */
/* loaded from: classes2.dex */
public abstract class th extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final ImageView F;
    public wm.d G;
    public Boolean H;

    public th(Object obj, View view, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, ImageView imageView2) {
        super(0, view, obj);
        this.C = imageView;
        this.D = textView;
        this.E = constraintLayout;
        this.F = imageView2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(wm.d dVar);

    public abstract void p0(vm.f fVar);
}
