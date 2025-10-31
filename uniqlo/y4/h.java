package y4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* compiled from: Fade.java */
/* loaded from: classes.dex */
public final class h extends m0 {

    /* compiled from: Fade.java */
    /* loaded from: classes.dex */
    public static class a extends AnimatorListenerAdapter {

        /* renamed from: a, reason: collision with root package name */
        public final View f36571a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f36572b = false;

        public a(View view) {
            this.f36571a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            View view = this.f36571a;
            f0.b(view, 1.0f);
            if (this.f36572b) {
                view.setLayerType(0, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            View view = this.f36571a;
            if (e0.d.h(view) && view.getLayerType() == 0) {
                this.f36572b = true;
                view.setLayerType(2, null);
            }
        }
    }

    public h(int i10) {
        if ((i10 & (-4)) == 0) {
            this.H = i10;
            return;
        }
        throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
    }

    public final ObjectAnimator N(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        f0.b(view, f10);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, f0.f36567b, f11);
        ofFloat.addListener(new a(view));
        b(new g(view));
        return ofFloat;
    }

    @Override // y4.w
    public final void i(@NonNull c0 c0Var) {
        L(c0Var);
        c0Var.f36534a.put("android:fade:transitionAlpha", Float.valueOf(f0.f36566a.c(c0Var.f36535b)));
    }

    public h() {
    }
}
