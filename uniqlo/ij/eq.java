package ij;

import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;

/* compiled from: LayoutBottomNavigationWithSearchBarBinding.java */
/* loaded from: classes2.dex */
public abstract class eq extends h1.v {

    @NonNull
    public final RelativeLayout C;

    @NonNull
    public final LinearLayout D;

    @NonNull
    public final gq E;

    @NonNull
    public final AppCompatCheckBox F;

    @NonNull
    public final AppCompatCheckBox G;

    @NonNull
    public final AppCompatCheckBox H;

    @NonNull
    public final ImageButton I;
    public rk.d J;

    public eq(Object obj, View view, RelativeLayout relativeLayout, LinearLayout linearLayout, gq gqVar, AppCompatCheckBox appCompatCheckBox, AppCompatCheckBox appCompatCheckBox2, AppCompatCheckBox appCompatCheckBox3, ImageButton imageButton) {
        super(2, view, obj);
        this.C = relativeLayout;
        this.D = linearLayout;
        this.E = gqVar;
        this.F = appCompatCheckBox;
        this.G = appCompatCheckBox2;
        this.H = appCompatCheckBox3;
        this.I = imageButton;
    }

    public abstract void n0(rk.d dVar);
}
