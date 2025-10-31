package i9;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager.widget.ViewPager;
import com.ogaclejapan.smarttablayout.SmartTabLayout;

/* compiled from: LibPaymentFragmentOnboardingBinding.java */
/* loaded from: classes.dex */
public abstract class y1 extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final SmartTabLayout C;

    @NonNull
    public final Toolbar D;

    @NonNull
    public final ViewPager E;

    public y1(Object obj, View view, SmartTabLayout smartTabLayout, Toolbar toolbar, ViewPager viewPager) {
        super(0, view, obj);
        this.C = smartTabLayout;
        this.D = toolbar;
        this.E = viewPager;
    }

    public abstract void n0();
}
