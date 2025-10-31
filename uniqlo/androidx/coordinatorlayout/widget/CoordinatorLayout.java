package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import n0.a;
import v0.e0;
import v0.p0;
import v0.r;
import v0.s;
import v0.t;
import v0.u;
import v0.v0;

/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements r, s {
    public static final String B;
    public static final Class<?>[] C;
    public static final ThreadLocal<Map<String, Constructor<c>>> D;
    public static final i E;
    public static final u0.f F;
    public final t A;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f2971a;

    /* renamed from: b, reason: collision with root package name */
    public final f0.a<View> f2972b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f2973c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f2974d;

    /* renamed from: e, reason: collision with root package name */
    public final int[] f2975e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f2976f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f2977i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f2978p;

    /* renamed from: q, reason: collision with root package name */
    public final int[] f2979q;

    /* renamed from: r, reason: collision with root package name */
    public View f2980r;

    /* renamed from: s, reason: collision with root package name */
    public View f2981s;

    /* renamed from: t, reason: collision with root package name */
    public g f2982t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public v0 f2983v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f2984w;

    /* renamed from: x, reason: collision with root package name */
    public Drawable f2985x;

    /* renamed from: y, reason: collision with root package name */
    public ViewGroup.OnHierarchyChangeListener f2986y;

    /* renamed from: z, reason: collision with root package name */
    public a f2987z;

    /* loaded from: classes.dex */
    public class a implements u {
        public a() {
        }

        @Override // v0.u
        public final v0 b(View view, v0 v0Var) {
            boolean z10;
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            if (!u0.b.a(coordinatorLayout.f2983v, v0Var)) {
                coordinatorLayout.f2983v = v0Var;
                boolean z11 = true;
                if (v0Var.e() > 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                coordinatorLayout.f2984w = z10;
                if (z10 || coordinatorLayout.getBackground() != null) {
                    z11 = false;
                }
                coordinatorLayout.setWillNotDraw(z11);
                v0.k kVar = v0Var.f32913a;
                if (!kVar.m()) {
                    int childCount = coordinatorLayout.getChildCount();
                    for (int i10 = 0; i10 < childCount; i10++) {
                        View childAt = coordinatorLayout.getChildAt(i10);
                        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                        if (e0.d.b(childAt) && ((f) childAt.getLayoutParams()).f2990a != null && kVar.m()) {
                            break;
                        }
                    }
                }
                coordinatorLayout.requestLayout();
            }
            return v0Var;
        }
    }

    /* loaded from: classes.dex */
    public interface b {
        @NonNull
        c getBehavior();
    }

    /* loaded from: classes.dex */
    public static abstract class c<V extends View> {
        public c() {
        }

        public boolean e(@NonNull View view, @NonNull Rect rect) {
            return false;
        }

        public boolean f(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view) {
            return false;
        }

        public boolean h(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view) {
            return false;
        }

        public boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
            return false;
        }

        public boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
            return false;
        }

        public boolean n(@NonNull View view) {
            return false;
        }

        public void q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
            iArr[0] = iArr[0] + i12;
            iArr[1] = iArr[1] + i13;
            p(coordinatorLayout, v4, view, i13, i14);
        }

        public boolean r(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull Rect rect, boolean z10) {
            return false;
        }

        public Parcelable t(@NonNull View view) {
            return View.BaseSavedState.EMPTY_STATE;
        }

        public boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, @NonNull View view2, int i10, int i11) {
            return false;
        }

        public boolean w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
            return false;
        }

        public c(Context context, AttributeSet attributeSet) {
        }

        public void j() {
        }

        public void g(@NonNull f fVar) {
        }

        public void s(@NonNull View view, @NonNull Parcelable parcelable) {
        }

        public void i(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view) {
        }

        public void v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10) {
        }

        @Deprecated
        public void p(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, @NonNull View view2, int i10, int i11) {
        }

        public void o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        }
    }

    @Retention(RetentionPolicy.RUNTIME)
    @Deprecated
    /* loaded from: classes.dex */
    public @interface d {
        Class<? extends c> value();
    }

    /* loaded from: classes.dex */
    public class e implements ViewGroup.OnHierarchyChangeListener {
        public e() {
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewAdded(View view, View view2) {
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = CoordinatorLayout.this.f2986y;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewAdded(view, view2);
            }
        }

        @Override // android.view.ViewGroup.OnHierarchyChangeListener
        public final void onChildViewRemoved(View view, View view2) {
            CoordinatorLayout coordinatorLayout = CoordinatorLayout.this;
            coordinatorLayout.q(2);
            ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.f2986y;
            if (onHierarchyChangeListener != null) {
                onHierarchyChangeListener.onChildViewRemoved(view, view2);
            }
        }
    }

    /* loaded from: classes.dex */
    public class g implements ViewTreeObserver.OnPreDrawListener {
        public g() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public final boolean onPreDraw() {
            CoordinatorLayout.this.q(0);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class i implements Comparator<View> {
        @Override // java.util.Comparator
        public final int compare(View view, View view2) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            float m4 = e0.i.m(view);
            float m7 = e0.i.m(view2);
            if (m4 > m7) {
                return -1;
            }
            if (m4 < m7) {
                return 1;
            }
            return 0;
        }
    }

    static {
        String str;
        Package r02 = CoordinatorLayout.class.getPackage();
        if (r02 != null) {
            str = r02.getName();
        } else {
            str = null;
        }
        B = str;
        E = new i();
        C = new Class[]{Context.class, AttributeSet.class};
        D = new ThreadLocal<>();
        F = new u0.f(12);
    }

    public CoordinatorLayout(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.coordinatorLayoutStyle);
        this.f2971a = new ArrayList();
        this.f2972b = new f0.a<>();
        this.f2973c = new ArrayList();
        this.f2974d = new ArrayList();
        this.f2975e = new int[2];
        this.f2976f = new int[2];
        this.A = new t();
        int[] iArr = aj.t.f1119e;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.coordinatorLayoutStyle, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, R.attr.coordinatorLayoutStyle, 0);
        }
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context.getResources();
            int[] intArray = resources.getIntArray(resourceId);
            this.f2979q = intArray;
            float f10 = resources.getDisplayMetrics().density;
            int length = intArray.length;
            for (int i10 = 0; i10 < length; i10++) {
                this.f2979q[i10] = (int) (r2[i10] * f10);
            }
        }
        this.f2985x = obtainStyledAttributes.getDrawable(1);
        obtainStyledAttributes.recycle();
        y();
        super.setOnHierarchyChangeListener(new e());
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.c(this) == 0) {
            e0.d.s(this, 1);
        }
    }

    @NonNull
    public static Rect a() {
        Rect rect = (Rect) F.b();
        if (rect == null) {
            return new Rect();
        }
        return rect;
    }

    public static void g(int i10, Rect rect, Rect rect2, f fVar, int i11, int i12) {
        int width;
        int height;
        int i13 = fVar.f2992c;
        if (i13 == 0) {
            i13 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
        int i14 = fVar.f2993d;
        if ((i14 & 7) == 0) {
            i14 |= 8388611;
        }
        if ((i14 & 112) == 0) {
            i14 |= 48;
        }
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i14, i10);
        int i15 = absoluteGravity & 7;
        int i16 = absoluteGravity & 112;
        int i17 = absoluteGravity2 & 7;
        int i18 = absoluteGravity2 & 112;
        if (i17 != 1) {
            if (i17 != 5) {
                width = rect.left;
            } else {
                width = rect.right;
            }
        } else {
            width = rect.left + (rect.width() / 2);
        }
        if (i18 != 16) {
            if (i18 != 80) {
                height = rect.top;
            } else {
                height = rect.bottom;
            }
        } else {
            height = rect.top + (rect.height() / 2);
        }
        if (i15 != 1) {
            if (i15 != 5) {
                width -= i11;
            }
        } else {
            width -= i11 / 2;
        }
        if (i16 != 16) {
            if (i16 != 80) {
                height -= i12;
            }
        } else {
            height -= i12 / 2;
        }
        rect2.set(width, height, i11 + width, i12 + height);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static f i(View view) {
        f fVar = (f) view.getLayoutParams();
        if (!fVar.f2991b) {
            if (view instanceof b) {
                c behavior = ((b) view).getBehavior();
                if (behavior == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                fVar.b(behavior);
                fVar.f2991b = true;
            } else {
                d dVar = null;
                for (Class<?> cls = view.getClass(); cls != null; cls = cls.getSuperclass()) {
                    dVar = (d) cls.getAnnotation(d.class);
                    if (dVar != null) {
                        break;
                    }
                }
                if (dVar != null) {
                    try {
                        fVar.b(dVar.value().getDeclaredConstructor(new Class[0]).newInstance(new Object[0]));
                    } catch (Exception e10) {
                        Log.e("CoordinatorLayout", "Default behavior class " + dVar.value().getName() + " could not be instantiated. Did you forget a default constructor?", e10);
                    }
                }
                fVar.f2991b = true;
            }
        }
        return fVar;
    }

    public static void w(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f2997i;
        if (i11 != i10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            view.offsetLeftAndRight(i10 - i11);
            fVar.f2997i = i10;
        }
    }

    public static void x(View view, int i10) {
        f fVar = (f) view.getLayoutParams();
        int i11 = fVar.f2998j;
        if (i11 != i10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            view.offsetTopAndBottom(i10 - i11);
            fVar.f2998j = i10;
        }
    }

    public final void b(f fVar, Rect rect, int i10, int i11) {
        int width = getWidth();
        int height = getHeight();
        int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar).leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i10) - ((ViewGroup.MarginLayoutParams) fVar).rightMargin));
        int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar).topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i11) - ((ViewGroup.MarginLayoutParams) fVar).bottomMargin));
        rect.set(max, max2, i10 + max, i11 + max2);
    }

    public final void c(@NonNull View view) {
        ArrayList<View> orDefault = this.f2972b.f13453b.getOrDefault(view, null);
        if (orDefault != null && !orDefault.isEmpty()) {
            for (int i10 = 0; i10 < orDefault.size(); i10++) {
                View view2 = orDefault.get(i10);
                c cVar = ((f) view2.getLayoutParams()).f2990a;
                if (cVar != null) {
                    cVar.h(this, view2, view);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof f) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    public final void d(View view, Rect rect, boolean z10) {
        if (!view.isLayoutRequested() && view.getVisibility() != 8) {
            if (z10) {
                f(view, rect);
                return;
            } else {
                rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                return;
            }
        }
        rect.setEmpty();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        c cVar = ((f) view.getLayoutParams()).f2990a;
        if (cVar != null) {
            cVar.getClass();
        }
        return super.drawChild(canvas, view, j10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f2985x;
        boolean z10 = false;
        if (drawable != null && drawable.isStateful()) {
            z10 = false | drawable.setState(drawableState);
        }
        if (z10) {
            invalidate();
        }
    }

    @NonNull
    public final ArrayList e(@NonNull View view) {
        w.h<View, ArrayList<View>> hVar = this.f2972b.f13453b;
        int i10 = hVar.f33700c;
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < i10; i11++) {
            ArrayList<View> o10 = hVar.o(i11);
            if (o10 != null && o10.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(hVar.k(i11));
            }
        }
        ArrayList arrayList2 = this.f2974d;
        arrayList2.clear();
        if (arrayList != null) {
            arrayList2.addAll(arrayList);
        }
        return arrayList2;
    }

    public final void f(View view, Rect rect) {
        ThreadLocal<Matrix> threadLocal = f0.b.f13456a;
        rect.set(0, 0, view.getWidth(), view.getHeight());
        ThreadLocal<Matrix> threadLocal2 = f0.b.f13456a;
        Matrix matrix = threadLocal2.get();
        if (matrix == null) {
            matrix = new Matrix();
            threadLocal2.set(matrix);
        } else {
            matrix.reset();
        }
        f0.b.a(this, view, matrix);
        ThreadLocal<RectF> threadLocal3 = f0.b.f13457b;
        RectF rectF = threadLocal3.get();
        if (rectF == null) {
            rectF = new RectF();
            threadLocal3.set(rectF);
        }
        rectF.set(rect);
        matrix.mapRect(rectF);
        rect.set((int) (rectF.left + 0.5f), (int) (rectF.top + 0.5f), (int) (rectF.right + 0.5f), (int) (rectF.bottom + 0.5f));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public final List<View> getDependencySortedChildren() {
        u();
        return Collections.unmodifiableList(this.f2971a);
    }

    public final v0 getLastWindowInsets() {
        return this.f2983v;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        t tVar = this.A;
        return tVar.f32884b | tVar.f32883a;
    }

    public Drawable getStatusBarBackground() {
        return this.f2985x;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingBottom() + getPaddingTop());
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingRight() + getPaddingLeft());
    }

    public final int h(int i10) {
        int[] iArr = this.f2979q;
        if (iArr == null) {
            Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i10);
            return 0;
        }
        if (i10 >= 0 && i10 < iArr.length) {
            return iArr[i10];
        }
        Log.e("CoordinatorLayout", "Keyline index " + i10 + " out of range for " + this);
        return 0;
    }

    @Override // v0.s
    public final void j(@NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
        c cVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z10 = false;
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i14) && (cVar = fVar.f2990a) != null) {
                    int[] iArr2 = this.f2975e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.q(this, childAt, view, i10, i11, i12, i13, i14, iArr2);
                    int[] iArr3 = this.f2975e;
                    if (i12 > 0) {
                        min = Math.max(i15, iArr3[0]);
                    } else {
                        min = Math.min(i15, iArr3[0]);
                    }
                    i15 = min;
                    if (i13 > 0) {
                        min2 = Math.max(i16, iArr3[1]);
                    } else {
                        min2 = Math.min(i16, iArr3[1]);
                    }
                    i16 = min2;
                    z10 = true;
                }
            }
        }
        iArr[0] = iArr[0] + i15;
        iArr[1] = iArr[1] + i16;
        if (z10) {
            q(1);
        }
    }

    @Override // v0.r
    public final void k(View view, int i10, int i11, int i12, int i13, int i14) {
        j(view, i10, i11, i12, i13, 0, this.f2976f);
    }

    @Override // v0.r
    public final boolean l(View view, View view2, int i10, int i11) {
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                c cVar = fVar.f2990a;
                if (cVar != null) {
                    boolean u = cVar.u(this, childAt, view, view2, i10, i11);
                    z10 |= u;
                    if (i11 != 0) {
                        if (i11 == 1) {
                            fVar.f3003o = u;
                        }
                    } else {
                        fVar.f3002n = u;
                    }
                } else if (i11 != 0) {
                    if (i11 == 1) {
                        fVar.f3003o = false;
                    }
                } else {
                    fVar.f3002n = false;
                }
            }
        }
        return z10;
    }

    @Override // v0.r
    public final void m(View view, View view2, int i10, int i11) {
        t tVar = this.A;
        if (i11 == 1) {
            tVar.f32884b = i10;
        } else {
            tVar.f32883a = i10;
        }
        this.f2981s = view2;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            ((f) getChildAt(i12).getLayoutParams()).getClass();
        }
    }

    @Override // v0.r
    public final void n(View view, int i10) {
        t tVar = this.A;
        if (i10 == 1) {
            tVar.f32884b = 0;
        } else {
            tVar.f32883a = 0;
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            f fVar = (f) childAt.getLayoutParams();
            if (fVar.a(i10)) {
                c cVar = fVar.f2990a;
                if (cVar != null) {
                    cVar.v(this, childAt, view, i10);
                }
                if (i10 != 0) {
                    if (i10 == 1) {
                        fVar.f3003o = false;
                    }
                } else {
                    fVar.f3002n = false;
                }
                fVar.f3004p = false;
            }
        }
        this.f2981s = null;
    }

    @Override // v0.r
    public final void o(View view, int i10, int i11, int[] iArr, int i12) {
        c cVar;
        int min;
        int min2;
        int childCount = getChildCount();
        boolean z10 = false;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < childCount; i15++) {
            View childAt = getChildAt(i15);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(i12) && (cVar = fVar.f2990a) != null) {
                    int[] iArr2 = this.f2975e;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    cVar.o(this, childAt, view, i10, i11, iArr2, i12);
                    int[] iArr3 = this.f2975e;
                    if (i10 > 0) {
                        min = Math.max(i13, iArr3[0]);
                    } else {
                        min = Math.min(i13, iArr3[0]);
                    }
                    i13 = min;
                    if (i11 > 0) {
                        min2 = Math.max(i14, iArr3[1]);
                    } else {
                        min2 = Math.min(i14, iArr3[1]);
                    }
                    i14 = min2;
                    z10 = true;
                }
            }
        }
        iArr[0] = i13;
        iArr[1] = i14;
        if (z10) {
            q(1);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v(false);
        if (this.u) {
            if (this.f2982t == null) {
                this.f2982t = new g();
            }
            getViewTreeObserver().addOnPreDrawListener(this.f2982t);
        }
        if (this.f2983v == null) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            if (e0.d.b(this)) {
                e0.h.c(this);
            }
        }
        this.f2978p = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v(false);
        if (this.u && this.f2982t != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.f2982t);
        }
        View view = this.f2981s;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.f2978p = false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        super.onDraw(canvas);
        if (this.f2984w && this.f2985x != null) {
            v0 v0Var = this.f2983v;
            if (v0Var != null) {
                i10 = v0Var.e();
            } else {
                i10 = 0;
            }
            if (i10 > 0) {
                this.f2985x.setBounds(0, 0, getWidth(), i10);
                this.f2985x.draw(canvas);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            v(true);
        }
        boolean t7 = t(motionEvent, 0);
        if (actionMasked == 1 || actionMasked == 3) {
            v(true);
        }
        return t7;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        c cVar;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.e.d(this);
        ArrayList arrayList = this.f2971a;
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            View view = (View) arrayList.get(i14);
            if (view.getVisibility() != 8 && ((cVar = ((f) view.getLayoutParams()).f2990a) == null || !cVar.l(this, view, d5))) {
                r(view, d5);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x0191, code lost:
    
        if (r0.m(r32, r19, r25, r20, r26) == false) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0194  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        c cVar;
        int i17;
        ArrayList arrayList;
        int i18;
        boolean z13;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z14;
        u();
        int childCount = getChildCount();
        int i25 = 0;
        while (true) {
            if (i25 < childCount) {
                View childAt = getChildAt(i25);
                w.h<View, ArrayList<View>> hVar = this.f2972b.f13453b;
                int i26 = hVar.f33700c;
                int i27 = 0;
                while (true) {
                    if (i27 < i26) {
                        ArrayList<View> o10 = hVar.o(i27);
                        if (o10 != null && o10.contains(childAt)) {
                            z14 = true;
                            break;
                        }
                        i27++;
                    } else {
                        z14 = false;
                        break;
                    }
                }
                if (z14) {
                    z10 = true;
                    break;
                }
                i25++;
            } else {
                z10 = false;
                break;
            }
        }
        if (z10 != this.u) {
            if (z10) {
                if (this.f2978p) {
                    if (this.f2982t == null) {
                        this.f2982t = new g();
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.f2982t);
                }
                this.u = true;
            } else {
                if (this.f2978p && this.f2982t != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.f2982t);
                }
                this.u = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.e.d(this);
        if (d5 == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i28 = paddingLeft + paddingRight;
        int i29 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (this.f2983v != null && e0.d.b(this)) {
            z12 = true;
        } else {
            z12 = false;
        }
        ArrayList arrayList2 = this.f2971a;
        int size3 = arrayList2.size();
        int i30 = suggestedMinimumWidth;
        int i31 = suggestedMinimumHeight;
        int i32 = 0;
        int i33 = 0;
        while (i33 < size3) {
            View view = (View) arrayList2.get(i33);
            int i34 = i32;
            if (view.getVisibility() == 8) {
                i17 = size3;
                arrayList = arrayList2;
                i20 = paddingLeft;
                i23 = paddingRight;
                i18 = d5;
                i32 = i34;
                z13 = false;
                i22 = i33;
            } else {
                f fVar = (f) view.getLayoutParams();
                int i35 = fVar.f2994e;
                if (i35 >= 0 && mode != 0) {
                    int h10 = h(i35);
                    i12 = i33;
                    int i36 = fVar.f2992c;
                    if (i36 == 0) {
                        i36 = 8388661;
                    }
                    int absoluteGravity = Gravity.getAbsoluteGravity(i36, d5) & 7;
                    i13 = i31;
                    if ((absoluteGravity == 3 && !z11) || (absoluteGravity == 5 && z11)) {
                        i14 = Math.max(0, (size - paddingRight) - h10);
                    } else if ((absoluteGravity == 5 && !z11) || (absoluteGravity == 3 && z11)) {
                        i14 = Math.max(0, h10 - paddingLeft);
                    }
                    if (!z12 && !e0.d.b(view)) {
                        int d10 = this.f2983v.d() + this.f2983v.c();
                        int b9 = this.f2983v.b() + this.f2983v.e();
                        i15 = View.MeasureSpec.makeMeasureSpec(size - d10, mode);
                        i16 = View.MeasureSpec.makeMeasureSpec(size2 - b9, mode2);
                    } else {
                        i15 = i10;
                        i16 = i11;
                    }
                    cVar = fVar.f2990a;
                    if (cVar == null) {
                        i22 = i12;
                        i20 = paddingLeft;
                        z13 = false;
                        i21 = i34;
                        int i37 = i13;
                        i23 = paddingRight;
                        i24 = i37;
                        i18 = d5;
                        i19 = i30;
                        i17 = size3;
                        arrayList = arrayList2;
                    } else {
                        i17 = size3;
                        arrayList = arrayList2;
                        i18 = d5;
                        z13 = false;
                        i19 = i30;
                        int i38 = i12;
                        i20 = paddingLeft;
                        i21 = i34;
                        i22 = i38;
                        int i39 = i13;
                        i23 = paddingRight;
                        i24 = i39;
                    }
                    measureChildWithMargins(view, i15, i14, i16, 0);
                    int max = Math.max(i19, view.getMeasuredWidth() + i28 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                    int max2 = Math.max(i24, view.getMeasuredHeight() + i29 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                    i30 = max;
                    i32 = View.combineMeasuredStates(i21, view.getMeasuredState());
                    i31 = max2;
                } else {
                    i12 = i33;
                    i13 = i31;
                }
                i14 = 0;
                if (!z12) {
                }
                i15 = i10;
                i16 = i11;
                cVar = fVar.f2990a;
                if (cVar == null) {
                }
                measureChildWithMargins(view, i15, i14, i16, 0);
                int max3 = Math.max(i19, view.getMeasuredWidth() + i28 + ((ViewGroup.MarginLayoutParams) fVar).leftMargin + ((ViewGroup.MarginLayoutParams) fVar).rightMargin);
                int max22 = Math.max(i24, view.getMeasuredHeight() + i29 + ((ViewGroup.MarginLayoutParams) fVar).topMargin + ((ViewGroup.MarginLayoutParams) fVar).bottomMargin);
                i30 = max3;
                i32 = View.combineMeasuredStates(i21, view.getMeasuredState());
                i31 = max22;
            }
            i33 = i22 + 1;
            paddingLeft = i20;
            paddingRight = i23;
            d5 = i18;
            size3 = i17;
            arrayList2 = arrayList;
        }
        int i40 = i32;
        setMeasuredDimension(View.resolveSizeAndState(i30, i10, (-16777216) & i40), View.resolveSizeAndState(i31, i11, i40 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0)) {
                    c cVar = fVar.f2990a;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f10, float f11) {
        c cVar;
        int childCount = getChildCount();
        boolean z10 = false;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.a(0) && (cVar = fVar.f2990a) != null) {
                    z10 |= cVar.n(view);
                }
            }
        }
        return z10;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
        o(view, i10, i11, iArr, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        k(view, i10, i11, i12, i13, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i10) {
        m(view, view2, i10, 0);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.f13459a);
        SparseArray<Parcelable> sparseArray = hVar.f3007c;
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c cVar = i(childAt).f2990a;
            if (id2 != -1 && cVar != null && (parcelable2 = sparseArray.get(id2)) != null) {
                cVar.s(childAt, parcelable2);
            }
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable t7;
        h hVar = new h(super.onSaveInstanceState());
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            int id2 = childAt.getId();
            c cVar = ((f) childAt.getLayoutParams()).f2990a;
            if (id2 != -1 && cVar != null && (t7 = cVar.t(childAt)) != null) {
                sparseArray.append(id2, t7);
            }
        }
        hVar.f3007c = sparseArray;
        return hVar;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i10) {
        return l(view, view2, i10, 0);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        n(view, 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0012, code lost:
    
        if (r3 != false) goto L8;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean w10;
        MotionEvent motionEvent2;
        int actionMasked = motionEvent.getActionMasked();
        if (this.f2980r == null) {
            z10 = t(motionEvent, 1);
        } else {
            z10 = false;
        }
        c cVar = ((f) this.f2980r.getLayoutParams()).f2990a;
        if (cVar != null) {
            w10 = cVar.w(this, this.f2980r, motionEvent);
            motionEvent2 = null;
            if (this.f2980r != null) {
                w10 |= super.onTouchEvent(motionEvent);
            } else if (z10) {
                long uptimeMillis = SystemClock.uptimeMillis();
                motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                super.onTouchEvent(motionEvent2);
            }
            if (motionEvent2 != null) {
                motionEvent2.recycle();
            }
            if (actionMasked != 1 || actionMasked == 3) {
                v(false);
            }
            return w10;
        }
        w10 = false;
        motionEvent2 = null;
        if (this.f2980r != null) {
        }
        if (motionEvent2 != null) {
        }
        if (actionMasked != 1) {
        }
        v(false);
        return w10;
    }

    public final boolean p(@NonNull View view, int i10, int i11) {
        u0.f fVar = F;
        Rect a10 = a();
        f(view, a10);
        try {
            return a10.contains(i10, i11);
        } finally {
            a10.setEmpty();
            fVar.a(a10);
        }
    }

    public final void q(int i10) {
        int i11;
        Rect rect;
        int i12;
        ArrayList arrayList;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int width;
        int i13;
        int i14;
        int i15;
        int height;
        int i16;
        int i17;
        int i18;
        int i19;
        f fVar;
        ArrayList arrayList2;
        int i20;
        Rect rect2;
        int i21;
        View view;
        u0.f fVar2;
        f fVar3;
        int i22;
        boolean z14;
        c cVar;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        int d5 = e0.e.d(this);
        ArrayList arrayList3 = this.f2971a;
        int size = arrayList3.size();
        Rect a10 = a();
        Rect a11 = a();
        Rect a12 = a();
        int i23 = i10;
        int i24 = 0;
        while (true) {
            u0.f fVar4 = F;
            if (i24 < size) {
                View view2 = (View) arrayList3.get(i24);
                f fVar5 = (f) view2.getLayoutParams();
                if (i23 == 0 && view2.getVisibility() == 8) {
                    arrayList = arrayList3;
                    i12 = size;
                    rect = a12;
                    i11 = i24;
                } else {
                    int i25 = 0;
                    while (i25 < i24) {
                        if (fVar5.f3000l == ((View) arrayList3.get(i25))) {
                            f fVar6 = (f) view2.getLayoutParams();
                            if (fVar6.f2999k != null) {
                                Rect a13 = a();
                                Rect a14 = a();
                                arrayList2 = arrayList3;
                                Rect a15 = a();
                                i19 = i25;
                                f(fVar6.f2999k, a13);
                                d(view2, a14, false);
                                int measuredWidth = view2.getMeasuredWidth();
                                i20 = size;
                                int measuredHeight = view2.getMeasuredHeight();
                                i21 = i24;
                                fVar = fVar5;
                                view = view2;
                                rect2 = a12;
                                fVar2 = fVar4;
                                g(d5, a13, a15, fVar6, measuredWidth, measuredHeight);
                                if (a15.left == a14.left && a15.top == a14.top) {
                                    fVar3 = fVar6;
                                    i22 = measuredWidth;
                                    z14 = false;
                                } else {
                                    fVar3 = fVar6;
                                    i22 = measuredWidth;
                                    z14 = true;
                                }
                                b(fVar3, a15, i22, measuredHeight);
                                int i26 = a15.left - a14.left;
                                int i27 = a15.top - a14.top;
                                if (i26 != 0) {
                                    WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                                    view.offsetLeftAndRight(i26);
                                }
                                if (i27 != 0) {
                                    WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                                    view.offsetTopAndBottom(i27);
                                }
                                if (z14 && (cVar = fVar3.f2990a) != null) {
                                    cVar.h(this, view, fVar3.f2999k);
                                }
                                a13.setEmpty();
                                fVar2.a(a13);
                                a14.setEmpty();
                                fVar2.a(a14);
                                a15.setEmpty();
                                fVar2.a(a15);
                                i25 = i19 + 1;
                                fVar4 = fVar2;
                                view2 = view;
                                arrayList3 = arrayList2;
                                size = i20;
                                i24 = i21;
                                fVar5 = fVar;
                                a12 = rect2;
                            }
                        }
                        i19 = i25;
                        fVar = fVar5;
                        arrayList2 = arrayList3;
                        i20 = size;
                        rect2 = a12;
                        i21 = i24;
                        view = view2;
                        fVar2 = fVar4;
                        i25 = i19 + 1;
                        fVar4 = fVar2;
                        view2 = view;
                        arrayList3 = arrayList2;
                        size = i20;
                        i24 = i21;
                        fVar5 = fVar;
                        a12 = rect2;
                    }
                    f fVar7 = fVar5;
                    ArrayList arrayList4 = arrayList3;
                    int i28 = size;
                    Rect rect3 = a12;
                    i11 = i24;
                    View view3 = view2;
                    u0.f fVar8 = fVar4;
                    d(view3, a11, true);
                    if (fVar7.f2996g != 0 && !a11.isEmpty()) {
                        int absoluteGravity = Gravity.getAbsoluteGravity(fVar7.f2996g, d5);
                        int i29 = absoluteGravity & 112;
                        if (i29 != 48) {
                            if (i29 == 80) {
                                a10.bottom = Math.max(a10.bottom, getHeight() - a11.top);
                            }
                        } else {
                            a10.top = Math.max(a10.top, a11.bottom);
                        }
                        int i30 = absoluteGravity & 7;
                        if (i30 != 3) {
                            if (i30 == 5) {
                                a10.right = Math.max(a10.right, getWidth() - a11.left);
                            }
                        } else {
                            a10.left = Math.max(a10.left, a11.right);
                        }
                    }
                    if (fVar7.h != 0 && view3.getVisibility() == 0) {
                        WeakHashMap<View, p0> weakHashMap4 = e0.f32846a;
                        if (e0.g.c(view3) && view3.getWidth() > 0 && view3.getHeight() > 0) {
                            f fVar9 = (f) view3.getLayoutParams();
                            c cVar2 = fVar9.f2990a;
                            Rect a16 = a();
                            Rect a17 = a();
                            a17.set(view3.getLeft(), view3.getTop(), view3.getRight(), view3.getBottom());
                            if (cVar2 != null && cVar2.e(view3, a16)) {
                                if (!a17.contains(a16)) {
                                    throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + a16.toShortString() + " | Bounds:" + a17.toShortString());
                                }
                            } else {
                                a16.set(a17);
                            }
                            a17.setEmpty();
                            fVar8.a(a17);
                            if (a16.isEmpty()) {
                                a16.setEmpty();
                                fVar8.a(a16);
                            } else {
                                int absoluteGravity2 = Gravity.getAbsoluteGravity(fVar9.h, d5);
                                if ((absoluteGravity2 & 48) == 48 && (i17 = (a16.top - ((ViewGroup.MarginLayoutParams) fVar9).topMargin) - fVar9.f2998j) < (i18 = a10.top)) {
                                    x(view3, i18 - i17);
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - a16.bottom) - ((ViewGroup.MarginLayoutParams) fVar9).bottomMargin) + fVar9.f2998j) < (i16 = a10.bottom)) {
                                    x(view3, height - i16);
                                    z11 = true;
                                }
                                if (!z11) {
                                    x(view3, 0);
                                }
                                if ((absoluteGravity2 & 3) == 3 && (i14 = (a16.left - ((ViewGroup.MarginLayoutParams) fVar9).leftMargin) - fVar9.f2997i) < (i15 = a10.left)) {
                                    w(view3, i15 - i14);
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if ((absoluteGravity2 & 5) == 5 && (width = ((getWidth() - a16.right) - ((ViewGroup.MarginLayoutParams) fVar9).rightMargin) + fVar9.f2997i) < (i13 = a10.right)) {
                                    w(view3, width - i13);
                                    z13 = true;
                                } else {
                                    z13 = z12;
                                }
                                if (!z13) {
                                    w(view3, 0);
                                }
                                a16.setEmpty();
                                fVar8.a(a16);
                            }
                        }
                    }
                    if (i10 != 2) {
                        rect = rect3;
                        rect.set(((f) view3.getLayoutParams()).f3005q);
                        if (rect.equals(a11)) {
                            arrayList = arrayList4;
                            i12 = i28;
                            i23 = i10;
                        } else {
                            ((f) view3.getLayoutParams()).f3005q.set(a11);
                        }
                    } else {
                        rect = rect3;
                    }
                    int i31 = i11 + 1;
                    i12 = i28;
                    while (true) {
                        arrayList = arrayList4;
                        if (i31 >= i12) {
                            break;
                        }
                        View view4 = (View) arrayList.get(i31);
                        f fVar10 = (f) view4.getLayoutParams();
                        c cVar3 = fVar10.f2990a;
                        if (cVar3 != null && cVar3.f(this, view4, view3)) {
                            if (i10 == 0 && fVar10.f3004p) {
                                fVar10.f3004p = false;
                            } else {
                                if (i10 != 2) {
                                    z10 = cVar3.h(this, view4, view3);
                                } else {
                                    cVar3.i(this, view4, view3);
                                    z10 = true;
                                }
                                if (i10 == 1) {
                                    fVar10.f3004p = z10;
                                }
                            }
                        }
                        i31++;
                        arrayList4 = arrayList;
                    }
                    i23 = i10;
                }
                i24 = i11 + 1;
                a12 = rect;
                size = i12;
                arrayList3 = arrayList;
            } else {
                Rect rect4 = a12;
                a10.setEmpty();
                fVar4.a(a10);
                a11.setEmpty();
                fVar4.a(a11);
                rect4.setEmpty();
                fVar4.a(rect4);
                return;
            }
        }
    }

    public final void r(@NonNull View view, int i10) {
        boolean z10;
        Rect a10;
        Rect a11;
        f fVar = (f) view.getLayoutParams();
        View view2 = fVar.f2999k;
        int i11 = 0;
        if (view2 == null && fVar.f2995f != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            u0.f fVar2 = F;
            if (view2 != null) {
                a10 = a();
                a11 = a();
                try {
                    f(view2, a10);
                    f fVar3 = (f) view.getLayoutParams();
                    int measuredWidth = view.getMeasuredWidth();
                    int measuredHeight = view.getMeasuredHeight();
                    g(i10, a10, a11, fVar3, measuredWidth, measuredHeight);
                    b(fVar3, a11, measuredWidth, measuredHeight);
                    view.layout(a11.left, a11.top, a11.right, a11.bottom);
                    return;
                } finally {
                    a10.setEmpty();
                    fVar2.a(a10);
                    a11.setEmpty();
                    fVar2.a(a11);
                }
            }
            int i12 = fVar.f2994e;
            if (i12 >= 0) {
                f fVar4 = (f) view.getLayoutParams();
                int i13 = fVar4.f2992c;
                if (i13 == 0) {
                    i13 = 8388661;
                }
                int absoluteGravity = Gravity.getAbsoluteGravity(i13, i10);
                int i14 = absoluteGravity & 7;
                int i15 = absoluteGravity & 112;
                int width = getWidth();
                int height = getHeight();
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i10 == 1) {
                    i12 = width - i12;
                }
                int h10 = h(i12) - measuredWidth2;
                if (i14 != 1) {
                    if (i14 == 5) {
                        h10 += measuredWidth2;
                    }
                } else {
                    h10 += measuredWidth2 / 2;
                }
                if (i15 != 16) {
                    if (i15 == 80) {
                        i11 = measuredHeight2 + 0;
                    }
                } else {
                    i11 = 0 + (measuredHeight2 / 2);
                }
                int max = Math.max(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar4).leftMargin, Math.min(h10, ((width - getPaddingRight()) - measuredWidth2) - ((ViewGroup.MarginLayoutParams) fVar4).rightMargin));
                int max2 = Math.max(getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar4).topMargin, Math.min(i11, ((height - getPaddingBottom()) - measuredHeight2) - ((ViewGroup.MarginLayoutParams) fVar4).bottomMargin));
                view.layout(max, max2, measuredWidth2 + max, measuredHeight2 + max2);
                return;
            }
            f fVar5 = (f) view.getLayoutParams();
            a10 = a();
            a10.set(getPaddingLeft() + ((ViewGroup.MarginLayoutParams) fVar5).leftMargin, getPaddingTop() + ((ViewGroup.MarginLayoutParams) fVar5).topMargin, (getWidth() - getPaddingRight()) - ((ViewGroup.MarginLayoutParams) fVar5).rightMargin, (getHeight() - getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) fVar5).bottomMargin);
            if (this.f2983v != null) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.d.b(this) && !e0.d.b(view)) {
                    a10.left = this.f2983v.c() + a10.left;
                    a10.top = this.f2983v.e() + a10.top;
                    a10.right -= this.f2983v.d();
                    a10.bottom -= this.f2983v.b();
                }
            }
            a11 = a();
            int i16 = fVar5.f2992c;
            if ((i16 & 7) == 0) {
                i16 |= 8388611;
            }
            if ((i16 & 112) == 0) {
                i16 |= 48;
            }
            v0.e.b(i16, view.getMeasuredWidth(), view.getMeasuredHeight(), a10, a11, i10);
            view.layout(a11.left, a11.top, a11.right, a11.bottom);
            return;
        }
        throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        c cVar = ((f) view.getLayoutParams()).f2990a;
        if (cVar != null && cVar.r(this, view, rect, z10)) {
            return true;
        }
        return super.requestChildRectangleOnScreen(view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        super.requestDisallowInterceptTouchEvent(z10);
        if (z10 && !this.f2977i) {
            v(false);
            this.f2977i = true;
        }
    }

    public final void s(View view, int i10, int i11, int i12) {
        measureChildWithMargins(view, i10, i11, i12, 0);
    }

    @Override // android.view.View
    public void setFitsSystemWindows(boolean z10) {
        super.setFitsSystemWindows(z10);
        y();
    }

    @Override // android.view.ViewGroup
    public void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.f2986y = onHierarchyChangeListener;
    }

    public void setStatusBarBackground(Drawable drawable) {
        boolean z10;
        Drawable drawable2 = this.f2985x;
        if (drawable2 != drawable) {
            Drawable drawable3 = null;
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            if (drawable != null) {
                drawable3 = drawable.mutate();
            }
            this.f2985x = drawable3;
            if (drawable3 != null) {
                if (drawable3.isStateful()) {
                    this.f2985x.setState(getDrawableState());
                }
                Drawable drawable4 = this.f2985x;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                a.c.b(drawable4, e0.e.d(this));
                Drawable drawable5 = this.f2985x;
                if (getVisibility() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                drawable5.setVisible(z10, false);
                this.f2985x.setCallback(this);
            }
            WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
            e0.d.k(this);
        }
    }

    public void setStatusBarBackgroundColor(int i10) {
        setStatusBarBackground(new ColorDrawable(i10));
    }

    public void setStatusBarBackgroundResource(int i10) {
        Drawable drawable;
        if (i10 != 0) {
            drawable = j0.a.getDrawable(getContext(), i10);
        } else {
            drawable = null;
        }
        setStatusBarBackground(drawable);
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
        Drawable drawable = this.f2985x;
        if (drawable != null && drawable.isVisible() != z10) {
            this.f2985x.setVisible(z10, false);
        }
    }

    public final boolean t(MotionEvent motionEvent, int i10) {
        boolean z10;
        int i11;
        int actionMasked = motionEvent.getActionMasked();
        ArrayList arrayList = this.f2973c;
        arrayList.clear();
        boolean isChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i12 = childCount - 1; i12 >= 0; i12--) {
            if (isChildrenDrawingOrderEnabled) {
                i11 = getChildDrawingOrder(childCount, i12);
            } else {
                i11 = i12;
            }
            arrayList.add(getChildAt(i11));
        }
        i iVar = E;
        if (iVar != null) {
            Collections.sort(arrayList, iVar);
        }
        int size = arrayList.size();
        MotionEvent motionEvent2 = null;
        boolean z11 = false;
        boolean z12 = false;
        for (int i13 = 0; i13 < size; i13++) {
            View view = (View) arrayList.get(i13);
            f fVar = (f) view.getLayoutParams();
            c cVar = fVar.f2990a;
            if ((z11 || z12) && actionMasked != 0) {
                if (cVar != null) {
                    if (motionEvent2 == null) {
                        long uptimeMillis = SystemClock.uptimeMillis();
                        motionEvent2 = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    if (i10 != 0) {
                        if (i10 == 1) {
                            cVar.w(this, view, motionEvent2);
                        }
                    } else {
                        cVar.k(this, view, motionEvent2);
                    }
                }
            } else {
                if (!z11 && cVar != null) {
                    if (i10 != 0) {
                        if (i10 == 1) {
                            z11 = cVar.w(this, view, motionEvent);
                        }
                    } else {
                        z11 = cVar.k(this, view, motionEvent);
                    }
                    if (z11) {
                        this.f2980r = view;
                    }
                }
                if (fVar.f2990a == null) {
                    fVar.f3001m = false;
                }
                boolean z13 = fVar.f3001m;
                if (z13) {
                    z10 = true;
                } else {
                    z10 = z13 | false;
                    fVar.f3001m = z10;
                }
                if (z10 && !z13) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z10 && !z12) {
                    break;
                }
            }
        }
        arrayList.clear();
        return z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x014e, code lost:
    
        throw new java.lang.IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0071, code lost:
    
        if (r12 != false) goto L58;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u() {
        u0.e eVar;
        boolean z10;
        boolean z11;
        boolean z12;
        c cVar;
        ArrayList arrayList = this.f2971a;
        arrayList.clear();
        f0.a<View> aVar = this.f2972b;
        w.h<T, ArrayList<T>> hVar = aVar.f13453b;
        int i10 = hVar.f33700c;
        int i11 = 0;
        while (true) {
            eVar = aVar.f13452a;
            if (i11 >= i10) {
                break;
            }
            ArrayList arrayList2 = (ArrayList) hVar.o(i11);
            if (arrayList2 != null) {
                arrayList2.clear();
                eVar.a(arrayList2);
            }
            i11++;
        }
        hVar.clear();
        int childCount = getChildCount();
        int i12 = 0;
        loop1: while (true) {
            w.h<T, ArrayList<T>> hVar2 = aVar.f13453b;
            if (i12 < childCount) {
                View childAt = getChildAt(i12);
                f i13 = i(childAt);
                int i14 = i13.f2995f;
                if (i14 == -1) {
                    i13.f3000l = null;
                    i13.f2999k = null;
                } else {
                    View view = i13.f2999k;
                    if (view != null) {
                        if (view.getId() == i14) {
                            View view2 = i13.f2999k;
                            for (ViewParent parent = view2.getParent(); parent != this; parent = parent.getParent()) {
                                if (parent != null && parent != childAt) {
                                    if (parent instanceof View) {
                                        view2 = parent;
                                    }
                                } else {
                                    i13.f3000l = null;
                                    i13.f2999k = null;
                                }
                            }
                            i13.f3000l = view2;
                            z10 = true;
                        }
                        z10 = false;
                        break;
                    }
                    View findViewById = findViewById(i14);
                    i13.f2999k = findViewById;
                    if (findViewById != null) {
                        if (findViewById == this) {
                            if (isInEditMode()) {
                                i13.f3000l = null;
                                i13.f2999k = null;
                            } else {
                                throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                            }
                        } else {
                            for (ViewParent parent2 = findViewById.getParent(); parent2 != this && parent2 != null; parent2 = parent2.getParent()) {
                                if (parent2 == childAt) {
                                    if (isInEditMode()) {
                                        i13.f3000l = null;
                                        i13.f2999k = null;
                                    } else {
                                        throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                                    }
                                } else {
                                    if (parent2 instanceof View) {
                                        findViewById = parent2;
                                    }
                                }
                            }
                            i13.f3000l = findViewById;
                        }
                    } else if (isInEditMode()) {
                        i13.f3000l = null;
                        i13.f2999k = null;
                    } else {
                        throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(i14) + " to anchor view " + childAt);
                    }
                }
                if (!hVar2.containsKey(childAt)) {
                    hVar2.put(childAt, null);
                }
                for (int i15 = 0; i15 < childCount; i15++) {
                    if (i15 != i12) {
                        View childAt2 = getChildAt(i15);
                        if (childAt2 != i13.f3000l) {
                            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                            int d5 = e0.e.d(this);
                            int absoluteGravity = Gravity.getAbsoluteGravity(((f) childAt2.getLayoutParams()).f2996g, d5);
                            if (absoluteGravity != 0 && (Gravity.getAbsoluteGravity(i13.h, d5) & absoluteGravity) == absoluteGravity) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (!z12 && ((cVar = i13.f2990a) == null || !cVar.f(this, childAt, childAt2))) {
                                z11 = false;
                                if (z11) {
                                    if (!hVar2.containsKey(childAt2) && !hVar2.containsKey(childAt2)) {
                                        hVar2.put(childAt2, null);
                                    }
                                    if (!hVar2.containsKey(childAt2) || !hVar2.containsKey(childAt)) {
                                        break loop1;
                                    }
                                    ArrayList arrayList3 = (ArrayList) hVar2.getOrDefault(childAt2, null);
                                    if (arrayList3 == null) {
                                        arrayList3 = (ArrayList) eVar.b();
                                        if (arrayList3 == null) {
                                            arrayList3 = new ArrayList();
                                        }
                                        hVar2.put(childAt2, arrayList3);
                                    }
                                    arrayList3.add(childAt);
                                } else {
                                    continue;
                                }
                            }
                        }
                        z11 = true;
                        if (z11) {
                        }
                    }
                }
                i12++;
            } else {
                ArrayList<T> arrayList4 = aVar.f13454c;
                arrayList4.clear();
                HashSet<T> hashSet = aVar.f13455d;
                hashSet.clear();
                int i16 = hVar2.f33700c;
                for (int i17 = 0; i17 < i16; i17++) {
                    aVar.a(hVar2.k(i17), arrayList4, hashSet);
                }
                arrayList.addAll(arrayList4);
                Collections.reverse(arrayList);
                return;
            }
        }
    }

    public final void v(boolean z10) {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            c cVar = ((f) childAt.getLayoutParams()).f2990a;
            if (cVar != null) {
                long uptimeMillis = SystemClock.uptimeMillis();
                MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                if (z10) {
                    cVar.k(this, childAt, obtain);
                } else {
                    cVar.w(this, childAt, obtain);
                }
                obtain.recycle();
            }
        }
        for (int i11 = 0; i11 < childCount; i11++) {
            ((f) getChildAt(i11).getLayoutParams()).f3001m = false;
        }
        this.f2980r = null;
        this.f2977i = false;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f2985x) {
            return false;
        }
        return true;
    }

    public final void y() {
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.b(this)) {
            if (this.f2987z == null) {
                this.f2987z = new a();
            }
            e0.i.u(this, this.f2987z);
            setSystemUiVisibility(1280);
            return;
        }
        e0.i.u(this, null);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof f) {
            return new f((f) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new f((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new f(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class h extends f1.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public SparseArray<Parcelable> f3007c;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<h> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new h[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }
        }

        public h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            int readInt = parcel.readInt();
            int[] iArr = new int[readInt];
            parcel.readIntArray(iArr);
            Parcelable[] readParcelableArray = parcel.readParcelableArray(classLoader);
            this.f3007c = new SparseArray<>(readInt);
            for (int i10 = 0; i10 < readInt; i10++) {
                this.f3007c.append(iArr[i10], readParcelableArray[i10]);
            }
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            int i11;
            parcel.writeParcelable(this.f13459a, i10);
            SparseArray<Parcelable> sparseArray = this.f3007c;
            if (sparseArray != null) {
                i11 = sparseArray.size();
            } else {
                i11 = 0;
            }
            parcel.writeInt(i11);
            int[] iArr = new int[i11];
            Parcelable[] parcelableArr = new Parcelable[i11];
            for (int i12 = 0; i12 < i11; i12++) {
                iArr[i12] = this.f3007c.keyAt(i12);
                parcelableArr[i12] = this.f3007c.valueAt(i12);
            }
            parcel.writeIntArray(iArr);
            parcel.writeParcelableArray(parcelableArr, i10);
        }

        public h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public c f2990a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f2991b;

        /* renamed from: c, reason: collision with root package name */
        public final int f2992c;

        /* renamed from: d, reason: collision with root package name */
        public int f2993d;

        /* renamed from: e, reason: collision with root package name */
        public final int f2994e;

        /* renamed from: f, reason: collision with root package name */
        public final int f2995f;

        /* renamed from: g, reason: collision with root package name */
        public int f2996g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f2997i;

        /* renamed from: j, reason: collision with root package name */
        public int f2998j;

        /* renamed from: k, reason: collision with root package name */
        public View f2999k;

        /* renamed from: l, reason: collision with root package name */
        public View f3000l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f3001m;

        /* renamed from: n, reason: collision with root package name */
        public boolean f3002n;

        /* renamed from: o, reason: collision with root package name */
        public boolean f3003o;

        /* renamed from: p, reason: collision with root package name */
        public boolean f3004p;

        /* renamed from: q, reason: collision with root package name */
        public final Rect f3005q;

        public f() {
            super(-2, -2);
            this.f2991b = false;
            this.f2992c = 0;
            this.f2993d = 0;
            this.f2994e = -1;
            this.f2995f = -1;
            this.f2996g = 0;
            this.h = 0;
            this.f3005q = new Rect();
        }

        public final boolean a(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    return false;
                }
                return this.f3003o;
            }
            return this.f3002n;
        }

        public final void b(c cVar) {
            c cVar2 = this.f2990a;
            if (cVar2 != cVar) {
                if (cVar2 != null) {
                    cVar2.j();
                }
                this.f2990a = cVar;
                this.f2991b = true;
                if (cVar != null) {
                    cVar.g(this);
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public f(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            c newInstance;
            this.f2991b = false;
            this.f2992c = 0;
            this.f2993d = 0;
            this.f2994e = -1;
            this.f2995f = -1;
            this.f2996g = 0;
            this.h = 0;
            this.f3005q = new Rect();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, aj.t.f1120f);
            this.f2992c = obtainStyledAttributes.getInteger(0, 0);
            this.f2995f = obtainStyledAttributes.getResourceId(1, -1);
            this.f2993d = obtainStyledAttributes.getInteger(2, 0);
            this.f2994e = obtainStyledAttributes.getInteger(6, -1);
            this.f2996g = obtainStyledAttributes.getInt(5, 0);
            this.h = obtainStyledAttributes.getInt(4, 0);
            boolean hasValue = obtainStyledAttributes.hasValue(3);
            this.f2991b = hasValue;
            if (hasValue) {
                String string = obtainStyledAttributes.getString(3);
                String str = CoordinatorLayout.B;
                if (TextUtils.isEmpty(string)) {
                    newInstance = null;
                } else {
                    if (string.startsWith(".")) {
                        string = context.getPackageName() + string;
                    } else if (string.indexOf(46) < 0) {
                        String str2 = CoordinatorLayout.B;
                        if (!TextUtils.isEmpty(str2)) {
                            string = str2 + '.' + string;
                        }
                    }
                    try {
                        ThreadLocal<Map<String, Constructor<c>>> threadLocal = CoordinatorLayout.D;
                        Map<String, Constructor<c>> map = threadLocal.get();
                        if (map == null) {
                            map = new HashMap<>();
                            threadLocal.set(map);
                        }
                        Constructor<c> constructor = map.get(string);
                        if (constructor == null) {
                            constructor = Class.forName(string, false, context.getClassLoader()).getConstructor(CoordinatorLayout.C);
                            constructor.setAccessible(true);
                            map.put(string, constructor);
                        }
                        newInstance = constructor.newInstance(context, attributeSet);
                    } catch (Exception e10) {
                        throw new RuntimeException(a0.a.k("Could not inflate Behavior subclass ", string), e10);
                    }
                }
                this.f2990a = newInstance;
            }
            obtainStyledAttributes.recycle();
            c cVar = this.f2990a;
            if (cVar != null) {
                cVar.g(this);
            }
        }

        public f(f fVar) {
            super((ViewGroup.MarginLayoutParams) fVar);
            this.f2991b = false;
            this.f2992c = 0;
            this.f2993d = 0;
            this.f2994e = -1;
            this.f2995f = -1;
            this.f2996g = 0;
            this.h = 0;
            this.f3005q = new Rect();
        }

        public f(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f2991b = false;
            this.f2992c = 0;
            this.f2993d = 0;
            this.f2994e = -1;
            this.f2995f = -1;
            this.f2996g = 0;
            this.h = 0;
            this.f3005q = new Rect();
        }

        public f(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f2991b = false;
            this.f2992c = 0;
            this.f2993d = 0;
            this.f2994e = -1;
            this.f2995f = -1;
            this.f2996g = 0;
            this.h = 0;
            this.f3005q = new Rect();
        }
    }
}
