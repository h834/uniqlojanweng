package androidx.swiperefreshlayout.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.ListView;
import androidx.annotation.NonNull;
import java.util.WeakHashMap;
import v0.e0;
import v0.o;
import v0.p;
import v0.p0;
import v0.q;
import v0.r;
import v0.s;
import v0.t;
import w4.d;

/* loaded from: classes.dex */
public class SwipeRefreshLayout extends ViewGroup implements s, r, o, p {
    public static final int[] S = {R.attr.enabled};
    public final DecelerateInterpolator A;
    public w4.a B;
    public int C;
    public int D;
    public final int E;
    public final int F;
    public int G;
    public w4.d H;
    public w4.e I;
    public w4.f J;
    public w4.g K;
    public w4.g L;
    public boolean M;
    public int N;
    public boolean O;
    public final a P;
    public final c Q;
    public final d R;

    /* renamed from: a, reason: collision with root package name */
    public View f5843a;

    /* renamed from: b, reason: collision with root package name */
    public f f5844b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f5845c;

    /* renamed from: d, reason: collision with root package name */
    public final int f5846d;

    /* renamed from: e, reason: collision with root package name */
    public float f5847e;

    /* renamed from: f, reason: collision with root package name */
    public float f5848f;

    /* renamed from: i, reason: collision with root package name */
    public final t f5849i;

    /* renamed from: p, reason: collision with root package name */
    public final q f5850p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f5851q;

    /* renamed from: r, reason: collision with root package name */
    public final int[] f5852r;

    /* renamed from: s, reason: collision with root package name */
    public final int[] f5853s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5854t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public int f5855v;

    /* renamed from: w, reason: collision with root package name */
    public float f5856w;

    /* renamed from: x, reason: collision with root package name */
    public float f5857x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5858y;

    /* renamed from: z, reason: collision with root package name */
    public int f5859z;

