package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;

/* compiled from: CellNewHomeSingleMediaItemBinding.java */
/* loaded from: classes2.dex */
public abstract class v7 extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final PlayerView E;

    @NonNull
    public final TextView F;

    @NonNull
    public final TextView G;

    public v7(Object obj, View view, ImageView imageView, ConstraintLayout constraintLayout, PlayerView playerView, TextView textView, TextView textView2) {
        super(0, view, obj);
        this.C = imageView;
        this.D = constraintLayout;
        this.E = playerView;
        this.F = textView;
        this.G = textView2;
    }
}
