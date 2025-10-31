package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;

/* compiled from: CellStoreChangeSkuSizeBinding.java */
/* loaded from: classes2.dex */
public abstract class pf extends h1.v {

    @NonNull
    public final AppCompatCheckBox C;

    @NonNull
    public final TextView D;
    public pm.l E;
    public xl.w0 F;

    public pf(Object obj, View view, AppCompatCheckBox appCompatCheckBox, TextView textView) {
        super(1, view, obj);
        this.C = appCompatCheckBox;
        this.D = textView;
    }

    public abstract void n0(xl.w0 w0Var);

    public abstract void o0(pm.l lVar);
}
