package bj;

import android.view.View;
import androidx.annotation.NonNull;
import com.skydoves.balloon.overlay.BalloonAnchorOverlayView;

/* compiled from: BalloonLayoutOverlayBinding.java */
/* loaded from: classes2.dex */
public final class b implements b5.a {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final BalloonAnchorOverlayView f6835a;

    public b(@NonNull BalloonAnchorOverlayView balloonAnchorOverlayView, @NonNull BalloonAnchorOverlayView balloonAnchorOverlayView2) {
        this.f6835a = balloonAnchorOverlayView;
    }

    @Override // b5.a
    @NonNull
    public final View getRoot() {
        return this.f6835a;
    }
}
