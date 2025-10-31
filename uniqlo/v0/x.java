package v0;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;

/* compiled from: OneShotPreDrawListener.java */
/* loaded from: classes.dex */
public final class x implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final View f32944a;

    /* renamed from: b, reason: collision with root package name */
    public ViewTreeObserver f32945b;

    /* renamed from: c, reason: collision with root package name */
    public final Runnable f32946c;

    public x(View view, Runnable runnable) {
        this.f32944a = view;
        this.f32945b = view.getViewTreeObserver();
        this.f32946c = runnable;
    }

    @NonNull
    public static x a(@NonNull View view, @NonNull Runnable runnable) {
        if (view != null) {
            if (runnable != null) {
                x xVar = new x(view, runnable);
                view.getViewTreeObserver().addOnPreDrawListener(xVar);
                view.addOnAttachStateChangeListener(xVar);
                return xVar;
            }
            throw new NullPointerException("runnable == null");
        }
        throw new NullPointerException("view == null");
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.f32945b.isAlive();
        View view = this.f32944a;
        if (isAlive) {
            this.f32945b.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f32946c.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(@NonNull View view) {
        this.f32945b = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(@NonNull View view) {
        boolean isAlive = this.f32945b.isAlive();
        View view2 = this.f32944a;
        if (isAlive) {
            this.f32945b.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
