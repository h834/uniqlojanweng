package com.google.android.material.bottomsheet;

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
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Property;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.facebook.stetho.server.http.HttpStatus;
import com.facebook.stetho.websocket.CloseCodes;
import com.uniqlo.sg.catalogue.R;
import ed.g;
import ed.k;
import g1.c;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.WeakHashMap;
import v0.a;
import v0.e0;
import v0.p0;
import v0.u0;
import w0.f;
import xc.n;
import xc.o;
import xc.p;

/* loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.c<V> implements yc.b {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public int D;
    public int E;
    public final boolean F;
    public final k G;
    public boolean H;
    public final BottomSheetBehavior<V>.f I;
    public ValueAnimator J;
    public int K;
    public int L;
    public int M;
    public float N;
    public int O;
    public final float P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public g1.c U;
    public boolean V;
    public int W;
    public boolean X;
    public final float Y;
    public int Z;

    /* renamed from: a, reason: collision with root package name */
    public int f9031a;

    /* renamed from: a0, reason: collision with root package name */
    public int f9032a0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f9033b;

    /* renamed from: b0, reason: collision with root package name */
    public int f9034b0;

    /* renamed from: c, reason: collision with root package name */
    public final float f9035c;

    /* renamed from: c0, reason: collision with root package name */
    public WeakReference<V> f9036c0;

    /* renamed from: d, reason: collision with root package name */
    public int f9037d;

    /* renamed from: d0, reason: collision with root package name */
    public WeakReference<View> f9038d0;

    /* renamed from: e, reason: collision with root package name */
    public int f9039e;

    @NonNull
    public final ArrayList<d> e0;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9040f;

    /* renamed from: f0, reason: collision with root package name */
    public VelocityTracker f9041f0;
    public yc.f g0;

    /* renamed from: h0, reason: collision with root package name */
    public int f9042h0;

    /* renamed from: i, reason: collision with root package name */
    public int f9043i;

    /* renamed from: i0, reason: collision with root package name */
    public int f9044i0;

    /* renamed from: j0, reason: collision with root package name */
    public boolean f9045j0;

    /* renamed from: k0, reason: collision with root package name */
    public HashMap f9046k0;

    /* renamed from: l0, reason: collision with root package name */
    public final SparseIntArray f9047l0;

    /* renamed from: m0, reason: collision with root package name */
    public final c f9048m0;

    /* renamed from: p, reason: collision with root package name */
    public final int f9049p;

    /* renamed from: q, reason: collision with root package name */
    public g f9050q;

    /* renamed from: r, reason: collision with root package name */
    public final ColorStateList f9051r;

    /* renamed from: s, reason: collision with root package name */
    public int f9052s;

    /* renamed from: t, reason: collision with root package name */
    public int f9053t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f9054v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f9055w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f9056x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f9057y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f9058z;

    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f9059a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ int f9060b;

        public a(View view, int i10) {
            this.f9059a = view;
            this.f9060b = i10;
        }

        @Override // java.lang.Runnable
        public final void run() {
            BottomSheetBehavior.this.N(this.f9060b, this.f9059a, false);
        }
    }

    /* loaded from: classes2.dex */
    public class b extends AnimatorListenerAdapter {
        public b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            bottomSheetBehavior.L(5);
            WeakReference<V> weakReference = bottomSheetBehavior.f9036c0;
            if (weakReference != null && weakReference.get() != null) {
                bottomSheetBehavior.f9036c0.get().requestLayout();
            }
        }
    }

    /* loaded from: classes2.dex */
    public class c extends c.AbstractC0193c {
        public c() {
        }

        @Override // g1.c.AbstractC0193c
        public final int a(@NonNull View view, int i10) {
            return view.getLeft();
        }

        @Override // g1.c.AbstractC0193c
        public final int b(@NonNull View view, int i10) {
            return fe.b.j(i10, BottomSheetBehavior.this.F(), d(view));
        }

        @Override // g1.c.AbstractC0193c
        public final int d(@NonNull View view) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (bottomSheetBehavior.Q) {
                return bottomSheetBehavior.f9034b0;
            }
            return bottomSheetBehavior.O;
        }

        @Override // g1.c.AbstractC0193c
        public final void f(int i10) {
            if (i10 == 1) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.S) {
                    bottomSheetBehavior.L(1);
                }
            }
        }

        @Override // g1.c.AbstractC0193c
        public final void g(@NonNull View view, int i10, int i11) {
            BottomSheetBehavior.this.B(i11);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
        
            if (java.lang.Math.abs(r5.getTop() - r3.F()) < java.lang.Math.abs(r5.getTop() - r3.M)) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
        
            if (java.lang.Math.abs(r6 - r3.M) < java.lang.Math.abs(r6 - r3.O)) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00b3, code lost:
        
            if (java.lang.Math.abs(r6 - r3.L) < java.lang.Math.abs(r6 - r3.O)) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x00c2, code lost:
        
            if (r6 < java.lang.Math.abs(r6 - r3.O)) goto L50;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00d3, code lost:
        
            if (java.lang.Math.abs(r6 - r7) < java.lang.Math.abs(r6 - r3.O)) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0017, code lost:
        
            if (r6 > r3.M) goto L53;
         */
        @Override // g1.c.AbstractC0193c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(@NonNull View view, float f10, float f11) {
            int i10;
            boolean z10;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            if (f11 < 0.0f) {
                if (!bottomSheetBehavior.f9033b) {
                    int top = view.getTop();
                    System.currentTimeMillis();
                }
                i10 = 3;
            } else if (bottomSheetBehavior.Q && bottomSheetBehavior.M(view, f11)) {
                if (Math.abs(f10) >= Math.abs(f11) || f11 <= bottomSheetBehavior.f9037d) {
                    if (view.getTop() > (bottomSheetBehavior.F() + bottomSheetBehavior.f9034b0) / 2) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        if (!bottomSheetBehavior.f9033b) {
                        }
                        i10 = 3;
                    }
                }
                i10 = 5;
            } else if (f11 != 0.0f && Math.abs(f10) <= Math.abs(f11)) {
                if (!bottomSheetBehavior.f9033b) {
                    int top2 = view.getTop();
                }
                i10 = 4;
            } else {
                int top3 = view.getTop();
                if (!bottomSheetBehavior.f9033b) {
                    int i11 = bottomSheetBehavior.M;
                    if (top3 < i11) {
                    }
                    i10 = 6;
                }
            }
            bottomSheetBehavior.getClass();
            bottomSheetBehavior.N(i10, view, true);
        }

        @Override // g1.c.AbstractC0193c
        public final boolean i(@NonNull View view, int i10) {
            View view2;
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i11 = bottomSheetBehavior.T;
            if (i11 == 1 || bottomSheetBehavior.f9045j0) {
                return false;
            }
            if (i11 == 3 && bottomSheetBehavior.f9042h0 == i10) {
                WeakReference<View> weakReference = bottomSheetBehavior.f9038d0;
                if (weakReference != null) {
                    view2 = weakReference.get();
                } else {
                    view2 = null;
                }
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            System.currentTimeMillis();
            WeakReference<V> weakReference2 = bottomSheetBehavior.f9036c0;
            if (weakReference2 == null || weakReference2.get() != view) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public class f {

        /* renamed from: a, reason: collision with root package name */
        public int f9069a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f9070b;

        /* renamed from: c, reason: collision with root package name */
        public final a f9071c = new a();

        /* loaded from: classes2.dex */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                f fVar = f.this;
                fVar.f9070b = false;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                g1.c cVar = bottomSheetBehavior.U;
                if (cVar != null && cVar.g()) {
                    fVar.a(fVar.f9069a);
                } else if (bottomSheetBehavior.T == 2) {
                    bottomSheetBehavior.L(fVar.f9069a);
                }
            }
        }

        public f() {
        }

        public final void a(int i10) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            WeakReference<V> weakReference = bottomSheetBehavior.f9036c0;
            if (weakReference != null && weakReference.get() != null) {
                this.f9069a = i10;
                if (!this.f9070b) {
                    V v4 = bottomSheetBehavior.f9036c0.get();
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    e0.d.m(v4, this.f9071c);
                    this.f9070b = true;
                }
            }
        }
    }

    public BottomSheetBehavior() {
        this.f9031a = 0;
        this.f9033b = true;
        this.f9052s = -1;
        this.f9053t = -1;
        this.I = new f();
        this.N = 0.5f;
        this.P = -1.0f;
        this.S = true;
        this.T = 4;
        this.Y = 0.1f;
        this.e0 = new ArrayList<>();
        this.f9044i0 = -1;
        this.f9047l0 = new SparseIntArray();
        this.f9048m0 = new c();
    }

    public static View C(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.i.p(view)) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View C = C(viewGroup.getChildAt(i10));
                if (C != null) {
                    return C;
                }
            }
        }
        return null;
    }

    @NonNull
    public static <V extends View> BottomSheetBehavior<V> D(@NonNull V v4) {
        ViewGroup.LayoutParams layoutParams = v4.getLayoutParams();
        if (layoutParams instanceof CoordinatorLayout.f) {
            CoordinatorLayout.c cVar = ((CoordinatorLayout.f) layoutParams).f2990a;
            if (cVar instanceof BottomSheetBehavior) {
                return (BottomSheetBehavior) cVar;
            }
            throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
        }
        throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
    }

    public final int A() {
        int i10;
        if (this.f9040f) {
            return Math.min(Math.max(this.f9043i, this.f9034b0 - ((this.f9032a0 * 9) / 16)), this.Z) + this.D;
        }
        if (!this.f9054v && !this.f9055w && (i10 = this.u) > 0) {
            return Math.max(this.f9039e, i10 + this.f9049p);
        }
        return this.f9039e + this.D;
    }

    public final void B(int i10) {
        float f10;
        float f11;
        V v4 = this.f9036c0.get();
        if (v4 != null) {
            ArrayList<d> arrayList = this.e0;
            if (!arrayList.isEmpty()) {
                int i11 = this.O;
                if (i10 <= i11 && i11 != F()) {
                    int i12 = this.O;
                    f10 = i12 - i10;
                    f11 = i12 - F();
                } else {
                    int i13 = this.O;
                    f10 = i13 - i10;
                    f11 = this.f9034b0 - i13;
                }
                float f12 = f10 / f11;
                for (int i14 = 0; i14 < arrayList.size(); i14++) {
                    arrayList.get(i14).b(v4, f12);
                }
            }
        }
    }

    public final int E(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode != 1073741824) {
            if (size != 0) {
                i12 = Math.min(size, i12);
            }
            return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
    }

    public final int F() {
        int i10;
        if (this.f9033b) {
            return this.L;
        }
        int i11 = this.K;
        if (this.f9058z) {
            i10 = 0;
        } else {
            i10 = this.E;
        }
        return Math.max(i11, i10);
    }

    public final int G(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                if (i10 != 5) {
                    if (i10 == 6) {
                        return this.M;
                    }
                    throw new IllegalArgumentException(x.f("Invalid state to get top offset: ", i10));
                }
                return this.f9034b0;
            }
            return this.O;
        }
        return F();
    }

    public final boolean H() {
        WeakReference<V> weakReference = this.f9036c0;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        int[] iArr = new int[2];
        this.f9036c0.get().getLocationOnScreen(iArr);
        if (iArr[1] != 0) {
            return false;
        }
        return true;
    }

    public final void I(boolean z10) {
        if (this.Q != z10) {
            this.Q = z10;
            if (!z10 && this.T == 5) {
                K(4);
            }
            O();
        }
    }

    public final void J(int i10) {
        boolean z10 = false;
        if (i10 == -1) {
            if (!this.f9040f) {
                this.f9040f = true;
                z10 = true;
            }
        } else if (this.f9040f || this.f9039e != i10) {
            this.f9040f = false;
            this.f9039e = Math.max(0, i10);
            z10 = true;
        }
        if (z10) {
            R();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005f, code lost:
    
        if (v0.e0.g.b(r5) != false) goto L34;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void K(int i10) {
        String str;
        int i11;
        boolean z10 = true;
        if (i10 != 1 && i10 != 2) {
            if (!this.Q && i10 == 5) {
                Log.w("BottomSheetBehavior", "Cannot set state: " + i10);
                return;
            }
            if (i10 == 6 && this.f9033b && G(i10) <= this.L) {
                i11 = 3;
            } else {
                i11 = i10;
            }
            WeakReference<V> weakReference = this.f9036c0;
            if (weakReference != null && weakReference.get() != null) {
                V v4 = this.f9036c0.get();
                a aVar = new a(v4, i11);
                ViewParent parent = v4.getParent();
                if (parent != null && parent.isLayoutRequested()) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                }
                z10 = false;
                if (z10) {
                    v4.post(aVar);
                    return;
                } else {
                    aVar.run();
                    return;
                }
            }
            L(i10);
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

    public final void L(int i10) {
        V v4;
        if (this.T == i10) {
            return;
        }
        this.T = i10;
        WeakReference<V> weakReference = this.f9036c0;
        if (weakReference == null || (v4 = weakReference.get()) == null) {
            return;
        }
        int i11 = 0;
        if (i10 == 3) {
            Q(true);
        } else if (i10 == 6 || i10 == 5 || i10 == 4) {
            Q(false);
        }
        P(i10, true);
        while (true) {
            ArrayList<d> arrayList = this.e0;
            if (i11 < arrayList.size()) {
                arrayList.get(i11).c(v4, i10);
                i11++;
            } else {
                O();
                return;
            }
        }
    }

    public final boolean M(@NonNull View view, float f10) {
        if (this.R) {
            return true;
        }
        if (view.getTop() < this.O) {
            return false;
        }
        if (Math.abs(((f10 * this.Y) + view.getTop()) - this.O) / A() > 0.5f) {
            return true;
        }
        return false;
    }

    public final void N(int i10, View view, boolean z10) {
        boolean z11;
        int G = G(i10);
        g1.c cVar = this.U;
        if (cVar != null && (!z10 ? cVar.s(view, view.getLeft(), G) : cVar.q(view.getLeft(), G))) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            L(2);
            P(i10, true);
            this.I.a(i10);
            return;
        }
        L(i10);
    }

    public final void O() {
        V v4;
        int i10;
        boolean z10;
        v0.a aVar;
        WeakReference<V> weakReference = this.f9036c0;
        if (weakReference != null && (v4 = weakReference.get()) != null) {
            e0.j(v4, 524288);
            e0.g(v4, 0);
            e0.j(v4, 262144);
            e0.g(v4, 0);
            e0.j(v4, 1048576);
            e0.g(v4, 0);
            SparseIntArray sparseIntArray = this.f9047l0;
            int i11 = sparseIntArray.get(0, -1);
            if (i11 != -1) {
                e0.j(v4, i11);
                e0.g(v4, 0);
                sparseIntArray.delete(0);
            }
            int i12 = 6;
            if (!this.f9033b && this.T != 6) {
                String string = v4.getResources().getString(R.string.bottomsheet_action_expand_halfway);
                jc.c cVar = new jc.c(this, 6);
                ArrayList e10 = e0.e(v4);
                int i13 = 0;
                while (true) {
                    if (i13 < e10.size()) {
                        if (TextUtils.equals(string, ((f.a) e10.get(i13)).b())) {
                            i10 = ((f.a) e10.get(i13)).a();
                            break;
                        }
                        i13++;
                    } else {
                        int i14 = 0;
                        int i15 = -1;
                        while (true) {
                            int[] iArr = e0.f32849d;
                            if (i14 >= iArr.length || i15 != -1) {
                                break;
                            }
                            int i16 = iArr[i14];
                            boolean z11 = true;
                            for (int i17 = 0; i17 < e10.size(); i17++) {
                                if (((f.a) e10.get(i17)).a() != i16) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                z11 &= z10;
                            }
                            if (z11) {
                                i15 = i16;
                            }
                            i14++;
                        }
                        i10 = i15;
                    }
                }
                if (i10 != -1) {
                    f.a aVar2 = new f.a(null, i10, string, cVar, null);
                    View.AccessibilityDelegate c10 = e0.c(v4);
                    if (c10 == null) {
                        aVar = null;
                    } else if (c10 instanceof a.C0462a) {
                        aVar = ((a.C0462a) c10).f32830a;
                    } else {
                        aVar = new v0.a(c10);
                    }
                    if (aVar == null) {
                        aVar = new v0.a();
                    }
                    e0.m(v4, aVar);
                    e0.j(v4, aVar2.a());
                    e0.e(v4).add(aVar2);
                    e0.g(v4, 0);
                }
                sparseIntArray.put(0, i10);
            }
            if (this.Q && this.T != 5) {
                e0.k(v4, f.a.f33716j, new jc.c(this, 5));
            }
            int i18 = this.T;
            if (i18 != 3) {
                if (i18 != 4) {
                    if (i18 == 6) {
                        e0.k(v4, f.a.f33715i, new jc.c(this, 4));
                        e0.k(v4, f.a.h, new jc.c(this, 3));
                        return;
                    }
                    return;
                }
                if (this.f9033b) {
                    i12 = 3;
                }
                e0.k(v4, f.a.h, new jc.c(this, i12));
                return;
            }
            if (this.f9033b) {
                i12 = 4;
            }
            e0.k(v4, f.a.f33715i, new jc.c(this, i12));
        }
    }

    public final void P(int i10, boolean z10) {
        boolean z11;
        ValueAnimator valueAnimator;
        if (i10 == 2) {
            return;
        }
        if (this.T == 3 && (this.F || H())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (this.H != z11 && this.f9050q != null) {
            this.H = z11;
            float f10 = 1.0f;
            if (z10 && (valueAnimator = this.J) != null) {
                if (valueAnimator.isRunning()) {
                    this.J.reverse();
                    return;
                }
                float f11 = this.f9050q.f12790a.f12816j;
                if (z11) {
                    f10 = z();
                }
                this.J.setFloatValues(f11, f10);
                this.J.start();
                return;
            }
            ValueAnimator valueAnimator2 = this.J;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.J.cancel();
            }
            g gVar = this.f9050q;
            if (this.H) {
                f10 = z();
            }
            g.b bVar = gVar.f12790a;
            if (bVar.f12816j != f10) {
                bVar.f12816j = f10;
                gVar.f12794e = true;
                gVar.invalidateSelf();
            }
        }
    }

    public final void Q(boolean z10) {
        WeakReference<V> weakReference = this.f9036c0;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (!(parent instanceof CoordinatorLayout)) {
            return;
        }
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
        int childCount = coordinatorLayout.getChildCount();
        if (z10) {
            if (this.f9046k0 == null) {
                this.f9046k0 = new HashMap(childCount);
            } else {
                return;
            }
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = coordinatorLayout.getChildAt(i10);
            if (childAt != this.f9036c0.get() && z10) {
                this.f9046k0.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
            }
        }
        if (!z10) {
            this.f9046k0 = null;
        }
    }

    public final void R() {
        V v4;
        if (this.f9036c0 != null) {
            y();
            if (this.T == 4 && (v4 = this.f9036c0.get()) != null) {
                v4.requestLayout();
            }
        }
    }

    @Override // yc.b
    public final void a(@NonNull androidx.activity.c cVar) {
        yc.f fVar = this.g0;
        if (fVar == null) {
            return;
        }
        fVar.f37489f = cVar;
    }

    @Override // yc.b
    public final void b(@NonNull androidx.activity.c cVar) {
        yc.f fVar = this.g0;
        if (fVar == null) {
            return;
        }
        if (fVar.f37489f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        androidx.activity.c cVar2 = fVar.f37489f;
        fVar.f37489f = cVar;
        if (cVar2 != null) {
            fVar.b(cVar.f2018c);
        }
    }

    @Override // yc.b
    public final void c() {
        yc.f fVar = this.g0;
        if (fVar == null) {
            return;
        }
        androidx.activity.c cVar = fVar.f37489f;
        fVar.f37489f = null;
        int i10 = 4;
        if (cVar != null && Build.VERSION.SDK_INT >= 34) {
            boolean z10 = this.Q;
            int i11 = fVar.f37487d;
            int i12 = fVar.f37486c;
            float f10 = cVar.f2018c;
            if (z10) {
                b bVar = new b();
                V v4 = fVar.f37485b;
                ObjectAnimator ofFloat = ObjectAnimator.ofFloat(v4, (Property<V, Float>) View.TRANSLATION_Y, v4.getScaleY() * v4.getHeight());
                ofFloat.setInterpolator(new u1.b());
                ofFloat.setDuration(ec.a.b(f10, i12, i11));
                ofFloat.addListener(new yc.e(fVar));
                ofFloat.addListener(bVar);
                ofFloat.start();
                return;
            }
            AnimatorSet a10 = fVar.a();
            a10.setDuration(ec.a.b(f10, i12, i11));
            a10.start();
            K(4);
            return;
        }
        if (this.Q) {
            i10 = 5;
        }
        K(i10);
    }

    @Override // yc.b
    public final void d() {
        yc.f fVar = this.g0;
        if (fVar == null) {
            return;
        }
        if (fVar.f37489f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        androidx.activity.c cVar = fVar.f37489f;
        fVar.f37489f = null;
        if (cVar != null) {
            AnimatorSet a10 = fVar.a();
            a10.setDuration(fVar.f37488e);
            a10.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void g(@NonNull CoordinatorLayout.f fVar) {
        this.f9036c0 = null;
        this.U = null;
        this.g0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void j() {
        this.f9036c0 = null;
        this.U = null;
        this.g0 = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean k(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10;
        View view;
        int i10;
        g1.c cVar;
        if (v4.isShown() && this.S) {
            int actionMasked = motionEvent.getActionMasked();
            View view2 = null;
            if (actionMasked == 0) {
                this.f9042h0 = -1;
                this.f9044i0 = -1;
                VelocityTracker velocityTracker = this.f9041f0;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.f9041f0 = null;
                }
            }
            if (this.f9041f0 == null) {
                this.f9041f0 = VelocityTracker.obtain();
            }
            this.f9041f0.addMovement(motionEvent);
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.f9045j0 = false;
                    this.f9042h0 = -1;
                    if (this.V) {
                        this.V = false;
                        return false;
                    }
                }
            } else {
                int x10 = (int) motionEvent.getX();
                this.f9044i0 = (int) motionEvent.getY();
                if (this.T != 2) {
                    WeakReference<View> weakReference = this.f9038d0;
                    if (weakReference != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    if (view != null && coordinatorLayout.p(view, x10, this.f9044i0)) {
                        this.f9042h0 = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.f9045j0 = true;
                    }
                }
                if (this.f9042h0 == -1 && !coordinatorLayout.p(v4, x10, this.f9044i0)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                this.V = z10;
            }
            if (!this.V && (cVar = this.U) != null && cVar.r(motionEvent)) {
                return true;
            }
            WeakReference<View> weakReference2 = this.f9038d0;
            if (weakReference2 != null) {
                view2 = weakReference2.get();
            }
            if (actionMasked != 2 || view2 == null || this.V || this.T == 1 || coordinatorLayout.p(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.U == null || (i10 = this.f9044i0) == -1 || Math.abs(i10 - motionEvent.getY()) <= this.U.f14527b) {
                return false;
            }
            return true;
        }
        this.V = true;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean l(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, int i10) {
        boolean z10;
        WeakHashMap<View, p0> weakHashMap = e0.f32846a;
        if (e0.d.b(coordinatorLayout) && !e0.d.b(v4)) {
            v4.setFitsSystemWindows(true);
        }
        int i11 = 0;
        if (this.f9036c0 == null) {
            this.f9043i = coordinatorLayout.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 >= 29 && !this.f9054v && !this.f9040f) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (this.f9055w || this.f9056x || this.f9057y || this.A || this.B || this.C || z10) {
                e0.i.u(v4, new n(new jc.b(this, z10), new p.b(e0.e.f(v4), v4.getPaddingTop(), e0.e.e(v4), v4.getPaddingBottom())));
                if (e0.g.b(v4)) {
                    e0.h.c(v4);
                } else {
                    v4.addOnAttachStateChangeListener(new o());
                }
            }
            jc.g gVar = new jc.g(v4);
            if (i12 >= 30) {
                v4.setWindowInsetsAnimationCallback(new u0.d.a(gVar));
            } else {
                Object tag = v4.getTag(R.id.tag_on_apply_window_listener);
                View.OnApplyWindowInsetsListener aVar = new u0.c.a(v4, gVar);
                v4.setTag(R.id.tag_window_insets_animation_callback, aVar);
                if (tag == null) {
                    v4.setOnApplyWindowInsetsListener(aVar);
                }
            }
            this.f9036c0 = new WeakReference<>(v4);
            this.g0 = new yc.f(v4);
            g gVar2 = this.f9050q;
            if (gVar2 != null) {
                e0.d.q(v4, gVar2);
                g gVar3 = this.f9050q;
                float f10 = this.P;
                if (f10 == -1.0f) {
                    f10 = e0.i.i(v4);
                }
                gVar3.j(f10);
            } else {
                ColorStateList colorStateList = this.f9051r;
                if (colorStateList != null) {
                    e0.i.q(v4, colorStateList);
                }
            }
            O();
            if (e0.d.c(v4) == 0) {
                e0.d.s(v4, 1);
            }
        }
        if (this.U == null) {
            this.U = new g1.c(coordinatorLayout.getContext(), coordinatorLayout, this.f9048m0);
        }
        int top = v4.getTop();
        coordinatorLayout.r(v4, i10);
        this.f9032a0 = coordinatorLayout.getWidth();
        this.f9034b0 = coordinatorLayout.getHeight();
        int height = v4.getHeight();
        this.Z = height;
        int i13 = this.f9034b0;
        int i14 = i13 - height;
        int i15 = this.E;
        if (i14 < i15) {
            if (this.f9058z) {
                int i16 = this.f9053t;
                if (i16 != -1) {
                    i13 = Math.min(i13, i16);
                }
                this.Z = i13;
            } else {
                int i17 = i13 - i15;
                int i18 = this.f9053t;
                if (i18 != -1) {
                    i17 = Math.min(i17, i18);
                }
                this.Z = i17;
            }
        }
        this.L = Math.max(0, this.f9034b0 - this.Z);
        this.M = (int) ((1.0f - this.N) * this.f9034b0);
        y();
        int i19 = this.T;
        if (i19 == 3) {
            v4.offsetTopAndBottom(F());
        } else if (i19 == 6) {
            v4.offsetTopAndBottom(this.M);
        } else if (this.Q && i19 == 5) {
            v4.offsetTopAndBottom(this.f9034b0);
        } else if (i19 == 4) {
            v4.offsetTopAndBottom(this.O);
        } else if (i19 == 1 || i19 == 2) {
            v4.offsetTopAndBottom(top - v4.getTop());
        }
        P(this.T, false);
        this.f9038d0 = new WeakReference<>(C(v4));
        while (true) {
            ArrayList<d> arrayList = this.e0;
            if (i11 >= arrayList.size()) {
                return true;
            }
            arrayList.get(i11).a(v4);
            i11++;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean m(@NonNull CoordinatorLayout coordinatorLayout, @NonNull View view, int i10, int i11, int i12) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(E(i10, coordinatorLayout.getPaddingRight() + coordinatorLayout.getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, this.f9052s, marginLayoutParams.width), E(i12, coordinatorLayout.getPaddingBottom() + coordinatorLayout.getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + 0, this.f9053t, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean n(@NonNull View view) {
        WeakReference<View> weakReference = this.f9038d0;
        if (weakReference != null && view == weakReference.get() && this.T != 3) {
            return true;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void o(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10, int i11, @NonNull int[] iArr, int i12) {
        View view2;
        if (i12 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.f9038d0;
        if (weakReference != null) {
            view2 = weakReference.get();
        } else {
            view2 = null;
        }
        if (view != view2) {
            return;
        }
        int top = v4.getTop();
        int i13 = top - i11;
        if (i11 > 0) {
            if (i13 < F()) {
                int F = top - F();
                iArr[1] = F;
                int i14 = -F;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                v4.offsetTopAndBottom(i14);
                L(3);
            } else {
                if (!this.S) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, p0> weakHashMap2 = e0.f32846a;
                v4.offsetTopAndBottom(-i11);
                L(1);
            }
        } else if (i11 < 0 && !view.canScrollVertically(-1)) {
            int i15 = this.O;
            if (i13 > i15 && !this.Q) {
                int i16 = top - i15;
                iArr[1] = i16;
                int i17 = -i16;
                WeakHashMap<View, p0> weakHashMap3 = e0.f32846a;
                v4.offsetTopAndBottom(i17);
                L(4);
            } else {
                if (!this.S) {
                    return;
                }
                iArr[1] = i11;
                WeakHashMap<View, p0> weakHashMap4 = e0.f32846a;
                v4.offsetTopAndBottom(-i11);
                L(1);
            }
        }
        B(v4.getTop());
        this.W = i11;
        this.X = true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void s(@NonNull View view, @NonNull Parcelable parcelable) {
        e eVar = (e) parcelable;
        int i10 = this.f9031a;
        if (i10 != 0) {
            if (i10 == -1 || (i10 & 1) == 1) {
                this.f9039e = eVar.f9065d;
            }
            if (i10 == -1 || (i10 & 2) == 2) {
                this.f9033b = eVar.f9066e;
            }
            if (i10 == -1 || (i10 & 4) == 4) {
                this.Q = eVar.f9067f;
            }
            if (i10 == -1 || (i10 & 8) == 8) {
                this.R = eVar.f9068i;
            }
        }
        int i11 = eVar.f9064c;
        if (i11 != 1 && i11 != 2) {
            this.T = i11;
        } else {
            this.T = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    @NonNull
    public final Parcelable t(@NonNull View view) {
        return new e(View.BaseSavedState.EMPTY_STATE, this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean u(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, @NonNull View view2, int i10, int i11) {
        this.W = 0;
        this.X = false;
        if ((i10 & 2) == 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002f, code lost:
    
        if (r3.getTop() <= r1.M) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006f, code lost:
    
        if (java.lang.Math.abs(r2 - r1.L) < java.lang.Math.abs(r2 - r1.O)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x007e, code lost:
    
        if (r2 < java.lang.Math.abs(r2 - r1.O)) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008e, code lost:
    
        if (java.lang.Math.abs(r2 - r4) < java.lang.Math.abs(r2 - r1.O)) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a9, code lost:
    
        if (java.lang.Math.abs(r2 - r1.M) < java.lang.Math.abs(r2 - r1.O)) goto L50;
     */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10) {
        float yVelocity;
        int i11 = 3;
        if (v4.getTop() == F()) {
            L(3);
            return;
        }
        WeakReference<View> weakReference = this.f9038d0;
        if (weakReference != null && view == weakReference.get() && this.X) {
            if (this.W > 0) {
                if (!this.f9033b) {
                }
                N(i11, v4, false);
                this.X = false;
            }
            if (this.Q) {
                VelocityTracker velocityTracker = this.f9041f0;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, this.f9035c);
                    yVelocity = this.f9041f0.getYVelocity(this.f9042h0);
                }
                if (M(v4, yVelocity)) {
                    i11 = 5;
                    N(i11, v4, false);
                    this.X = false;
                }
            }
            if (this.W == 0) {
                int top = v4.getTop();
                if (!this.f9033b) {
                    int i12 = this.M;
                    if (top < i12) {
                    }
                    i11 = 6;
                }
            } else {
                if (!this.f9033b) {
                    int top2 = v4.getTop();
                }
                i11 = 4;
            }
            N(i11, v4, false);
            this.X = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final boolean w(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull MotionEvent motionEvent) {
        boolean z10;
        boolean z11 = false;
        if (!v4.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        int i10 = this.T;
        if (i10 == 1 && actionMasked == 0) {
            return true;
        }
        g1.c cVar = this.U;
        if (cVar != null && (this.S || i10 == 1)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.k(motionEvent);
        }
        if (actionMasked == 0) {
            this.f9042h0 = -1;
            this.f9044i0 = -1;
            VelocityTracker velocityTracker = this.f9041f0;
            if (velocityTracker != null) {
                velocityTracker.recycle();
                this.f9041f0 = null;
            }
        }
        if (this.f9041f0 == null) {
            this.f9041f0 = VelocityTracker.obtain();
        }
        this.f9041f0.addMovement(motionEvent);
        if (this.U != null && (this.S || this.T == 1)) {
            z11 = true;
        }
        if (z11 && actionMasked == 2 && !this.V) {
            float abs = Math.abs(this.f9044i0 - motionEvent.getY());
            g1.c cVar2 = this.U;
            if (abs > cVar2.f14527b) {
                cVar2.b(v4, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.V;
    }

    public final void x(@NonNull d dVar) {
        ArrayList<d> arrayList = this.e0;
        if (!arrayList.contains(dVar)) {
            arrayList.add(dVar);
        }
    }

    public final void y() {
        int A = A();
        if (this.f9033b) {
            this.O = Math.max(this.f9034b0 - A, this.L);
        } else {
            this.O = this.f9034b0 - A;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float z() {
        WeakReference<V> weakReference;
        WindowInsets rootWindowInsets;
        RoundedCorner roundedCorner;
        float f10;
        RoundedCorner roundedCorner2;
        int radius;
        int radius2;
        float f11 = 0.0f;
        if (this.f9050q != null && (weakReference = this.f9036c0) != null && weakReference.get() != null && Build.VERSION.SDK_INT >= 31) {
            V v4 = this.f9036c0.get();
            if (H() && (rootWindowInsets = v4.getRootWindowInsets()) != null) {
                g gVar = this.f9050q;
                float a10 = gVar.f12790a.f12808a.f12834e.a(gVar.h());
                roundedCorner = rootWindowInsets.getRoundedCorner(0);
                if (roundedCorner != null) {
                    radius2 = roundedCorner.getRadius();
                    float f12 = radius2;
                    if (f12 > 0.0f && a10 > 0.0f) {
                        f10 = f12 / a10;
                        g gVar2 = this.f9050q;
                        float a11 = gVar2.f12790a.f12808a.f12835f.a(gVar2.h());
                        roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                        if (roundedCorner2 != null) {
                            radius = roundedCorner2.getRadius();
                            float f13 = radius;
                            if (f13 > 0.0f && a11 > 0.0f) {
                                f11 = f13 / a11;
                            }
                        }
                        return Math.max(f10, f11);
                    }
                }
                f10 = 0.0f;
                g gVar22 = this.f9050q;
                float a112 = gVar22.f12790a.f12808a.f12835f.a(gVar22.h());
                roundedCorner2 = rootWindowInsets.getRoundedCorner(1);
                if (roundedCorner2 != null) {
                }
                return Math.max(f10, f11);
            }
        }
        return 0.0f;
    }

    /* loaded from: classes2.dex */
    public static class e extends f1.a {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public final int f9064c;

        /* renamed from: d, reason: collision with root package name */
        public final int f9065d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f9066e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f9067f;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f9068i;

        /* loaded from: classes2.dex */
        public class a implements Parcelable.ClassLoaderCreator<e> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            public final e createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new e(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            public final Object[] newArray(int i10) {
                return new e[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(@NonNull Parcel parcel) {
                return new e(parcel, (ClassLoader) null);
            }
        }

        public e(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f9064c = parcel.readInt();
            this.f9065d = parcel.readInt();
            this.f9066e = parcel.readInt() == 1;
            this.f9067f = parcel.readInt() == 1;
            this.f9068i = parcel.readInt() == 1;
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(@NonNull Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeInt(this.f9064c);
            parcel.writeInt(this.f9065d);
            parcel.writeInt(this.f9066e ? 1 : 0);
            parcel.writeInt(this.f9067f ? 1 : 0);
            parcel.writeInt(this.f9068i ? 1 : 0);
        }

        public e(AbsSavedState absSavedState, @NonNull BottomSheetBehavior bottomSheetBehavior) {
            super(absSavedState);
            this.f9064c = bottomSheetBehavior.T;
            this.f9065d = bottomSheetBehavior.f9039e;
            this.f9066e = bottomSheetBehavior.f9033b;
            this.f9067f = bottomSheetBehavior.Q;
            this.f9068i = bottomSheetBehavior.R;
        }
    }

    public BottomSheetBehavior(@NonNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int i10;
        this.f9031a = 0;
        this.f9033b = true;
        this.f9052s = -1;
        this.f9053t = -1;
        this.I = new f();
        this.N = 0.5f;
        this.P = -1.0f;
        this.S = true;
        this.T = 4;
        this.Y = 0.1f;
        this.e0 = new ArrayList<>();
        this.f9044i0 = -1;
        this.f9047l0 = new SparseIntArray();
        this.f9048m0 = new c();
        this.f9049p = context.getResources().getDimensionPixelSize(R.dimen.mtrl_min_touch_target_size);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.f457i);
        if (obtainStyledAttributes.hasValue(3)) {
            this.f9051r = bd.c.a(context, obtainStyledAttributes, 3);
        }
        if (obtainStyledAttributes.hasValue(21)) {
            this.G = new k(k.b(context, attributeSet, R.attr.bottomSheetStyle, 2132018215));
        }
        k kVar = this.G;
        if (kVar != null) {
            g gVar = new g(kVar);
            this.f9050q = gVar;
            gVar.i(context);
            ColorStateList colorStateList = this.f9051r;
            if (colorStateList != null) {
                this.f9050q.k(colorStateList);
            } else {
                TypedValue typedValue = new TypedValue();
                context.getTheme().resolveAttribute(android.R.attr.colorBackground, typedValue, true);
                this.f9050q.setTint(typedValue.data);
            }
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(z(), 1.0f);
        this.J = ofFloat;
        ofFloat.setDuration(500L);
        this.J.addUpdateListener(new jc.a(this));
        this.P = obtainStyledAttributes.getDimension(2, -1.0f);
        if (obtainStyledAttributes.hasValue(0)) {
            this.f9052s = obtainStyledAttributes.getDimensionPixelSize(0, -1);
        }
        if (obtainStyledAttributes.hasValue(1)) {
            this.f9053t = obtainStyledAttributes.getDimensionPixelSize(1, -1);
        }
        TypedValue peekValue = obtainStyledAttributes.peekValue(9);
        if (peekValue != null && (i10 = peekValue.data) == -1) {
            J(i10);
        } else {
            J(obtainStyledAttributes.getDimensionPixelSize(9, -1));
        }
        I(obtainStyledAttributes.getBoolean(8, false));
        this.f9054v = obtainStyledAttributes.getBoolean(13, false);
        boolean z10 = obtainStyledAttributes.getBoolean(6, true);
        if (this.f9033b != z10) {
            this.f9033b = z10;
            if (this.f9036c0 != null) {
                y();
            }
            L((this.f9033b && this.T == 6) ? 3 : this.T);
            P(this.T, true);
            O();
        }
        this.R = obtainStyledAttributes.getBoolean(12, false);
        this.S = obtainStyledAttributes.getBoolean(4, true);
        this.f9031a = obtainStyledAttributes.getInt(10, 0);
        float f10 = obtainStyledAttributes.getFloat(7, 0.5f);
        if (f10 > 0.0f && f10 < 1.0f) {
            this.N = f10;
            if (this.f9036c0 != null) {
                this.M = (int) ((1.0f - f10) * this.f9034b0);
            }
            TypedValue peekValue2 = obtainStyledAttributes.peekValue(5);
            if (peekValue2 != null && peekValue2.type == 16) {
                int i11 = peekValue2.data;
                if (i11 >= 0) {
                    this.K = i11;
                    P(this.T, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            } else {
                int dimensionPixelOffset = obtainStyledAttributes.getDimensionPixelOffset(5, 0);
                if (dimensionPixelOffset >= 0) {
                    this.K = dimensionPixelOffset;
                    P(this.T, true);
                } else {
                    throw new IllegalArgumentException("offset must be greater than or equal to 0");
                }
            }
            this.f9037d = obtainStyledAttributes.getInt(11, HttpStatus.HTTP_INTERNAL_SERVER_ERROR);
            this.f9055w = obtainStyledAttributes.getBoolean(17, false);
            this.f9056x = obtainStyledAttributes.getBoolean(18, false);
            this.f9057y = obtainStyledAttributes.getBoolean(19, false);
            this.f9058z = obtainStyledAttributes.getBoolean(20, true);
            this.A = obtainStyledAttributes.getBoolean(14, false);
            this.B = obtainStyledAttributes.getBoolean(15, false);
            this.C = obtainStyledAttributes.getBoolean(16, false);
            this.F = obtainStyledAttributes.getBoolean(23, true);
            obtainStyledAttributes.recycle();
            this.f9035c = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
            return;
        }
        throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
    }

    /* loaded from: classes2.dex */
    public static abstract class d {
        public abstract void b(@NonNull View view, float f10);

        public abstract void c(@NonNull View view, int i10);

        public void a(@NonNull View view) {
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(@NonNull CoordinatorLayout coordinatorLayout, @NonNull V v4, @NonNull View view, int i10, int i11, int i12, int i13, int i14, @NonNull int[] iArr) {
    }
}
