package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.media3.ui.PlayerView;

/* compiled from: ImageVideoErWidgetBinding.java */
/* loaded from: classes2.dex */
public abstract class aq extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final ImageView D;

    @NonNull
    public final PlayerView E;
    public ek.b0 F;
    public ek.r1 G;

    public aq(Object obj, View view, ImageView imageView, ImageView imageView2, PlayerView playerView) {
        super(0, view, obj);
        this.C = imageView;
        this.D = imageView2;
        this.E = playerView;
    }

    public abstract void n0(ek.b0 b0Var);

    public abstract void o0(ek.r1 r1Var);
}
