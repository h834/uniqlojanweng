package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.a;
import com.uniqlo.sg.catalogue.R;
import java.util.WeakHashMap;
import v0.e0;

/* loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public boolean f2295a;

    /* renamed from: b, reason: collision with root package name */
    public s0 f2296b;

    /* renamed from: c, reason: collision with root package name */
    public View f2297c;

    /* renamed from: d, reason: collision with root package name */
    public View f2298d;

    /* renamed from: e, reason: collision with root package name */
    public Drawable f2299e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f2300f;

    /* renamed from: i, reason: collision with root package name */
    public Drawable f2301i;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f2302p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2303q;

    /* renamed from: r, reason: collision with root package name */
    public final int f2304r;

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        e0.d.q(this, bVar);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, mp.t.A);
        boolean z10 = false;
        this.f2299e = obtainStyledAttributes.getDrawable(0);
        this.f2300f = obtainStyledAttributes.getDrawable(2);
        this.f2304r = obtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f2302p = true;
            this.f2301i = obtainStyledAttributes.getDrawable(1);
        }
        obtainStyledAttributes.recycle();
        if (!this.f2302p ? !(this.f2299e != null || this.f2300f != null) : this.f2301i == null) {
            z10 = true;
        }
        setWillNotDraw(z10);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f2299e;
        if (drawable != null && drawable.isStateful()) {
            this.f2299e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f2300f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f2300f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f2301i;
        if (drawable3 != null && drawable3.isStateful()) {
            this.f2301i.setState(getDrawableState());
        }
    }

    public View getTabContainer() {
        return this.f2296b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f2299e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f2300f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f2301i;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f2297c = findViewById(R.id.action_bar);
        this.f2298d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f2295a && !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        Drawable drawable;
        super.onLayout(z10, i10, i11, i12, i13);
        s0 s0Var = this.f2296b;
        boolean z12 = true;
        boolean z13 = false;
        if (s0Var != null && s0Var.getVisibility() != 8) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (s0Var != null && s0Var.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) s0Var.getLayoutParams();
            int measuredHeight2 = measuredHeight - s0Var.getMeasuredHeight();
            int i14 = layoutParams.bottomMargin;
            s0Var.layout(i10, measuredHeight2 - i14, i12, measuredHeight - i14);
        }
        if (this.f2302p) {
            Drawable drawable2 = this.f2301i;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            z12 = z13;
        } else {
            if (this.f2299e != null) {
                if (this.f2297c.getVisibility() == 0) {
                    this.f2299e.setBounds(this.f2297c.getLeft(), this.f2297c.getTop(), this.f2297c.getRight(), this.f2297c.getBottom());
                } else {
                    View view = this.f2298d;
                    if (view != null && view.getVisibility() == 0) {
                        this.f2299e.setBounds(this.f2298d.getLeft(), this.f2298d.getTop(), this.f2298d.getRight(), this.f2298d.getBottom());
                    } else {
                        this.f2299e.setBounds(0, 0, 0, 0);
                    }
                }
                z13 = true;
            }
            this.f2303q = z11;
            if (z11 && (drawable = this.f2300f) != null) {
                drawable.setBounds(s0Var.getLeft(), s0Var.getTop(), s0Var.getRight(), s0Var.getBottom());
            }
            z12 = z13;
        }
        if (z12) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int i12;
        int i13;
        if (this.f2297c == null && View.MeasureSpec.getMode(i11) == Integer.MIN_VALUE && (i13 = this.f2304r) >= 0) {
            i11 = View.MeasureSpec.makeMeasureSpec(Math.min(i13, View.MeasureSpec.getSize(i11)), Integer.MIN_VALUE);
        }
        super.onMeasure(i10, i11);
        if (this.f2297c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i11);
        s0 s0Var = this.f2296b;
        if (s0Var != null && s0Var.getVisibility() != 8 && mode != 1073741824) {
            View view = this.f2297c;
            boolean z11 = true;
            int i14 = 0;
            if (view != null && view.getVisibility() != 8 && view.getMeasuredHeight() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                i14 = a(this.f2297c);
            } else {
                View view2 = this.f2298d;
                if (view2 != null && view2.getVisibility() != 8 && view2.getMeasuredHeight() != 0) {
                    z11 = false;
                }
                if (!z11) {
                    i14 = a(this.f2298d);
                }
            }
            if (mode == Integer.MIN_VALUE) {
                i12 = View.MeasureSpec.getSize(i11);
            } else {
                i12 = a.e.API_PRIORITY_OTHER;
            }
            setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f2296b) + i14, i12));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f2299e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f2299e);
        }
        this.f2299e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f2297c;
            if (view != null) {
                this.f2299e.setBounds(view.getLeft(), this.f2297c.getTop(), this.f2297c.getRight(), this.f2297c.getBottom());
            }
        }
        boolean z10 = true;
        if (!this.f2302p ? this.f2299e != null || this.f2300f != null : this.f2301i != null) {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f2301i;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2301i);
        }
        this.f2301i = drawable;
        boolean z10 = this.f2302p;
        boolean z11 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z10 && (drawable2 = this.f2301i) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z10 ? !(this.f2299e != null || this.f2300f != null) : this.f2301i == null) {
            z11 = true;
        }
        setWillNotDraw(z11);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        boolean z10;
        Drawable drawable2;
        Drawable drawable3 = this.f2300f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f2300f);
        }
        this.f2300f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f2303q && (drawable2 = this.f2300f) != null) {
                drawable2.setBounds(this.f2296b.getLeft(), this.f2296b.getTop(), this.f2296b.getRight(), this.f2296b.getBottom());
            }
        }
        if (!this.f2302p ? !(this.f2299e != null || this.f2300f != null) : this.f2301i == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        setWillNotDraw(z10);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(s0 s0Var) {
        s0 s0Var2 = this.f2296b;
        if (s0Var2 != null) {
            removeView(s0Var2);
        }
        this.f2296b = s0Var;
        if (s0Var != null) {
            addView(s0Var);
            ViewGroup.LayoutParams layoutParams = s0Var.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            s0Var.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z10) {
        int i10;
        this.f2295a = z10;
        if (z10) {
            i10 = 393216;
        } else {
            i10 = 262144;
        }
        setDescendantFocusability(i10);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        boolean z10;
        super.setVisibility(i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Drawable drawable = this.f2299e;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
        Drawable drawable2 = this.f2300f;
        if (drawable2 != null) {
            drawable2.setVisible(z10, false);
        }
        Drawable drawable3 = this.f2301i;
        if (drawable3 != null) {
            drawable3.setVisible(z10, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f2299e;
        boolean z10 = this.f2302p;
        if ((drawable == drawable2 && !z10) || ((drawable == this.f2300f && this.f2303q) || ((drawable == this.f2301i && z10) || super.verifyDrawable(drawable)))) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i10) {
        if (i10 != 0) {
            return super.startActionModeForChild(view, callback, i10);
        }
        return null;
    }
}
