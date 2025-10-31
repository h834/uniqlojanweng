package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

/* compiled from: CellCategoryLinkListBinding.java */
/* loaded from: classes2.dex */
public abstract class e1 extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;
    public ek.o0 F;
    public ak.d G;
    public ek.t H;

    public e1(View view, ImageView imageView, ImageView imageView2, TextView textView, Object obj) {
        super(0, view, obj);
        this.C = imageView;
        this.D = imageView2;
        this.E = textView;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(ek.o0 o0Var);

    public abstract void p0(ak.d dVar);
}
