package com.fastretailing.design.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.ViewPager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnhancedViewPager.kt */
@Metadata
/* loaded from: classes.dex */
public final class EnhancedViewPager extends ViewPager {

    /* renamed from: k0, reason: collision with root package name */
    public boolean f8190k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnhancedViewPager(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f8190k0 = true;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f8190k0 && super.onInterceptTouchEvent(event)) {
            return true;
        }
        return false;
    }

    @Override // androidx.viewpager.widget.ViewPager, android.view.View
    public final boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f8190k0 && super.onTouchEvent(event)) {
            return true;
        }
        return false;
    }

    public final void setPagingEnabled(boolean z10) {
        this.f8190k0 = z10;
    }
}
