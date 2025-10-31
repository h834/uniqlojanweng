package fo;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.github.chrisbanes.photoview.PhotoView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductZoomImagePagerAdapter.kt */
/* loaded from: classes2.dex */
public final class x1 implements GestureDetector.OnDoubleTapListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PhotoView f14385a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z1 f14386b;

    public x1(PhotoView photoView, z1 z1Var) {
        this.f14385a = photoView;
        this.f14386b = z1Var;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        PhotoView photoView = this.f14385a;
        if (photoView.getScale() > 1.05f) {
            z9.k attacher = photoView.getAttacher();
            ImageView imageView = attacher.f38194p;
            attacher.g(1.0f, imageView.getRight() / 2, imageView.getBottom() / 2, true);
        } else {
            photoView.getAttacher().g(this.f14386b.f14412g, event.getX(), event.getY(), true);
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(@NotNull MotionEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        return true;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(@NotNull MotionEvent e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        return true;
    }
}
