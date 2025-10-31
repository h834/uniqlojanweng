package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.a;
import com.uniqlo.sg.catalogue.R;
import i.g;
import java.util.WeakHashMap;
import v0.e0;
import v0.v0;

/* loaded from: classes.dex */
public class ActionBarOverlayLayout extends ViewGroup implements b0, v0.r, v0.s {
    public static final int[] J = {R.attr.actionBarSize, android.R.attr.windowContentOverlay};

    @NonNull
    public v0.v0 A;

    @NonNull
    public v0.v0 B;
    public d C;
    public OverScroller D;
    public ViewPropertyAnimator E;
    public final a F;
    public final b G;
    public final c H;
    public final v0.t I;

    /* renamed from: a, reason: collision with root package name */
    public int f2315a;

    /* renamed from: b, reason: collision with root package name */
    public int f2316b;

    /* renamed from: c, reason: collision with root package name */
    public ContentFrameLayout f2317c;

    /* renamed from: d, reason: collision with root package name */
    public ActionBarContainer f2318d;

    /* renamed from: e, reason: collision with root package name */
    public c0 f2319e;

    /* renamed from: f, reason: collision with root package name */
    public Drawable f2320f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2321i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2322p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2323q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f2324r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f2325s;

    /* renamed from: t, reason: collision with root package name */
    public int f2326t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public final Rect f2327v;

    /* renamed from: w, reason: collision with root package name */
    public final Rect f2328w;

    /* renamed from: x, reason: collision with root package name */
    public final Rect f2329x;

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public v0.v0 f2330y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public v0.v0 f2331z;

