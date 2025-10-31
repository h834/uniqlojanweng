package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.google.android.material.tabs.TabLayout;

/* compiled from: FragmentChildCategoryBinding.java */
/* loaded from: classes2.dex */
public abstract class ql extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final TabLayout C;

    @NonNull
    public final ShimmerFrameLayout D;

    @NonNull
    public final ViewPager2 E;
    public ak.d F;

    public ql(Object obj, View view, TabLayout tabLayout, ShimmerFrameLayout shimmerFrameLayout, ViewPager2 viewPager2) {
        super(1, view, obj);
        this.C = tabLayout;
        this.D = shimmerFrameLayout;
        this.E = viewPager2;
    }

    public abstract void n0(ak.d dVar);
}
