package ij;

import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentStyleHintListBinding.java */
/* loaded from: classes2.dex */
public abstract class gp extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final CollapsingToolbarLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final LinearLayout E;

    @NonNull
    public final Toolbar F;
    public vm.i G;

    public gp(Object obj, View view, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, LinearLayout linearLayout, Toolbar toolbar) {
        super(1, view, obj);
        this.C = collapsingToolbarLayout;
        this.D = recyclerView;
        this.E = linearLayout;
        this.F = toolbar;
    }

    public abstract void n0(vm.i iVar);
}
