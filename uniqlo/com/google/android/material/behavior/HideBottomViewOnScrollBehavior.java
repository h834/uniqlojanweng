package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import yc.j;

/* loaded from: classes2.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.c<V> {

    /* renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinkedHashSet<b> f8983a;

    /* renamed from: b, reason: collision with root package name */
    public int f8984b;

    /* renamed from: c, reason: collision with root package name */
    public int f8985c;

    /* renamed from: d, reason: collision with root package name */
    public TimeInterpolator f8986d;

    /* renamed from: e, reason: collision with root package name */
    public TimeInterpolator f8987e;

    /* renamed from: f, reason: collision with root package name */
    public int f8988f;

    /* renamed from: i, reason: collision with root package name */
    public int f8989i;

    /* renamed from: p, reason: collision with root package name */
    public int f8990p;

    /* renamed from: q, reason: collision with root package name */
    public ViewPropertyAnimator f8991q;

    /* loaded from: classes2.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.f8991q = null;
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();
    }

    public HideBottomViewOnScrollBehavior() {
        this.f8983a = new LinkedHashSet<>();
        this.f8988f = 0;
        this.f8989i = 2;
        this.f8990p = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
        this.f8988f = v4.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) v4.getLayoutParams()).bottomMargin;
        this.f8984b = j.c(v4.getContext(), R.attr.motionDurationLong2, 225);
        this.f8985c = j.c(v4.getContext(), R.attr.motionDurationMedium4, 175);
        this.f8986d = j.d(v4.getContext(), R.attr.motionEasingEmphasizedInterpolator, ec.a.f12770d);
        this.f8987e = j.d(v4.getContext(), R.attr.motionEasingEmphasizedInterpolator, ec.a.f12769c);
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        LinkedHashSet<b> linkedHashSet = this.f8983a;
        boolean z10 = false;
        if (i11 > 0) {
            if (this.f8989i == 1) {
                z10 = true;
            }
            if (!z10) {
                ViewPropertyAnimator viewPropertyAnimator = this.f8991q;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    v4.clearAnimation();
                }
                this.f8989i = 1;
                Iterator<b> it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
                x(v4, this.f8988f + this.f8990p, this.f8985c, this.f8987e);
                return;
            }
            return;
        }
        if (i11 < 0) {
            if (this.f8989i == 2) {
                z10 = true;
            }
            if (!z10) {
                ViewPropertyAnimator viewPropertyAnimator2 = this.f8991q;
                if (viewPropertyAnimator2 != null) {
                    viewPropertyAnimator2.cancel();
                    v4.clearAnimation();
                }
                this.f8989i = 2;
                Iterator<b> it2 = linkedHashSet.iterator();
                while (it2.hasNext()) {
                    it2.next().a();
                }
                x(v4, 0, this.f8984b, this.f8986d);
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, @NonNull View view2, int i10, int i11) {
        if (i10 == 2) {
            return true;
        }
        return false;
    }

    public final void x(@NonNull V v4, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.f8991q = v4.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new a());
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f8983a = new LinkedHashSet<>();
        this.f8988f = 0;
        this.f8989i = 2;
        this.f8990p = 0;
    }
}
