package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;

/* compiled from: FragmentProductListTabBinding.java */
/* loaded from: classes2.dex */
public abstract class un extends h1.v {
    public static final /* synthetic */ int K = 0;

    @NonNull
    public final jv C;

    @NonNull
    public final ov D;

    @NonNull
    public final TabLayout E;

    @NonNull
    public final Toolbar F;

    @NonNull
    public final ViewPager G;
    public zl.k3 H;
    public zl.u I;
    public zk.d J;

    public un(Object obj, View view, jv jvVar, ov ovVar, TabLayout tabLayout, Toolbar toolbar, ViewPager viewPager) {
        super(2, view, obj);
        this.C = jvVar;
        this.D = ovVar;
        this.E = tabLayout;
        this.F = toolbar;
        this.G = viewPager;
    }

    public abstract void n0(zl.u uVar);

    public abstract void o0(zk.d dVar);

    public abstract void p0(zl.k3 k3Var);
}
