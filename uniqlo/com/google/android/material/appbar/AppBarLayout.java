package com.google.android.material.appbar;

import android.animation.AnimatorInflater;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import ed.h;
import fc.f;
import fc.g;
import fc.i;
import fc.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p;
import v0.p0;
import v0.v0;
import w0.f;
import xc.k;

/* loaded from: classes2.dex */
public class AppBarLayout extends LinearLayout implements CoordinatorLayout.b {
    public static final /* synthetic */ int H = 0;
    public final long A;
    public final TimeInterpolator B;
    public int[] C;
    public Drawable D;
    public Integer E;
    public final float F;
    public Behavior G;

    /* renamed from: a, reason: collision with root package name */
    public int f8915a;

    /* renamed from: b, reason: collision with root package name */
    public int f8916b;

    /* renamed from: c, reason: collision with root package name */
    public int f8917c;

    /* renamed from: d, reason: collision with root package name */
    public int f8918d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f8919e;

    /* renamed from: f, reason: collision with root package name */
    public int f8920f;

    /* renamed from: i, reason: collision with root package name */
    public v0 f8921i;

    /* renamed from: p, reason: collision with root package name */
    public ArrayList f8922p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f8923q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f8924r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f8925s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8926t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public WeakReference<View> f8927v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f8928w;

    /* renamed from: x, reason: collision with root package name */
    public ValueAnimator f8929x;

    /* renamed from: y, reason: collision with root package name */
    public ValueAnimator.AnimatorUpdateListener f8930y;

    /* renamed from: z, reason: collision with root package name */
    public final ArrayList f8931z;

    /* loaded from: classes2.dex */
    public static class BaseBehavior<T extends AppBarLayout> extends f<T> {

        /* renamed from: r, reason: collision with root package name */
        public int f8932r;

        /* renamed from: s, reason: collision with root package name */
        public int f8933s;

        /* renamed from: t, reason: collision with root package name */
        public ValueAnimator f8934t;
        public b u;

        /* renamed from: v, reason: collision with root package name */
        public WeakReference<View> f8935v;

        /* renamed from: w, reason: collision with root package name */
        public boolean f8936w;

        /* loaded from: classes2.dex */
        public class a extends v0.a {
            public a() {
            }

            @Override // v0.a
            public final void d(@NonNull w0.f fVar, View view) {
                this.f32828a.onInitializeAccessibilityNodeInfo(view, fVar.f33709a);
                fVar.k(BaseBehavior.this.f8936w);
                fVar.i(ScrollView.class.getName());
            }
        }

        public BaseBehavior() {
        }

