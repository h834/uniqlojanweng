package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.CollapsingToolbarLayout;

/* compiled from: FragmentStyleBookListBinding.java */
/* loaded from: classes2.dex */
public abstract class cp extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final CollapsingToolbarLayout C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final Toolbar E;
    public vm.c F;

    public cp(Object obj, View view, CollapsingToolbarLayout collapsingToolbarLayout, RecyclerView recyclerView, Toolbar toolbar) {
        super(1, view, obj);
        this.C = collapsingToolbarLayout;
        this.D = recyclerView;
        this.E = toolbar;
    }

    public abstract void n0(vm.c cVar);
}
