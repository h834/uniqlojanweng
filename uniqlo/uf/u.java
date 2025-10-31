package uf;

import android.animation.ValueAnimator;
import android.view.ViewGroup;

/* compiled from: SwipeDismissTouchListener.java */
/* loaded from: classes2.dex */
public final class u implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup.LayoutParams f32550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v f32551b;

    public u(v vVar, ViewGroup.LayoutParams layoutParams) {
        this.f32551b = vVar;
        this.f32550a = layoutParams;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        ViewGroup.LayoutParams layoutParams = this.f32550a;
        layoutParams.height = intValue;
        this.f32551b.f32556e.setLayoutParams(layoutParams);
    }
}
