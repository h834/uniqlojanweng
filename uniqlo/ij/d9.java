package ij;

import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: CellProductCategoryItemBinding.java */
/* loaded from: classes2.dex */
public abstract class d9 extends h1.v {

    @NonNull
    public final ImageButton C;

    @NonNull
    public final RecyclerView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final RecyclerView F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final TextView H;
    public ak.d I;
    public ek.t J;

    public d9(Object obj, View view, ImageButton imageButton, RecyclerView recyclerView, ConstraintLayout constraintLayout, RecyclerView recyclerView2, ConstraintLayout constraintLayout2, TextView textView) {
        super(0, view, obj);
        this.C = imageButton;
        this.D = recyclerView;
        this.E = constraintLayout;
        this.F = recyclerView2;
        this.G = constraintLayout2;
        this.H = textView;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(ak.d dVar);
}
