package ij;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.widget.cmsER.AnnotationERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.ButtonERWidget;
import com.uniqlo.ja.catalogue.view.widget.cmsER.TextERWidget;

/* compiled from: PlpErMediaEnhancementCornerContentBinding.java */
/* loaded from: classes2.dex */
public abstract class us extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final AnnotationERWidget C;

    @NonNull
    public final ButtonERWidget D;

    @NonNull
    public final FrameLayout E;

    @NonNull
    public final TextERWidget F;
    public ek.w0 G;

    public us(Object obj, View view, AnnotationERWidget annotationERWidget, ButtonERWidget buttonERWidget, FrameLayout frameLayout, TextERWidget textERWidget) {
        super(0, view, obj);
        this.C = annotationERWidget;
        this.D = buttonERWidget;
        this.E = frameLayout;
        this.F = textERWidget;
    }

    public abstract void n0(ek.w0 w0Var);
}
