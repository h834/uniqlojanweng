package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.annotation.NonNull;
import com.facebook.stetho.websocket.CloseCodes;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* renamed from: h0, reason: collision with root package name */
    public static final int[] f5869h0 = {R.attr.layout_gravity};

    /* renamed from: i0, reason: collision with root package name */
    public static final a f5870i0 = new a();

    /* renamed from: j0, reason: collision with root package name */
    public static final b f5871j0 = new b();
    public int A;
    public boolean B;
    public boolean C;
    public boolean D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public int J;
    public float K;
    public float L;
    public float M;
    public float N;
    public int O;
    public VelocityTracker P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public EdgeEffect U;
    public EdgeEffect V;
    public boolean W;

    /* renamed from: a, reason: collision with root package name */
    public int f5872a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f5873a0;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList<e> f5874b;

    /* renamed from: b0, reason: collision with root package name */
    public int f5875b0;

    /* renamed from: c, reason: collision with root package name */
    public final e f5876c;

    /* renamed from: c0, reason: collision with root package name */
    public ArrayList f5877c0;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f5878d;

    /* renamed from: d0, reason: collision with root package name */
    public i f5879d0;

    /* renamed from: e, reason: collision with root package name */
    public c5.a f5880e;
    public ArrayList e0;

    /* renamed from: f, reason: collision with root package name */
    public int f5881f;

    /* renamed from: f0, reason: collision with root package name */
    public final c f5882f0;
    public int g0;

    /* renamed from: i, reason: collision with root package name */
    public int f5883i;

    /* renamed from: p, reason: collision with root package name */
    public Parcelable f5884p;

    /* renamed from: q, reason: collision with root package name */
    public ClassLoader f5885q;

    /* renamed from: r, reason: collision with root package name */
    public Scroller f5886r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f5887s;

    /* renamed from: t, reason: collision with root package name */
    public j f5888t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public Drawable f5889v;

    /* renamed from: w, reason: collision with root package name */
    public int f5890w;

    /* renamed from: x, reason: collision with root package name */
    public int f5891x;

    /* renamed from: y, reason: collision with root package name */
    public float f5892y;

    /* renamed from: z, reason: collision with root package name */
    public float f5893z;

    /* loaded from: classes.dex */
    public static class a implements Comparator<e> {
        @Override // java.util.Comparator
        public final int compare(e eVar, e eVar2) {
            return eVar.f5896b - eVar2.f5896b;
        }
    }

    /* loaded from: classes.dex */
    public static class b implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ViewPager viewPager = ViewPager.this;
            viewPager.setScrollState(0);
            viewPager.q();
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface d {
    }

    /* loaded from: classes.dex */
    public static class e {

        /* renamed from: a, reason: collision with root package name */
        public Object f5895a;

        /* renamed from: b, reason: collision with root package name */
        public int f5896b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f5897c;

        /* renamed from: d, reason: collision with root package name */
        public float f5898d;

        /* renamed from: e, reason: collision with root package name */
        public float f5899e;
    }

    /* loaded from: classes.dex */
    public class g extends v0.a {
        public g() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0017, code lost:
        
            if (r0.c() > 1) goto L8;
         */
        @Override // v0.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c(View view, AccessibilityEvent accessibilityEvent) {
            boolean z10;
            c5.a aVar;
            super.c(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            c5.a aVar2 = viewPager.f5880e;
            if (aVar2 != null) {
                z10 = true;
            }
            z10 = false;
            accessibilityEvent.setScrollable(z10);
            if (accessibilityEvent.getEventType() == 4096 && (aVar = viewPager.f5880e) != null) {
                accessibilityEvent.setItemCount(aVar.c());
                accessibilityEvent.setFromIndex(viewPager.f5881f);
                accessibilityEvent.setToIndex(viewPager.f5881f);
            }
        }

        @Override // v0.a
        public final void d(w0.f fVar, View view) {
            boolean z10;
            this.f32828a.onInitializeAccessibilityNodeInfo(view, fVar.f33709a);
            fVar.i(ViewPager.class.getName());
            ViewPager viewPager = ViewPager.this;
            c5.a aVar = viewPager.f5880e;
            if (aVar != null && aVar.c() > 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            fVar.k(z10);
            if (viewPager.canScrollHorizontally(1)) {
                fVar.a(4096);
            }
            if (viewPager.canScrollHorizontally(-1)) {
                fVar.a(8192);
            }
        }

        @Override // v0.a
        public final boolean g(View view, int i10, Bundle bundle) {
            if (super.g(view, i10, bundle)) {
                return true;
            }
            ViewPager viewPager = ViewPager.this;
            if (i10 != 4096) {
                if (i10 != 8192 || !viewPager.canScrollHorizontally(-1)) {
                    return false;
                }
                viewPager.setCurrentItem(viewPager.f5881f - 1);
                return true;
            }
            if (!viewPager.canScrollHorizontally(1)) {
                return false;
            }
            viewPager.setCurrentItem(viewPager.f5881f + 1);
            return true;
        }
    }

    /* loaded from: classes.dex */
    public interface h {
        void a(@NonNull ViewPager viewPager, c5.a aVar);
    }

    /* loaded from: classes.dex */
    public interface i {
        void a(int i10);

        void i(float f10, int i10, int i11);

        void k(int i10);
    }

    /* loaded from: classes.dex */
    public class j extends DataSetObserver {
        public j() {
        }

        @Override // android.database.DataSetObserver
        public final void onChanged() {
            ViewPager.this.f();
        }

        @Override // android.database.DataSetObserver
        public final void onInvalidated() {
            ViewPager.this.f();
        }
    }

    /* loaded from: classes.dex */
    public static class k extends f1.a {
        public static final Parcelable.Creator<k> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public int f5906c;

        /* renamed from: d, reason: collision with root package name */
        public Parcelable f5907d;

        /* renamed from: e, reason: collision with root package name */
        public final ClassLoader f5908e;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<k> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final k createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new k(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new k[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new k(parcel, null);
            }
        }

        public k(@NonNull Parcelable parcelable) {
            super(parcelable);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("FragmentPager.SavedState{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" position=");
            return a0.f.k(sb2, this.f5906c, "}");
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f5906c);
            parcel.writeParcelable(this.f5907d, i10);
        }

        public k(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? k.class.getClassLoader() : classLoader;
            this.f5906c = parcel.readInt();
            this.f5907d = parcel.readParcelable(classLoader);
            this.f5908e = classLoader;
        }
    }

    public ViewPager(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5874b = new ArrayList<>();
        this.f5876c = new e();
        this.f5878d = new Rect();
        this.f5883i = -1;
        this.f5884p = null;
        this.f5885q = null;
        this.f5892y = -3.4028235E38f;
        this.f5893z = Float.MAX_VALUE;
        this.E = 1;
        this.O = -1;
        this.W = true;
        this.f5882f0 = new c();
        this.g0 = 0;
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context2 = getContext();
        this.f5886r = new Scroller(context2, f5871j0);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context2);
        float f10 = context2.getResources().getDisplayMetrics().density;
        this.J = viewConfiguration.getScaledPagingTouchSlop();
        this.Q = (int) (400.0f * f10);
        this.R = viewConfiguration.getScaledMaximumFlingVelocity();
        this.U = new EdgeEffect(context2);
        this.V = new EdgeEffect(context2);
        this.S = (int) (25.0f * f10);
        this.T = (int) (2.0f * f10);
        this.H = (int) (f10 * 16.0f);
        e0.m(this, new g());
        if (e0.d.c(this) == 0) {
            e0.d.s(this, 1);
        }
        e0.i.u(this, new c5.b(this));
    }

    public static boolean d(int i10, int i11, int i12, View view, boolean z10) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && d(i10, i14 - childAt.getLeft(), i13 - childAt.getTop(), childAt, true)) {
                    return true;
                }
            }
        }
        if (z10 && view.canScrollHorizontally(-i10)) {
            return true;
        }
        return false;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z10) {
        if (this.C != z10) {
            this.C = z10;
        }
    }

    public final e a(int i10, int i11) {
        e eVar = new e();
        eVar.f5896b = i10;
        eVar.f5895a = this.f5880e.f(this, i10);
        this.f5880e.getClass();
        eVar.f5898d = 1.0f;
        ArrayList<e> arrayList = this.f5874b;
        if (i11 >= 0 && i11 < arrayList.size()) {
            arrayList.add(i11, eVar);
        } else {
            arrayList.add(eVar);
        }
        return eVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        e i12;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                View childAt = getChildAt(i13);
                if (childAt.getVisibility() == 0 && (i12 = i(childAt)) != null && i12.f5896b == this.f5881f) {
                    childAt.addFocusables(arrayList, i10, i11);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i11 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList<View> arrayList) {
        e i10;
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (i10 = i(childAt)) != null && i10.f5896b == this.f5881f) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        boolean z10;
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        f fVar = (f) layoutParams;
        boolean z11 = fVar.f5900a;
        if (view.getClass().getAnnotation(d.class) != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        fVar.f5900a = z12;
        if (this.B) {
            if (!z12) {
                fVar.f5903d = true;
                addViewInLayout(view, i10, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i10, layoutParams);
    }

    public final void b(@NonNull i iVar) {
        if (this.f5877c0 == null) {
            this.f5877c0 = new ArrayList();
        }
        this.f5877c0.add(iVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(int i10) {
        View findNextFocus;
        int i11;
        boolean requestFocus;
        boolean z10;
        View findFocus = findFocus();
        boolean z11 = true;
        boolean z12 = false;
        if (findFocus != this) {
            if (findFocus != null) {
                ViewParent parent = findFocus.getParent();
                while (true) {
                    if (parent instanceof ViewGroup) {
                        if (parent == this) {
                            z10 = true;
                            break;
                        }
                        parent = parent.getParent();
                    } else {
                        z10 = false;
                        break;
                    }
                }
                if (!z10) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(findFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = findFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb2.append(" => ");
                        sb2.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb2.toString());
                }
            }
            findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
            if (findNextFocus == null && findNextFocus != findFocus) {
                Rect rect = this.f5878d;
                if (i10 == 17) {
                    int i12 = h(findNextFocus, rect).left;
                    int i13 = h(findFocus, rect).left;
                    if (findFocus != null && i12 >= i13) {
                        int i14 = this.f5881f;
                        if (i14 > 0) {
                            v(i14 - 1, true);
                            z12 = z11;
                        }
                        z11 = false;
                        z12 = z11;
                    } else {
                        requestFocus = findNextFocus.requestFocus();
                    }
                } else if (i10 == 66) {
                    int i15 = h(findNextFocus, rect).left;
                    int i16 = h(findFocus, rect).left;
                    if (findFocus != null && i15 <= i16) {
                        requestFocus = n();
                    } else {
                        requestFocus = findNextFocus.requestFocus();
                    }
                }
                z12 = requestFocus;
            } else if (i10 == 17 && i10 != 1) {
                if (i10 == 66 || i10 == 2) {
                    z12 = n();
                }
            } else {
                i11 = this.f5881f;
                if (i11 > 0) {
                    v(i11 - 1, true);
                    z12 = z11;
                }
                z11 = false;
                z12 = z11;
            }
            if (z12) {
                playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i10));
            }
            return z12;
        }
        findFocus = null;
        findNextFocus = FocusFinder.getInstance().findNextFocus(this, findFocus, i10);
        if (findNextFocus == null) {
        }
        if (i10 == 17) {
        }
        i11 = this.f5881f;
        if (i11 > 0) {
        }
        z11 = false;
        z12 = z11;
        if (z12) {
        }
        return z12;
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        if (this.f5880e == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i10 < 0) {
            if (scrollX <= ((int) (clientWidth * this.f5892y))) {
                return false;
            }
            return true;
        }
        if (i10 <= 0 || scrollX >= ((int) (clientWidth * this.f5893z))) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof f) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void computeScroll() {
        this.f5887s = true;
        if (!this.f5886r.isFinished() && this.f5886r.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.f5886r.getCurrX();
            int currY = this.f5886r.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!o(currX)) {
                    this.f5886r.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
            return;
        }
        e(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z10;
        if (super.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 21) {
                if (keyCode != 22) {
                    if (keyCode == 61) {
                        if (keyEvent.hasNoModifiers()) {
                            z10 = c(2);
                        } else if (keyEvent.hasModifiers(1)) {
                            z10 = c(1);
                        }
                    }
                } else if (keyEvent.hasModifiers(2)) {
                    z10 = n();
                } else {
                    z10 = c(66);
                }
            } else if (keyEvent.hasModifiers(2)) {
                int i10 = this.f5881f;
                if (i10 > 0) {
                    v(i10 - 1, true);
                    z10 = true;
                }
            } else {
                z10 = c(17);
            }
            if (!z10) {
                return true;
            }
            return false;
        }
        z10 = false;
        if (!z10) {
        }
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        e i10;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (i10 = i(childAt)) != null && i10.f5896b == this.f5881f && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        c5.a aVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z10 = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (aVar = this.f5880e) == null || aVar.c() <= 1)) {
            this.U.finish();
            this.V.finish();
        } else {
            if (!this.U.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate(getPaddingTop() + (-height), this.f5892y * width);
                this.U.setSize(height, width);
                z10 = false | this.U.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.V.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f5893z + 1.0f)) * width2);
                this.V.setSize(height2, width2);
                z10 |= this.V.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f5889v;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    public final void e(boolean z10) {
        boolean z11;
        if (this.g0 == 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            setScrollingCacheEnabled(false);
            if (!this.f5886r.isFinished()) {
                this.f5886r.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f5886r.getCurrX();
                int currY = this.f5886r.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        o(currX);
                    }
                }
            }
        }
        this.D = false;
        int i10 = 0;
        while (true) {
            ArrayList<e> arrayList = this.f5874b;
            if (i10 >= arrayList.size()) {
                break;
            }
            e eVar = arrayList.get(i10);
            if (eVar.f5897c) {
                eVar.f5897c = false;
                z11 = true;
            }
            i10++;
        }
        if (z11) {
            c cVar = this.f5882f0;
            if (z10) {
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                e0.d.m(this, cVar);
            } else {
                cVar.run();
            }
        }
    }

    public final void f() {
        boolean z10;
        int c10 = this.f5880e.c();
        this.f5872a = c10;
        ArrayList<e> arrayList = this.f5874b;
        if (arrayList.size() < (this.E * 2) + 1 && arrayList.size() < c10) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = this.f5881f;
        int i11 = 0;
        boolean z11 = false;
        while (i11 < arrayList.size()) {
            e eVar = arrayList.get(i11);
            int d5 = this.f5880e.d(eVar.f5895a);
            if (d5 != -1) {
                if (d5 == -2) {
                    arrayList.remove(i11);
                    i11--;
                    if (!z11) {
                        this.f5880e.l(this);
                        z11 = true;
                    }
                    this.f5880e.a(this, eVar.f5896b, eVar.f5895a);
                    int i12 = this.f5881f;
                    if (i12 == eVar.f5896b) {
                        i10 = Math.max(0, Math.min(i12, (-1) + c10));
                    }
                } else {
                    int i13 = eVar.f5896b;
                    if (i13 != d5) {
                        if (i13 == this.f5881f) {
                            i10 = d5;
                        }
                        eVar.f5896b = d5;
                    }
                }
                z10 = true;
            }
            i11++;
        }
        if (z11) {
            this.f5880e.b();
        }
        Collections.sort(arrayList, f5870i0);
        if (z10) {
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                f fVar = (f) getChildAt(i14).getLayoutParams();
                if (!fVar.f5900a) {
                    fVar.f5902c = 0.0f;
                }
            }
            w(i10, 0, false, true);
            requestLayout();
        }
    }

    public final void g(int i10) {
        i iVar = this.f5879d0;
        if (iVar != null) {
            iVar.a(i10);
        }
        ArrayList arrayList = this.f5877c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar2 = (i) this.f5877c0.get(i11);
                if (iVar2 != null) {
                    iVar2.a(i10);
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new f();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public c5.a getAdapter() {
        return this.f5880e;
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        throw null;
    }

    public int getCurrentItem() {
        return this.f5881f;
    }

    public int getOffscreenPageLimit() {
        return this.E;
    }

    public int getPageMargin() {
        return this.u;
    }

    public final Rect h(View view, Rect rect) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left = viewGroup.getLeft() + rect.left;
            rect.right = viewGroup.getRight() + rect.right;
            rect.top = viewGroup.getTop() + rect.top;
            rect.bottom = viewGroup.getBottom() + rect.bottom;
            parent = viewGroup.getParent();
        }
        return rect;
    }

    public final e i(View view) {
        int i10 = 0;
        while (true) {
            ArrayList<e> arrayList = this.f5874b;
            if (i10 < arrayList.size()) {
                e eVar = arrayList.get(i10);
                if (this.f5880e.g(view, eVar.f5895a)) {
                    return eVar;
                }
                i10++;
            } else {
                return null;
            }
        }
    }

    public final e j() {
        float f10;
        float f11;
        e eVar;
        int i10;
        int clientWidth = getClientWidth();
        float f12 = 0.0f;
        if (clientWidth > 0) {
            f10 = getScrollX() / clientWidth;
        } else {
            f10 = 0.0f;
        }
        if (clientWidth > 0) {
            f11 = this.u / clientWidth;
        } else {
            f11 = 0.0f;
        }
        int i11 = 0;
        boolean z10 = true;
        e eVar2 = null;
        int i12 = -1;
        float f13 = 0.0f;
        while (true) {
            ArrayList<e> arrayList = this.f5874b;
            if (i11 < arrayList.size()) {
                e eVar3 = arrayList.get(i11);
                if (!z10 && eVar3.f5896b != (i10 = i12 + 1)) {
                    float f14 = f12 + f13 + f11;
                    e eVar4 = this.f5876c;
                    eVar4.f5899e = f14;
                    eVar4.f5896b = i10;
                    this.f5880e.getClass();
                    eVar4.f5898d = 1.0f;
                    i11--;
                    eVar = eVar4;
                } else {
                    eVar = eVar3;
                }
                f12 = eVar.f5899e;
                float f15 = eVar.f5898d + f12 + f11;
                if (!z10 && f10 < f12) {
                    return eVar2;
                }
                if (f10 < f15 || i11 == arrayList.size() - 1) {
                    break;
                }
                int i13 = eVar.f5896b;
                float f16 = eVar.f5898d;
                i11++;
                z10 = false;
                e eVar5 = eVar;
                i12 = i13;
                f13 = f16;
                eVar2 = eVar5;
            } else {
                return eVar2;
            }
        }
        return eVar;
    }

    public final e k(int i10) {
        int i11 = 0;
        while (true) {
            ArrayList<e> arrayList = this.f5874b;
            if (i11 < arrayList.size()) {
                e eVar = arrayList.get(i11);
                if (eVar.f5896b == i10) {
                    return eVar;
                }
                i11++;
            } else {
                return null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(float f10, int i10, int i11) {
        int max;
        int i12;
        int left;
        if (this.f5875b0 > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width = getWidth();
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f5900a) {
                    int i14 = fVar.f5901b & 7;
                    if (i14 != 1) {
                        if (i14 != 3) {
                            if (i14 != 5) {
                                i12 = paddingLeft;
                            } else {
                                max = (width - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i12 = childAt.getWidth() + paddingLeft;
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = i12;
                    } else {
                        max = Math.max((width - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = max;
                    i12 = paddingLeft;
                    paddingLeft = i15;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = i12;
                }
            }
        }
        i iVar = this.f5879d0;
        if (iVar != null) {
            iVar.i(f10, i10, i11);
        }
        ArrayList arrayList = this.f5877c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i16 = 0; i16 < size; i16++) {
                i iVar2 = (i) this.f5877c0.get(i16);
                if (iVar2 != null) {
                    iVar2.i(f10, i10, i11);
                }
            }
        }
        this.f5873a0 = true;
    }

    public final void m(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.O) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.K = motionEvent.getX(i10);
            this.O = motionEvent.getPointerId(i10);
            VelocityTracker velocityTracker = this.P;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public final boolean n() {
        c5.a aVar = this.f5880e;
        if (aVar != null && this.f5881f < aVar.c() - 1) {
            v(this.f5881f + 1, true);
            return true;
        }
        return false;
    }

    public final boolean o(int i10) {
        if (this.f5874b.size() == 0) {
            if (this.W) {
                return false;
            }
            this.f5873a0 = false;
            l(0.0f, 0, 0);
            if (this.f5873a0) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        e j10 = j();
        int clientWidth = getClientWidth();
        int i11 = this.u;
        int i12 = clientWidth + i11;
        float f10 = clientWidth;
        int i13 = j10.f5896b;
        float f11 = ((i10 / f10) - j10.f5899e) / (j10.f5898d + (i11 / f10));
        this.f5873a0 = false;
        l(f11, i13, (int) (i12 * f11));
        if (this.f5873a0) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.W = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.f5882f0);
        Scroller scroller = this.f5886r;
        if (scroller != null && !scroller.isFinished()) {
            this.f5886r.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i10;
        float f10;
        ArrayList<e> arrayList;
        float f11;
        super.onDraw(canvas);
        if (this.u > 0 && this.f5889v != null) {
            ArrayList<e> arrayList2 = this.f5874b;
            if (arrayList2.size() > 0 && this.f5880e != null) {
                int scrollX = getScrollX();
                float width = getWidth();
                float f12 = this.u / width;
                int i11 = 0;
                e eVar = arrayList2.get(0);
                float f13 = eVar.f5899e;
                int size = arrayList2.size();
                int i12 = eVar.f5896b;
                int i13 = arrayList2.get(size - 1).f5896b;
                while (i12 < i13) {
                    while (true) {
                        i10 = eVar.f5896b;
                        if (i12 <= i10 || i11 >= size) {
                            break;
                        }
                        i11++;
                        eVar = arrayList2.get(i11);
                    }
                    if (i12 == i10) {
                        float f14 = eVar.f5899e;
                        float f15 = eVar.f5898d;
                        f10 = (f14 + f15) * width;
                        f13 = f14 + f15 + f12;
                    } else {
                        this.f5880e.getClass();
                        f10 = (f13 + 1.0f) * width;
                        f13 = 1.0f + f12 + f13;
                    }
                    if (this.u + f10 > scrollX) {
                        arrayList = arrayList2;
                        f11 = f12;
                        this.f5889v.setBounds(Math.round(f10), this.f5890w, Math.round(this.u + f10), this.f5891x);
                        this.f5889v.draw(canvas);
                    } else {
                        arrayList = arrayList2;
                        f11 = f12;
                    }
                    if (f10 <= scrollX + r3) {
                        i12++;
                        arrayList2 = arrayList;
                        f12 = f11;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        float f10;
        boolean z10;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.F) {
                    return true;
                }
                if (this.G) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        m(motionEvent);
                    }
                } else {
                    int i10 = this.O;
                    if (i10 != -1) {
                        int findPointerIndex = motionEvent.findPointerIndex(i10);
                        float x10 = motionEvent.getX(findPointerIndex);
                        float f11 = x10 - this.K;
                        float abs = Math.abs(f11);
                        float y10 = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y10 - this.N);
                        if (f11 != 0.0f) {
                            float f12 = this.K;
                            if ((f12 < this.I && f11 > 0.0f) || (f12 > getWidth() - this.I && f11 < 0.0f)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z10 && d((int) f11, (int) x10, (int) y10, this, false)) {
                                this.K = x10;
                                this.L = y10;
                                this.G = true;
                                return false;
                            }
                        }
                        float f13 = this.J;
                        if (abs > f13 && abs * 0.5f > abs2) {
                            this.F = true;
                            ViewParent parent = getParent();
                            if (parent != null) {
                                parent.requestDisallowInterceptTouchEvent(true);
                            }
                            setScrollState(1);
                            float f14 = this.M;
                            float f15 = this.J;
                            if (f11 > 0.0f) {
                                f10 = f14 + f15;
                            } else {
                                f10 = f14 - f15;
                            }
                            this.K = f10;
                            this.L = y10;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > f13) {
                            this.G = true;
                        }
                        if (this.F && p(x10)) {
                            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                            e0.d.k(this);
                        }
                    }
                }
            } else {
                float x11 = motionEvent.getX();
                this.M = x11;
                this.K = x11;
                float y11 = motionEvent.getY();
                this.N = y11;
                this.L = y11;
                this.O = motionEvent.getPointerId(0);
                this.G = false;
                this.f5887s = true;
                this.f5886r.computeScrollOffset();
                if (this.g0 == 2 && Math.abs(this.f5886r.getFinalX() - this.f5886r.getCurrX()) > this.T) {
                    this.f5886r.abortAnimation();
                    this.D = false;
                    q();
                    this.F = true;
                    ViewParent parent2 = getParent();
                    if (parent2 != null) {
                        parent2.requestDisallowInterceptTouchEvent(true);
                    }
                    setScrollState(1);
                } else {
                    e(false);
                    this.F = false;
                }
            }
            if (this.P == null) {
                this.P = VelocityTracker.obtain();
            }
            this.P.addMovement(motionEvent);
            return this.F;
        }
        t();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        e i14;
        int max;
        int i15;
        int max2;
        int i16;
        int childCount = getChildCount();
        int i17 = i12 - i10;
        int i18 = i13 - i11;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i19 = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt = getChildAt(i20);
            if (childAt.getVisibility() != 8) {
                f fVar = (f) childAt.getLayoutParams();
                if (fVar.f5900a) {
                    int i21 = fVar.f5901b;
                    int i22 = i21 & 7;
                    int i23 = i21 & 112;
                    if (i22 != 1) {
                        if (i22 != 3) {
                            if (i22 != 5) {
                                i15 = paddingLeft;
                            } else {
                                max = (i17 - paddingRight) - childAt.getMeasuredWidth();
                                paddingRight += childAt.getMeasuredWidth();
                            }
                        } else {
                            i15 = childAt.getMeasuredWidth() + paddingLeft;
                        }
                        if (i23 == 16) {
                            if (i23 != 48) {
                                if (i23 != 80) {
                                    i16 = paddingTop;
                                } else {
                                    max2 = (i18 - paddingBottom) - childAt.getMeasuredHeight();
                                    paddingBottom += childAt.getMeasuredHeight();
                                }
                            } else {
                                i16 = childAt.getMeasuredHeight() + paddingTop;
                            }
                            int i24 = paddingLeft + scrollX;
                            childAt.layout(i24, paddingTop, childAt.getMeasuredWidth() + i24, childAt.getMeasuredHeight() + paddingTop);
                            i19++;
                            paddingTop = i16;
                            paddingLeft = i15;
                        } else {
                            max2 = Math.max((i18 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i25 = max2;
                        i16 = paddingTop;
                        paddingTop = i25;
                        int i242 = paddingLeft + scrollX;
                        childAt.layout(i242, paddingTop, childAt.getMeasuredWidth() + i242, childAt.getMeasuredHeight() + paddingTop);
                        i19++;
                        paddingTop = i16;
                        paddingLeft = i15;
                    } else {
                        max = Math.max((i17 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i26 = max;
                    i15 = paddingLeft;
                    paddingLeft = i26;
                    if (i23 == 16) {
                    }
                    int i252 = max2;
                    i16 = paddingTop;
                    paddingTop = i252;
                    int i2422 = paddingLeft + scrollX;
                    childAt.layout(i2422, paddingTop, childAt.getMeasuredWidth() + i2422, childAt.getMeasuredHeight() + paddingTop);
                    i19++;
                    paddingTop = i16;
                    paddingLeft = i15;
                }
            }
        }
        int i27 = (i17 - paddingLeft) - paddingRight;
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt2 = getChildAt(i28);
            if (childAt2.getVisibility() != 8) {
                f fVar2 = (f) childAt2.getLayoutParams();
                if (!fVar2.f5900a && (i14 = i(childAt2)) != null) {
                    float f10 = i27;
                    int i29 = ((int) (i14.f5899e * f10)) + paddingLeft;
                    if (fVar2.f5903d) {
                        fVar2.f5903d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f10 * fVar2.f5902c), 1073741824), View.MeasureSpec.makeMeasureSpec((i18 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i29, paddingTop, childAt2.getMeasuredWidth() + i29, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f5890w = paddingTop;
        this.f5891x = i18 - paddingBottom;
        this.f5875b0 = i19;
        if (this.W) {
            z11 = false;
            u(this.f5881f, 0, false, false);
        } else {
            z11 = false;
        }
        this.W = z11;
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        f fVar;
        f fVar2;
        boolean z10;
        int i12;
        setMeasuredDimension(View.getDefaultSize(0, i10), View.getDefaultSize(0, i11));
        int measuredWidth = getMeasuredWidth();
        this.I = Math.min(measuredWidth / 10, this.H);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i13 = 0;
        while (true) {
            boolean z11 = true;
            int i14 = 1073741824;
            if (i13 >= childCount) {
                break;
            }
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8 && (fVar2 = (f) childAt.getLayoutParams()) != null && fVar2.f5900a) {
                int i15 = fVar2.f5901b;
                int i16 = i15 & 7;
                int i17 = i15 & 112;
                if (i17 != 48 && i17 != 80) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (i16 != 3 && i16 != 5) {
                    z11 = false;
                }
                int i18 = Integer.MIN_VALUE;
                if (z10) {
                    i12 = Integer.MIN_VALUE;
                    i18 = 1073741824;
                } else if (z11) {
                    i12 = 1073741824;
                } else {
                    i12 = Integer.MIN_VALUE;
                }
                int i19 = ((ViewGroup.LayoutParams) fVar2).width;
                if (i19 != -2) {
                    if (i19 == -1) {
                        i19 = paddingLeft;
                    }
                    i18 = 1073741824;
                } else {
                    i19 = paddingLeft;
                }
                int i20 = ((ViewGroup.LayoutParams) fVar2).height;
                if (i20 != -2) {
                    if (i20 == -1) {
                        i20 = measuredHeight;
                    }
                } else {
                    i20 = measuredHeight;
                    i14 = i12;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i19, i18), View.MeasureSpec.makeMeasureSpec(i20, i14));
                if (z10) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z11) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i13++;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.A = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.B = true;
        q();
        this.B = false;
        int childCount2 = getChildCount();
        for (int i21 = 0; i21 < childCount2; i21++) {
            View childAt2 = getChildAt(i21);
            if (childAt2.getVisibility() != 8 && ((fVar = (f) childAt2.getLayoutParams()) == null || !fVar.f5900a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * fVar.f5902c), 1073741824), this.A);
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        int i11;
        int i12;
        int i13;
        e i14;
        int childCount = getChildCount();
        if ((i10 & 2) != 0) {
            i12 = childCount;
            i11 = 0;
            i13 = 1;
        } else {
            i11 = childCount - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() == 0 && (i14 = i(childAt)) != null && i14.f5896b == this.f5881f && childAt.requestFocus(i10, rect)) {
                return true;
            }
            i11 += i13;
        }
        return false;
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof k)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        k kVar = (k) parcelable;
        super.onRestoreInstanceState(kVar.f13459a);
        c5.a aVar = this.f5880e;
        ClassLoader classLoader = kVar.f5908e;
        if (aVar != null) {
            aVar.i(kVar.f5907d, classLoader);
            w(kVar.f5906c, 0, false, true);
        } else {
            this.f5883i = kVar.f5906c;
            this.f5884p = kVar.f5907d;
            this.f5885q = classLoader;
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        k kVar = new k(super.onSaveInstanceState());
        kVar.f5906c = this.f5881f;
        c5.a aVar = this.f5880e;
        if (aVar != null) {
            kVar.f5907d = aVar.j();
        }
        return kVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12) {
            int i14 = this.u;
            s(i10, i12, i14, i14);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        c5.a aVar;
        float f10;
        float f11;
        boolean z10 = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (aVar = this.f5880e) == null || aVar.c() == 0) {
            return false;
        }
        if (this.P == null) {
            this.P = VelocityTracker.obtain();
        }
        this.P.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                m(motionEvent);
                                this.K = motionEvent.getX(motionEvent.findPointerIndex(this.O));
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            this.K = motionEvent.getX(actionIndex);
                            this.O = motionEvent.getPointerId(actionIndex);
                        }
                    } else if (this.F) {
                        u(this.f5881f, 0, true, false);
                        z10 = t();
                    }
                } else {
                    if (!this.F) {
                        int findPointerIndex = motionEvent.findPointerIndex(this.O);
                        if (findPointerIndex == -1) {
                            z10 = t();
                        } else {
                            float x10 = motionEvent.getX(findPointerIndex);
                            float abs = Math.abs(x10 - this.K);
                            float y10 = motionEvent.getY(findPointerIndex);
                            float abs2 = Math.abs(y10 - this.L);
                            if (abs > this.J && abs > abs2) {
                                this.F = true;
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                                float f12 = this.M;
                                if (x10 - f12 > 0.0f) {
                                    f11 = f12 + this.J;
                                } else {
                                    f11 = f12 - this.J;
                                }
                                this.K = f11;
                                this.L = y10;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent2 = getParent();
                                if (parent2 != null) {
                                    parent2.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.F) {
                        z10 = false | p(motionEvent.getX(motionEvent.findPointerIndex(this.O)));
                    }
                }
            } else if (this.F) {
                VelocityTracker velocityTracker = this.P;
                velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, this.R);
                int xVelocity = (int) velocityTracker.getXVelocity(this.O);
                this.D = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                e j10 = j();
                float f13 = clientWidth;
                int i10 = j10.f5896b;
                float f14 = ((scrollX / f13) - j10.f5899e) / (j10.f5898d + (this.u / f13));
                if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.O)) - this.M)) > this.S && Math.abs(xVelocity) > this.Q) {
                    if (xVelocity <= 0) {
                        i10++;
                    }
                } else {
                    if (i10 >= this.f5881f) {
                        f10 = 0.4f;
                    } else {
                        f10 = 0.6f;
                    }
                    i10 += (int) (f14 + f10);
                }
                ArrayList<e> arrayList = this.f5874b;
                if (arrayList.size() > 0) {
                    i10 = Math.max(arrayList.get(0).f5896b, Math.min(i10, arrayList.get(arrayList.size() - 1).f5896b));
                }
                w(i10, xVelocity, true, true);
                z10 = t();
            }
        } else {
            this.f5886r.abortAnimation();
            this.D = false;
            q();
            float x11 = motionEvent.getX();
            this.M = x11;
            this.K = x11;
            float y11 = motionEvent.getY();
            this.N = y11;
            this.L = y11;
            this.O = motionEvent.getPointerId(0);
        }
        if (z10) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.k(this);
        }
        return true;
    }

    public final boolean p(float f10) {
        boolean z10;
        boolean z11;
        float f11 = this.K - f10;
        this.K = f10;
        float scrollX = getScrollX() + f11;
        float clientWidth = getClientWidth();
        float f12 = this.f5892y * clientWidth;
        float f13 = this.f5893z * clientWidth;
        ArrayList<e> arrayList = this.f5874b;
        boolean z12 = false;
        e eVar = arrayList.get(0);
        e eVar2 = arrayList.get(arrayList.size() - 1);
        if (eVar.f5896b != 0) {
            f12 = eVar.f5899e * clientWidth;
            z10 = false;
        } else {
            z10 = true;
        }
        if (eVar2.f5896b != this.f5880e.c() - 1) {
            f13 = eVar2.f5899e * clientWidth;
            z11 = false;
        } else {
            z11 = true;
        }
        if (scrollX < f12) {
            if (z10) {
                this.U.onPull(Math.abs(f12 - scrollX) / clientWidth);
                z12 = true;
            }
            scrollX = f12;
        } else if (scrollX > f13) {
            if (z11) {
                this.V.onPull(Math.abs(scrollX - f13) / clientWidth);
                z12 = true;
            }
            scrollX = f13;
        }
        int i10 = (int) scrollX;
        this.K = (scrollX - i10) + this.K;
        scrollTo(i10, getScrollY());
        o(i10);
        return z12;
    }

    public final void q() {
        r(this.f5881f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0053, code lost:
    
        if (r6 == r7) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(int i10) {
        e eVar;
        String hexString;
        ArrayList<e> arrayList;
        e eVar2;
        e eVar3;
        e i11;
        e eVar4;
        float paddingLeft;
        float f10;
        float f11;
        float f12;
        int i12;
        int i13;
        e eVar5;
        e eVar6;
        e eVar7;
        float paddingRight;
        int i14 = this.f5881f;
        if (i14 != i10) {
            eVar = k(i14);
            this.f5881f = i10;
        } else {
            eVar = null;
        }
        if (this.f5880e == null || this.D || getWindowToken() == null) {
            return;
        }
        this.f5880e.l(this);
        int i15 = this.E;
        int i16 = 0;
        int max = Math.max(0, this.f5881f - i15);
        int c10 = this.f5880e.c();
        int min = Math.min(c10 - 1, this.f5881f + i15);
        if (c10 == this.f5872a) {
            while (true) {
                arrayList = this.f5874b;
                if (i16 >= arrayList.size()) {
                    break;
                }
                eVar2 = arrayList.get(i16);
                int i17 = eVar2.f5896b;
                int i18 = this.f5881f;
                if (i17 < i18) {
                    i16++;
                }
            }
            eVar2 = null;
            if (eVar2 == null && c10 > 0) {
                eVar2 = a(this.f5881f, i16);
            }
            if (eVar2 != null) {
                int i19 = i16 - 1;
                if (i19 >= 0) {
                    eVar4 = arrayList.get(i19);
                } else {
                    eVar4 = null;
                }
                int clientWidth = getClientWidth();
                if (clientWidth <= 0) {
                    paddingLeft = 0.0f;
                } else {
                    paddingLeft = (2.0f - eVar2.f5898d) + (getPaddingLeft() / clientWidth);
                }
                float f13 = 0.0f;
                for (int i20 = this.f5881f - 1; i20 >= 0; i20--) {
                    if (f13 >= paddingLeft && i20 < max) {
                        if (eVar4 == null) {
                            break;
                        }
                        if (i20 == eVar4.f5896b && !eVar4.f5897c) {
                            arrayList.remove(i19);
                            this.f5880e.a(this, i20, eVar4.f5895a);
                            i19--;
                            i16--;
                            if (i19 >= 0) {
                                eVar4 = arrayList.get(i19);
                            }
                            eVar4 = null;
                        }
                    } else if (eVar4 != null && i20 == eVar4.f5896b) {
                        f13 += eVar4.f5898d;
                        i19--;
                        if (i19 >= 0) {
                            eVar4 = arrayList.get(i19);
                        }
                        eVar4 = null;
                    } else {
                        f13 += a(i20, i19 + 1).f5898d;
                        i16++;
                        if (i19 >= 0) {
                            eVar4 = arrayList.get(i19);
                        }
                        eVar4 = null;
                    }
                }
                float f14 = eVar2.f5898d;
                int i21 = i16 + 1;
                if (f14 < 2.0f) {
                    if (i21 < arrayList.size()) {
                        eVar7 = arrayList.get(i21);
                    } else {
                        eVar7 = null;
                    }
                    if (clientWidth <= 0) {
                        paddingRight = 0.0f;
                    } else {
                        paddingRight = (getPaddingRight() / clientWidth) + 2.0f;
                    }
                    int i22 = i21;
                    for (int i23 = this.f5881f + 1; i23 < c10; i23++) {
                        if (f14 >= paddingRight && i23 > min) {
                            if (eVar7 == null) {
                                break;
                            }
                            if (i23 == eVar7.f5896b && !eVar7.f5897c) {
                                arrayList.remove(i22);
                                this.f5880e.a(this, i23, eVar7.f5895a);
                                if (i22 < arrayList.size()) {
                                    eVar7 = arrayList.get(i22);
                                }
                                eVar7 = null;
                            }
                        } else if (eVar7 != null && i23 == eVar7.f5896b) {
                            f14 += eVar7.f5898d;
                            i22++;
                            if (i22 < arrayList.size()) {
                                eVar7 = arrayList.get(i22);
                            }
                            eVar7 = null;
                        } else {
                            e a10 = a(i23, i22);
                            i22++;
                            f14 += a10.f5898d;
                            if (i22 < arrayList.size()) {
                                eVar7 = arrayList.get(i22);
                            }
                            eVar7 = null;
                        }
                    }
                }
                int c11 = this.f5880e.c();
                int clientWidth2 = getClientWidth();
                if (clientWidth2 > 0) {
                    f10 = this.u / clientWidth2;
                } else {
                    f10 = 0.0f;
                }
                if (eVar != null) {
                    int i24 = eVar.f5896b;
                    int i25 = eVar2.f5896b;
                    if (i24 < i25) {
                        float f15 = eVar.f5899e + eVar.f5898d + f10;
                        int i26 = i24 + 1;
                        int i27 = 0;
                        while (i26 <= eVar2.f5896b && i27 < arrayList.size()) {
                            e eVar8 = arrayList.get(i27);
                            while (true) {
                                eVar6 = eVar8;
                                if (i26 <= eVar6.f5896b || i27 >= arrayList.size() - 1) {
                                    break;
                                }
                                i27++;
                                eVar8 = arrayList.get(i27);
                            }
                            while (i26 < eVar6.f5896b) {
                                this.f5880e.getClass();
                                f15 += 1.0f + f10;
                                i26++;
                            }
                            eVar6.f5899e = f15;
                            f15 += eVar6.f5898d + f10;
                            i26++;
                        }
                    } else if (i24 > i25) {
                        int size = arrayList.size() - 1;
                        float f16 = eVar.f5899e;
                        while (true) {
                            i24--;
                            if (i24 < eVar2.f5896b || size < 0) {
                                break;
                            }
                            e eVar9 = arrayList.get(size);
                            while (true) {
                                eVar5 = eVar9;
                                if (i24 >= eVar5.f5896b || size <= 0) {
                                    break;
                                }
                                size--;
                                eVar9 = arrayList.get(size);
                            }
                            while (i24 > eVar5.f5896b) {
                                this.f5880e.getClass();
                                f16 -= 1.0f + f10;
                                i24--;
                            }
                            f16 -= eVar5.f5898d + f10;
                            eVar5.f5899e = f16;
                        }
                    }
                }
                int size2 = arrayList.size();
                float f17 = eVar2.f5899e;
                int i28 = eVar2.f5896b;
                int i29 = i28 - 1;
                if (i28 == 0) {
                    f11 = f17;
                } else {
                    f11 = -3.4028235E38f;
                }
                this.f5892y = f11;
                int i30 = c11 - 1;
                if (i28 == i30) {
                    f12 = (eVar2.f5898d + f17) - 1.0f;
                } else {
                    f12 = Float.MAX_VALUE;
                }
                this.f5893z = f12;
                int i31 = i16 - 1;
                while (i31 >= 0) {
                    e eVar10 = arrayList.get(i31);
                    while (true) {
                        i13 = eVar10.f5896b;
                        if (i29 <= i13) {
                            break;
                        }
                        i29--;
                        this.f5880e.getClass();
                        f17 -= 1.0f + f10;
                    }
                    f17 -= eVar10.f5898d + f10;
                    eVar10.f5899e = f17;
                    if (i13 == 0) {
                        this.f5892y = f17;
                    }
                    i31--;
                    i29--;
                }
                float f18 = eVar2.f5899e + eVar2.f5898d + f10;
                int i32 = eVar2.f5896b;
                while (true) {
                    i32++;
                    if (i21 >= size2) {
                        break;
                    }
                    e eVar11 = arrayList.get(i21);
                    while (true) {
                        i12 = eVar11.f5896b;
                        if (i32 >= i12) {
                            break;
                        }
                        i32++;
                        this.f5880e.getClass();
                        f18 += 1.0f + f10;
                    }
                    if (i12 == i30) {
                        this.f5893z = (eVar11.f5898d + f18) - 1.0f;
                    }
                    eVar11.f5899e = f18;
                    f18 += eVar11.f5898d + f10;
                    i21++;
                }
                this.f5880e.k(this, this.f5881f, eVar2.f5895a);
            }
            this.f5880e.b();
            int childCount = getChildCount();
            for (int i33 = 0; i33 < childCount; i33++) {
                View childAt = getChildAt(i33);
                f fVar = (f) childAt.getLayoutParams();
                fVar.getClass();
                if (!fVar.f5900a && fVar.f5902c == 0.0f && (i11 = i(childAt)) != null) {
                    fVar.f5902c = i11.f5898d;
                    int i34 = i11.f5896b;
                    fVar.getClass();
                }
            }
            if (hasFocus()) {
                View findFocus = findFocus();
                if (findFocus != null) {
                    while (true) {
                        Object parent = findFocus.getParent();
                        if (parent != this) {
                            if (parent == null || !(parent instanceof View)) {
                                break;
                            } else {
                                findFocus = (View) parent;
                            }
                        } else {
                            eVar3 = i(findFocus);
                            break;
                        }
                    }
                }
                eVar3 = null;
                if (eVar3 == null || eVar3.f5896b != this.f5881f) {
                    for (int i35 = 0; i35 < getChildCount(); i35++) {
                        View childAt2 = getChildAt(i35);
                        e i36 = i(childAt2);
                        if (i36 != null && i36.f5896b == this.f5881f && childAt2.requestFocus(2)) {
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        try {
            hexString = getResources().getResourceName(getId());
        } catch (Resources.NotFoundException unused) {
            hexString = Integer.toHexString(getId());
        }
        throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f5872a + ", found: " + c10 + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f5880e.getClass());
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.B) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public final void s(int i10, int i11, int i12, int i13) {
        float f10;
        if (i11 > 0 && !this.f5874b.isEmpty()) {
            if (!this.f5886r.isFinished()) {
                this.f5886r.setFinalX(getCurrentItem() * getClientWidth());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i11 - getPaddingLeft()) - getPaddingRight()) + i13)) * (((i10 - getPaddingLeft()) - getPaddingRight()) + i12)), getScrollY());
            return;
        }
        e k10 = k(this.f5881f);
        if (k10 != null) {
            f10 = Math.min(k10.f5899e, this.f5893z);
        } else {
            f10 = 0.0f;
        }
        int paddingLeft = (int) (f10 * ((i10 - getPaddingLeft()) - getPaddingRight()));
        if (paddingLeft != getScrollX()) {
            e(false);
            scrollTo(paddingLeft, getScrollY());
        }
    }

    public void setAdapter(c5.a aVar) {
        ArrayList<e> arrayList;
        c5.a aVar2 = this.f5880e;
        if (aVar2 != null) {
            synchronized (aVar2) {
                aVar2.f7141b = null;
            }
            this.f5880e.l(this);
            int i10 = 0;
            while (true) {
                arrayList = this.f5874b;
                if (i10 >= arrayList.size()) {
                    break;
                }
                e eVar = arrayList.get(i10);
                this.f5880e.a(this, eVar.f5896b, eVar.f5895a);
                i10++;
            }
            this.f5880e.b();
            arrayList.clear();
            int i11 = 0;
            while (i11 < getChildCount()) {
                if (!((f) getChildAt(i11).getLayoutParams()).f5900a) {
                    removeViewAt(i11);
                    i11--;
                }
                i11++;
            }
            this.f5881f = 0;
            scrollTo(0, 0);
        }
        this.f5880e = aVar;
        this.f5872a = 0;
        if (aVar != null) {
            if (this.f5888t == null) {
                this.f5888t = new j();
            }
            c5.a aVar3 = this.f5880e;
            j jVar = this.f5888t;
            synchronized (aVar3) {
                aVar3.f7141b = jVar;
            }
            this.D = false;
            boolean z10 = this.W;
            this.W = true;
            this.f5872a = this.f5880e.c();
            if (this.f5883i >= 0) {
                this.f5880e.i(this.f5884p, this.f5885q);
                w(this.f5883i, 0, false, true);
                this.f5883i = -1;
                this.f5884p = null;
                this.f5885q = null;
            } else if (!z10) {
                q();
            } else {
                requestLayout();
            }
        }
        ArrayList arrayList2 = this.e0;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = this.e0.size();
            for (int i12 = 0; i12 < size; i12++) {
                ((h) this.e0.get(i12)).a(this, aVar);
            }
        }
    }

    public void setCurrentItem(int i10) {
        this.D = false;
        w(i10, 0, !this.W, false);
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i10 + " too small; defaulting to 1");
            i10 = 1;
        }
        if (i10 != this.E) {
            this.E = i10;
            q();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(i iVar) {
        this.f5879d0 = iVar;
    }

    public void setPageMargin(int i10) {
        int i11 = this.u;
        this.u = i10;
        int width = getWidth();
        s(width, width, i10, i11);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f5889v = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i10) {
        if (this.g0 == i10) {
            return;
        }
        this.g0 = i10;
        i iVar = this.f5879d0;
        if (iVar != null) {
            iVar.k(i10);
        }
        ArrayList arrayList = this.f5877c0;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                i iVar2 = (i) this.f5877c0.get(i11);
                if (iVar2 != null) {
                    iVar2.k(i10);
                }
            }
        }
    }

    public final boolean t() {
        this.O = -1;
        this.F = false;
        this.G = false;
        VelocityTracker velocityTracker = this.P;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.P = null;
        }
        this.U.onRelease();
        this.V.onRelease();
        if (!this.U.isFinished() && !this.V.isFinished()) {
            return false;
        }
        return true;
    }

    public final void u(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        boolean z12;
        int scrollX;
        int abs;
        e k10 = k(i10);
        if (k10 != null) {
            i12 = (int) (Math.max(this.f5892y, Math.min(k10.f5899e, this.f5893z)) * getClientWidth());
        } else {
            i12 = 0;
        }
        if (z10) {
            if (getChildCount() == 0) {
                setScrollingCacheEnabled(false);
            } else {
                Scroller scroller = this.f5886r;
                if (scroller != null && !scroller.isFinished()) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    if (this.f5887s) {
                        scrollX = this.f5886r.getCurrX();
                    } else {
                        scrollX = this.f5886r.getStartX();
                    }
                    this.f5886r.abortAnimation();
                    setScrollingCacheEnabled(false);
                } else {
                    scrollX = getScrollX();
                }
                int i13 = scrollX;
                int scrollY = getScrollY();
                int i14 = i12 - i13;
                int i15 = 0 - scrollY;
                if (i14 == 0 && i15 == 0) {
                    e(false);
                    q();
                    setScrollState(0);
                } else {
                    setScrollingCacheEnabled(true);
                    setScrollState(2);
                    int clientWidth = getClientWidth();
                    int i16 = clientWidth / 2;
                    float f10 = clientWidth;
                    float f11 = i16;
                    float sin = (((float) Math.sin((Math.min(1.0f, (Math.abs(i14) * 1.0f) / f10) - 0.5f) * 0.47123894f)) * f11) + f11;
                    int abs2 = Math.abs(i11);
                    if (abs2 > 0) {
                        abs = Math.round(Math.abs(sin / abs2) * 1000.0f) * 4;
                    } else {
                        this.f5880e.getClass();
                        abs = (int) (((Math.abs(i14) / ((f10 * 1.0f) + this.u)) + 1.0f) * 100.0f);
                    }
                    int min = Math.min(abs, 600);
                    this.f5887s = false;
                    this.f5886r.startScroll(i13, scrollY, i14, i15, min);
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.d.k(this);
                }
            }
            if (z11) {
                g(i10);
                return;
            }
            return;
        }
        if (z11) {
            g(i10);
        }
        e(false);
        scrollTo(i12, 0);
        o(i12);
    }

    public final void v(int i10, boolean z10) {
        this.D = false;
        w(i10, 0, z10, false);
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.f5889v) {
            return false;
        }
        return true;
    }

    public final void w(int i10, int i11, boolean z10, boolean z11) {
        c5.a aVar = this.f5880e;
        boolean z12 = false;
        if (aVar != null && aVar.c() > 0) {
            ArrayList<e> arrayList = this.f5874b;
            if (!z11 && this.f5881f == i10 && arrayList.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i10 < 0) {
                i10 = 0;
            } else if (i10 >= this.f5880e.c()) {
                i10 = this.f5880e.c() - 1;
            }
            int i12 = this.E;
            int i13 = this.f5881f;
            if (i10 > i13 + i12 || i10 < i13 - i12) {
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    arrayList.get(i14).f5897c = true;
                }
            }
            if (this.f5881f != i10) {
                z12 = true;
            }
            if (this.W) {
                this.f5881f = i10;
                if (z12) {
                    g(i10);
                }
                requestLayout();
                return;
            }
            r(i10);
            u(i10, i11, z10, z12);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    /* loaded from: classes.dex */
    public static class f extends ViewGroup.LayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public boolean f5900a;

        /* renamed from: b, reason: collision with root package name */
        public final int f5901b;

        /* renamed from: c, reason: collision with root package name */
        public float f5902c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5903d;

        public f() {
            super(-1, -1);
            this.f5902c = 0.0f;
        }

        public f(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5902c = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f5869h0);
            this.f5901b = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new f(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i10) {
        setPageMarginDrawable(j0.a.getDrawable(getContext(), i10));
    }

    /* loaded from: classes.dex */
    public static class l implements i {
        @Override // androidx.viewpager.widget.ViewPager.i
        public void k(int i10) {
        }

        @Override // androidx.viewpager.widget.ViewPager.i
        public final void i(float f10, int i10, int i11) {
        }
    }
}
