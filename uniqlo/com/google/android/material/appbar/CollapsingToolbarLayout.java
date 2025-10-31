package com.google.android.material.appbar;

import ac.g;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import fc.d;
import fc.e;
import fc.i;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import v0.v0;
import xc.k;
import yc.j;

/* loaded from: classes2.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public ValueAnimator A;
    public long B;
    public final TimeInterpolator C;
    public final TimeInterpolator D;
    public int E;
    public b F;
    public int G;
    public int H;
    public v0 I;
    public int J;
    public boolean K;
    public int L;
    public boolean M;

    /* renamed from: a, reason: collision with root package name */
    public boolean f8948a;

    /* renamed from: b, reason: collision with root package name */
    public final int f8949b;

    /* renamed from: c, reason: collision with root package name */
    public ViewGroup f8950c;

    /* renamed from: d, reason: collision with root package name */
    public View f8951d;

    /* renamed from: e, reason: collision with root package name */
    public View f8952e;

    /* renamed from: f, reason: collision with root package name */
    public int f8953f;

    /* renamed from: i, reason: collision with root package name */
    public int f8954i;

    /* renamed from: p, reason: collision with root package name */
    public int f8955p;

    /* renamed from: q, reason: collision with root package name */
    public int f8956q;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f8957r;

    /* renamed from: s, reason: collision with root package name */
    @NonNull
    public final xc.b f8958s;

    /* renamed from: t, reason: collision with root package name */
    @NonNull
    public final uc.a f8959t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f8960v;

    /* renamed from: w, reason: collision with root package name */
    public Drawable f8961w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f8962x;

    /* renamed from: y, reason: collision with root package name */
    public int f8963y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f8964z;

    /* loaded from: classes2.dex */
    public class b implements AppBarLayout.a {
        public b() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.a
        public final void a(int i10) {
            int i11;
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.G = i10;
            v0 v0Var = collapsingToolbarLayout.I;
            if (v0Var != null) {
                i11 = v0Var.e();
            } else {
                i11 = 0;
            }
            int childCount = collapsingToolbarLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = collapsingToolbarLayout.getChildAt(i12);
                a aVar = (a) childAt.getLayoutParams();
                i b9 = CollapsingToolbarLayout.b(childAt);
                int i13 = aVar.f8965a;
                if (i13 != 1) {
                    if (i13 == 2) {
                        b9.b(Math.round((-i10) * aVar.f8966b));
                    }
                } else {
                    b9.b(fe.b.j(-i10, 0, ((collapsingToolbarLayout.getHeight() - CollapsingToolbarLayout.b(childAt).f13754b) - childAt.getHeight()) - ((FrameLayout.LayoutParams) ((a) childAt.getLayoutParams())).bottomMargin));
                }
            }
            collapsingToolbarLayout.d();
            if (collapsingToolbarLayout.f8962x != null && i11 > 0) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.k(collapsingToolbarLayout);
            }
            int height = collapsingToolbarLayout.getHeight();
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            int d5 = (height - e0.d.d(collapsingToolbarLayout)) - i11;
            float scrimVisibleHeightTrigger = height - collapsingToolbarLayout.getScrimVisibleHeightTrigger();
            float f10 = d5;
            float min = Math.min(1.0f, scrimVisibleHeightTrigger / f10);
            xc.b bVar = collapsingToolbarLayout.f8958s;
            bVar.f35253d = min;
            bVar.f35255e = androidx.activity.b.a(1.0f, min, 0.5f, min);
            bVar.f35256f = collapsingToolbarLayout.G + d5;
            bVar.p(Math.abs(i10) / f10);
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
    }

    public CollapsingToolbarLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, R.attr.collapsingToolbarLayoutStyle, 2132018216), attributeSet, R.attr.collapsingToolbarLayoutStyle);
        int i10;
        ColorStateList a10;
        ColorStateList a11;
        TextUtils.TruncateAt truncateAt;
        this.f8948a = true;
        this.f8957r = new Rect();
        this.E = -1;
        this.J = 0;
        this.L = 0;
        Context context2 = getContext();
        xc.b bVar = new xc.b(this);
        this.f8958s = bVar;
        bVar.W = ec.a.f12771e;
        bVar.i(false);
        bVar.J = false;
        this.f8959t = new uc.a(context2);
        TypedArray d5 = k.d(context2, attributeSet, g.f462t, R.attr.collapsingToolbarLayoutStyle, 2132018216, new int[0]);
        int i11 = d5.getInt(4, 8388691);
        if (bVar.f35262j != i11) {
            bVar.f35262j = i11;
            bVar.i(false);
        }
        bVar.l(d5.getInt(0, 8388627));
        int dimensionPixelSize = d5.getDimensionPixelSize(5, 0);
        this.f8956q = dimensionPixelSize;
        this.f8955p = dimensionPixelSize;
        this.f8954i = dimensionPixelSize;
        this.f8953f = dimensionPixelSize;
        if (d5.hasValue(8)) {
            this.f8953f = d5.getDimensionPixelSize(8, 0);
        }
        if (d5.hasValue(7)) {
            this.f8955p = d5.getDimensionPixelSize(7, 0);
        }
        if (d5.hasValue(9)) {
            this.f8954i = d5.getDimensionPixelSize(9, 0);
        }
        if (d5.hasValue(6)) {
            this.f8956q = d5.getDimensionPixelSize(6, 0);
        }
        this.u = d5.getBoolean(20, true);
        setTitle(d5.getText(18));
        bVar.n(2132017842);
        bVar.k(2132017815);
        if (d5.hasValue(10)) {
            bVar.n(d5.getResourceId(10, 0));
        }
        if (d5.hasValue(1)) {
            bVar.k(d5.getResourceId(1, 0));
        }
        if (d5.hasValue(22)) {
            int i12 = d5.getInt(22, -1);
            if (i12 != 0) {
                if (i12 != 1) {
                    if (i12 != 3) {
                        truncateAt = TextUtils.TruncateAt.END;
                    } else {
                        truncateAt = TextUtils.TruncateAt.MARQUEE;
                    }
                } else {
                    truncateAt = TextUtils.TruncateAt.MIDDLE;
                }
            } else {
                truncateAt = TextUtils.TruncateAt.START;
            }
            setTitleEllipsize(truncateAt);
        }
        if (d5.hasValue(11) && bVar.f35270n != (a11 = bd.c.a(context2, d5, 11))) {
            bVar.f35270n = a11;
            bVar.i(false);
        }
        if (d5.hasValue(2) && bVar.f35272o != (a10 = bd.c.a(context2, d5, 2))) {
            bVar.f35272o = a10;
            bVar.i(false);
        }
        this.E = d5.getDimensionPixelSize(16, -1);
        if (d5.hasValue(14) && (i10 = d5.getInt(14, 1)) != bVar.f35271n0) {
            bVar.f35271n0 = i10;
            Bitmap bitmap = bVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.K = null;
            }
            bVar.i(false);
        }
        if (d5.hasValue(21)) {
            bVar.V = AnimationUtils.loadInterpolator(context2, d5.getResourceId(21, 0));
            bVar.i(false);
        }
        this.B = d5.getInt(15, 600);
        this.C = j.d(context2, R.attr.motionEasingStandardInterpolator, ec.a.f12769c);
        this.D = j.d(context2, R.attr.motionEasingStandardInterpolator, ec.a.f12770d);
        setContentScrim(d5.getDrawable(3));
        setStatusBarScrim(d5.getDrawable(17));
        setTitleCollapseMode(d5.getInt(19, 0));
        this.f8949b = d5.getResourceId(23, -1);
        this.K = d5.getBoolean(13, false);
        this.M = d5.getBoolean(12, false);
        d5.recycle();
        setWillNotDraw(false);
        d dVar = new d(this);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.i.u(this, dVar);
    }

    @NonNull
    public static i b(@NonNull View view) {
        i iVar = (i) view.getTag(R.id.view_offset_helper);
        if (iVar == null) {
            i iVar2 = new i(view);
            view.setTag(R.id.view_offset_helper, iVar2);
            return iVar2;
        }
        return iVar;
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        Context context = getContext();
        TypedValue a10 = bd.b.a(context, R.attr.colorSurfaceContainer);
        ColorStateList colorStateList = null;
        if (a10 != null) {
            int i10 = a10.resourceId;
            if (i10 != 0) {
                colorStateList = j0.a.getColorStateList(context, i10);
            } else {
                int i11 = a10.data;
                if (i11 != 0) {
                    colorStateList = ColorStateList.valueOf(i11);
                }
            }
        }
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        float dimension = getResources().getDimension(R.dimen.design_appbar_elevation);
        uc.a aVar = this.f8959t;
        return aVar.a(aVar.f32491d, dimension);
    }

    public final void a() {
        boolean z10;
        if (!this.f8948a) {
            return;
        }
        ViewGroup viewGroup = null;
        this.f8950c = null;
        this.f8951d = null;
        int i10 = this.f8949b;
        if (i10 != -1) {
            ViewGroup viewGroup2 = (ViewGroup) findViewById(i10);
            this.f8950c = viewGroup2;
            if (viewGroup2 != null) {
                ViewParent parent = viewGroup2.getParent();
                View view = viewGroup2;
                while (parent != this && parent != null) {
                    if (parent instanceof View) {
                        view = (View) parent;
                    }
                    parent = parent.getParent();
                    view = view;
                }
                this.f8951d = view;
            }
        }
        if (this.f8950c == null) {
            int childCount = getChildCount();
            int i11 = 0;
            while (true) {
                if (i11 >= childCount) {
                    break;
                }
                View childAt = getChildAt(i11);
                if (!(childAt instanceof Toolbar) && !(childAt instanceof android.widget.Toolbar)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (z10) {
                    viewGroup = (ViewGroup) childAt;
                    break;
                }
                i11++;
            }
            this.f8950c = viewGroup;
        }
        c();
        this.f8948a = false;
    }

    public final void c() {
        View view;
        if (!this.u && (view = this.f8952e) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.f8952e);
            }
        }
        if (this.u && this.f8950c != null) {
            if (this.f8952e == null) {
                this.f8952e = new View(getContext());
            }
            if (this.f8952e.getParent() == null) {
                this.f8950c.addView(this.f8952e, -1, -1);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof a;
    }

    public final void d() {
        boolean z10;
        if (this.f8961w != null || this.f8962x != null) {
            if (getHeight() + this.G < getScrimVisibleHeightTrigger()) {
                z10 = true;
            } else {
                z10 = false;
            }
            setScrimsShown(z10);
        }
    }

    @Override // android.view.View
    public final void draw(@NonNull Canvas canvas) {
        int i10;
        Drawable drawable;
        super.draw(canvas);
        a();
        if (this.f8950c == null && (drawable = this.f8961w) != null && this.f8963y > 0) {
            drawable.mutate().setAlpha(this.f8963y);
            this.f8961w.draw(canvas);
        }
        if (this.u && this.f8960v) {
            ViewGroup viewGroup = this.f8950c;
            xc.b bVar = this.f8958s;
            if (viewGroup != null && this.f8961w != null && this.f8963y > 0) {
                boolean z10 = true;
                if (this.H != 1) {
                    z10 = false;
                }
                if (z10 && bVar.f35249b < bVar.f35255e) {
                    int save = canvas.save();
                    canvas.clipRect(this.f8961w.getBounds(), Region.Op.DIFFERENCE);
                    bVar.d(canvas);
                    canvas.restoreToCount(save);
                }
            }
            bVar.d(canvas);
        }
        if (this.f8962x != null && this.f8963y > 0) {
            v0 v0Var = this.I;
            if (v0Var != null) {
                i10 = v0Var.e();
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                this.f8962x.setBounds(0, -this.G, getWidth(), i10 - this.G);
                this.f8962x.mutate().setAlpha(this.f8963y);
                this.f8962x.draw(canvas);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0018, code lost:
    
        r3 = true;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        boolean z11;
        Drawable drawable = this.f8961w;
        if (drawable != null && this.f8963y > 0) {
            if ((r3 = this.f8951d) != null) {
            }
            boolean z12 = false;
            if (z12) {
                int width = getWidth();
                int height = getHeight();
                if (this.H == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && view != null && this.u) {
                    height = view.getBottom();
                }
                drawable.setBounds(0, 0, width, height);
                this.f8961w.mutate().setAlpha(this.f8963y);
                this.f8961w.draw(canvas);
                z10 = true;
                if (super.drawChild(canvas, view, j10) && !z10) {
                    return false;
                }
            }
        }
        z10 = false;
        return super.drawChild(canvas, view, j10) ? true : true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f8962x;
        boolean z10 = false;
        if (drawable != null && drawable.isStateful()) {
            z10 = false | drawable.setState(drawableState);
        }
        Drawable drawable2 = this.f8961w;
        if (drawable2 != null && drawable2.isStateful()) {
            z10 |= drawable2.setState(drawableState);
        }
        xc.b bVar = this.f8958s;
        if (bVar != null) {
            z10 |= bVar.r(drawableState);
        }
        if (z10) {
            invalidate();
        }
    }

    public final void e(boolean z10, int i10, int i11, int i12, int i13) {
        View view;
        boolean z11;
        boolean z12;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z13;
        int i19;
        int i20;
        if (this.u && (view = this.f8952e) != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            boolean z14 = false;
            if (e0.g.b(view) && this.f8952e.getVisibility() == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f8960v = z11;
            if (z11 || z10) {
                if (e0.e.d(this) == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                View view2 = this.f8951d;
                if (view2 == null) {
                    view2 = this.f8950c;
                }
                int height = ((getHeight() - b(view2).f13754b) - view2.getHeight()) - ((FrameLayout.LayoutParams) ((a) view2.getLayoutParams())).bottomMargin;
                View view3 = this.f8952e;
                Rect rect = this.f8957r;
                xc.c.a(this, view3, rect);
                ViewGroup viewGroup = this.f8950c;
                if (viewGroup instanceof Toolbar) {
                    Toolbar toolbar = (Toolbar) viewGroup;
                    i15 = toolbar.getTitleMarginStart();
                    i16 = toolbar.getTitleMarginEnd();
                    i17 = toolbar.getTitleMarginTop();
                    i14 = toolbar.getTitleMarginBottom();
                } else if (viewGroup instanceof android.widget.Toolbar) {
                    android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
                    i15 = toolbar2.getTitleMarginStart();
                    i16 = toolbar2.getTitleMarginEnd();
                    i17 = toolbar2.getTitleMarginTop();
                    i14 = toolbar2.getTitleMarginBottom();
                } else {
                    i14 = 0;
                    i15 = 0;
                    i16 = 0;
                    i17 = 0;
                }
                int i21 = rect.left;
                if (z12) {
                    i18 = i16;
                } else {
                    i18 = i15;
                }
                int i22 = i21 + i18;
                int i23 = rect.top + height + i17;
                int i24 = rect.right;
                if (!z12) {
                    i15 = i16;
                }
                int i25 = i24 - i15;
                int i26 = (rect.bottom + height) - i14;
                xc.b bVar = this.f8958s;
                Rect rect2 = bVar.h;
                if (rect2.left == i22 && rect2.top == i23 && rect2.right == i25 && rect2.bottom == i26) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13) {
                    rect2.set(i22, i23, i25, i26);
                    bVar.S = true;
                }
                if (z12) {
                    i19 = this.f8955p;
                } else {
                    i19 = this.f8953f;
                }
                int i27 = rect.top + this.f8954i;
                int i28 = i12 - i10;
                if (z12) {
                    i20 = this.f8953f;
                } else {
                    i20 = this.f8955p;
                }
                int i29 = i28 - i20;
                int i30 = (i13 - i11) - this.f8956q;
                Rect rect3 = bVar.f35258g;
                if (rect3.left == i19 && rect3.top == i27 && rect3.right == i29 && rect3.bottom == i30) {
                    z14 = true;
                }
                if (!z14) {
                    rect3.set(i19, i27, i29, i30);
                    bVar.S = true;
                }
                bVar.i(z10);
            }
        }
    }

    public final void f() {
        CharSequence charSequence;
        if (this.f8950c != null && this.u && TextUtils.isEmpty(this.f8958s.G)) {
            ViewGroup viewGroup = this.f8950c;
            if (viewGroup instanceof Toolbar) {
                charSequence = ((Toolbar) viewGroup).getTitle();
            } else if (viewGroup instanceof android.widget.Toolbar) {
                charSequence = ((android.widget.Toolbar) viewGroup).getTitle();
            } else {
                charSequence = null;
            }
            setTitle(charSequence);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    public int getCollapsedTitleGravity() {
        return this.f8958s.f35264k;
    }

    public float getCollapsedTitleTextSize() {
        return this.f8958s.f35268m;
    }

    @NonNull
    public Typeface getCollapsedTitleTypeface() {
        Typeface typeface = this.f8958s.f35282w;
        if (typeface == null) {
            return Typeface.DEFAULT;
        }
        return typeface;
    }

    public Drawable getContentScrim() {
        return this.f8961w;
    }

    public int getExpandedTitleGravity() {
        return this.f8958s.f35262j;
    }

    public int getExpandedTitleMarginBottom() {
        return this.f8956q;
    }

    public int getExpandedTitleMarginEnd() {
        return this.f8955p;
    }

    public int getExpandedTitleMarginStart() {
        return this.f8953f;
    }

    public int getExpandedTitleMarginTop() {
        return this.f8954i;
    }

    public float getExpandedTitleTextSize() {
        return this.f8958s.f35266l;
    }

    @NonNull
    public Typeface getExpandedTitleTypeface() {
        Typeface typeface = this.f8958s.f35285z;
        if (typeface == null) {
            return Typeface.DEFAULT;
        }
        return typeface;
    }

    public int getHyphenationFrequency() {
        return this.f8958s.f35277q0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.f8958s.f35261i0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    public float getLineSpacingAdd() {
        return this.f8958s.f35261i0.getSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.f8958s.f35261i0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.f8958s.f35271n0;
    }

    public int getScrimAlpha() {
        return this.f8963y;
    }

    public long getScrimAnimationDuration() {
        return this.B;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10;
        int i11 = this.E;
        if (i11 >= 0) {
            return i11 + this.J + this.L;
        }
        v0 v0Var = this.I;
        if (v0Var != null) {
            i10 = v0Var.e();
        } else {
            i10 = 0;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.d.d(this);
        if (d5 > 0) {
            return Math.min((d5 * 2) + i10, getHeight());
        }
        return getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.f8962x;
    }

    public CharSequence getTitle() {
        if (this.u) {
            return this.f8958s.G;
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.H;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.f8958s.V;
    }

    @NonNull
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.f8958s.F;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            boolean z10 = true;
            if (this.H != 1) {
                z10 = false;
            }
            if (z10) {
                appBarLayout.setLiftOnScroll(false);
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            setFitsSystemWindows(e0.d.b(appBarLayout));
            if (this.F == null) {
                this.F = new b();
            }
            b bVar = this.F;
            if (appBarLayout.f8922p == null) {
                appBarLayout.f8922p = new ArrayList();
            }
            if (bVar != null && !appBarLayout.f8922p.contains(bVar)) {
                appBarLayout.f8922p.add(bVar);
            }
            e0.h.c(this);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f8958s.h(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ArrayList arrayList;
        ViewParent parent = getParent();
        b bVar = this.F;
        if (bVar != null && (parent instanceof AppBarLayout) && (arrayList = ((AppBarLayout) parent).f8922p) != null) {
            arrayList.remove(bVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        v0 v0Var = this.I;
        if (v0Var != null) {
            int e10 = v0Var.e();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (!e0.d.b(childAt) && childAt.getTop() < e10) {
                    childAt.offsetTopAndBottom(e10);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            i b9 = b(getChildAt(i15));
            View view = b9.f13753a;
            b9.f13754b = view.getTop();
            b9.f13755c = view.getLeft();
        }
        e(false, i10, i11, i12, i13);
        f();
        d();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            b(getChildAt(i16)).a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        int measuredHeight;
        int measuredHeight2;
        a();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        v0 v0Var = this.I;
        if (v0Var != null) {
            i12 = v0Var.e();
        } else {
            i12 = 0;
        }
        if ((mode == 0 || this.K) && i12 > 0) {
            this.J = i12;
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + i12, 1073741824));
        }
        if (this.M) {
            xc.b bVar = this.f8958s;
            if (bVar.f35271n0 > 1) {
                f();
                e(true, 0, 0, getMeasuredWidth(), getMeasuredHeight());
                int i13 = bVar.f35274p;
                if (i13 > 1) {
                    TextPaint textPaint = bVar.U;
                    textPaint.setTextSize(bVar.f35266l);
                    textPaint.setTypeface(bVar.f35285z);
                    textPaint.setLetterSpacing(bVar.g0);
                    int i14 = i13 - 1;
                    this.L = i14 * Math.round(textPaint.descent() + (-textPaint.ascent()));
                    super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.L, 1073741824));
                }
            }
        }
        ViewGroup viewGroup = this.f8950c;
        if (viewGroup != null) {
            View view = this.f8951d;
            if (view != null && view != this) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    measuredHeight2 = view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                } else {
                    measuredHeight2 = view.getMeasuredHeight();
                }
                setMinimumHeight(measuredHeight2);
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                measuredHeight = viewGroup.getMeasuredHeight() + marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            } else {
                measuredHeight = viewGroup.getMeasuredHeight();
            }
            setMinimumHeight(measuredHeight);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.f8961w;
        if (drawable != null) {
            ViewGroup viewGroup = this.f8950c;
            boolean z10 = true;
            if (this.H != 1) {
                z10 = false;
            }
            if (z10 && viewGroup != null && this.u) {
                i11 = viewGroup.getBottom();
            }
            drawable.setBounds(0, 0, i10, i11);
        }
    }

    public void setCollapsedTitleGravity(int i10) {
        this.f8958s.l(i10);
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        this.f8958s.k(i10);
    }

    public void setCollapsedTitleTextColor(@NonNull ColorStateList colorStateList) {
        xc.b bVar = this.f8958s;
        if (bVar.f35272o != colorStateList) {
            bVar.f35272o = colorStateList;
            bVar.i(false);
        }
    }

    public void setCollapsedTitleTextSize(float f10) {
        xc.b bVar = this.f8958s;
        if (bVar.f35268m != f10) {
            bVar.f35268m = f10;
            bVar.i(false);
        }
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        xc.b bVar = this.f8958s;
        if (bVar.m(typeface)) {
            bVar.i(false);
        }
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.f8961w;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f8961w = drawable3;
            if (drawable3 != null) {
                int width = getWidth();
                int height = getHeight();
                ViewGroup viewGroup = this.f8950c;
                boolean z10 = true;
                if (this.H != 1) {
                    z10 = false;
                }
                if (z10 && viewGroup != null && this.u) {
                    height = viewGroup.getBottom();
                }
                drawable3.setBounds(0, 0, width, height);
                this.f8961w.setCallback(this);
                this.f8961w.setAlpha(this.f8963y);
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }
    }

    public void setContentScrimColor(int i10) {
        setContentScrim(new ColorDrawable(i10));
    }

    public void setContentScrimResource(int i10) {
        setContentScrim(j0.a.getDrawable(getContext(), i10));
    }

    public void setExpandedTitleColor(int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleGravity(int i10) {
        xc.b bVar = this.f8958s;
        if (bVar.f35262j != i10) {
            bVar.f35262j = i10;
            bVar.i(false);
        }
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.f8956q = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.f8955p = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.f8953f = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.f8954i = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        this.f8958s.n(i10);
    }

    public void setExpandedTitleTextColor(@NonNull ColorStateList colorStateList) {
        xc.b bVar = this.f8958s;
        if (bVar.f35270n != colorStateList) {
            bVar.f35270n = colorStateList;
            bVar.i(false);
        }
    }

    public void setExpandedTitleTextSize(float f10) {
        xc.b bVar = this.f8958s;
        if (bVar.f35266l != f10) {
            bVar.f35266l = f10;
            bVar.i(false);
        }
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        xc.b bVar = this.f8958s;
        if (bVar.o(typeface)) {
            bVar.i(false);
        }
    }

    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.M = z10;
    }

    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.K = z10;
    }

    public void setHyphenationFrequency(int i10) {
        this.f8958s.f35277q0 = i10;
    }

    public void setLineSpacingAdd(float f10) {
        this.f8958s.f35273o0 = f10;
    }

    public void setLineSpacingMultiplier(float f10) {
        this.f8958s.f35275p0 = f10;
    }

    public void setMaxLines(int i10) {
        xc.b bVar = this.f8958s;
        if (i10 != bVar.f35271n0) {
            bVar.f35271n0 = i10;
            Bitmap bitmap = bVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.K = null;
            }
            bVar.i(false);
        }
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.f8958s.J = z10;
    }

    public void setScrimAlpha(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.f8963y) {
            if (this.f8961w != null && (viewGroup = this.f8950c) != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.k(viewGroup);
            }
            this.f8963y = i10;
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            e0.d.k(this);
        }
    }

    public void setScrimAnimationDuration(long j10) {
        this.B = j10;
    }

    public void setScrimVisibleHeightTrigger(int i10) {
        if (this.E != i10) {
            this.E = i10;
            d();
        }
    }

    public void setScrimsShown(boolean z10) {
        boolean z11;
        TimeInterpolator timeInterpolator;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int i10 = 0;
        if (e0.g.c(this) && !isInEditMode()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.f8964z != z10) {
            int i11 = 255;
            if (z11) {
                if (!z10) {
                    i11 = 0;
                }
                a();
                ValueAnimator valueAnimator = this.A;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.A = valueAnimator2;
                    if (i11 > this.f8963y) {
                        timeInterpolator = this.C;
                    } else {
                        timeInterpolator = this.D;
                    }
                    valueAnimator2.setInterpolator(timeInterpolator);
                    this.A.addUpdateListener(new e(this));
                } else if (valueAnimator.isRunning()) {
                    this.A.cancel();
                }
                this.A.setDuration(this.B);
                this.A.setIntValues(this.f8963y, i11);
                this.A.start();
            } else {
                if (z10) {
                    i10 = 255;
                }
                setScrimAlpha(i10);
            }
            this.f8964z = z10;
        }
    }

    public void setStaticLayoutBuilderConfigurer(c cVar) {
        xc.b bVar = this.f8958s;
        if (cVar != null) {
            bVar.i(true);
        } else {
            bVar.getClass();
        }
    }

    public void setStatusBarScrim(Drawable drawable) {
        boolean z10;
        Drawable drawable2 = this.f8962x;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f8962x = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f8962x.setState(getDrawableState());
                }
                Drawable drawable4 = this.f8962x;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                a.c.b(drawable4, e0.e.d(this));
                Drawable drawable5 = this.f8962x;
                if (getVisibility() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                drawable5.setVisible(z10, false);
                this.f8962x.setCallback(this);
                this.f8962x.setAlpha(this.f8963y);
            }
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            e0.d.k(this);
        }
    }

    public void setStatusBarScrimColor(int i10) {
        setStatusBarScrim(new ColorDrawable(i10));
    }

    public void setStatusBarScrimResource(int i10) {
        setStatusBarScrim(j0.a.getDrawable(getContext(), i10));
    }

    public void setTitle(CharSequence charSequence) {
        xc.b bVar = this.f8958s;
        if (charSequence == null || !TextUtils.equals(bVar.G, charSequence)) {
            bVar.G = charSequence;
            bVar.H = null;
            Bitmap bitmap = bVar.K;
            if (bitmap != null) {
                bitmap.recycle();
                bVar.K = null;
            }
            bVar.i(false);
        }
        setContentDescription(getTitle());
    }

    public void setTitleCollapseMode(int i10) {
        boolean z10;
        this.H = i10;
        boolean z11 = true;
        if (i10 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f8958s.f35251c = z10;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            if (this.H != 1) {
                z11 = false;
            }
            if (z11) {
                appBarLayout.setLiftOnScroll(false);
            }
        }
        if (z10 && this.f8961w == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(@NonNull TextUtils.TruncateAt truncateAt) {
        xc.b bVar = this.f8958s;
        bVar.F = truncateAt;
        bVar.i(false);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.u) {
            this.u = z10;
            setContentDescription(getTitle());
            c();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        xc.b bVar = this.f8958s;
        bVar.V = timeInterpolator;
        bVar.i(false);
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
        Drawable drawable = this.f8962x;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f8962x.setVisible(z10, false);
        }
        Drawable drawable2 = this.f8961w;
        if (drawable2 != null && drawable2.isVisible() != z10) {
            this.f8961w.setVisible(z10, false);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(@NonNull Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f8961w && drawable != this.f8962x) {
            return false;
        }
        return true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new a();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new a(getContext(), attributeSet);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new a(layoutParams);
    }

    public void setCollapsedTitleTextColor(int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    /* loaded from: classes2.dex */
    public static class a extends FrameLayout.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public final int f8965a;

        /* renamed from: b, reason: collision with root package name */
        public float f8966b;

        public a(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8965a = 0;
            this.f8966b = 0.5f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g.u);
            this.f8965a = obtainStyledAttributes.getInt(0, 0);
            this.f8966b = obtainStyledAttributes.getFloat(1, 0.5f);
            obtainStyledAttributes.recycle();
        }

        public a() {
            super(-1, -1);
            this.f8965a = 0;
            this.f8966b = 0.5f;
        }

        public a(@NonNull ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8965a = 0;
            this.f8966b = 0.5f;
        }
    }
}
