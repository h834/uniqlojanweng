package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;

/* compiled from: CellImagePlusTextHorizontalBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class x5 extends h1.v {

    @NonNull
    public final AppCompatTextView C;

    @NonNull
    public final AppCompatTextView D;

    @NonNull
    public final VideoImageERWidget E;

    @NonNull
    public final AppCompatTextView F;

    @NonNull
    public final AppCompatTextView G;
    public ek.j0 H;
    public boolean I;
    public zl.m1 J;

    public x5(Object obj, View view, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2, VideoImageERWidget videoImageERWidget, AppCompatTextView appCompatTextView3, AppCompatTextView appCompatTextView4) {
        super(0, view, obj);
        this.C = appCompatTextView;
        this.D = appCompatTextView2;
        this.E = videoImageERWidget;
        this.F = appCompatTextView3;
        this.G = appCompatTextView4;
    }

    public abstract void n0(ek.j0 j0Var);

    public abstract void o0(boolean z10);

    public abstract void p0(zl.m1 m1Var);
}
