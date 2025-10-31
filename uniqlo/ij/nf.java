package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;

/* compiled from: CellStoreChangeSkuLengthBinding.java */
/* loaded from: classes2.dex */
public abstract class nf extends h1.v {

    @NonNull
    public final AppCompatCheckBox C;

    @NonNull
    public final TextView D;
    public pm.l E;
    public xl.s0 F;

    public nf(Object obj, View view, AppCompatCheckBox appCompatCheckBox, TextView textView) {
        super(1, view, obj);
        this.C = appCompatCheckBox;
        this.D = textView;
    }

    public abstract void n0(xl.s0 s0Var);

    public abstract void o0(pm.l lVar);
}
