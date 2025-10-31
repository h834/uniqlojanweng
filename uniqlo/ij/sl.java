package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: FragmentChildCategoryContentBinding.java */
/* loaded from: classes2.dex */
public abstract class sl extends h1.v {
    public static final /* synthetic */ int E = 0;

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final RecyclerView D;

    public sl(Object obj, View view, ConstraintLayout constraintLayout, RecyclerView recyclerView) {
        super(0, view, obj);
        this.C = constraintLayout;
        this.D = recyclerView;
    }
}
