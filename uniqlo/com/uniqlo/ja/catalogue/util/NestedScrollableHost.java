package com.uniqlo.ja.catalogue.util;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.viewpager2.widget.ViewPager2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NestedScrollableHost.kt */
@Metadata
/* loaded from: classes2.dex */
public final class NestedScrollableHost extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final int f10814a;

    /* renamed from: b, reason: collision with root package name */
    public float f10815b;

    /* renamed from: c, reason: collision with root package name */
    public float f10816c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollableHost(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f10814a = ViewConfiguration.get(getContext()).getScaledTouchSlop();
    }

    private final View getChild() {
        if (getChildCount() > 0) {
            return getChildAt(0);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x000d, code lost:
    
        r0 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ViewPager2 getParentViewPager() {
        View view;
        Object parent = getParent();
        if (parent instanceof View) {
            view = (View) parent;
            while (view != null && !(view instanceof ViewPager2)) {
                Object parent2 = view.getParent();
                if (parent2 instanceof View) {
                    view = (View) parent2;
                }
            }
            if (!(view instanceof ViewPager2)) {
                return null;
            }
            return (ViewPager2) view;
        }
        view = null;
    }

    public final boolean a(int i10, float f10) {
        int i11 = -((int) Math.signum(f10));
        if (i10 != 0) {
            if (i10 == 1) {
                View child = getChild();
                if (child == null) {
                    return false;
                }
                return child.canScrollVertically(i11);
            }
            throw new IllegalArgumentException();
        }
        View child2 = getChild();
        if (child2 == null) {
            return false;
        }
        return child2.canScrollHorizontally(i11);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(@NotNull MotionEvent e10) {
        boolean z10;
        float f10;
        boolean z11;
        Intrinsics.checkNotNullParameter(e10, "e");
        ViewPager2 parentViewPager = getParentViewPager();
        if (parentViewPager != null) {
            int orientation = parentViewPager.getOrientation();
            float f11 = 1.0f;
            if (a(orientation, -1.0f) || a(orientation, 1.0f)) {
                if (e10.getAction() == 0) {
                    this.f10815b = e10.getX();
                    this.f10816c = e10.getY();
                    getParent().requestDisallowInterceptTouchEvent(true);
                } else if (e10.getAction() == 2) {
                    float x10 = e10.getX() - this.f10815b;
                    float y10 = e10.getY() - this.f10816c;
                    if (orientation == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    float abs = Math.abs(x10);
                    if (z10) {
                        f10 = 0.5f;
                    } else {
                        f10 = 1.0f;
                    }
                    float f12 = abs * f10;
                    float abs2 = Math.abs(y10);
                    if (!z10) {
                        f11 = 0.5f;
                    }
                    float f13 = abs2 * f11;
                    float f14 = this.f10814a;
                    if (f12 > f14 || f13 > f14) {
                        if (f13 > f12) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z10 == z11) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                        } else {
                            if (!z10) {
                                x10 = y10;
                            }
                            if (a(orientation, x10)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            } else {
                                getParent().requestDisallowInterceptTouchEvent(false);
                            }
                        }
                    }
                }
            }
        }
        return super.onInterceptTouchEvent(e10);
    }
}
