package com.fastretailing.design.widget.rangeview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.fastretailing.design.widget.rangeview.SimpleRangeView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimpleRangeView.kt */
/* loaded from: classes.dex */
public final class a extends AnimatorListenerAdapter {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SimpleRangeView.f<Float> f8273a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f8274b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ValueAnimator f8275c;

    public a(SimpleRangeView.f<Float> fVar, float f10, ValueAnimator valueAnimator) {
        this.f8273a = fVar;
        this.f8274b = f10;
        this.f8275c = valueAnimator;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Float, T] */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(@NotNull Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.f8273a.f8272a = Float.valueOf(this.f8274b);
        ValueAnimator valueAnimator = this.f8275c;
        valueAnimator.removeAllListeners();
        valueAnimator.removeAllUpdateListeners();
    }
}
