package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;

/* compiled from: CellListImageTextBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class j6 extends h1.v {

    @NonNull
    public final AppCompatTextView C;

    @NonNull
    public final VideoImageERWidget D;

    @NonNull
    public final AppCompatTextView E;
    public ek.j0 F;
    public boolean G;

    public j6(Object obj, View view, AppCompatTextView appCompatTextView, VideoImageERWidget videoImageERWidget, AppCompatTextView appCompatTextView2) {
        super(0, view, obj);
        this.C = appCompatTextView;
        this.D = videoImageERWidget;
        this.E = appCompatTextView2;
    }

    public abstract void n0(ek.j0 j0Var);

    public abstract void o0(boolean z10);
}
