package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;

/* compiled from: CellProductCategorySearchBinding.java */
/* loaded from: classes2.dex */
public abstract class f9 extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final VideoImageERWidget E;

    @NonNull
    public final TextView F;
    public ak.d G;
    public ek.t H;
    public Boolean I;

    public f9(Object obj, View view, ConstraintLayout constraintLayout, ImageView imageView, VideoImageERWidget videoImageERWidget, TextView textView) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = imageView;
        this.E = videoImageERWidget;
        this.F = textView;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(ak.d dVar);
}
