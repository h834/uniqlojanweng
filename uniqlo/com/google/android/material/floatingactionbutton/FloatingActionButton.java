package com.google.android.material.floatingactionbutton;

import ac.g;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.n;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.d;
import com.uniqlo.sg.catalogue.R;
import ec.h;
import ed.i;
import ed.o;
import hc.b;
import hc.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import xc.k;
import xc.p;
import xc.q;

/* loaded from: classes2.dex */
public class FloatingActionButton extends q implements vc.a, o, CoordinatorLayout.b {

    /* renamed from: b, reason: collision with root package name */
    public ColorStateList f9307b;

    /* renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f9308c;

    /* renamed from: d, reason: collision with root package name */
    public ColorStateList f9309d;

    /* renamed from: e, reason: collision with root package name */
    public PorterDuff.Mode f9310e;

    /* renamed from: f, reason: collision with root package name */
    public ColorStateList f9311f;

    /* renamed from: i, reason: collision with root package name */
    public int f9312i;

    /* renamed from: p, reason: collision with root package name */
    public int f9313p;

    /* renamed from: q, reason: collision with root package name */
    public int f9314q;

    /* renamed from: r, reason: collision with root package name */
    public int f9315r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f9316s;

    /* renamed from: t, reason: collision with root package name */
    public final Rect f9317t;
    public final Rect u;

    /* renamed from: v, reason: collision with root package name */
    @NonNull
    public final n f9318v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public final vc.b f9319w;

    /* renamed from: x, reason: collision with root package name */
    public wc.c f9320x;

    /* loaded from: classes2.dex */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements dd.b {
        public b() {
        }
    }

    /* loaded from: classes2.dex */
    public class c<T extends FloatingActionButton> implements d.f {
        public c(FloatingActionButton floatingActionButton) {
        }

        @Override // com.google.android.material.floatingactionbutton.d.f
        public final void a() {
            throw null;
        }

        @Override // com.google.android.material.floatingactionbutton.d.f
        public final void b() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            ((c) obj).getClass();
            throw null;
        }

