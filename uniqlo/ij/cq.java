package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: LayoutBottomNavigationBinding.java */
/* loaded from: classes2.dex */
public abstract class cq extends h1.v {

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final AppCompatCheckBox D;

    @NonNull
    public final AppCompatCheckBox E;

    @NonNull
    public final AppCompatCheckBox F;
    public rk.d G;

    public cq(Object obj, View view, ConstraintLayout constraintLayout, AppCompatCheckBox appCompatCheckBox, AppCompatCheckBox appCompatCheckBox2, AppCompatCheckBox appCompatCheckBox3) {
        super(1, view, obj);
        this.C = constraintLayout;
        this.D = appCompatCheckBox;
        this.E = appCompatCheckBox2;
        this.F = appCompatCheckBox3;
    }

    public abstract void n0(rk.d dVar);
}
