package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.ja.catalogue.util.shiftindicator.HorizontalDotsIndicator;

/* compiled from: PlpMediaCarouselListBinding.java */
/* loaded from: classes2.dex */
public abstract class ct extends h1.v {
    public static final /* synthetic */ int N = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final HorizontalDotsIndicator E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final ConstraintLayout G;

    @NonNull
    public final ConstraintLayout H;

    @NonNull
    public final ViewPager2 I;
    public Boolean J;
    public Boolean K;
    public Boolean L;
    public fk.d M;

    public ct(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, HorizontalDotsIndicator horizontalDotsIndicator, ImageView imageView2, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, ViewPager2 viewPager2) {
        super(0, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = horizontalDotsIndicator;
        this.F = imageView2;
        this.G = constraintLayout2;
        this.H = constraintLayout3;
        this.I = viewPager2;
    }

    public abstract void n0(fk.d dVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(Boolean bool);

    public abstract void q0(Boolean bool);
}
