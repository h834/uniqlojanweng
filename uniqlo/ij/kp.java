package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentStylingListBinding.java */
/* loaded from: classes2.dex */
public abstract class kp extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final CollapsingToolbarLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final Toolbar E;

    @NonNull
    public final TextView F;
    public vm.v G;

    public kp(Object obj, View view, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, Toolbar toolbar, TextView textView) {
        super(1, view, obj);
        this.C = collapsingToolbarLayout;
        this.D = recyclerView;
        this.E = toolbar;
        this.F = textView;
    }

    public abstract void n0(vm.v vVar);
}
