package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.a;
import androidx.recyclerview.widget.a0;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e0;
import androidx.recyclerview.widget.f0;
import androidx.recyclerview.widget.l;
import androidx.recyclerview.widget.p;
import com.facebook.stetho.websocket.CloseCodes;
import com.google.android.gms.common.api.a;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import r0.l;
import v0.a;
import v0.e0;
import v0.g0;
import v0.p0;
import w0.f;
import z0.d;

/* loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements v0.o {
    public static final int[] I0 = {R.attr.nestedScrollingEnabled};
    public static final Class<?>[] J0;
    public static final c K0;
    public boolean A;
    public final int[] A0;
    public boolean B;
    public final int[] B0;
    public boolean C;
    public final ArrayList C0;
    public int D;
    public final b D0;
    public boolean E;
    public boolean E0;
    public boolean F;
    public int F0;
    public boolean G;
    public int G0;
    public int H;
    public final d H0;
    public boolean I;
    public final AccessibilityManager J;
    public ArrayList K;
    public boolean L;
    public boolean M;
    public int N;
    public int O;

    @NonNull
    public j P;
    public EdgeEffect Q;
    public EdgeEffect R;
    public EdgeEffect S;
    public EdgeEffect T;
    public k U;
    public int V;
    public int W;

    /* renamed from: a, reason: collision with root package name */
    public final w f5466a;

    /* renamed from: a0, reason: collision with root package name */
    public VelocityTracker f5467a0;

    /* renamed from: b, reason: collision with root package name */
    public final u f5468b;

    /* renamed from: b0, reason: collision with root package name */
    public int f5469b0;

    /* renamed from: c, reason: collision with root package name */
    public x f5470c;

    /* renamed from: c0, reason: collision with root package name */
    public int f5471c0;

    /* renamed from: d, reason: collision with root package name */
    public androidx.recyclerview.widget.a f5472d;

    /* renamed from: d0, reason: collision with root package name */
    public int f5473d0;

    /* renamed from: e, reason: collision with root package name */
    public androidx.recyclerview.widget.c f5474e;
    public int e0;

    /* renamed from: f, reason: collision with root package name */
    public final f0 f5475f;

    /* renamed from: f0, reason: collision with root package name */
    public int f5476f0;
    public q g0;

    /* renamed from: h0, reason: collision with root package name */
    public final int f5477h0;

    /* renamed from: i, reason: collision with root package name */
    public boolean f5478i;

    /* renamed from: i0, reason: collision with root package name */
    public final int f5479i0;

    /* renamed from: j0, reason: collision with root package name */
    public final float f5480j0;

    /* renamed from: k0, reason: collision with root package name */
    public final float f5481k0;

    /* renamed from: l0, reason: collision with root package name */
    public boolean f5482l0;

    /* renamed from: m0, reason: collision with root package name */
    public final c0 f5483m0;

    /* renamed from: n0, reason: collision with root package name */
    public androidx.recyclerview.widget.p f5484n0;

    /* renamed from: o0, reason: collision with root package name */
    public final p.b f5485o0;

    /* renamed from: p, reason: collision with root package name */
    public final a f5486p;

    /* renamed from: p0, reason: collision with root package name */
    public final a0 f5487p0;

    /* renamed from: q, reason: collision with root package name */
    public final Rect f5488q;

    /* renamed from: q0, reason: collision with root package name */
    public s f5489q0;

    /* renamed from: r, reason: collision with root package name */
    public final Rect f5490r;

    /* renamed from: r0, reason: collision with root package name */
    public ArrayList f5491r0;

    /* renamed from: s, reason: collision with root package name */
    public final RectF f5492s;

    /* renamed from: s0, reason: collision with root package name */
    public boolean f5493s0;

    /* renamed from: t, reason: collision with root package name */
    public f f5494t;

    /* renamed from: t0, reason: collision with root package name */
    public boolean f5495t0;
    public n u;

    /* renamed from: u0, reason: collision with root package name */
    public final l f5496u0;

    /* renamed from: v, reason: collision with root package name */
    public v f5497v;

    /* renamed from: v0, reason: collision with root package name */
    public boolean f5498v0;

    /* renamed from: w, reason: collision with root package name */
    public final ArrayList f5499w;

    /* renamed from: w0, reason: collision with root package name */
    public androidx.recyclerview.widget.a0 f5500w0;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList<m> f5501x;

    /* renamed from: x0, reason: collision with root package name */
    public final int[] f5502x0;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList<r> f5503y;

    /* renamed from: y0, reason: collision with root package name */
    public v0.q f5504y0;

    /* renamed from: z, reason: collision with root package name */
    public r f5505z;

    /* renamed from: z0, reason: collision with root package name */
    public final int[] f5506z0;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.C && !recyclerView.isLayoutRequested()) {
                if (!recyclerView.A) {
                    recyclerView.requestLayout();
                } else if (recyclerView.F) {
                    recyclerView.E = true;
                } else {
                    recyclerView.n();
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public static class a0 {

        /* renamed from: a, reason: collision with root package name */
        public int f5508a = -1;

        /* renamed from: b, reason: collision with root package name */
        public int f5509b = 0;

        /* renamed from: c, reason: collision with root package name */
        public int f5510c = 0;

        /* renamed from: d, reason: collision with root package name */
        public int f5511d = 1;

        /* renamed from: e, reason: collision with root package name */
        public int f5512e = 0;

        /* renamed from: f, reason: collision with root package name */
        public boolean f5513f = false;

        /* renamed from: g, reason: collision with root package name */
        public boolean f5514g = false;
        public boolean h = false;

        /* renamed from: i, reason: collision with root package name */
        public boolean f5515i = false;

        /* renamed from: j, reason: collision with root package name */
        public boolean f5516j = false;

        /* renamed from: k, reason: collision with root package name */
        public boolean f5517k = false;

        /* renamed from: l, reason: collision with root package name */
        public int f5518l;

        /* renamed from: m, reason: collision with root package name */
        public long f5519m;

        /* renamed from: n, reason: collision with root package name */
        public int f5520n;

        public final void a(int i10) {
            if ((this.f5511d & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f5511d));
        }

        public final int b() {
            if (this.f5514g) {
                return this.f5509b - this.f5510c;
            }
            return this.f5512e;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("State{mTargetPosition=");
            sb2.append(this.f5508a);
            sb2.append(", mData=null, mItemCount=");
            sb2.append(this.f5512e);
            sb2.append(", mIsMeasuring=");
            sb2.append(this.f5515i);
            sb2.append(", mPreviousLayoutItemCount=");
            sb2.append(this.f5509b);
            sb2.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
            sb2.append(this.f5510c);
            sb2.append(", mStructureChanged=");
            sb2.append(this.f5513f);
            sb2.append(", mInPreLayout=");
            sb2.append(this.f5514g);
            sb2.append(", mRunSimpleAnimations=");
            sb2.append(this.f5516j);
            sb2.append(", mRunPredictiveAnimations=");
            return a0.f.l(sb2, this.f5517k, '}');
        }
    }

    /* loaded from: classes.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long j10;
            long j11;
            RecyclerView recyclerView = RecyclerView.this;
            k kVar = recyclerView.U;
            if (kVar != null) {
                androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) kVar;
                ArrayList<d0> arrayList = lVar.h;
                boolean z10 = !arrayList.isEmpty();
                ArrayList<l.b> arrayList2 = lVar.f5721j;
                boolean z11 = !arrayList2.isEmpty();
                ArrayList<l.a> arrayList3 = lVar.f5722k;
                boolean z12 = !arrayList3.isEmpty();
                ArrayList<d0> arrayList4 = lVar.f5720i;
                boolean z13 = !arrayList4.isEmpty();
                if (z10 || z11 || z13 || z12) {
                    Iterator<d0> it = arrayList.iterator();
                    while (true) {
                        boolean hasNext = it.hasNext();
                        j10 = lVar.f5556d;
                        if (!hasNext) {
                            break;
                        }
                        d0 next = it.next();
                        View view = next.f5531a;
                        ViewPropertyAnimator animate = view.animate();
                        lVar.f5728q.add(next);
                        animate.setDuration(j10).alpha(0.0f).setListener(new androidx.recyclerview.widget.g(view, animate, lVar, next)).start();
                        it = it;
                    }
                    arrayList.clear();
                    if (z11) {
                        ArrayList<l.b> arrayList5 = new ArrayList<>();
                        arrayList5.addAll(arrayList2);
                        lVar.f5724m.add(arrayList5);
                        arrayList2.clear();
                        androidx.recyclerview.widget.d dVar = new androidx.recyclerview.widget.d(lVar, arrayList5);
                        if (z10) {
                            View view2 = arrayList5.get(0).f5736a.f5531a;
                            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                            e0.d.n(view2, dVar, j10);
                        } else {
                            dVar.run();
                        }
                    }
                    if (z12) {
                        ArrayList<l.a> arrayList6 = new ArrayList<>();
                        arrayList6.addAll(arrayList3);
                        lVar.f5725n.add(arrayList6);
                        arrayList3.clear();
                        androidx.recyclerview.widget.e eVar = new androidx.recyclerview.widget.e(lVar, arrayList6);
                        if (z10) {
                            View view3 = arrayList6.get(0).f5730a.f5531a;
                            WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
                            e0.d.n(view3, eVar, j10);
                        } else {
                            eVar.run();
                        }
                    }
                    if (z13) {
                        ArrayList<d0> arrayList7 = new ArrayList<>();
                        arrayList7.addAll(arrayList4);
                        lVar.f5723l.add(arrayList7);
                        arrayList4.clear();
                        androidx.recyclerview.widget.f fVar = new androidx.recyclerview.widget.f(lVar, arrayList7);
                        if (!z10 && !z11 && !z12) {
                            fVar.run();
                        } else {
                            long j12 = 0;
                            if (!z10) {
                                j10 = 0;
                            }
                            if (z11) {
                                j11 = lVar.f5557e;
                            } else {
                                j11 = 0;
                            }
                            if (z12) {
                                j12 = lVar.f5558f;
                            }
                            long max = Math.max(j11, j12) + j10;
                            View view4 = arrayList7.get(0).f5531a;
                            WeakHashMap<View, p0> weakHashMap3 = v0.e0.f32846a;
                            e0.d.n(view4, fVar, max);
                        }
                    }
                }
            }
            recyclerView.f5498v0 = false;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class b0 {
    }

    /* loaded from: classes.dex */
    public class c implements Interpolator {
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* loaded from: classes.dex */
    public class c0 implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public int f5522a;

        /* renamed from: b, reason: collision with root package name */
        public int f5523b;

        /* renamed from: c, reason: collision with root package name */
        public OverScroller f5524c;

        /* renamed from: d, reason: collision with root package name */
        public Interpolator f5525d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f5526e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f5527f;

        public c0() {
            c cVar = RecyclerView.K0;
            this.f5525d = cVar;
            this.f5526e = false;
            this.f5527f = false;
            this.f5524c = new OverScroller(RecyclerView.this.getContext(), cVar);
        }

        public final void a() {
            if (this.f5526e) {
                this.f5527f = true;
                return;
            }
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.removeCallbacks(this);
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.d.m(recyclerView, this);
        }

        public final void b(int i10, int i11, int i12, Interpolator interpolator) {
            boolean z10;
            int height;
            RecyclerView recyclerView = RecyclerView.this;
            if (i12 == Integer.MIN_VALUE) {
                int abs = Math.abs(i10);
                int abs2 = Math.abs(i11);
                if (abs > abs2) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    height = recyclerView.getWidth();
                } else {
                    height = recyclerView.getHeight();
                }
                if (!z10) {
                    abs = abs2;
                }
                i12 = Math.min((int) (((abs / height) + 1.0f) * 300.0f), 2000);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.K0;
            }
            if (this.f5525d != interpolator) {
                this.f5525d = interpolator;
                this.f5524c = new OverScroller(recyclerView.getContext(), interpolator);
            }
            this.f5523b = 0;
            this.f5522a = 0;
            recyclerView.setScrollState(2);
            this.f5524c.startScroll(0, 0, i10, i11, i13);
            a();
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10;
            int i11;
            int i12;
            int i13;
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            int i14;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.u == null) {
                recyclerView.removeCallbacks(this);
                this.f5524c.abortAnimation();
                return;
            }
            this.f5527f = false;
            this.f5526e = true;
            recyclerView.n();
            OverScroller overScroller = this.f5524c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i15 = currX - this.f5522a;
                int i16 = currY - this.f5523b;
                this.f5522a = currX;
                this.f5523b = currY;
                int[] iArr = recyclerView.B0;
                iArr[0] = 0;
                iArr[1] = 0;
                boolean t7 = recyclerView.t(i15, i16, 1, iArr, null);
                int[] iArr2 = recyclerView.B0;
                if (t7) {
                    i15 -= iArr2[0];
                    i16 -= iArr2[1];
                }
                if (recyclerView.getOverScrollMode() != 2) {
                    recyclerView.m(i15, i16);
                }
                if (recyclerView.f5494t != null) {
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    recyclerView.d0(i15, i16, iArr2);
                    int i17 = iArr2[0];
                    int i18 = iArr2[1];
                    int i19 = i15 - i17;
                    int i20 = i16 - i18;
                    z zVar = recyclerView.u.f5566e;
                    if (zVar != null && !zVar.f5604d && zVar.f5605e) {
                        int b9 = recyclerView.f5487p0.b();
                        if (b9 == 0) {
                            zVar.d();
                        } else if (zVar.f5601a >= b9) {
                            zVar.f5601a = b9 - 1;
                            zVar.b(i17, i18);
                        } else {
                            zVar.b(i17, i18);
                        }
                    }
                    i13 = i17;
                    i10 = i19;
                    i11 = i20;
                    i12 = i18;
                } else {
                    i10 = i15;
                    i11 = i16;
                    i12 = 0;
                    i13 = 0;
                }
                if (!recyclerView.f5501x.isEmpty()) {
                    recyclerView.invalidate();
                }
                int[] iArr3 = recyclerView.B0;
                iArr3[0] = 0;
                iArr3[1] = 0;
                int i21 = i12;
                recyclerView.u(i13, i12, i10, i11, null, 1, iArr3);
                int i22 = i10 - iArr2[0];
                int i23 = i11 - iArr2[1];
                if (i13 != 0 || i21 != 0) {
                    recyclerView.v(i13, i21);
                }
                if (!recyclerView.awakenScrollBars()) {
                    recyclerView.invalidate();
                }
                if (overScroller.getCurrX() == overScroller.getFinalX()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (overScroller.getCurrY() == overScroller.getFinalY()) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!overScroller.isFinished() && ((!z10 && i22 == 0) || (!z11 && i23 == 0))) {
                    z12 = false;
                } else {
                    z12 = true;
                }
                z zVar2 = recyclerView.u.f5566e;
                if (zVar2 != null && zVar2.f5604d) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (!z13 && z12) {
                    if (recyclerView.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i22 < 0) {
                            i14 = -currVelocity;
                        } else if (i22 > 0) {
                            i14 = currVelocity;
                        } else {
                            i14 = 0;
                        }
                        if (i23 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i23 <= 0) {
                            currVelocity = 0;
                        }
                        if (i14 < 0) {
                            recyclerView.x();
                            if (recyclerView.Q.isFinished()) {
                                recyclerView.Q.onAbsorb(-i14);
                            }
                        } else if (i14 > 0) {
                            recyclerView.y();
                            if (recyclerView.S.isFinished()) {
                                recyclerView.S.onAbsorb(i14);
                            }
                        }
                        if (currVelocity < 0) {
                            recyclerView.z();
                            if (recyclerView.R.isFinished()) {
                                recyclerView.R.onAbsorb(-currVelocity);
                            }
                        } else if (currVelocity > 0) {
                            recyclerView.w();
                            if (recyclerView.T.isFinished()) {
                                recyclerView.T.onAbsorb(currVelocity);
                            }
                        }
                        if (i14 != 0 || currVelocity != 0) {
                            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                            e0.d.k(recyclerView);
                        }
                    }
                    p.b bVar = recyclerView.f5485o0;
                    int[] iArr4 = bVar.f5805c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    bVar.f5806d = 0;
                } else {
                    a();
                    androidx.recyclerview.widget.p pVar = recyclerView.f5484n0;
                    if (pVar != null) {
                        pVar.a(recyclerView, i13, i21);
                    }
                }
            }
            z zVar3 = recyclerView.u.f5566e;
            if (zVar3 != null && zVar3.f5604d) {
                zVar3.b(0, 0);
            }
            this.f5526e = false;
            if (this.f5527f) {
                recyclerView.removeCallbacks(this);
                WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
                e0.d.m(recyclerView, this);
            } else {
                recyclerView.setScrollState(0);
                recyclerView.a(1);
            }
        }
    }

    /* loaded from: classes.dex */
    public class d {
        public d() {
        }

        public final void a(d0 d0Var, k.c cVar, k.c cVar2) {
            boolean z10;
            int i10;
            int i11;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.getClass();
            d0Var.o(false);
            androidx.recyclerview.widget.c0 c0Var = (androidx.recyclerview.widget.c0) recyclerView.U;
            c0Var.getClass();
            if (cVar != null && ((i10 = cVar.f5559a) != (i11 = cVar2.f5559a) || cVar.f5560b != cVar2.f5560b)) {
                z10 = c0Var.g(d0Var, i10, cVar.f5560b, i11, cVar2.f5560b);
            } else {
                androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) c0Var;
                lVar.l(d0Var);
                d0Var.f5531a.setAlpha(0.0f);
                lVar.f5720i.add(d0Var);
                z10 = true;
            }
            if (z10) {
                recyclerView.W();
            }
        }

        public final void b(d0 d0Var, @NonNull k.c cVar, k.c cVar2) {
            int i10;
            int i11;
            boolean z10;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f5468b.k(d0Var);
            recyclerView.g(d0Var);
            d0Var.o(false);
            androidx.recyclerview.widget.c0 c0Var = (androidx.recyclerview.widget.c0) recyclerView.U;
            c0Var.getClass();
            int i12 = cVar.f5559a;
            int i13 = cVar.f5560b;
            View view = d0Var.f5531a;
            if (cVar2 == null) {
                i10 = view.getLeft();
            } else {
                i10 = cVar2.f5559a;
            }
            int i14 = i10;
            if (cVar2 == null) {
                i11 = view.getTop();
            } else {
                i11 = cVar2.f5560b;
            }
            int i15 = i11;
            if (!d0Var.j() && (i12 != i14 || i13 != i15)) {
                view.layout(i14, i15, view.getWidth() + i14, view.getHeight() + i15);
                z10 = c0Var.g(d0Var, i12, i13, i14, i15);
            } else {
                androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) c0Var;
                lVar.l(d0Var);
                lVar.h.add(d0Var);
                z10 = true;
            }
            if (z10) {
                recyclerView.W();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class d0 {

        /* renamed from: t, reason: collision with root package name */
        public static final List<Object> f5530t = Collections.emptyList();

        /* renamed from: a, reason: collision with root package name */
        @NonNull
        public final View f5531a;

        /* renamed from: b, reason: collision with root package name */
        public WeakReference<RecyclerView> f5532b;

        /* renamed from: j, reason: collision with root package name */
        public int f5539j;

        /* renamed from: r, reason: collision with root package name */
        public RecyclerView f5547r;

        /* renamed from: s, reason: collision with root package name */
        public f<? extends d0> f5548s;

        /* renamed from: c, reason: collision with root package name */
        public int f5533c = -1;

        /* renamed from: d, reason: collision with root package name */
        public int f5534d = -1;

        /* renamed from: e, reason: collision with root package name */
        public long f5535e = -1;

        /* renamed from: f, reason: collision with root package name */
        public int f5536f = -1;

        /* renamed from: g, reason: collision with root package name */
        public int f5537g = -1;
        public d0 h = null;

        /* renamed from: i, reason: collision with root package name */
        public d0 f5538i = null;

        /* renamed from: k, reason: collision with root package name */
        public ArrayList f5540k = null;

        /* renamed from: l, reason: collision with root package name */
        public List<Object> f5541l = null;

        /* renamed from: m, reason: collision with root package name */
        public int f5542m = 0;

        /* renamed from: n, reason: collision with root package name */
        public u f5543n = null;

        /* renamed from: o, reason: collision with root package name */
        public boolean f5544o = false;

        /* renamed from: p, reason: collision with root package name */
        public int f5545p = 0;

        /* renamed from: q, reason: collision with root package name */
        public int f5546q = -1;

        public d0(@NonNull View view) {
            if (view != null) {
                this.f5531a = view;
                return;
            }
            throw new IllegalArgumentException("itemView may not be null");
        }

        public final void a(Object obj) {
            if (obj == null) {
                b(1024);
                return;
            }
            if ((1024 & this.f5539j) == 0) {
                if (this.f5540k == null) {
                    ArrayList arrayList = new ArrayList();
                    this.f5540k = arrayList;
                    this.f5541l = Collections.unmodifiableList(arrayList);
                }
                this.f5540k.add(obj);
            }
        }

        public final void b(int i10) {
            this.f5539j = i10 | this.f5539j;
        }

        @Deprecated
        public final int c() {
            RecyclerView recyclerView;
            f<? extends d0> adapter;
            int H;
            if (this.f5548s == null || (recyclerView = this.f5547r) == null || (adapter = recyclerView.getAdapter()) == null || (H = this.f5547r.H(this)) == -1 || this.f5548s != adapter) {
                return -1;
            }
            return H;
        }

        public final int d() {
            int i10 = this.f5537g;
            if (i10 == -1) {
                return this.f5533c;
            }
            return i10;
        }

        public final List<Object> e() {
            ArrayList arrayList;
            if ((this.f5539j & 1024) == 0 && (arrayList = this.f5540k) != null && arrayList.size() != 0) {
                return this.f5541l;
            }
            return f5530t;
        }

        public final boolean f() {
            View view = this.f5531a;
            if (view.getParent() != null && view.getParent() != this.f5547r) {
                return true;
            }
            return false;
        }

        public final boolean g() {
            if ((this.f5539j & 1) != 0) {
                return true;
            }
            return false;
        }

        public final boolean h() {
            if ((this.f5539j & 4) != 0) {
                return true;
            }
            return false;
        }

        public final boolean i() {
            if ((this.f5539j & 16) == 0) {
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                if (!e0.d.i(this.f5531a)) {
                    return true;
                }
            }
            return false;
        }

        public final boolean j() {
            if ((this.f5539j & 8) != 0) {
                return true;
            }
            return false;
        }

        public final boolean k() {
            if (this.f5543n != null) {
                return true;
            }
            return false;
        }

        public final boolean l() {
            if ((this.f5539j & 256) != 0) {
                return true;
            }
            return false;
        }

        public final void m(int i10, boolean z10) {
            if (this.f5534d == -1) {
                this.f5534d = this.f5533c;
            }
            if (this.f5537g == -1) {
                this.f5537g = this.f5533c;
            }
            if (z10) {
                this.f5537g += i10;
            }
            this.f5533c += i10;
            View view = this.f5531a;
            if (view.getLayoutParams() != null) {
                ((o) view.getLayoutParams()).f5584c = true;
            }
        }

        public final void n() {
            this.f5539j = 0;
            this.f5533c = -1;
            this.f5534d = -1;
            this.f5535e = -1L;
            this.f5537g = -1;
            this.f5542m = 0;
            this.h = null;
            this.f5538i = null;
            ArrayList arrayList = this.f5540k;
            if (arrayList != null) {
                arrayList.clear();
            }
            this.f5539j &= -1025;
            this.f5545p = 0;
            this.f5546q = -1;
            RecyclerView.k(this);
        }

        public final void o(boolean z10) {
            int i10;
            int i11 = this.f5542m;
            if (z10) {
                i10 = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
            this.f5542m = i10;
            if (i10 < 0) {
                this.f5542m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i10 == 1) {
                this.f5539j |= 16;
            } else if (z10 && i10 == 0) {
                this.f5539j &= -17;
            }
        }

        public final boolean p() {
            if ((this.f5539j & 128) != 0) {
                return true;
            }
            return false;
        }

        public final boolean q() {
            if ((this.f5539j & 32) != 0) {
                return true;
            }
            return false;
        }

        public final String toString() {
            String simpleName;
            boolean z10;
            String str;
            if (getClass().isAnonymousClass()) {
                simpleName = "ViewHolder";
            } else {
                simpleName = getClass().getSimpleName();
            }
            StringBuilder m4 = a2.p.m(simpleName, "{");
            m4.append(Integer.toHexString(hashCode()));
            m4.append(" position=");
            m4.append(this.f5533c);
            m4.append(" id=");
            m4.append(this.f5535e);
            m4.append(", oldPos=");
            m4.append(this.f5534d);
            m4.append(", pLpos:");
            m4.append(this.f5537g);
            StringBuilder sb2 = new StringBuilder(m4.toString());
            if (k()) {
                sb2.append(" scrap ");
                if (this.f5544o) {
                    str = "[changeScrap]";
                } else {
                    str = "[attachedScrap]";
                }
                sb2.append(str);
            }
            if (h()) {
                sb2.append(" invalid");
            }
            if (!g()) {
                sb2.append(" unbound");
            }
            boolean z11 = true;
            if ((this.f5539j & 2) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                sb2.append(" update");
            }
            if (j()) {
                sb2.append(" removed");
            }
            if (p()) {
                sb2.append(" ignored");
            }
            if (l()) {
                sb2.append(" tmpDetached");
            }
            if (!i()) {
                sb2.append(" not recyclable(" + this.f5542m + ")");
            }
            if ((this.f5539j & 512) == 0 && !h()) {
                z11 = false;
            }
            if (z11) {
                sb2.append(" undefined adapter position");
            }
            if (this.f5531a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class e {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f5549a;

        static {
            int[] iArr = new int[f.a.values().length];
            f5549a = iArr;
            try {
                iArr[f.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5549a[f.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class g extends Observable<h> {
        public final boolean a() {
            return !((Observable) this).mObservers.isEmpty();
        }

        public final void b() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).a();
            }
        }

        public final void c(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).e(i10, i11);
            }
        }

        public final void d(Object obj, int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).c(obj, i10, i11);
            }
        }

        public final void e(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).d(i10, i11);
            }
        }

        public final void f(int i10, int i11) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).f(i10, i11);
            }
        }

        public final void g() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((h) ((Observable) this).mObservers.get(size)).g();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface i {
    }

    /* loaded from: classes.dex */
    public static class j {
    }

    /* loaded from: classes.dex */
    public static abstract class k {

        /* renamed from: a, reason: collision with root package name */
        public b f5553a = null;

        /* renamed from: b, reason: collision with root package name */
        public final ArrayList<a> f5554b = new ArrayList<>();

        /* renamed from: c, reason: collision with root package name */
        public final long f5555c = 120;

        /* renamed from: d, reason: collision with root package name */
        public final long f5556d = 120;

        /* renamed from: e, reason: collision with root package name */
        public final long f5557e = 250;

        /* renamed from: f, reason: collision with root package name */
        public final long f5558f = 250;

        /* loaded from: classes.dex */
        public interface a {
            void a();
        }

        /* loaded from: classes.dex */
        public interface b {
        }

        /* loaded from: classes.dex */
        public static class c {

            /* renamed from: a, reason: collision with root package name */
            public int f5559a;

            /* renamed from: b, reason: collision with root package name */
            public int f5560b;

            @NonNull
            public final void a(@NonNull d0 d0Var) {
                View view = d0Var.f5531a;
                this.f5559a = view.getLeft();
                this.f5560b = view.getTop();
                view.getRight();
                view.getBottom();
            }
        }

        public static void b(d0 d0Var) {
            RecyclerView recyclerView;
            int i10 = d0Var.f5539j & 14;
            if (!d0Var.h() && (i10 & 4) == 0 && (recyclerView = d0Var.f5547r) != null) {
                recyclerView.H(d0Var);
            }
        }

        public abstract boolean a(@NonNull d0 d0Var, @NonNull d0 d0Var2, @NonNull c cVar, @NonNull c cVar2);

        public final void c(@NonNull d0 d0Var) {
            boolean z10;
            b bVar = this.f5553a;
            if (bVar != null) {
                l lVar = (l) bVar;
                boolean z11 = true;
                d0Var.o(true);
                if (d0Var.h != null && d0Var.f5538i == null) {
                    d0Var.h = null;
                }
                d0Var.f5538i = null;
                if ((d0Var.f5539j & 16) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.h0();
                    androidx.recyclerview.widget.c cVar = recyclerView.f5474e;
                    androidx.recyclerview.widget.y yVar = (androidx.recyclerview.widget.y) cVar.f5668a;
                    RecyclerView recyclerView2 = yVar.f5835a;
                    View view = d0Var.f5531a;
                    int indexOfChild = recyclerView2.indexOfChild(view);
                    if (indexOfChild == -1) {
                        cVar.l(view);
                    } else {
                        c.a aVar = cVar.f5669b;
                        if (aVar.d(indexOfChild)) {
                            aVar.f(indexOfChild);
                            cVar.l(view);
                            yVar.b(indexOfChild);
                        } else {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        d0 M = RecyclerView.M(view);
                        u uVar = recyclerView.f5468b;
                        uVar.k(M);
                        uVar.h(M);
                    }
                    recyclerView.i0(!z11);
                    if (!z11 && d0Var.l()) {
                        recyclerView.removeDetachedView(view, false);
                    }
                }
            }
        }

        public abstract void d(@NonNull d0 d0Var);

        public abstract void e();

        public abstract boolean f();
    }

    /* loaded from: classes.dex */
    public class l implements k.b {
        public l() {
        }
    }

    /* loaded from: classes.dex */
    public interface p {
        void a(@NonNull View view);

        void b(@NonNull View view);
    }

    /* loaded from: classes.dex */
    public static abstract class q {
    }

    /* loaded from: classes.dex */
    public interface r {
        void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);

        void b();

        boolean c(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent);
    }

    /* loaded from: classes.dex */
    public static class t {

        /* renamed from: a, reason: collision with root package name */
        public final SparseArray<a> f5586a = new SparseArray<>();

        /* renamed from: b, reason: collision with root package name */
        public int f5587b = 0;

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: a, reason: collision with root package name */
            public final ArrayList<d0> f5588a = new ArrayList<>();

            /* renamed from: b, reason: collision with root package name */
            public final int f5589b = 5;

            /* renamed from: c, reason: collision with root package name */
            public long f5590c = 0;

            /* renamed from: d, reason: collision with root package name */
            public long f5591d = 0;
        }

        public final a a(int i10) {
            SparseArray<a> sparseArray = this.f5586a;
            a aVar = sparseArray.get(i10);
            if (aVar == null) {
                a aVar2 = new a();
                sparseArray.put(i10, aVar2);
                return aVar2;
            }
            return aVar;
        }
    }

    /* loaded from: classes.dex */
    public final class u {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList<d0> f5592a;

        /* renamed from: b, reason: collision with root package name */
        public ArrayList<d0> f5593b;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList<d0> f5594c;

        /* renamed from: d, reason: collision with root package name */
        public final List<d0> f5595d;

        /* renamed from: e, reason: collision with root package name */
        public int f5596e;

        /* renamed from: f, reason: collision with root package name */
        public int f5597f;

        /* renamed from: g, reason: collision with root package name */
        public t f5598g;

        public u() {
            ArrayList<d0> arrayList = new ArrayList<>();
            this.f5592a = arrayList;
            this.f5593b = null;
            this.f5594c = new ArrayList<>();
            this.f5595d = Collections.unmodifiableList(arrayList);
            this.f5596e = 2;
            this.f5597f = 2;
        }

        public final void a(@NonNull d0 d0Var, boolean z10) {
            v0.a aVar;
            RecyclerView.k(d0Var);
            RecyclerView recyclerView = RecyclerView.this;
            androidx.recyclerview.widget.a0 a0Var = recyclerView.f5500w0;
            if (a0Var != null) {
                a0.a aVar2 = a0Var.f5660e;
                boolean z11 = aVar2 instanceof a0.a;
                View view = d0Var.f5531a;
                if (z11) {
                    aVar = (v0.a) aVar2.f5662e.remove(view);
                } else {
                    aVar = null;
                }
                v0.e0.m(view, aVar);
            }
            if (z10) {
                v vVar = recyclerView.f5497v;
                if (vVar != null) {
                    vVar.a();
                }
                ArrayList arrayList = recyclerView.f5499w;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((v) arrayList.get(i10)).a();
                }
                f fVar = recyclerView.f5494t;
                if (fVar != null) {
                    fVar.z(d0Var);
                }
                if (recyclerView.f5487p0 != null) {
                    recyclerView.f5475f.d(d0Var);
                }
            }
            d0Var.f5548s = null;
            d0Var.f5547r = null;
            t c10 = c();
            c10.getClass();
            int i11 = d0Var.f5536f;
            ArrayList<d0> arrayList2 = c10.a(i11).f5588a;
            if (c10.f5586a.get(i11).f5589b > arrayList2.size()) {
                d0Var.n();
                arrayList2.add(d0Var);
            }
        }

        public final int b(int i10) {
            RecyclerView recyclerView = RecyclerView.this;
            if (i10 >= 0 && i10 < recyclerView.f5487p0.b()) {
                if (!recyclerView.f5487p0.f5514g) {
                    return i10;
                }
                return recyclerView.f5472d.f(i10, 0);
            }
            StringBuilder l10 = a2.p.l("invalid position ", i10, ". State item count is ");
            l10.append(recyclerView.f5487p0.b());
            l10.append(recyclerView.A());
            throw new IndexOutOfBoundsException(l10.toString());
        }

        public final t c() {
            if (this.f5598g == null) {
                this.f5598g = new t();
            }
            return this.f5598g;
        }

        @NonNull
        public final View d(int i10) {
            return j(i10, Long.MAX_VALUE).f5531a;
        }

        public final void e() {
            ArrayList<d0> arrayList = this.f5594c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                f(size);
            }
            arrayList.clear();
            int[] iArr = RecyclerView.I0;
            p.b bVar = RecyclerView.this.f5485o0;
            int[] iArr2 = bVar.f5805c;
            if (iArr2 != null) {
                Arrays.fill(iArr2, -1);
            }
            bVar.f5806d = 0;
        }

        public final void f(int i10) {
            ArrayList<d0> arrayList = this.f5594c;
            a(arrayList.get(i10), true);
            arrayList.remove(i10);
        }

        public final void g(@NonNull View view) {
            d0 M = RecyclerView.M(view);
            boolean l10 = M.l();
            RecyclerView recyclerView = RecyclerView.this;
            if (l10) {
                recyclerView.removeDetachedView(view, false);
            }
            if (M.k()) {
                M.f5543n.k(M);
            } else if (M.q()) {
                M.f5539j &= -33;
            }
            h(M);
            if (recyclerView.U != null && !M.i()) {
                recyclerView.U.d(M);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x008b, code lost:
        
            if (r6 == false) goto L52;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x008d, code lost:
        
            r5 = r5 - 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:57:0x008f, code lost:
        
            if (r5 < 0) goto L88;
         */
        /* JADX WARN: Code restructure failed: missing block: B:58:0x0091, code lost:
        
            r6 = r4.get(r5).f5533c;
         */
        /* JADX WARN: Code restructure failed: missing block: B:59:0x009b, code lost:
        
            if (r7.f5805c == null) goto L62;
         */
        /* JADX WARN: Code restructure failed: missing block: B:60:0x009d, code lost:
        
            r8 = r7.f5806d * 2;
            r9 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x00a2, code lost:
        
            if (r9 >= r8) goto L92;
         */
        /* JADX WARN: Code restructure failed: missing block: B:63:0x00a8, code lost:
        
            if (r7.f5805c[r9] != r6) goto L61;
         */
        /* JADX WARN: Code restructure failed: missing block: B:64:0x00ac, code lost:
        
            r9 = r9 + 2;
         */
        /* JADX WARN: Code restructure failed: missing block: B:66:0x00aa, code lost:
        
            r6 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:68:0x00b0, code lost:
        
            if (r6 != false) goto L91;
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x00b2, code lost:
        
            r5 = r5 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:73:0x00af, code lost:
        
            r6 = false;
         */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:80:0x00bb  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void h(d0 d0Var) {
            boolean z10;
            f fVar;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean k10 = d0Var.k();
            boolean z16 = false;
            RecyclerView recyclerView = RecyclerView.this;
            View view = d0Var.f5531a;
            if (!k10 && view.getParent() == null) {
                if (!d0Var.l()) {
                    if (!d0Var.p()) {
                        if ((d0Var.f5539j & 16) == 0) {
                            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                            if (e0.d.i(view)) {
                                z10 = true;
                                fVar = recyclerView.f5494t;
                                if (fVar == null && z10 && fVar.w(d0Var)) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11 && !d0Var.i()) {
                                    z13 = false;
                                } else {
                                    if (this.f5597f > 0) {
                                        if ((d0Var.f5539j & 526) != 0) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (!z14) {
                                            ArrayList<d0> arrayList = this.f5594c;
                                            int size = arrayList.size();
                                            if (size >= this.f5597f && size > 0) {
                                                f(0);
                                                size--;
                                            }
                                            int[] iArr = RecyclerView.I0;
                                            if (size > 0) {
                                                int i10 = d0Var.f5533c;
                                                p.b bVar = recyclerView.f5485o0;
                                                if (bVar.f5805c != null) {
                                                    int i11 = bVar.f5806d * 2;
                                                    for (int i12 = 0; i12 < i11; i12 += 2) {
                                                        if (bVar.f5805c[i12] == i10) {
                                                            z15 = true;
                                                            break;
                                                        }
                                                    }
                                                }
                                                z15 = false;
                                            }
                                            arrayList.add(size, d0Var);
                                            z12 = true;
                                            if (!z12) {
                                                a(d0Var, true);
                                                z16 = true;
                                            }
                                            z13 = z16;
                                            z16 = z12;
                                        }
                                    }
                                    z12 = false;
                                    if (!z12) {
                                    }
                                    z13 = z16;
                                    z16 = z12;
                                }
                                recyclerView.f5475f.d(d0Var);
                                if (z16 && !z13 && z10) {
                                    d0Var.f5548s = null;
                                    d0Var.f5547r = null;
                                    return;
                                }
                                return;
                            }
                        }
                        z10 = false;
                        fVar = recyclerView.f5494t;
                        if (fVar == null) {
                        }
                        z11 = false;
                        if (z11) {
                        }
                        if (this.f5597f > 0) {
                        }
                        z12 = false;
                        if (!z12) {
                        }
                        z13 = z16;
                        z16 = z12;
                        recyclerView.f5475f.d(d0Var);
                        if (z16) {
                            return;
                        } else {
                            return;
                        }
                    }
                    throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + recyclerView.A());
                }
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + d0Var + recyclerView.A());
            }
            StringBuilder sb2 = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb2.append(d0Var.k());
            sb2.append(" isAttached:");
            if (view.getParent() != null) {
                z16 = true;
            }
            sb2.append(z16);
            sb2.append(recyclerView.A());
            throw new IllegalArgumentException(sb2.toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0043  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void i(View view) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            d0 M = RecyclerView.M(view);
            int i10 = M.f5539j;
            if ((i10 & 12) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (!z10) {
                if ((i10 & 2) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    k kVar = recyclerView.U;
                    if (kVar != null) {
                        androidx.recyclerview.widget.l lVar = (androidx.recyclerview.widget.l) kVar;
                        if (M.e().isEmpty()) {
                            if (lVar.f5673g && !M.h()) {
                                z14 = false;
                            } else {
                                z14 = true;
                            }
                            if (!z14) {
                                z13 = false;
                                if (!z13) {
                                    z12 = false;
                                    if (!z12) {
                                        if (this.f5593b == null) {
                                            this.f5593b = new ArrayList<>();
                                        }
                                        M.f5543n = this;
                                        M.f5544o = true;
                                        this.f5593b.add(M);
                                        return;
                                    }
                                }
                            }
                        }
                        z13 = true;
                        if (!z13) {
                        }
                    }
                    z12 = true;
                    if (!z12) {
                    }
                }
            }
            if (M.h() && !M.j() && !recyclerView.f5494t.f5551b) {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + recyclerView.A());
            }
            M.f5543n = this;
            M.f5544o = false;
            this.f5592a.add(M);
        }

        /* JADX WARN: Code restructure failed: missing block: B:259:0x040d, code lost:
        
            if (r8.h() == false) goto L241;
         */
        /* JADX WARN: Removed duplicated region for block: B:127:0x0234  */
        /* JADX WARN: Removed duplicated region for block: B:187:0x030c  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0080  */
        /* JADX WARN: Removed duplicated region for block: B:227:0x03c7  */
        /* JADX WARN: Removed duplicated region for block: B:229:0x03cc  */
        /* JADX WARN: Removed duplicated region for block: B:232:0x03c9  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x008b  */
        /* JADX WARN: Removed duplicated region for block: B:241:0x0525  */
        /* JADX WARN: Removed duplicated region for block: B:244:0x0546 A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:248:0x052f  */
        /* JADX WARN: Removed duplicated region for block: B:254:0x03ff  */
        /* JADX WARN: Removed duplicated region for block: B:263:0x0430  */
        /* JADX WARN: Removed duplicated region for block: B:273:0x0457  */
        /* JADX WARN: Removed duplicated region for block: B:275:0x045c  */
        /* JADX WARN: Removed duplicated region for block: B:281:0x0484  */
        /* JADX WARN: Removed duplicated region for block: B:290:0x04b9  */
        /* JADX WARN: Removed duplicated region for block: B:297:0x04d3  */
        /* JADX WARN: Removed duplicated region for block: B:317:0x0517  */
        /* JADX WARN: Removed duplicated region for block: B:320:0x0512  */
        /* JADX WARN: Removed duplicated region for block: B:322:0x0459  */
        /* JADX WARN: Removed duplicated region for block: B:94:0x0134  */
        /* JADX WARN: Removed duplicated region for block: B:96:0x0142  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final d0 j(int i10, long j10) {
            d0 d0Var;
            boolean z10;
            boolean z11;
            long j11;
            AccessibilityManager accessibilityManager;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            boolean z18;
            ViewGroup.LayoutParams layoutParams;
            o oVar;
            int i11;
            boolean z19;
            boolean z20;
            d0 d0Var2;
            View view;
            d0 d0Var3;
            int i12;
            boolean z21;
            int size;
            int f10;
            RecyclerView recyclerView = RecyclerView.this;
            if (i10 >= 0 && i10 < recyclerView.f5487p0.b()) {
                a0 a0Var = recyclerView.f5487p0;
                if (a0Var.f5514g) {
                    ArrayList<d0> arrayList = this.f5593b;
                    if (arrayList != null && (size = arrayList.size()) != 0) {
                        int i13 = 0;
                        while (true) {
                            if (i13 < size) {
                                d0Var = this.f5593b.get(i13);
                                if (!d0Var.q() && d0Var.d() == i10) {
                                    d0Var.b(32);
                                    break;
                                }
                                i13++;
                            } else if (recyclerView.f5494t.f5551b && (f10 = recyclerView.f5472d.f(i10, 0)) > 0 && f10 < recyclerView.f5494t.m()) {
                                long n10 = recyclerView.f5494t.n(f10);
                                for (int i14 = 0; i14 < size; i14++) {
                                    d0 d0Var4 = this.f5593b.get(i14);
                                    if (!d0Var4.q() && d0Var4.f5535e == n10) {
                                        d0Var4.b(32);
                                        d0Var = d0Var4;
                                        break;
                                    }
                                }
                            }
                        }
                        if (d0Var != null) {
                            z10 = true;
                            ArrayList<d0> arrayList2 = this.f5594c;
                            ArrayList<d0> arrayList3 = this.f5592a;
                            if (d0Var == null) {
                                int size2 = arrayList3.size();
                                for (int i15 = 0; i15 < size2; i15++) {
                                    d0 d0Var5 = arrayList3.get(i15);
                                    if (!d0Var5.q() && d0Var5.d() == i10 && !d0Var5.h() && (a0Var.f5514g || !d0Var5.j())) {
                                        d0Var5.b(32);
                                        d0Var = d0Var5;
                                        break;
                                    }
                                }
                                androidx.recyclerview.widget.c cVar = recyclerView.f5474e;
                                ArrayList arrayList4 = cVar.f5670c;
                                int size3 = arrayList4.size();
                                int i16 = 0;
                                while (true) {
                                    if (i16 < size3) {
                                        view = (View) arrayList4.get(i16);
                                        ((androidx.recyclerview.widget.y) cVar.f5668a).getClass();
                                        d0 M = RecyclerView.M(view);
                                        if (M.d() == i10 && !M.h() && !M.j()) {
                                            break;
                                        }
                                        i16++;
                                    } else {
                                        view = null;
                                        break;
                                    }
                                }
                                if (view != null) {
                                    d0Var3 = RecyclerView.M(view);
                                    androidx.recyclerview.widget.c cVar2 = recyclerView.f5474e;
                                    int indexOfChild = ((androidx.recyclerview.widget.y) cVar2.f5668a).f5835a.indexOfChild(view);
                                    if (indexOfChild >= 0) {
                                        c.a aVar = cVar2.f5669b;
                                        if (aVar.d(indexOfChild)) {
                                            aVar.a(indexOfChild);
                                            cVar2.l(view);
                                            androidx.recyclerview.widget.c cVar3 = recyclerView.f5474e;
                                            int indexOfChild2 = ((androidx.recyclerview.widget.y) cVar3.f5668a).f5835a.indexOfChild(view);
                                            if (indexOfChild2 != -1) {
                                                c.a aVar2 = cVar3.f5669b;
                                                if (!aVar2.d(indexOfChild2)) {
                                                    i12 = indexOfChild2 - aVar2.b(indexOfChild2);
                                                    if (i12 == -1) {
                                                        recyclerView.f5474e.c(i12);
                                                        i(view);
                                                        d0Var3.b(8224);
                                                    } else {
                                                        throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + d0Var3 + recyclerView.A());
                                                    }
                                                }
                                            }
                                            i12 = -1;
                                            if (i12 == -1) {
                                            }
                                        } else {
                                            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
                                        }
                                    } else {
                                        throw new IllegalArgumentException("view is not a child, cannot hide " + view);
                                    }
                                } else {
                                    int size4 = arrayList2.size();
                                    for (int i17 = 0; i17 < size4; i17++) {
                                        d0 d0Var6 = arrayList2.get(i17);
                                        if (!d0Var6.h() && d0Var6.d() == i10 && !d0Var6.f()) {
                                            arrayList2.remove(i17);
                                            d0Var = d0Var6;
                                            break;
                                        }
                                    }
                                    d0Var3 = null;
                                }
                                d0Var = d0Var3;
                                if (d0Var != null) {
                                    if (d0Var.j()) {
                                        z21 = a0Var.f5514g;
                                    } else {
                                        int i18 = d0Var.f5533c;
                                        if (i18 >= 0 && i18 < recyclerView.f5494t.m()) {
                                            if (a0Var.f5514g || recyclerView.f5494t.o(d0Var.f5533c) == d0Var.f5536f) {
                                                f fVar = recyclerView.f5494t;
                                                if (!fVar.f5551b || d0Var.f5535e == fVar.n(d0Var.f5533c)) {
                                                    z21 = true;
                                                }
                                            }
                                            z21 = false;
                                        } else {
                                            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + d0Var + recyclerView.A());
                                        }
                                    }
                                    if (!z21) {
                                        d0Var.b(4);
                                        if (d0Var.k()) {
                                            recyclerView.removeDetachedView(d0Var.f5531a, false);
                                            d0Var.f5543n.k(d0Var);
                                        } else if (d0Var.q()) {
                                            d0Var.f5539j &= -33;
                                        }
                                        h(d0Var);
                                        d0Var = null;
                                    } else {
                                        z10 = true;
                                    }
                                }
                            }
                            if (d0Var == null) {
                                int f11 = recyclerView.f5472d.f(i10, 0);
                                if (f11 >= 0 && f11 < recyclerView.f5494t.m()) {
                                    int o10 = recyclerView.f5494t.o(f11);
                                    f fVar2 = recyclerView.f5494t;
                                    if (fVar2.f5551b) {
                                        long n11 = fVar2.n(f11);
                                        int size5 = arrayList3.size() - 1;
                                        while (true) {
                                            if (size5 >= 0) {
                                                d0 d0Var7 = arrayList3.get(size5);
                                                if (d0Var7.f5535e == n11 && !d0Var7.q()) {
                                                    if (o10 == d0Var7.f5536f) {
                                                        d0Var7.b(32);
                                                        if (d0Var7.j() && !a0Var.f5514g) {
                                                            d0Var7.f5539j = (d0Var7.f5539j & (-15)) | 2;
                                                        }
                                                        d0Var = d0Var7;
                                                    } else {
                                                        arrayList3.remove(size5);
                                                        View view2 = d0Var7.f5531a;
                                                        recyclerView.removeDetachedView(view2, false);
                                                        d0 M2 = RecyclerView.M(view2);
                                                        M2.f5543n = null;
                                                        M2.f5544o = false;
                                                        M2.f5539j &= -33;
                                                        h(M2);
                                                    }
                                                }
                                                size5--;
                                            } else {
                                                int size6 = arrayList2.size();
                                                while (true) {
                                                    size6--;
                                                    if (size6 < 0) {
                                                        break;
                                                    }
                                                    d0 d0Var8 = arrayList2.get(size6);
                                                    if (d0Var8.f5535e == n11 && !d0Var8.f()) {
                                                        if (o10 == d0Var8.f5536f) {
                                                            arrayList2.remove(size6);
                                                            d0Var = d0Var8;
                                                        } else {
                                                            f(size6);
                                                        }
                                                    }
                                                }
                                                d0Var = null;
                                            }
                                        }
                                        if (d0Var != null) {
                                            d0Var.f5533c = f11;
                                            z10 = true;
                                        }
                                    }
                                    if (d0Var == null) {
                                        t.a aVar3 = c().f5586a.get(o10);
                                        if (aVar3 != null) {
                                            ArrayList<d0> arrayList5 = aVar3.f5588a;
                                            if (!arrayList5.isEmpty()) {
                                                int size7 = arrayList5.size();
                                                do {
                                                    size7--;
                                                    if (size7 >= 0) {
                                                    }
                                                } while (arrayList5.get(size7).f());
                                                d0Var2 = arrayList5.remove(size7);
                                                if (d0Var2 != null) {
                                                    d0Var2.n();
                                                    int[] iArr = RecyclerView.I0;
                                                }
                                                d0Var = d0Var2;
                                            }
                                        }
                                        d0Var2 = null;
                                        if (d0Var2 != null) {
                                        }
                                        d0Var = d0Var2;
                                    }
                                    if (d0Var == null) {
                                        long nanoTime = recyclerView.getNanoTime();
                                        if (j10 != Long.MAX_VALUE) {
                                            long j12 = this.f5598g.a(o10).f5590c;
                                            if (j12 != 0 && j12 + nanoTime >= j10) {
                                                z20 = false;
                                            } else {
                                                z20 = true;
                                            }
                                            if (!z20) {
                                                return null;
                                            }
                                        }
                                        f fVar3 = recyclerView.f5494t;
                                        fVar3.getClass();
                                        try {
                                            int i19 = r0.l.f28965a;
                                            l.a.a("RV CreateView");
                                            d0 u = fVar3.u(recyclerView, o10);
                                            if (u.f5531a.getParent() == null) {
                                                u.f5536f = o10;
                                                l.a.b();
                                                int[] iArr2 = RecyclerView.I0;
                                                RecyclerView F = RecyclerView.F(u.f5531a);
                                                if (F != null) {
                                                    u.f5532b = new WeakReference<>(F);
                                                }
                                                long nanoTime2 = recyclerView.getNanoTime() - nanoTime;
                                                t.a a10 = this.f5598g.a(o10);
                                                long j13 = a10.f5590c;
                                                if (j13 != 0) {
                                                    nanoTime2 = (nanoTime2 / 4) + ((j13 / 4) * 3);
                                                }
                                                a10.f5590c = nanoTime2;
                                                d0Var = u;
                                            } else {
                                                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                                            }
                                        } finally {
                                            int i20 = r0.l.f28965a;
                                            l.a.b();
                                        }
                                    }
                                } else {
                                    StringBuilder j14 = androidx.activity.b.j("Inconsistency detected. Invalid item position ", i10, "(offset:", f11, ").state:");
                                    j14.append(a0Var.b());
                                    j14.append(recyclerView.A());
                                    throw new IndexOutOfBoundsException(j14.toString());
                                }
                            }
                            if (z10 && !a0Var.f5514g) {
                                i11 = d0Var.f5539j;
                                if ((i11 & 8192) == 0) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                if (z19) {
                                    d0Var.f5539j = (i11 & (-8193)) | 0;
                                    if (a0Var.f5516j) {
                                        k.b(d0Var);
                                        k kVar = recyclerView.U;
                                        d0Var.e();
                                        kVar.getClass();
                                        k.c cVar4 = new k.c();
                                        cVar4.a(d0Var);
                                        recyclerView.Z(d0Var, cVar4);
                                    }
                                }
                            }
                            if (!a0Var.f5514g && d0Var.g()) {
                                d0Var.f5537g = i10;
                            } else {
                                if (d0Var.g()) {
                                    if ((d0Var.f5539j & 2) != 0) {
                                        z18 = true;
                                    } else {
                                        z18 = false;
                                    }
                                    if (!z18) {
                                    }
                                }
                                int f12 = recyclerView.f5472d.f(i10, 0);
                                v0.a aVar4 = null;
                                d0Var.f5548s = null;
                                d0Var.f5547r = recyclerView;
                                int i21 = d0Var.f5536f;
                                long nanoTime3 = recyclerView.getNanoTime();
                                if (j10 != Long.MAX_VALUE) {
                                    long j15 = this.f5598g.a(i21).f5591d;
                                    if (j15 != 0 && j15 + nanoTime3 >= j10) {
                                        z17 = false;
                                    } else {
                                        z17 = true;
                                    }
                                    if (!z17) {
                                        z14 = true;
                                        z15 = false;
                                        z13 = false;
                                        layoutParams = d0Var.f5531a.getLayoutParams();
                                        View view3 = d0Var.f5531a;
                                        if (layoutParams != null) {
                                            oVar = (o) recyclerView.generateDefaultLayoutParams();
                                            view3.setLayoutParams(oVar);
                                        } else if (!recyclerView.checkLayoutParams(layoutParams)) {
                                            oVar = (o) recyclerView.generateLayoutParams(layoutParams);
                                            view3.setLayoutParams(oVar);
                                        } else {
                                            oVar = (o) layoutParams;
                                        }
                                        oVar.f5582a = d0Var;
                                        if (z10 && z13) {
                                            z15 = z14;
                                        }
                                        oVar.f5585d = z15;
                                        return d0Var;
                                    }
                                }
                                f<? extends d0> fVar4 = recyclerView.f5494t;
                                fVar4.getClass();
                                if (d0Var.f5548s != null) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    d0Var.f5533c = f12;
                                    if (fVar4.f5551b) {
                                        d0Var.f5535e = fVar4.n(f12);
                                    }
                                    d0Var.f5539j = (d0Var.f5539j & (-520)) | 1;
                                    int i22 = r0.l.f28965a;
                                    l.a.a("RV OnBindView");
                                }
                                d0Var.f5548s = fVar4;
                                fVar4.t(d0Var, f12, d0Var.e());
                                View view4 = d0Var.f5531a;
                                if (z11) {
                                    ArrayList arrayList6 = d0Var.f5540k;
                                    if (arrayList6 != null) {
                                        arrayList6.clear();
                                    }
                                    d0Var.f5539j &= -1025;
                                    ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
                                    if (layoutParams2 instanceof o) {
                                        ((o) layoutParams2).f5584c = true;
                                    }
                                }
                                long nanoTime4 = recyclerView.getNanoTime() - nanoTime3;
                                t.a a11 = this.f5598g.a(d0Var.f5536f);
                                j11 = a11.f5591d;
                                if (j11 != 0) {
                                    nanoTime4 = (nanoTime4 / 4) + ((j11 / 4) * 3);
                                }
                                a11.f5591d = nanoTime4;
                                accessibilityManager = recyclerView.J;
                                if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (!z12) {
                                    WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                                    if (e0.d.c(view4) == 0) {
                                        z16 = true;
                                        e0.d.s(view4, 1);
                                    } else {
                                        z16 = true;
                                    }
                                    androidx.recyclerview.widget.a0 a0Var2 = recyclerView.f5500w0;
                                    if (a0Var2 != null) {
                                        a0.a aVar5 = a0Var2.f5660e;
                                        if (aVar5 instanceof a0.a) {
                                            aVar5.getClass();
                                            View.AccessibilityDelegate c10 = v0.e0.c(view4);
                                            if (c10 != null) {
                                                if (c10 instanceof a.C0462a) {
                                                    aVar4 = ((a.C0462a) c10).f32830a;
                                                } else {
                                                    aVar4 = new v0.a(c10);
                                                }
                                            }
                                            if (aVar4 != null && aVar4 != aVar5) {
                                                aVar5.f5662e.put(view4, aVar4);
                                            }
                                        }
                                        v0.e0.m(view4, aVar5);
                                    }
                                    z13 = z16;
                                } else {
                                    z13 = true;
                                }
                                if (a0Var.f5514g) {
                                    d0Var.f5537g = i10;
                                }
                                z14 = z13;
                                z15 = false;
                                layoutParams = d0Var.f5531a.getLayoutParams();
                                View view32 = d0Var.f5531a;
                                if (layoutParams != null) {
                                }
                                oVar.f5582a = d0Var;
                                if (z10) {
                                    z15 = z14;
                                }
                                oVar.f5585d = z15;
                                return d0Var;
                            }
                            z15 = false;
                            z14 = true;
                            z13 = false;
                            layoutParams = d0Var.f5531a.getLayoutParams();
                            View view322 = d0Var.f5531a;
                            if (layoutParams != null) {
                            }
                            oVar.f5582a = d0Var;
                            if (z10) {
                            }
                            oVar.f5585d = z15;
                            return d0Var;
                        }
                    }
                    d0Var = null;
                    if (d0Var != null) {
                    }
                } else {
                    d0Var = null;
                }
                z10 = false;
                ArrayList<d0> arrayList22 = this.f5594c;
                ArrayList<d0> arrayList32 = this.f5592a;
                if (d0Var == null) {
                }
                if (d0Var == null) {
                }
                if (z10) {
                    i11 = d0Var.f5539j;
                    if ((i11 & 8192) == 0) {
                    }
                    if (z19) {
                    }
                }
                if (!a0Var.f5514g) {
                }
                if (d0Var.g()) {
                }
                int f122 = recyclerView.f5472d.f(i10, 0);
                v0.a aVar42 = null;
                d0Var.f5548s = null;
                d0Var.f5547r = recyclerView;
                int i212 = d0Var.f5536f;
                long nanoTime32 = recyclerView.getNanoTime();
                if (j10 != Long.MAX_VALUE) {
                }
                f<? extends d0> fVar42 = recyclerView.f5494t;
                fVar42.getClass();
                if (d0Var.f5548s != null) {
                }
                if (z11) {
                }
                d0Var.f5548s = fVar42;
                fVar42.t(d0Var, f122, d0Var.e());
                View view42 = d0Var.f5531a;
                if (z11) {
                }
                long nanoTime42 = recyclerView.getNanoTime() - nanoTime32;
                t.a a112 = this.f5598g.a(d0Var.f5536f);
                j11 = a112.f5591d;
                if (j11 != 0) {
                }
                a112.f5591d = nanoTime42;
                accessibilityManager = recyclerView.J;
                if (accessibilityManager == null) {
                }
                z12 = false;
                if (!z12) {
                }
                if (a0Var.f5514g) {
                }
                z14 = z13;
                z15 = false;
                layoutParams = d0Var.f5531a.getLayoutParams();
                View view3222 = d0Var.f5531a;
                if (layoutParams != null) {
                }
                oVar.f5582a = d0Var;
                if (z10) {
                }
                oVar.f5585d = z15;
                return d0Var;
            }
            StringBuilder j16 = androidx.activity.b.j("Invalid item position ", i10, "(", i10, "). Item count:");
            j16.append(recyclerView.f5487p0.b());
            j16.append(recyclerView.A());
            throw new IndexOutOfBoundsException(j16.toString());
        }

        public final void k(d0 d0Var) {
            if (d0Var.f5544o) {
                this.f5593b.remove(d0Var);
            } else {
                this.f5592a.remove(d0Var);
            }
            d0Var.f5543n = null;
            d0Var.f5544o = false;
            d0Var.f5539j &= -33;
        }

        public final void l() {
            int i10;
            n nVar = RecyclerView.this.u;
            if (nVar != null) {
                i10 = nVar.f5571r;
            } else {
                i10 = 0;
            }
            this.f5597f = this.f5596e + i10;
            ArrayList<d0> arrayList = this.f5594c;
            for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f5597f; size--) {
                f(size);
            }
        }
    }

    /* loaded from: classes.dex */
    public interface v {
        void a();
    }

    /* loaded from: classes.dex */
    public class w extends h {
        public w() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void a() {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.j(null);
            recyclerView.f5487p0.f5513f = true;
            recyclerView.Y(true);
            if (!recyclerView.f5472d.g()) {
                recyclerView.requestLayout();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if (r2.size() == 1) goto L9;
         */
        @Override // androidx.recyclerview.widget.RecyclerView.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void c(Object obj, int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.j(null);
            androidx.recyclerview.widget.a aVar = recyclerView.f5472d;
            boolean z10 = true;
            if (i11 < 1) {
                aVar.getClass();
            } else {
                ArrayList<a.b> arrayList = aVar.f5650b;
                arrayList.add(aVar.h(obj, 4, i10, i11));
                aVar.f5654f |= 4;
            }
            z10 = false;
            if (z10) {
                h();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0021, code lost:
        
            if (r3.size() == 1) goto L9;
         */
        @Override // androidx.recyclerview.widget.RecyclerView.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void d(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.j(null);
            androidx.recyclerview.widget.a aVar = recyclerView.f5472d;
            boolean z10 = true;
            if (i11 < 1) {
                aVar.getClass();
            } else {
                ArrayList<a.b> arrayList = aVar.f5650b;
                arrayList.add(aVar.h(null, 1, i10, i11));
                aVar.f5654f |= 1;
            }
            z10 = false;
            if (z10) {
                h();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x0023, code lost:
        
            if (r2.size() == 1) goto L9;
         */
        @Override // androidx.recyclerview.widget.RecyclerView.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void e(int i10, int i11) {
            boolean z10;
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.j(null);
            androidx.recyclerview.widget.a aVar = recyclerView.f5472d;
            aVar.getClass();
            if (i10 != i11) {
                ArrayList<a.b> arrayList = aVar.f5650b;
                arrayList.add(aVar.h(null, 8, i10, i11));
                aVar.f5654f |= 8;
                z10 = true;
            }
            z10 = false;
            if (z10) {
                h();
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        
            if (r3.size() == 1) goto L9;
         */
        @Override // androidx.recyclerview.widget.RecyclerView.h
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void f(int i10, int i11) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.j(null);
            androidx.recyclerview.widget.a aVar = recyclerView.f5472d;
            boolean z10 = true;
            if (i11 < 1) {
                aVar.getClass();
            } else {
                ArrayList<a.b> arrayList = aVar.f5650b;
                arrayList.add(aVar.h(null, 2, i10, i11));
                aVar.f5654f |= 2;
            }
            z10 = false;
            if (z10) {
                h();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void g() {
            f fVar;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f5470c != null && (fVar = recyclerView.f5494t) != null) {
                int i10 = e.f5549a[fVar.f5552c.ordinal()];
                boolean z10 = true;
                if (i10 == 1 || (i10 == 2 && fVar.m() <= 0)) {
                    z10 = false;
                }
                if (z10) {
                    recyclerView.requestLayout();
                }
            }
        }

        public final void h() {
            int[] iArr = RecyclerView.I0;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.B && recyclerView.A) {
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                e0.d.m(recyclerView, recyclerView.f5486p);
            } else {
                recyclerView.I = true;
                recyclerView.requestLayout();
            }
        }
    }

    /* loaded from: classes.dex */
    public static abstract class z {

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView f5602b;

        /* renamed from: c, reason: collision with root package name */
        public n f5603c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5604d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f5605e;

        /* renamed from: f, reason: collision with root package name */
        public View f5606f;
        public boolean h;

        /* renamed from: a, reason: collision with root package name */
        public int f5601a = -1;

        /* renamed from: g, reason: collision with root package name */
        public final a f5607g = new a();

        /* loaded from: classes.dex */
        public static class a {

            /* renamed from: d, reason: collision with root package name */
            public int f5611d = -1;

            /* renamed from: f, reason: collision with root package name */
            public boolean f5613f = false;

            /* renamed from: g, reason: collision with root package name */
            public int f5614g = 0;

            /* renamed from: a, reason: collision with root package name */
            public int f5608a = 0;

            /* renamed from: b, reason: collision with root package name */
            public int f5609b = 0;

            /* renamed from: c, reason: collision with root package name */
            public int f5610c = Integer.MIN_VALUE;

            /* renamed from: e, reason: collision with root package name */
            public Interpolator f5612e = null;

            public final void a(RecyclerView recyclerView) {
                int i10 = this.f5611d;
                if (i10 >= 0) {
                    this.f5611d = -1;
                    recyclerView.Q(i10);
                    this.f5613f = false;
                    return;
                }
                if (this.f5613f) {
                    Interpolator interpolator = this.f5612e;
                    if (interpolator != null && this.f5610c < 1) {
                        throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                    }
                    int i11 = this.f5610c;
                    if (i11 >= 1) {
                        recyclerView.f5483m0.b(this.f5608a, this.f5609b, i11, interpolator);
                        int i12 = this.f5614g + 1;
                        this.f5614g = i12;
                        if (i12 > 10) {
                            Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                        }
                        this.f5613f = false;
                        return;
                    }
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
                this.f5614g = 0;
            }
        }

        /* loaded from: classes.dex */
        public interface b {
            PointF b(int i10);
        }

        public PointF a(int i10) {
            Object obj = this.f5603c;
            if (obj instanceof b) {
                return ((b) obj).b(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        public final void b(int i10, int i11) {
            PointF a10;
            RecyclerView recyclerView = this.f5602b;
            if (this.f5601a == -1 || recyclerView == null) {
                d();
            }
            if (this.f5604d && this.f5606f == null && this.f5603c != null && (a10 = a(this.f5601a)) != null) {
                float f10 = a10.x;
                if (f10 != 0.0f || a10.y != 0.0f) {
                    recyclerView.d0((int) Math.signum(f10), (int) Math.signum(a10.y), null);
                }
            }
            boolean z10 = false;
            this.f5604d = false;
            View view = this.f5606f;
            a aVar = this.f5607g;
            if (view != null) {
                this.f5602b.getClass();
                if (RecyclerView.K(view) == this.f5601a) {
                    View view2 = this.f5606f;
                    a0 a0Var = recyclerView.f5487p0;
                    c(view2, aVar);
                    aVar.a(recyclerView);
                    d();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f5606f = null;
                }
            }
            if (this.f5605e) {
                a0 a0Var2 = recyclerView.f5487p0;
                androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) this;
                if (rVar.f5602b.u.H() == 0) {
                    rVar.d();
                } else {
                    int i12 = rVar.f5826o;
                    int i13 = i12 - i10;
                    if (i12 * i13 <= 0) {
                        i13 = 0;
                    }
                    rVar.f5826o = i13;
                    int i14 = rVar.f5827p;
                    int i15 = i14 - i11;
                    if (i14 * i15 <= 0) {
                        i15 = 0;
                    }
                    rVar.f5827p = i15;
                    if (i13 == 0 && i15 == 0) {
                        PointF a11 = rVar.a(rVar.f5601a);
                        if (a11 != null) {
                            if (a11.x != 0.0f || a11.y != 0.0f) {
                                float f11 = a11.y;
                                float sqrt = (float) Math.sqrt((f11 * f11) + (r9 * r9));
                                float f12 = a11.x / sqrt;
                                a11.x = f12;
                                float f13 = a11.y / sqrt;
                                a11.y = f13;
                                rVar.f5822k = a11;
                                rVar.f5826o = (int) (f12 * 10000.0f);
                                rVar.f5827p = (int) (f13 * 10000.0f);
                                int j10 = rVar.j(10000);
                                int i16 = (int) (rVar.f5826o * 1.2f);
                                int i17 = (int) (rVar.f5827p * 1.2f);
                                LinearInterpolator linearInterpolator = rVar.f5820i;
                                aVar.f5608a = i16;
                                aVar.f5609b = i17;
                                aVar.f5610c = (int) (j10 * 1.2f);
                                aVar.f5612e = linearInterpolator;
                                aVar.f5613f = true;
                            }
                        }
                        aVar.f5611d = rVar.f5601a;
                        rVar.d();
                    }
                }
                if (aVar.f5611d >= 0) {
                    z10 = true;
                }
                aVar.a(recyclerView);
                if (z10 && this.f5605e) {
                    this.f5604d = true;
                    recyclerView.f5483m0.a();
                }
            }
        }

        public abstract void c(@NonNull View view, @NonNull a aVar);

        public final void d() {
            if (!this.f5605e) {
                return;
            }
            this.f5605e = false;
            androidx.recyclerview.widget.r rVar = (androidx.recyclerview.widget.r) this;
            rVar.f5827p = 0;
            rVar.f5826o = 0;
            rVar.f5822k = null;
            this.f5602b.f5487p0.f5508a = -1;
            this.f5606f = null;
            this.f5601a = -1;
            this.f5604d = false;
            n nVar = this.f5603c;
            if (nVar.f5566e == this) {
                nVar.f5566e = null;
            }
            this.f5603c = null;
            this.f5602b = null;
        }
    }

    static {
        Class<?> cls = Integer.TYPE;
        J0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        K0 = new c();
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.uniqlo.sg.catalogue.R.attr.recyclerViewStyle);
    }

    public static RecyclerView F(@NonNull View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView F = F(viewGroup.getChildAt(i10));
            if (F != null) {
                return F;
            }
        }
        return null;
    }

    public static int J(@NonNull View view) {
        RecyclerView recyclerView;
        d0 M = M(view);
        if (M == null || (recyclerView = M.f5547r) == null) {
            return -1;
        }
        return recyclerView.H(M);
    }

    public static int K(@NonNull View view) {
        d0 M = M(view);
        if (M != null) {
            return M.d();
        }
        return -1;
    }

    public static d0 M(View view) {
        if (view == null) {
            return null;
        }
        return ((o) view.getLayoutParams()).f5582a;
    }

    public static void N(View view, Rect rect) {
        o oVar = (o) view.getLayoutParams();
        Rect rect2 = oVar.f5583b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) oVar).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) oVar).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) oVar).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin);
    }

    private v0.q getScrollingChildHelper() {
        if (this.f5504y0 == null) {
            this.f5504y0 = new v0.q(this);
        }
        return this.f5504y0;
    }

    public static void k(@NonNull d0 d0Var) {
        WeakReference<RecyclerView> weakReference = d0Var.f5532b;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == d0Var.f5531a) {
                    return;
                }
                Object parent = recyclerView.getParent();
                if (parent instanceof View) {
                    recyclerView = (View) parent;
                } else {
                    recyclerView = null;
                }
            }
            d0Var.f5532b = null;
        }
    }

    public final String A() {
        return " " + super.toString() + ", adapter:" + this.f5494t + ", layout:" + this.u + ", context:" + getContext();
    }

    public final void B(a0 a0Var) {
        if (getScrollState() == 2) {
            OverScroller overScroller = this.f5483m0.f5524c;
            overScroller.getFinalX();
            overScroller.getCurrX();
            a0Var.getClass();
            overScroller.getFinalY();
            overScroller.getCurrY();
            return;
        }
        a0Var.getClass();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:?, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View C(@NonNull View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        return null;
    }

    public final boolean D(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        ArrayList<r> arrayList = this.f5503y;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            r rVar = arrayList.get(i10);
            if (rVar.c(this, motionEvent) && action != 3) {
                this.f5505z = rVar;
                return true;
            }
        }
        return false;
    }

    public final void E(int[] iArr) {
        int e10 = this.f5474e.e();
        if (e10 == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = a.e.API_PRIORITY_OTHER;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < e10; i12++) {
            d0 M = M(this.f5474e.d(i12));
            if (!M.p()) {
                int d5 = M.d();
                if (d5 < i10) {
                    i10 = d5;
                }
                if (d5 > i11) {
                    i11 = d5;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public final d0 G(int i10) {
        d0 d0Var = null;
        if (this.L) {
            return null;
        }
        int h10 = this.f5474e.h();
        for (int i11 = 0; i11 < h10; i11++) {
            d0 M = M(this.f5474e.g(i11));
            if (M != null && !M.j() && H(M) == i10) {
                if (this.f5474e.j(M.f5531a)) {
                    d0Var = M;
                } else {
                    return M;
                }
            }
        }
        return d0Var;
    }

    public final int H(d0 d0Var) {
        boolean z10;
        if ((d0Var.f5539j & 524) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && d0Var.g()) {
            androidx.recyclerview.widget.a aVar = this.f5472d;
            int i10 = d0Var.f5533c;
            ArrayList<a.b> arrayList = aVar.f5650b;
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                a.b bVar = arrayList.get(i11);
                int i12 = bVar.f5655a;
                if (i12 != 1) {
                    if (i12 != 2) {
                        if (i12 == 8) {
                            int i13 = bVar.f5656b;
                            if (i13 == i10) {
                                i10 = bVar.f5658d;
                            } else {
                                if (i13 < i10) {
                                    i10--;
                                }
                                if (bVar.f5658d <= i10) {
                                    i10++;
                                }
                            }
                        }
                    } else {
                        int i14 = bVar.f5656b;
                        if (i14 <= i10) {
                            int i15 = bVar.f5658d;
                            if (i14 + i15 <= i10) {
                                i10 -= i15;
                            }
                        } else {
                            continue;
                        }
                    }
                } else if (bVar.f5656b <= i10) {
                    i10 += bVar.f5658d;
                }
            }
            return i10;
        }
        return -1;
    }

    public final long I(d0 d0Var) {
        if (this.f5494t.f5551b) {
            return d0Var.f5535e;
        }
        return d0Var.f5533c;
    }

    public final d0 L(@NonNull View view) {
        ViewParent parent = view.getParent();
        if (parent != null && parent != this) {
            throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
        }
        return M(view);
    }

    public final Rect O(View view) {
        o oVar = (o) view.getLayoutParams();
        boolean z10 = oVar.f5584c;
        Rect rect = oVar.f5583b;
        if (!z10) {
            return rect;
        }
        a0 a0Var = this.f5487p0;
        if (a0Var.f5514g && (oVar.b() || oVar.f5582a.h())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        ArrayList<m> arrayList = this.f5501x;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            Rect rect2 = this.f5488q;
            rect2.set(0, 0, 0, 0);
            arrayList.get(i10).d(rect2, view, this, a0Var);
            rect.left += rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        oVar.f5584c = false;
        return rect;
    }

    public final boolean P() {
        if (this.N > 0) {
            return true;
        }
        return false;
    }

    public final void Q(int i10) {
        if (this.u == null) {
            return;
        }
        setScrollState(2);
        this.u.B0(i10);
        awakenScrollBars();
    }

    public final void R() {
        int h10 = this.f5474e.h();
        for (int i10 = 0; i10 < h10; i10++) {
            ((o) this.f5474e.g(i10).getLayoutParams()).f5584c = true;
        }
        ArrayList<d0> arrayList = this.f5468b.f5594c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            o oVar = (o) arrayList.get(i11).f5531a.getLayoutParams();
            if (oVar != null) {
                oVar.f5584c = true;
            }
        }
    }

    public final void S(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int h10 = this.f5474e.h();
        for (int i13 = 0; i13 < h10; i13++) {
            d0 M = M(this.f5474e.g(i13));
            if (M != null && !M.p()) {
                int i14 = M.f5533c;
                a0 a0Var = this.f5487p0;
                if (i14 >= i12) {
                    M.m(-i11, z10);
                    a0Var.f5513f = true;
                } else if (i14 >= i10) {
                    M.b(8);
                    M.m(-i11, z10);
                    M.f5533c = i10 - 1;
                    a0Var.f5513f = true;
                }
            }
        }
        u uVar = this.f5468b;
        ArrayList<d0> arrayList = uVar.f5594c;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                d0 d0Var = arrayList.get(size);
                if (d0Var != null) {
                    int i15 = d0Var.f5533c;
                    if (i15 >= i12) {
                        d0Var.m(-i11, z10);
                    } else if (i15 >= i10) {
                        d0Var.b(8);
                        uVar.f(size);
                    }
                }
            } else {
                requestLayout();
                return;
            }
        }
    }

    public final void T() {
        this.N++;
    }

    public final void U(boolean z10) {
        int i10;
        boolean z11 = true;
        int i11 = this.N - 1;
        this.N = i11;
        if (i11 < 1) {
            this.N = 0;
            if (z10) {
                int i12 = this.H;
                this.H = 0;
                if (i12 != 0) {
                    AccessibilityManager accessibilityManager = this.J;
                    if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
                        z11 = false;
                    }
                    if (z11) {
                        AccessibilityEvent obtain = AccessibilityEvent.obtain();
                        obtain.setEventType(2048);
                        w0.b.b(obtain, i12);
                        sendAccessibilityEventUnchecked(obtain);
                    }
                }
                ArrayList arrayList = this.C0;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    d0 d0Var = (d0) arrayList.get(size);
                    if (d0Var.f5531a.getParent() == this && !d0Var.p() && (i10 = d0Var.f5546q) != -1) {
                        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                        e0.d.s(d0Var.f5531a, i10);
                        d0Var.f5546q = -1;
                    }
                }
                arrayList.clear();
            }
        }
    }

    public final void V(MotionEvent motionEvent) {
        int i10;
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.W) {
            if (actionIndex == 0) {
                i10 = 1;
            } else {
                i10 = 0;
            }
            this.W = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f5473d0 = x10;
            this.f5469b0 = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.e0 = y10;
            this.f5471c0 = y10;
        }
    }

    public final void W() {
        if (!this.f5498v0 && this.A) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.d.m(this, this.D0);
            this.f5498v0 = true;
        }
    }

    public final void X() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15 = false;
        if (this.L) {
            androidx.recyclerview.widget.a aVar = this.f5472d;
            aVar.l(aVar.f5650b);
            aVar.l(aVar.f5651c);
            aVar.f5654f = 0;
            if (this.M) {
                this.u.i0();
            }
        }
        if (this.U != null && this.u.N0()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f5472d.j();
        } else {
            this.f5472d.c();
        }
        if (!this.f5493s0 && !this.f5495t0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (this.C && this.U != null && (((z14 = this.L) || z11 || this.u.f5567f) && (!z14 || this.f5494t.f5551b))) {
            z12 = true;
        } else {
            z12 = false;
        }
        a0 a0Var = this.f5487p0;
        a0Var.f5516j = z12;
        if (z12 && z11 && !this.L) {
            if (this.U != null && this.u.N0()) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (z13) {
                z15 = true;
            }
        }
        a0Var.f5517k = z15;
    }

    public final void Y(boolean z10) {
        this.M = z10 | this.M;
        this.L = true;
        int h10 = this.f5474e.h();
        for (int i10 = 0; i10 < h10; i10++) {
            d0 M = M(this.f5474e.g(i10));
            if (M != null && !M.p()) {
                M.b(6);
            }
        }
        R();
        u uVar = this.f5468b;
        ArrayList<d0> arrayList = uVar.f5594c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            d0 d0Var = arrayList.get(i11);
            if (d0Var != null) {
                d0Var.b(6);
                d0Var.a(null);
            }
        }
        f fVar = RecyclerView.this.f5494t;
        if (fVar == null || !fVar.f5551b) {
            uVar.e();
        }
    }

    public final void Z(d0 d0Var, k.c cVar) {
        boolean z10 = false;
        int i10 = (d0Var.f5539j & (-8193)) | 0;
        d0Var.f5539j = i10;
        boolean z11 = this.f5487p0.h;
        f0 f0Var = this.f5475f;
        if (z11) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            if (z10 && !d0Var.j() && !d0Var.p()) {
                f0Var.f5692b.g(I(d0Var), d0Var);
            }
        }
        w.h<d0, f0.a> hVar = f0Var.f5691a;
        f0.a orDefault = hVar.getOrDefault(d0Var, null);
        if (orDefault == null) {
            orDefault = f0.a.a();
            hVar.put(d0Var, orDefault);
        }
        orDefault.f5695b = cVar;
        orDefault.f5694a |= 4;
    }

    @Override // v0.o
    public final void a(int i10) {
        getScrollingChildHelper().h(i10);
    }

    public final void a0(@NonNull View view, View view2) {
        View view3;
        boolean z10;
        if (view2 != null) {
            view3 = view2;
        } else {
            view3 = view;
        }
        int width = view3.getWidth();
        int height = view3.getHeight();
        Rect rect = this.f5488q;
        rect.set(0, 0, width, height);
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof o) {
            o oVar = (o) layoutParams;
            if (!oVar.f5584c) {
                int i10 = rect.left;
                Rect rect2 = oVar.f5583b;
                rect.left = i10 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, rect);
            offsetRectIntoDescendantCoords(view, rect);
        }
        n nVar = this.u;
        Rect rect3 = this.f5488q;
        boolean z11 = !this.C;
        if (view2 == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        nVar.y0(this, view, rect3, z11, z10);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList<View> arrayList, int i10, int i11) {
        n nVar = this.u;
        if (nVar != null) {
            nVar.getClass();
        }
        super.addFocusables(arrayList, i10, i11);
    }

    public final void b0() {
        VelocityTracker velocityTracker = this.f5467a0;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean z10 = false;
        a(0);
        EdgeEffect edgeEffect = this.Q;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            z10 = this.Q.isFinished();
        }
        EdgeEffect edgeEffect2 = this.R;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z10 |= this.R.isFinished();
        }
        EdgeEffect edgeEffect3 = this.S;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z10 |= this.S.isFinished();
        }
        EdgeEffect edgeEffect4 = this.T;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            z10 |= this.T.isFinished();
        }
        if (z10) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.d.k(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c0(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z10;
        boolean z11;
        n();
        f fVar = this.f5494t;
        int[] iArr = this.B0;
        if (fVar != null) {
            iArr[0] = 0;
            iArr[1] = 0;
            d0(i10, i11, iArr);
            int i17 = iArr[0];
            int i18 = iArr[1];
            i14 = i17;
            i13 = i18;
            i15 = i10 - i17;
            i16 = i11 - i18;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f5501x.isEmpty()) {
            invalidate();
        }
        int[] iArr2 = this.B0;
        iArr2[0] = 0;
        iArr2[1] = 0;
        int i19 = i13;
        u(i14, i13, i15, i16, this.f5506z0, i12, iArr2);
        int i20 = iArr[0];
        int i21 = i15 - i20;
        int i22 = iArr[1];
        int i23 = i16 - i22;
        if (i20 == 0 && i22 == 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i24 = this.f5473d0;
        int[] iArr3 = this.f5506z0;
        int i25 = iArr3[0];
        this.f5473d0 = i24 - i25;
        int i26 = this.e0;
        int i27 = iArr3[1];
        this.e0 = i26 - i27;
        int[] iArr4 = this.A0;
        iArr4[0] = iArr4[0] + i25;
        iArr4[1] = iArr4[1] + i27;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !v0.n.a(motionEvent, 8194)) {
                float x10 = motionEvent.getX();
                float f10 = i21;
                float y10 = motionEvent.getY();
                float f11 = i23;
                if (f10 < 0.0f) {
                    x();
                    d.a.a(this.Q, (-f10) / getWidth(), 1.0f - (y10 / getHeight()));
                } else if (f10 > 0.0f) {
                    y();
                    d.a.a(this.S, f10 / getWidth(), y10 / getHeight());
                } else {
                    z11 = false;
                    if (f11 >= 0.0f) {
                        z();
                        d.a.a(this.R, (-f11) / getHeight(), x10 / getWidth());
                    } else {
                        if (f11 > 0.0f) {
                            w();
                            d.a.a(this.T, f11 / getHeight(), 1.0f - (x10 / getWidth()));
                        }
                        if (!z11 || f10 != 0.0f || f11 != 0.0f) {
                            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                            e0.d.k(this);
                        }
                    }
                    z11 = true;
                    if (!z11) {
                    }
                    WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
                    e0.d.k(this);
                }
                z11 = true;
                if (f11 >= 0.0f) {
                }
                z11 = true;
                if (!z11) {
                }
                WeakHashMap<View, p0> weakHashMap22 = v0.e0.f32846a;
                e0.d.k(this);
            }
            m(i10, i11);
        }
        if (i14 != 0 || i19 != 0) {
            v(i14, i19);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        if (z10 || i14 != 0 || i19 != 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof o) && this.u.q((o) layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        n nVar = this.u;
        if (nVar == null || !nVar.o()) {
            return 0;
        }
        return this.u.u(this.f5487p0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollOffset() {
        n nVar = this.u;
        if (nVar == null || !nVar.o()) {
            return 0;
        }
        return this.u.v(this.f5487p0);
    }

    @Override // android.view.View
    public final int computeHorizontalScrollRange() {
        n nVar = this.u;
        if (nVar == null || !nVar.o()) {
            return 0;
        }
        return this.u.w(this.f5487p0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollExtent() {
        n nVar = this.u;
        if (nVar == null || !nVar.p()) {
            return 0;
        }
        return this.u.x(this.f5487p0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollOffset() {
        n nVar = this.u;
        if (nVar == null || !nVar.p()) {
            return 0;
        }
        return this.u.y(this.f5487p0);
    }

    @Override // android.view.View
    public final int computeVerticalScrollRange() {
        n nVar = this.u;
        if (nVar == null || !nVar.p()) {
            return 0;
        }
        return this.u.z(this.f5487p0);
    }

    public final void d0(int i10, int i11, int[] iArr) {
        int i12;
        int i13;
        d0 d0Var;
        h0();
        T();
        int i14 = r0.l.f28965a;
        l.a.a("RV Scroll");
        a0 a0Var = this.f5487p0;
        B(a0Var);
        u uVar = this.f5468b;
        if (i10 != 0) {
            i12 = this.u.A0(i10, uVar, a0Var);
        } else {
            i12 = 0;
        }
        if (i11 != 0) {
            i13 = this.u.C0(i11, uVar, a0Var);
        } else {
            i13 = 0;
        }
        l.a.b();
        int e10 = this.f5474e.e();
        for (int i15 = 0; i15 < e10; i15++) {
            View d5 = this.f5474e.d(i15);
            d0 L = L(d5);
            if (L != null && (d0Var = L.f5538i) != null) {
                int left = d5.getLeft();
                int top = d5.getTop();
                View view = d0Var.f5531a;
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
        U(true);
        i0(false);
        if (iArr != null) {
            iArr[0] = i12;
            iArr[1] = i13;
        }
    }

    @Override // android.view.View
    public final boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().a(f10, f11, z10);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().b(f10, f11);
    }

    @Override // android.view.View
    public final boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, 0, iArr, iArr2);
    }

    @Override // android.view.View
    public final boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().e(i10, i11, i12, i13, iArr, 0, null);
    }

    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        super.draw(canvas);
        ArrayList<m> arrayList = this.f5501x;
        int size = arrayList.size();
        boolean z13 = false;
        for (int i12 = 0; i12 < size; i12++) {
            arrayList.get(i12).f(canvas, this, this.f5487p0);
        }
        EdgeEffect edgeEffect = this.Q;
        boolean z14 = true;
        if (edgeEffect != null && !edgeEffect.isFinished()) {
            int save = canvas.save();
            if (this.f5478i) {
                i11 = getPaddingBottom();
            } else {
                i11 = 0;
            }
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + i11, 0.0f);
            EdgeEffect edgeEffect2 = this.Q;
            if (edgeEffect2 != null && edgeEffect2.draw(canvas)) {
                z10 = true;
            } else {
                z10 = false;
            }
            canvas.restoreToCount(save);
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect3 = this.R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int save2 = canvas.save();
            if (this.f5478i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.R;
            if (edgeEffect4 != null && edgeEffect4.draw(canvas)) {
                z12 = true;
            } else {
                z12 = false;
            }
            z10 |= z12;
            canvas.restoreToCount(save2);
        }
        EdgeEffect edgeEffect5 = this.S;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int save3 = canvas.save();
            int width = getWidth();
            if (this.f5478i) {
                i10 = getPaddingTop();
            } else {
                i10 = 0;
            }
            canvas.rotate(90.0f);
            canvas.translate(i10, -width);
            EdgeEffect edgeEffect6 = this.S;
            if (edgeEffect6 != null && edgeEffect6.draw(canvas)) {
                z11 = true;
            } else {
                z11 = false;
            }
            z10 |= z11;
            canvas.restoreToCount(save3);
        }
        EdgeEffect edgeEffect7 = this.T;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int save4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f5478i) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.T;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z13 = true;
            }
            z10 |= z13;
            canvas.restoreToCount(save4);
        }
        if (z10 || this.U == null || arrayList.size() <= 0 || !this.U.f()) {
            z14 = z10;
        }
        if (z14) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.d.k(this);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    public final void e0(int i10) {
        z zVar;
        if (this.F) {
            return;
        }
        setScrollState(0);
        c0 c0Var = this.f5483m0;
        RecyclerView.this.removeCallbacks(c0Var);
        c0Var.f5524c.abortAnimation();
        n nVar = this.u;
        if (nVar != null && (zVar = nVar.f5566e) != null) {
            zVar.d();
        }
        n nVar2 = this.u;
        if (nVar2 == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            nVar2.B0(i10);
            awakenScrollBars();
        }
    }

    public final void f0(int i10, int i11, boolean z10) {
        n nVar = this.u;
        if (nVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        int i12 = 0;
        if (!nVar.o()) {
            i10 = 0;
        }
        if (!this.u.p()) {
            i11 = 0;
        }
        if (i10 != 0 || i11 != 0) {
            if (z10) {
                if (i10 != 0) {
                    i12 = 1;
                }
                if (i11 != 0) {
                    i12 |= 2;
                }
                getScrollingChildHelper().g(i12, 1);
            }
            this.f5483m0.b(i10, i11, Integer.MIN_VALUE, null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x017e, code lost:
    
        if (r3 < 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0186, code lost:
    
        if ((r3 * r2) <= 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x018e, code lost:
    
        if ((r3 * r2) >= 0) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x015a, code lost:
    
        if (r4 > 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0178, code lost:
    
        if (r3 > 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x017b, code lost:
    
        if (r4 < 0) goto L137;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View focusSearch(View view, int i10) {
        boolean z10;
        View view2;
        int i11;
        int i12;
        char c10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i13;
        int i14;
        this.u.getClass();
        boolean z14 = true;
        if (this.f5494t != null && this.u != null && !P() && !this.F) {
            z10 = true;
        } else {
            z10 = false;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        a0 a0Var = this.f5487p0;
        u uVar = this.f5468b;
        if (z10 && (i10 == 2 || i10 == 1)) {
            if (this.u.p()) {
                if (i10 == 2) {
                    i14 = 130;
                } else {
                    i14 = 33;
                }
                if (focusFinder.findNextFocus(this, view, i14) == null) {
                    z11 = true;
                    if (!z11 && this.u.o()) {
                        if (this.u.M() != 1) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (i10 != 2) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!(z12 ^ z13)) {
                            i13 = 66;
                        } else {
                            i13 = 17;
                        }
                        if (focusFinder.findNextFocus(this, view, i13) != null) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                    if (z11) {
                        n();
                        if (C(view) == null) {
                            return null;
                        }
                        h0();
                        this.u.c0(view, i10, uVar, a0Var);
                        i0(false);
                    }
                    view2 = focusFinder.findNextFocus(this, view, i10);
                }
            }
            z11 = false;
            if (!z11) {
                if (this.u.M() != 1) {
                }
                if (i10 != 2) {
                }
                if (!(z12 ^ z13)) {
                }
                if (focusFinder.findNextFocus(this, view, i13) != null) {
                }
            }
            if (z11) {
            }
            view2 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View findNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (findNextFocus == null && z10) {
                n();
                if (C(view) == null) {
                    return null;
                }
                h0();
                view2 = this.u.c0(view, i10, uVar, a0Var);
                i0(false);
            } else {
                view2 = findNextFocus;
            }
        }
        if (view2 != null && !view2.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i10);
            }
            a0(view2, null);
            return view;
        }
        if (view2 != null && view2 != this && view2 != view) {
            if (C(view2) == null) {
                z14 = false;
            } else if (view != null && C(view) != null) {
                int width = view.getWidth();
                int height = view.getHeight();
                Rect rect = this.f5488q;
                rect.set(0, 0, width, height);
                int width2 = view2.getWidth();
                int height2 = view2.getHeight();
                Rect rect2 = this.f5490r;
                rect2.set(0, 0, width2, height2);
                offsetDescendantRectToMyCoords(view, rect);
                offsetDescendantRectToMyCoords(view2, rect2);
                if (this.u.M() == 1) {
                    i11 = -1;
                } else {
                    i11 = 1;
                }
                int i15 = rect.left;
                int i16 = rect2.left;
                if ((i15 < i16 || rect.right <= i16) && rect.right < rect2.right) {
                    i12 = 1;
                } else {
                    int i17 = rect.right;
                    int i18 = rect2.right;
                    if ((i17 > i18 || i15 >= i18) && i15 > i16) {
                        i12 = -1;
                    } else {
                        i12 = 0;
                    }
                }
                int i19 = rect.top;
                int i20 = rect2.top;
                if ((i19 < i20 || rect.bottom <= i20) && rect.bottom < rect2.bottom) {
                    c10 = 1;
                } else {
                    int i21 = rect.bottom;
                    int i22 = rect2.bottom;
                    if ((i21 > i22 || i19 >= i22) && i19 > i20) {
                        c10 = 65535;
                    } else {
                        c10 = 0;
                    }
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 17) {
                            if (i10 != 33) {
                                if (i10 != 66) {
                                    if (i10 != 130) {
                                        throw new IllegalArgumentException("Invalid direction: " + i10 + A());
                                    }
                                }
                            }
                        }
                    } else if (c10 <= 0) {
                        if (c10 == 0) {
                        }
                    }
                } else if (c10 >= 0) {
                    if (c10 == 0) {
                    }
                }
            }
            if (z14) {
                return super.focusSearch(view, i10);
            }
            return view2;
        }
        z14 = false;
        if (z14) {
        }
    }

    public final void g(d0 d0Var) {
        boolean z10;
        View view = d0Var.f5531a;
        if (view.getParent() == this) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f5468b.k(L(view));
        if (d0Var.l()) {
            this.f5474e.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.f5474e.a(-1, view, true);
            return;
        }
        androidx.recyclerview.widget.c cVar = this.f5474e;
        int indexOfChild = ((androidx.recyclerview.widget.y) cVar.f5668a).f5835a.indexOfChild(view);
        if (indexOfChild >= 0) {
            cVar.f5669b.h(indexOfChild);
            cVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public final void g0(int i10) {
        if (this.F) {
            return;
        }
        n nVar = this.u;
        if (nVar == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            nVar.L0(this, i10);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        n nVar = this.u;
        if (nVar != null) {
            return nVar.C();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + A());
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        n nVar = this.u;
        if (nVar != null) {
            return nVar.D(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + A());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public f getAdapter() {
        return this.f5494t;
    }

    @Override // android.view.View
    public int getBaseline() {
        n nVar = this.u;
        if (nVar != null) {
            nVar.getClass();
            return -1;
        }
        return super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f5478i;
    }

    public androidx.recyclerview.widget.a0 getCompatAccessibilityDelegate() {
        return this.f5500w0;
    }

    @NonNull
    public j getEdgeEffectFactory() {
        return this.P;
    }

    public k getItemAnimator() {
        return this.U;
    }

    public int getItemDecorationCount() {
        return this.f5501x.size();
    }

    public n getLayoutManager() {
        return this.u;
    }

    public int getMaxFlingVelocity() {
        return this.f5479i0;
    }

    public int getMinFlingVelocity() {
        return this.f5477h0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public long getNanoTime() {
        return System.nanoTime();
    }

    public q getOnFlingListener() {
        return this.g0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f5482l0;
    }

    @NonNull
    public t getRecycledViewPool() {
        return this.f5468b.c();
    }

    public int getScrollState() {
        return this.V;
    }

    public final void h(@NonNull m mVar) {
        n nVar = this.u;
        if (nVar != null) {
            nVar.m("Cannot add item decoration during a scroll  or layout");
        }
        ArrayList<m> arrayList = this.f5501x;
        if (arrayList.isEmpty()) {
            setWillNotDraw(false);
        }
        arrayList.add(mVar);
        R();
        requestLayout();
    }

    public final void h0() {
        int i10 = this.D + 1;
        this.D = i10;
        if (i10 == 1 && !this.F) {
            this.E = false;
        }
    }

    @Override // android.view.View
    public final boolean hasNestedScrollingParent() {
        if (getScrollingChildHelper().f(0) == null) {
            return false;
        }
        return true;
    }

    public final void i(@NonNull s sVar) {
        if (this.f5491r0 == null) {
            this.f5491r0 = new ArrayList();
        }
        this.f5491r0.add(sVar);
    }

    public final void i0(boolean z10) {
        if (this.D < 1) {
            this.D = 1;
        }
        if (!z10 && !this.F) {
            this.E = false;
        }
        if (this.D == 1) {
            if (z10 && this.E && !this.F && this.u != null && this.f5494t != null) {
                q();
            }
            if (!this.F) {
                this.E = false;
            }
        }
        this.D--;
    }

    @Override // android.view.View
    public final boolean isAttachedToWindow() {
        return this.A;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.F;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().f32881d;
    }

    public final void j(String str) {
        if (P()) {
            if (str == null) {
                throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + A());
            }
            throw new IllegalStateException(str);
        }
        if (this.O > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + A()));
        }
    }

    public final void l() {
        int h10 = this.f5474e.h();
        for (int i10 = 0; i10 < h10; i10++) {
            d0 M = M(this.f5474e.g(i10));
            if (!M.p()) {
                M.f5534d = -1;
                M.f5537g = -1;
            }
        }
        u uVar = this.f5468b;
        ArrayList<d0> arrayList = uVar.f5594c;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            d0 d0Var = arrayList.get(i11);
            d0Var.f5534d = -1;
            d0Var.f5537g = -1;
        }
        ArrayList<d0> arrayList2 = uVar.f5592a;
        int size2 = arrayList2.size();
        for (int i12 = 0; i12 < size2; i12++) {
            d0 d0Var2 = arrayList2.get(i12);
            d0Var2.f5534d = -1;
            d0Var2.f5537g = -1;
        }
        ArrayList<d0> arrayList3 = uVar.f5593b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i13 = 0; i13 < size3; i13++) {
                d0 d0Var3 = uVar.f5593b.get(i13);
                d0Var3.f5534d = -1;
                d0Var3.f5537g = -1;
            }
        }
    }

    public final void m(int i10, int i11) {
        boolean z10;
        EdgeEffect edgeEffect = this.Q;
        if (edgeEffect != null && !edgeEffect.isFinished() && i10 > 0) {
            this.Q.onRelease();
            z10 = this.Q.isFinished();
        } else {
            z10 = false;
        }
        EdgeEffect edgeEffect2 = this.S;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.S.onRelease();
            z10 |= this.S.isFinished();
        }
        EdgeEffect edgeEffect3 = this.R;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.R.onRelease();
            z10 |= this.R.isFinished();
        }
        EdgeEffect edgeEffect4 = this.T;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.T.onRelease();
            z10 |= this.T.isFinished();
        }
        if (z10) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.d.k(this);
        }
    }

    public final void n() {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.C && !this.L) {
            if (!this.f5472d.g()) {
                return;
            }
            androidx.recyclerview.widget.a aVar = this.f5472d;
            int i10 = aVar.f5654f;
            boolean z13 = false;
            if ((4 & i10) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                if ((i10 & 11) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (!z11) {
                    int i11 = r0.l.f28965a;
                    l.a.a("RV PartialInvalidate");
                    h0();
                    T();
                    this.f5472d.j();
                    if (!this.E) {
                        int e10 = this.f5474e.e();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= e10) {
                                break;
                            }
                            d0 M = M(this.f5474e.d(i12));
                            if (M != null && !M.p()) {
                                if ((M.f5539j & 2) != 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (z12) {
                                    z13 = true;
                                    break;
                                }
                            }
                            i12++;
                        }
                        if (z13) {
                            q();
                        } else {
                            this.f5472d.b();
                        }
                    }
                    i0(true);
                    U(true);
                    l.a.b();
                    return;
                }
            }
            if (aVar.g()) {
                int i13 = r0.l.f28965a;
                l.a.a("RV FullInvalidate");
                q();
                l.a.b();
                return;
            }
            return;
        }
        int i14 = r0.l.f28965a;
        l.a.a("RV FullInvalidate");
        q();
        l.a.b();
    }

    public final void o(int i10, int i11) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        setMeasuredDimension(n.r(i10, paddingRight, e0.d.e(this)), n.r(i11, getPaddingBottom() + getPaddingTop(), e0.d.d(this)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (r1 >= 30.0f) goto L20;
     */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        boolean z10;
        float f10;
        super.onAttachedToWindow();
        this.N = 0;
        this.A = true;
        if (this.C && !isLayoutRequested()) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.C = z10;
        n nVar = this.u;
        if (nVar != null) {
            nVar.f5568i = true;
            nVar.a0(this);
        }
        this.f5498v0 = false;
        ThreadLocal<androidx.recyclerview.widget.p> threadLocal = androidx.recyclerview.widget.p.f5797e;
        androidx.recyclerview.widget.p pVar = threadLocal.get();
        this.f5484n0 = pVar;
        if (pVar == null) {
            this.f5484n0 = new androidx.recyclerview.widget.p();
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            Display b9 = e0.e.b(this);
            if (!isInEditMode() && b9 != null) {
                f10 = b9.getRefreshRate();
            }
            f10 = 60.0f;
            androidx.recyclerview.widget.p pVar2 = this.f5484n0;
            pVar2.f5801c = 1.0E9f / f10;
            threadLocal.set(pVar2);
        }
        this.f5484n0.f5799a.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        z zVar;
        super.onDetachedFromWindow();
        k kVar = this.U;
        if (kVar != null) {
            kVar.e();
        }
        setScrollState(0);
        c0 c0Var = this.f5483m0;
        RecyclerView.this.removeCallbacks(c0Var);
        c0Var.f5524c.abortAnimation();
        n nVar = this.u;
        if (nVar != null && (zVar = nVar.f5566e) != null) {
            zVar.d();
        }
        this.A = false;
        n nVar2 = this.u;
        if (nVar2 != null) {
            nVar2.f5568i = false;
            nVar2.b0(this);
        }
        this.C0.clear();
        removeCallbacks(this.D0);
        this.f5475f.getClass();
        do {
        } while (f0.a.f5693d.b() != null);
        androidx.recyclerview.widget.p pVar = this.f5484n0;
        if (pVar != null) {
            pVar.f5799a.remove(this);
            this.f5484n0 = null;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ArrayList<m> arrayList = this.f5501x;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).e(canvas, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0082  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float f11;
        n nVar;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        if (this.u != null && !this.F && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                if (this.u.p()) {
                    f10 = -motionEvent.getAxisValue(9);
                } else {
                    f10 = 0.0f;
                }
                if (this.u.o()) {
                    f11 = motionEvent.getAxisValue(10);
                    if (f10 == 0.0f || f11 != 0.0f) {
                        int i15 = (int) (f11 * this.f5480j0);
                        int i16 = (int) (f10 * this.f5481k0);
                        nVar = this.u;
                        if (nVar == null) {
                            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                        } else if (!this.F) {
                            int[] iArr = this.B0;
                            iArr[0] = 0;
                            iArr[1] = 0;
                            boolean o10 = nVar.o();
                            boolean p10 = this.u.p();
                            if (p10) {
                                i10 = (o10 ? 1 : 0) | 2;
                            } else {
                                i10 = o10 ? 1 : 0;
                            }
                            getScrollingChildHelper().g(i10, 1);
                            if (o10) {
                                i11 = i15;
                            } else {
                                i11 = 0;
                            }
                            if (p10) {
                                i12 = i16;
                            } else {
                                i12 = 0;
                            }
                            if (t(i11, i12, 1, this.B0, this.f5506z0)) {
                                i15 -= iArr[0];
                                i16 -= iArr[1];
                            }
                            if (o10) {
                                i13 = i15;
                            } else {
                                i13 = 0;
                            }
                            if (p10) {
                                i14 = i16;
                            } else {
                                i14 = 0;
                            }
                            c0(i13, i14, motionEvent, 1);
                            androidx.recyclerview.widget.p pVar = this.f5484n0;
                            if (pVar != null && (i15 != 0 || i16 != 0)) {
                                pVar.a(this, i15, i16);
                            }
                            a(1);
                        }
                    }
                }
                f11 = 0.0f;
                if (f10 == 0.0f) {
                }
                int i152 = (int) (f11 * this.f5480j0);
                int i162 = (int) (f10 * this.f5481k0);
                nVar = this.u;
                if (nVar == null) {
                }
            } else {
                if ((motionEvent.getSource() & 4194304) != 0) {
                    f11 = motionEvent.getAxisValue(26);
                    if (this.u.p()) {
                        f10 = -f11;
                        f11 = 0.0f;
                        if (f10 == 0.0f) {
                        }
                        int i1522 = (int) (f11 * this.f5480j0);
                        int i1622 = (int) (f10 * this.f5481k0);
                        nVar = this.u;
                        if (nVar == null) {
                        }
                    } else if (this.u.o()) {
                        f10 = 0.0f;
                        if (f10 == 0.0f) {
                        }
                        int i15222 = (int) (f11 * this.f5480j0);
                        int i16222 = (int) (f10 * this.f5481k0);
                        nVar = this.u;
                        if (nVar == null) {
                        }
                    }
                }
                f10 = 0.0f;
                f11 = 0.0f;
                if (f10 == 0.0f) {
                }
                int i152222 = (int) (f11 * this.f5480j0);
                int i162222 = (int) (f10 * this.f5481k0);
                nVar = this.u;
                if (nVar == null) {
                }
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.F) {
            return false;
        }
        this.f5505z = null;
        if (D(motionEvent)) {
            b0();
            setScrollState(0);
            return true;
        }
        n nVar = this.u;
        if (nVar == null) {
            return false;
        }
        boolean o10 = nVar.o();
        boolean p10 = this.u.p();
        if (this.f5467a0 == null) {
            this.f5467a0 = VelocityTracker.obtain();
        }
        this.f5467a0.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                V(motionEvent);
                            }
                        } else {
                            this.W = motionEvent.getPointerId(actionIndex);
                            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f5473d0 = x10;
                            this.f5469b0 = x10;
                            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.e0 = y10;
                            this.f5471c0 = y10;
                        }
                    } else {
                        b0();
                        setScrollState(0);
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.W);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.W + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x11 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y11 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    if (this.V != 1) {
                        int i10 = x11 - this.f5469b0;
                        int i11 = y11 - this.f5471c0;
                        if (o10 != 0 && Math.abs(i10) > this.f5476f0) {
                            this.f5473d0 = x11;
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (p10 && Math.abs(i11) > this.f5476f0) {
                            this.e0 = y11;
                            z10 = true;
                        }
                        if (z10) {
                            setScrollState(1);
                        }
                    }
                }
            } else {
                this.f5467a0.clear();
                a(0);
            }
        } else {
            if (this.G) {
                this.G = false;
            }
            this.W = motionEvent.getPointerId(0);
            int x12 = (int) (motionEvent.getX() + 0.5f);
            this.f5473d0 = x12;
            this.f5469b0 = x12;
            int y12 = (int) (motionEvent.getY() + 0.5f);
            this.e0 = y12;
            this.f5471c0 = y12;
            if (this.V == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                a(1);
            }
            int[] iArr = this.A0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i12 = o10;
            if (p10) {
                i12 = (o10 ? 1 : 0) | 2;
            }
            getScrollingChildHelper().g(i12, 0);
        }
        if (this.V != 1) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14 = r0.l.f28965a;
        l.a.a("RV OnLayout");
        q();
        l.a.b();
        this.C = true;
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        n nVar = this.u;
        if (nVar == null) {
            o(i10, i11);
            return;
        }
        boolean U = nVar.U();
        boolean z10 = false;
        a0 a0Var = this.f5487p0;
        if (U) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.u.f5563b.o(i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.E0 = z10;
            if (!z10 && this.f5494t != null) {
                if (a0Var.f5511d == 1) {
                    r();
                }
                this.u.E0(i10, i11);
                a0Var.f5515i = true;
                s();
                this.u.G0(i10, i11);
                if (this.u.J0()) {
                    this.u.E0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                    a0Var.f5515i = true;
                    s();
                    this.u.G0(i10, i11);
                }
                this.F0 = getMeasuredWidth();
                this.G0 = getMeasuredHeight();
                return;
            }
            return;
        }
        if (this.B) {
            this.u.f5563b.o(i10, i11);
            return;
        }
        if (this.I) {
            h0();
            T();
            X();
            U(true);
            if (a0Var.f5517k) {
                a0Var.f5514g = true;
            } else {
                this.f5472d.c();
                a0Var.f5514g = false;
            }
            this.I = false;
            i0(false);
        } else if (a0Var.f5517k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        f fVar = this.f5494t;
        if (fVar != null) {
            a0Var.f5512e = fVar.m();
        } else {
            a0Var.f5512e = 0;
        }
        h0();
        this.u.f5563b.o(i10, i11);
        i0(false);
        a0Var.f5514g = false;
    }

    @Override // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (P()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof x)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        x xVar = (x) parcelable;
        this.f5470c = xVar;
        super.onRestoreInstanceState(xVar.f13459a);
        requestLayout();
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        x xVar = new x(super.onSaveInstanceState());
        x xVar2 = this.f5470c;
        if (xVar2 != null) {
            xVar.f5600c = xVar2.f5600c;
        } else {
            n nVar = this.u;
            if (nVar != null) {
                xVar.f5600c = nVar.q0();
            } else {
                xVar.f5600c = null;
            }
        }
        return xVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 != i12 || i11 != i13) {
            this.T = null;
            this.R = null;
            this.S = null;
            this.Q = null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x02b2, code lost:
    
        if (r0 != false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x025b, code lost:
    
        if (r7 == false) goto L155;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0115  */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        float f10;
        float f11;
        boolean z11;
        boolean z12;
        boolean z13;
        int minFlingVelocity;
        boolean z14;
        z c10;
        int e10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z15;
        boolean z16 = false;
        if (this.F || this.G) {
            return false;
        }
        r rVar = this.f5505z;
        if (rVar == null) {
            if (motionEvent.getAction() == 0) {
                z10 = false;
            } else {
                z10 = D(motionEvent);
            }
        } else {
            rVar.a(this, motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.f5505z = null;
            }
            z10 = true;
        }
        if (z10) {
            b0();
            setScrollState(0);
            return true;
        }
        n nVar = this.u;
        if (nVar == null) {
            return false;
        }
        boolean o10 = nVar.o();
        boolean p10 = this.u.p();
        if (this.f5467a0 == null) {
            this.f5467a0 = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int[] iArr = this.A0;
        if (actionMasked == 0) {
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        obtain.offsetLocation(iArr[0], iArr[1]);
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                V(motionEvent);
                            }
                        } else {
                            this.W = motionEvent.getPointerId(actionIndex);
                            int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                            this.f5473d0 = x10;
                            this.f5469b0 = x10;
                            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                            this.e0 = y10;
                            this.f5471c0 = y10;
                        }
                    } else {
                        b0();
                        setScrollState(0);
                    }
                } else {
                    int findPointerIndex = motionEvent.findPointerIndex(this.W);
                    if (findPointerIndex < 0) {
                        Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.W + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x11 = (int) (motionEvent.getX(findPointerIndex) + 0.5f);
                    int y11 = (int) (motionEvent.getY(findPointerIndex) + 0.5f);
                    int i14 = this.f5473d0 - x11;
                    int i15 = this.e0 - y11;
                    if (this.V != 1) {
                        if (o10 != 0) {
                            if (i14 > 0) {
                                i14 = Math.max(0, i14 - this.f5476f0);
                            } else {
                                i14 = Math.min(0, i14 + this.f5476f0);
                            }
                            if (i14 != 0) {
                                z15 = true;
                                if (p10) {
                                    if (i15 > 0) {
                                        i15 = Math.max(0, i15 - this.f5476f0);
                                    } else {
                                        i15 = Math.min(0, i15 + this.f5476f0);
                                    }
                                    if (i15 != 0) {
                                        z15 = true;
                                    }
                                }
                                if (z15) {
                                    setScrollState(1);
                                }
                            }
                        }
                        z15 = false;
                        if (p10) {
                        }
                        if (z15) {
                        }
                    }
                    int i16 = i14;
                    int i17 = i15;
                    if (this.V == 1) {
                        int[] iArr2 = this.B0;
                        iArr2[0] = 0;
                        iArr2[1] = 0;
                        if (o10 != 0) {
                            i10 = i16;
                        } else {
                            i10 = 0;
                        }
                        if (p10) {
                            i11 = i17;
                        } else {
                            i11 = 0;
                        }
                        boolean t7 = t(i10, i11, 0, iArr2, this.f5506z0);
                        int[] iArr3 = this.f5506z0;
                        if (t7) {
                            i16 -= iArr2[0];
                            i17 -= iArr2[1];
                            iArr[0] = iArr[0] + iArr3[0];
                            iArr[1] = iArr[1] + iArr3[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        int i18 = i16;
                        int i19 = i17;
                        this.f5473d0 = x11 - iArr3[0];
                        this.e0 = y11 - iArr3[1];
                        if (o10 != 0) {
                            i12 = i18;
                        } else {
                            i12 = 0;
                        }
                        if (p10) {
                            i13 = i19;
                        } else {
                            i13 = 0;
                        }
                        if (c0(i12, i13, motionEvent, 0)) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        androidx.recyclerview.widget.p pVar = this.f5484n0;
                        if (pVar != null && (i18 != 0 || i19 != 0)) {
                            pVar.a(this, i18, i19);
                        }
                    }
                }
            } else {
                this.f5467a0.addMovement(obtain);
                VelocityTracker velocityTracker = this.f5467a0;
                int i20 = this.f5479i0;
                velocityTracker.computeCurrentVelocity(CloseCodes.NORMAL_CLOSURE, i20);
                if (o10 != 0) {
                    f10 = -this.f5467a0.getXVelocity(this.W);
                } else {
                    f10 = 0.0f;
                }
                if (p10) {
                    f11 = -this.f5467a0.getYVelocity(this.W);
                } else {
                    f11 = 0.0f;
                }
                if (f10 != 0.0f || f11 != 0.0f) {
                    int i21 = (int) f10;
                    int i22 = (int) f11;
                    n nVar2 = this.u;
                    if (nVar2 == null) {
                        Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                    } else if (!this.F) {
                        int o11 = nVar2.o();
                        boolean p11 = this.u.p();
                        int i23 = this.f5477h0;
                        if (o11 == 0 || Math.abs(i21) < i23) {
                            i21 = 0;
                        }
                        if (!p11 || Math.abs(i22) < i23) {
                            i22 = 0;
                        }
                        if (i21 != 0 || i22 != 0) {
                            float f12 = i21;
                            float f13 = i22;
                            if (!dispatchNestedPreFling(f12, f13)) {
                                if (o11 == 0 && !p11) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                dispatchNestedFling(f12, f13, z11);
                                q qVar = this.g0;
                                if (qVar != null) {
                                    androidx.recyclerview.widget.d0 d0Var = (androidx.recyclerview.widget.d0) qVar;
                                    n layoutManager = d0Var.f5676a.getLayoutManager();
                                    if (layoutManager != null && d0Var.f5676a.getAdapter() != null && (Math.abs(i22) > (minFlingVelocity = d0Var.f5676a.getMinFlingVelocity()) || Math.abs(i21) > minFlingVelocity)) {
                                        if (!(layoutManager instanceof z.b) || (c10 = d0Var.c(layoutManager)) == null || (e10 = d0Var.e(layoutManager, i21, i22)) == -1) {
                                            z14 = false;
                                        } else {
                                            c10.f5601a = e10;
                                            layoutManager.M0(c10);
                                            z14 = true;
                                        }
                                        if (z14) {
                                            z13 = true;
                                        }
                                    }
                                    z13 = false;
                                }
                                if (z11) {
                                    if (p11) {
                                        o11 = (o11 == true ? 1 : 0) | 2;
                                    }
                                    getScrollingChildHelper().g(o11, 1);
                                    int i24 = -i20;
                                    int max = Math.max(i24, Math.min(i21, i20));
                                    int max2 = Math.max(i24, Math.min(i22, i20));
                                    c0 c0Var = this.f5483m0;
                                    RecyclerView recyclerView = RecyclerView.this;
                                    recyclerView.setScrollState(2);
                                    c0Var.f5523b = 0;
                                    c0Var.f5522a = 0;
                                    Interpolator interpolator = c0Var.f5525d;
                                    c cVar = K0;
                                    if (interpolator != cVar) {
                                        c0Var.f5525d = cVar;
                                        c0Var.f5524c = new OverScroller(recyclerView.getContext(), cVar);
                                    }
                                    c0Var.f5524c.fling(0, 0, max, max2, Integer.MIN_VALUE, a.e.API_PRIORITY_OTHER, Integer.MIN_VALUE, a.e.API_PRIORITY_OTHER);
                                    c0Var.a();
                                    z12 = true;
                                }
                            }
                        }
                    }
                    z12 = false;
                }
                setScrollState(0);
                b0();
                z16 = true;
            }
        } else {
            this.W = motionEvent.getPointerId(0);
            int x12 = (int) (motionEvent.getX() + 0.5f);
            this.f5473d0 = x12;
            this.f5469b0 = x12;
            int y12 = (int) (motionEvent.getY() + 0.5f);
            this.e0 = y12;
            this.f5471c0 = y12;
            int i25 = o10;
            if (p10) {
                i25 = (o10 ? 1 : 0) | 2;
            }
            getScrollingChildHelper().g(i25, 0);
        }
        if (!z16) {
            this.f5467a0.addMovement(obtain);
        }
        obtain.recycle();
        return true;
    }

    public final void p(View view) {
        d0 M = M(view);
        f fVar = this.f5494t;
        if (fVar != null && M != null) {
            fVar.y(M);
        }
        ArrayList arrayList = this.K;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((p) this.K.get(size)).a(view);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:162:0x0323, code lost:
    
        if (r17.f5474e.j(getFocusedChild()) == false) goto L221;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c2  */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [androidx.recyclerview.widget.RecyclerView$d0] */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q() {
        boolean z10;
        ?? r10;
        d0 G;
        View findViewById;
        boolean z11;
        boolean g4;
        int i10;
        if (this.f5494t == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.u == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        a0 a0Var = this.f5487p0;
        boolean z12 = false;
        a0Var.f5515i = false;
        int i11 = 1;
        if (this.E0 && (this.F0 != getWidth() || this.G0 != getHeight())) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.F0 = 0;
        this.G0 = 0;
        this.E0 = false;
        if (a0Var.f5511d == 1) {
            r();
            this.u.D0(this);
            s();
        } else {
            androidx.recyclerview.widget.a aVar = this.f5472d;
            if (!aVar.f5651c.isEmpty() && !aVar.f5650b.isEmpty()) {
                z12 = true;
            }
            if (!z12 && !z10 && this.u.f5574v == getWidth() && this.u.f5575w == getHeight()) {
                this.u.D0(this);
            } else {
                this.u.D0(this);
                s();
            }
        }
        a0Var.a(4);
        h0();
        T();
        a0Var.f5511d = 1;
        boolean z13 = a0Var.f5516j;
        View view = null;
        u uVar = this.f5468b;
        f0 f0Var = this.f5475f;
        if (z13) {
            int e10 = this.f5474e.e() - 1;
            while (e10 >= 0) {
                d0 M = M(this.f5474e.d(e10));
                if (!M.p()) {
                    long I = I(M);
                    this.U.getClass();
                    k.c cVar = new k.c();
                    cVar.a(M);
                    d0 d0Var = (d0) f0Var.f5692b.e(I, null);
                    if (d0Var != null && !d0Var.p()) {
                        w.h<d0, f0.a> hVar = f0Var.f5691a;
                        f0.a orDefault = hVar.getOrDefault(d0Var, null);
                        if (orDefault != null && (orDefault.f5694a & i11) != 0) {
                            i10 = i11;
                        } else {
                            i10 = 0;
                        }
                        f0.a orDefault2 = hVar.getOrDefault(M, null);
                        if (orDefault2 == null || (orDefault2.f5694a & i11) == 0) {
                            i11 = 0;
                        }
                        if (i10 != 0 && d0Var == M) {
                            f0Var.a(M, cVar);
                        } else {
                            k.c b9 = f0Var.b(d0Var, 4);
                            f0Var.a(M, cVar);
                            k.c b10 = f0Var.b(M, 8);
                            if (b9 == null) {
                                int e11 = this.f5474e.e();
                                for (int i12 = 0; i12 < e11; i12++) {
                                    d0 M2 = M(this.f5474e.d(i12));
                                    if (M2 != M && I(M2) == I) {
                                        f fVar = this.f5494t;
                                        if (fVar != null && fVar.f5551b) {
                                            throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + M2 + " \n View Holder 2:" + M + A());
                                        }
                                        throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + M2 + " \n View Holder 2:" + M + A());
                                    }
                                }
                                Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + d0Var + " cannot be found but it is necessary for " + M + A());
                            } else {
                                d0Var.o(false);
                                if (i10 != 0) {
                                    g(d0Var);
                                }
                                if (d0Var != M) {
                                    if (i11 != 0) {
                                        g(M);
                                    }
                                    d0Var.h = M;
                                    g(d0Var);
                                    uVar.k(d0Var);
                                    M.o(false);
                                    M.f5538i = d0Var;
                                }
                                if (this.U.a(d0Var, M, b9, b10)) {
                                    W();
                                }
                            }
                        }
                    } else {
                        f0Var.a(M, cVar);
                    }
                }
                e10--;
                i11 = 1;
            }
            w.h<d0, f0.a> hVar2 = f0Var.f5691a;
            int i13 = hVar2.f33700c;
            while (true) {
                i13--;
                if (i13 < 0) {
                    break;
                }
                d0 k10 = hVar2.k(i13);
                f0.a m4 = hVar2.m(i13);
                int i14 = m4.f5694a;
                int i15 = i14 & 3;
                d dVar = this.H0;
                if (i15 == 3) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.u.w0(k10.f5531a, recyclerView.f5468b);
                } else if ((i14 & 1) != 0) {
                    k.c cVar2 = m4.f5695b;
                    if (cVar2 == null) {
                        RecyclerView recyclerView2 = RecyclerView.this;
                        recyclerView2.u.w0(k10.f5531a, recyclerView2.f5468b);
                    } else {
                        dVar.b(k10, cVar2, m4.f5696c);
                    }
                } else if ((i14 & 14) == 14) {
                    dVar.a(k10, m4.f5695b, m4.f5696c);
                } else if ((i14 & 12) == 12) {
                    k.c cVar3 = m4.f5695b;
                    k.c cVar4 = m4.f5696c;
                    dVar.getClass();
                    k10.o(false);
                    RecyclerView recyclerView3 = RecyclerView.this;
                    if (recyclerView3.L) {
                        if (recyclerView3.U.a(k10, k10, cVar3, cVar4)) {
                            recyclerView3.W();
                        }
                    } else {
                        androidx.recyclerview.widget.c0 c0Var = (androidx.recyclerview.widget.c0) recyclerView3.U;
                        c0Var.getClass();
                        int i16 = cVar3.f5559a;
                        int i17 = cVar4.f5559a;
                        if (i16 == i17 && cVar3.f5560b == cVar4.f5560b) {
                            c0Var.c(k10);
                            g4 = false;
                        } else {
                            g4 = c0Var.g(k10, i16, cVar3.f5560b, i17, cVar4.f5560b);
                        }
                        if (g4) {
                            recyclerView3.W();
                        }
                    }
                } else if ((i14 & 4) != 0) {
                    dVar.b(k10, m4.f5695b, null);
                } else if ((i14 & 8) != 0) {
                    dVar.a(k10, m4.f5695b, m4.f5696c);
                }
                m4.f5694a = 0;
                view = null;
                m4.f5695b = null;
                m4.f5696c = null;
                f0.a.f5693d.a(m4);
            }
        }
        this.u.v0(uVar);
        a0Var.f5509b = a0Var.f5512e;
        int i18 = 0;
        this.L = false;
        this.M = false;
        a0Var.f5516j = false;
        a0Var.f5517k = false;
        this.u.f5567f = false;
        ArrayList<d0> arrayList = uVar.f5593b;
        if (arrayList != null) {
            arrayList.clear();
        }
        n nVar = this.u;
        if (nVar.f5572s) {
            nVar.f5571r = 0;
            nVar.f5572s = false;
            uVar.l();
        }
        this.u.o0(a0Var);
        boolean z14 = true;
        U(true);
        i0(false);
        f0Var.f5691a.clear();
        f0Var.f5692b.b();
        int[] iArr = this.f5502x0;
        int i19 = iArr[0];
        int i20 = iArr[1];
        E(iArr);
        if (iArr[0] == i19 && iArr[1] == i20) {
            z14 = false;
        }
        if (z14) {
            v(0, 0);
        }
        if (this.f5482l0 && this.f5494t != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (!isFocused()) {
            }
            long j10 = a0Var.f5519m;
            if (j10 != -1 && (z11 = this.f5494t.f5551b) && z11) {
                int h10 = this.f5474e.h();
                int i21 = 0;
                r10 = view;
                while (true) {
                    if (i21 >= h10) {
                        break;
                    }
                    d0 M3 = M(this.f5474e.g(i21));
                    if (M3 != null && !M3.j() && M3.f5535e == j10) {
                        if (this.f5474e.j(M3.f5531a)) {
                            r10 = M3;
                        } else {
                            r10 = M3;
                            break;
                        }
                    }
                    i21++;
                    r10 = r10;
                }
            } else {
                r10 = view;
            }
            if (r10 != 0) {
                androidx.recyclerview.widget.c cVar5 = this.f5474e;
                View view2 = r10.f5531a;
                if (!cVar5.j(view2) && view2.hasFocusable()) {
                    view = view2;
                    if (view != null) {
                        int i22 = a0Var.f5520n;
                        if (i22 != -1 && (findViewById = view.findViewById(i22)) != null && findViewById.isFocusable()) {
                            view = findViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
            if (this.f5474e.e() > 0) {
                int i23 = a0Var.f5518l;
                if (i23 != -1) {
                    i18 = i23;
                }
                int b11 = a0Var.b();
                for (int i24 = i18; i24 < b11; i24++) {
                    d0 G2 = G(i24);
                    if (G2 == null) {
                        break;
                    }
                    View view3 = G2.f5531a;
                    if (view3.hasFocusable()) {
                        view = view3;
                        break;
                    }
                }
                int min = Math.min(b11, i18);
                while (true) {
                    min--;
                    if (min < 0 || (G = G(min)) == null) {
                        break;
                    }
                    View view4 = G.f5531a;
                    if (view4.hasFocusable()) {
                        view = view4;
                        break;
                    }
                }
            }
            if (view != null) {
            }
        }
        a0Var.f5519m = -1L;
        a0Var.f5518l = -1;
        a0Var.f5520n = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x007b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r() {
        View view;
        d0 d0Var;
        int H;
        View view2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        View C;
        a0 a0Var = this.f5487p0;
        a0Var.a(1);
        B(a0Var);
        a0Var.f5515i = false;
        h0();
        f0 f0Var = this.f5475f;
        f0Var.f5691a.clear();
        f0Var.f5692b.b();
        T();
        X();
        if (this.f5482l0 && hasFocus() && this.f5494t != null) {
            view = getFocusedChild();
        } else {
            view = null;
        }
        if (view == null || (C = C(view)) == null) {
            d0Var = null;
        } else {
            d0Var = L(C);
        }
        long j10 = -1;
        if (d0Var == null) {
            a0Var.f5519m = -1L;
            a0Var.f5518l = -1;
            a0Var.f5520n = -1;
        } else {
            if (this.f5494t.f5551b) {
                j10 = d0Var.f5535e;
            }
            a0Var.f5519m = j10;
            if (!this.L) {
                if (d0Var.j()) {
                    H = d0Var.f5534d;
                } else {
                    RecyclerView recyclerView = d0Var.f5547r;
                    if (recyclerView != null) {
                        H = recyclerView.H(d0Var);
                    }
                }
                a0Var.f5518l = H;
                view2 = d0Var.f5531a;
                int id2 = view2.getId();
                while (!view2.isFocused() && (view2 instanceof ViewGroup) && view2.hasFocus()) {
                    view2 = ((ViewGroup) view2).getFocusedChild();
                    if (view2.getId() == -1) {
                        id2 = view2.getId();
                    }
                }
                a0Var.f5520n = id2;
            }
            H = -1;
            a0Var.f5518l = H;
            view2 = d0Var.f5531a;
            int id22 = view2.getId();
            while (!view2.isFocused()) {
                view2 = ((ViewGroup) view2).getFocusedChild();
                if (view2.getId() == -1) {
                }
            }
            a0Var.f5520n = id22;
        }
        if (a0Var.f5516j && this.f5495t0) {
            z10 = true;
        } else {
            z10 = false;
        }
        a0Var.h = z10;
        this.f5495t0 = false;
        this.f5493s0 = false;
        a0Var.f5514g = a0Var.f5517k;
        a0Var.f5512e = this.f5494t.m();
        E(this.f5502x0);
        boolean z14 = a0Var.f5516j;
        w.h<d0, f0.a> hVar = f0Var.f5691a;
        if (z14) {
            int e10 = this.f5474e.e();
            for (int i10 = 0; i10 < e10; i10++) {
                d0 M = M(this.f5474e.d(i10));
                if (!M.p() && (!M.h() || this.f5494t.f5551b)) {
                    k kVar = this.U;
                    k.b(M);
                    M.e();
                    kVar.getClass();
                    k.c cVar = new k.c();
                    cVar.a(M);
                    f0.a orDefault = hVar.getOrDefault(M, null);
                    if (orDefault == null) {
                        orDefault = f0.a.a();
                        hVar.put(M, orDefault);
                    }
                    orDefault.f5695b = cVar;
                    orDefault.f5694a |= 4;
                    if (a0Var.h) {
                        if ((M.f5539j & 2) != 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13 && !M.j() && !M.p() && !M.h()) {
                            f0Var.f5692b.g(I(M), M);
                        }
                    }
                }
            }
        }
        if (a0Var.f5517k) {
            int h10 = this.f5474e.h();
            for (int i11 = 0; i11 < h10; i11++) {
                d0 M2 = M(this.f5474e.g(i11));
                if (!M2.p() && M2.f5534d == -1) {
                    M2.f5534d = M2.f5533c;
                }
            }
            boolean z15 = a0Var.f5513f;
            a0Var.f5513f = false;
            this.u.n0(this.f5468b, a0Var);
            a0Var.f5513f = z15;
            for (int i12 = 0; i12 < this.f5474e.e(); i12++) {
                d0 M3 = M(this.f5474e.d(i12));
                if (!M3.p()) {
                    f0.a orDefault2 = hVar.getOrDefault(M3, null);
                    if (orDefault2 != null && (orDefault2.f5694a & 4) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        k.b(M3);
                        if ((M3.f5539j & 8192) != 0) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        k kVar2 = this.U;
                        M3.e();
                        kVar2.getClass();
                        k.c cVar2 = new k.c();
                        cVar2.a(M3);
                        if (z12) {
                            Z(M3, cVar2);
                        } else {
                            f0.a orDefault3 = hVar.getOrDefault(M3, null);
                            if (orDefault3 == null) {
                                orDefault3 = f0.a.a();
                                hVar.put(M3, orDefault3);
                            }
                            orDefault3.f5694a |= 2;
                            orDefault3.f5695b = cVar2;
                        }
                    }
                }
            }
            l();
        } else {
            l();
        }
        U(true);
        i0(false);
        a0Var.f5511d = 2;
    }

    @Override // android.view.ViewGroup
    public final void removeDetachedView(View view, boolean z10) {
        d0 M = M(view);
        if (M != null) {
            if (M.l()) {
                M.f5539j &= -257;
            } else if (!M.p()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + M + A());
            }
        }
        view.clearAnimation();
        p(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestChildFocus(View view, View view2) {
        boolean z10;
        z zVar = this.u.f5566e;
        boolean z11 = true;
        if (zVar != null && zVar.f5605e) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && !P()) {
            z11 = false;
        }
        if (!z11 && view2 != null) {
            a0(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.u.y0(this, view, rect, z10, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z10) {
        ArrayList<r> arrayList = this.f5503y;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).b();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.D == 0 && !this.F) {
            super.requestLayout();
        } else {
            this.E = true;
        }
    }

    public final void s() {
        boolean z10;
        boolean z11;
        h0();
        T();
        a0 a0Var = this.f5487p0;
        a0Var.a(6);
        this.f5472d.c();
        a0Var.f5512e = this.f5494t.m();
        a0Var.f5510c = 0;
        if (this.f5470c != null) {
            f fVar = this.f5494t;
            fVar.getClass();
            int i10 = e.f5549a[fVar.f5552c.ordinal()];
            if (i10 != 1 && (i10 != 2 || fVar.m() > 0)) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                Parcelable parcelable = this.f5470c.f5600c;
                if (parcelable != null) {
                    this.u.p0(parcelable);
                }
                this.f5470c = null;
            }
        }
        a0Var.f5514g = false;
        this.u.n0(this.f5468b, a0Var);
        a0Var.f5513f = false;
        if (a0Var.f5516j && this.U != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        a0Var.f5516j = z10;
        a0Var.f5511d = 4;
        U(true);
        i0(false);
    }

    @Override // android.view.View
    public final void scrollBy(int i10, int i11) {
        n nVar = this.u;
        if (nVar == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.F) {
            return;
        }
        boolean o10 = nVar.o();
        boolean p10 = this.u.p();
        if (o10 || p10) {
            if (!o10) {
                i10 = 0;
            }
            if (!p10) {
                i11 = 0;
            }
            c0(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public final void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        int i10;
        int i11 = 0;
        if (P()) {
            if (accessibilityEvent != null) {
                i10 = w0.b.a(accessibilityEvent);
            } else {
                i10 = 0;
            }
            if (i10 != 0) {
                i11 = i10;
            }
            this.H |= i11;
            i11 = 1;
        }
        if (i11 != 0) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(androidx.recyclerview.widget.a0 a0Var) {
        this.f5500w0 = a0Var;
        v0.e0.m(this, a0Var);
    }

    public void setAdapter(f fVar) {
        setLayoutFrozen(false);
        f fVar2 = this.f5494t;
        w wVar = this.f5466a;
        if (fVar2 != null) {
            fVar2.f5550a.unregisterObserver(wVar);
            this.f5494t.v(this);
        }
        k kVar = this.U;
        if (kVar != null) {
            kVar.e();
        }
        n nVar = this.u;
        u uVar = this.f5468b;
        if (nVar != null) {
            nVar.u0(uVar);
            this.u.v0(uVar);
        }
        uVar.f5592a.clear();
        uVar.e();
        androidx.recyclerview.widget.a aVar = this.f5472d;
        aVar.l(aVar.f5650b);
        aVar.l(aVar.f5651c);
        aVar.f5654f = 0;
        f fVar3 = this.f5494t;
        this.f5494t = fVar;
        if (fVar != null) {
            fVar.A(wVar);
            fVar.r(this);
        }
        n nVar2 = this.u;
        if (nVar2 != null) {
            nVar2.Z();
        }
        f fVar4 = this.f5494t;
        uVar.f5592a.clear();
        uVar.e();
        t c10 = uVar.c();
        if (fVar3 != null) {
            c10.f5587b--;
        }
        if (c10.f5587b == 0) {
            int i10 = 0;
            while (true) {
                SparseArray<t.a> sparseArray = c10.f5586a;
                if (i10 >= sparseArray.size()) {
                    break;
                }
                sparseArray.valueAt(i10).f5588a.clear();
                i10++;
            }
        }
        if (fVar4 != null) {
            c10.f5587b++;
        }
        this.f5487p0.f5513f = true;
        Y(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(i iVar) {
        if (iVar == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f5478i) {
            this.T = null;
            this.R = null;
            this.S = null;
            this.Q = null;
        }
        this.f5478i = z10;
        super.setClipToPadding(z10);
        if (this.C) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(@NonNull j jVar) {
        jVar.getClass();
        this.P = jVar;
        this.T = null;
        this.R = null;
        this.S = null;
        this.Q = null;
    }

    public void setHasFixedSize(boolean z10) {
        this.B = z10;
    }

    public void setItemAnimator(k kVar) {
        k kVar2 = this.U;
        if (kVar2 != null) {
            kVar2.e();
            this.U.f5553a = null;
        }
        this.U = kVar;
        if (kVar != null) {
            kVar.f5553a = this.f5496u0;
        }
    }

    public void setItemViewCacheSize(int i10) {
        u uVar = this.f5468b;
        uVar.f5596e = i10;
        uVar.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(n nVar) {
        c.b bVar;
        RecyclerView recyclerView;
        z zVar;
        if (nVar == this.u) {
            return;
        }
        int i10 = 0;
        setScrollState(0);
        c0 c0Var = this.f5483m0;
        RecyclerView.this.removeCallbacks(c0Var);
        c0Var.f5524c.abortAnimation();
        n nVar2 = this.u;
        if (nVar2 != null && (zVar = nVar2.f5566e) != null) {
            zVar.d();
        }
        n nVar3 = this.u;
        u uVar = this.f5468b;
        if (nVar3 != null) {
            k kVar = this.U;
            if (kVar != null) {
                kVar.e();
            }
            this.u.u0(uVar);
            this.u.v0(uVar);
            uVar.f5592a.clear();
            uVar.e();
            if (this.A) {
                n nVar4 = this.u;
                nVar4.f5568i = false;
                nVar4.b0(this);
            }
            this.u.H0(null);
            this.u = null;
        } else {
            uVar.f5592a.clear();
            uVar.e();
        }
        androidx.recyclerview.widget.c cVar = this.f5474e;
        cVar.f5669b.g();
        ArrayList arrayList = cVar.f5670c;
        int size = arrayList.size();
        while (true) {
            size--;
            bVar = cVar.f5668a;
            if (size < 0) {
                break;
            }
            View view = (View) arrayList.get(size);
            androidx.recyclerview.widget.y yVar = (androidx.recyclerview.widget.y) bVar;
            yVar.getClass();
            d0 M = M(view);
            if (M != null) {
                int i11 = M.f5545p;
                RecyclerView recyclerView2 = yVar.f5835a;
                if (recyclerView2.P()) {
                    M.f5546q = i11;
                    recyclerView2.C0.add(M);
                } else {
                    WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                    e0.d.s(M.f5531a, i11);
                }
                M.f5545p = 0;
            }
            arrayList.remove(size);
        }
        androidx.recyclerview.widget.y yVar2 = (androidx.recyclerview.widget.y) bVar;
        int a10 = yVar2.a();
        while (true) {
            recyclerView = yVar2.f5835a;
            if (i10 >= a10) {
                break;
            }
            View childAt = recyclerView.getChildAt(i10);
            recyclerView.p(childAt);
            childAt.clearAnimation();
            i10++;
        }
        recyclerView.removeAllViews();
        this.u = nVar;
        if (nVar != null) {
            if (nVar.f5563b == null) {
                nVar.H0(this);
                if (this.A) {
                    n nVar5 = this.u;
                    nVar5.f5568i = true;
                    nVar5.a0(this);
                }
            } else {
                throw new IllegalArgumentException("LayoutManager " + nVar + " is already attached to a RecyclerView:" + nVar.f5563b.A());
            }
        }
        uVar.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition == null) {
            super.setLayoutTransition(null);
            return;
        }
        throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        v0.q scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.f32881d) {
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            e0.i.z(scrollingChildHelper.f32880c);
        }
        scrollingChildHelper.f32881d = z10;
    }

    public void setOnFlingListener(q qVar) {
        this.g0 = qVar;
    }

    @Deprecated
    public void setOnScrollListener(s sVar) {
        this.f5489q0 = sVar;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f5482l0 = z10;
    }

    public void setRecycledViewPool(t tVar) {
        u uVar = this.f5468b;
        if (uVar.f5598g != null) {
            r1.f5587b--;
        }
        uVar.f5598g = tVar;
        if (tVar != null && RecyclerView.this.getAdapter() != null) {
            uVar.f5598g.f5587b++;
        }
    }

    @Deprecated
    public void setRecyclerListener(v vVar) {
        this.f5497v = vVar;
    }

    void setScrollState(int i10) {
        z zVar;
        if (i10 == this.V) {
            return;
        }
        this.V = i10;
        if (i10 != 2) {
            c0 c0Var = this.f5483m0;
            RecyclerView.this.removeCallbacks(c0Var);
            c0Var.f5524c.abortAnimation();
            n nVar = this.u;
            if (nVar != null && (zVar = nVar.f5566e) != null) {
                zVar.d();
            }
        }
        n nVar2 = this.u;
        if (nVar2 != null) {
            nVar2.r0(i10);
        }
        s sVar = this.f5489q0;
        if (sVar != null) {
            sVar.a(i10, this);
        }
        ArrayList arrayList = this.f5491r0;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size >= 0) {
                    ((s) this.f5491r0.get(size)).a(i10, this);
                } else {
                    return;
                }
            }
        }
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 != 1) {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
            } else {
                this.f5476f0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
        }
        this.f5476f0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(b0 b0Var) {
        this.f5468b.getClass();
    }

    @Override // android.view.View
    public final boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().g(i10, 0);
    }

    @Override // android.view.View
    public final void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        z zVar;
        if (z10 != this.F) {
            j("Do not suppressLayout in layout or scroll");
            if (!z10) {
                this.F = false;
                if (this.E && this.u != null && this.f5494t != null) {
                    requestLayout();
                }
                this.E = false;
                return;
            }
            long uptimeMillis = SystemClock.uptimeMillis();
            onTouchEvent(MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0));
            this.F = true;
            this.G = true;
            setScrollState(0);
            c0 c0Var = this.f5483m0;
            RecyclerView.this.removeCallbacks(c0Var);
            c0Var.f5524c.abortAnimation();
            n nVar = this.u;
            if (nVar != null && (zVar = nVar.f5566e) != null) {
                zVar.d();
            }
        }
    }

    public final boolean t(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i10, i11, i12, iArr, iArr2);
    }

    public final void u(int i10, int i11, int i12, int i13, int[] iArr, int i14, @NonNull int[] iArr2) {
        getScrollingChildHelper().e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    public final void v(int i10, int i11) {
        this.O++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        s sVar = this.f5489q0;
        if (sVar != null) {
            sVar.b(this, i10, i11);
        }
        ArrayList arrayList = this.f5491r0;
        if (arrayList != null) {
            int size = arrayList.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                } else {
                    ((s) this.f5491r0.get(size)).b(this, i10, i11);
                }
            }
        }
        this.O--;
    }

    public final void w() {
        if (this.T != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.T = edgeEffect;
        if (this.f5478i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public final void x() {
        if (this.Q != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.Q = edgeEffect;
        if (this.f5478i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void y() {
        if (this.S != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.S = edgeEffect;
        if (this.f5478i) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public final void z() {
        if (this.R != null) {
            return;
        }
        this.P.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.R = edgeEffect;
        if (this.f5478i) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public RecyclerView(@NonNull Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        ClassLoader classLoader;
        Constructor constructor;
        Object[] objArr;
        this.f5466a = new w();
        this.f5468b = new u();
        this.f5475f = new f0();
        this.f5486p = new a();
        this.f5488q = new Rect();
        this.f5490r = new Rect();
        this.f5492s = new RectF();
        this.f5499w = new ArrayList();
        this.f5501x = new ArrayList<>();
        this.f5503y = new ArrayList<>();
        this.D = 0;
        this.L = false;
        this.M = false;
        this.N = 0;
        this.O = 0;
        this.P = new j();
        this.U = new androidx.recyclerview.widget.l();
        this.V = 0;
        this.W = -1;
        this.f5480j0 = Float.MIN_VALUE;
        this.f5481k0 = Float.MIN_VALUE;
        this.f5482l0 = true;
        this.f5483m0 = new c0();
        this.f5485o0 = new p.b();
        this.f5487p0 = new a0();
        this.f5493s0 = false;
        this.f5495t0 = false;
        l lVar = new l();
        this.f5496u0 = lVar;
        this.f5498v0 = false;
        char c10 = 2;
        this.f5502x0 = new int[2];
        this.f5506z0 = new int[2];
        this.A0 = new int[2];
        this.B0 = new int[2];
        this.C0 = new ArrayList();
        this.D0 = new b();
        this.F0 = 0;
        this.G0 = 0;
        this.H0 = new d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f5476f0 = viewConfiguration.getScaledTouchSlop();
        this.f5480j0 = g0.a(viewConfiguration);
        this.f5481k0 = g0.b(viewConfiguration);
        this.f5477h0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f5479i0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.U.f5553a = lVar;
        this.f5472d = new androidx.recyclerview.widget.a(new androidx.recyclerview.widget.z(this));
        this.f5474e = new androidx.recyclerview.widget.c(new androidx.recyclerview.widget.y(this));
        WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
        if (e0.l.b(this) == 0) {
            e0.l.l(this, 8);
        }
        if (e0.d.c(this) == 0) {
            e0.d.s(this, 1);
        }
        this.J = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new androidx.recyclerview.widget.a0(this));
        int[] iArr = fe.b.f13770d;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        v0.e0.l(this, context, iArr, attributeSet, obtainStyledAttributes, i10);
        String string = obtainStyledAttributes.getString(8);
        if (obtainStyledAttributes.getInt(2, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f5478i = obtainStyledAttributes.getBoolean(1, true);
        int i11 = 4;
        if (obtainStyledAttributes.getBoolean(3, false)) {
            StateListDrawable stateListDrawable = (StateListDrawable) obtainStyledAttributes.getDrawable(6);
            Drawable drawable = obtainStyledAttributes.getDrawable(7);
            StateListDrawable stateListDrawable2 = (StateListDrawable) obtainStyledAttributes.getDrawable(4);
            Drawable drawable2 = obtainStyledAttributes.getDrawable(5);
            if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
                Resources resources = getContext().getResources();
                new androidx.recyclerview.widget.o(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(com.uniqlo.sg.catalogue.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(com.uniqlo.sg.catalogue.R.dimen.fastscroll_margin));
                i11 = 4;
                c10 = 2;
            } else {
                throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + A());
            }
        }
        obtainStyledAttributes.recycle();
        if (string != null) {
            String trim = string.trim();
            if (!trim.isEmpty()) {
                if (trim.charAt(0) == '.') {
                    trim = context.getPackageName() + trim;
                } else if (!trim.contains(".")) {
                    trim = RecyclerView.class.getPackage().getName() + '.' + trim;
                }
                String str = trim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> asSubclass = Class.forName(str, false, classLoader).asSubclass(n.class);
                    try {
                        constructor = asSubclass.getConstructor(J0);
                        objArr = new Object[i11];
                        objArr[0] = context;
                        objArr[1] = attributeSet;
                        objArr[c10] = Integer.valueOf(i10);
                        objArr[3] = 0;
                    } catch (NoSuchMethodException e10) {
                        try {
                            constructor = asSubclass.getConstructor(new Class[0]);
                            objArr = null;
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e10);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e11);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((n) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e16);
                }
            }
        }
        int[] iArr2 = I0;
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i10, 0);
        v0.e0.l(this, context, iArr2, attributeSet, obtainStyledAttributes2, i10);
        boolean z10 = obtainStyledAttributes2.getBoolean(0, true);
        obtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z10);
    }

    /* loaded from: classes.dex */
    public static class x extends f1.a {
        public static final Parcelable.Creator<x> CREATOR = new a();

        /* renamed from: c, reason: collision with root package name */
        public Parcelable f5600c;

        /* loaded from: classes.dex */
        public class a implements Parcelable.ClassLoaderCreator<x> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final x createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new x(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new x[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new x(parcel, null);
            }
        }

        public x(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5600c = parcel.readParcelable(classLoader == null ? n.class.getClassLoader() : classLoader);
        }

        @Override // f1.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeParcelable(this.f13459a, i10);
            parcel.writeParcelable(this.f5600c, 0);
        }

        public x(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* loaded from: classes.dex */
    public static class o extends ViewGroup.MarginLayoutParams {

        /* renamed from: a, reason: collision with root package name */
        public d0 f5582a;

        /* renamed from: b, reason: collision with root package name */
        public final Rect f5583b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f5584c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5585d;

        public o(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5583b = new Rect();
            this.f5584c = true;
            this.f5585d = false;
        }

        public final int a() {
            return this.f5582a.d();
        }

        public final boolean b() {
            if ((this.f5582a.f5539j & 2) != 0) {
                return true;
            }
            return false;
        }

        public final boolean c() {
            return this.f5582a.j();
        }

        public o(int i10, int i11) {
            super(i10, i11);
            this.f5583b = new Rect();
            this.f5584c = true;
            this.f5585d = false;
        }

        public o(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5583b = new Rect();
            this.f5584c = true;
            this.f5585d = false;
        }

        public o(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5583b = new Rect();
            this.f5584c = true;
            this.f5585d = false;
        }

        public o(o oVar) {
            super((ViewGroup.LayoutParams) oVar);
            this.f5583b = new Rect();
            this.f5584c = true;
            this.f5585d = false;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        n nVar = this.u;
        if (nVar != null) {
            return nVar.E(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + A());
    }

    /* loaded from: classes.dex */
    public static abstract class h {
        public void c(Object obj, int i10, int i11) {
            b();
        }

        public void a() {
        }

        public void b() {
        }

        public void g() {
        }

        public void d(int i10, int i11) {
        }

        public void e(int i10, int i11) {
        }

        public void f(int i10, int i11) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class n {

        /* renamed from: a, reason: collision with root package name */
        public androidx.recyclerview.widget.c f5562a;

        /* renamed from: b, reason: collision with root package name */
        public RecyclerView f5563b;

        /* renamed from: c, reason: collision with root package name */
        public final e0 f5564c;

        /* renamed from: d, reason: collision with root package name */
        public final e0 f5565d;

        /* renamed from: e, reason: collision with root package name */
        public z f5566e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f5567f;

        /* renamed from: i, reason: collision with root package name */
        public boolean f5568i;

        /* renamed from: p, reason: collision with root package name */
        public final boolean f5569p;

        /* renamed from: q, reason: collision with root package name */
        public final boolean f5570q;

        /* renamed from: r, reason: collision with root package name */
        public int f5571r;

        /* renamed from: s, reason: collision with root package name */
        public boolean f5572s;

        /* renamed from: t, reason: collision with root package name */
        public int f5573t;
        public int u;

        /* renamed from: v, reason: collision with root package name */
        public int f5574v;

        /* renamed from: w, reason: collision with root package name */
        public int f5575w;

        /* loaded from: classes.dex */
        public class a implements e0.b {
            public a() {
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int a(View view) {
                o oVar = (o) view.getLayoutParams();
                n.this.getClass();
                return (view.getLeft() - n.N(view)) - ((ViewGroup.MarginLayoutParams) oVar).leftMargin;
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int b() {
                return n.this.getPaddingLeft();
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int c() {
                n nVar = n.this;
                return nVar.f5574v - nVar.getPaddingRight();
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final View d(int i10) {
                return n.this.G(i10);
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int e(View view) {
                o oVar = (o) view.getLayoutParams();
                n.this.getClass();
                return n.Q(view) + view.getRight() + ((ViewGroup.MarginLayoutParams) oVar).rightMargin;
            }
        }

        /* loaded from: classes.dex */
        public class b implements e0.b {
            public b() {
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int a(View view) {
                o oVar = (o) view.getLayoutParams();
                n.this.getClass();
                return (view.getTop() - n.S(view)) - ((ViewGroup.MarginLayoutParams) oVar).topMargin;
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int b() {
                return n.this.getPaddingTop();
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int c() {
                n nVar = n.this;
                return nVar.f5575w - nVar.getPaddingBottom();
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final View d(int i10) {
                return n.this.G(i10);
            }

            @Override // androidx.recyclerview.widget.e0.b
            public final int e(View view) {
                o oVar = (o) view.getLayoutParams();
                n.this.getClass();
                return n.F(view) + view.getBottom() + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin;
            }
        }

        /* loaded from: classes.dex */
        public interface c {
        }

        /* loaded from: classes.dex */
        public static class d {

            /* renamed from: a, reason: collision with root package name */
            public int f5578a;

            /* renamed from: b, reason: collision with root package name */
            public int f5579b;

            /* renamed from: c, reason: collision with root package name */
            public boolean f5580c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f5581d;
        }

        public n() {
            a aVar = new a();
            b bVar = new b();
            this.f5564c = new e0(aVar);
            this.f5565d = new e0(bVar);
            this.f5567f = false;
            this.f5568i = false;
            this.f5569p = true;
            this.f5570q = true;
        }

        public static int F(@NonNull View view) {
            return ((o) view.getLayoutParams()).f5583b.bottom;
        }

        /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
        
            if (r6 == 1073741824) goto L14;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int I(boolean z10, int i10, int i11, int i12, int i13) {
            int max = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 < 0) {
                    if (i13 == -1) {
                        if (i11 != Integer.MIN_VALUE) {
                            if (i11 != 0) {
                            }
                        }
                        i13 = max;
                    }
                    i11 = 0;
                    i13 = 0;
                }
                i11 = 1073741824;
            } else {
                if (i13 < 0) {
                    if (i13 != -1) {
                        if (i13 == -2) {
                            if (i11 != Integer.MIN_VALUE && i11 != 1073741824) {
                                i13 = max;
                                i11 = 0;
                            } else {
                                i13 = max;
                                i11 = Integer.MIN_VALUE;
                            }
                        }
                        i11 = 0;
                        i13 = 0;
                    }
                    i13 = max;
                }
                i11 = 1073741824;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        public static int N(@NonNull View view) {
            return ((o) view.getLayoutParams()).f5583b.left;
        }

        public static int O(@NonNull View view) {
            return ((o) view.getLayoutParams()).a();
        }

        public static d P(@NonNull Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fe.b.f13770d, i10, i11);
            dVar.f5578a = obtainStyledAttributes.getInt(0, 1);
            dVar.f5579b = obtainStyledAttributes.getInt(10, 1);
            dVar.f5580c = obtainStyledAttributes.getBoolean(9, false);
            dVar.f5581d = obtainStyledAttributes.getBoolean(11, false);
            obtainStyledAttributes.recycle();
            return dVar;
        }

        public static int Q(@NonNull View view) {
            return ((o) view.getLayoutParams()).f5583b.right;
        }

        public static int S(@NonNull View view) {
            return ((o) view.getLayoutParams()).f5583b.top;
        }

        public static boolean V(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    return true;
                }
                if (mode != 1073741824 || size != i10) {
                    return false;
                }
                return true;
            }
            if (size < i10) {
                return false;
            }
            return true;
        }

        public static void W(@NonNull View view, int i10, int i11, int i12, int i13) {
            o oVar = (o) view.getLayoutParams();
            Rect rect = oVar.f5583b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) oVar).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) oVar).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) oVar).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) oVar).bottomMargin);
        }

        public static int r(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                if (mode != 1073741824) {
                    return Math.max(i11, i12);
                }
                return size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        public final void A(@NonNull u uVar) {
            int H = H();
            while (true) {
                H--;
                if (H >= 0) {
                    View G = G(H);
                    d0 M = RecyclerView.M(G);
                    if (!M.p()) {
                        if (M.h() && !M.j() && !this.f5563b.f5494t.f5551b) {
                            if (G(H) != null) {
                                this.f5562a.k(H);
                            }
                            uVar.h(M);
                        } else {
                            G(H);
                            this.f5562a.c(H);
                            uVar.i(G);
                            this.f5563b.f5475f.c(M);
                        }
                    }
                } else {
                    return;
                }
            }
        }

        public int A0(int i10, u uVar, a0 a0Var) {
            return 0;
        }

        public View B(int i10) {
            int H = H();
            for (int i11 = 0; i11 < H; i11++) {
                View G = G(i11);
                d0 M = RecyclerView.M(G);
                if (M != null && M.d() == i10 && !M.p() && (this.f5563b.f5487p0.f5514g || !M.j())) {
                    return G;
                }
            }
            return null;
        }

        public abstract o C();

        public int C0(int i10, u uVar, a0 a0Var) {
            return 0;
        }

        public o D(Context context, AttributeSet attributeSet) {
            return new o(context, attributeSet);
        }

        public final void D0(RecyclerView recyclerView) {
            E0(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        public o E(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof o) {
                return new o((o) layoutParams);
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                return new o((ViewGroup.MarginLayoutParams) layoutParams);
            }
            return new o(layoutParams);
        }

        public final void E0(int i10, int i11) {
            this.f5574v = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f5573t = mode;
            if (mode == 0) {
                int[] iArr = RecyclerView.I0;
            }
            this.f5575w = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.u = mode2;
            if (mode2 == 0) {
                int[] iArr2 = RecyclerView.I0;
            }
        }

        public void F0(Rect rect, int i10, int i11) {
            int paddingRight = getPaddingRight() + getPaddingLeft() + rect.width();
            int paddingBottom = getPaddingBottom() + getPaddingTop() + rect.height();
            RecyclerView recyclerView = this.f5563b;
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            this.f5563b.setMeasuredDimension(r(i10, paddingRight, e0.d.e(recyclerView)), r(i11, paddingBottom, e0.d.d(this.f5563b)));
        }

        public final View G(int i10) {
            androidx.recyclerview.widget.c cVar = this.f5562a;
            if (cVar != null) {
                return cVar.d(i10);
            }
            return null;
        }

        public final void G0(int i10, int i11) {
            int H = H();
            if (H == 0) {
                this.f5563b.o(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < H; i16++) {
                View G = G(i16);
                Rect rect = this.f5563b.f5488q;
                K(G, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f5563b.f5488q.set(i15, i13, i12, i14);
            F0(this.f5563b.f5488q, i10, i11);
        }

        public final int H() {
            androidx.recyclerview.widget.c cVar = this.f5562a;
            if (cVar != null) {
                return cVar.e();
            }
            return 0;
        }

        public final void H0(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f5563b = null;
                this.f5562a = null;
                this.f5574v = 0;
                this.f5575w = 0;
            } else {
                this.f5563b = recyclerView;
                this.f5562a = recyclerView.f5474e;
                this.f5574v = recyclerView.getWidth();
                this.f5575w = recyclerView.getHeight();
            }
            this.f5573t = 1073741824;
            this.u = 1073741824;
        }

        public final boolean I0(View view, int i10, int i11, o oVar) {
            if (!view.isLayoutRequested() && this.f5569p && V(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) oVar).width) && V(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) oVar).height)) {
                return false;
            }
            return true;
        }

        public int J(@NonNull u uVar, @NonNull a0 a0Var) {
            return -1;
        }

        public boolean J0() {
            return false;
        }

        public void K(@NonNull View view, @NonNull Rect rect) {
            RecyclerView.N(view, rect);
        }

        public final boolean K0(View view, int i10, int i11, o oVar) {
            if (this.f5569p && V(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) oVar).width) && V(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) oVar).height)) {
                return false;
            }
            return true;
        }

        public final int L() {
            f fVar;
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                fVar = recyclerView.getAdapter();
            } else {
                fVar = null;
            }
            if (fVar != null) {
                return fVar.m();
            }
            return 0;
        }

        public void L0(RecyclerView recyclerView, int i10) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        public final int M() {
            RecyclerView recyclerView = this.f5563b;
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            return e0.e.d(recyclerView);
        }

        public final void M0(z zVar) {
            z zVar2 = this.f5566e;
            if (zVar2 != null && zVar != zVar2 && zVar2.f5605e) {
                zVar2.d();
            }
            this.f5566e = zVar;
            RecyclerView recyclerView = this.f5563b;
            c0 c0Var = recyclerView.f5483m0;
            RecyclerView.this.removeCallbacks(c0Var);
            c0Var.f5524c.abortAnimation();
            if (zVar.h) {
                Log.w("RecyclerView", "An instance of " + zVar.getClass().getSimpleName() + " was started more than once. Each instance of" + zVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            zVar.f5602b = recyclerView;
            zVar.f5603c = this;
            int i10 = zVar.f5601a;
            if (i10 != -1) {
                recyclerView.f5487p0.f5508a = i10;
                zVar.f5605e = true;
                zVar.f5604d = true;
                zVar.f5606f = recyclerView.u.B(i10);
                zVar.f5602b.f5483m0.a();
                zVar.h = true;
                return;
            }
            throw new IllegalArgumentException("Invalid target position");
        }

        public boolean N0() {
            return false;
        }

        public int R(@NonNull u uVar, @NonNull a0 a0Var) {
            return -1;
        }

        public final void T(@NonNull View view, @NonNull Rect rect) {
            Matrix matrix;
            Rect rect2 = ((o) view.getLayoutParams()).f5583b;
            rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            if (this.f5563b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f5563b.f5492s;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        public boolean U() {
            return false;
        }

        public void X(int i10) {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                int e10 = recyclerView.f5474e.e();
                for (int i11 = 0; i11 < e10; i11++) {
                    recyclerView.f5474e.d(i11).offsetLeftAndRight(i10);
                }
            }
        }

        public void Y(int i10) {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                int e10 = recyclerView.f5474e.e();
                for (int i11 = 0; i11 < e10; i11++) {
                    recyclerView.f5474e.d(i11).offsetTopAndBottom(i10);
                }
            }
        }

        public View c0(@NonNull View view, int i10, @NonNull u uVar, @NonNull a0 a0Var) {
            return null;
        }

        public void d0(@NonNull AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f5563b;
            u uVar = recyclerView.f5468b;
            a0 a0Var = recyclerView.f5487p0;
            if (recyclerView != null && accessibilityEvent != null) {
                boolean z10 = true;
                if (!recyclerView.canScrollVertically(1) && !this.f5563b.canScrollVertically(-1) && !this.f5563b.canScrollHorizontally(-1) && !this.f5563b.canScrollHorizontally(1)) {
                    z10 = false;
                }
                accessibilityEvent.setScrollable(z10);
                f fVar = this.f5563b.f5494t;
                if (fVar != null) {
                    accessibilityEvent.setItemCount(fVar.m());
                }
            }
        }

        public void e0(@NonNull u uVar, @NonNull a0 a0Var, @NonNull w0.f fVar) {
            if (this.f5563b.canScrollVertically(-1) || this.f5563b.canScrollHorizontally(-1)) {
                fVar.a(8192);
                fVar.k(true);
            }
            if (this.f5563b.canScrollVertically(1) || this.f5563b.canScrollHorizontally(1)) {
                fVar.a(4096);
                fVar.k(true);
            }
            fVar.f33709a.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) f.b.a(R(uVar, a0Var), J(uVar, a0Var), 0).f33723a);
        }

        public final void g0(w0.f fVar, View view) {
            d0 M = RecyclerView.M(view);
            if (M != null && !M.j() && !this.f5562a.j(M.f5531a)) {
                RecyclerView recyclerView = this.f5563b;
                f0(recyclerView.f5468b, recyclerView.f5487p0, view, fVar);
            }
        }

        public final int getPaddingBottom() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        public final int getPaddingEnd() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                return e0.e.e(recyclerView);
            }
            return 0;
        }

        public final int getPaddingLeft() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        public final int getPaddingRight() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        public final int getPaddingStart() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
                return e0.e.f(recyclerView);
            }
            return 0;
        }

        public final int getPaddingTop() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00e5  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void l(int i10, View view, boolean z10) {
            int i11;
            d0 M = RecyclerView.M(view);
            if (!z10 && !M.j()) {
                this.f5563b.f5475f.c(M);
            } else {
                w.h<d0, f0.a> hVar = this.f5563b.f5475f.f5691a;
                f0.a orDefault = hVar.getOrDefault(M, null);
                if (orDefault == null) {
                    orDefault = f0.a.a();
                    hVar.put(M, orDefault);
                }
                orDefault.f5694a |= 1;
            }
            o oVar = (o) view.getLayoutParams();
            if (!M.q() && !M.k()) {
                if (view.getParent() == this.f5563b) {
                    androidx.recyclerview.widget.c cVar = this.f5562a;
                    int indexOfChild = ((androidx.recyclerview.widget.y) cVar.f5668a).f5835a.indexOfChild(view);
                    if (indexOfChild != -1) {
                        c.a aVar = cVar.f5669b;
                        if (!aVar.d(indexOfChild)) {
                            i11 = indexOfChild - aVar.b(indexOfChild);
                            if (i10 == -1) {
                                i10 = this.f5562a.e();
                            }
                            if (i11 == -1) {
                                if (i11 != i10) {
                                    n nVar = this.f5563b.u;
                                    View G = nVar.G(i11);
                                    if (G != null) {
                                        nVar.G(i11);
                                        nVar.f5562a.c(i11);
                                        o oVar2 = (o) G.getLayoutParams();
                                        d0 M2 = RecyclerView.M(G);
                                        if (M2.j()) {
                                            w.h<d0, f0.a> hVar2 = nVar.f5563b.f5475f.f5691a;
                                            f0.a orDefault2 = hVar2.getOrDefault(M2, null);
                                            if (orDefault2 == null) {
                                                orDefault2 = f0.a.a();
                                                hVar2.put(M2, orDefault2);
                                            }
                                            orDefault2.f5694a = 1 | orDefault2.f5694a;
                                        } else {
                                            nVar.f5563b.f5475f.c(M2);
                                        }
                                        nVar.f5562a.b(G, i10, oVar2, M2.j());
                                    } else {
                                        throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i11 + nVar.f5563b.toString());
                                    }
                                }
                            } else {
                                throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f5563b.indexOfChild(view) + this.f5563b.A());
                            }
                        }
                    }
                    i11 = -1;
                    if (i10 == -1) {
                    }
                    if (i11 == -1) {
                    }
                } else {
                    this.f5562a.a(i10, view, false);
                    oVar.f5584c = true;
                    z zVar = this.f5566e;
                    if (zVar != null && zVar.f5605e) {
                        zVar.f5602b.getClass();
                        if (RecyclerView.K(view) == zVar.f5601a) {
                            zVar.f5606f = view;
                        }
                    }
                }
            } else {
                if (M.k()) {
                    M.f5543n.k(M);
                } else {
                    M.f5539j &= -33;
                }
                this.f5562a.b(view, i10, view.getLayoutParams(), false);
            }
            if (oVar.f5585d) {
                M.f5531a.invalidate();
                oVar.f5585d = false;
            }
        }

        public void m(String str) {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                recyclerView.j(str);
            }
        }

        public void m0(@NonNull RecyclerView recyclerView, int i10, int i11) {
            l0(i10);
        }

        public final void n(@NonNull View view, @NonNull Rect rect) {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.O(view));
            }
        }

        public void n0(u uVar, a0 a0Var) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        public boolean o() {
            return false;
        }

        public boolean p() {
            return false;
        }

        public boolean q(o oVar) {
            if (oVar != null) {
                return true;
            }
            return false;
        }

        public Parcelable q0() {
            return null;
        }

        public boolean s0(@NonNull u uVar, @NonNull a0 a0Var, int i10, Bundle bundle) {
            int i11;
            int paddingLeft;
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView == null) {
                return false;
            }
            if (i10 != 4096) {
                if (i10 != 8192) {
                    i11 = 0;
                    paddingLeft = 0;
                } else {
                    if (recyclerView.canScrollVertically(-1)) {
                        i11 = -((this.f5575w - getPaddingTop()) - getPaddingBottom());
                    } else {
                        i11 = 0;
                    }
                    if (this.f5563b.canScrollHorizontally(-1)) {
                        paddingLeft = -((this.f5574v - getPaddingLeft()) - getPaddingRight());
                    }
                    paddingLeft = 0;
                }
            } else {
                if (recyclerView.canScrollVertically(1)) {
                    i11 = (this.f5575w - getPaddingTop()) - getPaddingBottom();
                } else {
                    i11 = 0;
                }
                if (this.f5563b.canScrollHorizontally(1)) {
                    paddingLeft = (this.f5574v - getPaddingLeft()) - getPaddingRight();
                }
                paddingLeft = 0;
            }
            if (i11 == 0 && paddingLeft == 0) {
                return false;
            }
            this.f5563b.f0(paddingLeft, i11, true);
            return true;
        }

        public final void t0() {
            int H = H();
            while (true) {
                H--;
                if (H >= 0) {
                    this.f5562a.k(H);
                } else {
                    return;
                }
            }
        }

        public int u(@NonNull a0 a0Var) {
            return 0;
        }

        public final void u0(@NonNull u uVar) {
            int H = H();
            while (true) {
                H--;
                if (H >= 0) {
                    if (!RecyclerView.M(G(H)).p()) {
                        x0(H, uVar);
                    }
                } else {
                    return;
                }
            }
        }

        public int v(@NonNull a0 a0Var) {
            return 0;
        }

        public final void v0(u uVar) {
            ArrayList<d0> arrayList;
            int size = uVar.f5592a.size();
            int i10 = size - 1;
            while (true) {
                arrayList = uVar.f5592a;
                if (i10 < 0) {
                    break;
                }
                View view = arrayList.get(i10).f5531a;
                d0 M = RecyclerView.M(view);
                if (!M.p()) {
                    M.o(false);
                    if (M.l()) {
                        this.f5563b.removeDetachedView(view, false);
                    }
                    k kVar = this.f5563b.U;
                    if (kVar != null) {
                        kVar.d(M);
                    }
                    M.o(true);
                    d0 M2 = RecyclerView.M(view);
                    M2.f5543n = null;
                    M2.f5544o = false;
                    M2.f5539j &= -33;
                    uVar.h(M2);
                }
                i10--;
            }
            arrayList.clear();
            ArrayList<d0> arrayList2 = uVar.f5593b;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            if (size > 0) {
                this.f5563b.invalidate();
            }
        }

        public int w(@NonNull a0 a0Var) {
            return 0;
        }

        public final void w0(@NonNull View view, @NonNull u uVar) {
            androidx.recyclerview.widget.c cVar = this.f5562a;
            androidx.recyclerview.widget.y yVar = (androidx.recyclerview.widget.y) cVar.f5668a;
            int indexOfChild = yVar.f5835a.indexOfChild(view);
            if (indexOfChild >= 0) {
                if (cVar.f5669b.f(indexOfChild)) {
                    cVar.l(view);
                }
                yVar.b(indexOfChild);
            }
            uVar.g(view);
        }

        public int x(@NonNull a0 a0Var) {
            return 0;
        }

        public final void x0(int i10, @NonNull u uVar) {
            View G = G(i10);
            if (G(i10) != null) {
                this.f5562a.k(i10);
            }
            uVar.g(G);
        }

        public int y(@NonNull a0 a0Var) {
            return 0;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x00a9, code lost:
        
            if (r10 == false) goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean y0(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
            boolean z12;
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            int paddingRight = this.f5574v - getPaddingRight();
            int paddingBottom = this.f5575w - getPaddingBottom();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int width = rect.width() + left;
            int height = rect.height() + top;
            int i10 = left - paddingLeft;
            int min = Math.min(0, i10);
            int i11 = top - paddingTop;
            int min2 = Math.min(0, i11);
            int i12 = width - paddingRight;
            int max = Math.max(0, i12);
            int max2 = Math.max(0, height - paddingBottom);
            if (M() == 1) {
                if (max == 0) {
                    max = Math.max(min, i12);
                }
            } else {
                if (min == 0) {
                    min = Math.min(i10, max);
                }
                max = min;
            }
            if (min2 == 0) {
                min2 = Math.min(i11, max2);
            }
            if (z11) {
                View focusedChild = recyclerView.getFocusedChild();
                if (focusedChild != null) {
                    int paddingLeft2 = getPaddingLeft();
                    int paddingTop2 = getPaddingTop();
                    int paddingRight2 = this.f5574v - getPaddingRight();
                    int paddingBottom2 = this.f5575w - getPaddingBottom();
                    Rect rect2 = this.f5563b.f5488q;
                    K(focusedChild, rect2);
                    if (rect2.left - max < paddingRight2 && rect2.right - max > paddingLeft2 && rect2.top - min2 < paddingBottom2 && rect2.bottom - min2 > paddingTop2) {
                        z12 = true;
                    }
                }
                z12 = false;
            }
            if (max != 0 || min2 != 0) {
                if (z10) {
                    recyclerView.scrollBy(max, min2);
                } else {
                    recyclerView.f0(max, min2, false);
                }
                return true;
            }
            return false;
        }

        public int z(@NonNull a0 a0Var) {
            return 0;
        }

        public final void z0() {
            RecyclerView recyclerView = this.f5563b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        public void Z() {
        }

        public void i0() {
        }

        public void B0(int i10) {
        }

        public void a0(RecyclerView recyclerView) {
        }

        public void b0(RecyclerView recyclerView) {
        }

        public void l0(int i10) {
        }

        public void o0(a0 a0Var) {
        }

        public void p0(Parcelable parcelable) {
        }

        public void r0(int i10) {
        }

        public void h0(int i10, int i11) {
        }

        public void j0(int i10, int i11) {
        }

        public void k0(int i10, int i11) {
        }

        public void t(int i10, c cVar) {
        }

        public void f0(@NonNull u uVar, @NonNull a0 a0Var, @NonNull View view, @NonNull w0.f fVar) {
        }

        public void s(int i10, int i11, a0 a0Var, c cVar) {
        }
    }

    /* loaded from: classes.dex */
    public static class y implements r {
        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.r
        public final void a(@NonNull RecyclerView recyclerView, @NonNull MotionEvent motionEvent) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class f<VH extends d0> {

        /* renamed from: a, reason: collision with root package name */
        public final g f5550a = new g();

        /* renamed from: b, reason: collision with root package name */
        public boolean f5551b = false;

        /* renamed from: c, reason: collision with root package name */
        public a f5552c = a.ALLOW;

        /* loaded from: classes.dex */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        public final void A(@NonNull h hVar) {
            this.f5550a.registerObserver(hVar);
        }

        public final void B() {
            if (!this.f5550a.a()) {
                this.f5551b = true;
                return;
            }
            throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        }

        public abstract int m();

        public long n(int i10) {
            return -1L;
        }

        public int o(int i10) {
            return 0;
        }

        public final void p() {
            this.f5550a.b();
        }

        public final void q(int i10) {
            this.f5550a.d(null, i10, 1);
        }

        public abstract void s(@NonNull VH vh2, int i10);

        public void t(@NonNull VH vh2, int i10, @NonNull List<Object> list) {
            s(vh2, i10);
        }

        @NonNull
        public abstract d0 u(@NonNull RecyclerView recyclerView, int i10);

        public boolean w(@NonNull VH vh2) {
            return false;
        }

        public void r(@NonNull RecyclerView recyclerView) {
        }

        public void v(@NonNull RecyclerView recyclerView) {
        }

        public void x(@NonNull VH vh2) {
        }

        public void y(@NonNull VH vh2) {
        }

        public void z(@NonNull VH vh2) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class m {
        public void d(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView, @NonNull a0 a0Var) {
            ((o) view.getLayoutParams()).a();
            rect.set(0, 0, 0, 0);
        }

        public void e(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView) {
        }

        public void f(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull a0 a0Var) {
        }
    }

    /* loaded from: classes.dex */
    public static abstract class s {
        public void a(int i10, @NonNull RecyclerView recyclerView) {
        }

        public void b(@NonNull RecyclerView recyclerView, int i10, int i11) {
        }
    }
}
