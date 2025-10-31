package com.google.android.material.snackbar;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.snackbar.BaseTransientBottomBar;
import com.google.android.material.snackbar.h;
import com.uniqlo.sg.catalogue.R;
import ed.k;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import xc.p;
import xc.r;
import yc.j;

/* loaded from: classes2.dex */
public abstract class BaseTransientBottomBar<B extends BaseTransientBottomBar<B>> {

    /* renamed from: a, reason: collision with root package name */
    public final int f9435a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9436b;

    /* renamed from: c, reason: collision with root package name */
    public final int f9437c;

    /* renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f9438d;

    /* renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f9439e;

    /* renamed from: f, reason: collision with root package name */
    public final TimeInterpolator f9440f;

    /* renamed from: g, reason: collision with root package name */
    @NonNull
    public final ViewGroup f9441g;
    public final Context h;

    /* renamed from: i, reason: collision with root package name */
    @NonNull
    public final f f9442i;

    /* renamed from: j, reason: collision with root package name */
    @NonNull
    public final gd.g f9443j;

    /* renamed from: k, reason: collision with root package name */
    public int f9444k;

    /* renamed from: m, reason: collision with root package name */
    public int f9446m;

    /* renamed from: n, reason: collision with root package name */
    public int f9447n;

    /* renamed from: o, reason: collision with root package name */
    public int f9448o;

    /* renamed from: p, reason: collision with root package name */
    public int f9449p;

    /* renamed from: q, reason: collision with root package name */
    public int f9450q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f9451r;

    /* renamed from: s, reason: collision with root package name */
    public ArrayList f9452s;

    /* renamed from: t, reason: collision with root package name */
    public final AccessibilityManager f9453t;

    /* renamed from: v, reason: collision with root package name */
    public static final u1.b f9430v = ec.a.f12768b;

    /* renamed from: w, reason: collision with root package name */
    public static final LinearInterpolator f9431w = ec.a.f12767a;

    /* renamed from: x, reason: collision with root package name */
    public static final u1.c f9432x = ec.a.f12770d;

    /* renamed from: z, reason: collision with root package name */
    public static final int[] f9434z = {R.attr.snackbarStyle};
    public static final String A = BaseTransientBottomBar.class.getSimpleName();

    /* renamed from: y, reason: collision with root package name */
    @NonNull
    public static final Handler f9433y = new Handler(Looper.getMainLooper(), new a());

    /* renamed from: l, reason: collision with root package name */
    public final b f9445l = new b();

    @NonNull
    public final c u = new c();

    /* loaded from: classes2.dex */
    public static class Behavior extends SwipeDismissBehavior<View> {

