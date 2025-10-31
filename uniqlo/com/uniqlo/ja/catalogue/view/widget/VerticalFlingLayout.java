package com.uniqlo.ja.catalogue.view.widget;

import ag.x;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import ep.p;
import g1.c;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ls.n;
import org.jetbrains.annotations.NotNull;
import v0.e0;
import v0.p0;

/* compiled from: VerticalFlingLayout.kt */
@Metadata
/* loaded from: classes2.dex */
public final class VerticalFlingLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f11147a;

    /* renamed from: b, reason: collision with root package name */
    public n<? super Integer, ? super Integer, ? super Float, Unit> f11148b;

    /* renamed from: c, reason: collision with root package name */
    public Function0<Unit> f11149c;

    /* renamed from: d, reason: collision with root package name */
    public c f11150d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f11151e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f11152f;

    /* renamed from: i, reason: collision with root package name */
    public Float f11153i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalFlingLayout(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f11147a = true;
        c cVar = new c(getContext(), this, new p(this));
        cVar.f14527b = (int) (cVar.f14527b * 1.0f);
        this.f11150d = cVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
    
        if (r0.g() == true) goto L8;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        boolean z10;
        super.computeScroll();
        c cVar = this.f11150d;
        if (cVar != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }
    }

    public final Function0<Unit> getDismissListener() {
        return this.f11149c;
    }

    public final n<Integer, Integer, Float, Unit> getPositionChangeListener() {
        return this.f11148b;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(@NotNull MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        c cVar = this.f11150d;
        if (cVar != null) {
            return cVar.r(ev);
        }
        return false;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        Integer num;
        super.onLayout(z10, i10, i11, i12, i13);
        if (getChildCount() == 0) {
            return;
        }
        if (getChildCount() <= 1) {
            View childAt = getChildAt(0);
            Integer num2 = null;
            if (childAt != null) {
                num = Integer.valueOf(childAt.getLeft());
            } else {
                num = null;
            }
            this.f11151e = num;
            View childAt2 = getChildAt(0);
            if (childAt2 != null) {
                num2 = Integer.valueOf(childAt2.getTop());
            }
            this.f11152f = num2;
            return;
        }
        throw new IllegalStateException(x.f("child must be single: current child count=", getChildCount()));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(@NotNull MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        c cVar = this.f11150d;
        if (cVar != null) {
            cVar.k(event);
            return true;
        }
        return true;
    }

    public final void setDismissListener(Function0<Unit> function0) {
        this.f11149c = function0;
    }

    public final void setDragEnabled(boolean z10) {
        this.f11147a = z10;
    }

    public final void setPositionChangeListener(n<? super Integer, ? super Integer, ? super Float, Unit> nVar) {
        this.f11148b = nVar;
    }
}
