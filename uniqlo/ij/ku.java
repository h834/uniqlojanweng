package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: ViewCategoryBannerBinding.java */
/* loaded from: classes2.dex */
public abstract class ku extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final FrameLayout D;
    public zl.m1 E;
    public zl.a F;
    public Integer G;

    public ku(Object obj, View view, ImageView imageView, FrameLayout frameLayout) {
        super(0, view, obj);
        this.C = imageView;
        this.D = frameLayout;
    }

    public abstract void n0(Integer num);

    public abstract void o0(zl.a aVar);

    public abstract void p0(zl.m1 m1Var);
}