        /* renamed from: r, reason: collision with root package name */
        @NonNull
        public final e f9454r = new e(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
        public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull MotionEvent motionEvent) {
            e eVar = this.f9454r;
            eVar.getClass();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    h b9 = h.b();
                    c cVar = eVar.f9457a;
                    synchronized (b9.f9482a) {
                        if (b9.c(cVar)) {
                            h.c cVar2 = b9.f9484c;
                            if (cVar2.f9489c) {
                                cVar2.f9489c = false;
                                b9.d(cVar2);
                            }
                        }
                    }
                }
            } else if (coordinatorLayout.p(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                h b10 = h.b();
                c cVar3 = eVar.f9457a;
                synchronized (b10.f9482a) {
                    if (b10.c(cVar3)) {
                        h.c cVar4 = b10.f9484c;
                        if (!cVar4.f9489c) {
                            cVar4.f9489c = true;
                            b10.f9483b.removeCallbacksAndMessages(cVar4);
                        }
                    }
                }
            }
            return super.k(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        public final boolean x(View view) {
            this.f9454r.getClass();
            return view instanceof f;
        }
    }

    /* loaded from: classes2.dex */
    public class a implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(@NonNull Message message) {
            boolean z10;
            List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
            int i10 = message.what;
            if (i10 != 0) {
                if (i10 != 1) {
                    return false;
                }
                BaseTransientBottomBar baseTransientBottomBar = (BaseTransientBottomBar) message.obj;
                int i11 = message.arg1;
                AccessibilityManager accessibilityManager = baseTransientBottomBar.f9453t;
                if (accessibilityManager == null || ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) != null && enabledAccessibilityServiceList.isEmpty())) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    f fVar = baseTransientBottomBar.f9442i;
                    if (fVar.getVisibility() == 0) {
                        if (fVar.getAnimationMode() == 1) {
                            ValueAnimator ofFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                            ofFloat.setInterpolator(baseTransientBottomBar.f9438d);
                            ofFloat.addUpdateListener(new com.google.android.material.snackbar.a(baseTransientBottomBar));
                            ofFloat.setDuration(baseTransientBottomBar.f9436b);
                            ofFloat.addListener(new gd.a(baseTransientBottomBar, i11));
                            ofFloat.start();
                        } else {
                            ValueAnimator valueAnimator = new ValueAnimator();
                            int[] iArr = new int[2];
                            iArr[0] = 0;
                            int height = fVar.getHeight();
                            ViewGroup.LayoutParams layoutParams = fVar.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                height += ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
                            }
                            iArr[1] = height;
                            valueAnimator.setIntValues(iArr);
                            valueAnimator.setInterpolator(baseTransientBottomBar.f9439e);
                            valueAnimator.setDuration(baseTransientBottomBar.f9437c);
                            valueAnimator.addListener(new gd.c(baseTransientBottomBar, i11));
                            valueAnimator.addUpdateListener(new com.google.android.material.snackbar.d(baseTransientBottomBar));
                            valueAnimator.start();
                        }
                        return true;
                    }
                }
                baseTransientBottomBar.c(i11);
                return true;
            }
            BaseTransientBottomBar baseTransientBottomBar2 = (BaseTransientBottomBar) message.obj;
            f fVar2 = baseTransientBottomBar2.f9442i;
            if (fVar2.getParent() == null) {
                ViewGroup.LayoutParams layoutParams2 = fVar2.getLayoutParams();
                if (layoutParams2 instanceof CoordinatorLayout.f) {
                    CoordinatorLayout.f fVar3 = (CoordinatorLayout.f) layoutParams2;
                    Behavior behavior = new Behavior();
                    e eVar = behavior.f9454r;
                    eVar.getClass();
                    eVar.f9457a = baseTransientBottomBar2.u;
                    behavior.f8994b = new com.google.android.material.snackbar.f(baseTransientBottomBar2);
                    fVar3.b(behavior);
                    fVar3.f2996g = 80;
                }
                fVar2.f9469s = true;
                baseTransientBottomBar2.f9441g.addView(fVar2);
                fVar2.f9469s = false;
                baseTransientBottomBar2.f();
                fVar2.setVisibility(4);
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.g.c(fVar2)) {
                baseTransientBottomBar2.e();
            } else {
                baseTransientBottomBar2.f9451r = true;
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context;
            Rect rect;
            WindowMetrics currentWindowMetrics;
            BaseTransientBottomBar baseTransientBottomBar = BaseTransientBottomBar.this;
            if (baseTransientBottomBar.f9442i != null && (context = baseTransientBottomBar.h) != null) {
                int i10 = r.f35331a;
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                if (Build.VERSION.SDK_INT >= 30) {
                    currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                    rect = currentWindowMetrics.getBounds();
                } else {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    rect = new Rect();
                    rect.right = point.x;
                    rect.bottom = point.y;
                }
                int height = rect.height();
                int[] iArr = new int[2];
                f fVar = baseTransientBottomBar.f9442i;
                fVar.getLocationInWindow(iArr);
                int height2 = (height - (fVar.getHeight() + iArr[1])) + ((int) baseTransientBottomBar.f9442i.getTranslationY());
                int i11 = baseTransientBottomBar.f9449p;
                if (height2 >= i11) {
                    baseTransientBottomBar.f9450q = i11;
                    return;
                }
                ViewGroup.LayoutParams layoutParams = baseTransientBottomBar.f9442i.getLayoutParams();
                if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                    Log.w(BaseTransientBottomBar.A, "Unable to apply gesture inset because layout params are not MarginLayoutParams");
                    return;
                }
                int i12 = baseTransientBottomBar.f9449p;
                baseTransientBottomBar.f9450q = i12;
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.bottomMargin = (i12 - height2) + marginLayoutParams.bottomMargin;
                baseTransientBottomBar.f9442i.requestLayout();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c implements h.b {
        public c() {
        }

        @Override // com.google.android.material.snackbar.h.b
        public final void b() {
            Handler handler = BaseTransientBottomBar.f9433y;
            handler.sendMessage(handler.obtainMessage(0, BaseTransientBottomBar.this));
        }

        @Override // com.google.android.material.snackbar.h.b
        public final void c(int i10) {
            Handler handler = BaseTransientBottomBar.f9433y;
            handler.sendMessage(handler.obtainMessage(1, i10, 0, BaseTransientBottomBar.this));
        }
    }

    /* loaded from: classes2.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public c f9457a;

        public e(@NonNull SwipeDismissBehavior<?> swipeDismissBehavior) {
            swipeDismissBehavior.getClass();
            swipeDismissBehavior.f8999i = Math.min(Math.max(0.0f, 0.1f), 1.0f);
            swipeDismissBehavior.f9000p = Math.min(Math.max(0.0f, 0.6f), 1.0f);
            swipeDismissBehavior.f8997e = 0;
        }
    }

    /* loaded from: classes2.dex */
    public static class f extends FrameLayout {

        /* renamed from: t, reason: collision with root package name */
        public static final a f9458t = new a();

        /* renamed from: a, reason: collision with root package name */
        public BaseTransientBottomBar<?> f9459a;

        /* renamed from: b, reason: collision with root package name */
        public final k f9460b;

        /* renamed from: c, reason: collision with root package name */
        public int f9461c;

        /* renamed from: d, reason: collision with root package name */
        public final float f9462d;

        /* renamed from: e, reason: collision with root package name */
        public final float f9463e;

        /* renamed from: f, reason: collision with root package name */
        public final int f9464f;

        /* renamed from: i, reason: collision with root package name */
        public final int f9465i;

        /* renamed from: p, reason: collision with root package name */
        public ColorStateList f9466p;

        /* renamed from: q, reason: collision with root package name */
        public PorterDuff.Mode f9467q;

        /* renamed from: r, reason: collision with root package name */
        public Rect f9468r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f9469s;

        /* loaded from: classes2.dex */
        public class a implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(@NonNull Context context, AttributeSet attributeSet) {
            super(ld.a.a(context, attributeSet, 0, 0), attributeSet);
            GradientDrawable gradientDrawable;
            Context context2 = getContext();
            TypedArray obtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, ac.g.P);
            if (obtainStyledAttributes.hasValue(6)) {
                float dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(6, 0);
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.i.s(this, dimensionPixelSize);
            }
            this.f9461c = obtainStyledAttributes.getInt(2, 0);
            if (obtainStyledAttributes.hasValue(8) || obtainStyledAttributes.hasValue(9)) {
                this.f9460b = new k(k.b(context2, attributeSet, 0, 0));
            }
            this.f9462d = obtainStyledAttributes.getFloat(3, 1.0f);
            setBackgroundTintList(bd.c.a(context2, obtainStyledAttributes, 4));
            setBackgroundTintMode(p.c(obtainStyledAttributes.getInt(5, -1), PorterDuff.Mode.SRC_IN));
            this.f9463e = obtainStyledAttributes.getFloat(1, 1.0f);
            this.f9464f = obtainStyledAttributes.getDimensionPixelSize(0, -1);
            this.f9465i = obtainStyledAttributes.getDimensionPixelSize(7, -1);
            obtainStyledAttributes.recycle();
            setOnTouchListener(f9458t);
            setFocusable(true);
            if (getBackground() == null) {
                int d5 = rc.a.d(getBackgroundOverlayColorAlpha(), rc.a.b(this, R.attr.colorSurface), rc.a.b(this, R.attr.colorOnSurface));
                k kVar = this.f9460b;
                if (kVar != null) {
                    u1.b bVar = BaseTransientBottomBar.f9430v;
                    ed.g gVar = new ed.g(kVar);
                    gVar.k(ColorStateList.valueOf(d5));
                    gradientDrawable = gVar;
                } else {
                    Resources resources = getResources();
                    u1.b bVar2 = BaseTransientBottomBar.f9430v;
                    float dimension = resources.getDimension(R.dimen.mtrl_snackbar_background_corner_radius);
                    GradientDrawable gradientDrawable2 = new GradientDrawable();
                    gradientDrawable2.setShape(0);
                    gradientDrawable2.setCornerRadius(dimension);
                    gradientDrawable2.setColor(d5);
                    gradientDrawable = gradientDrawable2;
                }
                ColorStateList colorStateList = this.f9466p;
                if (colorStateList != null) {
                    a.b.h(gradientDrawable, colorStateList);
                }
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                e0.d.q(this, gradientDrawable);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void setBaseTransientBottomBar(BaseTransientBottomBar<?> baseTransientBottomBar) {
            this.f9459a = baseTransientBottomBar;
        }

        public float getActionTextColorAlpha() {
            return this.f9463e;
        }

        public int getAnimationMode() {
            return this.f9461c;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f9462d;
        }

        public int getMaxInlineActionWidth() {
            return this.f9465i;
        }

        public int getMaxWidth() {
            return this.f9464f;
        }

        @Override // android.view.ViewGroup, android.view.View
        public final void onAttachedToWindow() {
            Insets mandatorySystemGestureInsets;
            int i10;
            super.onAttachedToWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f9459a;
            if (baseTransientBottomBar != null) {
                if (Build.VERSION.SDK_INT >= 29) {
                    WindowInsets rootWindowInsets = baseTransientBottomBar.f9442i.getRootWindowInsets();
                    if (rootWindowInsets != null) {
                        mandatorySystemGestureInsets = rootWindowInsets.getMandatorySystemGestureInsets();
                        i10 = mandatorySystemGestureInsets.bottom;
                        baseTransientBottomBar.f9449p = i10;
                        baseTransientBottomBar.f();
                    }
                } else {
                    baseTransientBottomBar.getClass();
                }
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.h.c(this);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
        @Override // android.view.ViewGroup, android.view.View
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onDetachedFromWindow() {
            boolean z10;
            boolean z11;
            boolean z12;
            super.onDetachedFromWindow();
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f9459a;
            if (baseTransientBottomBar != null) {
                h b9 = h.b();
                c cVar = baseTransientBottomBar.u;
                synchronized (b9.f9482a) {
                    try {
                        z10 = true;
                        if (!b9.c(cVar)) {
                            h.c cVar2 = b9.f9485d;
                            if (cVar2 != null) {
                                if (cVar != null && cVar2.f9487a.get() == cVar) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    z11 = true;
                                    if (z11) {
                                        z10 = false;
                                    }
                                }
                            }
                            z11 = false;
                            if (z11) {
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                if (z10) {
                    BaseTransientBottomBar.f9433y.post(new com.google.android.material.snackbar.e(baseTransientBottomBar));
                }
            }
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            BaseTransientBottomBar<?> baseTransientBottomBar = this.f9459a;
            if (baseTransientBottomBar != null && baseTransientBottomBar.f9451r) {
                baseTransientBottomBar.e();
                baseTransientBottomBar.f9451r = false;
            }
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            int i12 = this.f9464f;
            if (i12 > 0 && getMeasuredWidth() > i12) {
                super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
            }
        }

        public void setAnimationMode(int i10) {
            this.f9461c = i10;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f9466p != null) {
                drawable = drawable.mutate();
                a.b.h(drawable, this.f9466p);
                a.b.i(drawable, this.f9467q);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f9466p = colorStateList;
            if (getBackground() != null) {
                Drawable mutate = getBackground().mutate();
                a.b.h(mutate, colorStateList);
                a.b.i(mutate, this.f9467q);
                if (mutate != getBackground()) {
                    super.setBackgroundDrawable(mutate);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f9467q = mode;
            if (getBackground() != null) {
                Drawable mutate = getBackground().mutate();
                a.b.i(mutate, mode);
                if (mutate != getBackground()) {
                    super.setBackgroundDrawable(mutate);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (!this.f9469s && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                this.f9468r = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                BaseTransientBottomBar<?> baseTransientBottomBar = this.f9459a;
                if (baseTransientBottomBar != null) {
                    u1.b bVar = BaseTransientBottomBar.f9430v;
                    baseTransientBottomBar.f();
                }
            }
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            a aVar;
            if (onClickListener != null) {
                aVar = null;
            } else {
                aVar = f9458t;
            }
            setOnTouchListener(aVar);
            super.setOnClickListener(onClickListener);
        }
    }

    public BaseTransientBottomBar(@NonNull Context context, @NonNull ViewGroup viewGroup, @NonNull SnackbarContentLayout snackbarContentLayout, @NonNull SnackbarContentLayout snackbarContentLayout2) {
        boolean z10;
        int i10;
        if (snackbarContentLayout != null) {
            if (snackbarContentLayout2 != null) {
                this.f9441g = viewGroup;
                this.f9443j = snackbarContentLayout2;
                this.h = context;
                xc.k.c(context, xc.k.f35320a, "Theme.AppCompat");
                LayoutInflater from = LayoutInflater.from(context);
                TypedArray obtainStyledAttributes = context.obtainStyledAttributes(f9434z);
                int resourceId = obtainStyledAttributes.getResourceId(0, -1);
                obtainStyledAttributes.recycle();
                if (resourceId != -1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    i10 = R.layout.mtrl_layout_snackbar;
                } else {
                    i10 = R.layout.design_layout_snackbar;
                }
                f fVar = (f) from.inflate(i10, viewGroup, false);
                this.f9442i = fVar;
                fVar.setBaseTransientBottomBar(this);
                float actionTextColorAlpha = fVar.getActionTextColorAlpha();
                if (actionTextColorAlpha != 1.0f) {
                    snackbarContentLayout.f9471b.setTextColor(rc.a.d(actionTextColorAlpha, rc.a.b(snackbarContentLayout, R.attr.colorSurface), snackbarContentLayout.f9471b.getCurrentTextColor()));
                }
                snackbarContentLayout.setMaxInlineActionWidth(fVar.getMaxInlineActionWidth());
                fVar.addView(snackbarContentLayout);
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.g.f(fVar, 1);
                e0.d.s(fVar, 1);
                fVar.setFitsSystemWindows(true);
                e0.i.u(fVar, new gd.d(this));
                e0.m(fVar, new gd.e(this));
                this.f9453t = (AccessibilityManager) context.getSystemService("accessibility");
                this.f9437c = j.c(context, R.attr.motionDurationLong2, 250);
                this.f9435a = j.c(context, R.attr.motionDurationLong2, 150);
                this.f9436b = j.c(context, R.attr.motionDurationMedium1, 75);
                this.f9438d = j.d(context, R.attr.motionEasingEmphasizedInterpolator, f9431w);
                this.f9440f = j.d(context, R.attr.motionEasingEmphasizedInterpolator, f9432x);
                this.f9439e = j.d(context, R.attr.motionEasingEmphasizedInterpolator, f9430v);
                return;
            }
            throw new IllegalArgumentException("Transient bottom bar must have non-null callback");
        }
        throw new IllegalArgumentException("Transient bottom bar must have non-null content");
    }

    public void a() {
        b(3);
    }

    public final void b(int i10) {
        boolean z10;
        h b9 = h.b();
        c cVar = this.u;
        synchronized (b9.f9482a) {
            if (b9.c(cVar)) {
                b9.a(b9.f9484c, i10);
            } else {
                h.c cVar2 = b9.f9485d;
                boolean z11 = false;
                if (cVar2 != null) {
                    if (cVar != null && cVar2.f9487a.get() == cVar) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        z11 = true;
                    }
                }
                if (z11) {
                    b9.a(b9.f9485d, i10);
                }
            }
        }
    }

    public final void c(int i10) {
        h b9 = h.b();
        c cVar = this.u;
        synchronized (b9.f9482a) {
            try {
                if (b9.c(cVar)) {
                    b9.f9484c = null;
                    h.c cVar2 = b9.f9485d;
                    if (cVar2 != null && cVar2 != null) {
                        b9.f9484c = cVar2;
                        b9.f9485d = null;
                        h.b bVar = cVar2.f9487a.get();
                        if (bVar != null) {
                            bVar.b();
                        } else {
                            b9.f9484c = null;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ArrayList arrayList = this.f9452s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((d) this.f9452s.get(size)).a(i10, this);
                }
            }
        }
        ViewParent parent = this.f9442i.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.f9442i);
        }
    }

    public final void d() {
        h b9 = h.b();
        c cVar = this.u;
        synchronized (b9.f9482a) {
            if (b9.c(cVar)) {
                b9.d(b9.f9484c);
            }
        }
        ArrayList arrayList = this.f9452s;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((d) this.f9452s.get(size)).b(this);
                } else {
                    return;
                }
            }
        }
    }

    public final void e() {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList;
        boolean z10 = true;
        AccessibilityManager accessibilityManager = this.f9453t;
        if (accessibilityManager != null && ((enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1)) == null || !enabledAccessibilityServiceList.isEmpty())) {
            z10 = false;
        }
        f fVar = this.f9442i;
        if (z10) {
            fVar.post(new g(this));
            return;
        }
        if (fVar.getParent() != null) {
            fVar.setVisibility(0);
        }
        d();
    }

    public final void f() {
        boolean z10;
        boolean z11;
        f fVar = this.f9442i;
        ViewGroup.LayoutParams layoutParams = fVar.getLayoutParams();
        boolean z12 = layoutParams instanceof ViewGroup.MarginLayoutParams;
        String str = A;
        if (!z12) {
            Log.w(str, "Unable to update margins because layout params are not MarginLayoutParams");
            return;
        }
        if (fVar.f9468r == null) {
            Log.w(str, "Unable to update margins because original view margins are not set");
            return;
        }
        if (fVar.getParent() == null) {
            return;
        }
        int i10 = this.f9446m;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        Rect rect = fVar.f9468r;
        int i11 = rect.bottom + i10;
        int i12 = rect.left + this.f9447n;
        int i13 = rect.right + this.f9448o;
        int i14 = rect.top;
        boolean z13 = false;
        if (marginLayoutParams.bottomMargin == i11 && marginLayoutParams.leftMargin == i12 && marginLayoutParams.rightMargin == i13 && marginLayoutParams.topMargin == i14) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            marginLayoutParams.bottomMargin = i11;
            marginLayoutParams.leftMargin = i12;
            marginLayoutParams.rightMargin = i13;
            marginLayoutParams.topMargin = i14;
            fVar.requestLayout();
        }
        if ((z10 || this.f9450q != this.f9449p) && Build.VERSION.SDK_INT >= 29) {
            if (this.f9449p > 0) {
                ViewGroup.LayoutParams layoutParams2 = fVar.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.f) && (((CoordinatorLayout.f) layoutParams2).f2990a instanceof SwipeDismissBehavior)) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    z13 = true;
                }
            }
            if (z13) {
                b bVar = this.f9445l;
                fVar.removeCallbacks(bVar);
                fVar.post(bVar);
            }
        }
    }

    /* loaded from: classes2.dex */
    public static abstract class d<B> {
        public void b(B b9) {
        }

        public void a(int i10, Object obj) {
        }
    }
}
