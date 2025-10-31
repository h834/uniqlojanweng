package ij;

import am.e;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: CellFilterColorCheckboxBinding.java */
/* loaded from: classes2.dex */
public abstract class w2 extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final ImageView F;
    public e.a G;
    public h1.n H;

    public w2(Object obj, View view, View view2, TextView textView, ConstraintLayout constraintLayout, ImageView imageView) {
        super(1, view, obj);
        this.C = view2;
        this.D = textView;
        this.E = constraintLayout;
        this.F = imageView;
    }

    public abstract void n0(h1.n nVar);

    public abstract void o0(e.a aVar);
}
