package com.google.android.material.tabs;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.tabs.TabLayout;

/* compiled from: TabLayout.java */
/* loaded from: classes2.dex */
public final class b implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f9545a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f9546b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TabLayout.f f9547c;

    public b(TabLayout.f fVar, View view, View view2) {
        this.f9547c = fVar;
        this.f9545a = view;
        this.f9546b = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
        this.f9547c.c(this.f9545a, this.f9546b, valueAnimator.getAnimatedFraction());
    }
}
