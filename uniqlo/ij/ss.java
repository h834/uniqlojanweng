package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.media3.ui.PlayerView;
import com.uniqlo.ja.catalogue.view.widget.cmsER.LinkERWidget;

/* compiled from: MediaCarouselItemBinding.java */
/* loaded from: classes2.dex */
public abstract class ss extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final ImageView C;

    @NonNull
    public final LinkERWidget D;

    @NonNull
    public final PlayerView E;

    public ss(Object obj, View view, ImageView imageView, LinkERWidget linkERWidget, PlayerView playerView) {
        super(0, view, obj);
        this.C = imageView;
        this.D = linkERWidget;
        this.E = playerView;
    }

    public abstract void n0(ek.t tVar);

    public abstract void o0(zl.c cVar);
}
