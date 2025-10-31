package ij;

import android.view.View;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;

/* compiled from: CellProductItemStoreInventoryBinding.java */
/* loaded from: classes2.dex */
public abstract class bc extends h1.v {

    @NonNull
    public final View C;

    @NonNull
    public final ProgressBar D;

    @NonNull
    public final dc E;
    public wl.i1 F;
    public xl.m1 G;

    public bc(Object obj, View view, View view2, ProgressBar progressBar, dc dcVar) {
        super(4, view, obj);
        this.C = view2;
        this.D = progressBar;
        this.E = dcVar;
    }

    public abstract void n0(xl.m1 m1Var);

    public abstract void o0(wl.i1 i1Var);
}
