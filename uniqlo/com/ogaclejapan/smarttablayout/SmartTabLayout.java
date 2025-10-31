package com.ogaclejapan.smarttablayout;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import i9.u1;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import mp.t;
import p9.v0;
import v0.e0;
import v0.p0;

/* loaded from: classes2.dex */
public class SmartTabLayout extends HorizontalScrollView {

    /* renamed from: a, reason: collision with root package name */
    public final com.ogaclejapan.smarttablayout.a f10563a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10564b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10565c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f10566d;

    /* renamed from: e, reason: collision with root package name */
    public ColorStateList f10567e;

    /* renamed from: f, reason: collision with root package name */
    public final float f10568f;

    /* renamed from: i, reason: collision with root package name */
    public final int f10569i;

    /* renamed from: p, reason: collision with root package name */
    public final int f10570p;

    /* renamed from: q, reason: collision with root package name */
    public ViewPager f10571q;

    /* renamed from: r, reason: collision with root package name */
    public ViewPager.i f10572r;

    /* renamed from: s, reason: collision with root package name */
    public g f10573s;

    /* renamed from: t, reason: collision with root package name */
    public final a f10574t;
    public d u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f10575v;

    /* loaded from: classes2.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10 = 0;
            while (true) {
                SmartTabLayout smartTabLayout = SmartTabLayout.this;
                if (i10 < smartTabLayout.f10563a.getChildCount()) {
                    if (view == smartTabLayout.f10563a.getChildAt(i10)) {
                        d dVar = smartTabLayout.u;
                        if (dVar != null) {
                            v0 this$0 = (v0) ((a1.g) dVar).f133b;
                            int i11 = v0.f27352i0;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            u1 u1Var = this$0.f27353h0;
                            if (u1Var != null) {
                                u1Var.C.setExpanded(true);
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        smartTabLayout.f10571q.setCurrentItem(i10);
                        return;
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ViewPager.i {

        /* renamed from: a, reason: collision with root package name */
        public int f10577a;

        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(int i10) {
            boolean z10;
            int i11 = this.f10577a;
            SmartTabLayout smartTabLayout = SmartTabLayout.this;
            if (i11 == 0) {
                com.ogaclejapan.smarttablayout.a aVar = smartTabLayout.f10563a;
                aVar.C = i10;
                aVar.D = 0.0f;
                if (aVar.B != i10) {
                    aVar.B = i10;
                }
                aVar.invalidate();
                smartTabLayout.a(i10, 0.0f);
            }
            int childCount = smartTabLayout.f10563a.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = smartTabLayout.f10563a.getChildAt(i12);
                if (i10 == i12) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                childAt.setSelected(z10);
            }
            ViewPager.i iVar = smartTabLayout.f10572r;
            if (iVar != null) {
                iVar.a(i10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void i(float f10, int i10, int i11) {
            SmartTabLayout smartTabLayout = SmartTabLayout.this;
            int childCount = smartTabLayout.f10563a.getChildCount();
            if (childCount != 0 && i10 >= 0 && i10 < childCount) {
                com.ogaclejapan.smarttablayout.a aVar = smartTabLayout.f10563a;
                aVar.C = i10;
                aVar.D = f10;
                if (f10 == 0.0f && aVar.B != i10) {
                    aVar.B = i10;
                }
                aVar.invalidate();
                smartTabLayout.a(i10, f10);
                ViewPager.i iVar = smartTabLayout.f10572r;
                if (iVar != null) {
                    iVar.i(f10, i10, i11);
                }
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void k(int i10) {
            this.f10577a = i10;
            ViewPager.i iVar = SmartTabLayout.this.f10572r;
            if (iVar != null) {
                iVar.k(i10);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface c {
    }

    /* loaded from: classes2.dex */
    public interface d {
    }

    /* loaded from: classes2.dex */
    public static class e implements g {

        /* renamed from: a, reason: collision with root package name */
        public final LayoutInflater f10579a;

        /* renamed from: b, reason: collision with root package name */
        public final int f10580b;

        /* renamed from: c, reason: collision with root package name */
        public final int f10581c;

        public e(Context context, int i10, int i11) {
            this.f10579a = LayoutInflater.from(context);
            this.f10580b = i10;
            this.f10581c = i11;
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
    }

    /* loaded from: classes2.dex */
    public interface g {
    }

    public SmartTabLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        a aVar;
        setHorizontalScrollBarEnabled(false);
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f10 = displayMetrics.density;
        float applyDimension = TypedValue.applyDimension(2, 12.0f, displayMetrics);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t.C0, 0, 0);
        int resourceId = obtainStyledAttributes.getResourceId(3, -1);
        boolean z10 = obtainStyledAttributes.getBoolean(4, true);
        ColorStateList colorStateList = obtainStyledAttributes.getColorStateList(5);
        float dimension = obtainStyledAttributes.getDimension(8, applyDimension);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, (int) (16.0f * f10));
        int dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(7, (int) (0.0f * f10));
        int resourceId2 = obtainStyledAttributes.getResourceId(1, -1);
        int resourceId3 = obtainStyledAttributes.getResourceId(2, -1);
        boolean z11 = obtainStyledAttributes.getBoolean(9, false);
        boolean z12 = obtainStyledAttributes.getBoolean(0, true);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(26, (int) (f10 * 24.0f));
        obtainStyledAttributes.recycle();
        this.f10564b = layoutDimension;
        this.f10565c = resourceId;
        this.f10566d = z10;
        this.f10567e = colorStateList == null ? ColorStateList.valueOf(-67108864) : colorStateList;
        this.f10568f = dimension;
        this.f10569i = dimensionPixelSize;
        this.f10570p = dimensionPixelSize2;
        if (z12) {
            aVar = new a();
        } else {
            aVar = null;
        }
        this.f10574t = aVar;
        this.f10575v = z11;
        if (resourceId2 != -1) {
            this.f10573s = new e(getContext(), resourceId2, resourceId3);
        }
        com.ogaclejapan.smarttablayout.a aVar2 = new com.ogaclejapan.smarttablayout.a(context, attributeSet);
        this.f10563a = aVar2;
        boolean z13 = aVar2.f10589p;
        if (z11 && z13) {
            throw new UnsupportedOperationException("'distributeEvenly' and 'indicatorAlwaysInCenter' both use does not support");
        }
        setFillViewport(!z13);
        addView(aVar2, -1, -1);
    }

    public final void a(int i10, float f10) {
        int b9;
        int i11;
        int i12;
        int b10;
        int b11;
        int d5;
        int i13;
        com.ogaclejapan.smarttablayout.a aVar = this.f10563a;
        int childCount = aVar.getChildCount();
        if (childCount != 0 && i10 >= 0 && i10 < childCount) {
            boolean f11 = yi.b.f(this);
            View childAt = aVar.getChildAt(i10);
            int e10 = yi.b.e(childAt);
            if (childAt == null) {
                b9 = 0;
            } else {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                b9 = v0.g.b(marginLayoutParams) + v0.g.c(marginLayoutParams);
            }
            int i14 = (int) ((b9 + e10) * f10);
            if (aVar.f10589p) {
                if (0.0f < f10 && f10 < 1.0f) {
                    View childAt2 = aVar.getChildAt(i10 + 1);
                    i14 = Math.round(f10 * (yi.b.c(childAt2) + (yi.b.e(childAt2) / 2) + yi.b.b(childAt) + (yi.b.e(childAt) / 2)));
                }
                View childAt3 = aVar.getChildAt(0);
                if (f11) {
                    int b12 = yi.b.b(childAt3) + yi.b.e(childAt3);
                    int b13 = yi.b.b(childAt) + yi.b.e(childAt);
                    d5 = (yi.b.a(childAt, false) - yi.b.b(childAt)) - i14;
                    i13 = (b12 - b13) / 2;
                } else {
                    int c10 = yi.b.c(childAt3) + yi.b.e(childAt3);
                    int c11 = yi.b.c(childAt) + yi.b.e(childAt);
                    d5 = (yi.b.d(childAt, false) - yi.b.c(childAt)) + i14;
                    i13 = (c10 - c11) / 2;
                }
                scrollTo(d5 - i13, 0);
                return;
            }
            int i15 = this.f10564b;
            if (i15 == -1) {
                if (0.0f < f10 && f10 < 1.0f) {
                    View childAt4 = aVar.getChildAt(i10 + 1);
                    i14 = Math.round(f10 * (yi.b.c(childAt4) + (yi.b.e(childAt4) / 2) + yi.b.b(childAt) + (yi.b.e(childAt) / 2)));
                }
                if (f11) {
                    int e11 = yi.b.e(childAt);
                    if (childAt == null) {
                        b11 = 0;
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                        b11 = v0.g.b(marginLayoutParams2) + v0.g.c(marginLayoutParams2);
                    }
                    int width = (getWidth() / 2) + ((-(b11 + e11)) / 2);
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    i11 = width - e0.e.f(this);
                } else {
                    int e12 = yi.b.e(childAt);
                    if (childAt == null) {
                        b10 = 0;
                    } else {
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
                        b10 = v0.g.b(marginLayoutParams3) + v0.g.c(marginLayoutParams3);
                    }
                    int width2 = ((b10 + e12) / 2) - (getWidth() / 2);
                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                    i11 = width2 + e0.e.f(this);
                }
            } else if (f11) {
                if (i10 <= 0 && f10 <= 0.0f) {
                    i15 = 0;
                }
                i11 = i15;
            } else if (i10 <= 0 && f10 <= 0.0f) {
                i11 = 0;
            } else {
                i11 = -i15;
            }
            int d10 = yi.b.d(childAt, false);
            int c12 = yi.b.c(childAt);
            if (f11) {
                i12 = getPaddingRight() + getPaddingLeft() + (((d10 + c12) - i14) - getWidth()) + i11;
            } else {
                i12 = (d10 - c12) + i14 + i11;
            }
            scrollTo(i12, 0);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        ViewPager viewPager;
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10 && (viewPager = this.f10571q) != null) {
            a(viewPager.getCurrentItem(), 0.0f);
        }
    }

    @Override // android.view.View
    public final void onScrollChanged(int i10, int i11, int i12, int i13) {
        super.onScrollChanged(i10, i11, i12, i13);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        int measuredWidth;
        int measuredWidth2;
        super.onSizeChanged(i10, i11, i12, i13);
        com.ogaclejapan.smarttablayout.a aVar = this.f10563a;
        if (aVar.f10589p && aVar.getChildCount() > 0) {
            View childAt = aVar.getChildAt(0);
            View childAt2 = aVar.getChildAt(aVar.getChildCount() - 1);
            if (childAt == null) {
                measuredWidth = 0;
            } else {
                measuredWidth = childAt.getMeasuredWidth();
            }
            int c10 = ((i10 - measuredWidth) / 2) - yi.b.c(childAt);
            if (childAt2 == null) {
                measuredWidth2 = 0;
            } else {
                measuredWidth2 = childAt2.getMeasuredWidth();
            }
            int b9 = ((i10 - measuredWidth2) / 2) - yi.b.b(childAt2);
            aVar.setMinimumWidth(aVar.getMeasuredWidth());
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.e.k(this, c10, paddingTop, b9, paddingBottom);
            setClipToPadding(false);
        }
    }

    public void setCustomTabColorizer(f fVar) {
        com.ogaclejapan.smarttablayout.a aVar = this.f10563a;
        aVar.F = fVar;
        aVar.invalidate();
    }

    public void setCustomTabView(g gVar) {
        this.f10573s = gVar;
    }

    public void setDefaultTabTextColor(int i10) {
        this.f10567e = ColorStateList.valueOf(i10);
    }

    public void setDistributeEvenly(boolean z10) {
        this.f10575v = z10;
    }

    public void setDividerColors(int... iArr) {
        com.ogaclejapan.smarttablayout.a aVar = this.f10563a;
        aVar.F = null;
        aVar.f10598z.f10600b = iArr;
        aVar.invalidate();
    }

    public void setIndicationInterpolator(yi.a aVar) {
        com.ogaclejapan.smarttablayout.a aVar2 = this.f10563a;
        aVar2.E = aVar;
        aVar2.invalidate();
    }

    public void setOnPageChangeListener(ViewPager.i iVar) {
        this.f10572r = iVar;
    }

    public void setOnTabClickListener(d dVar) {
        this.u = dVar;
    }

    public void setSelectedIndicatorColors(int... iArr) {
        com.ogaclejapan.smarttablayout.a aVar = this.f10563a;
        aVar.F = null;
        aVar.f10598z.f10599a = iArr;
        aVar.invalidate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [android.view.View] */
    public void setViewPager(ViewPager viewPager) {
        TextView textView;
        TextView textView2;
        ViewGroup viewGroup = this.f10563a;
        viewGroup.removeAllViews();
        this.f10571q = viewPager;
        if (viewPager != null && viewPager.getAdapter() != null) {
            viewPager.b(new b());
            c5.a adapter = this.f10571q.getAdapter();
            for (int i10 = 0; i10 < adapter.c(); i10++) {
                g gVar = this.f10573s;
                if (gVar == null) {
                    CharSequence e10 = adapter.e(i10);
                    textView2 = new TextView(getContext());
                    textView2.setGravity(17);
                    textView2.setText(e10);
                    textView2.setTextColor(this.f10567e);
                    textView2.setTextSize(0, this.f10568f);
                    textView2.setTypeface(Typeface.DEFAULT_BOLD);
                    textView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                    int i11 = this.f10565c;
                    if (i11 != -1) {
                        textView2.setBackgroundResource(i11);
                    } else {
                        TypedValue typedValue = new TypedValue();
                        getContext().getTheme().resolveAttribute(R.attr.selectableItemBackground, typedValue, true);
                        textView2.setBackgroundResource(typedValue.resourceId);
                    }
                    textView2.setAllCaps(this.f10566d);
                    int i12 = this.f10569i;
                    textView2.setPadding(i12, 0, i12, 0);
                    int i13 = this.f10570p;
                    if (i13 > 0) {
                        textView2.setMinWidth(i13);
                    }
                } else {
                    e eVar = (e) gVar;
                    TextView textView3 = null;
                    int i14 = eVar.f10580b;
                    if (i14 != -1) {
                        textView = eVar.f10579a.inflate(i14, viewGroup, false);
                    } else {
                        textView = null;
                    }
                    int i15 = eVar.f10581c;
                    if (i15 != -1 && textView != null) {
                        textView3 = (TextView) textView.findViewById(i15);
                    }
                    if (textView3 == null && TextView.class.isInstance(textView)) {
                        textView3 = textView;
                    }
                    if (textView3 != null) {
                        textView3.setText(adapter.e(i10));
                    }
                    textView2 = textView;
                }
                if (textView2 != null) {
                    if (this.f10575v) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                        layoutParams.width = 0;
                        layoutParams.weight = 1.0f;
                    }
                    a aVar = this.f10574t;
                    if (aVar != null) {
                        textView2.setOnClickListener(aVar);
                    }
                    viewGroup.addView(textView2);
                    if (i10 == this.f10571q.getCurrentItem()) {
                        textView2.setSelected(true);
                    }
                } else {
                    throw new IllegalStateException("tabView is null.");
                }
            }
        }
    }

    public void setDefaultTabTextColor(ColorStateList colorStateList) {
        this.f10567e = colorStateList;
    }

    public void setOnScrollChangeListener(c cVar) {
    }
}
