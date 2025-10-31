package ij;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.media3.ui.PlayerView;

/* compiled from: HomeMediaBannerPagerItemBinding.java */
/* loaded from: classes2.dex */
public abstract class up extends h1.v {

    @NonNull
    public final FrameLayout C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final PlayerView E;

    public up(Object obj, View view, FrameLayout frameLayout, ImageView imageView, PlayerView playerView) {
        super(0, view, obj);
        this.C = frameLayout;
        this.D = imageView;
        this.E = playerView;
    }

    public abstract void n0(sk.r0 r0Var);

    public abstract void o0(rk.u0 u0Var);
}