        public static View H(@NonNull CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = coordinatorLayout.getChildAt(i10);
                if ((childAt instanceof p) || (childAt instanceof AbsListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x00b3  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00c0  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00cd  */
        /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void M(@NonNull CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10, int i11, boolean z10) {
            View view;
            boolean z11;
            int abs = Math.abs(i10);
            int childCount = appBarLayout.getChildCount();
            boolean z12 = false;
            int i12 = 0;
            while (true) {
                if (i12 < childCount) {
                    view = appBarLayout.getChildAt(i12);
                    if (abs >= view.getTop() && abs <= view.getBottom()) {
                        break;
                    } else {
                        i12++;
                    }
                } else {
                    view = null;
                    break;
                }
            }
            if (view != null) {
                int i13 = ((d) view.getLayoutParams()).f8945a;
                if ((i13 & 1) != 0) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    int d5 = e0.d.d(view);
                    if (i11 <= 0 || (i13 & 12) == 0 ? !((i13 & 2) == 0 || (-i10) < (view.getBottom() - d5) - appBarLayout.getTopInset()) : (-i10) >= (view.getBottom() - d5) - appBarLayout.getTopInset()) {
                        z11 = true;
                        if (appBarLayout.f8926t) {
                            z11 = appBarLayout.f(H(coordinatorLayout));
                        }
                        boolean e10 = appBarLayout.e(z11);
                        if (!z10) {
                            if (e10) {
                                ArrayList<View> orDefault = coordinatorLayout.f2972b.f13453b.getOrDefault(appBarLayout, null);
                                ArrayList arrayList = coordinatorLayout.f2974d;
                                arrayList.clear();
                                if (orDefault != null) {
                                    arrayList.addAll(orDefault);
                                }
                                int size = arrayList.size();
                                int i14 = 0;
                                while (true) {
                                    if (i14 >= size) {
                                        break;
                                    }
                                    CoordinatorLayout.c cVar = ((CoordinatorLayout.f) ((View) arrayList.get(i14)).getLayoutParams()).f2990a;
                                    if (cVar instanceof ScrollingViewBehavior) {
                                        if (((ScrollingViewBehavior) cVar).f13750f != 0) {
                                            z12 = true;
                                        }
                                    } else {
                                        i14++;
                                    }
                                }
                                if (!z12) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        if (appBarLayout.getBackground() != null) {
                            appBarLayout.getBackground().jumpToCurrentState();
                        }
                        if (appBarLayout.getForeground() != null) {
                            appBarLayout.getForeground().jumpToCurrentState();
                        }
                        if (appBarLayout.getStateListAnimator() == null) {
                            appBarLayout.getStateListAnimator().jumpToCurrentState();
                            return;
                        }
                        return;
                    }
                }
            }
            z11 = false;
            if (appBarLayout.f8926t) {
            }
            boolean e102 = appBarLayout.e(z11);
            if (!z10) {
            }
            if (appBarLayout.getBackground() != null) {
            }
            if (appBarLayout.getForeground() != null) {
            }
            if (appBarLayout.getStateListAnimator() == null) {
            }
        }

        @Override // fc.f
        public final int A(@NonNull View view) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            return appBarLayout.getTopInset() + (-appBarLayout.getDownNestedScrollRange());
        }

        @Override // fc.f
        public final int B(@NonNull View view) {
            return ((AppBarLayout) view).getTotalScrollRange();
        }

        @Override // fc.f
        public final int C() {
            return x() + this.f8932r;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // fc.f
        public final void D(@NonNull View view, @NonNull CoordinatorLayout coordinatorLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            K(coordinatorLayout, appBarLayout);
            if (appBarLayout.f8926t) {
                appBarLayout.e(appBarLayout.f(H(coordinatorLayout)));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // fc.f
        public final int E(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
            int i13;
            boolean z10;
            int i14;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int C = C();
            int i15 = 0;
            if (i11 != 0 && C >= i11 && C <= i12) {
                int j10 = fe.b.j(i10, i11, i12);
                if (C != j10) {
                    if (appBarLayout.f8919e) {
                        int abs = Math.abs(j10);
                        int childCount = appBarLayout.getChildCount();
                        int i16 = 0;
                        while (true) {
                            if (i16 >= childCount) {
                                break;
                            }
                            View childAt = appBarLayout.getChildAt(i16);
                            d dVar = (d) childAt.getLayoutParams();
                            Interpolator interpolator = dVar.f8947c;
                            if (abs >= childAt.getTop() && abs <= childAt.getBottom()) {
                                if (interpolator != null) {
                                    int i17 = dVar.f8945a;
                                    if ((i17 & 1) != 0) {
                                        i14 = childAt.getHeight() + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + 0;
                                        if ((i17 & 2) != 0) {
                                            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                                            i14 -= e0.d.d(childAt);
                                        }
                                    } else {
                                        i14 = 0;
                                    }
                                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                                    if (e0.d.b(childAt)) {
                                        i14 -= appBarLayout.getTopInset();
                                    }
                                    if (i14 > 0) {
                                        float f10 = i14;
                                        i13 = (childAt.getTop() + Math.round(interpolator.getInterpolation((abs - childAt.getTop()) / f10) * f10)) * Integer.signum(j10);
                                    }
                                }
                            } else {
                                i16++;
                            }
                        }
                    }
                    i13 = j10;
                    i iVar = this.f13751a;
                    if (iVar != null) {
                        z10 = iVar.b(i13);
                    } else {
                        this.f13752b = i13;
                        z10 = false;
                    }
                    int i18 = C - j10;
                    this.f8932r = j10 - i13;
                    int i19 = 1;
                    if (z10) {
                        for (int i20 = 0; i20 < appBarLayout.getChildCount(); i20++) {
                            d dVar2 = (d) appBarLayout.getChildAt(i20).getLayoutParams();
                            c cVar = dVar2.f8946b;
                            if (cVar != null && (dVar2.f8945a & 1) != 0) {
                                View childAt2 = appBarLayout.getChildAt(i20);
                                float x10 = x();
                                Rect rect = cVar.f8943a;
                                childAt2.getDrawingRect(rect);
                                appBarLayout.offsetDescendantRectToMyCoords(childAt2, rect);
                                rect.offset(0, -appBarLayout.getTopInset());
                                float abs2 = rect.top - Math.abs(x10);
                                float f11 = 0.0f;
                                if (abs2 <= 0.0f) {
                                    float abs3 = Math.abs(abs2 / rect.height());
                                    if (abs3 >= 0.0f) {
                                        if (abs3 > 1.0f) {
                                            f11 = 1.0f;
                                        } else {
                                            f11 = abs3;
                                        }
                                    }
                                    float f12 = 1.0f - f11;
                                    float height = (-abs2) - ((rect.height() * 0.3f) * (1.0f - (f12 * f12)));
                                    childAt2.setTranslationY(height);
                                    Rect rect2 = cVar.f8944b;
                                    childAt2.getDrawingRect(rect2);
                                    rect2.offset(0, (int) (-height));
                                    WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                                    e0.f.c(childAt2, rect2);
                                } else {
                                    WeakHashMap<View, p0> weakHashMap4 = e0.f32846a;
                                    e0.f.c(childAt2, null);
                                    childAt2.setTranslationY(0.0f);
                                }
                            }
                        }
                    }
                    if (!z10 && appBarLayout.f8919e) {
                        coordinatorLayout.c(appBarLayout);
                    }
                    appBarLayout.c(x());
                    if (j10 < C) {
                        i19 = -1;
                    }
                    M(coordinatorLayout, appBarLayout, j10, i19, false);
                    i15 = i18;
                }
            } else {
                this.f8932r = 0;
            }
            L(coordinatorLayout, appBarLayout);
            return i15;
        }

        public final void G(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, int i10) {
            int height;
            int abs = Math.abs(C() - i10);
            float abs2 = Math.abs(0.0f);
            if (abs2 > 0.0f) {
                height = Math.round((abs / abs2) * 1000.0f) * 3;
            } else {
                height = (int) (((abs / appBarLayout.getHeight()) + 1.0f) * 150.0f);
            }
            int C = C();
            if (C == i10) {
                ValueAnimator valueAnimator = this.f8934t;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.f8934t.cancel();
                    return;
                }
                return;
            }
            ValueAnimator valueAnimator2 = this.f8934t;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.f8934t = valueAnimator3;
                valueAnimator3.setInterpolator(ec.a.f12771e);
                this.f8934t.addUpdateListener(new com.google.android.material.appbar.a(this, coordinatorLayout, appBarLayout));
            } else {
                valueAnimator2.cancel();
            }
            this.f8934t.setDuration(Math.min(height, 600));
            this.f8934t.setIntValues(C, i10);
            this.f8934t.start();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public void o(CoordinatorLayout coordinatorLayout, @NonNull T t7, View view, int i10, int i11, int[] iArr, int i12) {
            int i13;
            int i14;
            if (i11 != 0) {
                if (i11 < 0) {
                    i13 = -t7.getTotalScrollRange();
                    i14 = t7.getDownNestedPreScrollRange() + i13;
                } else {
                    i13 = -t7.getUpNestedPreScrollRange();
                    i14 = 0;
                }
                int i15 = i13;
                int i16 = i14;
                if (i15 != i16) {
                    iArr[1] = E(coordinatorLayout, t7, C() - i11, i15, i16);
                }
            }
            if (t7.f8926t) {
                t7.e(t7.f(view));
            }
        }

        public final b J(Parcelable parcelable, @NonNull T t7) {
            boolean z10;
            boolean z11;
            int x10 = x();
            int childCount = t7.getChildCount();
            boolean z12 = false;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t7.getChildAt(i10);
                int bottom = childAt.getBottom() + x10;
                if (childAt.getTop() + x10 <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = f1.a.f13458b;
                    }
                    b bVar = new b(parcelable);
                    if (x10 == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    bVar.f8939d = z10;
                    if (!z10 && (-x10) >= t7.getTotalScrollRange()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    bVar.f8938c = z11;
                    bVar.f8940e = i10;
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    if (bottom == t7.getTopInset() + e0.d.d(childAt)) {
                        z12 = true;
                    }
                    bVar.f8942i = z12;
                    bVar.f8941f = bottom / childAt.getHeight();
                    return bVar;
                }
            }
            return null;
        }

        public final void K(CoordinatorLayout coordinatorLayout, @NonNull T t7) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            int paddingTop = t7.getPaddingTop() + t7.getTopInset();
            int C = C() - paddingTop;
            int childCount = t7.getChildCount();
            int i10 = 0;
            while (true) {
                z10 = true;
                if (i10 < childCount) {
                    View childAt = t7.getChildAt(i10);
                    int top = childAt.getTop();
                    int bottom = childAt.getBottom();
                    d dVar = (d) childAt.getLayoutParams();
                    if ((dVar.f8945a & 32) == 32) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (z13) {
                        top -= ((LinearLayout.LayoutParams) dVar).topMargin;
                        bottom += ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    }
                    int i11 = -C;
                    if (top <= i11 && bottom >= i11) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 >= 0) {
                View childAt2 = t7.getChildAt(i10);
                d dVar2 = (d) childAt2.getLayoutParams();
                int i12 = dVar2.f8945a;
                if ((i12 & 17) == 17) {
                    int i13 = -childAt2.getTop();
                    int i14 = -childAt2.getBottom();
                    if (i10 == 0) {
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        if (e0.d.b(t7) && e0.d.b(childAt2)) {
                            i13 -= t7.getTopInset();
                        }
                    }
                    if ((i12 & 2) == 2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                        i14 += e0.d.d(childAt2);
                    } else {
                        if ((i12 & 5) == 5) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                            int d5 = e0.d.d(childAt2) + i14;
                            if (C < d5) {
                                i13 = d5;
                            } else {
                                i14 = d5;
                            }
                        }
                    }
                    if ((i12 & 32) != 32) {
                        z10 = false;
                    }
                    if (z10) {
                        i13 += ((LinearLayout.LayoutParams) dVar2).topMargin;
                        i14 -= ((LinearLayout.LayoutParams) dVar2).bottomMargin;
                    }
                    if (C < (i14 + i13) / 2) {
                        i13 = i14;
                    }
                    G(coordinatorLayout, t7, fe.b.j(i13 + paddingTop, -t7.getTotalScrollRange(), 0));
                }
            }
        }

        public final void L(CoordinatorLayout coordinatorLayout, @NonNull T t7) {
            View view;
            boolean z10;
            boolean z11;
            boolean z12;
            e0.j(coordinatorLayout, f.a.f33713f.a());
            boolean z13 = false;
            e0.g(coordinatorLayout, 0);
            e0.j(coordinatorLayout, f.a.f33714g.a());
            e0.g(coordinatorLayout, 0);
            if (t7.getTotalScrollRange() == 0) {
                return;
            }
            int childCount = coordinatorLayout.getChildCount();
            int i10 = 0;
            while (true) {
                if (i10 < childCount) {
                    view = coordinatorLayout.getChildAt(i10);
                    if (((CoordinatorLayout.f) view.getLayoutParams()).f2990a instanceof ScrollingViewBehavior) {
                        break;
                    } else {
                        i10++;
                    }
                } else {
                    view = null;
                    break;
                }
            }
            View view2 = view;
            if (view2 == null) {
                return;
            }
            int childCount2 = t7.getChildCount();
            int i11 = 0;
            while (true) {
                z10 = true;
                if (i11 < childCount2) {
                    if (((d) t7.getChildAt(i11).getLayoutParams()).f8945a != 0) {
                        z11 = true;
                        break;
                    }
                    i11++;
                } else {
                    z11 = false;
                    break;
                }
            }
            if (!z11) {
                return;
            }
            if (e0.c(coordinatorLayout) != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (!z12) {
                e0.m(coordinatorLayout, new a());
            }
            if (C() != (-t7.getTotalScrollRange())) {
                e0.k(coordinatorLayout, f.a.f33713f, new com.google.android.material.appbar.c(t7, false));
                z13 = true;
            }
            if (C() != 0) {
                if (view2.canScrollVertically(-1)) {
                    int i12 = -t7.getDownNestedPreScrollRange();
                    if (i12 != 0) {
                        e0.k(coordinatorLayout, f.a.f33714g, new com.google.android.material.appbar.b(this, coordinatorLayout, t7, view2, i12));
                    }
                } else {
                    e0.k(coordinatorLayout, f.a.f33714g, new com.google.android.material.appbar.c(t7, true));
                }
                this.f8936w = z10;
            }
            z10 = z13;
            this.f8936w = z10;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // fc.h, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            boolean z10;
            int round;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            super.l(coordinatorLayout, appBarLayout, i10);
            int pendingAction = appBarLayout.getPendingAction();
            b bVar = this.u;
            if (bVar != null && (pendingAction & 8) == 0) {
                if (bVar.f8938c) {
                    F(coordinatorLayout, appBarLayout, -appBarLayout.getTotalScrollRange());
                } else if (bVar.f8939d) {
                    F(coordinatorLayout, appBarLayout, 0);
                } else {
                    View childAt = appBarLayout.getChildAt(bVar.f8940e);
                    int i11 = -childAt.getBottom();
                    if (this.u.f8942i) {
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        round = appBarLayout.getTopInset() + e0.d.d(childAt) + i11;
                    } else {
                        round = Math.round(childAt.getHeight() * this.u.f8941f) + i11;
                    }
                    F(coordinatorLayout, appBarLayout, round);
                }
            } else if (pendingAction != 0) {
                if ((pendingAction & 4) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((pendingAction & 2) != 0) {
                    int i12 = -appBarLayout.getUpNestedPreScrollRange();
                    if (z10) {
                        G(coordinatorLayout, appBarLayout, i12);
                    } else {
                        F(coordinatorLayout, appBarLayout, i12);
                    }
                } else if ((pendingAction & 1) != 0) {
                    if (z10) {
                        G(coordinatorLayout, appBarLayout, 0);
                    } else {
                        F(coordinatorLayout, appBarLayout, 0);
                    }
                }
            }
            appBarLayout.f8920f = 0;
            this.u = null;
            int j10 = fe.b.j(x(), -appBarLayout.getTotalScrollRange(), 0);
            i iVar = this.f13751a;
            if (iVar != null) {
                iVar.b(j10);
            } else {
                this.f13752b = j10;
            }
            M(coordinatorLayout, appBarLayout, x(), 0, true);
            appBarLayout.c(x());
            L(coordinatorLayout, appBarLayout);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) appBarLayout.getLayoutParams())).height != -2) {
                return false;
            }
            coordinatorLayout.s(appBarLayout, i10, i11, View.MeasureSpec.makeMeasureSpec(0, 0));
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void q(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (i13 < 0) {
                iArr[1] = E(coordinatorLayout, appBarLayout, C() - i13, -appBarLayout.getDownNestedScrollRange(), 0);
            }
            if (i13 == 0) {
                L(coordinatorLayout, appBarLayout);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void s(@NonNull View view, Parcelable parcelable) {
            if (parcelable instanceof b) {
                b bVar = this.u;
                this.u = (b) parcelable;
            } else {
                this.u = null;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final Parcelable t(@NonNull View view) {
            AbsSavedState absSavedState = View.BaseSavedState.EMPTY_STATE;
            b J = J(absSavedState, (AppBarLayout) view);
            if (J != null) {
                return J;
            }
            return absSavedState;
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0029, code lost:
        
            if (r2 != false) goto L16;
         */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, View view3, int i10, int i11) {
            ValueAnimator valueAnimator;
            boolean z10;
            boolean z11;
            AppBarLayout appBarLayout = (AppBarLayout) view;
            int i12 = i10 & 2;
            boolean z12 = false;
            if (i12 != 0) {
                if (!appBarLayout.f8926t) {
                    if (appBarLayout.getTotalScrollRange() != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10 && coordinatorLayout.getHeight() - view2.getHeight() <= appBarLayout.getHeight()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                z12 = true;
            }
            if (z12 && (valueAnimator = this.f8934t) != null) {
                valueAnimator.cancel();
            }
            this.f8935v = null;
            this.f8933s = i11;
            return z12;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void v(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2, int i10) {
            AppBarLayout appBarLayout = (AppBarLayout) view;
            if (this.f8933s == 0 || i10 == 1) {
                K(coordinatorLayout, appBarLayout);
                if (appBarLayout.f8926t) {
                    appBarLayout.e(appBarLayout.f(view2));
                }
            }
            this.f8935v = new WeakReference<>(view2);
        }

        @Override // fc.f
        public final boolean z(View view) {
            View view2;
            WeakReference<View> weakReference = this.f8935v;
            if (weakReference != null && ((view2 = weakReference.get()) == null || !view2.isShown() || view2.canScrollVertically(-1))) {
                return false;
            }
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        /* loaded from: classes2.dex */
        public static class b extends f1.a {
            public static final Parcelable.Creator<b> CREATOR = new a();

            /* renamed from: c, reason: collision with root package name */
            public boolean f8938c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f8939d;

            /* renamed from: e, reason: collision with root package name */
            public int f8940e;

            /* renamed from: f, reason: collision with root package name */
            public float f8941f;

            /* renamed from: i, reason: collision with root package name */
            public boolean f8942i;

            /* loaded from: classes2.dex */
            public class a implements Parcelable.ClassLoaderCreator<b> {
                @Override // android.os.Parcelable.ClassLoaderCreator
                @NonNull
                public final b createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                    return new b(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                @NonNull
                public final Object[] newArray(int i10) {
                    return new b[i10];
                }

                @Override // android.os.Parcelable.Creator
                public final Object createFromParcel(@NonNull Parcel parcel) {
                    return new b(parcel, null);
                }
            }

            public b(@NonNull Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.f8938c = parcel.readByte() != 0;
                this.f8939d = parcel.readByte() != 0;
                this.f8940e = parcel.readInt();
                this.f8941f = parcel.readFloat();
                this.f8942i = parcel.readByte() != 0;
            }

            @Override // f1.a, android.os.Parcelable
            public final void writeToParcel(@NonNull Parcel parcel, int i10) {
                parcel.writeParcelable(this.f13459a, i10);
                parcel.writeByte(this.f8938c ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.f8939d ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.f8940e);
                parcel.writeFloat(this.f8941f);
                parcel.writeByte(this.f8942i ? (byte) 1 : (byte) 0);
            }

            public b(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class Behavior extends BaseBehavior<AppBarLayout> {
        public Behavior() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public /* bridge */ /* synthetic */ void o(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int[] iArr, int i12) {
            o(coordinatorLayout, (AppBarLayout) view, view2, i10, i11, iArr, i12);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes2.dex */
    public static class ScrollingViewBehavior extends g {
        public ScrollingViewBehavior() {
        }

        @Override // fc.g
        public final float A(View view) {
            int i10;
            int i11;
            if (view instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view;
                int totalScrollRange = appBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = appBarLayout.getDownNestedPreScrollRange();
                CoordinatorLayout.c cVar = ((CoordinatorLayout.f) appBarLayout.getLayoutParams()).f2990a;
                if (cVar instanceof BaseBehavior) {
                    i10 = ((BaseBehavior) cVar).C();
                } else {
                    i10 = 0;
                }
                if ((downNestedPreScrollRange == 0 || totalScrollRange + i10 > downNestedPreScrollRange) && (i11 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (i10 / i11) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // fc.g
        public final int B(View view) {
            if (view instanceof AppBarLayout) {
                return ((AppBarLayout) view).getTotalScrollRange();
            }
            return view.getMeasuredHeight();
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean f(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof AppBarLayout;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            int j10;
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) view2.getLayoutParams()).f2990a;
            if (cVar instanceof BaseBehavior) {
                int bottom = (view2.getBottom() - view.getTop()) + ((BaseBehavior) cVar).f8932r + this.f13749e;
                if (this.f13750f == 0) {
                    j10 = 0;
                } else {
                    float A = A(view2);
                    int i10 = this.f13750f;
                    j10 = fe.b.j((int) (A * i10), 0, i10);
                }
                int i11 = bottom - j10;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                view.offsetTopAndBottom(i11);
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.f8926t) {
                    appBarLayout.e(appBarLayout.f(view));
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2) {
            if (view2 instanceof AppBarLayout) {
                e0.j(coordinatorLayout, f.a.f33713f.a());
                e0.g(coordinatorLayout, 0);
                e0.j(coordinatorLayout, f.a.f33714g.a());
                e0.g(coordinatorLayout, 0);
                e0.m(coordinatorLayout, null);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean r(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull Rect rect, boolean z10) {
            AppBarLayout appBarLayout;
            ArrayList e10 = coordinatorLayout.e(view);
            int size = e10.size();
            int i10 = 0;
            while (true) {
                if (i10 < size) {
                    View view2 = (View) e10.get(i10);
                    if (view2 instanceof AppBarLayout) {
                        appBarLayout = (AppBarLayout) view2;
                        break;
                    }
                    i10++;
                } else {
                    appBarLayout = null;
                    break;
                }
            }
            if (appBarLayout != null) {
                Rect rect2 = new Rect(rect);
                rect2.offset(view.getLeft(), view.getTop());
                int width = coordinatorLayout.getWidth();
                int height = coordinatorLayout.getHeight();
                Rect rect3 = this.f13747c;
                rect3.set(0, 0, width, height);
                if (!rect3.contains(rect2)) {
                    appBarLayout.d(false, !z10, true);
                    return true;
                }
            }
            return false;
        }

        @Override // fc.g
        public final AppBarLayout z(@NonNull ArrayList arrayList) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                View view = (View) arrayList.get(i10);
                if (view instanceof AppBarLayout) {
                    return (AppBarLayout) view;
                }
            }
            return null;
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.L);
            this.f13750f = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            obtainStyledAttributes.recycle();
        }
    }

    /* loaded from: classes2.dex */
    public interface a<T extends AppBarLayout> {
        void a(int i10);
    }

    /* loaded from: classes2.dex */
    public static abstract class b {
    }

    /* loaded from: classes2.dex */
    public static class c extends b {

        /* renamed from: a, reason: collision with root package name */
        public final Rect f8943a = new Rect();

        /* renamed from: b, reason: collision with root package name */
        public final Rect f8944b = new Rect();
    }

    /* loaded from: classes2.dex */
    public interface e {
        void a();
    }

    /* JADX WARN: Finally extract failed */
    public AppBarLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, R.attr.appBarLayoutStyle, 2132018213), attributeSet, R.attr.appBarLayoutStyle);
        boolean z10;
        Integer num;
        int i10;
        this.f8916b = -1;
        this.f8917c = -1;
        this.f8918d = -1;
        this.f8920f = 0;
        this.f8931z = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            setOutlineProvider(ViewOutlineProvider.BOUNDS);
        }
        Context context3 = getContext();
        TypedArray d5 = k.d(context3, attributeSet, j.f13757a, R.attr.appBarLayoutStyle, 2132018213, new int[0]);
        try {
            if (d5.hasValue(0)) {
                setStateListAnimator(AnimatorInflater.loadStateListAnimator(context3, d5.getResourceId(0, 0)));
            }
            d5.recycle();
            TypedArray d10 = k.d(context2, attributeSet, ac.g.f454d, R.attr.appBarLayoutStyle, 2132018213, new int[0]);
            Drawable drawable = d10.getDrawable(0);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.q(this, drawable);
            final ColorStateList a10 = bd.c.a(context2, d10, 6);
            if (a10 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f8928w = z10;
            final ColorStateList a11 = tc.a.a(getBackground());
            if (a11 != null) {
                final ed.g gVar = new ed.g();
                gVar.k(a11);
                if (a10 != null) {
                    Context context4 = getContext();
                    TypedValue a12 = bd.b.a(context4, R.attr.colorSurface);
                    if (a12 != null) {
                        int i11 = a12.resourceId;
                        if (i11 != 0) {
                            i10 = j0.a.getColor(context4, i11);
                        } else {
                            i10 = a12.data;
                        }
                        num = Integer.valueOf(i10);
                    } else {
                        num = null;
                    }
                    final Integer num2 = num;
                    this.f8930y = new ValueAnimator.AnimatorUpdateListener() { // from class: fc.a
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            Integer num3;
                            int i12 = AppBarLayout.H;
                            AppBarLayout appBarLayout = AppBarLayout.this;
                            appBarLayout.getClass();
                            int d11 = rc.a.d(((Float) valueAnimator.getAnimatedValue()).floatValue(), a11.getDefaultColor(), a10.getDefaultColor());
                            ColorStateList valueOf = ColorStateList.valueOf(d11);
                            ed.g gVar2 = gVar;
                            gVar2.k(valueOf);
                            if (appBarLayout.D != null && (num3 = appBarLayout.E) != null && num3.equals(num2)) {
                                a.b.g(appBarLayout.D, d11);
                            }
                            ArrayList arrayList = appBarLayout.f8931z;
                            if (!arrayList.isEmpty()) {
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    AppBarLayout.e eVar = (AppBarLayout.e) it.next();
                                    if (gVar2.f12790a.f12810c != null) {
                                        eVar.a();
                                    }
                                }
                            }
                        }
                    };
                    e0.d.q(this, gVar);
                } else {
                    gVar.i(context2);
                    this.f8930y = new ValueAnimator.AnimatorUpdateListener() { // from class: fc.b
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                            int i12 = AppBarLayout.H;
                            AppBarLayout appBarLayout = AppBarLayout.this;
                            appBarLayout.getClass();
                            float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            gVar.j(floatValue);
                            Drawable drawable2 = appBarLayout.D;
                            if (drawable2 instanceof ed.g) {
                                ((ed.g) drawable2).j(floatValue);
                            }
                            Iterator it = appBarLayout.f8931z.iterator();
                            while (it.hasNext()) {
                                ((AppBarLayout.e) it.next()).a();
                            }
                        }
                    };
                    e0.d.q(this, gVar);
                }
            }
            this.A = yc.j.c(context2, R.attr.motionDurationMedium2, getResources().getInteger(R.integer.app_bar_elevation_anim_duration));
            this.B = yc.j.d(context2, R.attr.motionEasingStandardInterpolator, ec.a.f12767a);
            if (d10.hasValue(4)) {
                d(d10.getBoolean(4, false), false, false);
            }
            if (d10.hasValue(3)) {
                j.a(this, d10.getDimensionPixelSize(3, 0));
            }
            if (d10.hasValue(2)) {
                setKeyboardNavigationCluster(d10.getBoolean(2, false));
            }
            if (d10.hasValue(1)) {
                setTouchscreenBlocksFocus(d10.getBoolean(1, false));
            }
            this.F = getResources().getDimension(R.dimen.design_appbar_elevation);
            this.f8926t = d10.getBoolean(5, false);
            this.u = d10.getResourceId(7, -1);
            setStatusBarForeground(d10.getDrawable(8));
            d10.recycle();
            e0.i.u(this, new fc.c(this));
        } catch (Throwable th2) {
            d5.recycle();
            throw th2;
        }
    }

    public static d a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new d((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new d((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new d(layoutParams);
    }

    public final void b() {
        BaseBehavior.b bVar;
        Behavior behavior = this.G;
        if (behavior != null && this.f8916b != -1 && this.f8920f == 0) {
            bVar = behavior.J(f1.a.f13458b, this);
        } else {
            bVar = null;
        }
        this.f8916b = -1;
        this.f8917c = -1;
        this.f8918d = -1;
        if (bVar != null) {
            Behavior behavior2 = this.G;
            if (behavior2.u == null) {
                behavior2.u = bVar;
            }
        }
    }

    public final void c(int i10) {
        this.f8915a = i10;
        if (!willNotDraw()) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }
        ArrayList arrayList = this.f8922p;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                a aVar = (a) this.f8922p.get(i11);
                if (aVar != null) {
                    aVar.a(i10);
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof d;
    }

    public final void d(boolean z10, boolean z11, boolean z12) {
        int i10;
        int i11;
        if (z10) {
            i10 = 1;
        } else {
            i10 = 2;
        }
        int i12 = 0;
        if (z11) {
            i11 = 4;
        } else {
            i11 = 0;
        }
        int i13 = i10 | i11;
        if (z12) {
            i12 = 8;
        }
        this.f8920f = i13 | i12;
        requestLayout();
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        if (this.D != null && getTopInset() > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int save = canvas.save();
            canvas.translate(0.0f, -this.f8915a);
            this.D.draw(canvas);
            canvas.restoreToCount(save);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.D;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    public final boolean e(boolean z10) {
        float f10;
        float f11;
        if ((!this.f8923q) && this.f8925s != z10) {
            this.f8925s = z10;
            refreshDrawableState();
            if (!(getBackground() instanceof ed.g)) {
                return true;
            }
            float f12 = 0.0f;
            if (this.f8928w) {
                if (z10) {
                    f11 = 0.0f;
                } else {
                    f11 = 1.0f;
                }
                if (z10) {
                    f12 = 1.0f;
                }
                h(f11, f12);
                return true;
            }
            if (!this.f8926t) {
                return true;
            }
            float f13 = this.F;
            if (z10) {
                f10 = 0.0f;
            } else {
                f10 = f13;
            }
            if (z10) {
                f12 = f13;
            }
            h(f10, f12);
            return true;
        }
        return false;
    }

    public final boolean f(View view) {
        int i10;
        View view2;
        View view3 = null;
        if (this.f8927v == null && (i10 = this.u) != -1) {
            if (view != null) {
                view2 = view.findViewById(i10);
            } else {
                view2 = null;
            }
            if (view2 == null && (getParent() instanceof ViewGroup)) {
                view2 = ((ViewGroup) getParent()).findViewById(this.u);
            }
            if (view2 != null) {
                this.f8927v = new WeakReference<>(view2);
            }
        }
        WeakReference<View> weakReference = this.f8927v;
        if (weakReference != null) {
            view3 = weakReference.get();
        }
        if (view3 != null) {
            view = view3;
        }
        if (view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0)) {
            return true;
        }
        return false;
    }

    public final boolean g() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.b(childAt)) {
            return false;
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new d();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<AppBarLayout> getBehavior() {
        Behavior behavior = new Behavior();
        this.G = behavior;
        return behavior;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getDownNestedPreScrollRange() {
        int i10;
        int d5;
        int i11 = this.f8917c;
        if (i11 != -1) {
            return i11;
        }
        int i12 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = dVar.f8945a;
                if ((i13 & 5) == 5) {
                    int i14 = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin;
                    if ((i13 & 8) != 0) {
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        d5 = e0.d.d(childAt);
                    } else if ((i13 & 2) != 0) {
                        WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                        d5 = measuredHeight - e0.d.d(childAt);
                    } else {
                        i10 = i14 + measuredHeight;
                        if (childCount == 0) {
                            WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                            if (e0.d.b(childAt)) {
                                i10 = Math.min(i10, measuredHeight - getTopInset());
                            }
                        }
                        i12 += i10;
                    }
                    i10 = d5 + i14;
                    if (childCount == 0) {
                    }
                    i12 += i10;
                } else if (i12 > 0) {
                    break;
                }
            }
        }
        int max = Math.max(0, i12);
        this.f8917c = max;
        return max;
    }

    public int getDownNestedScrollRange() {
        int i10 = this.f8918d;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + childAt.getMeasuredHeight();
                int i13 = dVar.f8945a;
                if ((i13 & 1) == 0) {
                    break;
                }
                i12 += measuredHeight;
                if ((i13 & 2) != 0) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    i12 -= e0.d.d(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f8918d = max;
        return max;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.u;
    }

    public ed.g getMaterialShapeBackground() {
        Drawable background = getBackground();
        if (background instanceof ed.g) {
            return (ed.g) background;
        }
        return null;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.d.d(this);
        if (d5 == 0) {
            int childCount = getChildCount();
            if (childCount >= 1) {
                d5 = e0.d.d(getChildAt(childCount - 1));
            } else {
                d5 = 0;
            }
            if (d5 == 0) {
                return getHeight() / 3;
            }
        }
        return (d5 * 2) + topInset;
    }

    public int getPendingAction() {
        return this.f8920f;
    }

    public Drawable getStatusBarForeground() {
        return this.D;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        v0 v0Var = this.f8921i;
        if (v0Var != null) {
            return v0Var.e();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i10 = this.f8916b;
        if (i10 != -1) {
            return i10;
        }
        int childCount = getChildCount();
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= childCount) {
                break;
            }
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                d dVar = (d) childAt.getLayoutParams();
                int measuredHeight = childAt.getMeasuredHeight();
                int i13 = dVar.f8945a;
                if ((i13 & 1) == 0) {
                    break;
                }
                int i14 = measuredHeight + ((LinearLayout.LayoutParams) dVar).topMargin + ((LinearLayout.LayoutParams) dVar).bottomMargin + i12;
                if (i11 == 0) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    if (e0.d.b(childAt)) {
                        i14 -= getTopInset();
                    }
                }
                i12 = i14;
                if ((i13 & 2) != 0) {
                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                    i12 -= e0.d.d(childAt);
                    break;
                }
            }
            i11++;
        }
        int max = Math.max(0, i12);
        this.f8916b = max;
        return max;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public final void h(float f10, float f11) {
        ValueAnimator valueAnimator = this.f8929x;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f10, f11);
        this.f8929x = ofFloat;
        ofFloat.setDuration(this.A);
        this.f8929x.setInterpolator(this.B);
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.f8930y;
        if (animatorUpdateListener != null) {
            this.f8929x.addUpdateListener(animatorUpdateListener);
        }
        this.f8929x.start();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.c(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        if (this.C == null) {
            this.C = new int[4];
        }
        int[] iArr = this.C;
        int[] onCreateDrawableState = super.onCreateDrawableState(i10 + iArr.length);
        boolean z10 = this.f8924r;
        if (z10) {
            i11 = R.attr.state_liftable;
        } else {
            i11 = -2130969840;
        }
        iArr[0] = i11;
        if (z10 && this.f8925s) {
            i12 = R.attr.state_lifted;
        } else {
            i12 = -2130969841;
        }
        iArr[1] = i12;
        if (z10) {
            i13 = R.attr.state_collapsible;
        } else {
            i13 = -2130969836;
        }
        iArr[2] = i13;
        if (z10 && this.f8925s) {
            i14 = R.attr.state_collapsed;
        } else {
            i14 = -2130969835;
        }
        iArr[3] = i14;
        return View.mergeDrawableStates(onCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        WeakReference<View> weakReference = this.f8927v;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f8927v = null;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        boolean z12;
        super.onLayout(z10, i10, i11, i12, i13);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        boolean z13 = true;
        if (e0.d.b(this) && g()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        b();
        this.f8919e = false;
        int childCount2 = getChildCount();
        int i14 = 0;
        while (true) {
            if (i14 >= childCount2) {
                break;
            }
            if (((d) getChildAt(i14).getLayoutParams()).f8947c != null) {
                this.f8919e = true;
                break;
            }
            i14++;
        }
        Drawable drawable = this.D;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (!this.f8923q) {
            if (!this.f8926t) {
                int childCount3 = getChildCount();
                int i15 = 0;
                while (true) {
                    if (i15 < childCount3) {
                        int i16 = ((d) getChildAt(i15).getLayoutParams()).f8945a;
                        if ((i16 & 1) == 1 && (i16 & 10) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            z11 = true;
                            break;
                        }
                        i15++;
                    } else {
                        z11 = false;
                        break;
                    }
                }
                if (!z11) {
                    z13 = false;
                }
            }
            if (this.f8924r != z13) {
                this.f8924r = z13;
                refreshDrawableState();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != 1073741824) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.d.b(this) && g()) {
                int measuredHeight = getMeasuredHeight();
                if (mode != Integer.MIN_VALUE) {
                    if (mode == 0) {
                        measuredHeight += getTopInset();
                    }
                } else {
                    measuredHeight = fe.b.j(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i11));
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        b();
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        h.b(this, f10);
    }

    public void setExpanded(boolean z10) {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        d(z10, e0.g.c(this), true);
    }

    public void setLiftOnScroll(boolean z10) {
        this.f8926t = z10;
    }

    public void setLiftOnScrollTargetView(View view) {
        this.u = -1;
        if (view == null) {
            WeakReference<View> weakReference = this.f8927v;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f8927v = null;
            return;
        }
        this.f8927v = new WeakReference<>(view);
    }

    public void setLiftOnScrollTargetViewId(int i10) {
        this.u = i10;
        WeakReference<View> weakReference = this.f8927v;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.f8927v = null;
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.f8923q = z10;
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i10) {
        if (i10 == 1) {
            super.setOrientation(i10);
            return;
        }
        throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2;
        boolean z10;
        Drawable drawable3 = this.D;
        if (drawable3 != drawable) {
            Integer num = null;
            if (drawable3 != null) {
                drawable3.setCallback(null);
            }
            if (drawable != null) {
                drawable2 = drawable.mutate();
            } else {
                drawable2 = null;
            }
            this.D = drawable2;
            if (drawable2 instanceof ed.g) {
                num = Integer.valueOf(((ed.g) drawable2).C);
            } else {
                ColorStateList a10 = tc.a.a(drawable2);
                if (a10 != null) {
                    num = Integer.valueOf(a10.getDefaultColor());
                }
            }
            this.E = num;
            Drawable drawable4 = this.D;
            boolean z11 = false;
            if (drawable4 != null) {
                if (drawable4.isStateful()) {
                    this.D.setState(getDrawableState());
                }
                Drawable drawable5 = this.D;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                a.c.b(drawable5, e0.e.d(this));
                Drawable drawable6 = this.D;
                if (getVisibility() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                drawable6.setVisible(z10, false);
                this.D.setCallback(this);
            }
            if (this.D != null && getTopInset() > 0) {
                z11 = true;
            }
            setWillNotDraw(!z11);
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            e0.d.k(this);
        }
    }

    public void setStatusBarForegroundColor(int i10) {
        setStatusBarForeground(new ColorDrawable(i10));
    }

    public void setStatusBarForegroundResource(int i10) {
        setStatusBarForeground(j.a.a(getContext(), i10));
    }

    @Deprecated
    public void setTargetElevation(float f10) {
        j.a(this, f10);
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
        Drawable drawable = this.D;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.D) {
            return false;
        }
        return true;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateDefaultLayoutParams() {
        return new d();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ LinearLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return a(layoutParams);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public final LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new d(getContext(), attributeSet);
    }

    /* loaded from: classes2.dex */
    public static class d extends LinearLayout.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public int f8945a;

        /* renamed from: b, reason: collision with root package name */
        public c f8946b;

        /* renamed from: c, reason: collision with root package name */
        public final Interpolator f8947c;

        public d(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8945a = 1;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.f455e);
            this.f8945a = obtainStyledAttributes.getInt(1, 0);
            this.f8946b = obtainStyledAttributes.getInt(0, 0) != 1 ? null : new c();
            if (obtainStyledAttributes.hasValue(2)) {
                this.f8947c = AnimationUtils.loadInterpolator(context, obtainStyledAttributes.getResourceId(2, 0));
            }
            obtainStyledAttributes.recycle();
        }

        public d() {
            super(-1, -2);
            this.f8945a = 1;
        }

        public d(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8945a = 1;
        }

        public d(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8945a = 1;
        }

        public d(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8945a = 1;
        }
    }
}
