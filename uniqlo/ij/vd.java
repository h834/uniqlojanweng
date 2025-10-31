package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import xl.t;

/* compiled from: CellProductTitleItemBinding.java */
/* loaded from: classes2.dex */
public abstract class vd extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final TextView D;

    @NonNull
    public final TextView E;
    public t.d F;

    public vd(View view, TextView textView, TextView textView2, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = textView;
        this.E = textView2;
    }

    public abstract void n0(t.d dVar);
}
