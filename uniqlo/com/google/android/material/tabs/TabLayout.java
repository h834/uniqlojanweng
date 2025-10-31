package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.c1;
import androidx.viewpager.widget.ViewPager;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import mp.t;
import n0.a;
import v0.e0;
import v0.p0;
import v0.y;
import w0.f;
import xc.k;
import xc.p;
import z0.j;

@ViewPager.d
/* loaded from: classes2.dex */
public class TabLayout extends HorizontalScrollView {

    /* renamed from: h0, reason: collision with root package name */
    public static final u0.f f9490h0 = new u0.f(16);
    public final float A;
    public final int B;
    public int C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public int H;
    public final int I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;
    public boolean P;
    public com.google.android.material.tabs.a Q;
    public final TimeInterpolator R;
    public c S;
    public final ArrayList<c> T;
    public j U;
    public ValueAnimator V;
    public ViewPager W;

    /* renamed from: a, reason: collision with root package name */
    public int f9491a;

    /* renamed from: a0, reason: collision with root package name */
    public c5.a f9492a0;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<g> f9493b;

    /* renamed from: b0, reason: collision with root package name */
    public e f9494b0;

    /* renamed from: c, reason: collision with root package name */
    public g f9495c;

    /* renamed from: c0, reason: collision with root package name */
    public h f9496c0;

    /* renamed from: d, reason: collision with root package name */
    @NonNull
    public final f f9497d;

    /* renamed from: d0, reason: collision with root package name */
    public b f9498d0;

    /* renamed from: e, reason: collision with root package name */
    public final int f9499e;
    public boolean e0;

    /* renamed from: f, reason: collision with root package name */
    public final int f9500f;

    /* renamed from: f0, reason: collision with root package name */
    public int f9501f0;
    public final u0.e g0;

    /* renamed from: i, reason: collision with root package name */
    public final int f9502i;

    /* renamed from: p, reason: collision with root package name */
    public final int f9503p;

    /* renamed from: q, reason: collision with root package name */
    public final int f9504q;

    /* renamed from: r, reason: collision with root package name */
    public final int f9505r;

    /* renamed from: s, reason: collision with root package name */
    public final int f9506s;

    /* renamed from: t, reason: collision with root package name */
    public ColorStateList f9507t;
    public ColorStateList u;

    /* renamed from: v, reason: collision with root package name */
    public ColorStateList f9508v;

    /* renamed from: w, reason: collision with root package name */
    @NonNull
    public Drawable f9509w;

    /* renamed from: x, reason: collision with root package name */
    public int f9510x;

    /* renamed from: y, reason: collision with root package name */
    public final PorterDuff.Mode f9511y;

    /* renamed from: z, reason: collision with root package name */
    public final float f9512z;

    /* loaded from: classes2.dex */
    public class a implements ValueAnimator.AnimatorUpdateListener {
        public a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public final void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* loaded from: classes2.dex */
    public class b implements ViewPager.h {

        /* renamed from: a, reason: collision with root package name */
        public boolean f9514a;

        public b() {
        }

