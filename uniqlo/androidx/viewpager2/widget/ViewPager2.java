package androidx.viewpager2.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.x;
import androidx.viewpager2.widget.c;
import java.util.ArrayList;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.f;

/* loaded from: classes.dex */
public final class ViewPager2 extends ViewGroup {
    public int A;
    public f B;

    /* renamed from: a, reason: collision with root package name */
    public final Rect f5909a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f5910b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.viewpager2.widget.a f5911c;

    /* renamed from: d, reason: collision with root package name */
    public int f5912d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f5913e;

    /* renamed from: f, reason: collision with root package name */
    public final a f5914f;

    /* renamed from: i, reason: collision with root package name */
    public d f5915i;

    /* renamed from: p, reason: collision with root package name */
    public int f5916p;

    /* renamed from: q, reason: collision with root package name */
    public Parcelable f5917q;

    /* renamed from: r, reason: collision with root package name */
    public i f5918r;

    /* renamed from: s, reason: collision with root package name */
    public h f5919s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.viewpager2.widget.c f5920t;
    public androidx.viewpager2.widget.a u;

    /* renamed from: v, reason: collision with root package name */
    public f5.c f5921v;

    /* renamed from: w, reason: collision with root package name */
    public androidx.viewpager2.widget.b f5922w;

    /* renamed from: x, reason: collision with root package name */
    public RecyclerView.k f5923x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5924y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f5925z;

    /* loaded from: classes.dex */
    public class a extends c {
        public a() {
            super(0);
        }

