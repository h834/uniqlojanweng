package androidx.core.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.n;
import v0.o;
import v0.p0;
import v0.q;
import v0.s;
import v0.t;
import w0.f;
import w0.h;
import z0.d;

/* loaded from: classes.dex */
public class NestedScrollView extends FrameLayout implements s, o {
    public static final float I = (float) (Math.log(0.78d) / Math.log(0.9d));
    public static final a J = new a();
    public static final int[] K = {R.attr.fillViewport};
    public final int[] A;
    public final int[] B;
    public int C;
    public int D;
    public d E;
    public final t F;
    public final q G;
    public float H;

    /* renamed from: a, reason: collision with root package name */
    public final float f3040a;

    /* renamed from: b, reason: collision with root package name */
    public long f3041b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f3042c;

    /* renamed from: d, reason: collision with root package name */
    public OverScroller f3043d;

    /* renamed from: e, reason: collision with root package name */
    @NonNull
    public final EdgeEffect f3044e;

    /* renamed from: f, reason: collision with root package name */
    @NonNull
    public final EdgeEffect f3045f;

    /* renamed from: i, reason: collision with root package name */
    public int f3046i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f3047p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f3048q;

    /* renamed from: r, reason: collision with root package name */
    public View f3049r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3050s;

    /* renamed from: t, reason: collision with root package name */
    public VelocityTracker f3051t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f3052v;

    /* renamed from: w, reason: collision with root package name */
    public int f3053w;

    /* renamed from: x, reason: collision with root package name */
    public int f3054x;

    /* renamed from: y, reason: collision with root package name */
    public int f3055y;

    /* renamed from: z, reason: collision with root package name */
    public int f3056z;

    /* loaded from: classes.dex */
    public static class a extends v0.a {
        @Override // v0.a
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            boolean z10;
            super.c(view, accessibilityEvent);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            accessibilityEvent.setClassName(ScrollView.class.getName());
            if (nestedScrollView.getScrollRange() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
            accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
            h.c(accessibilityEvent, nestedScrollView.getScrollX());
            h.d(accessibilityEvent, nestedScrollView.getScrollRange());
        }

        @Override // v0.a
        public final void d(f fVar, View view) {
            int scrollRange;
            this.f32828a.onInitializeAccessibilityNodeInfo(view, fVar.f33709a);
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            fVar.i(ScrollView.class.getName());
            if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                fVar.k(true);
                if (nestedScrollView.getScrollY() > 0) {
                    fVar.b(f.a.f33714g);
                    fVar.b(f.a.f33717k);
                }
                if (nestedScrollView.getScrollY() < scrollRange) {
                    fVar.b(f.a.f33713f);
                    fVar.b(f.a.f33718l);
                }
            }
        }

