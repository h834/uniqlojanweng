package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* compiled from: FragmentSearchContentsBinding.java */
/* loaded from: classes2.dex */
public abstract class io extends h1.v {
    public static final /* synthetic */ int W = 0;

    @NonNull
    public final LinearLayout C;

    @NonNull
    public final LinearLayout D;

    @NonNull
    public final FrameLayout E;

    @NonNull
    public final mx F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final gw H;

    @NonNull
    public final kw I;

    @NonNull
    public final iw J;

    @NonNull
    public final RecyclerView K;

    @NonNull
    public final LinearLayout L;

    @NonNull
    public final ConstraintLayout M;

    @NonNull
    public final FrameLayout N;

    @NonNull
    public final FrameLayout O;

    @NonNull
    public final RecyclerView P;

    @NonNull
    public final SwipeRefreshLayout Q;

    @NonNull
    public final TabLayout R;

    @NonNull
    public final ViewPager S;
    public dm.q T;
    public zl.n U;
    public rk.d V;

    public io(Object obj, View view, LinearLayout linearLayout, LinearLayout linearLayout2, FrameLayout frameLayout, mx mxVar, ConstraintLayout constraintLayout, gw gwVar, kw kwVar, iw iwVar, RecyclerView recyclerView, LinearLayout linearLayout3, ConstraintLayout constraintLayout2, FrameLayout frameLayout2, FrameLayout frameLayout3, RecyclerView recyclerView2, SwipeRefreshLayout swipeRefreshLayout, TabLayout tabLayout, ViewPager viewPager) {
        super(8, view, obj);
        this.C = linearLayout;
        this.D = linearLayout2;
        this.E = frameLayout;
        this.F = mxVar;
        this.G = constraintLayout;
        this.H = gwVar;
        this.I = kwVar;
        this.J = iwVar;
        this.K = recyclerView;
        this.L = linearLayout3;
        this.M = constraintLayout2;
        this.N = frameLayout2;
        this.O = frameLayout3;
        this.P = recyclerView2;
        this.Q = swipeRefreshLayout;
        this.R = tabLayout;
        this.S = viewPager;
    }

    public abstract void n0(rk.d dVar);

    public abstract void o0(zl.n nVar);

    public abstract void p0(dm.q qVar);
}
