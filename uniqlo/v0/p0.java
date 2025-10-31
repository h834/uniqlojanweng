package v0;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import java.lang.ref.WeakReference;

/* compiled from: ViewPropertyAnimatorCompat.java */
/* loaded from: classes.dex */
public final class p0 {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference<View> f32877a;

    /* compiled from: ViewPropertyAnimatorCompat.java */
    /* loaded from: classes.dex */
    public static class a {
        public static ViewPropertyAnimator a(ViewPropertyAnimator viewPropertyAnimator, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
            return viewPropertyAnimator.setUpdateListener(animatorUpdateListener);
        }
    }

    public p0(View view) {
        this.f32877a = new WeakReference<>(view);
    }

    @NonNull
    public final void a(float f10) {
        View view = this.f32877a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
    }

    public final void b() {
        View view = this.f32877a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    @NonNull
    public final void c(long j10) {
        View view = this.f32877a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
    }

    @NonNull
    public final void d(q0 q0Var) {
        View view = this.f32877a.get();
        if (view != null) {
            if (q0Var != null) {
                view.animate().setListener(new o0(q0Var, view));
            } else {
                view.animate().setListener(null);
            }
        }
    }

    @NonNull
    public final void e(float f10) {
        View view = this.f32877a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
    }
}
