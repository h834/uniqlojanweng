package i9;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.appbar.AppBarLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;

/* compiled from: LibPaymentFragmentCardTabBinding.java */
/* loaded from: classes.dex */
public abstract class u1 extends h1.v {
    public static final /* synthetic */ int G = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final SmartTabLayout D;

    @NonNull
    public final Toolbar E;

    @NonNull
    public final ViewPager F;

    public u1(Object obj, View view, AppBarLayout appBarLayout, SmartTabLayout smartTabLayout, Toolbar toolbar, ViewPager viewPager) {
        super(0, view, obj);
        this.C = appBarLayout;
        this.D = smartTabLayout;
        this.E = toolbar;
        this.F = viewPager;
    }
}
