package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.uniqlo.ja.catalogue.view.mobile.product.ProductImageViewPager;
import com.uniqlo.ja.catalogue.view.widget.InfinitePagerTabLayout;
import com.uniqlo.ja.catalogue.view.widget.VerticalFlingLayout;

/* compiled from: FragmentProductImageBinding.java */
/* loaded from: classes2.dex */
public abstract class on extends h1.v {
    public static final /* synthetic */ int L = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final VerticalFlingLayout D;

    @NonNull
    public final ProductImageViewPager E;

    @NonNull
    public final InfinitePagerTabLayout F;

    @NonNull
    public final ImageView G;
    public Integer H;
    public Integer I;
    public yl.a J;
    public String K;

    public on(Object obj, View view, ImageView imageView, VerticalFlingLayout verticalFlingLayout, ProductImageViewPager productImageViewPager, InfinitePagerTabLayout infinitePagerTabLayout, ImageView imageView2) {
        super(3, view, obj);
        this.C = imageView;
        this.D = verticalFlingLayout;
        this.E = productImageViewPager;
        this.F = infinitePagerTabLayout;
        this.G = imageView2;
    }

    public abstract void n0(String str);

    public abstract void o0(Integer num);

    public abstract void p0(Integer num);

    public abstract void q0(yl.a aVar);
}