        public final int hashCode() {
            throw null;
        }
    }

    public FloatingActionButton(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, R.attr.floatingActionButtonStyle, 2132018217), attributeSet, R.attr.floatingActionButtonStyle);
        this.f9317t = new Rect();
        this.u = new Rect();
        Context context2 = getContext();
        TypedArray d5 = k.d(context2, attributeSet, g.f464w, R.attr.floatingActionButtonStyle, 2132018217, new int[0]);
        this.f9307b = bd.c.a(context2, d5, 1);
        this.f9308c = p.c(d5.getInt(2, -1), null);
        this.f9311f = bd.c.a(context2, d5, 12);
        this.f9312i = d5.getInt(7, -1);
        this.f9313p = d5.getDimensionPixelSize(6, 0);
        int dimensionPixelSize = d5.getDimensionPixelSize(3, 0);
        float dimension = d5.getDimension(4, 0.0f);
        float dimension2 = d5.getDimension(9, 0.0f);
        float dimension3 = d5.getDimension(11, 0.0f);
        this.f9316s = d5.getBoolean(16, false);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.mtrl_fab_min_touch_target);
        setMaxImageSize(d5.getDimensionPixelSize(10, 0));
        h a10 = h.a(context2, d5, 15);
        h a11 = h.a(context2, d5, 8);
        i iVar = ed.k.f12829m;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, g.G, R.attr.floatingActionButtonStyle, 2132018217);
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = obtainStyledAttributes.getResourceId(1, 0);
        obtainStyledAttributes.recycle();
        ed.k kVar = new ed.k(ed.k.a(context2, resourceId, resourceId2, iVar));
        boolean z10 = d5.getBoolean(5, false);
        setEnabled(d5.getBoolean(0, true));
        d5.recycle();
        n nVar = new n(this);
        this.f9318v = nVar;
        nVar.b(attributeSet, R.attr.floatingActionButtonStyle);
        this.f9319w = new vc.b(this);
        getImpl().n(kVar);
        getImpl().g(this.f9307b, this.f9308c, this.f9311f, dimensionPixelSize);
        getImpl().f9342k = dimensionPixelSize2;
        d impl = getImpl();
        if (impl.h != dimension) {
            impl.h = dimension;
            impl.k(dimension, impl.f9340i, impl.f9341j);
        }
        d impl2 = getImpl();
        if (impl2.f9340i != dimension2) {
            impl2.f9340i = dimension2;
            impl2.k(impl2.h, dimension2, impl2.f9341j);
        }
        d impl3 = getImpl();
        if (impl3.f9341j != dimension3) {
            impl3.f9341j = dimension3;
            impl3.k(impl3.h, impl3.f9340i, dimension3);
        }
        getImpl().f9344m = a10;
        getImpl().f9345n = a11;
        getImpl().f9338f = z10;
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private d getImpl() {
        if (this.f9320x == null) {
            this.f9320x = new wc.c(this, new b());
        }
        return this.f9320x;
    }

    @Override // vc.a
    public final boolean a() {
        return this.f9319w.f33340b;
    }

    public final void d() {
        d impl = getImpl();
        if (impl.f9351t == null) {
            impl.f9351t = new ArrayList<>();
        }
        impl.f9351t.add(null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().j(getDrawableState());
    }

    public final void e(@NonNull e eVar) {
        d impl = getImpl();
        if (impl.f9350s == null) {
            impl.f9350s = new ArrayList<>();
        }
        impl.f9350s.add(eVar);
    }

    public final void f() {
        d impl = getImpl();
        c cVar = new c(this);
        if (impl.u == null) {
            impl.u = new ArrayList<>();
        }
        impl.u.add(cVar);
    }

    public final int g(int i10) {
        int i11 = this.f9313p;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            if (i10 != 1) {
                return resources.getDimensionPixelSize(R.dimen.design_fab_size_normal);
            }
            return resources.getDimensionPixelSize(R.dimen.design_fab_size_mini);
        }
        if (Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470) {
            return g(1);
        }
        return g(0);
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.f9307b;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.f9308c;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public CoordinatorLayout.c<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().e();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().f9340i;
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().f9341j;
    }

    public Drawable getContentBackground() {
        return getImpl().f9337e;
    }

    public int getCustomSize() {
        return this.f9313p;
    }

    public int getExpandedComponentIdHint() {
        return this.f9319w.f33341c;
    }

    public h getHideMotionSpec() {
        return getImpl().f9345n;
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.f9311f;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.f9311f;
    }

    @NonNull
    public ed.k getShapeAppearanceModel() {
        ed.k kVar = getImpl().f9333a;
        kVar.getClass();
        return kVar;
    }

    public h getShowMotionSpec() {
        return getImpl().f9344m;
    }

    public int getSize() {
        return this.f9312i;
    }

    public int getSizeDimension() {
        return g(this.f9312i);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.f9309d;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.f9310e;
    }

    public boolean getUseCompatPadding() {
        return this.f9316s;
    }

    public final void h(hc.b bVar, boolean z10) {
        com.google.android.material.floatingactionbutton.a aVar;
        boolean z11;
        int i10;
        AnimatorSet c10;
        d impl = getImpl();
        if (bVar == null) {
            aVar = null;
        } else {
            aVar = new com.google.android.material.floatingactionbutton.a(this, bVar);
        }
        boolean z12 = true;
        if (impl.f9352v.getVisibility() != 0 ? impl.f9349r != 2 : impl.f9349r == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            Animator animator = impl.f9343l;
            if (animator != null) {
                animator.cancel();
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            FloatingActionButton floatingActionButton = impl.f9352v;
            if (!e0.g.c(floatingActionButton) || floatingActionButton.isInEditMode()) {
                z12 = false;
            }
            if (z12) {
                h hVar = impl.f9345n;
                if (hVar != null) {
                    c10 = impl.b(hVar, 0.0f, 0.0f, 0.0f);
                } else {
                    c10 = impl.c(0.0f, 0.4f, 0.4f, d.F, d.G);
                }
                c10.addListener(new com.google.android.material.floatingactionbutton.b(impl, z10, aVar));
                ArrayList<Animator.AnimatorListener> arrayList = impl.f9351t;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        c10.addListener(it.next());
                    }
                }
                c10.start();
                return;
            }
            if (z10) {
                i10 = 8;
            } else {
                i10 = 4;
            }
            floatingActionButton.b(i10, z10);
            if (aVar != null) {
                aVar.f9324a.a(aVar.f9325b);
            }
        }
    }

    public final boolean i() {
        d impl = getImpl();
        if (impl.f9352v.getVisibility() == 0) {
            if (impl.f9349r != 1) {
                return false;
            }
        } else if (impl.f9349r == 2) {
            return false;
        }
        return true;
    }

    public final boolean j() {
        d impl = getImpl();
        if (impl.f9352v.getVisibility() != 0) {
            if (impl.f9349r != 2) {
                return false;
            }
        } else if (impl.f9349r == 1) {
            return false;
        }
        return true;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().h();
    }

    public final void k(@NonNull Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.f9317t;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public final void l() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.f9309d;
        if (colorStateList == null) {
            drawable.clearColorFilter();
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.f9310e;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(androidx.appcompat.widget.i.c(colorForState, mode));
    }

    public final void m(b.a aVar, boolean z10) {
        com.google.android.material.floatingactionbutton.a aVar2;
        boolean z11;
        boolean z12;
        AnimatorSet c10;
        float f10;
        float f11;
        d impl = getImpl();
        if (aVar == null) {
            aVar2 = null;
        } else {
            aVar2 = new com.google.android.material.floatingactionbutton.a(this, aVar);
        }
        boolean z13 = true;
        if (impl.f9352v.getVisibility() == 0 ? impl.f9349r != 1 : impl.f9349r == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            Animator animator = impl.f9343l;
            if (animator != null) {
                animator.cancel();
            }
            if (impl.f9344m == null) {
                z12 = true;
            } else {
                z12 = false;
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            FloatingActionButton floatingActionButton = impl.f9352v;
            if (!e0.g.c(floatingActionButton) || floatingActionButton.isInEditMode()) {
                z13 = false;
            }
            Matrix matrix = impl.A;
            if (z13) {
                if (floatingActionButton.getVisibility() != 0) {
                    float f12 = 0.0f;
                    floatingActionButton.setAlpha(0.0f);
                    if (z12) {
                        f10 = 0.4f;
                    } else {
                        f10 = 0.0f;
                    }
                    floatingActionButton.setScaleY(f10);
                    if (z12) {
                        f11 = 0.4f;
                    } else {
                        f11 = 0.0f;
                    }
                    floatingActionButton.setScaleX(f11);
                    if (z12) {
                        f12 = 0.4f;
                    }
                    impl.f9347p = f12;
                    impl.a(f12, matrix);
                    floatingActionButton.setImageMatrix(matrix);
                }
                h hVar = impl.f9344m;
                if (hVar != null) {
                    c10 = impl.b(hVar, 1.0f, 1.0f, 1.0f);
                } else {
                    c10 = impl.c(1.0f, 1.0f, 1.0f, d.D, d.E);
                }
                c10.addListener(new com.google.android.material.floatingactionbutton.c(impl, z10, aVar2));
                ArrayList<Animator.AnimatorListener> arrayList = impl.f9350s;
                if (arrayList != null) {
                    Iterator<Animator.AnimatorListener> it = arrayList.iterator();
                    while (it.hasNext()) {
                        c10.addListener(it.next());
                    }
                }
                c10.start();
                return;
            }
            floatingActionButton.b(0, z10);
            floatingActionButton.setAlpha(1.0f);
            floatingActionButton.setScaleY(1.0f);
            floatingActionButton.setScaleX(1.0f);
            impl.f9347p = 1.0f;
            impl.a(1.0f, matrix);
            floatingActionButton.setImageMatrix(matrix);
            if (aVar2 != null) {
                aVar2.f9324a.b();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        d impl = getImpl();
        ed.g gVar = impl.f9334b;
        FloatingActionButton floatingActionButton = impl.f9352v;
        if (gVar != null) {
            ed.h.d(floatingActionButton, gVar);
        }
        if (!(impl instanceof wc.c)) {
            ViewTreeObserver viewTreeObserver = floatingActionButton.getViewTreeObserver();
            if (impl.B == null) {
                impl.B = new wc.b(impl);
            }
            viewTreeObserver.addOnPreDrawListener(impl.B);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d impl = getImpl();
        ViewTreeObserver viewTreeObserver = impl.f9352v.getViewTreeObserver();
        wc.b bVar = impl.B;
        if (bVar != null) {
            viewTreeObserver.removeOnPreDrawListener(bVar);
            impl.B = null;
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.f9314q = (sizeDimension - this.f9315r) / 2;
        getImpl().q();
        int min = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.f9317t;
        setMeasuredDimension(rect.left + min + rect.right, min + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof hd.a)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        hd.a aVar = (hd.a) parcelable;
        super.onRestoreInstanceState(aVar.f13459a);
        Bundle orDefault = aVar.f15783c.getOrDefault("expandableWidgetHelper", null);
        orDefault.getClass();
        vc.b bVar = this.f9319w;
        bVar.getClass();
        bVar.f33340b = orDefault.getBoolean("expanded", false);
        bVar.f33341c = orDefault.getInt("expandedComponentIdHint", 0);
        if (bVar.f33340b) {
            View view = bVar.f33339a;
            ViewParent parent = view.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).c(view);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable onSaveInstanceState = super.onSaveInstanceState();
        if (onSaveInstanceState == null) {
            onSaveInstanceState = new Bundle();
        }
        hd.a aVar = new hd.a(onSaveInstanceState);
        w.h<String, Bundle> hVar = aVar.f15783c;
        vc.b bVar = this.f9319w;
        bVar.getClass();
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", bVar.f33340b);
        bundle.putInt("expandedComponentIdHint", bVar.f33341c);
        hVar.put("expandableWidgetHelper", bundle);
        return aVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        int i10;
        if (motionEvent.getAction() == 0) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            Rect rect = this.u;
            rect.set(0, 0, measuredWidth, measuredHeight);
            k(rect);
            wc.c cVar = this.f9320x;
            if (cVar.f9338f) {
                i10 = Math.max((cVar.f9342k - cVar.f9352v.getSizeDimension()) / 2, 0);
            } else {
                i10 = 0;
            }
            int i11 = -i10;
            rect.inset(i11, i11);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        Log.i("FloatingActionButton", "Setting a custom background is not supported.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.f9307b != colorStateList) {
            this.f9307b = colorStateList;
            d impl = getImpl();
            ed.g gVar = impl.f9334b;
            if (gVar != null) {
                gVar.setTintList(colorStateList);
            }
            wc.a aVar = impl.f9336d;
            if (aVar != null) {
                if (colorStateList != null) {
                    aVar.f34153m = colorStateList.getColorForState(aVar.getState(), aVar.f34153m);
                }
                aVar.f34156p = colorStateList;
                aVar.f34154n = true;
                aVar.invalidateSelf();
            }
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.f9308c != mode) {
            this.f9308c = mode;
            ed.g gVar = getImpl().f9334b;
            if (gVar != null) {
                gVar.setTintMode(mode);
            }
        }
    }

    public void setCompatElevation(float f10) {
        d impl = getImpl();
        if (impl.h != f10) {
            impl.h = f10;
            impl.k(f10, impl.f9340i, impl.f9341j);
        }
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        d impl = getImpl();
        if (impl.f9340i != f10) {
            impl.f9340i = f10;
            impl.k(impl.h, f10, impl.f9341j);
        }
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        d impl = getImpl();
        if (impl.f9341j != f10) {
            impl.f9341j = f10;
            impl.k(impl.h, impl.f9340i, f10);
        }
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 >= 0) {
            if (i10 != this.f9313p) {
                this.f9313p = i10;
                requestLayout();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Custom size must be non-negative");
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        ed.g gVar = getImpl().f9334b;
        if (gVar != null) {
            gVar.j(f10);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().f9338f) {
            getImpl().f9338f = z10;
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.f9319w.f33341c = i10;
    }

    public void setHideMotionSpec(h hVar) {
        getImpl().f9345n = hVar;
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(h.b(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            d impl = getImpl();
            float f10 = impl.f9347p;
            impl.f9347p = f10;
            Matrix matrix = impl.A;
            impl.a(f10, matrix);
            impl.f9352v.setImageMatrix(matrix);
            if (this.f9309d != null) {
                l();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.f9318v.c(i10);
        l();
    }

    public void setMaxImageSize(int i10) {
        this.f9315r = i10;
        d impl = getImpl();
        if (impl.f9348q != i10) {
            impl.f9348q = i10;
            float f10 = impl.f9347p;
            impl.f9347p = f10;
            Matrix matrix = impl.A;
            impl.a(f10, matrix);
            impl.f9352v.setImageMatrix(matrix);
        }
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        ArrayList<d.f> arrayList = getImpl().u;
        if (arrayList != null) {
            Iterator<d.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        ArrayList<d.f> arrayList = getImpl().u;
        if (arrayList != null) {
            Iterator<d.f> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().b();
            }
        }
    }

    public void setShadowPaddingEnabled(boolean z10) {
        d impl = getImpl();
        impl.f9339g = z10;
        impl.q();
    }

    @Override // ed.o
    public void setShapeAppearanceModel(@NonNull ed.k kVar) {
        getImpl().n(kVar);
    }

    public void setShowMotionSpec(h hVar) {
        getImpl().f9344m = hVar;
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(h.b(getContext(), i10));
    }

    public void setSize(int i10) {
        this.f9313p = 0;
        if (i10 != this.f9312i) {
            this.f9312i = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.f9309d != colorStateList) {
            this.f9309d = colorStateList;
            l();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.f9310e != mode) {
            this.f9310e = mode;
            l();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().l();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().l();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f9316s != z10) {
            this.f9316s = z10;
            getImpl().i();
        }
    }

    @Override // xc.q, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    /* loaded from: classes2.dex */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.c<T> {

        /* renamed from: a, reason: collision with root package name */
        public Rect f9321a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f9322b;

        public BaseBehavior() {
            this.f9322b = true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean e(@NonNull View view, @NonNull Rect rect) {
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            int left = floatingActionButton.getLeft();
            Rect rect2 = floatingActionButton.f9317t;
            rect.set(left + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final void g(@NonNull CoordinatorLayout.f fVar) {
            if (fVar.h == 0) {
                fVar.h = 80;
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean h(CoordinatorLayout coordinatorLayout, @NonNull View view, View view2) {
            boolean z10;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (view2 instanceof AppBarLayout) {
                y(coordinatorLayout, (AppBarLayout) view2, floatingActionButton);
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.f) {
                    z10 = ((CoordinatorLayout.f) layoutParams).f2990a instanceof BottomSheetBehavior;
                } else {
                    z10 = false;
                }
                if (z10) {
                    z(view2, floatingActionButton);
                }
            }
            return false;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            int i11;
            boolean z10;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            ArrayList e10 = coordinatorLayout.e(floatingActionButton);
            int size = e10.size();
            int i12 = 0;
            for (int i13 = 0; i13 < size; i13++) {
                View view2 = (View) e10.get(i13);
                if (view2 instanceof AppBarLayout) {
                    if (y(coordinatorLayout, (AppBarLayout) view2, floatingActionButton)) {
                        break;
                    }
                } else {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    if (layoutParams instanceof CoordinatorLayout.f) {
                        z10 = ((CoordinatorLayout.f) layoutParams).f2990a instanceof BottomSheetBehavior;
                    } else {
                        z10 = false;
                    }
                    if (z10 && z(view2, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.r(floatingActionButton, i10);
            Rect rect = floatingActionButton.f9317t;
            if (rect != null && rect.centerX() > 0 && rect.centerY() > 0) {
                CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
                if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) fVar).rightMargin) {
                    i11 = rect.right;
                } else if (floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) fVar).leftMargin) {
                    i11 = -rect.left;
                } else {
                    i11 = 0;
                }
                if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin) {
                    i12 = rect.bottom;
                } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) fVar).topMargin) {
                    i12 = -rect.top;
                }
                if (i12 != 0) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    floatingActionButton.offsetTopAndBottom(i12);
                }
                if (i11 != 0) {
                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                    floatingActionButton.offsetLeftAndRight(i11);
                    return true;
                }
                return true;
            }
            return true;
        }

        public final boolean x(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            CoordinatorLayout.f fVar = (CoordinatorLayout.f) floatingActionButton.getLayoutParams();
            if (!this.f9322b || fVar.f2995f != view.getId() || floatingActionButton.getUserSetVisibility() != 0) {
                return false;
            }
            return true;
        }

        public final boolean y(CoordinatorLayout coordinatorLayout, @NonNull AppBarLayout appBarLayout, @NonNull FloatingActionButton floatingActionButton) {
            if (!x(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.f9321a == null) {
                this.f9321a = new Rect();
            }
            Rect rect = this.f9321a;
            xc.c.a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.m(null, false);
            return true;
        }

        public final boolean z(@NonNull View view, @NonNull FloatingActionButton floatingActionButton) {
            if (!x(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.h(null, false);
                return true;
            }
            floatingActionButton.m(null, false);
            return true;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.f465x);
            this.f9322b = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.f9311f != colorStateList) {
            this.f9311f = colorStateList;
            getImpl().m(this.f9311f);
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class a {
        public void b() {
        }

        public void a(FloatingActionButton floatingActionButton) {
        }
    }
}