        @Override // androidx.viewpager.widget.ViewPager.h
        public final void a(@NonNull ViewPager viewPager, c5.a aVar) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.W == viewPager) {
                tabLayout.l(aVar, this.f9514a);
            }
        }
    }

    @Deprecated
    /* loaded from: classes2.dex */
    public interface c<T extends g> {
        void a(T t7);

        void b(T t7);

        void c(T t7);
    }

    /* loaded from: classes2.dex */
    public interface d extends c<g> {
    }

    /* loaded from: classes2.dex */
    public class e extends DataSetObserver {
        public e() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            TabLayout.this.i();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            TabLayout.this.i();
        }
    }

    /* loaded from: classes2.dex */
    public class f extends LinearLayout {

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f9517c = 0;

        /* renamed from: a, reason: collision with root package name */
        public ValueAnimator f9518a;

        public f(Context context) {
            super(context);
            setWillNotDraw(false);
        }

        public final void a(int i10) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f9501f0 != 0 && (tabLayout.getTabSelectedIndicator().getBounds().left != -1 || tabLayout.getTabSelectedIndicator().getBounds().right != -1)) {
                return;
            }
            View childAt = getChildAt(i10);
            com.google.android.material.tabs.a aVar = tabLayout.Q;
            Drawable drawable = tabLayout.f9509w;
            aVar.getClass();
            RectF a10 = com.google.android.material.tabs.a.a(tabLayout, childAt);
            drawable.setBounds((int) a10.left, drawable.getBounds().top, (int) a10.right, drawable.getBounds().bottom);
            tabLayout.f9491a = i10;
        }

        public final void b(int i10) {
            TabLayout tabLayout = TabLayout.this;
            Rect bounds = tabLayout.f9509w.getBounds();
            tabLayout.f9509w.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        public final void c(View view, View view2, float f10) {
            boolean z10;
            if (view != null && view.getWidth() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                TabLayout tabLayout = TabLayout.this;
                tabLayout.Q.b(tabLayout, view, view2, f10, tabLayout.f9509w);
            } else {
                TabLayout tabLayout2 = TabLayout.this;
                Drawable drawable = tabLayout2.f9509w;
                drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout2.f9509w.getBounds().bottom);
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }

        public final void d(int i10, int i11, boolean z10) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.f9491a == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                a(tabLayout.getSelectedTabPosition());
                return;
            }
            tabLayout.f9491a = i10;
            com.google.android.material.tabs.b bVar = new com.google.android.material.tabs.b(this, childAt, childAt2);
            if (z10) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.f9518a = valueAnimator;
                valueAnimator.setInterpolator(tabLayout.R);
                valueAnimator.setDuration(i11);
                valueAnimator.setFloatValues(0.0f, 1.0f);
                valueAnimator.addUpdateListener(bVar);
                valueAnimator.start();
                return;
            }
            this.f9518a.removeAllUpdateListeners();
            this.f9518a.addUpdateListener(bVar);
        }

        @Override // android.view.View
        public final void draw(@NonNull Canvas canvas) {
            int height;
            TabLayout tabLayout = TabLayout.this;
            int height2 = tabLayout.f9509w.getBounds().height();
            if (height2 < 0) {
                height2 = tabLayout.f9509w.getIntrinsicHeight();
            }
            int i10 = tabLayout.J;
            if (i10 != 0) {
                if (i10 != 1) {
                    height = 0;
                    if (i10 != 2) {
                        if (i10 != 3) {
                            height2 = 0;
                        } else {
                            height2 = getHeight();
                        }
                    }
                } else {
                    height = (getHeight() - height2) / 2;
                    height2 = (getHeight() + height2) / 2;
                }
            } else {
                height = getHeight() - height2;
                height2 = getHeight();
            }
            if (tabLayout.f9509w.getBounds().width() > 0) {
                Rect bounds = tabLayout.f9509w.getBounds();
                tabLayout.f9509w.setBounds(bounds.left, height, bounds.right, height2);
                tabLayout.f9509w.draw(canvas);
            }
            super.draw(canvas);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.f9518a;
            TabLayout tabLayout = TabLayout.this;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                d(tabLayout.getSelectedTabPosition(), -1, false);
                return;
            }
            if (tabLayout.f9491a == -1) {
                tabLayout.f9491a = tabLayout.getSelectedTabPosition();
            }
            a(tabLayout.f9491a);
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.H == 1 || tabLayout.K == 2) {
                int childCount = getChildCount();
                int i12 = 0;
                for (int i13 = 0; i13 < childCount; i13++) {
                    View childAt = getChildAt(i13);
                    if (childAt.getVisibility() == 0) {
                        i12 = Math.max(i12, childAt.getMeasuredWidth());
                    }
                }
                if (i12 <= 0) {
                    return;
                }
                if (i12 * childCount <= getMeasuredWidth() - (((int) p.a(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i14 = 0; i14 < childCount; i14++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i14).getLayoutParams();
                        if (layoutParams.width != i12 || layoutParams.weight != 0.0f) {
                            layoutParams.width = i12;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    tabLayout.H = 0;
                    tabLayout.o(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public final void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }
    }

    /* loaded from: classes2.dex */
    public static class g {

        /* renamed from: a, reason: collision with root package name */
        public Object f9520a;

        /* renamed from: b, reason: collision with root package name */
        public Drawable f9521b;

        /* renamed from: c, reason: collision with root package name */
        public CharSequence f9522c;

        /* renamed from: d, reason: collision with root package name */
        public CharSequence f9523d;

        /* renamed from: f, reason: collision with root package name */
        public View f9525f;
        public TabLayout h;

        /* renamed from: i, reason: collision with root package name */
        @NonNull
        public i f9527i;

        /* renamed from: e, reason: collision with root package name */
        public int f9524e = -1;

        /* renamed from: g, reason: collision with root package name */
        public final int f9526g = 1;

        /* renamed from: j, reason: collision with root package name */
        public int f9528j = -1;

        public final void a() {
            TabLayout tabLayout = this.h;
            if (tabLayout != null) {
                tabLayout.k(this, true);
                return;
            }
            throw new IllegalArgumentException("Tab not attached to a TabLayout");
        }

        @NonNull
        public final void b(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.f9523d) && !TextUtils.isEmpty(charSequence)) {
                this.f9527i.setContentDescription(charSequence);
            }
            this.f9522c = charSequence;
            i iVar = this.f9527i;
            if (iVar != null) {
                iVar.e();
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class h implements ViewPager.i {

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final WeakReference<TabLayout> f9529a;

        /* renamed from: b, reason: collision with root package name */
        public int f9530b;

        /* renamed from: c, reason: collision with root package name */
        public int f9531c;

        public h(TabLayout tabLayout) {
            this.f9529a = new WeakReference<>(tabLayout);
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void a(int i10) {
            boolean z10;
            TabLayout tabLayout = this.f9529a.get();
            if (tabLayout != null && tabLayout.getSelectedTabPosition() != i10 && i10 < tabLayout.getTabCount()) {
                int i11 = this.f9531c;
                if (i11 != 0 && (i11 != 2 || this.f9530b != 0)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                tabLayout.k(tabLayout.g(i10), z10);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void i(float f10, int i10, int i11) {
            boolean z10;
            boolean z11;
            TabLayout tabLayout = this.f9529a.get();
            if (tabLayout != null) {
                int i12 = this.f9531c;
                if (i12 == 2 && this.f9530b != 1) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (i12 == 2 && this.f9530b == 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                tabLayout.m(i10, f10, z10, z11, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void k(int i10) {
            this.f9530b = this.f9531c;
            this.f9531c = i10;
            TabLayout tabLayout = this.f9529a.get();
            if (tabLayout != null) {
                tabLayout.f9501f0 = this.f9531c;
            }
        }
    }

    /* loaded from: classes2.dex */
    public final class i extends LinearLayout {

        /* renamed from: t, reason: collision with root package name */
        public static final /* synthetic */ int f9532t = 0;

        /* renamed from: a, reason: collision with root package name */
        public g f9533a;

        /* renamed from: b, reason: collision with root package name */
        public TextView f9534b;

        /* renamed from: c, reason: collision with root package name */
        public ImageView f9535c;

        /* renamed from: d, reason: collision with root package name */
        public View f9536d;

        /* renamed from: e, reason: collision with root package name */
        public gc.a f9537e;

        /* renamed from: f, reason: collision with root package name */
        public View f9538f;

        /* renamed from: i, reason: collision with root package name */
        public TextView f9539i;

        /* renamed from: p, reason: collision with root package name */
        public ImageView f9540p;

        /* renamed from: q, reason: collision with root package name */
        public Drawable f9541q;

        /* renamed from: r, reason: collision with root package name */
        public int f9542r;

        public i(@NonNull Context context) {
            super(context);
            this.f9542r = 2;
            f(context);
            int i10 = TabLayout.this.f9499e;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.e.k(this, i10, TabLayout.this.f9500f, TabLayout.this.f9502i, TabLayout.this.f9503p);
            setGravity(17);
            setOrientation(!TabLayout.this.L ? 1 : 0);
            setClickable(true);
            e0.k.d(this, y.b(getContext(), CloseCodes.PROTOCOL_ERROR));
        }

        private gc.a getBadge() {
            return this.f9537e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @NonNull
        public gc.a getOrCreateBadge() {
            if (this.f9537e == null) {
                this.f9537e = new gc.a(getContext());
            }
            c();
            gc.a aVar = this.f9537e;
            if (aVar != null) {
                return aVar;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void b() {
            boolean z10;
            if (this.f9537e != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return;
            }
            setClipChildren(true);
            setClipToPadding(true);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(true);
                viewGroup.setClipToPadding(true);
            }
            View view = this.f9536d;
            if (view != null) {
                gc.a aVar = this.f9537e;
                if (aVar != null) {
                    if (aVar.d() != null) {
                        aVar.d().setForeground(null);
                    } else {
                        view.getOverlay().remove(aVar);
                    }
                }
                this.f9536d = null;
            }
        }

        public final void c() {
            boolean z10;
            g gVar;
            g gVar2;
            boolean z11 = true;
            if (this.f9537e != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                return;
            }
            if (this.f9538f != null) {
                b();
                return;
            }
            ImageView imageView = this.f9535c;
            if (imageView != null && (gVar2 = this.f9533a) != null && gVar2.f9521b != null) {
                if (this.f9536d != imageView) {
                    b();
                    ImageView imageView2 = this.f9535c;
                    if (this.f9537e == null) {
                        z11 = false;
                    }
                    if (z11 && imageView2 != null) {
                        setClipChildren(false);
                        setClipToPadding(false);
                        ViewGroup viewGroup = (ViewGroup) getParent();
                        if (viewGroup != null) {
                            viewGroup.setClipChildren(false);
                            viewGroup.setClipToPadding(false);
                        }
                        gc.a aVar = this.f9537e;
                        Rect rect = new Rect();
                        imageView2.getDrawingRect(rect);
                        aVar.setBounds(rect);
                        aVar.j(imageView2, null);
                        if (aVar.d() != null) {
                            aVar.d().setForeground(aVar);
                        } else {
                            imageView2.getOverlay().add(aVar);
                        }
                        this.f9536d = imageView2;
                        return;
                    }
                    return;
                }
                d(imageView);
                return;
            }
            TextView textView = this.f9534b;
            if (textView != null && (gVar = this.f9533a) != null && gVar.f9526g == 1) {
                if (this.f9536d != textView) {
                    b();
                    TextView textView2 = this.f9534b;
                    if (this.f9537e == null) {
                        z11 = false;
                    }
                    if (z11 && textView2 != null) {
                        setClipChildren(false);
                        setClipToPadding(false);
                        ViewGroup viewGroup2 = (ViewGroup) getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.setClipChildren(false);
                            viewGroup2.setClipToPadding(false);
                        }
                        gc.a aVar2 = this.f9537e;
                        Rect rect2 = new Rect();
                        textView2.getDrawingRect(rect2);
                        aVar2.setBounds(rect2);
                        aVar2.j(textView2, null);
                        if (aVar2.d() != null) {
                            aVar2.d().setForeground(aVar2);
                        } else {
                            textView2.getOverlay().add(aVar2);
                        }
                        this.f9536d = textView2;
                        return;
                    }
                    return;
                }
                d(textView);
                return;
            }
            b();
        }

        public final void d(@NonNull View view) {
            boolean z10;
            gc.a aVar = this.f9537e;
            if (aVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && view == this.f9536d) {
                Rect rect = new Rect();
                view.getDrawingRect(rect);
                aVar.setBounds(rect);
                aVar.j(view, null);
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.f9541q;
            boolean z10 = false;
            if (drawable != null && drawable.isStateful()) {
                z10 = false | this.f9541q.setState(drawableState);
            }
            if (z10) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public final void e() {
            boolean z10;
            g();
            g gVar = this.f9533a;
            boolean z11 = false;
            if (gVar != null) {
                TabLayout tabLayout = gVar.h;
                if (tabLayout != null) {
                    int selectedTabPosition = tabLayout.getSelectedTabPosition();
                    if (selectedTabPosition != -1 && selectedTabPosition == gVar.f9524e) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        z11 = true;
                    }
                } else {
                    throw new IllegalArgumentException("Tab not attached to a TabLayout");
                }
            }
            setSelected(z11);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r4v0, types: [android.graphics.drawable.RippleDrawable] */
        public final void f(Context context) {
            TabLayout tabLayout = TabLayout.this;
            int i10 = tabLayout.B;
            GradientDrawable gradientDrawable = null;
            if (i10 != 0) {
                Drawable a10 = j.a.a(context, i10);
                this.f9541q = a10;
                if (a10 != null && a10.isStateful()) {
                    this.f9541q.setState(getDrawableState());
                }
            } else {
                this.f9541q = null;
            }
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(0);
            if (tabLayout.f9508v != null) {
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setCornerRadius(1.0E-5f);
                gradientDrawable3.setColor(-1);
                ColorStateList a11 = cd.a.a(tabLayout.f9508v);
                boolean z10 = tabLayout.P;
                if (z10) {
                    gradientDrawable2 = null;
                }
                if (!z10) {
                    gradientDrawable = gradientDrawable3;
                }
                gradientDrawable2 = new RippleDrawable(a11, gradientDrawable2, gradientDrawable);
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.q(this, gradientDrawable2);
            tabLayout.invalidate();
        }

        public final void g() {
            View view;
            int i10;
            ViewParent parent;
            g gVar = this.f9533a;
            if (gVar != null) {
                view = gVar.f9525f;
            } else {
                view = null;
            }
            if (view != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(view);
                    }
                    View view2 = this.f9538f;
                    if (view2 != null && (parent = view2.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.f9538f);
                    }
                    addView(view);
                }
                this.f9538f = view;
                TextView textView = this.f9534b;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f9535c;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f9535c.setImageDrawable(null);
                }
                TextView textView2 = (TextView) view.findViewById(R.id.text1);
                this.f9539i = textView2;
                if (textView2 != null) {
                    this.f9542r = j.a.b(textView2);
                }
                this.f9540p = (ImageView) view.findViewById(R.id.icon);
            } else {
                View view3 = this.f9538f;
                if (view3 != null) {
                    removeView(view3);
                    this.f9538f = null;
                }
                this.f9539i = null;
                this.f9540p = null;
            }
            if (this.f9538f == null) {
                if (this.f9535c == null) {
                    ImageView imageView2 = (ImageView) LayoutInflater.from(getContext()).inflate(com.uniqlo.sg.catalogue.R.layout.design_layout_tab_icon, (ViewGroup) this, false);
                    this.f9535c = imageView2;
                    addView(imageView2, 0);
                }
                if (this.f9534b == null) {
                    TextView textView3 = (TextView) LayoutInflater.from(getContext()).inflate(com.uniqlo.sg.catalogue.R.layout.design_layout_tab_text, (ViewGroup) this, false);
                    this.f9534b = textView3;
                    addView(textView3);
                    this.f9542r = j.a.b(this.f9534b);
                }
                TextView textView4 = this.f9534b;
                TabLayout tabLayout = TabLayout.this;
                textView4.setTextAppearance(tabLayout.f9504q);
                if (isSelected() && (i10 = tabLayout.f9506s) != -1) {
                    this.f9534b.setTextAppearance(i10);
                } else {
                    this.f9534b.setTextAppearance(tabLayout.f9505r);
                }
                ColorStateList colorStateList = tabLayout.f9507t;
                if (colorStateList != null) {
                    this.f9534b.setTextColor(colorStateList);
                }
                h(this.f9534b, this.f9535c, true);
                c();
                ImageView imageView3 = this.f9535c;
                if (imageView3 != null) {
                    imageView3.addOnLayoutChangeListener(new com.google.android.material.tabs.c(this, imageView3));
                }
                TextView textView5 = this.f9534b;
                if (textView5 != null) {
                    textView5.addOnLayoutChangeListener(new com.google.android.material.tabs.c(this, textView5));
                }
            } else {
                TextView textView6 = this.f9539i;
                if (textView6 != null || this.f9540p != null) {
                    h(textView6, this.f9540p, false);
                }
            }
            if (gVar != null && !TextUtils.isEmpty(gVar.f9523d)) {
                setContentDescription(gVar.f9523d);
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.f9534b, this.f9535c, this.f9538f};
            int i10 = 0;
            int i11 = 0;
            boolean z10 = false;
            for (int i12 = 0; i12 < 3; i12++) {
                View view = viewArr[i12];
                if (view != null && view.getVisibility() == 0) {
                    if (z10) {
                        i11 = Math.min(i11, view.getTop());
                    } else {
                        i11 = view.getTop();
                    }
                    if (z10) {
                        i10 = Math.max(i10, view.getBottom());
                    } else {
                        i10 = view.getBottom();
                    }
                    z10 = true;
                }
            }
            return i10 - i11;
        }

        public int getContentWidth() {
            View[] viewArr = {this.f9534b, this.f9535c, this.f9538f};
            int i10 = 0;
            int i11 = 0;
            boolean z10 = false;
            for (int i12 = 0; i12 < 3; i12++) {
                View view = viewArr[i12];
                if (view != null && view.getVisibility() == 0) {
                    if (z10) {
                        i11 = Math.min(i11, view.getLeft());
                    } else {
                        i11 = view.getLeft();
                    }
                    if (z10) {
                        i10 = Math.max(i10, view.getRight());
                    } else {
                        i10 = view.getRight();
                    }
                    z10 = true;
                }
            }
            return i10 - i11;
        }

        public g getTab() {
            return this.f9533a;
        }

        public final void h(TextView textView, ImageView imageView, boolean z10) {
            Drawable drawable;
            CharSequence charSequence;
            int i10;
            CharSequence charSequence2;
            int i11;
            Drawable drawable2;
            g gVar = this.f9533a;
            CharSequence charSequence3 = null;
            if (gVar != null && (drawable2 = gVar.f9521b) != null) {
                drawable = drawable2.mutate();
            } else {
                drawable = null;
            }
            TabLayout tabLayout = TabLayout.this;
            if (drawable != null) {
                a.b.h(drawable, tabLayout.u);
                PorterDuff.Mode mode = tabLayout.f9511y;
                if (mode != null) {
                    a.b.i(drawable, mode);
                }
            }
            g gVar2 = this.f9533a;
            if (gVar2 != null) {
                charSequence = gVar2.f9522c;
            } else {
                charSequence = null;
            }
            if (imageView != null) {
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean z11 = true;
            boolean z12 = !TextUtils.isEmpty(charSequence);
            if (textView != null) {
                if (!z12 || this.f9533a.f9526g != 1) {
                    z11 = false;
                }
                if (z12) {
                    charSequence2 = charSequence;
                } else {
                    charSequence2 = null;
                }
                textView.setText(charSequence2);
                if (z11) {
                    i11 = 0;
                } else {
                    i11 = 8;
                }
                textView.setVisibility(i11);
                if (z12) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                if (z11 && imageView.getVisibility() == 0) {
                    i10 = (int) p.a(getContext(), 8);
                } else {
                    i10 = 0;
                }
                if (tabLayout.L) {
                    if (i10 != v0.g.b(marginLayoutParams)) {
                        v0.g.g(marginLayoutParams, i10);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (i10 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = i10;
                    v0.g.g(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            g gVar3 = this.f9533a;
            if (gVar3 != null) {
                charSequence3 = gVar3.f9523d;
            }
            if (!z12) {
                charSequence = charSequence3;
            }
            c1.a(this, charSequence);
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            gc.a aVar = this.f9537e;
            if (aVar != null && aVar.isVisible()) {
                accessibilityNodeInfo.setContentDescription(((Object) getContentDescription()) + ", " + ((Object) this.f9537e.c()));
            }
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) f.c.a(0, 1, this.f9533a.f9524e, 1, isSelected()).f33724a);
            if (isSelected()) {
                accessibilityNodeInfo.setClickable(false);
                accessibilityNodeInfo.removeAction((AccessibilityNodeInfo.AccessibilityAction) f.a.f33712e.f33719a);
            }
            accessibilityNodeInfo.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", getResources().getString(com.uniqlo.sg.catalogue.R.string.item_view_role_description));
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x008b, code lost:
        
            if (((r0 / r2.getPaint().getTextSize()) * r2.getLineWidth(0)) > ((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) goto L31;
         */
        @Override // android.widget.LinearLayout, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onMeasure(int i10, int i11) {
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            TabLayout tabLayout = TabLayout.this;
            int tabMaxWidth = tabLayout.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(tabLayout.C, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.f9534b != null) {
                float f10 = tabLayout.f9512z;
                int i12 = this.f9542r;
                ImageView imageView = this.f9535c;
                boolean z10 = true;
                if (imageView != null && imageView.getVisibility() == 0) {
                    i12 = 1;
                } else {
                    TextView textView = this.f9534b;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = tabLayout.A;
                    }
                }
                float textSize = this.f9534b.getTextSize();
                int lineCount = this.f9534b.getLineCount();
                int b9 = j.a.b(this.f9534b);
                if (f10 != textSize || (b9 >= 0 && i12 != b9)) {
                    if (tabLayout.K == 1 && f10 > textSize && lineCount == 1) {
                        Layout layout = this.f9534b.getLayout();
                        if (layout != null) {
                        }
                        z10 = false;
                    }
                    if (z10) {
                        this.f9534b.setTextSize(0, f10);
                        this.f9534b.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        @Override // android.view.View
        public final boolean performClick() {
            boolean performClick = super.performClick();
            if (this.f9533a != null) {
                if (!performClick) {
                    playSoundEffect(0);
                }
                this.f9533a.a();
                return true;
            }
            return performClick;
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            if (isSelected() != z10) {
            }
            super.setSelected(z10);
            TextView textView = this.f9534b;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.f9535c;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.f9538f;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(g gVar) {
            if (gVar != this.f9533a) {
                this.f9533a = gVar;
                e();
            }
        }
    }

    public TabLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(ld.a.a(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.tabStyle, 2132018221), attributeSet, com.uniqlo.sg.catalogue.R.attr.tabStyle);
        this.f9491a = -1;
        this.f9493b = new ArrayList<>();
        this.f9506s = -1;
        this.f9510x = 0;
        this.C = a.e.API_PRIORITY_OTHER;
        this.N = -1;
        this.T = new ArrayList<>();
        this.g0 = new u0.e(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        f fVar = new f(context2);
        this.f9497d = fVar;
        super.addView(fVar, 0, new FrameLayout.LayoutParams(-2, -1));
        TypedArray d5 = k.d(context2, attributeSet, ac.g.Q, com.uniqlo.sg.catalogue.R.attr.tabStyle, 2132018221, 24);
        ColorStateList a10 = tc.a.a(getBackground());
        if (a10 != null) {
            ed.g gVar = new ed.g();
            gVar.k(a10);
            gVar.i(context2);
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            gVar.j(e0.i.i(this));
            e0.d.q(this, gVar);
        }
        setSelectedTabIndicator(bd.c.c(context2, d5, 5));
        setSelectedTabIndicatorColor(d5.getColor(8, 0));
        fVar.b(d5.getDimensionPixelSize(11, -1));
        setSelectedTabIndicatorGravity(d5.getInt(10, 0));
        setTabIndicatorAnimationMode(d5.getInt(7, 0));
        setTabIndicatorFullWidth(d5.getBoolean(9, true));
        int dimensionPixelSize = d5.getDimensionPixelSize(16, 0);
        this.f9503p = dimensionPixelSize;
        this.f9502i = dimensionPixelSize;
        this.f9500f = dimensionPixelSize;
        this.f9499e = dimensionPixelSize;
        this.f9499e = d5.getDimensionPixelSize(19, dimensionPixelSize);
        this.f9500f = d5.getDimensionPixelSize(20, dimensionPixelSize);
        this.f9502i = d5.getDimensionPixelSize(18, dimensionPixelSize);
        this.f9503p = d5.getDimensionPixelSize(17, dimensionPixelSize);
        if (bd.b.b(com.uniqlo.sg.catalogue.R.attr.isMaterial3Theme, context2, false)) {
            this.f9504q = com.uniqlo.sg.catalogue.R.attr.textAppearanceTitleSmall;
        } else {
            this.f9504q = com.uniqlo.sg.catalogue.R.attr.textAppearanceButton;
        }
        int resourceId = d5.getResourceId(24, 2132017852);
        this.f9505r = resourceId;
        int[] iArr = t.X;
        TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr);
        try {
            float dimensionPixelSize2 = obtainStyledAttributes.getDimensionPixelSize(0, 0);
            this.f9512z = dimensionPixelSize2;
            this.f9507t = bd.c.a(context2, obtainStyledAttributes, 3);
            obtainStyledAttributes.recycle();
            if (d5.hasValue(22)) {
                this.f9506s = d5.getResourceId(22, resourceId);
            }
            int i10 = this.f9506s;
            if (i10 != -1) {
                obtainStyledAttributes = context2.obtainStyledAttributes(i10, iArr);
                try {
                    obtainStyledAttributes.getDimensionPixelSize(0, (int) dimensionPixelSize2);
                    ColorStateList a11 = bd.c.a(context2, obtainStyledAttributes, 3);
                    if (a11 != null) {
                        this.f9507t = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{a11.getColorForState(new int[]{R.attr.state_selected}, a11.getDefaultColor()), this.f9507t.getDefaultColor()});
                    }
                } finally {
                }
            }
            if (d5.hasValue(25)) {
                this.f9507t = bd.c.a(context2, d5, 25);
            }
            if (d5.hasValue(23)) {
                this.f9507t = new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{d5.getColor(23, 0), this.f9507t.getDefaultColor()});
            }
            this.u = bd.c.a(context2, d5, 3);
            this.f9511y = p.c(d5.getInt(4, -1), null);
            this.f9508v = bd.c.a(context2, d5, 21);
            this.I = d5.getInt(6, 300);
            this.R = yc.j.d(context2, com.uniqlo.sg.catalogue.R.attr.motionEasingEmphasizedInterpolator, ec.a.f12768b);
            this.D = d5.getDimensionPixelSize(14, -1);
            this.E = d5.getDimensionPixelSize(13, -1);
            this.B = d5.getResourceId(0, 0);
            this.G = d5.getDimensionPixelSize(1, 0);
            this.K = d5.getInt(15, 1);
            this.H = d5.getInt(2, 0);
            this.L = d5.getBoolean(12, false);
            this.P = d5.getBoolean(26, false);
            d5.recycle();
            Resources resources = getResources();
            this.A = resources.getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.design_tab_text_size_2line);
            this.F = resources.getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.design_tab_scrollable_min_width);
            d();
        } finally {
        }
    }

    private int getDefaultHeight() {
        ArrayList<g> arrayList = this.f9493b;
        int size = arrayList.size();
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            if (i10 < size) {
                g gVar = arrayList.get(i10);
                if (gVar != null && gVar.f9521b != null && !TextUtils.isEmpty(gVar.f9522c)) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                break;
            }
        }
        if (z10 && !this.L) {
            return 72;
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.D;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.K;
        if (i11 != 0 && i11 != 2) {
            return 0;
        }
        return this.F;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.f9497d.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    private void setSelectedTabView(int i10) {
        boolean z10;
        boolean z11;
        f fVar = this.f9497d;
        int childCount = fVar.getChildCount();
        if (i10 < childCount) {
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = fVar.getChildAt(i11);
                boolean z12 = true;
                if ((i11 == i10 && !childAt.isSelected()) || (i11 != i10 && childAt.isSelected())) {
                    if (i11 == i10) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    childAt.setSelected(z11);
                    if (i11 != i10) {
                        z12 = false;
                    }
                    childAt.setActivated(z12);
                    if (childAt instanceof i) {
                        ((i) childAt).g();
                    }
                } else {
                    if (i11 == i10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    childAt.setSelected(z10);
                    if (i11 != i10) {
                        z12 = false;
                    }
                    childAt.setActivated(z12);
                }
            }
        }
    }

    public final void a(@NonNull g gVar, boolean z10) {
        ArrayList<g> arrayList = this.f9493b;
        int size = arrayList.size();
        if (gVar.h == this) {
            gVar.f9524e = size;
            arrayList.add(size, gVar);
            int size2 = arrayList.size();
            int i10 = -1;
            for (int i11 = size + 1; i11 < size2; i11++) {
                if (arrayList.get(i11).f9524e == this.f9491a) {
                    i10 = i11;
                }
                arrayList.get(i11).f9524e = i11;
            }
            this.f9491a = i10;
            i iVar = gVar.f9527i;
            iVar.setSelected(false);
            iVar.setActivated(false);
            int i12 = gVar.f9524e;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
            if (this.K == 1 && this.H == 0) {
                layoutParams.width = 0;
                layoutParams.weight = 1.0f;
            } else {
                layoutParams.width = -2;
                layoutParams.weight = 0.0f;
            }
            this.f9497d.addView(iVar, i12, layoutParams);
            if (z10) {
                gVar.a();
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view) {
        b(view);
    }

    public final void b(View view) {
        if (view instanceof id.c) {
            id.c cVar = (id.c) view;
            g h10 = h();
            cVar.getClass();
            if (!TextUtils.isEmpty(cVar.getContentDescription())) {
                h10.f9523d = cVar.getContentDescription();
                i iVar = h10.f9527i;
                if (iVar != null) {
                    iVar.e();
                }
            }
            a(h10, this.f9493b.isEmpty());
            return;
        }
        throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
    }

    public final void c(int i10) {
        boolean z10;
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() != null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.g.c(this)) {
                f fVar = this.f9497d;
                int childCount = fVar.getChildCount();
                int i11 = 0;
                while (true) {
                    if (i11 < childCount) {
                        if (fVar.getChildAt(i11).getWidth() <= 0) {
                            z10 = true;
                            break;
                        }
                        i11++;
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    int scrollX = getScrollX();
                    int e10 = e(i10, 0.0f);
                    if (scrollX != e10) {
                        f();
                        this.V.setIntValues(scrollX, e10);
                        this.V.start();
                    }
                    ValueAnimator valueAnimator = fVar.f9518a;
                    if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.f9491a != i10) {
                        fVar.f9518a.cancel();
                    }
                    fVar.d(i10, this.I, true);
                    return;
                }
            }
        }
        m(i10, 0.0f, true, true, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003a, code lost:
    
        if (r0 != 2) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        int max;
        int i10 = this.K;
        if (i10 != 0 && i10 != 2) {
            max = 0;
        } else {
            max = Math.max(0, this.G - this.f9499e);
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        f fVar = this.f9497d;
        e0.e.k(fVar, max, 0, 0, 0);
        int i11 = this.K;
        if (i11 != 0) {
            if (i11 == 1 || i11 == 2) {
                if (this.H == 2) {
                    Log.w("TabLayout", "GRAVITY_START is not supported with the current tab mode, GRAVITY_CENTER will be used instead");
                }
                fVar.setGravity(1);
            }
        } else {
            int i12 = this.H;
            if (i12 != 0) {
                if (i12 == 1) {
                    fVar.setGravity(1);
                }
            } else {
                Log.w("TabLayout", "MODE_SCROLLABLE + GRAVITY_FILL is not supported, GRAVITY_START will be used instead");
            }
            fVar.setGravity(8388611);
        }
        o(true);
    }

    public final int e(int i10, float f10) {
        f fVar;
        View childAt;
        View view;
        int i11 = this.K;
        int i12 = 0;
        if ((i11 != 0 && i11 != 2) || (childAt = (fVar = this.f9497d).getChildAt(i10)) == null) {
            return 0;
        }
        int i13 = i10 + 1;
        if (i13 < fVar.getChildCount()) {
            view = fVar.getChildAt(i13);
        } else {
            view = null;
        }
        int width = childAt.getWidth();
        if (view != null) {
            i12 = view.getWidth();
        }
        int left = ((width / 2) + childAt.getLeft()) - (getWidth() / 2);
        int i14 = (int) ((width + i12) * 0.5f * f10);
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.e.d(this) == 0) {
            return left + i14;
        }
        return left - i14;
    }

    public final void f() {
        if (this.V == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.V = valueAnimator;
            valueAnimator.setInterpolator(this.R);
            this.V.setDuration(this.I);
            this.V.addUpdateListener(new a());
        }
    }

    public final g g(int i10) {
        if (i10 >= 0 && i10 < getTabCount()) {
            return this.f9493b.get(i10);
        }
        return null;
    }

    public int getSelectedTabPosition() {
        g gVar = this.f9495c;
        if (gVar != null) {
            return gVar.f9524e;
        }
        return -1;
    }

    public int getTabCount() {
        return this.f9493b.size();
    }

    public int getTabGravity() {
        return this.H;
    }

    public ColorStateList getTabIconTint() {
        return this.u;
    }

    public int getTabIndicatorAnimationMode() {
        return this.O;
    }

    public int getTabIndicatorGravity() {
        return this.J;
    }

    public int getTabMaxWidth() {
        return this.C;
    }

    public int getTabMode() {
        return this.K;
    }

    public ColorStateList getTabRippleColor() {
        return this.f9508v;
    }

    @NonNull
    public Drawable getTabSelectedIndicator() {
        return this.f9509w;
    }

    public ColorStateList getTabTextColors() {
        return this.f9507t;
    }

    @NonNull
    public final g h() {
        i iVar;
        g gVar = (g) f9490h0.b();
        if (gVar == null) {
            gVar = new g();
        }
        gVar.h = this;
        u0.e eVar = this.g0;
        if (eVar != null) {
            iVar = (i) eVar.b();
        } else {
            iVar = null;
        }
        if (iVar == null) {
            iVar = new i(getContext());
        }
        iVar.setTab(gVar);
        iVar.setFocusable(true);
        iVar.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(gVar.f9523d)) {
            iVar.setContentDescription(gVar.f9522c);
        } else {
            iVar.setContentDescription(gVar.f9523d);
        }
        gVar.f9527i = iVar;
        int i10 = gVar.f9528j;
        if (i10 != -1) {
            iVar.setId(i10);
        }
        return gVar;
    }

    public final void i() {
        int currentItem;
        j();
        c5.a aVar = this.f9492a0;
        if (aVar != null) {
            int c10 = aVar.c();
            for (int i10 = 0; i10 < c10; i10++) {
                g h10 = h();
                h10.b(this.f9492a0.e(i10));
                a(h10, false);
            }
            ViewPager viewPager = this.W;
            if (viewPager != null && c10 > 0 && (currentItem = viewPager.getCurrentItem()) != getSelectedTabPosition() && currentItem < getTabCount()) {
                k(g(currentItem), true);
            }
        }
    }

    public final void j() {
        f fVar = this.f9497d;
        for (int childCount = fVar.getChildCount() - 1; childCount >= 0; childCount--) {
            i iVar = (i) fVar.getChildAt(childCount);
            fVar.removeViewAt(childCount);
            if (iVar != null) {
                iVar.setTab(null);
                iVar.setSelected(false);
                this.g0.a(iVar);
            }
            requestLayout();
        }
        Iterator<g> it = this.f9493b.iterator();
        while (it.hasNext()) {
            g next = it.next();
            it.remove();
            next.h = null;
            next.f9527i = null;
            next.f9520a = null;
            next.f9521b = null;
            next.f9528j = -1;
            next.f9522c = null;
            next.f9523d = null;
            next.f9524e = -1;
            next.f9525f = null;
            f9490h0.a(next);
        }
        this.f9495c = null;
    }

    public final void k(g gVar, boolean z10) {
        int i10;
        g gVar2 = this.f9495c;
        ArrayList<c> arrayList = this.T;
        if (gVar2 == gVar) {
            if (gVar2 != null) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    arrayList.get(size).a(gVar);
                }
                c(gVar.f9524e);
                return;
            }
            return;
        }
        if (gVar != null) {
            i10 = gVar.f9524e;
        } else {
            i10 = -1;
        }
        if (z10) {
            if ((gVar2 == null || gVar2.f9524e == -1) && i10 != -1) {
                m(i10, 0.0f, true, true, true);
            } else {
                c(i10);
            }
            if (i10 != -1) {
                setSelectedTabView(i10);
            }
        }
        this.f9495c = gVar;
        if (gVar2 != null && gVar2.h != null) {
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                arrayList.get(size2).c(gVar2);
            }
        }
        if (gVar != null) {
            for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                arrayList.get(size3).b(gVar);
            }
        }
    }

    public final void l(c5.a aVar, boolean z10) {
        e eVar;
        c5.a aVar2 = this.f9492a0;
        if (aVar2 != null && (eVar = this.f9494b0) != null) {
            aVar2.f7140a.unregisterObserver(eVar);
        }
        this.f9492a0 = aVar;
        if (z10 && aVar != null) {
            if (this.f9494b0 == null) {
                this.f9494b0 = new e();
            }
            aVar.f7140a.registerObserver(this.f9494b0);
        }
        i();
    }

    public final void m(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        boolean z13;
        float f11 = i10 + f10;
        int round = Math.round(f11);
        if (round >= 0) {
            f fVar = this.f9497d;
            if (round < fVar.getChildCount()) {
                if (z11) {
                    fVar.getClass();
                    TabLayout.this.f9491a = Math.round(f11);
                    ValueAnimator valueAnimator = fVar.f9518a;
                    if (valueAnimator != null && valueAnimator.isRunning()) {
                        fVar.f9518a.cancel();
                    }
                    fVar.c(fVar.getChildAt(i10), fVar.getChildAt(i10 + 1), f10);
                }
                ValueAnimator valueAnimator2 = this.V;
                if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                    this.V.cancel();
                }
                int e10 = e(i10, f10);
                int scrollX = getScrollX();
                if ((i10 < getSelectedTabPosition() && e10 >= scrollX) || ((i10 > getSelectedTabPosition() && e10 <= scrollX) || i10 == getSelectedTabPosition())) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.e.d(this) == 1) {
                    if ((i10 < getSelectedTabPosition() && e10 <= scrollX) || ((i10 > getSelectedTabPosition() && e10 >= scrollX) || i10 == getSelectedTabPosition())) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                }
                if (z13 || this.f9501f0 == 1 || z12) {
                    if (i10 < 0) {
                        e10 = 0;
                    }
                    scrollTo(e10, 0);
                }
                if (z10) {
                    setSelectedTabView(round);
                }
            }
        }
    }

    public final void n(ViewPager viewPager, boolean z10) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ViewPager viewPager2 = this.W;
        if (viewPager2 != null) {
            h hVar = this.f9496c0;
            if (hVar != null && (arrayList2 = viewPager2.f5877c0) != null) {
                arrayList2.remove(hVar);
            }
            b bVar = this.f9498d0;
            if (bVar != null && (arrayList = this.W.e0) != null) {
                arrayList.remove(bVar);
            }
        }
        j jVar = this.U;
        ArrayList<c> arrayList3 = this.T;
        if (jVar != null) {
            arrayList3.remove(jVar);
            this.U = null;
        }
        if (viewPager != null) {
            this.W = viewPager;
            if (this.f9496c0 == null) {
                this.f9496c0 = new h(this);
            }
            h hVar2 = this.f9496c0;
            hVar2.f9531c = 0;
            hVar2.f9530b = 0;
            viewPager.b(hVar2);
            j jVar2 = new j(viewPager);
            this.U = jVar2;
            if (!arrayList3.contains(jVar2)) {
                arrayList3.add(jVar2);
            }
            c5.a adapter = viewPager.getAdapter();
            if (adapter != null) {
                l(adapter, true);
            }
            if (this.f9498d0 == null) {
                this.f9498d0 = new b();
            }
            b bVar2 = this.f9498d0;
            bVar2.f9514a = true;
            if (viewPager.e0 == null) {
                viewPager.e0 = new ArrayList();
            }
            viewPager.e0.add(bVar2);
            m(viewPager.getCurrentItem(), 0.0f, true, true, true);
        } else {
            this.W = null;
            l(null, false);
        }
        this.e0 = z10;
    }

    public final void o(boolean z10) {
        int i10 = 0;
        while (true) {
            f fVar = this.f9497d;
            if (i10 < fVar.getChildCount()) {
                View childAt = fVar.getChildAt(i10);
                childAt.setMinimumWidth(getTabMinWidth());
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) childAt.getLayoutParams();
                if (this.K == 1 && this.H == 0) {
                    layoutParams.width = 0;
                    layoutParams.weight = 1.0f;
                } else {
                    layoutParams.width = -2;
                    layoutParams.weight = 0.0f;
                }
                if (z10) {
                    childAt.requestLayout();
                }
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ed.h.c(this);
        if (this.W == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                n((ViewPager) parent, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.e0) {
            setupWithViewPager(null);
            this.e0 = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        i iVar;
        Drawable drawable;
        int i10 = 0;
        while (true) {
            f fVar = this.f9497d;
            if (i10 < fVar.getChildCount()) {
                View childAt = fVar.getChildAt(i10);
                if ((childAt instanceof i) && (drawable = (iVar = (i) childAt).f9541q) != null) {
                    drawable.setBounds(iVar.getLeft(), iVar.getTop(), iVar.getRight(), iVar.getBottom());
                    iVar.f9541q.draw(canvas);
                }
                i10++;
            } else {
                super.onDraw(canvas);
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) f.b.a(1, getTabCount(), 1).f33723a);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (getTabMode() != 0 && getTabMode() != 2) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10 || !super.onInterceptTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0073, code lost:
    
        if (r0 != 2) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007e, code lost:
    
        if (r7.getMeasuredWidth() != getMeasuredWidth()) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (r7.getMeasuredWidth() < getMeasuredWidth()) goto L29;
     */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        int round = Math.round(p.a(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        boolean z10 = false;
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + round, 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= round) {
            getChildAt(0).setMinimumHeight(round);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int i12 = this.E;
            if (i12 <= 0) {
                i12 = (int) (size - p.a(getContext(), 56));
            }
            this.C = i12;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i13 = this.K;
            if (i13 != 0) {
                if (i13 != 1) {
                }
                if (z10) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingBottom() + getPaddingTop(), childAt.getLayoutParams().height));
                }
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (motionEvent.getActionMasked() == 8) {
            if (getTabMode() != 0 && getTabMode() != 2) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        ed.h.b(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.L != z10) {
            this.L = z10;
            int i10 = 0;
            while (true) {
                f fVar = this.f9497d;
                if (i10 < fVar.getChildCount()) {
                    View childAt = fVar.getChildAt(i10);
                    if (childAt instanceof i) {
                        i iVar = (i) childAt;
                        iVar.setOrientation(!TabLayout.this.L ? 1 : 0);
                        TextView textView = iVar.f9539i;
                        if (textView == null && iVar.f9540p == null) {
                            iVar.h(iVar.f9534b, iVar.f9535c, true);
                        } else {
                            iVar.h(textView, iVar.f9540p, false);
                        }
                    }
                    i10++;
                } else {
                    d();
                    return;
                }
            }
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(d dVar) {
        setOnTabSelectedListener((c) dVar);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        f();
        this.V.addListener(animatorListener);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable mutate = drawable.mutate();
        this.f9509w = mutate;
        int i10 = this.f9510x;
        if (i10 != 0) {
            a.b.g(mutate, i10);
        } else {
            a.b.h(mutate, null);
        }
        int i11 = this.N;
        if (i11 == -1) {
            i11 = this.f9509w.getIntrinsicHeight();
        }
        this.f9497d.b(i11);
    }

    public void setSelectedTabIndicatorColor(int i10) {
        boolean z10;
        this.f9510x = i10;
        Drawable drawable = this.f9509w;
        if (i10 != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            a.b.g(drawable, i10);
        } else {
            a.b.h(drawable, null);
        }
        o(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.J != i10) {
            this.J = i10;
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this.f9497d);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.N = i10;
        this.f9497d.b(i10);
    }

    public void setTabGravity(int i10) {
        if (this.H != i10) {
            this.H = i10;
            d();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            ArrayList<g> arrayList = this.f9493b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = arrayList.get(i10).f9527i;
                if (iVar != null) {
                    iVar.e();
                }
            }
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(j0.a.getColorStateList(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.O = i10;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 == 2) {
                    this.Q = new id.b();
                    return;
                }
                throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
            }
            this.Q = new id.a();
            return;
        }
        this.Q = new com.google.android.material.tabs.a();
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.M = z10;
        int i10 = f.f9517c;
        f fVar = this.f9497d;
        fVar.a(TabLayout.this.getSelectedTabPosition());
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        e0.d.k(fVar);
    }

    public void setTabMode(int i10) {
        if (i10 != this.K) {
            this.K = i10;
            d();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.f9508v != colorStateList) {
            this.f9508v = colorStateList;
            int i10 = 0;
            while (true) {
                f fVar = this.f9497d;
                if (i10 < fVar.getChildCount()) {
                    View childAt = fVar.getChildAt(i10);
                    if (childAt instanceof i) {
                        Context context = getContext();
                        int i11 = i.f9532t;
                        ((i) childAt).f(context);
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(j0.a.getColorStateList(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.f9507t != colorStateList) {
            this.f9507t = colorStateList;
            ArrayList<g> arrayList = this.f9493b;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                i iVar = arrayList.get(i10).f9527i;
                if (iVar != null) {
                    iVar.e();
                }
            }
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(c5.a aVar) {
        l(aVar, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.P != z10) {
            this.P = z10;
            int i10 = 0;
            while (true) {
                f fVar = this.f9497d;
                if (i10 < fVar.getChildCount()) {
                    View childAt = fVar.getChildAt(i10);
                    if (childAt instanceof i) {
                        Context context = getContext();
                        int i11 = i.f9532t;
                        ((i) childAt).f(context);
                    }
                    i10++;
                } else {
                    return;
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        n(viewPager, false);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        if (getTabScrollRange() > 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10) {
        b(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(c cVar) {
        c cVar2 = this.S;
        ArrayList<c> arrayList = this.T;
        if (cVar2 != null) {
            arrayList.remove(cVar2);
        }
        this.S = cVar;
        if (cVar == null || arrayList.contains(cVar)) {
            return;
        }
        arrayList.add(cVar);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public final void addView(View view, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        b(view);
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(j.a.a(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    /* loaded from: classes2.dex */
    public static class j implements d {

        /* renamed from: a, reason: collision with root package name */
        public final ViewPager f9544a;

        public j(ViewPager viewPager) {
            this.f9544a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(@NonNull g gVar) {
            this.f9544a.setCurrentItem(gVar.f9524e);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a(g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void c(g gVar) {
        }
    }
}
