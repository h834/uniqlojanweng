package ij;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: FragmentBarcodeInputBinding.java */
/* loaded from: classes2.dex */
public abstract class gl extends h1.v {
    public static final /* synthetic */ int J = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final Toolbar D;

    @NonNull
    public final LinearLayout E;

    @NonNull
    public final EditText F;

    @NonNull
    public final ow G;

    @NonNull
    public final CoordinatorLayout H;
    public wj.e I;

    public gl(Object obj, View view, AppBarLayout appBarLayout, Toolbar toolbar, LinearLayout linearLayout, EditText editText, ow owVar, CoordinatorLayout coordinatorLayout) {
        super(4, view, obj);
        this.C = appBarLayout;
        this.D = toolbar;
        this.E = linearLayout;
        this.F = editText;
        this.G = owVar;
        this.H = coordinatorLayout;
    }

    public abstract void n0(wj.e eVar);
}