    /* loaded from: classes.dex */
    public class c extends Animation {
        public c() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.getClass();
            int abs = swipeRefreshLayout.F - Math.abs(swipeRefreshLayout.E);
            swipeRefreshLayout.setTargetOffsetTopAndBottom((swipeRefreshLayout.D + ((int) ((abs - r0) * f10))) - swipeRefreshLayout.B.getTop());
            w4.d dVar = swipeRefreshLayout.H;
            float f11 = 1.0f - f10;
            d.a aVar = dVar.f33908a;
            if (f11 != aVar.f33928p) {
                aVar.f33928p = f11;
            }
            dVar.invalidateSelf();
        }
    }

    /* loaded from: classes.dex */
    public class d extends Animation {
        public d() {
        }

        @Override // android.view.animation.Animation
        public final void applyTransformation(float f10, Transformation transformation) {
            SwipeRefreshLayout.this.f(f10);
        }
    }

    /* loaded from: classes.dex */
    public interface e {
    }

    /* loaded from: classes.dex */
    public interface f {
        void l();
    }

    public SwipeRefreshLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5845c = false;
        this.f5847e = -1.0f;
        this.f5851q = new int[2];
        this.f5852r = new int[2];
        this.f5853s = new int[2];
        this.f5859z = -1;
        this.C = -1;
        this.P = new a();
        this.Q = new c();
        this.R = new d();
        this.f5846d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.u = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.A = new DecelerateInterpolator(2.0f);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        this.N = (int) (displayMetrics.density * 40.0f);
        this.B = new w4.a(getContext());
        w4.d dVar = new w4.d(getContext());
        this.H = dVar;
        dVar.c(1);
        this.B.setImageDrawable(this.H);
        this.B.setVisibility(8);
        addView(this.B);
        setChildrenDrawingOrderEnabled(true);
        int i10 = (int) (displayMetrics.density * 64.0f);
        this.F = i10;
        this.f5847e = i10;
        this.f5849i = new t();
        this.f5850p = new q(this);
        setNestedScrollingEnabled(true);
        int i11 = -this.N;
        this.f5855v = i11;
        this.E = i11;
        f(1.0f);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, S);
        setEnabled(obtainStyledAttributes.getBoolean(0, true));
        obtainStyledAttributes.recycle();
    }

    private void setColorViewAlpha(int i10) {
        this.B.getBackground().setAlpha(i10);
        this.H.setAlpha(i10);
    }

    public final boolean b() {
        View view = this.f5843a;
        if (view instanceof ListView) {
            return z0.g.a((ListView) view, -1);
        }
        return view.canScrollVertically(-1);
    }

    public final void c() {
        if (this.f5843a == null) {
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                View childAt = getChildAt(i10);
                if (!childAt.equals(this.B)) {
                    this.f5843a = childAt;
                    return;
                }
            }
        }
    }

    public final void d(float f10) {
        if (f10 > this.f5847e) {
            h(true, true);
            return;
        }
        this.f5845c = false;
        w4.d dVar = this.H;
        d.a aVar = dVar.f33908a;
        aVar.f33918e = 0.0f;
        aVar.f33919f = 0.0f;
        dVar.invalidateSelf();
        b bVar = new b();
        this.D = this.f5855v;
        d dVar2 = this.R;
        dVar2.reset();
        dVar2.setDuration(200L);
        dVar2.setInterpolator(this.A);
        w4.a aVar2 = this.B;
        aVar2.f33899a = bVar;
        aVar2.clearAnimation();
        this.B.startAnimation(dVar2);
        w4.d dVar3 = this.H;
        d.a aVar3 = dVar3.f33908a;
        if (aVar3.f33926n) {
            aVar3.f33926n = false;
        }
        dVar3.invalidateSelf();
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return this.f5850p.a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return this.f5850p.b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return this.f5850p.c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return this.f5850p.e(i10, i11, i12, i13, iArr, 0, null);
    }

    public final void e(float f10) {
        w4.d dVar = this.H;
        d.a aVar = dVar.f33908a;
        boolean z10 = true;
        if (!aVar.f33926n) {
            aVar.f33926n = true;
        }
        dVar.invalidateSelf();
        float min = Math.min(1.0f, Math.abs(f10 / this.f5847e));
        float max = (((float) Math.max(min - 0.4d, 0.0d)) * 5.0f) / 3.0f;
        float abs = Math.abs(f10) - this.f5847e;
        int i10 = this.G;
        if (i10 <= 0) {
            i10 = this.F;
        }
        float f11 = i10;
        double max2 = Math.max(0.0f, Math.min(abs, f11 * 2.0f) / f11) / 4.0f;
        float pow = ((float) (max2 - Math.pow(max2, 2.0d))) * 2.0f;
        int i11 = this.E + ((int) ((f11 * min) + (f11 * pow * 2.0f)));
        if (this.B.getVisibility() != 0) {
            this.B.setVisibility(0);
        }
        this.B.setScaleX(1.0f);
        this.B.setScaleY(1.0f);
        if (f10 < this.f5847e) {
            if (this.H.f33908a.f33932t > 76) {
                w4.g gVar = this.K;
                if (gVar == null || !gVar.hasStarted() || gVar.hasEnded()) {
                    z10 = false;
                }
                if (!z10) {
                    w4.g gVar2 = new w4.g(this, this.H.f33908a.f33932t, 76);
                    gVar2.setDuration(300L);
                    w4.a aVar2 = this.B;
                    aVar2.f33899a = null;
                    aVar2.clearAnimation();
                    this.B.startAnimation(gVar2);
                    this.K = gVar2;
                }
            }
        } else if (this.H.f33908a.f33932t < 255) {
            w4.g gVar3 = this.L;
            if (gVar3 == null || !gVar3.hasStarted() || gVar3.hasEnded()) {
                z10 = false;
            }
            if (!z10) {
                w4.g gVar4 = new w4.g(this, this.H.f33908a.f33932t, 255);
                gVar4.setDuration(300L);
                w4.a aVar3 = this.B;
                aVar3.f33899a = null;
                aVar3.clearAnimation();
                this.B.startAnimation(gVar4);
                this.L = gVar4;
            }
        }
        w4.d dVar2 = this.H;
        float min2 = Math.min(0.8f, max * 0.8f);
        d.a aVar4 = dVar2.f33908a;
        aVar4.f33918e = 0.0f;
        aVar4.f33919f = min2;
        dVar2.invalidateSelf();
        w4.d dVar3 = this.H;
        float min3 = Math.min(1.0f, max);
        d.a aVar5 = dVar3.f33908a;
        if (min3 != aVar5.f33928p) {
            aVar5.f33928p = min3;
        }
        dVar3.invalidateSelf();
        w4.d dVar4 = this.H;
        dVar4.f33908a.f33920g = ((pow * 2.0f) + ((max * 0.4f) - 0.25f)) * 0.5f;
        dVar4.invalidateSelf();
        setTargetOffsetTopAndBottom(i11 - this.f5855v);
    }

    public final void f(float f10) {
        setTargetOffsetTopAndBottom((this.D + ((int) ((this.E - r0) * f10))) - this.B.getTop());
    }

    public final void g() {
        this.B.clearAnimation();
        this.H.stop();
        this.B.setVisibility(8);
        setColorViewAlpha(255);
        setTargetOffsetTopAndBottom(this.E - this.f5855v);
        this.f5855v = this.B.getTop();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        int i12 = this.C;
        if (i12 < 0) {
            return i11;
        }
        if (i11 == i10 - 1) {
            return i12;
        }
        if (i11 >= i12) {
            return i11 + 1;
        }
        return i11;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t tVar = this.f5849i;
        return tVar.f32884b | tVar.f32883a;
    }

    public int getProgressCircleDiameter() {
        return this.N;
    }

    public int getProgressViewEndOffset() {
        return this.F;
    }

    public int getProgressViewStartOffset() {
        return this.E;
    }

    public final void h(boolean z10, boolean z11) {
        if (this.f5845c != z10) {
            this.M = z11;
            c();
            this.f5845c = z10;
            a aVar = this.P;
            if (z10) {
                this.D = this.f5855v;
                c cVar = this.Q;
                cVar.reset();
                cVar.setDuration(200L);
                cVar.setInterpolator(this.A);
                if (aVar != null) {
                    this.B.f33899a = aVar;
                }
                this.B.clearAnimation();
                this.B.startAnimation(cVar);
                return;
            }
            w4.f fVar = new w4.f(this);
            this.J = fVar;
            fVar.setDuration(150L);
            w4.a aVar2 = this.B;
            aVar2.f33899a = aVar;
            aVar2.clearAnimation();
            this.B.startAnimation(this.J);
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        if (this.f5850p.f(0) == null) {
            return false;
        }
        return true;
    }

    public final void i(float f10) {
        float f11 = this.f5857x;
        float f12 = f10 - f11;
        int i10 = this.f5846d;
        if (f12 > i10 && !this.f5858y) {
            this.f5856w = f11 + i10;
            this.f5858y = true;
            this.H.setAlpha(76);
        }
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.f5850p.f32881d;
    }

    @Override // v0.s
    public final void j(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        int i15;
        if (i14 != 0) {
            return;
        }
        int i16 = iArr[1];
        int[] iArr2 = this.f5852r;
        if (i14 == 0) {
            this.f5850p.d(i10, i11, i12, i13, iArr2, i14, iArr);
        }
        int i17 = i13 - (iArr[1] - i16);
        if (i17 == 0) {
            i15 = i13 + this.f5852r[1];
        } else {
            i15 = i17;
        }
        if (i15 < 0 && !b()) {
            float abs = this.f5848f + Math.abs(i15);
            this.f5848f = abs;
            e(abs);
            iArr[1] = iArr[1] + i17;
        }
    }

    @Override // v0.r
    public final void k(View view, int i10, int i11, int i12, int i13, int i14) {
        j(view, i10, i11, i12, i13, i14, this.f5853s);
    }

    @Override // v0.r
    public final boolean l(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            return onStartNestedScroll(view, view2, i10);
        }
        return false;
    }

    @Override // v0.r
    public final void m(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // v0.r
    public final void n(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // v0.r
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        c();
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 0;
        if (!isEnabled() || b() || this.f5845c || this.f5854t) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == this.f5859z) {
                                if (actionIndex == 0) {
                                    i10 = 1;
                                }
                                this.f5859z = motionEvent.getPointerId(i10);
                            }
                        }
                    }
                } else {
                    int i11 = this.f5859z;
                    if (i11 == -1) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but don't have an active pointer id.");
                        return false;
                    }
                    int findPointerIndex = motionEvent.findPointerIndex(i11);
                    if (findPointerIndex < 0) {
                        return false;
                    }
                    i(motionEvent.getY(findPointerIndex));
                }
            }
            this.f5858y = false;
            this.f5859z = -1;
        } else {
            setTargetOffsetTopAndBottom(this.E - this.B.getTop());
            int pointerId = motionEvent.getPointerId(0);
            this.f5859z = pointerId;
            this.f5858y = false;
            int findPointerIndex2 = motionEvent.findPointerIndex(pointerId);
            if (findPointerIndex2 < 0) {
                return false;
            }
            this.f5857x = motionEvent.getY(findPointerIndex2);
        }
        return this.f5858y;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.f5843a == null) {
            c();
        }
        View view = this.f5843a;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.B.getMeasuredWidth();
        int measuredHeight2 = this.B.getMeasuredHeight();
        int i14 = measuredWidth / 2;
        int i15 = measuredWidth2 / 2;
        int i16 = this.f5855v;
        this.B.layout(i14 - i15, i16, i14 + i15, measuredHeight2 + i16);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (this.f5843a == null) {
            c();
        }
        View view = this.f5843a;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.B.measure(View.MeasureSpec.makeMeasureSpec(this.N, 1073741824), View.MeasureSpec.makeMeasureSpec(this.N, 1073741824));
        this.C = -1;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == this.B) {
                this.C = i12;
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        return dispatchNestedFling(f10, f11, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return dispatchNestedPreFling(f10, f11);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        if (i11 > 0) {
            float f10 = this.f5848f;
            if (f10 > 0.0f) {
                float f11 = i11;
                if (f11 > f10) {
                    iArr[1] = (int) f10;
                    this.f5848f = 0.0f;
                } else {
                    this.f5848f = f10 - f11;
                    iArr[1] = i11;
                }
                e(this.f5848f);
            }
        }
        int i12 = i10 - iArr[0];
        int i13 = i11 - iArr[1];
        int[] iArr2 = this.f5851q;
        if (dispatchNestedPreScroll(i12, i13, iArr2, null)) {
            iArr[0] = iArr[0] + iArr2[0];
            iArr[1] = iArr[1] + iArr2[1];
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        j(view, i10, i11, i12, i13, 0, this.f5853s);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        this.f5849i.f32883a = i10;
        startNestedScroll(i10 & 2);
        this.f5848f = 0.0f;
        this.f5854t = true;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        g gVar = (g) parcelable;
        super.onRestoreInstanceState(gVar.getSuperState());
        setRefreshing(gVar.f5864a);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        return new g(super.onSaveInstanceState(), this.f5845c);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if (isEnabled() && !this.f5845c && (i10 & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.f5849i.f32883a = 0;
        this.f5854t = false;
        float f10 = this.f5848f;
        if (f10 > 0.0f) {
            d(f10);
            this.f5848f = 0.0f;
        }
        stopNestedScroll();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int i10 = 0;
        if (!isEnabled() || b() || this.f5845c || this.f5854t) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        return false;
                    }
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            int actionIndex = motionEvent.getActionIndex();
                            if (motionEvent.getPointerId(actionIndex) == this.f5859z) {
                                if (actionIndex == 0) {
                                    i10 = 1;
                                }
                                this.f5859z = motionEvent.getPointerId(i10);
                            }
                        }
                    } else {
                        int actionIndex2 = motionEvent.getActionIndex();
                        if (actionIndex2 < 0) {
                            Log.e("SwipeRefreshLayout", "Got ACTION_POINTER_DOWN event but have an invalid action index.");
                            return false;
                        }
                        this.f5859z = motionEvent.getPointerId(actionIndex2);
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.f5859z);
                    if (findPointerIndex < 0) {
                        Log.e("SwipeRefreshLayout", "Got ACTION_MOVE event but have an invalid active pointer id.");
                        return false;
                    }
                    float y10 = motionEvent.getY(findPointerIndex);
                    i(y10);
                    if (this.f5858y) {
                        float f10 = (y10 - this.f5856w) * 0.5f;
                        if (f10 <= 0.0f) {
                            return false;
                        }
                        getParent().requestDisallowInterceptTouchEvent(true);
                        e(f10);
                    }
                }
            } else {
                int findPointerIndex2 = motionEvent.findPointerIndex(this.f5859z);
                if (findPointerIndex2 < 0) {
                    Log.e("SwipeRefreshLayout", "Got ACTION_UP event but don't have an active pointer id.");
                    return false;
                }
                if (this.f5858y) {
                    float y11 = (motionEvent.getY(findPointerIndex2) - this.f5856w) * 0.5f;
                    this.f5858y = false;
                    d(y11);
                }
                this.f5859z = -1;
                return false;
            }
        } else {
            this.f5859z = motionEvent.getPointerId(0);
            this.f5858y = false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        ViewParent parent;
        View view = this.f5843a;
        if (view != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (!e0.i.p(view)) {
                if (!this.O && (parent = getParent()) != null) {
                    parent.requestDisallowInterceptTouchEvent(z10);
                    return;
                }
                return;
            }
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public void setAnimationProgress(float f10) {
        this.B.setScaleX(f10);
        this.B.setScaleY(f10);
    }

    @Deprecated
    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setColorSchemeColors(int... iArr) {
        c();
        w4.d dVar = this.H;
        d.a aVar = dVar.f33908a;
        aVar.f33921i = iArr;
        aVar.a(0);
        aVar.a(0);
        dVar.invalidateSelf();
    }

    public void setColorSchemeResources(int... iArr) {
        Context context = getContext();
        int[] iArr2 = new int[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            iArr2[i10] = j0.a.getColor(context, iArr[i10]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setDistanceToTriggerSync(int i10) {
        this.f5847e = i10;
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (!z10) {
            g();
        }
    }

    @Deprecated
    public void setLegacyRequestDisallowInterceptTouchEventEnabled(boolean z10) {
        this.O = z10;
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        q qVar = this.f5850p;
        if (qVar.f32881d) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.i.z(qVar.f32880c);
        }
        qVar.f32881d = z10;
    }

    public void setOnRefreshListener(f fVar) {
        this.f5844b = fVar;
    }

    @Deprecated
    public void setProgressBackgroundColor(int i10) {
        setProgressBackgroundColorSchemeResource(i10);
    }

    public void setProgressBackgroundColorSchemeColor(int i10) {
        this.B.setBackgroundColor(i10);
    }

    public void setProgressBackgroundColorSchemeResource(int i10) {
        setProgressBackgroundColorSchemeColor(j0.a.getColor(getContext(), i10));
    }

    public void setRefreshing(boolean z10) {
        if (z10 && this.f5845c != z10) {
            this.f5845c = z10;
            setTargetOffsetTopAndBottom((this.F + this.E) - this.f5855v);
            this.M = false;
            this.B.setVisibility(0);
            this.H.setAlpha(255);
            w4.e eVar = new w4.e(this);
            this.I = eVar;
            eVar.setDuration(this.u);
            a aVar = this.P;
            if (aVar != null) {
                this.B.f33899a = aVar;
            }
            this.B.clearAnimation();
            this.B.startAnimation(this.I);
            return;
        }
        h(z10, false);
    }

    public void setSize(int i10) {
        if (i10 != 0 && i10 != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i10 == 0) {
            this.N = (int) (displayMetrics.density * 56.0f);
        } else {
            this.N = (int) (displayMetrics.density * 40.0f);
        }
        this.B.setImageDrawable(null);
        this.H.c(i10);
        this.B.setImageDrawable(this.H);
    }

    public void setSlingshotDistance(int i10) {
        this.G = i10;
    }

    public void setTargetOffsetTopAndBottom(int i10) {
        this.B.bringToFront();
        w4.a aVar = this.B;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        aVar.offsetTopAndBottom(i10);
        this.f5855v = this.B.getTop();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return this.f5850p.g(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        this.f5850p.h(0);
    }

    /* loaded from: classes.dex */
    public static class g extends View.BaseSavedState {
        public static final Parcelable.Creator<g> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public final boolean f5864a;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<g> {
            @Override // android.os.Parcelable.Creator
            public final g createFromParcel(Parcel parcel) {
                return new g(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final g[] newArray(int i10) {
                return new g[i10];
            }
        }

        public g(Parcelable parcelable, boolean z10) {
            super(parcelable);
            this.f5864a = z10;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeByte(this.f5864a ? (byte) 1 : (byte) 0);
        }

        public g(Parcel parcel) {
            super(parcel);
            this.f5864a = parcel.readByte() != 0;
        }
    }

    /* loaded from: classes.dex */
    public class a implements Animation.AnimationListener {
        public a() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            f fVar;
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            if (swipeRefreshLayout.f5845c) {
                swipeRefreshLayout.H.setAlpha(255);
                swipeRefreshLayout.H.start();
                if (swipeRefreshLayout.M && (fVar = swipeRefreshLayout.f5844b) != null) {
                    fVar.l();
                }
                swipeRefreshLayout.f5855v = swipeRefreshLayout.B.getTop();
                return;
            }
            swipeRefreshLayout.g();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    /* loaded from: classes.dex */
    public class b implements Animation.AnimationListener {
        public b() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationEnd(Animation animation) {
            SwipeRefreshLayout swipeRefreshLayout = SwipeRefreshLayout.this;
            swipeRefreshLayout.getClass();
            w4.f fVar = new w4.f(swipeRefreshLayout);
            swipeRefreshLayout.J = fVar;
            fVar.setDuration(150L);
            w4.a aVar = swipeRefreshLayout.B;
            aVar.f33899a = null;
            aVar.clearAnimation();
            swipeRefreshLayout.B.startAnimation(swipeRefreshLayout.J);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public final void onAnimationStart(Animation animation) {
        }
    }

    @Override // v0.o
    public final void a(int i10) {
    }

    public void setOnChildScrollUpCallback(e eVar) {
    }
}
