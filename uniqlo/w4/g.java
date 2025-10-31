package w4;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* compiled from: SwipeRefreshLayout.java */
/* loaded from: classes.dex */
public final class g extends Animation {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33935a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f33936b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeRefreshLayout f33937c;

    public g(SwipeRefreshLayout swipeRefreshLayout, int i10, int i11) {
        this.f33937c = swipeRefreshLayout;
        this.f33935a = i10;
        this.f33936b = i11;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f10, Transformation transformation) {
        this.f33937c.H.setAlpha((int) (((this.f33936b - r0) * f10) + this.f33935a));
    }
}
