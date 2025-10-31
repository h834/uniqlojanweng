package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;

/* compiled from: LayoutProductCollectionLayoutDataBinding.java */
/* loaded from: classes2.dex */
public abstract class as extends h1.v {

    @NonNull
    public final RecyclerView C;

    @NonNull
    public final ShimmerFrameLayout D;

    @NonNull
    public final ShimmerFrameLayout E;
    public zl.m1 F;
    public Boolean G;

    public as(Object obj, View view, RecyclerView recyclerView, ShimmerFrameLayout shimmerFrameLayout, ShimmerFrameLayout shimmerFrameLayout2) {
        super(1, view, obj);
        this.C = recyclerView;
        this.D = shimmerFrameLayout;
        this.E = shimmerFrameLayout2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(zl.m1 m1Var);
}
