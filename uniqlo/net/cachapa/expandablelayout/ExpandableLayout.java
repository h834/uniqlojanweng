package net.cachapa.expandablelayout;

import a7.g;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;

/* loaded from: classes2.dex */
public class ExpandableLayout extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public int f24405a;

    /* renamed from: b, reason: collision with root package name */
    public float f24406b;

    /* renamed from: c, reason: collision with root package name */
    public float f24407c;

    /* renamed from: d, reason: collision with root package name */
    public int f24408d;

    /* renamed from: e, reason: collision with root package name */
    public int f24409e;

    /* renamed from: f, reason: collision with root package name */
    public Interpolator f24410f;

    /* renamed from: i, reason: collision with root package name */
    public ValueAnimator f24411i;

    /* renamed from: p, reason: collision with root package name */
    public b f24412p;

    /* loaded from: classes2.dex */
    public interface b {
        void c(int i10, float f10);
    }

    public ExpandableLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        float f10;
        this.f24405a = 300;
        this.f24410f = new jt.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, g.f354t);
            this.f24405a = obtainStyledAttributes.getInt(1, 300);
            if (obtainStyledAttributes.getBoolean(2, false)) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            this.f24407c = f10;
            this.f24408d = obtainStyledAttributes.getInt(0, 1);
            this.f24406b = obtainStyledAttributes.getFloat(3, 1.0f);
            obtainStyledAttributes.recycle();
            this.f24409e = this.f24407c != 0.0f ? 3 : 0;
            setParallax(this.f24406b);
        }
    }

    public final boolean a() {
        int i10 = this.f24409e;
        if (i10 != 2 && i10 != 3) {
            return false;
        }
        return true;
    }

    public final void b(boolean z10) {
        if (z10 == a()) {
            return;
        }
        ValueAnimator valueAnimator = this.f24411i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f24411i = null;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.f24407c, z10 ? 1.0f : 0.0f);
        this.f24411i = ofFloat;
        ofFloat.setInterpolator(this.f24410f);
        this.f24411i.setDuration(this.f24405a);
        this.f24411i.addUpdateListener(new ht.a(this));
        this.f24411i.addListener(new a(z10 ? 1 : 0));
        this.f24411i.start();
    }

    public int getDuration() {
        return this.f24405a;
    }

    public float getExpansion() {
        return this.f24407c;
    }

    public int getOrientation() {
        return this.f24408d;
    }

    public float getParallax() {
        return this.f24406b;
    }

    public int getState() {
        return this.f24409e;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        ValueAnimator valueAnimator = this.f24411i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onConfigurationChanged(configuration);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int i13;
        super.onMeasure(i10, i11);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (this.f24408d == 0) {
            i12 = measuredWidth;
        } else {
            i12 = measuredHeight;
        }
        if (this.f24407c == 0.0f && i12 == 0) {
            i13 = 8;
        } else {
            i13 = 0;
        }
        setVisibility(i13);
        int round = i12 - Math.round(i12 * this.f24407c);
        float f10 = this.f24406b;
        if (f10 > 0.0f) {
            float f11 = round * f10;
            for (int i14 = 0; i14 < getChildCount(); i14++) {
                View childAt = getChildAt(i14);
                if (this.f24408d == 0) {
                    int i15 = 1;
                    if (getLayoutDirection() != 1) {
                        i15 = -1;
                    }
                    childAt.setTranslationX(i15 * f11);
                } else {
                    childAt.setTranslationY(-f11);
                }
            }
        }
        if (this.f24408d == 0) {
            setMeasuredDimension(measuredWidth - round, measuredHeight);
        } else {
            setMeasuredDimension(measuredWidth, measuredHeight - round);
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        int i10;
        Bundle bundle = (Bundle) parcelable;
        float f10 = bundle.getFloat("expansion");
        this.f24407c = f10;
        if (f10 == 1.0f) {
            i10 = 3;
        } else {
            i10 = 0;
        }
        this.f24409e = i10;
        super.onRestoreInstanceState(bundle.getParcelable("super_state"));
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        float f10;
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        Bundle bundle = new Bundle();
        if (a()) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        this.f24407c = f10;
        bundle.putFloat("expansion", f10);
        bundle.putParcelable("super_state", onSaveInstanceState);
        return bundle;
    }

    public void setDuration(int i10) {
        this.f24405a = i10;
    }

    public void setExpanded(boolean z10) {
        b(z10);
    }

    public void setExpansion(float f10) {
        float f11 = this.f24407c;
        if (f11 == f10) {
            return;
        }
        float f12 = f10 - f11;
        int i10 = 0;
        if (f10 == 0.0f) {
            this.f24409e = 0;
        } else if (f10 == 1.0f) {
            this.f24409e = 3;
        } else if (f12 < 0.0f) {
            this.f24409e = 1;
        } else if (f12 > 0.0f) {
            this.f24409e = 2;
        }
        if (this.f24409e == 0) {
            i10 = 8;
        }
        setVisibility(i10);
        this.f24407c = f10;
        requestLayout();
        b bVar = this.f24412p;
        if (bVar != null) {
            bVar.c(this.f24409e, f10);
        }
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f24410f = interpolator;
    }

    public void setOnExpansionUpdateListener(b bVar) {
        this.f24412p = bVar;
    }

    public void setOrientation(int i10) {
        if (i10 >= 0 && i10 <= 1) {
            this.f24408d = i10;
            return;
        }
        throw new IllegalArgumentException("Orientation must be either 0 (horizontal) or 1 (vertical)");
    }

    public void setParallax(float f10) {
        this.f24406b = Math.min(1.0f, Math.max(0.0f, f10));
    }

    /* loaded from: classes2.dex */
    public class a implements Animator.AnimatorListener {

        /* renamed from: a, reason: collision with root package name */
        public final int f24413a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f24414b;

        public a(int i10) {
            this.f24413a = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            this.f24414b = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            int i10;
            if (!this.f24414b) {
                int i11 = this.f24413a;
                if (i11 == 0) {
                    i10 = 0;
                } else {
                    i10 = 3;
                }
                ExpandableLayout expandableLayout = ExpandableLayout.this;
                expandableLayout.f24409e = i10;
                expandableLayout.setExpansion(i11);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            int i10;
            if (this.f24413a == 0) {
                i10 = 1;
            } else {
                i10 = 2;
            }
            ExpandableLayout.this.f24409e = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationRepeat(Animator animator) {
        }
    }
}
