package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;

/* compiled from: CellProductImageBinding.java */
/* loaded from: classes2.dex */
public abstract class v9 extends h1.v {
    public static final /* synthetic */ int H = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final PlayerView D;

    @NonNull
    public final ConstraintLayout E;
    public wl.i1 F;
    public Integer G;

    public v9(Object obj, View view, ImageView imageView, PlayerView playerView, ConstraintLayout constraintLayout) {
        super(1, view, obj);
        this.C = imageView;
        this.D = playerView;
        this.E = constraintLayout;
    }

    public abstract void n0(Integer num);

    public abstract void o0(wl.i1 i1Var);
}
