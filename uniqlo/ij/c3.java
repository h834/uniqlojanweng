package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellFilterGroupBinding.java */
/* loaded from: classes2.dex */
public abstract class c3 extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final TextView F;
    public dm.w G;

    public c3(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        super(3, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = textView;
        this.F = textView2;
    }

    public abstract void n0(em.b bVar);

    public abstract void o0(dm.w wVar);
}