        @Override // v0.a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (super.g(view, i10, bundle)) {
                return true;
            }
            NestedScrollView nestedScrollView = (NestedScrollView) view;
            if (!nestedScrollView.isEnabled()) {
                return false;
            }
            int height = nestedScrollView.getHeight();
            Rect rect = new Rect();
            if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                height = rect.height();
            }
            if (i10 != 4096) {
                if (i10 != 8192 && i10 != 16908344) {
                    if (i10 != 16908346) {
                        return false;
                    }
                } else {
                    int max = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                    if (max == nestedScrollView.getScrollY()) {
                        return false;
                    }
                    nestedScrollView.u(0 - nestedScrollView.getScrollX(), max - nestedScrollView.getScrollY(), true);
                    return true;
                }
            }
            int min = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
            if (min == nestedScrollView.getScrollY()) {
                return false;
            }
            nestedScrollView.u(0 - nestedScrollView.getScrollX(), min - nestedScrollView.getScrollY(), true);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class b {
        public static boolean a(ViewGroup viewGroup) {
            return viewGroup.getClipToPadding();
        }
    }

    /* loaded from: classes.dex */
    public interface c {
    }

    /* loaded from: classes.dex */
    public static class d extends View.BaseSavedState {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f3057a;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d(Parcelable parcelable) {
            super(parcelable);
        }

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("HorizontalScrollView.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" scrollPosition=");
            return a0.f.k(sb2, this.f3057a, "}");
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f3057a);
        }

        public d(Parcel parcel) {
            super(parcel);
            this.f3057a = parcel.readInt();
        }
    }

    public NestedScrollView(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.nestedScrollViewStyle);
        EdgeEffect edgeEffect;
        EdgeEffect edgeEffect2;
        this.f3042c = new Rect();
        this.f3047p = true;
        this.f3048q = false;
        this.f3049r = null;
        this.f3050s = false;
        this.f3052v = true;
        this.f3056z = -1;
        this.A = new int[2];
        this.B = new int[2];
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            edgeEffect = d.b.a(context, attributeSet);
        } else {
            edgeEffect = new EdgeEffect(context);
        }
        this.f3044e = edgeEffect;
        if (i10 >= 31) {
            edgeEffect2 = d.b.a(context, attributeSet);
        } else {
            edgeEffect2 = new EdgeEffect(context);
        }
        this.f3045f = edgeEffect2;
        this.f3040a = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        this.f3043d = new OverScroller(getContext());
        setFocusable(true);
        setDescendantFocusability(262144);
        setWillNotDraw(false);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.f3053w = viewConfiguration.getScaledTouchSlop();
        this.f3054x = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f3055y = viewConfiguration.getScaledMaximumFlingVelocity();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, K, com.uniqlo.sg.catalogue.R.attr.nestedScrollViewStyle, 0);
        setFillViewport(obtainStyledAttributes.getBoolean(0, false));
        obtainStyledAttributes.recycle();
        this.F = new t();
        this.G = new q(this);
        setNestedScrollingEnabled(true);
        e0.m(this, J);
    }

    private float getVerticalScrollFactorCompat() {
        if (this.H == 0.0f) {
            TypedValue typedValue = new TypedValue();
            Context context = getContext();
            if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
                this.H = typedValue.getDimension(context.getResources().getDisplayMetrics());
            } else {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
        }
        return this.H;
    }

    public static boolean h(View view, View view2) {
        if (view == view2) {
            return true;
        }
        Object parent = view.getParent();
        if ((parent instanceof ViewGroup) && h((View) parent, view2)) {
            return true;
        }
        return false;
    }

    @Override // v0.o
    public final void a(int i10) {
        this.G.h(i10);
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View view) {
        if (getChildCount() <= 0) {
            super.addView(view);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public final boolean b(int i10) {
        View findFocus = findFocus();
        if (findFocus == this) {
            findFocus = null;
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        int maxScrollAmount = getMaxScrollAmount();
        if (findNextFocus != null && i(findNextFocus, maxScrollAmount, getHeight())) {
            Rect rect = this.f3042c;
            findNextFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findNextFocus, rect);
            d(c(rect));
            findNextFocus.requestFocus(i10);
        } else {
            if (i10 == 33 && getScrollY() < maxScrollAmount) {
                maxScrollAmount = getScrollY();
            } else if (i10 == 130 && getChildCount() > 0) {
                View childAt = getChildAt(0);
                maxScrollAmount = Math.min((childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin) - ((getHeight() + getScrollY()) - getPaddingBottom()), maxScrollAmount);
            }
            if (maxScrollAmount == 0) {
                return false;
            }
            if (i10 != 130) {
                maxScrollAmount = -maxScrollAmount;
            }
            d(maxScrollAmount);
        }
        if (findFocus != null && findFocus.isFocused() && (!i(findFocus, 0, getHeight()))) {
            int descendantFocusability = getDescendantFocusability();
            setDescendantFocusability(131072);
            requestFocus();
            setDescendantFocusability(descendantFocusability);
        }
        return true;
    }

    public final int c(Rect rect) {
        int i10;
        int i11;
        int i12;
        if (getChildCount() == 0) {
            return 0;
        }
        int height = getHeight();
        int scrollY = getScrollY();
        int i13 = scrollY + height;
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        if (rect.top > 0) {
            scrollY += verticalFadingEdgeLength;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        if (rect.bottom < childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin) {
            i10 = i13 - verticalFadingEdgeLength;
        } else {
            i10 = i13;
        }
        int i14 = rect.bottom;
        if (i14 > i10 && rect.top > scrollY) {
            if (rect.height() > height) {
                i12 = rect.top - scrollY;
            } else {
                i12 = rect.bottom - i10;
            }
            return Math.min(i12 + 0, (childAt.getBottom() + layoutParams.bottomMargin) - i13);
        }
        if (rect.top >= scrollY || i14 >= i10) {
            return 0;
        }
        if (rect.height() > height) {
            i11 = 0 - (i10 - rect.bottom);
        } else {
            i11 = 0 - (scrollY - rect.top);
        }
        return Math.max(i11, -getScrollY());
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void computeScroll() {
        int round;
        int i10;
        if (this.f3043d.isFinished()) {
            return;
        }
        this.f3043d.computeScrollOffset();
        int currY = this.f3043d.getCurrY();
        int i11 = currY - this.D;
        int height = getHeight();
        EdgeEffect edgeEffect = this.f3045f;
        EdgeEffect edgeEffect2 = this.f3044e;
        if (i11 > 0 && z0.d.a(edgeEffect2) != 0.0f) {
            round = Math.round(z0.d.b(edgeEffect2, ((-i11) * 4.0f) / height, 0.5f) * ((-height) / 4.0f));
            if (round != i11) {
                edgeEffect2.finish();
            }
        } else {
            if (i11 < 0 && z0.d.a(edgeEffect) != 0.0f) {
                float f10 = height;
                round = Math.round(z0.d.b(edgeEffect, (i11 * 4.0f) / f10, 0.5f) * (f10 / 4.0f));
                if (round != i11) {
                    edgeEffect.finish();
                }
            }
            this.D = currY;
            int[] iArr = this.B;
            boolean z10 = false;
            iArr[1] = 0;
            this.G.c(0, i11, 1, iArr, null);
            i10 = i11 - iArr[1];
            int scrollRange = getScrollRange();
            if (i10 != 0) {
                int scrollY = getScrollY();
                r(i10, getScrollX(), scrollY, scrollRange);
                int scrollY2 = getScrollY() - scrollY;
                int i12 = i10 - scrollY2;
                iArr[1] = 0;
                this.G.e(0, scrollY2, 0, i12, this.A, 1, iArr);
                i10 = i12 - iArr[1];
            }
            if (i10 != 0) {
                int overScrollMode = getOverScrollMode();
                if (overScrollMode == 0 || (overScrollMode == 1 && scrollRange > 0)) {
                    z10 = true;
                }
                if (z10) {
                    if (i10 < 0) {
                        if (edgeEffect2.isFinished()) {
                            edgeEffect2.onAbsorb((int) this.f3043d.getCurrVelocity());
                        }
                    } else if (edgeEffect.isFinished()) {
                        edgeEffect.onAbsorb((int) this.f3043d.getCurrVelocity());
                    }
                }
                this.f3043d.abortAnimation();
                a(1);
            }
            if (this.f3043d.isFinished()) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.k(this);
                return;
            } else {
                a(1);
                return;
            }
        }
        i11 -= round;
        this.D = currY;
        int[] iArr2 = this.B;
        boolean z102 = false;
        iArr2[1] = 0;
        this.G.c(0, i11, 1, iArr2, null);
        i10 = i11 - iArr2[1];
        int scrollRange2 = getScrollRange();
        if (i10 != 0) {
        }
        if (i10 != 0) {
        }
        if (this.f3043d.isFinished()) {
        }
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        int childCount = getChildCount();
        int height = (getHeight() - getPaddingBottom()) - getPaddingTop();
        if (childCount == 0) {
            return height;
        }
        View childAt = getChildAt(0);
        int bottom = childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
        int scrollY = getScrollY();
        int max = Math.max(0, bottom - height);
        if (scrollY < 0) {
            return bottom - scrollY;
        }
        if (scrollY > max) {
            return bottom + (scrollY - max);
        }
        return bottom;
    }

    public final void d(int i10) {
        if (i10 != 0) {
            if (this.f3052v) {
                u(0, i10, false);
            } else {
                scrollBy(0, i10);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !e(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.G.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.G.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.G.c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.G.e(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        int i10;
        super.draw(canvas);
        int scrollY = getScrollY();
        EdgeEffect edgeEffect = this.f3044e;
        int i11 = 0;
        if (!edgeEffect.isFinished()) {
            int save = canvas.save();
            int width = getWidth();
            int height = getHeight();
            int min = Math.min(0, scrollY);
            if (b.a(this)) {
                width -= getPaddingRight() + getPaddingLeft();
                i10 = getPaddingLeft() + 0;
            } else {
                i10 = 0;
            }
            if (b.a(this)) {
                height -= getPaddingBottom() + getPaddingTop();
                min += getPaddingTop();
            }
            canvas.translate(i10, min);
            edgeEffect.setSize(width, height);
            if (edgeEffect.draw(canvas)) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.k(this);
            }
            canvas.restoreToCount(save);
        }
        EdgeEffect edgeEffect2 = this.f3045f;
        if (!edgeEffect2.isFinished()) {
            int save2 = canvas.save();
            int width2 = getWidth();
            int height2 = getHeight();
            int max = Math.max(getScrollRange(), scrollY) + height2;
            if (b.a(this)) {
                width2 -= getPaddingRight() + getPaddingLeft();
                i11 = 0 + getPaddingLeft();
            }
            if (b.a(this)) {
                height2 -= getPaddingBottom() + getPaddingTop();
                max -= getPaddingBottom();
            }
            canvas.translate(i11 - width2, max);
            canvas.rotate(180.0f, width2, 0.0f);
            edgeEffect2.setSize(width2, height2);
            if (edgeEffect2.draw(canvas)) {
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                e0.d.k(this);
            }
            canvas.restoreToCount(save2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(@NonNull KeyEvent keyEvent) {
        boolean z10;
        boolean z11;
        Rect rect = this.f3042c;
        rect.setEmpty();
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            if (childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin > (getHeight() - getPaddingTop()) - getPaddingBottom()) {
                z10 = true;
                if (z10) {
                    if (!isFocused() || keyEvent.getKeyCode() == 4) {
                        return false;
                    }
                    View findFocus = findFocus();
                    if (findFocus == this) {
                        findFocus = null;
                    }
                    View findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, 130);
                    if (findNextFocus != null && findNextFocus != this && findNextFocus.requestFocus(130)) {
                        return true;
                    }
                    return false;
                }
                if (keyEvent.getAction() != 0) {
                    return false;
                }
                int keyCode = keyEvent.getKeyCode();
                int i10 = 33;
                if (keyCode != 19) {
                    if (keyCode != 20) {
                        if (keyCode != 62) {
                            return false;
                        }
                        if (!keyEvent.isShiftPressed()) {
                            i10 = 130;
                        }
                        if (i10 == 130) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        int height = getHeight();
                        if (z11) {
                            rect.top = getScrollY() + height;
                            int childCount = getChildCount();
                            if (childCount > 0) {
                                View childAt2 = getChildAt(childCount - 1);
                                int paddingBottom = getPaddingBottom() + childAt2.getBottom() + ((FrameLayout.LayoutParams) childAt2.getLayoutParams()).bottomMargin;
                                if (rect.top + height > paddingBottom) {
                                    rect.top = paddingBottom - height;
                                }
                            }
                        } else {
                            int scrollY = getScrollY() - height;
                            rect.top = scrollY;
                            if (scrollY < 0) {
                                rect.top = 0;
                            }
                        }
                        int i11 = rect.top;
                        int i12 = height + i11;
                        rect.bottom = i12;
                        s(i10, i11, i12);
                        return false;
                    }
                    if (!keyEvent.isAltPressed()) {
                        return b(130);
                    }
                    return g(130);
                }
                if (!keyEvent.isAltPressed()) {
                    return b(33);
                }
                return g(33);
            }
        }
        z10 = false;
        if (z10) {
        }
    }

    public final void f(int i10) {
        if (getChildCount() > 0) {
            this.f3043d.fling(getScrollX(), getScrollY(), 0, i10, 0, 0, Integer.MIN_VALUE, a.e.API_PRIORITY_OTHER, 0, 0);
            v(2, 1);
            this.D = getScrollY();
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }
    }

    public final boolean g(int i10) {
        boolean z10;
        int childCount;
        if (i10 == 130) {
            z10 = true;
        } else {
            z10 = false;
        }
        int height = getHeight();
        Rect rect = this.f3042c;
        rect.top = 0;
        rect.bottom = height;
        if (z10 && (childCount = getChildCount()) > 0) {
            View childAt = getChildAt(childCount - 1);
            rect.bottom = getPaddingBottom() + childAt.getBottom() + ((FrameLayout.LayoutParams) childAt.getLayoutParams()).bottomMargin;
            rect.top = rect.bottom - height;
        }
        return s(i10, rect.top, rect.bottom);
    }

    @Override // android.view.View
    public float getBottomFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int bottom = ((childAt.getBottom() + layoutParams.bottomMargin) - getScrollY()) - (getHeight() - getPaddingBottom());
        if (bottom < verticalFadingEdgeLength) {
            return bottom / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    public int getMaxScrollAmount() {
        return (int) (getHeight() * 0.5f);
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t tVar = this.F;
        return tVar.f32884b | tVar.f32883a;
    }

    public int getScrollRange() {
        if (getChildCount() <= 0) {
            return 0;
        }
        View childAt = getChildAt(0);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
        return Math.max(0, ((childAt.getHeight() + layoutParams.topMargin) + layoutParams.bottomMargin) - ((getHeight() - getPaddingTop()) - getPaddingBottom()));
    }

    @Override // android.view.View
    public float getTopFadingEdgeStrength() {
        if (getChildCount() == 0) {
            return 0.0f;
        }
        int verticalFadingEdgeLength = getVerticalFadingEdgeLength();
        int scrollY = getScrollY();
        if (scrollY < verticalFadingEdgeLength) {
            return scrollY / verticalFadingEdgeLength;
        }
        return 1.0f;
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        if (this.G.f(0) == null) {
            return false;
        }
        return true;
    }

    public final boolean i(View view, int i10, int i11) {
        Rect rect = this.f3042c;
        view.getDrawingRect(rect);
        offsetDescendantRectToMyCoords(view, rect);
        if (rect.bottom + i10 >= getScrollY() && rect.top - i10 <= getScrollY() + i11) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.G.f32881d;
    }

    @Override // v0.s
    public final void j(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        p(i13, i14, iArr);
    }

    @Override // v0.r
    public final void k(@NonNull View view, int i10, int i11, int i12, int i13, int i14) {
        p(i13, i14, null);
    }

    @Override // v0.r
    public final boolean l(@NonNull View view, @NonNull View view2, int i10, int i11) {
        if ((i10 & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // v0.r
    public final void m(@NonNull View view, @NonNull View view2, int i10, int i11) {
        t tVar = this.F;
        if (i11 == 1) {
            tVar.f32884b = i10;
        } else {
            tVar.f32883a = i10;
        }
        v(2, i11);
    }

    @Override // android.view.ViewGroup
    public final void measureChild(@NonNull View view, int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft(), layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), View.MeasureSpec.makeMeasureSpec(marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, 0));
    }

    @Override // v0.r
    public final void n(@NonNull View view, int i10) {
        t tVar = this.F;
        if (i10 == 1) {
            tVar.f32884b = 0;
        } else {
            tVar.f32883a = 0;
        }
        a(i10);
    }

    @Override // v0.r
    public final void o(@NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        this.G.c(i10, i11, i12, iArr, null);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3048q = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final boolean onGenericMotionEvent(@NonNull MotionEvent motionEvent) {
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i10 = 0;
        if (motionEvent.getAction() == 8 && !this.f3050s) {
            if (n.a(motionEvent, 2)) {
                f10 = motionEvent.getAxisValue(9);
            } else if (n.a(motionEvent, 4194304)) {
                f10 = motionEvent.getAxisValue(26);
            } else {
                f10 = 0.0f;
            }
            if (f10 != 0.0f) {
                int verticalScrollFactorCompat = (int) (f10 * getVerticalScrollFactorCompat());
                int scrollRange = getScrollRange();
                int scrollY = getScrollY();
                int i11 = scrollY - verticalScrollFactorCompat;
                if (i11 < 0) {
                    int overScrollMode = getOverScrollMode();
                    if (overScrollMode != 0 && (overScrollMode != 1 || getScrollRange() <= 0)) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (z13 && !n.a(motionEvent, 8194)) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        float height = (-i11) / getHeight();
                        EdgeEffect edgeEffect = this.f3044e;
                        z0.d.b(edgeEffect, height, 0.5f);
                        edgeEffect.onRelease();
                        invalidate();
                        z10 = 1;
                    } else {
                        z10 = 0;
                    }
                } else if (i11 > scrollRange) {
                    int overScrollMode2 = getOverScrollMode();
                    if (overScrollMode2 != 0 && (overScrollMode2 != 1 || getScrollRange() <= 0)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    if (z11 && !n.a(motionEvent, 8194)) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        float height2 = (i11 - scrollRange) / getHeight();
                        EdgeEffect edgeEffect2 = this.f3045f;
                        z0.d.b(edgeEffect2, height2, 0.5f);
                        edgeEffect2.onRelease();
                        invalidate();
                        i10 = 1;
                    }
                    z10 = i10;
                    i10 = scrollRange;
                } else {
                    z10 = 0;
                    i10 = i11;
                }
                if (i10 != scrollY) {
                    super.scrollTo(getScrollX(), i10);
                    return true;
                }
                return z10;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0104  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onInterceptTouchEvent(@NonNull MotionEvent motionEvent) {
        boolean z10;
        int action = motionEvent.getAction();
        boolean z11 = true;
        if (action == 2 && this.f3050s) {
            return true;
        }
        int i10 = action & 255;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 6) {
                            q(motionEvent);
                        }
                    }
                } else {
                    int i11 = this.f3056z;
                    if (i11 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i11);
                        if (findPointerIndex == -1) {
                            Log.e("NestedScrollView", "Invalid pointerId=" + i11 + " in onInterceptTouchEvent");
                        } else {
                            int y10 = (int) motionEvent.getY(findPointerIndex);
                            if (Math.abs(y10 - this.f3046i) > this.f3053w && (2 & getNestedScrollAxes()) == 0) {
                                this.f3050s = true;
                                this.f3046i = y10;
                                if (this.f3051t == null) {
                                    this.f3051t = VelocityTracker.obtain();
                                }
                                this.f3051t.addMovement(motionEvent);
                                this.C = 0;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                }
            }
            this.f3050s = false;
            this.f3056z = -1;
            VelocityTracker velocityTracker = this.f3051t;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f3051t = null;
            }
            if (this.f3043d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.k(this);
            }
            a(0);
        } else {
            int y11 = (int) motionEvent.getY();
            int x10 = (int) motionEvent.getX();
            if (getChildCount() > 0) {
                int scrollY = getScrollY();
                View childAt = getChildAt(0);
                if (y11 >= childAt.getTop() - scrollY && y11 < childAt.getBottom() - scrollY && x10 >= childAt.getLeft() && x10 < childAt.getRight()) {
                    z10 = true;
                    if (z10) {
                        if (!w(motionEvent) && this.f3043d.isFinished()) {
                            z11 = false;
                        }
                        this.f3050s = z11;
                        VelocityTracker velocityTracker2 = this.f3051t;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                            this.f3051t = null;
                        }
                    } else {
                        this.f3046i = y11;
                        this.f3056z = motionEvent.getPointerId(0);
                        VelocityTracker velocityTracker3 = this.f3051t;
                        if (velocityTracker3 == null) {
                            this.f3051t = VelocityTracker.obtain();
                        } else {
                            velocityTracker3.clear();
                        }
                        this.f3051t.addMovement(motionEvent);
                        this.f3043d.computeScrollOffset();
                        if (!w(motionEvent) && this.f3043d.isFinished()) {
                            z11 = false;
                        }
                        this.f3050s = z11;
                        v(2, 0);
                    }
                }
            }
            z10 = false;
            if (z10) {
            }
        }
        return this.f3050s;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        super.onLayout(z10, i10, i11, i12, i13);
        int i15 = 0;
        this.f3047p = false;
        View view = this.f3049r;
        if (view != null && h(view, this)) {
            View view2 = this.f3049r;
            Rect rect = this.f3042c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int c10 = c(rect);
            if (c10 != 0) {
                scrollBy(0, c10);
            }
        }
        this.f3049r = null;
        if (!this.f3048q) {
            if (this.E != null) {
                scrollTo(getScrollX(), this.E.f3057a);
                this.E = null;
            }
            if (getChildCount() > 0) {
                View childAt = getChildAt(0);
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                i14 = childAt.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            } else {
                i14 = 0;
            }
            int paddingTop = ((i13 - i11) - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            if (paddingTop < i14 && scrollY >= 0) {
                i15 = paddingTop + scrollY > i14 ? i14 - paddingTop : scrollY;
            }
            if (i15 != scrollY) {
                scrollTo(getScrollX(), i15);
            }
        }
        scrollTo(getScrollX(), getScrollY());
        this.f3048q = true;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.u && View.MeasureSpec.getMode(i11) != 0 && getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int measuredHeight2 = (((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom()) - layoutParams.topMargin) - layoutParams.bottomMargin;
            if (measuredHeight < measuredHeight2) {
                childAt.measure(ViewGroup.getChildMeasureSpec(i10, getPaddingRight() + getPaddingLeft() + layoutParams.leftMargin + layoutParams.rightMargin, layoutParams.width), View.MeasureSpec.makeMeasureSpec(measuredHeight2, 1073741824));
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(@NonNull View view, float f10, float f11, boolean z10) {
        if (!z10) {
            dispatchNestedFling(0.0f, f11, true);
            f((int) f11);
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(@NonNull View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(@NonNull View view, int i10, int i11, @NonNull int[] iArr) {
        o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(@NonNull View view, int i10, int i11, int i12, int i13) {
        p(i13, 0, null);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(@NonNull View view, @NonNull View view2, int i10) {
        m(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onOverScrolled(int i10, int i11, boolean z10, boolean z11) {
        super.scrollTo(i10, i11);
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        View findNextFocusFromRect;
        if (i10 == 2) {
            i10 = 130;
        } else if (i10 == 1) {
            i10 = 33;
        }
        if (rect == null) {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocus(this, null, i10);
        } else {
            findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(this, rect, i10);
        }
        if (findNextFocusFromRect == null || (true ^ i(findNextFocusFromRect, 0, getHeight()))) {
            return false;
        }
        return findNextFocusFromRect.requestFocus(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof d)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        d dVar = (d) parcelable;
        super.onRestoreInstanceState(dVar.getSuperState());
        this.E = dVar;
        requestLayout();
    }

    @Override // android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        d dVar = new d(super.onSaveInstanceState());
        dVar.f3057a = getScrollY();
        return dVar;
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        View findFocus = findFocus();
        if (findFocus != null && this != findFocus && i(findFocus, 0, i13)) {
            Rect rect = this.f3042c;
            findFocus.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(findFocus, rect);
            d(c(rect));
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(@NonNull View view, @NonNull View view2, int i10) {
        return l(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(@NonNull View view) {
        n(view, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0229  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        ViewParent parent;
        boolean z10;
        float b9;
        int round;
        int i10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        ViewParent parent2;
        if (this.f3051t == null) {
            this.f3051t = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.C = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        float f10 = 0.0f;
        obtain.offsetLocation(0.0f, this.C);
        if (actionMasked != 0) {
            EdgeEffect edgeEffect = this.f3044e;
            EdgeEffect edgeEffect2 = this.f3045f;
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                q(motionEvent);
                                this.f3046i = (int) motionEvent.getY(motionEvent.findPointerIndex(this.f3056z));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.f3046i = (int) motionEvent.getY(actionIndex);
                            this.f3056z = motionEvent.getPointerId(actionIndex);
                        }
                    } else {
                        if (this.f3050s && getChildCount() > 0 && this.f3043d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                            e0.d.k(this);
                        }
                        this.f3056z = -1;
                        this.f3050s = false;
                        VelocityTracker velocityTracker = this.f3051t;
                        if (velocityTracker != null) {
                            velocityTracker.recycle();
                            this.f3051t = null;
                        }
                        a(0);
                        edgeEffect.onRelease();
                        edgeEffect2.onRelease();
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f3056z);
                    if (findPointerIndex == -1) {
                        Log.e("NestedScrollView", "Invalid pointerId=" + this.f3056z + " in onTouchEvent");
                    } else {
                        int y10 = (int) motionEvent.getY(findPointerIndex);
                        int i11 = this.f3046i - y10;
                        float x10 = motionEvent.getX(findPointerIndex) / getWidth();
                        float height = i11 / getHeight();
                        if (z0.d.a(edgeEffect) != 0.0f) {
                            b9 = -z0.d.b(edgeEffect, -height, x10);
                            if (z0.d.a(edgeEffect) == 0.0f) {
                                edgeEffect.onRelease();
                            }
                        } else {
                            if (z0.d.a(edgeEffect2) != 0.0f) {
                                b9 = z0.d.b(edgeEffect2, height, 1.0f - x10);
                                if (z0.d.a(edgeEffect2) == 0.0f) {
                                    edgeEffect2.onRelease();
                                }
                            }
                            round = Math.round(f10 * getHeight());
                            if (round != 0) {
                                invalidate();
                            }
                            i10 = i11 - round;
                            if (!this.f3050s && Math.abs(i10) > this.f3053w) {
                                parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                                this.f3050s = true;
                                i10 = i10 <= 0 ? i10 - this.f3053w : i10 + this.f3053w;
                            }
                            if (this.f3050s) {
                                boolean c10 = this.G.c(0, i10, 0, this.B, this.A);
                                int[] iArr = this.B;
                                int[] iArr2 = this.A;
                                if (c10) {
                                    i10 -= iArr[1];
                                    this.C += iArr2[1];
                                }
                                this.f3046i = y10 - iArr2[1];
                                int scrollY = getScrollY();
                                int scrollRange = getScrollRange();
                                int overScrollMode = getOverScrollMode();
                                if (overScrollMode != 0 && (overScrollMode != 1 || scrollRange <= 0)) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (r(i10, 0, getScrollY(), scrollRange)) {
                                    if (this.G.f(0) != null) {
                                        z14 = true;
                                    } else {
                                        z14 = false;
                                    }
                                    if (!z14) {
                                        z12 = true;
                                        int scrollY2 = getScrollY() - scrollY;
                                        iArr[1] = 0;
                                        this.G.e(0, scrollY2, 0, i10 - scrollY2, this.A, 0, iArr);
                                        int i12 = this.f3046i;
                                        int i13 = iArr2[1];
                                        this.f3046i = i12 - i13;
                                        this.C += i13;
                                        if (z11) {
                                            int i14 = i10 - iArr[1];
                                            int i15 = scrollY + i14;
                                            if (i15 < 0) {
                                                z0.d.b(edgeEffect, (-i14) / getHeight(), motionEvent.getX(findPointerIndex) / getWidth());
                                                if (!edgeEffect2.isFinished()) {
                                                    edgeEffect2.onRelease();
                                                }
                                            } else if (i15 > scrollRange) {
                                                z0.d.b(edgeEffect2, i14 / getHeight(), 1.0f - (motionEvent.getX(findPointerIndex) / getWidth()));
                                                if (!edgeEffect.isFinished()) {
                                                    edgeEffect.onRelease();
                                                }
                                            }
                                            if (!edgeEffect.isFinished() || !edgeEffect2.isFinished()) {
                                                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                                                e0.d.k(this);
                                                z13 = false;
                                                if (z13) {
                                                    this.f3051t.clear();
                                                }
                                            }
                                        }
                                        z13 = z12;
                                        if (z13) {
                                        }
                                    }
                                }
                                z12 = false;
                                int scrollY22 = getScrollY() - scrollY;
                                iArr[1] = 0;
                                this.G.e(0, scrollY22, 0, i10 - scrollY22, this.A, 0, iArr);
                                int i122 = this.f3046i;
                                int i132 = iArr2[1];
                                this.f3046i = i122 - i132;
                                this.C += i132;
                                if (z11) {
                                }
                                z13 = z12;
                                if (z13) {
                                }
                            }
                        }
                        f10 = b9;
                        round = Math.round(f10 * getHeight());
                        if (round != 0) {
                        }
                        i10 = i11 - round;
                        if (!this.f3050s) {
                            parent2 = getParent();
                            if (parent2 != null) {
                            }
                            this.f3050s = true;
                            if (i10 <= 0) {
                            }
                        }
                        if (this.f3050s) {
                        }
                    }
                }
            } else {
                VelocityTracker velocityTracker2 = this.f3051t;
                velocityTracker2.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, this.f3055y);
                int yVelocity = (int) velocityTracker2.getYVelocity(this.f3056z);
                if (Math.abs(yVelocity) >= this.f3054x) {
                    if (z0.d.a(edgeEffect) != 0.0f) {
                        if (t(edgeEffect, yVelocity)) {
                            edgeEffect.onAbsorb(yVelocity);
                        } else {
                            f(-yVelocity);
                        }
                    } else if (z0.d.a(edgeEffect2) != 0.0f) {
                        int i16 = -yVelocity;
                        if (t(edgeEffect2, i16)) {
                            edgeEffect2.onAbsorb(i16);
                        } else {
                            f(i16);
                        }
                    } else {
                        z10 = false;
                        if (!z10) {
                            int i17 = -yVelocity;
                            float f11 = i17;
                            if (!dispatchNestedPreFling(0.0f, f11)) {
                                dispatchNestedFling(0.0f, f11, true);
                                f(i17);
                            }
                        }
                    }
                    z10 = true;
                    if (!z10) {
                    }
                } else if (this.f3043d.springBack(getScrollX(), getScrollY(), 0, 0, 0, getScrollRange())) {
                    WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                    e0.d.k(this);
                }
                this.f3056z = -1;
                this.f3050s = false;
                VelocityTracker velocityTracker3 = this.f3051t;
                if (velocityTracker3 != null) {
                    velocityTracker3.recycle();
                    this.f3051t = null;
                }
                a(0);
                edgeEffect.onRelease();
                edgeEffect2.onRelease();
            }
        } else {
            if (getChildCount() == 0) {
                return false;
            }
            if (this.f3050s && (parent = getParent()) != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
            if (!this.f3043d.isFinished()) {
                this.f3043d.abortAnimation();
                a(1);
            }
            this.f3046i = (int) motionEvent.getY();
            this.f3056z = motionEvent.getPointerId(0);
            v(2, 0);
        }
        VelocityTracker velocityTracker4 = this.f3051t;
        if (velocityTracker4 != null) {
            velocityTracker4.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void p(int i10, int i11, int[] iArr) {
        int scrollY = getScrollY();
        scrollBy(0, i10);
        int scrollY2 = getScrollY() - scrollY;
        if (iArr != null) {
            iArr[1] = iArr[1] + scrollY2;
        }
        this.G.e(0, scrollY2, 0, i10 - scrollY2, null, i11, iArr);
    }

    public final void q(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f3056z) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.f3046i = (int) motionEvent.getY(i10);
            this.f3056z = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.f3051t;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(int i10, int i11, int i12, int i13) {
        boolean z10;
        boolean z11;
        boolean z12;
        getOverScrollMode();
        computeHorizontalScrollRange();
        computeHorizontalScrollExtent();
        computeVerticalScrollRange();
        computeVerticalScrollExtent();
        int i14 = i11 + 0;
        int i15 = i12 + i10;
        int i16 = i13 + 0;
        if (i14 > 0 || i14 < 0) {
            i14 = 0;
            z10 = true;
        } else {
            z10 = false;
        }
        if (i15 > i16) {
            i15 = i16;
        } else if (i15 < 0) {
            i15 = 0;
        } else {
            z11 = false;
            if (z11) {
                if (this.G.f(1) != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    this.f3043d.springBack(i14, i15, 0, 0, 0, getScrollRange());
                }
            }
            onOverScrolled(i14, i15, z10, z11);
            if (z10 && !z11) {
                return false;
            }
        }
        z11 = true;
        if (z11) {
        }
        onOverScrolled(i14, i15, z10, z11);
        return z10 ? true : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        if (!this.f3047p) {
            Rect rect = this.f3042c;
            view2.getDrawingRect(rect);
            offsetDescendantRectToMyCoords(view2, rect);
            int c10 = c(rect);
            if (c10 != 0) {
                scrollBy(0, c10);
            }
        } else {
            this.f3049r = view2;
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(@NonNull View view, Rect rect, boolean z10) {
        boolean z11;
        rect.offset(view.getLeft() - view.getScrollX(), view.getTop() - view.getScrollY());
        int c10 = c(rect);
        if (c10 != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (z10) {
                scrollBy(0, c10);
            } else {
                u(0, c10, false);
            }
        }
        return z11;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        VelocityTracker velocityTracker;
        if (z10 && (velocityTracker = this.f3051t) != null) {
            velocityTracker.recycle();
            this.f3051t = null;
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.f3047p = true;
        super.requestLayout();
    }

    public final boolean s(int i10, int i11, int i12) {
        boolean z10;
        int i13;
        boolean z11;
        boolean z12;
        boolean z13;
        int height = getHeight();
        int scrollY = getScrollY();
        int i14 = height + scrollY;
        if (i10 == 33) {
            z10 = true;
        } else {
            z10 = false;
        }
        ArrayList<View> focusables = getFocusables(2);
        int size = focusables.size();
        View view = null;
        boolean z14 = false;
        for (int i15 = 0; i15 < size; i15++) {
            View view2 = focusables.get(i15);
            int top = view2.getTop();
            int bottom = view2.getBottom();
            if (i11 < bottom && top < i12) {
                if (i11 < top && bottom < i12) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (view == null) {
                    view = view2;
                    z14 = z12;
                } else {
                    if ((z10 && top < view.getTop()) || (!z10 && bottom > view.getBottom())) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z14) {
                        if (z12) {
                            if (!z13) {
                            }
                            view = view2;
                        }
                    } else if (z12) {
                        view = view2;
                        z14 = true;
                    } else {
                        if (!z13) {
                        }
                        view = view2;
                    }
                }
            }
        }
        if (view == null) {
            view = this;
        }
        if (i11 >= scrollY && i12 <= i14) {
            z11 = false;
        } else {
            if (z10) {
                i13 = i11 - scrollY;
            } else {
                i13 = i12 - i14;
            }
            d(i13);
            z11 = true;
        }
        if (view != findFocus()) {
            view.requestFocus(i10);
        }
        return z11;
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
            int width2 = childAt.getWidth() + layoutParams.leftMargin + layoutParams.rightMargin;
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int height2 = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            if (width < width2 && i10 >= 0) {
                if (width + i10 > width2) {
                    i10 = width2 - width;
                }
            } else {
                i10 = 0;
            }
            if (height < height2 && i11 >= 0) {
                if (height + i11 > height2) {
                    i11 = height2 - height;
                }
            } else {
                i11 = 0;
            }
            if (i10 != getScrollX() || i11 != getScrollY()) {
                super.scrollTo(i10, i11);
            }
        }
    }

    public void setFillViewport(boolean z10) {
        if (z10 != this.u) {
            this.u = z10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        q qVar = this.G;
        if (qVar.f32881d) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.i.z(qVar.f32880c);
        }
        qVar.f32881d = z10;
    }

    public void setSmoothScrollingEnabled(boolean z10) {
        this.f3052v = z10;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return v(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        a(0);
    }

    public final boolean t(@NonNull EdgeEffect edgeEffect, int i10) {
        if (i10 > 0) {
            return true;
        }
        float a10 = z0.d.a(edgeEffect) * getHeight();
        float abs = Math.abs(-i10) * 0.35f;
        float f10 = this.f3040a * 0.015f;
        double log = Math.log(abs / f10);
        double d5 = I;
        if (((float) (Math.exp((d5 / (d5 - 1.0d)) * log) * f10)) < a10) {
            return true;
        }
        return false;
    }

    public final void u(int i10, int i11, boolean z10) {
        if (getChildCount() == 0) {
            return;
        }
        if (AnimationUtils.currentAnimationTimeMillis() - this.f3041b > 250) {
            View childAt = getChildAt(0);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            int height = childAt.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int scrollY = getScrollY();
            this.f3043d.startScroll(getScrollX(), scrollY, 0, Math.max(0, Math.min(i11 + scrollY, Math.max(0, height - height2))) - scrollY, 250);
            if (z10) {
                v(2, 1);
            } else {
                a(1);
            }
            this.D = getScrollY();
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        } else {
            if (!this.f3043d.isFinished()) {
                this.f3043d.abortAnimation();
                a(1);
            }
            scrollBy(i10, i11);
        }
        this.f3041b = AnimationUtils.currentAnimationTimeMillis();
    }

    public final boolean v(int i10, int i11) {
        return this.G.g(i10, i11);
    }

    public final boolean w(MotionEvent motionEvent) {
        boolean z10;
        EdgeEffect edgeEffect = this.f3044e;
        if (z0.d.a(edgeEffect) != 0.0f) {
            z0.d.b(edgeEffect, 0.0f, motionEvent.getX() / getWidth());
            z10 = true;
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.f3045f;
        if (z0.d.a(edgeEffect2) != 0.0f) {
            z0.d.b(edgeEffect2, 0.0f, 1.0f - (motionEvent.getX() / getWidth()));
            return true;
        }
        return z10;
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10) {
        if (getChildCount() <= 0) {
            super.addView(view, i10);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (getChildCount() <= 0) {
            super.addView(view, i10, layoutParams);
            return;
        }
        throw new IllegalStateException("ScrollView can host only one direct child");
    }

    public void setOnScrollChangeListener(c cVar) {
    }
}