    /* loaded from: classes.dex */
    public class a extends AnimatorListenerAdapter {
        public a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.E = null;
            actionBarOverlayLayout.f2325s = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.E = null;
            actionBarOverlayLayout.f2325s = false;
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.E = actionBarOverlayLayout.f2318d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.F);
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.q();
            actionBarOverlayLayout.E = actionBarOverlayLayout.f2318d.animate().translationY(-actionBarOverlayLayout.f2318d.getHeight()).setListener(actionBarOverlayLayout.F);
        }
    }

    /* loaded from: classes.dex */
    public interface d {
    }

    /* loaded from: classes.dex */
    public static class e extends ViewGroup.MarginLayoutParams {
        public e(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public e() {
            super(-1, -1);
        }

        public e(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    public ActionBarOverlayLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2316b = 0;
        this.f2327v = new Rect();
        this.f2328w = new Rect();
        this.f2329x = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        v0.v0 v0Var = v0.v0.f32912b;
        this.f2330y = v0Var;
        this.f2331z = v0Var;
        this.A = v0Var;
        this.B = v0Var;
        this.F = new a();
        this.G = new b();
        this.H = new c();
        r(context);
        this.I = new v0.t();
    }

    public static boolean p(@NonNull FrameLayout frameLayout, @NonNull Rect rect, boolean z10) {
        boolean z11;
        e eVar = (e) frameLayout.getLayoutParams();
        int i10 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin;
        int i11 = rect.left;
        if (i10 != i11) {
            ((ViewGroup.MarginLayoutParams) eVar).leftMargin = i11;
            z11 = true;
        } else {
            z11 = false;
        }
        int i12 = ((ViewGroup.MarginLayoutParams) eVar).topMargin;
        int i13 = rect.top;
        if (i12 != i13) {
            ((ViewGroup.MarginLayoutParams) eVar).topMargin = i13;
            z11 = true;
        }
        int i14 = ((ViewGroup.MarginLayoutParams) eVar).rightMargin;
        int i15 = rect.right;
        if (i14 != i15) {
            ((ViewGroup.MarginLayoutParams) eVar).rightMargin = i15;
            z11 = true;
        }
        if (z10) {
            int i16 = ((ViewGroup.MarginLayoutParams) eVar).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = i17;
                return true;
            }
        }
        return z11;
    }

    @Override // androidx.appcompat.widget.b0
    public final boolean a() {
        s();
        return this.f2319e.a();
    }

    @Override // androidx.appcompat.widget.b0
    public final void b() {
        s();
        this.f2319e.b();
    }

    @Override // androidx.appcompat.widget.b0
    public final void c(androidx.appcompat.view.menu.f fVar, g.d dVar) {
        s();
        this.f2319e.c(fVar, dVar);
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof e;
    }

    @Override // androidx.appcompat.widget.b0
    public final boolean d() {
        s();
        return this.f2319e.d();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i10;
        super.draw(canvas);
        if (this.f2320f != null && !this.f2321i) {
            if (this.f2318d.getVisibility() == 0) {
                i10 = (int) (this.f2318d.getTranslationY() + this.f2318d.getBottom() + 0.5f);
            } else {
                i10 = 0;
            }
            this.f2320f.setBounds(0, i10, getWidth(), this.f2320f.getIntrinsicHeight() + i10);
            this.f2320f.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.b0
    public final boolean e() {
        s();
        return this.f2319e.e();
    }

    @Override // androidx.appcompat.widget.b0
    public final boolean f() {
        s();
        return this.f2319e.f();
    }

    @Override // android.view.View
    public final boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    @Override // androidx.appcompat.widget.b0
    public final boolean g() {
        s();
        return this.f2319e.g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new e(getContext(), attributeSet);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.f2318d;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        v0.t tVar = this.I;
        return tVar.f32884b | tVar.f32883a;
    }

    public CharSequence getTitle() {
        s();
        return this.f2319e.getTitle();
    }

    @Override // androidx.appcompat.widget.b0
    public final void h(int i10) {
        s();
        if (i10 != 2) {
            if (i10 != 5) {
                if (i10 == 109) {
                    setOverlayMode(true);
                    return;
                }
                return;
            }
            this.f2319e.r();
            return;
        }
        this.f2319e.q();
    }

    @Override // androidx.appcompat.widget.b0
    public final void i() {
        s();
        this.f2319e.h();
    }

    @Override // v0.s
    public final void j(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        k(view, i10, i11, i12, i13, i14);
    }

    @Override // v0.r
    public final void k(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // v0.r
    public final boolean l(View view, View view2, int i10, int i11) {
        if (i11 == 0 && onStartNestedScroll(view, view2, i10)) {
            return true;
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

    @Override // android.view.View
    public final WindowInsets onApplyWindowInsets(@NonNull WindowInsets windowInsets) {
        s();
        v0.v0 i10 = v0.v0.i(this, windowInsets);
        boolean p10 = p(this.f2318d, new Rect(i10.c(), i10.e(), i10.d(), i10.b()), false);
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        Rect rect = this.f2327v;
        e0.i.b(this, i10, rect);
        int i11 = rect.left;
        int i12 = rect.top;
        int i13 = rect.right;
        int i14 = rect.bottom;
        v0.k kVar = i10.f32913a;
        v0.v0 l10 = kVar.l(i11, i12, i13, i14);
        this.f2330y = l10;
        boolean z10 = true;
        if (!this.f2331z.equals(l10)) {
            this.f2331z = this.f2330y;
            p10 = true;
        }
        Rect rect2 = this.f2328w;
        if (!rect2.equals(rect)) {
            rect2.set(rect);
        } else {
            z10 = p10;
        }
        if (z10) {
            requestLayout();
        }
        return kVar.a().f32913a.c().f32913a.b().h();
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r(getContext());
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        e0.h.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        q();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                e eVar = (e) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) eVar).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) eVar).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        int measuredHeight;
        v0.e bVar;
        s();
        measureChildWithMargins(this.f2318d, i10, 0, i11, 0);
        e eVar = (e) this.f2318d.getLayoutParams();
        int max = Math.max(0, this.f2318d.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar).leftMargin + ((ViewGroup.MarginLayoutParams) eVar).rightMargin);
        int max2 = Math.max(0, this.f2318d.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar).topMargin + ((ViewGroup.MarginLayoutParams) eVar).bottomMargin);
        int combineMeasuredStates = View.combineMeasuredStates(0, this.f2318d.getMeasuredState());
        WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
        if ((e0.d.g(this) & 256) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            measuredHeight = this.f2315a;
            if (this.f2323q && this.f2318d.getTabContainer() != null) {
                measuredHeight += this.f2315a;
            }
        } else {
            measuredHeight = this.f2318d.getVisibility() != 8 ? this.f2318d.getMeasuredHeight() : 0;
        }
        Rect rect = this.f2327v;
        Rect rect2 = this.f2329x;
        rect2.set(rect);
        v0.v0 v0Var = this.f2330y;
        this.A = v0Var;
        if (!this.f2322p && !z10) {
            rect2.top += measuredHeight;
            rect2.bottom += 0;
            this.A = v0Var.f32913a.l(0, measuredHeight, 0, 0);
        } else {
            m0.b b9 = m0.b.b(v0Var.c(), this.A.e() + measuredHeight, this.A.d(), this.A.b() + 0);
            v0.v0 v0Var2 = this.A;
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 30) {
                bVar = new v0.d(v0Var2);
            } else if (i12 >= 29) {
                bVar = new v0.c(v0Var2);
            } else {
                bVar = new v0.b(v0Var2);
            }
            bVar.g(b9);
            this.A = bVar.b();
        }
        p(this.f2317c, rect2, true);
        if (!this.B.equals(this.A)) {
            v0.v0 v0Var3 = this.A;
            this.B = v0Var3;
            v0.e0.b(this.f2317c, v0Var3);
        }
        measureChildWithMargins(this.f2317c, i10, 0, i11, 0);
        e eVar2 = (e) this.f2317c.getLayoutParams();
        int max3 = Math.max(max, this.f2317c.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) eVar2).leftMargin + ((ViewGroup.MarginLayoutParams) eVar2).rightMargin);
        int max4 = Math.max(max2, this.f2317c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) eVar2).topMargin + ((ViewGroup.MarginLayoutParams) eVar2).bottomMargin);
        int combineMeasuredStates2 = View.combineMeasuredStates(combineMeasuredStates, this.f2317c.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(getPaddingRight() + getPaddingLeft() + max3, getSuggestedMinimumWidth()), i10, combineMeasuredStates2), View.resolveSizeAndState(Math.max(getPaddingBottom() + getPaddingTop() + max4, getSuggestedMinimumHeight()), i11, combineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        boolean z11 = false;
        if (!this.f2324r || !z10) {
            return false;
        }
        this.D.fling(0, 0, 0, (int) f11, 0, 0, Integer.MIN_VALUE, a.e.API_PRIORITY_OTHER);
        if (this.D.getFinalY() > this.f2318d.getHeight()) {
            z11 = true;
        }
        if (z11) {
            q();
            this.H.run();
        } else {
            q();
            this.G.run();
        }
        this.f2325s = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.f2326t + i11;
        this.f2326t = i14;
        setActionBarHideOffset(i14);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        i.v vVar;
        m.g gVar;
        this.I.f32883a = i10;
        this.f2326t = getActionBarHideOffset();
        q();
        d dVar = this.C;
        if (dVar != null && (gVar = (vVar = (i.v) dVar).f16731t) != null) {
            gVar.a();
            vVar.f16731t = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) != 0 && this.f2318d.getVisibility() == 0) {
            return this.f2324r;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        if (this.f2324r && !this.f2325s) {
            if (this.f2326t <= this.f2318d.getHeight()) {
                q();
                postDelayed(this.G, 600L);
            } else {
                q();
                postDelayed(this.H, 600L);
            }
        }
    }

    @Override // android.view.View
    @Deprecated
    public final void onWindowSystemUiVisibilityChanged(int i10) {
        boolean z10;
        boolean z11;
        super.onWindowSystemUiVisibilityChanged(i10);
        s();
        int i11 = this.u ^ i10;
        this.u = i10;
        if ((i10 & 4) == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if ((i10 & 256) != 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        d dVar = this.C;
        if (dVar != null) {
            ((i.v) dVar).f16727p = !z11;
            if (!z10 && z11) {
                i.v vVar = (i.v) dVar;
                if (!vVar.f16728q) {
                    vVar.f16728q = true;
                    vVar.v(true);
                }
            } else {
                i.v vVar2 = (i.v) dVar;
                if (vVar2.f16728q) {
                    vVar2.f16728q = false;
                    vVar2.v(true);
                }
            }
        }
        if ((i11 & 256) != 0 && this.C != null) {
            WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
            e0.h.c(this);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.f2316b = i10;
        d dVar = this.C;
        if (dVar != null) {
            ((i.v) dVar).f16726o = i10;
        }
    }

    public final void q() {
        removeCallbacks(this.G);
        removeCallbacks(this.H);
        ViewPropertyAnimator viewPropertyAnimator = this.E;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    public final void r(Context context) {
        boolean z10;
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(J);
        boolean z11 = false;
        this.f2315a = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = obtainStyledAttributes.getDrawable(1);
        this.f2320f = drawable;
        if (drawable == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        setWillNotDraw(z10);
        obtainStyledAttributes.recycle();
        if (context.getApplicationInfo().targetSdkVersion < 19) {
            z11 = true;
        }
        this.f2321i = z11;
        this.D = new OverScroller(context);
    }

    public final void s() {
        c0 wrapper;
        if (this.f2317c == null) {
            this.f2317c = (ContentFrameLayout) findViewById(R.id.action_bar_activity_content);
            this.f2318d = (ActionBarContainer) findViewById(R.id.action_bar_container);
            KeyEvent.Callback findViewById = findViewById(R.id.action_bar);
            if (findViewById instanceof c0) {
                wrapper = (c0) findViewById;
            } else if (findViewById instanceof Toolbar) {
                wrapper = ((Toolbar) findViewById).getWrapper();
            } else {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(findViewById.getClass().getSimpleName()));
            }
            this.f2319e = wrapper;
        }
    }

    public void setActionBarHideOffset(int i10) {
        q();
        this.f2318d.setTranslationY(-Math.max(0, Math.min(i10, this.f2318d.getHeight())));
    }

    public void setActionBarVisibilityCallback(d dVar) {
        this.C = dVar;
        if (getWindowToken() != null) {
            ((i.v) this.C).f16726o = this.f2316b;
            int i10 = this.u;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                WeakHashMap<View, v0.p0> weakHashMap = v0.e0.f32846a;
                e0.h.c(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.f2323q = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.f2324r) {
            this.f2324r = z10;
            if (!z10) {
                q();
                setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int i10) {
        s();
        this.f2319e.setIcon(i10);
    }

    public void setLogo(int i10) {
        s();
        this.f2319e.m(i10);
    }

    public void setOverlayMode(boolean z10) {
        boolean z11;
        this.f2322p = z10;
        if (z10 && getContext().getApplicationInfo().targetSdkVersion < 19) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f2321i = z11;
    }

    @Override // androidx.appcompat.widget.b0
    public void setWindowCallback(Window.Callback callback) {
        s();
        this.f2319e.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.b0
    public void setWindowTitle(CharSequence charSequence) {
        s();
        this.f2319e.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new e(layoutParams);
    }

    public void setIcon(Drawable drawable) {
        s();
        this.f2319e.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}
