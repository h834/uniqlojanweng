package uf;

import android.animation.ValueAnimator;

/* compiled from: SwipeDismissTouchListener.java */
/* loaded from: classes2.dex */
public final class s implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f32542a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f32543b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f32544c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f32545d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f32546e;

    public s(v vVar, float f10, float f11, float f12, float f13) {
        this.f32546e = vVar;
        this.f32542a = f10;
        this.f32543b = f11;
        this.f32544c = f12;
        this.f32545d = f13;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = (valueAnimator.getAnimatedFraction() * this.f32543b) + this.f32542a;
        float animatedFraction2 = (valueAnimator.getAnimatedFraction() * this.f32545d) + this.f32544c;
        v vVar = this.f32546e;
        vVar.c(animatedFraction);
        vVar.f32556e.setAlpha(animatedFraction2);
    }
}
