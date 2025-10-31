package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;

/* compiled from: CellStoreChangeSkuColorBinding.java */
/* loaded from: classes2.dex */
public abstract class jf extends h1.v {

    @NonNull
    public final AppCompatCheckBox C;

    @NonNull
    public final ImageView D;
    public pm.l E;
    public xl.d0 F;

    public jf(Object obj, View view, AppCompatCheckBox appCompatCheckBox, ImageView imageView) {
        super(1, view, obj);
        this.C = appCompatCheckBox;
        this.D = imageView;
    }

    public abstract void n0(xl.d0 d0Var);

    public abstract void o0(pm.l lVar);
}
