package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.fastretailing.design.widget.EnhancedViewPager;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: FragmentFavoriteBinding.java */
/* loaded from: classes2.dex */
public abstract class wl extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final AppBarLayout C;

    @NonNull
    public final Toolbar D;

    @NonNull
    public final EnhancedViewPager E;

    public wl(Object obj, View view, AppBarLayout appBarLayout, Toolbar toolbar, EnhancedViewPager enhancedViewPager) {
        super(0, view, obj);
        this.C = appBarLayout;
        this.D = toolbar;
        this.E = enhancedViewPager;
    }
}
