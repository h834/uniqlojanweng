package com.google.android.material.bottomappbar;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.uniqlo.sg.catalogue.R;
import ed.h;
import hc.c;
import hc.d;
import hc.e;
import hc.f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import xc.p;
import yc.j;

/* loaded from: classes2.dex */
public final class BottomAppBar extends Toolbar implements CoordinatorLayout.b {

    /* renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ int f9009r0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public Integer f9010f0;
    public Animator g0;

    /* renamed from: h0, reason: collision with root package name */
    public Animator f9011h0;

    /* renamed from: i0, reason: collision with root package name */
    public int f9012i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f9013j0;

    /* renamed from: k0, reason: collision with root package name */
    public int f9014k0;

    /* renamed from: l0, reason: collision with root package name */
    public int f9015l0;

    /* renamed from: m0, reason: collision with root package name */
    public int f9016m0;

    /* renamed from: n0, reason: collision with root package name */
    public boolean f9017n0;

    /* renamed from: o0, reason: collision with root package name */
    public int f9018o0;

    /* renamed from: p0, reason: collision with root package name */
    public boolean f9019p0;

    /* renamed from: q0, reason: collision with root package name */
    public Behavior f9020q0;

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ActionMenuView f9025a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f9026b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f9027c;

        public a(ActionMenuView actionMenuView, int i10, boolean z10) {
            this.f9025a = actionMenuView;
            this.f9026b = i10;
            this.f9027c = z10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = this.f9026b;
            boolean z10 = this.f9027c;
            BottomAppBar bottomAppBar = BottomAppBar.this;
            this.f9025a.setTranslationX(bottomAppBar.x(r3, i10, z10));
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends f1.a {
        public static final Parcelable.Creator<b> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public int f9029c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f9030d;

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

        public b(Toolbar.i iVar) {
            super(iVar);
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f9029c);
            parcel.writeInt(this.f9030d ? 1 : 0);
        }

        public b(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9029c = parcel.readInt();
            this.f9030d = parcel.readInt() != 0;
        }
    }

