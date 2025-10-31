package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;

/* compiled from: FragmentPermissionBinding.java */
/* loaded from: classes2.dex */
public abstract class in extends h1.v {
    public static final /* synthetic */ int K = 0;

    @NonNull
    public final Toolbar C;

    @NonNull
    public final TextView D;

    @NonNull
    public final ImageView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;
    public Boolean H;
    public sl.a I;
    public sl.d J;

    public in(Object obj, View view, Toolbar toolbar, TextView textView, ImageView imageView, TextView textView2, TextView textView3) {
        super(0, view, obj);
        this.C = toolbar;
        this.D = textView;
        this.E = imageView;
        this.F = textView2;
        this.G = textView3;
    }

    public abstract void n0(rk.d dVar);

    public abstract void o0(Boolean bool);

    public abstract void p0(sl.a aVar);

    public abstract void q0(sl.d dVar);
}
