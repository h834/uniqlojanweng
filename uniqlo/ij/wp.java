package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.util.shiftindicator.HomeDotsIndicator;

/* compiled from: HomeMediaBannerVerticalPagerBinding.java */
/* loaded from: classes2.dex */
public abstract class wp extends h1.v {

    @NonNull
    public final HomeDotsIndicator C;

    @NonNull
    public final ProgressBar D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ViewPager2 F;

    public wp(Object obj, View view, HomeDotsIndicator homeDotsIndicator, ProgressBar progressBar, ImageView imageView, ViewPager2 viewPager2) {
        super(0, view, obj);
        this.C = homeDotsIndicator;
        this.D = progressBar;
        this.E = imageView;
        this.F = viewPager2;
    }

    public abstract void n0(rk.u0 u0Var);
}