        @Override // androidx.viewpager2.widget.ViewPager2.c, androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            ViewPager2 viewPager2 = ViewPager2.this;
            viewPager2.f5913e = true;
            viewPager2.f5920t.f5950l = true;
        }
    }

    /* loaded from: classes.dex */
    public abstract class b {
    }

    /* loaded from: classes.dex */
    public static abstract class c extends RecyclerView.h {
        public c(int i10) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public abstract void a();

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void b() {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void c(Object obj, int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            a();
        }
    }

    /* loaded from: classes.dex */
    public class d extends LinearLayoutManager {
        public d() {
            super(1);
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public final void O0(@NonNull RecyclerView.a0 a0Var, @NonNull int[] iArr) {
            ViewPager2 viewPager2 = ViewPager2.this;
            int offscreenPageLimit = viewPager2.getOffscreenPageLimit();
            if (offscreenPageLimit == -1) {
                super.O0(a0Var, iArr);
                return;
            }
            int pageSize = viewPager2.getPageSize() * offscreenPageLimit;
            iArr[0] = pageSize;
            iArr[1] = pageSize;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final void e0(@NonNull RecyclerView.u uVar, @NonNull RecyclerView.a0 a0Var, @NonNull w0.f fVar) {
            super.e0(uVar, a0Var, fVar);
            ViewPager2.this.B.getClass();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final boolean s0(@NonNull RecyclerView.u uVar, @NonNull RecyclerView.a0 a0Var, int i10, Bundle bundle) {
            ViewPager2.this.B.getClass();
            return super.s0(uVar, a0Var, i10, bundle);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.n
        public final boolean y0(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            return false;
        }
    }

    /* loaded from: classes.dex */
    public class f extends b {

        /* renamed from: a, reason: collision with root package name */
        public final a f5927a = new a();

        /* renamed from: b, reason: collision with root package name */
        public final b f5928b = new b();

        /* renamed from: c, reason: collision with root package name */
        public androidx.viewpager2.widget.f f5929c;

        /* loaded from: classes.dex */
        public class a implements w0.j {
            public a() {
            }

            @Override // w0.j
            public final boolean a(@NonNull View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f5925z) {
                    viewPager2.d(currentItem, true);
                }
                return true;
            }
        }

        /* loaded from: classes.dex */
        public class b implements w0.j {
            public b() {
            }

            @Override // w0.j
            public final boolean a(@NonNull View view) {
                int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager2 = ViewPager2.this;
                if (viewPager2.f5925z) {
                    viewPager2.d(currentItem, true);
                }
                return true;
            }
        }

        public f() {
        }

        public final void a(@NonNull RecyclerView recyclerView) {
            WeakHashMap<View, p0> weakHashMap = e0.f32846a;
            e0.d.s(recyclerView, 2);
            this.f5929c = new androidx.viewpager2.widget.f(this);
            ViewPager2 viewPager2 = ViewPager2.this;
            if (e0.d.c(viewPager2) == 0) {
                e0.d.s(viewPager2, 1);
            }
        }

        public final void b() {
            int m4;
            int i10;
            ViewPager2 viewPager2 = ViewPager2.this;
            int i11 = R.id.accessibilityActionPageLeft;
            e0.j(viewPager2, R.id.accessibilityActionPageLeft);
            boolean z10 = false;
            e0.g(viewPager2, 0);
            e0.j(viewPager2, R.id.accessibilityActionPageRight);
            e0.g(viewPager2, 0);
            e0.j(viewPager2, R.id.accessibilityActionPageUp);
            e0.g(viewPager2, 0);
            e0.j(viewPager2, R.id.accessibilityActionPageDown);
            e0.g(viewPager2, 0);
            if (viewPager2.getAdapter() == null || (m4 = viewPager2.getAdapter().m()) == 0 || !viewPager2.f5925z) {
                return;
            }
            int orientation = viewPager2.getOrientation();
            b bVar = this.f5928b;
            a aVar = this.f5927a;
            if (orientation == 0) {
                if (viewPager2.f5915i.M() == 1) {
                    z10 = true;
                }
                if (z10) {
                    i10 = 16908360;
                } else {
                    i10 = 16908361;
                }
                if (z10) {
                    i11 = 16908361;
                }
                if (viewPager2.f5912d < m4 - 1) {
                    e0.k(viewPager2, new f.a(i10), aVar);
                }
                if (viewPager2.f5912d > 0) {
                    e0.k(viewPager2, new f.a(i11), bVar);
                    return;
                }
                return;
            }
            if (viewPager2.f5912d < m4 - 1) {
                e0.k(viewPager2, new f.a(R.id.accessibilityActionPageDown), aVar);
            }
            if (viewPager2.f5912d > 0) {
                e0.k(viewPager2, new f.a(R.id.accessibilityActionPageUp), bVar);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface g {
    }

    /* loaded from: classes.dex */
    public class h extends x {
        public h() {
        }

        @Override // androidx.recyclerview.widget.x, androidx.recyclerview.widget.d0
        public final View d(RecyclerView.n nVar) {
            if (((androidx.viewpager2.widget.c) ViewPager2.this.f5921v.f13591b).f5951m) {
                return null;
            }
            return super.d(nVar);
        }
    }

    /* loaded from: classes.dex */
    public class i extends RecyclerView {
        public i(@NonNull Context context) {
            super(context, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
        public final CharSequence getAccessibilityClassName() {
            ViewPager2.this.B.getClass();
            return super.getAccessibilityClassName();
        }

        @Override // android.view.View
        public final void onInitializeAccessibilityEvent(@NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            ViewPager2 viewPager2 = ViewPager2.this;
            accessibilityEvent.setFromIndex(viewPager2.f5912d);
            accessibilityEvent.setToIndex(viewPager2.f5912d);
            accessibilityEvent.setSource(ViewPager2.this);
            accessibilityEvent.setClassName("androidx.viewpager.widget.ViewPager");
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
        public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (ViewPager2.this.f5925z && super.onInterceptTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
        public final boolean onTouchEvent(MotionEvent motionEvent) {
            if (ViewPager2.this.f5925z && super.onTouchEvent(motionEvent)) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes.dex */
    public static class k implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final int f5937a;

        /* renamed from: b, reason: collision with root package name */
        public final RecyclerView f5938b;

        public k(int i10, RecyclerView recyclerView) {
            this.f5937a = i10;
            this.f5938b = recyclerView;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f5938b.g0(this.f5937a);
        }
    }

    public ViewPager2(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5909a = new Rect();
        this.f5910b = new Rect();
        androidx.viewpager2.widget.a aVar = new androidx.viewpager2.widget.a();
        this.f5911c = aVar;
        this.f5913e = false;
        this.f5914f = new a();
        this.f5916p = -1;
        this.f5923x = null;
        this.f5924y = false;
        this.f5925z = true;
        this.A = -1;
        this.B = new f();
        i iVar = new i(context);
        this.f5918r = iVar;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        iVar.setId(e0.e.a());
        this.f5918r.setDescendantFocusability(131072);
        d dVar = new d();
        this.f5915i = dVar;
        this.f5918r.setLayoutManager(dVar);
        this.f5918r.setScrollingTouchSlop(1);
        int[] iArr = ac.g.f453c;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        if (Build.VERSION.SDK_INT >= 29) {
            saveAttributeDataForStyleable(context, iArr, attributeSet, obtainStyledAttributes, 0, 0);
        }
        try {
            setOrientation(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
            this.f5918r.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            i iVar2 = this.f5918r;
            f5.d dVar2 = new f5.d();
            if (iVar2.K == null) {
                iVar2.K = new ArrayList();
            }
            iVar2.K.add(dVar2);
            androidx.viewpager2.widget.c cVar = new androidx.viewpager2.widget.c(this);
            this.f5920t = cVar;
            this.f5921v = new f5.c(this, cVar, this.f5918r);
            h hVar = new h();
            this.f5919s = hVar;
            hVar.a(this.f5918r);
            this.f5918r.i(this.f5920t);
            androidx.viewpager2.widget.a aVar2 = new androidx.viewpager2.widget.a();
            this.u = aVar2;
            this.f5920t.f5940a = aVar2;
            androidx.viewpager2.widget.d dVar3 = new androidx.viewpager2.widget.d(this);
            androidx.viewpager2.widget.e eVar = new androidx.viewpager2.widget.e(this);
            this.u.f5939a.add(dVar3);
            this.u.f5939a.add(eVar);
            this.B.a(this.f5918r);
            this.u.f5939a.add(aVar);
            androidx.viewpager2.widget.b bVar = new androidx.viewpager2.widget.b(this.f5915i);
            this.f5922w = bVar;
            this.u.f5939a.add(bVar);
            i iVar3 = this.f5918r;
            attachViewToParent(iVar3, 0, iVar3.getLayoutParams());
        } catch (Throwable th2) {
            obtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public final void a(@NonNull e eVar) {
        this.f5911c.f5939a.add(eVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        RecyclerView.f adapter;
        if (this.f5916p == -1 || (adapter = getAdapter()) == 0) {
            return;
        }
        Parcelable parcelable = this.f5917q;
        if (parcelable != null) {
            if (adapter instanceof e5.j) {
                ((e5.j) adapter).d(parcelable);
            }
            this.f5917q = null;
        }
        int max = Math.max(0, Math.min(this.f5916p, adapter.m() - 1));
        this.f5912d = max;
        this.f5916p = -1;
        this.f5918r.e0(max);
        this.B.b();
    }

    public final void c(int i10, boolean z10) {
        if (!((androidx.viewpager2.widget.c) this.f5921v.f13591b).f5951m) {
            d(i10, z10);
            return;
        }
        throw new IllegalStateException("Cannot change current item when ViewPager2 is fake dragging");
    }

    @Override // android.view.View
    public final boolean canScrollHorizontally(int i10) {
        return this.f5918r.canScrollHorizontally(i10);
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i10) {
        return this.f5918r.canScrollVertically(i10);
    }

    public final void d(int i10, boolean z10) {
        boolean z11;
        int i11;
        int i12;
        e eVar;
        boolean z12;
        RecyclerView.f adapter = getAdapter();
        boolean z13 = false;
        if (adapter == null) {
            if (this.f5916p != -1) {
                this.f5916p = Math.max(i10, 0);
                return;
            }
            return;
        }
        if (adapter.m() <= 0) {
            return;
        }
        int min = Math.min(Math.max(i10, 0), adapter.m() - 1);
        int i13 = this.f5912d;
        if (min == i13) {
            if (this.f5920t.f5945f == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                return;
            }
        }
        if (min == i13 && z10) {
            return;
        }
        double d5 = i13;
        this.f5912d = min;
        this.B.b();
        androidx.viewpager2.widget.c cVar = this.f5920t;
        if (cVar.f5945f == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            cVar.e();
            c.a aVar = cVar.f5946g;
            d5 = aVar.f5952a + aVar.f5953b;
        }
        androidx.viewpager2.widget.c cVar2 = this.f5920t;
        cVar2.getClass();
        if (z10) {
            i11 = 2;
        } else {
            i11 = 3;
        }
        cVar2.f5944e = i11;
        cVar2.f5951m = false;
        if (cVar2.f5947i != min) {
            z13 = true;
        }
        cVar2.f5947i = min;
        cVar2.c(2);
        if (z13 && (eVar = cVar2.f5940a) != null) {
            eVar.c(min);
        }
        if (!z10) {
            this.f5918r.e0(min);
            return;
        }
        double d10 = min;
        if (Math.abs(d10 - d5) > 3.0d) {
            i iVar = this.f5918r;
            if (d10 > d5) {
                i12 = min - 3;
            } else {
                i12 = min + 3;
            }
            iVar.e0(i12);
            i iVar2 = this.f5918r;
            iVar2.post(new k(min, iVar2));
            return;
        }
        this.f5918r.g0(min);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        Parcelable parcelable = sparseArray.get(getId());
        if (parcelable instanceof j) {
            int i10 = ((j) parcelable).f5934a;
            sparseArray.put(this.f5918r.getId(), sparseArray.get(i10));
            sparseArray.remove(i10);
        }
        super.dispatchRestoreInstanceState(sparseArray);
        b();
    }

    public final void e(@NonNull e eVar) {
        this.f5911c.f5939a.remove(eVar);
    }

    public final void f() {
        h hVar = this.f5919s;
        if (hVar != null) {
            View d5 = hVar.d(this.f5915i);
            if (d5 == null) {
                return;
            }
            this.f5915i.getClass();
            int O = RecyclerView.n.O(d5);
            if (O != this.f5912d && getScrollState() == 0) {
                this.u.c(O);
            }
            this.f5913e = false;
            return;
        }
        throw new IllegalStateException("Design assumption violated.");
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        this.B.getClass();
        this.B.getClass();
        return "androidx.viewpager.widget.ViewPager";
    }

    public RecyclerView.f getAdapter() {
        return this.f5918r.getAdapter();
    }

    public int getCurrentItem() {
        return this.f5912d;
    }

    public int getItemDecorationCount() {
        return this.f5918r.getItemDecorationCount();
    }

    public int getOffscreenPageLimit() {
        return this.A;
    }

    public int getOrientation() {
        return this.f5915i.f5440x;
    }

    public int getPageSize() {
        int height;
        int paddingBottom;
        i iVar = this.f5918r;
        if (getOrientation() == 0) {
            height = iVar.getWidth() - iVar.getPaddingLeft();
            paddingBottom = iVar.getPaddingRight();
        } else {
            height = iVar.getHeight() - iVar.getPaddingTop();
            paddingBottom = iVar.getPaddingBottom();
        }
        return height - paddingBottom;
    }

    public int getScrollState() {
        return this.f5920t.f5945f;
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i10;
        int i11;
        int m4;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        ViewPager2 viewPager2 = ViewPager2.this;
        if (viewPager2.getAdapter() != null) {
            if (viewPager2.getOrientation() == 1) {
                i10 = viewPager2.getAdapter().m();
                i11 = 0;
            } else {
                i11 = viewPager2.getAdapter().m();
                i10 = 0;
            }
        } else {
            i10 = 0;
            i11 = 0;
        }
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) f.b.a(i10, i11, 0).f33723a);
        RecyclerView.f adapter = viewPager2.getAdapter();
        if (adapter != null && (m4 = adapter.m()) != 0 && viewPager2.f5925z) {
            if (viewPager2.f5912d > 0) {
                accessibilityNodeInfo.addAction(8192);
            }
            if (viewPager2.f5912d < m4 - 1) {
                accessibilityNodeInfo.addAction(4096);
            }
            accessibilityNodeInfo.setScrollable(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int measuredWidth = this.f5918r.getMeasuredWidth();
        int measuredHeight = this.f5918r.getMeasuredHeight();
        int paddingLeft = getPaddingLeft();
        Rect rect = this.f5909a;
        rect.left = paddingLeft;
        rect.right = (i12 - i10) - getPaddingRight();
        rect.top = getPaddingTop();
        rect.bottom = (i13 - i11) - getPaddingBottom();
        Rect rect2 = this.f5910b;
        Gravity.apply(8388659, measuredWidth, measuredHeight, rect, rect2);
        this.f5918r.layout(rect2.left, rect2.top, rect2.right, rect2.bottom);
        if (this.f5913e) {
            f();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        measureChild(this.f5918r, i10, i11);
        int measuredWidth = this.f5918r.getMeasuredWidth();
        int measuredHeight = this.f5918r.getMeasuredHeight();
        int measuredState = this.f5918r.getMeasuredState();
        int paddingRight = getPaddingRight() + getPaddingLeft() + measuredWidth;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + measuredHeight;
        setMeasuredDimension(View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i10, measuredState), View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i11, measuredState << 16));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof j)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        j jVar = (j) parcelable;
        super.onRestoreInstanceState(jVar.getSuperState());
        this.f5916p = jVar.f5935b;
        this.f5917q = jVar.f5936c;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        j jVar = new j(super.onSaveInstanceState());
        jVar.f5934a = this.f5918r.getId();
        int i10 = this.f5916p;
        if (i10 == -1) {
            i10 = this.f5912d;
        }
        jVar.f5935b = i10;
        Parcelable parcelable = this.f5917q;
        if (parcelable != null) {
            jVar.f5936c = parcelable;
        } else {
            Object adapter = this.f5918r.getAdapter();
            if (adapter instanceof e5.j) {
                jVar.f5936c = ((e5.j) adapter).a();
            }
        }
        return jVar;
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        throw new IllegalStateException("ViewPager2 does not support direct child views");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i10, Bundle bundle) {
        boolean z10;
        int currentItem;
        this.B.getClass();
        boolean z11 = false;
        if (i10 != 8192 && i10 != 4096) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            f fVar = this.B;
            fVar.getClass();
            if (i10 == 8192 || i10 == 4096) {
                z11 = true;
            }
            if (z11) {
                ViewPager2 viewPager2 = ViewPager2.this;
                if (i10 == 8192) {
                    currentItem = viewPager2.getCurrentItem() - 1;
                } else {
                    currentItem = viewPager2.getCurrentItem() + 1;
                }
                if (viewPager2.f5925z) {
                    viewPager2.d(currentItem, true);
                }
                return true;
            }
            throw new IllegalStateException();
        }
        return super.performAccessibilityAction(i10, bundle);
    }

    public void setAdapter(RecyclerView.f fVar) {
        RecyclerView.f adapter = this.f5918r.getAdapter();
        f fVar2 = this.B;
        if (adapter != null) {
            adapter.f5550a.unregisterObserver(fVar2.f5929c);
        } else {
            fVar2.getClass();
        }
        a aVar = this.f5914f;
        if (adapter != null) {
            adapter.f5550a.unregisterObserver(aVar);
        }
        this.f5918r.setAdapter(fVar);
        this.f5912d = 0;
        b();
        f fVar3 = this.B;
        fVar3.b();
        if (fVar != null) {
            fVar.A(fVar3.f5929c);
        }
        if (fVar != null) {
            fVar.A(aVar);
        }
    }

    public void setCurrentItem(int i10) {
        c(i10, true);
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        super.setLayoutDirection(i10);
        this.B.b();
    }

    public void setOffscreenPageLimit(int i10) {
        if (i10 < 1 && i10 != -1) {
            throw new IllegalArgumentException("Offscreen page limit must be OFFSCREEN_PAGE_LIMIT_DEFAULT or a number > 0");
        }
        this.A = i10;
        this.f5918r.requestLayout();
    }

    public void setOrientation(int i10) {
        this.f5915i.q1(i10);
        this.B.b();
    }

    public void setPageTransformer(g gVar) {
        if (gVar != null) {
            if (!this.f5924y) {
                this.f5923x = this.f5918r.getItemAnimator();
                this.f5924y = true;
            }
            this.f5918r.setItemAnimator(null);
        } else if (this.f5924y) {
            this.f5918r.setItemAnimator(this.f5923x);
            this.f5923x = null;
            this.f5924y = false;
        }
        this.f5922w.getClass();
        if (gVar == null) {
            return;
        }
        this.f5922w.getClass();
        this.f5922w.getClass();
    }

    public void setUserInputEnabled(boolean z10) {
        this.f5925z = z10;
        this.B.b();
    }

    /* loaded from: classes.dex */
    public static class j extends View.BaseSavedState {
        public static final Parcelable.Creator<j> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f5934a;

        /* renamed from: b, reason: collision with root package name */
        public int f5935b;

        /* renamed from: c, reason: collision with root package name */
        public Parcelable f5936c;

        /* loaded from: classes.dex */
        public static class a implements Parcelable.ClassLoaderCreator<j> {
            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new j(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new j[i10];
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final j createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new j(parcel, classLoader);
            }
        }

        public j() {
            throw null;
        }

        public j(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5934a = parcel.readInt();
            this.f5935b = parcel.readInt();
            this.f5936c = parcel.readParcelable(classLoader);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f5934a);
            parcel.writeInt(this.f5935b);
            parcel.writeParcelable(this.f5936c, i10);
        }

        public j(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    public static abstract class e {
        public void a(int i10) {
        }

        public void c(int i10) {
        }

        public void b(float f10, int i10, int i11) {
        }
    }
}