    private ActionMenuView getActionMenuView() {
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt instanceof ActionMenuView) {
                return (ActionMenuView) childAt;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getBottomInset() {
        return 0;
    }

    private int getFabAlignmentAnimationDuration() {
        return j.c(getContext(), R.attr.motionDurationLong2, 300);
    }

    private float getFabTranslationX() {
        return y(this.f9012i0);
    }

    private float getFabTranslationY() {
        int i10;
        if (this.f9014k0 == 1) {
            return -getTopEdgeTreatment().f15781d;
        }
        View w10 = w();
        if (w10 != null) {
            i10 = (-((getMeasuredHeight() + getBottomInset()) - w10.getMeasuredHeight())) / 2;
        } else {
            i10 = 0;
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getLeftInset() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRightInset() {
        return 0;
    }

    @NonNull
    private f getTopEdgeTreatment() {
        throw null;
    }

    public final void A() {
        f topEdgeTreatment = getTopEdgeTreatment();
        getFabTranslationX();
        topEdgeTreatment.getClass();
        if (this.f9019p0) {
            z();
        }
        throw null;
    }

    public final void B(int i10) {
        float f10 = i10;
        if (f10 == getTopEdgeTreatment().f15780c) {
            return;
        }
        getTopEdgeTreatment().f15780c = f10;
        throw null;
    }

    public final void C(@NonNull ActionMenuView actionMenuView, int i10, boolean z10, boolean z11) {
        a aVar = new a(actionMenuView, i10, z10);
        if (z11) {
            actionMenuView.post(aVar);
        } else {
            aVar.run();
        }
    }

    public ColorStateList getBackgroundTint() {
        throw null;
    }

    public float getCradleVerticalOffset() {
        return getTopEdgeTreatment().f15781d;
    }

    public int getFabAlignmentMode() {
        return this.f9012i0;
    }

    public int getFabAlignmentModeEndMargin() {
        return this.f9015l0;
    }

    public int getFabAnchorMode() {
        return this.f9014k0;
    }

    public int getFabAnimationMode() {
        return this.f9013j0;
    }

    public float getFabCradleMargin() {
        return getTopEdgeTreatment().f15779b;
    }

    public float getFabCradleRoundedCornerRadius() {
        return getTopEdgeTreatment().f15778a;
    }

    public boolean getHideOnScroll() {
        return this.f9017n0;
    }

    public int getMenuAlignmentMode() {
        return this.f9016m0;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        h.d(this, null);
        throw null;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            Animator animator = this.f9011h0;
            if (animator != null) {
                animator.cancel();
            }
            Animator animator2 = this.g0;
            if (animator2 != null) {
                animator2.cancel();
            }
            A();
            throw null;
        }
        ActionMenuView actionMenuView = getActionMenuView();
        if (actionMenuView != null && this.f9011h0 == null) {
            actionMenuView.setAlpha(1.0f);
            if (!z()) {
                C(actionMenuView, 0, false, false);
            } else {
                C(actionMenuView, this.f9012i0, this.f9019p0, false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof b)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        b bVar = (b) parcelable;
        super.onRestoreInstanceState(bVar.f13459a);
        this.f9012i0 = bVar.f9029c;
        this.f9019p0 = bVar.f9030d;
    }

    @Override // androidx.appcompat.widget.Toolbar, android.view.View
    @NonNull
    public final Parcelable onSaveInstanceState() {
        b bVar = new b((Toolbar.i) super.onSaveInstanceState());
        bVar.f9029c = this.f9012i0;
        bVar.f9030d = this.f9019p0;
        return bVar;
    }

    public void setBackgroundTint(ColorStateList colorStateList) {
        a.b.h(null, colorStateList);
    }

    public void setCradleVerticalOffset(float f10) {
        if (f10 != getCradleVerticalOffset()) {
            f topEdgeTreatment = getTopEdgeTreatment();
            if (f10 >= 0.0f) {
                topEdgeTreatment.f15781d = f10;
                throw null;
            }
            topEdgeTreatment.getClass();
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        throw null;
    }

    public void setFabAlignmentMode(int i10) {
        int i11;
        this.f9018o0 = 0;
        boolean z10 = this.f9019p0;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (!e0.g.c(this)) {
            int i12 = this.f9018o0;
            if (i12 != 0) {
                this.f9018o0 = 0;
                getMenu().clear();
                k(i12);
            }
        } else {
            Animator animator = this.f9011h0;
            if (animator != null) {
                animator.cancel();
            }
            ArrayList arrayList = new ArrayList();
            if (!z()) {
                z10 = false;
                i11 = 0;
            } else {
                i11 = i10;
            }
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                float fabAlignmentAnimationDuration = getFabAlignmentAnimationDuration();
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(actionMenuView, "alpha", 1.0f);
                ofFloat.setDuration(0.8f * fabAlignmentAnimationDuration);
                if (Math.abs(actionMenuView.getTranslationX() - x(actionMenuView, i11, z10)) > 1.0f) {
                    ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(actionMenuView, "alpha", 0.0f);
                    ofFloat2.setDuration(fabAlignmentAnimationDuration * 0.2f);
                    ofFloat2.addListener(new d(this, actionMenuView, i11, z10));
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playSequentially(ofFloat2, ofFloat);
                    arrayList.add(animatorSet);
                } else if (actionMenuView.getAlpha() < 1.0f) {
                    arrayList.add(ofFloat);
                }
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.playTogether(arrayList);
            this.f9011h0 = animatorSet2;
            animatorSet2.addListener(new c(this));
            this.f9011h0.start();
        }
        if (this.f9012i0 != i10 && e0.g.c(this)) {
            Animator animator2 = this.g0;
            if (animator2 != null) {
                animator2.cancel();
            }
            ArrayList arrayList2 = new ArrayList();
            FloatingActionButton floatingActionButton = null;
            if (this.f9013j0 == 1) {
                View w10 = w();
                if (w10 instanceof FloatingActionButton) {
                    floatingActionButton = (FloatingActionButton) w10;
                }
                ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(floatingActionButton, "translationX", y(i10));
                ofFloat3.setDuration(getFabAlignmentAnimationDuration());
                arrayList2.add(ofFloat3);
            } else {
                View w11 = w();
                if (w11 instanceof FloatingActionButton) {
                    floatingActionButton = (FloatingActionButton) w11;
                }
                if (floatingActionButton != null && !floatingActionButton.i()) {
                    floatingActionButton.h(new hc.b(this, i10), true);
                }
            }
            AnimatorSet animatorSet3 = new AnimatorSet();
            animatorSet3.playTogether(arrayList2);
            animatorSet3.setInterpolator(j.d(getContext(), R.attr.motionEasingEmphasizedInterpolator, ec.a.f12767a));
            this.g0 = animatorSet3;
            animatorSet3.addListener(new hc.a(this));
            this.g0.start();
        }
        this.f9012i0 = i10;
    }

    public void setFabAlignmentModeEndMargin(int i10) {
        if (this.f9015l0 == i10) {
            return;
        }
        this.f9015l0 = i10;
        A();
        throw null;
    }

    public void setFabAnchorMode(int i10) {
        this.f9014k0 = i10;
        A();
        throw null;
    }

    public void setFabAnimationMode(int i10) {
        this.f9013j0 = i10;
    }

    public void setFabCornerSize(float f10) {
        if (f10 == getTopEdgeTreatment().f15782e) {
            return;
        }
        getTopEdgeTreatment().f15782e = f10;
        throw null;
    }

    public void setFabCradleMargin(float f10) {
        if (f10 == getFabCradleMargin()) {
            return;
        }
        getTopEdgeTreatment().f15779b = f10;
        throw null;
    }

    public void setFabCradleRoundedCornerRadius(float f10) {
        if (f10 == getFabCradleRoundedCornerRadius()) {
            return;
        }
        getTopEdgeTreatment().f15778a = f10;
        throw null;
    }

    public void setHideOnScroll(boolean z10) {
        this.f9017n0 = z10;
    }

    public void setMenuAlignmentMode(int i10) {
        if (this.f9016m0 != i10) {
            this.f9016m0 = i10;
            ActionMenuView actionMenuView = getActionMenuView();
            if (actionMenuView != null) {
                C(actionMenuView, this.f9012i0, z(), false);
            }
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null && this.f9010f0 != null) {
            drawable = drawable.mutate();
            a.b.g(drawable, this.f9010f0.intValue());
        }
        super.setNavigationIcon(drawable);
    }

    public void setNavigationIconTint(int i10) {
        this.f9010f0 = Integer.valueOf(i10);
        Drawable navigationIcon = getNavigationIcon();
        if (navigationIcon != null) {
            setNavigationIcon(navigationIcon);
        }
    }

    public final View w() {
        if (!(getParent() instanceof CoordinatorLayout)) {
            return null;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) getParent();
        ArrayList<View> orDefault = coordinatorLayout.f2972b.f13453b.getOrDefault(this, null);
        ArrayList arrayList = coordinatorLayout.f2974d;
        arrayList.clear();
        if (orDefault != null) {
            arrayList.addAll(orDefault);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                return view;
            }
        }
        return null;
    }

    public final int x(@NonNull ActionMenuView actionMenuView, int i10, boolean z10) {
        int i11;
        int left;
        int i12;
        boolean z11;
        if (this.f9016m0 != 1 && (i10 != 1 || !z10)) {
            return 0;
        }
        boolean b9 = p.b(this);
        if (b9) {
            i11 = getMeasuredWidth();
        } else {
            i11 = 0;
        }
        for (int i13 = 0; i13 < getChildCount(); i13++) {
            View childAt = getChildAt(i13);
            if ((childAt.getLayoutParams() instanceof Toolbar.g) && (((Toolbar.g) childAt.getLayoutParams()).f16588a & 8388615) == 8388611) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (b9) {
                    i11 = Math.min(i11, childAt.getLeft());
                } else {
                    i11 = Math.max(i11, childAt.getRight());
                }
            }
        }
        if (b9) {
            left = actionMenuView.getRight();
        } else {
            left = actionMenuView.getLeft();
        }
        if (getNavigationIcon() == null) {
            i12 = getResources().getDimensionPixelOffset(R.dimen.m3_bottomappbar_horizontal_padding);
            if (!b9) {
                i12 = -i12;
            }
        } else {
            i12 = 0;
        }
        return i11 - ((left + 0) + i12);
    }

    public final float y(int i10) {
        boolean b9 = p.b(this);
        int i11 = 1;
        if (i10 == 1) {
            View w10 = w();
            int i12 = 0;
            if (this.f9015l0 != -1 && w10 != null) {
                i12 = 0 + (w10.getMeasuredWidth() / 2) + this.f9015l0;
            }
            int measuredWidth = (getMeasuredWidth() / 2) - i12;
            if (b9) {
                i11 = -1;
            }
            return measuredWidth * i11;
        }
        return 0.0f;
    }

    public final boolean z() {
        FloatingActionButton floatingActionButton;
        View w10 = w();
        if (w10 instanceof FloatingActionButton) {
            floatingActionButton = (FloatingActionButton) w10;
        } else {
            floatingActionButton = null;
        }
        if (floatingActionButton != null && floatingActionButton.j()) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.b
    @NonNull
    public Behavior getBehavior() {
        if (this.f9020q0 == null) {
            this.f9020q0 = new Behavior();
        }
        return this.f9020q0;
    }

    /* loaded from: classes2.dex */
    public static class Behavior extends HideBottomViewOnScrollBehavior<BottomAppBar> {

        /* renamed from: r, reason: collision with root package name */
        @NonNull
        public final Rect f9021r;

        /* renamed from: s, reason: collision with root package name */
        public WeakReference<BottomAppBar> f9022s;

        /* renamed from: t, reason: collision with root package name */
        public int f9023t;
        public final a u;

        /* loaded from: classes2.dex */
        public class a implements View.OnLayoutChangeListener {
            public a() {
            }

            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                Behavior behavior = Behavior.this;
                BottomAppBar bottomAppBar = behavior.f9022s.get();
                if (bottomAppBar != null && ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton))) {
                    int height = view.getHeight();
                    if (view instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                        int measuredWidth = floatingActionButton.getMeasuredWidth();
                        int measuredHeight = floatingActionButton.getMeasuredHeight();
                        Rect rect = behavior.f9021r;
                        rect.set(0, 0, measuredWidth, measuredHeight);
                        floatingActionButton.k(rect);
                        int height2 = rect.height();
                        bottomAppBar.B(height2);
                        bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f12834e.a(new RectF(rect)));
                        height = height2;
                    }
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) view.getLayoutParams();
                    if (behavior.f9023t == 0) {
                        if (bottomAppBar.f9014k0 == 1) {
                            ((ViewGroup.MarginLayoutParams) fVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                        }
                        ((ViewGroup.MarginLayoutParams) fVar).leftMargin = bottomAppBar.getLeftInset();
                        ((ViewGroup.MarginLayoutParams) fVar).rightMargin = bottomAppBar.getRightInset();
                        if (p.b(view)) {
                            ((ViewGroup.MarginLayoutParams) fVar).leftMargin += 0;
                        } else {
                            ((ViewGroup.MarginLayoutParams) fVar).rightMargin += 0;
                        }
                    }
                    int i18 = BottomAppBar.f9009r0;
                    bottomAppBar.A();
                    throw null;
                }
                view.removeOnLayoutChangeListener(this);
            }
        }

        public Behavior() {
            this.u = new a();
            this.f9021r = new Rect();
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            this.f9022s = new WeakReference<>(bottomAppBar);
            int i11 = BottomAppBar.f9009r0;
            View w10 = bottomAppBar.w();
            if (w10 != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (!e0.g.c(w10)) {
                    CoordinatorLayout.f fVar = (CoordinatorLayout.f) w10.getLayoutParams();
                    fVar.f2993d = 17;
                    int i12 = bottomAppBar.f9014k0;
                    if (i12 == 1) {
                        fVar.f2993d = 49;
                    }
                    if (i12 == 0) {
                        fVar.f2993d |= 80;
                    }
                    this.f9023t = ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) w10.getLayoutParams())).bottomMargin;
                    if (w10 instanceof FloatingActionButton) {
                        FloatingActionButton floatingActionButton = (FloatingActionButton) w10;
                        if (floatingActionButton.getShowMotionSpec() == null) {
                            floatingActionButton.setShowMotionSpecResource(R.animator.mtrl_fab_show_motion_spec);
                        }
                        if (floatingActionButton.getHideMotionSpec() == null) {
                            floatingActionButton.setHideMotionSpecResource(R.animator.mtrl_fab_hide_motion_spec);
                        }
                        floatingActionButton.d();
                        floatingActionButton.e(new e(bottomAppBar));
                        floatingActionButton.f();
                    }
                    w10.addOnLayoutChangeListener(this.u);
                    bottomAppBar.A();
                    throw null;
                }
            }
            coordinatorLayout.r(bottomAppBar, i10);
            super.l(coordinatorLayout, bottomAppBar, i10);
            return false;
        }

        @Override // com.google.android.material.behavior.HideBottomViewOnScrollBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, @NonNull View view3, int i10, int i11) {
            BottomAppBar bottomAppBar = (BottomAppBar) view;
            if (bottomAppBar.getHideOnScroll() && super.u(coordinatorLayout, bottomAppBar, view2, view3, i10, i11)) {
                return true;
            }
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.u = new a();
            this.f9021r = new Rect();
        }
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setSubtitle(CharSequence charSequence) {
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setTitle(CharSequence charSequence) {
    }
}
