package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.tabs.TabLayout;

/* compiled from: FragmentRankingListTabBinding.java */
/* loaded from: classes2.dex */
public abstract class ao extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final TabLayout D;

    @NonNull
    public final TextView E;

    @NonNull
    public final Toolbar F;

    @NonNull
    public final ViewPager G;

    public ao(Object obj, View view, AppBarLayout appBarLayout, TabLayout tabLayout, TextView textView, Toolbar toolbar, ViewPager viewPager) {
        super(0, view, obj);
        this.C = appBarLayout;
        this.D = tabLayout;
        this.E = textView;
        this.F = toolbar;
        this.G = viewPager;
    }
}
