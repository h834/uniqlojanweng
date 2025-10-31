package ij;

import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* compiled from: FragmentHomeBinding.java */
/* loaded from: classes2.dex */
public abstract class cm extends h1.v {
    public static final /* synthetic */ int P = 0;

    @NonNull
    public final gu C;

    @NonNull
    public final FrameLayout D;

    @NonNull
    public final CoordinatorLayout E;

    @NonNull
    public final TabLayout F;

    @NonNull
    public final FrameLayout G;

    @NonNull
    public final qq H;

    @NonNull
    public final ViewPager2 I;

    @NonNull
    public final jv J;

    @NonNull
    public final ov K;

    @NonNull
    public final RecyclerView L;
    public rk.u0 M;
    public zl.u N;
    public zk.d O;

    public cm(Object obj, View view, gu guVar, FrameLayout frameLayout, CoordinatorLayout coordinatorLayout, TabLayout tabLayout, FrameLayout frameLayout2, qq qqVar, ViewPager2 viewPager2, jv jvVar, ov ovVar, RecyclerView recyclerView) {
        super(6, view, obj);
        this.C = guVar;
        this.D = frameLayout;
        this.E = coordinatorLayout;
        this.F = tabLayout;
        this.G = frameLayout2;
        this.H = qqVar;
        this.I = viewPager2;
        this.J = jvVar;
        this.K = ovVar;
        this.L = recyclerView;
    }

    public abstract void n0(zl.u uVar);

    public abstract void o0(zk.d dVar);

    public abstract void p0(rk.u0 u0Var);
}
