package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;

/* compiled from: PlpMediaBannerBinding.java */
/* loaded from: classes2.dex */
public abstract class at extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final ConstraintLayout E;

    @NonNull
    public final PlayerView F;
    public String G;

    public at(Object obj, View view, FrameLayout frameLayout, ImageView imageView, ConstraintLayout constraintLayout, PlayerView playerView) {
        super(0, view, obj);
        this.C = frameLayout;
        this.D = imageView;
        this.E = constraintLayout;
        this.F = playerView;
    }

    public abstract void n0();

    public abstract void o0(String str);

    public abstract void p0(ek.t0 t0Var);
}
