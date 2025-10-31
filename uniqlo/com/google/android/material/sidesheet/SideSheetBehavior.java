package com.google.android.material.sidesheet;

import ag.x;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.activity.l;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import ed.k;
import g1.c;
import h2.y;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.f;
import yc.h;
import yc.i;

/* loaded from: classes2.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements yc.b {
    public VelocityTracker A;
    public i B;
    public int C;

    @NonNull
    public final LinkedHashSet D;
    public final a E;

    /* renamed from: a, reason: collision with root package name */
    public fd.d f9406a;

    /* renamed from: b, reason: collision with root package name */
    public g f9407b;

    /* renamed from: c, reason: collision with root package name */
    public final ColorStateList f9408c;

    /* renamed from: d, reason: collision with root package name */
    public final k f9409d;

    /* renamed from: e, reason: collision with root package name */
    public final SideSheetBehavior<V>.d f9410e;

    /* renamed from: f, reason: collision with root package name */
    public final float f9411f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9412i;

    /* renamed from: p, reason: collision with root package name */
    public int f9413p;

    /* renamed from: q, reason: collision with root package name */
    public g1.c f9414q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9415r;

    /* renamed from: s, reason: collision with root package name */
    public final float f9416s;

    /* renamed from: t, reason: collision with root package name */
    public int f9417t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public int f9418v;

    /* renamed from: w, reason: collision with root package name */
    public int f9419w;

    /* renamed from: x, reason: collision with root package name */
    public WeakReference<V> f9420x;

    /* renamed from: y, reason: collision with root package name */
    public WeakReference<View> f9421y;

    /* renamed from: z, reason: collision with root package name */
    public int f9422z;

    /* loaded from: classes2.dex */
    public class a extends c.AbstractC0193c {
        public a() {
        }

        @Override // g1.c.AbstractC0193c
        public final int a(@NonNull View view, int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return fe.b.j(i10, sideSheetBehavior.f9406a.g(), sideSheetBehavior.f9406a.f());
        }

        @Override // g1.c.AbstractC0193c
        public final int b(@NonNull View view, int i10) {
            return view.getTop();
        }

        @Override // g1.c.AbstractC0193c
        public final int c(@NonNull View view) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            return sideSheetBehavior.f9417t + sideSheetBehavior.f9419w;
        }

        @Override // g1.c.AbstractC0193c
        public final void f(int i10) {
            if (i10 == 1) {
                SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
                if (sideSheetBehavior.f9412i) {
                    sideSheetBehavior.z(1);
                }
            }
        }

        @Override // g1.c.AbstractC0193c
        public final void g(@NonNull View view, int i10, int i11) {
            View view2;
            ViewGroup.MarginLayoutParams marginLayoutParams;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<View> weakReference = sideSheetBehavior.f9421y;
            if (weakReference != null) {
                view2 = weakReference.get();
            } else {
                view2 = null;
            }
            if (view2 != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams()) != null) {
                sideSheetBehavior.f9406a.p(marginLayoutParams, view.getLeft(), view.getRight());
                view2.setLayoutParams(marginLayoutParams);
            }
            LinkedHashSet linkedHashSet = sideSheetBehavior.D;
            if (!linkedHashSet.isEmpty()) {
                sideSheetBehavior.f9406a.b(i10);
                Iterator it = linkedHashSet.iterator();
                while (it.hasNext()) {
                    ((fd.c) it.next()).b();
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0039, code lost:
        
            if (r5 == false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (java.lang.Math.abs(r5 - r0.f9406a.d()) < java.lang.Math.abs(r5 - r0.f9406a.e())) goto L21;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
        
            if (r0.f9406a.l(r4) == false) goto L21;
         */
        @Override // g1.c.AbstractC0193c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(@NonNull View view, float f10, float f11) {
            int i10;
            boolean z10;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            if (!sideSheetBehavior.f9406a.k(f10)) {
                if (sideSheetBehavior.f9406a.n(view, f10)) {
                    if (!sideSheetBehavior.f9406a.m(f10, f11)) {
                    }
                    i10 = 5;
                } else {
                    if (f10 != 0.0f) {
                        if (Math.abs(f10) > Math.abs(f11)) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    }
                    int left = view.getLeft();
                }
                sideSheetBehavior.A(i10, view, true);
            }
            i10 = 3;
            sideSheetBehavior.A(i10, view, true);
        }

        @Override // g1.c.AbstractC0193c
        public final boolean i(@NonNull View view, int i10) {
            WeakReference<V> weakReference;
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            if (sideSheetBehavior.f9413p == 1 || (weakReference = sideSheetBehavior.f9420x) == null || weakReference.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.z(5);
            WeakReference<V> weakReference = sideSheetBehavior.f9420x;
            if (weakReference != null && weakReference.get() != null) {
                sideSheetBehavior.f9420x.get().requestLayout();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class d {

        /* renamed from: a, reason: collision with root package name */
        public int f9426a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f9427b;

        /* renamed from: c, reason: collision with root package name */
        public final l f9428c = new l(this, 16);

        public d() {
        }

        public final void a(int i10) {
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            WeakReference<V> weakReference = sideSheetBehavior.f9420x;
            if (weakReference != null && weakReference.get() != null) {
                this.f9426a = i10;
                if (!this.f9427b) {
                    V v4 = sideSheetBehavior.f9420x.get();
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.d.m(v4, this.f9428c);
                    this.f9427b = true;
                }
            }
        }
    }

    public SideSheetBehavior() {
        this.f9410e = new d();
        this.f9412i = true;
        this.f9413p = 5;
        this.f9416s = 0.1f;
        this.f9422z = -1;
        this.D = new LinkedHashSet();
        this.E = new a();
    }

    public final void A(int i10, View view, boolean z10) {
        int d5;
        boolean z11;
        if (i10 != 3) {
            if (i10 == 5) {
                d5 = this.f9406a.e();
            } else {
                throw new IllegalArgumentException(x.f("Invalid state to get outer edge offset: ", i10));
            }
        } else {
            d5 = this.f9406a.d();
        }
        g1.c cVar = this.f9414q;
        if (cVar != null && (!z10 ? cVar.s(view, d5, view.getTop()) : cVar.q(d5, view.getTop()))) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            z(2);
            this.f9410e.a(i10);
        } else {
            z(i10);
        }
    }

    public final void B() {
        V v4;
        WeakReference<V> weakReference = this.f9420x;
        if (weakReference == null || (v4 = weakReference.get()) == null) {
            return;
        }
        e0.j(v4, 262144);
        e0.g(v4, 0);
        e0.j(v4, 1048576);
        e0.g(v4, 0);
        if (this.f9413p != 5) {
            e0.k(v4, f.a.f33716j, new y(this, 5, 2));
        }
        if (this.f9413p != 3) {
            e0.k(v4, f.a.h, new y(this, 3, 2));
        }
    }

    @Override // yc.b
    public final void a(@NonNull androidx.activity.c cVar) {
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        iVar.f37489f = cVar;
    }

    @Override // yc.b
    public final void b(@NonNull androidx.activity.c cVar) {
        int i10;
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z10;
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        fd.d dVar = this.f9406a;
        if (dVar != null && dVar.j() != 0) {
            i10 = 3;
        } else {
            i10 = 5;
        }
        if (iVar.f37489f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        androidx.activity.c cVar2 = iVar.f37489f;
        iVar.f37489f = cVar;
        if (cVar2 != null) {
            if (cVar.f2019d == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            iVar.a(cVar.f2018c, i10, z10);
        }
        WeakReference<V> weakReference = this.f9420x;
        if (weakReference != null && weakReference.get() != null) {
            V v4 = this.f9420x.get();
            WeakReference<View> weakReference2 = this.f9421y;
            if (weakReference2 != null) {
                view = weakReference2.get();
            } else {
                view = null;
            }
            if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
                this.f9406a.o(marginLayoutParams, (int) ((v4.getScaleX() * this.f9417t) + this.f9419w));
                view.requestLayout();
            }
        }
    }

    @Override // yc.b
    public final void c() {
        final View view;
        boolean z10;
        boolean z11;
        int i10;
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        androidx.activity.c cVar = iVar.f37489f;
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = null;
        iVar.f37489f = null;
        int i11 = 5;
        if (cVar != null && Build.VERSION.SDK_INT >= 34) {
            fd.d dVar = this.f9406a;
            if (dVar != null && dVar.j() != 0) {
                i11 = 3;
            }
            b bVar = new b();
            WeakReference<View> weakReference = this.f9421y;
            if (weakReference != null) {
                view = weakReference.get();
            } else {
                view = null;
            }
            if (view != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) != null) {
                final int c10 = this.f9406a.c(marginLayoutParams);
                animatorUpdateListener = new ValueAnimator.AnimatorUpdateListener() { // from class: fd.e
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                        SideSheetBehavior.this.f9406a.o(marginLayoutParams, ec.a.b(valueAnimator.getAnimatedFraction(), c10, 0));
                        view.requestLayout();
                    }
                };
            }
            if (cVar.f2019d == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            V v4 = iVar.f37485b;
            if ((Gravity.getAbsoluteGravity(i11, e0.e.d(v4)) & 3) == 3) {
                z11 = true;
            } else {
                z11 = false;
            }
            float scaleX = v4.getScaleX() * v4.getWidth();
            ViewGroup.LayoutParams layoutParams = v4.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z11) {
                    i10 = marginLayoutParams2.leftMargin;
                } else {
                    i10 = marginLayoutParams2.rightMargin;
                }
            } else {
                i10 = 0;
            }
            float f10 = scaleX + i10;
            Property property = View.TRANSLATION_X;
            float[] fArr = new float[1];
            if (z11) {
                f10 = -f10;
            }
            fArr[0] = f10;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v4, (Property<V, Float>) property, fArr);
            if (animatorUpdateListener != null) {
                ofFloat.addUpdateListener(animatorUpdateListener);
            }
            ofFloat.setInterpolator(new u1.b());
            ofFloat.setDuration(ec.a.b(cVar.f2018c, iVar.f37486c, iVar.f37487d));
            ofFloat.addListener(new h(iVar, z10, i11));
            ofFloat.addListener(bVar);
            ofFloat.start();
            return;
        }
        y(5);
    }

    @Override // yc.b
    public final void d() {
        i iVar = this.B;
        if (iVar == null) {
            return;
        }
        if (iVar.f37489f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        androidx.activity.c cVar = iVar.f37489f;
        iVar.f37489f = null;
        if (cVar != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            V v4 = iVar.f37485b;
            animatorSet.playTogether(ObjectAnimator.ofFloat(v4, (Property<V, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(v4, (Property<V, Float>) View.SCALE_Y, 1.0f));
            if (v4 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) v4;
                for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                    animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
                }
            }
            animatorSet.setDuration(iVar.f37488e);
            animatorSet.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void g(@NonNull CoordinatorLayout.f fVar) {
        this.f9420x = null;
        this.f9414q = null;
        this.B = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void j() {
        this.f9420x = null;
        this.f9414q = null;
        this.B = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10;
        g1.c cVar;
        VelocityTracker velocityTracker;
        if ((v4.isShown() || e0.d(v4) != null) && this.f9412i) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            this.f9415r = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0 && (velocityTracker = this.A) != null) {
            velocityTracker.recycle();
            this.A = null;
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        this.A.addMovement(motionEvent);
        if (actionMasked != 0) {
            if ((actionMasked == 1 || actionMasked == 3) && this.f9415r) {
                this.f9415r = false;
                return false;
            }
        } else {
            this.C = (int) motionEvent.getX();
        }
        if (!this.f9415r && (cVar = this.f9414q) != null && cVar.r(motionEvent)) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
        int i11;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        View findViewById;
        int i14;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.b(coordinatorLayout) && !e0.d.b(v4)) {
            v4.setFitsSystemWindows(true);
        }
        int i15 = 0;
        if (this.f9420x == null) {
            this.f9420x = new WeakReference<>(v4);
            this.B = new i(v4);
            g gVar = this.f9407b;
            if (gVar != null) {
                e0.d.q(v4, gVar);
                g gVar2 = this.f9407b;
                float f10 = this.f9411f;
                if (f10 == -1.0f) {
                    f10 = e0.i.i(v4);
                }
                gVar2.j(f10);
            } else {
                ColorStateList colorStateList = this.f9408c;
                if (colorStateList != null) {
                    e0.i.q(v4, colorStateList);
                }
            }
            if (this.f9413p == 5) {
                i14 = 4;
            } else {
                i14 = 0;
            }
            if (v4.getVisibility() != i14) {
                v4.setVisibility(i14);
            }
            B();
            if (e0.d.c(v4) == 0) {
                e0.d.s(v4, 1);
            }
            if (e0.d(v4) == null) {
                e0.n(v4, v4.getResources().getString(R.string.side_sheet_accessibility_pane_title));
            }
        }
        if (Gravity.getAbsoluteGravity(((CoordinatorLayout.f) v4.getLayoutParams()).f2992c, i10) == 3) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        fd.d dVar = this.f9406a;
        if (dVar == null || dVar.j() != i11) {
            k kVar = this.f9409d;
            if (i11 == 0) {
                this.f9406a = new fd.b(this);
                if (kVar != null) {
                    CoordinatorLayout.f x10 = x();
                    if (x10 != null && ((ViewGroup.MarginLayoutParams) x10).rightMargin > 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        k.a aVar = new k.a(kVar);
                        aVar.f(0.0f);
                        aVar.d(0.0f);
                        k kVar2 = new k(aVar);
                        g gVar3 = this.f9407b;
                        if (gVar3 != null) {
                            gVar3.setShapeAppearanceModel(kVar2);
                        }
                    }
                }
            } else if (i11 == 1) {
                this.f9406a = new fd.a(this);
                if (kVar != null) {
                    CoordinatorLayout.f x11 = x();
                    if (x11 != null && ((ViewGroup.MarginLayoutParams) x11).leftMargin > 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        k.a aVar2 = new k.a(kVar);
                        aVar2.e(0.0f);
                        aVar2.c(0.0f);
                        k kVar3 = new k(aVar2);
                        g gVar4 = this.f9407b;
                        if (gVar4 != null) {
                            gVar4.setShapeAppearanceModel(kVar3);
                        }
                    }
                }
            } else {
                throw new IllegalArgumentException(androidx.activity.b.c("Invalid sheet edge position value: ", i11, ". Must be 0 or 1."));
            }
        }
        if (this.f9414q == null) {
            this.f9414q = new g1.c(coordinatorLayout.getContext(), coordinatorLayout, this.E);
        }
        int h = this.f9406a.h(v4);
        coordinatorLayout.r(v4, i10);
        this.u = coordinatorLayout.getWidth();
        this.f9418v = this.f9406a.i(coordinatorLayout);
        this.f9417t = v4.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) v4.getLayoutParams();
        if (marginLayoutParams != null) {
            i12 = this.f9406a.a(marginLayoutParams);
        } else {
            i12 = 0;
        }
        this.f9419w = i12;
        int i16 = this.f9413p;
        if (i16 != 1 && i16 != 2) {
            if (i16 != 3) {
                if (i16 == 5) {
                    i15 = this.f9406a.e();
                } else {
                    throw new IllegalStateException("Unexpected value: " + this.f9413p);
                }
            }
        } else {
            i15 = h - this.f9406a.h(v4);
        }
        v4.offsetLeftAndRight(i15);
        if (this.f9421y == null && (i13 = this.f9422z) != -1 && (findViewById = coordinatorLayout.findViewById(i13)) != null) {
            this.f9421y = new WeakReference<>(findViewById);
        }
        for (fd.c cVar : this.D) {
            if (cVar instanceof fd.f) {
                ((fd.f) cVar).getClass();
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(ViewGroup.getChildMeasureSpec(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void s(@NonNull View view, @NonNull Parcelable parcelable) {
        int i10 = ((c) parcelable).f9425c;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.f9413p = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @NonNull
    public final Parcelable t(@NonNull View view) {
        return new c(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        VelocityTracker velocityTracker;
        boolean z13 = false;
        if (!v4.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.f9413p;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        g1.c cVar = this.f9414q;
        if (cVar != null && (this.f9412i || i10 == 1)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.k(motionEvent);
        }
        if (actionMasked == 0 && (velocityTracker = this.A) != null) {
            velocityTracker.recycle();
            this.A = null;
        }
        if (this.A == null) {
            this.A = VelocityTracker.obtain();
        }
        this.A.addMovement(motionEvent);
        g1.c cVar2 = this.f9414q;
        if (cVar2 != null && (this.f9412i || this.f9413p == 1)) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 && actionMasked == 2 && !this.f9415r) {
            if (cVar2 != null && (this.f9412i || this.f9413p == 1)) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 && Math.abs(this.C - motionEvent.getX()) > this.f9414q.f14527b) {
                z13 = true;
            }
            if (z13) {
                this.f9414q.b(v4, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.f9415r;
    }

    public final CoordinatorLayout.f x() {
        V v4;
        WeakReference<V> weakReference = this.f9420x;
        if (weakReference != null && (v4 = weakReference.get()) != null && (v4.getLayoutParams() instanceof CoordinatorLayout.f)) {
            return (CoordinatorLayout.f) v4.getLayoutParams();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        if (v0.e0.g.b(r1) != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(int i10) {
        String str;
        boolean z10 = true;
        if (i10 != 1 && i10 != 2) {
            WeakReference<V> weakReference = this.f9420x;
            if (weakReference != null && weakReference.get() != null) {
                V v4 = this.f9420x.get();
                l0.h hVar = new l0.h(this, i10, 1);
                ViewParent parent = v4.getParent();
                if (parent != null && parent.isLayoutRequested()) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                }
                z10 = false;
                if (z10) {
                    v4.post(hVar);
                    return;
                } else {
                    hVar.run();
                    return;
                }
            }
            z(i10);
            return;
        }
        StringBuilder sb2 = new StringBuilder("STATE_");
        if (i10 == 1) {
            str = "DRAGGING";
        } else {
            str = "SETTLING";
        }
        throw new IllegalArgumentException(a0.a.n(sb2, str, " should not be set externally."));
    }

    public final void z(int i10) {
        V v4;
        int i11;
        if (this.f9413p == i10) {
            return;
        }
        this.f9413p = i10;
        WeakReference<V> weakReference = this.f9420x;
        if (weakReference == null || (v4 = weakReference.get()) == null) {
            return;
        }
        if (this.f9413p == 5) {
            i11 = 4;
        } else {
            i11 = 0;
        }
        if (v4.getVisibility() != i11) {
            v4.setVisibility(i11);
        }
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            ((fd.c) it.next()).a();
        }
        B();
    }

    /* loaded from: classes2.dex */
    public static class c extends f1.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public final int f9425c;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.ClassLoaderCreator<c> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final c createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new c[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new c(parcel, (ClassLoader) null);
            }
        }

        public c(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9425c = parcel.readInt();
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f9425c);
        }

        public c(AbsSavedState absSavedState, @NonNull SideSheetBehavior sideSheetBehavior) {
            super(absSavedState);
            this.f9425c = sideSheetBehavior.f9413p;
        }
    }

    public SideSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f9410e = new d();
        this.f9412i = true;
        this.f9413p = 5;
        this.f9416s = 0.1f;
        this.f9422z = -1;
        this.D = new LinkedHashSet();
        this.E = new a();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.O);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f9408c = bd.c.a(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.f9409d = new k(k.b(context, attributeSet, 0, 2132018360));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            int resourceId = obtainStyledAttributes.getResourceId(5, -1);
            this.f9422z = resourceId;
            WeakReference<View> weakReference = this.f9421y;
            if (weakReference != null) {
                weakReference.clear();
            }
            this.f9421y = null;
            WeakReference<V> weakReference2 = this.f9420x;
            if (weakReference2 != null) {
                V v4 = weakReference2.get();
                if (resourceId != -1) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    if (e0.g.c(v4)) {
                        v4.requestLayout();
                    }
                }
            }
        }
        k kVar = this.f9409d;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f9407b = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f9408c;
            if (colorStateList != null) {
                this.f9407b.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f9407b.setTint(typedValue.data);
            }
        }
        this.f9411f = obtainStyledAttributes.getDimension(2, -1.0f);
        this.f9412i = obtainStyledAttributes.getBoolean(4, true);
        obtainStyledAttributes.recycle();
        ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
