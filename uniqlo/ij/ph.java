package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellStyleHintAllFilterHeaderBinding.java */
/* loaded from: classes2.dex */
public abstract class ph extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;
    public wm.f F;

    public ph(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, TextView textView) {
        super(0, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = textView;
    }

    public abstract void n0(wm.f fVar);
}
