package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;

/* compiled from: FragmentMessageListBinding.java */
/* loaded from: classes2.dex */
public abstract class qm extends h1.v {
    public static final /* synthetic */ int K = 0;

    @NonNull
    public final ConstraintLayout C;

    @NonNull
    public final ViewPager D;

    @NonNull
    public final SmartTabLayout E;

    @NonNull
    public final TabLayout F;

    @NonNull
    public final Toolbar G;

    @NonNull
    public final ViewPager H;
    public kl.g I;
    public Boolean J;

    public qm(Object obj, View view, ConstraintLayout constraintLayout, ViewPager viewPager, SmartTabLayout smartTabLayout, TabLayout tabLayout, Toolbar toolbar, ViewPager viewPager2) {
        super(3, view, obj);
        this.C = constraintLayout;
        this.D = viewPager;
        this.E = smartTabLayout;
        this.F = tabLayout;
        this.G = toolbar;
        this.H = viewPager2;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(kl.g gVar);
}
