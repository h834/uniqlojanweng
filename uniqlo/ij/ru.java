package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.media3.ui.PlayerView;

/* compiled from: ViewHomeMediaBannerItemBinding.java */
/* loaded from: classes2.dex */
public abstract class ru extends h1.v {

    @NonNull
    public final ImageView C;

    @NonNull
    public final PlayerView D;

    public ru(Object obj, View view, ImageView imageView, PlayerView playerView) {
        super(0, view, obj);
        this.C = imageView;
        this.D = playerView;
    }
}
