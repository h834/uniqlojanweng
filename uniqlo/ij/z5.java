package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;

/* compiled from: CellImagePlusTextLineUpBinding.java */
/* loaded from: classes2.dex */
public abstract class z5 extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final VideoImageERWidget D;

    @NonNull
    public final TextView E;
    public Boolean F;

    public z5(Object obj, View view, ConstraintLayout constraintLayout, VideoImageERWidget videoImageERWidget, TextView textView) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = videoImageERWidget;
        this.E = textView;
    }

    public abstract void n0(Boolean bool);
}
