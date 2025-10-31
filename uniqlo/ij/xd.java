package ij;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.github.chrisbanes.photoview.PhotoView;

/* compiled from: CellProductZoomImageBinding.java */
/* loaded from: classes2.dex */
public abstract class xd extends h1.v {
    public static final /* synthetic */ int F = 0;

    @NonNull
    public final PhotoView C;

    @NonNull
    public final PlayerView D;

    @NonNull
    public final ConstraintLayout E;

    public xd(Object obj, View view, PhotoView photoView, PlayerView playerView, ConstraintLayout constraintLayout) {
        super(0, view, obj);
        this.C = photoView;
        this.D = playerView;
        this.E = constraintLayout;
    }
}
