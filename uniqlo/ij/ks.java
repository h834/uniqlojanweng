package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: LineUpImagePlusTextBinding.java */
/* loaded from: classes2.dex */
public abstract class ks extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;
    public ek.n0 F;
    public String G;
    public boolean H;
    public zl.c I;

    public ks(View view, ImageView imageView, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = imageView;
        this.E = textView;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(String str);

    public abstract void p0(boolean z10);

    public abstract void q0(ek.n0 n0Var);

    public abstract void r0(zl.c cVar);
}
