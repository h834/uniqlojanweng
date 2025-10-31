package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;

/* compiled from: CellCategoryImagePlusTextBinding.java */
/* loaded from: classes2.dex */
public abstract class c1 extends h1.v {

    @NonNull
    public final TextView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final TextView E;

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final VideoImageERWidget G;
    public ek.j0 H;
    public String I;
    public ak.d J;
    public ek.t K;
    public Boolean L;
    public Boolean M;

    public c1(Object obj, View view, TextView textView, ImageView imageView, TextView textView2, ConstraintLayout constraintLayout, VideoImageERWidget videoImageERWidget) {
        super(0, view, obj);
        this.C = textView;
        this.D = imageView;
        this.E = textView2;
        this.F = constraintLayout;
        this.G = videoImageERWidget;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(String str);

    public abstract void p0(Boolean bool);

    public abstract void q0(Boolean bool);

    public abstract void r0(ek.j0 j0Var);

    public abstract void s0(ak.d dVar);
}
