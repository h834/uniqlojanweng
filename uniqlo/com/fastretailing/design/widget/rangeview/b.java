package com.fastretailing.design.widget.rangeview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleRangeView.kt */
/* loaded from: classes.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SimpleRangeView.f<Float> f8276a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f8277b;

    public b(SimpleRangeView.f<Float> fVar, ValueAnimator valueAnimator) {
        this.f8276a = fVar;
        this.f8277b = valueAnimator;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Float, T] */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.f8276a.f8272a = Float.valueOf(0.0f);
        ValueAnimator valueAnimator = this.f8277b;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
    }
}
