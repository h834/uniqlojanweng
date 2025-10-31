package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.media3.ui.PlayerView;

/* compiled from: CellVideoPlusTextBottomSheetBinding.java */
/* loaded from: classes2.dex */
public abstract class li extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final PlayerView D;
    public ek.r1 E;
    public Boolean F;

    public li(Object obj, View view, ImageView imageView, PlayerView playerView) {
        super(0, view, obj);
        this.C = imageView;
        this.D = playerView;
    }

    public abstract void n0(Boolean bool);

    public abstract void o0(ek.r1 r1Var);
}
