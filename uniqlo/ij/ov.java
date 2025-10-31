package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;

/* compiled from: ViewLiveStationBannerBinding.java */
/* loaded from: classes2.dex */
public abstract class ov extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final ImageView F;

    @NonNull
    public final TextView G;
    public zk.d H;
    public zl.u I;
    public Integer J;

    public ov(View view, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, ConstraintLayout constraintLayout, Object obj) {
        super(1, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = imageView2;
        this.F = imageView3;
        this.G = textView;
    }

    public abstract void n0(zl.u uVar);

    public abstract void o0(Integer num);

    public abstract void p0(zk.d dVar);
}
