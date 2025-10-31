package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.viewpager2.widget.ViewPager2;

/* compiled from: FragmentProductListRecommendationBinding.java */
/* loaded from: classes2.dex */
public abstract class sn extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final TextView D;

    @NonNull
    public final Toolbar E;

    @NonNull
    public final ViewPager2 F;
    public zl.x3 G;

    public sn(Object obj, View view, FrameLayout frameLayout, TextView textView, Toolbar toolbar, ViewPager2 viewPager2) {
        super(2, view, obj);
        this.C = frameLayout;
        this.D = textView;
        this.E = toolbar;
        this.F = viewPager2;
    }

    public abstract void n0(zl.x3 x3Var);
}
