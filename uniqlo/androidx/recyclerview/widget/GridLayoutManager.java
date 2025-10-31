package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import java.util.Arrays;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;
import w0.f;

/* loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {
    public boolean M;
    public int N;
    public int[] O;
    public View[] P;
    public final SparseIntArray Q;
    public final SparseIntArray R;
    public c S;
    public final Rect T;

    /* loaded from: classes.dex */
    public static final class a extends c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int b(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.c
        public final int c(int i10) {
            return 1;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class c {

        /* renamed from: a, reason: collision with root package name */
        public final SparseIntArray f5438a = new SparseIntArray();

        /* renamed from: b, reason: collision with root package name */
        public final SparseIntArray f5439b = new SparseIntArray();

        public final int a(int i10, int i11) {
            int c10 = c(i10);
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < i10; i14++) {
                int c11 = c(i14);
                i12 += c11;
                if (i12 == i11) {
                    i13++;
                    i12 = 0;
                } else if (i12 > i11) {
                    i13++;
                    i12 = c11;
                }
            }
            if (i12 + c10 > i11) {
                return i13 + 1;
            }
            return i13;
        }

        public int b(int i10, int i11) {
            int c10 = c(i10);
            if (c10 == i11) {
                return 0;
            }
            int i12 = 0;
            for (int i13 = 0; i13 < i10; i13++) {
                int c11 = c(i13);
                i12 += c11;
                if (i12 == i11) {
                    i12 = 0;
                } else if (i12 > i11) {
                    i12 = c11;
                }
            }
            if (c10 + i12 > i11) {
                return 0;
            }
            return i12;
        }

        public abstract int c(int i10);

        public final void d() {
            this.f5438a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.M = false;
        this.N = -1;
        this.Q = new SparseIntArray();
        this.R = new SparseIntArray();
        this.S = new a();
        this.T = new Rect();
        B1(RecyclerView.n.P(context, attributeSet, i10, i11).f5579b);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int A0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        C1();
        View[] viewArr = this.P;
        if (viewArr == null || viewArr.length != this.N) {
            this.P = new View[this.N];
        }
        return super.A0(i10, uVar, a0Var);
    }

    public final void A1(int i10, View view, boolean z10) {
        int i11;
        int i12;
        boolean I0;
        b bVar = (b) view.getLayoutParams();
        Rect rect = bVar.f5583b;
        int i13 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar).topMargin + ((ViewGroup.MarginLayoutParams) bVar).bottomMargin;
        int i14 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar).leftMargin + ((ViewGroup.MarginLayoutParams) bVar).rightMargin;
        int w12 = w1(bVar.f5436e, bVar.f5437f);
        if (this.f5440x == 1) {
            i12 = RecyclerView.n.I(false, w12, i10, i14, ((ViewGroup.MarginLayoutParams) bVar).width);
            i11 = RecyclerView.n.I(true, this.f5442z.l(), this.u, i13, ((ViewGroup.MarginLayoutParams) bVar).height);
        } else {
            int I = RecyclerView.n.I(false, w12, i10, i13, ((ViewGroup.MarginLayoutParams) bVar).height);
            int I2 = RecyclerView.n.I(true, this.f5442z.l(), this.f5573t, i14, ((ViewGroup.MarginLayoutParams) bVar).width);
            i11 = I;
            i12 = I2;
        }
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        if (z10) {
            I0 = K0(view, i12, i11, oVar);
        } else {
            I0 = I0(view, i12, i11, oVar);
        }
        if (I0) {
            view.measure(i12, i11);
        }
    }

    public final void B1(int i10) {
        if (i10 == this.N) {
            return;
        }
        this.M = true;
        if (i10 >= 1) {
            this.N = i10;
            this.S.d();
            z0();
            return;
        }
        throw new IllegalArgumentException(ag.x.f("Span count should be at least 1. Provided ", i10));
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o C() {
        if (this.f5440x == 0) {
            return new b(-2, -1);
        }
        return new b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int C0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        C1();
        View[] viewArr = this.P;
        if (viewArr == null || viewArr.length != this.N) {
            this.P = new View[this.N];
        }
        return super.C0(i10, uVar, a0Var);
    }

    public final void C1() {
        int paddingBottom;
        int paddingTop;
        if (this.f5440x == 1) {
            paddingBottom = this.f5574v - getPaddingRight();
            paddingTop = getPaddingLeft();
        } else {
            paddingBottom = this.f5575w - getPaddingBottom();
            paddingTop = getPaddingTop();
        }
        v1(paddingBottom - paddingTop);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o D(Context context, AttributeSet attributeSet) {
        return new b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new b((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new b(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void F0(Rect rect, int i10, int i11) {
        int r10;
        int r11;
        if (this.O == null) {
            super.F0(rect, i10, i11);
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.f5440x == 1) {
            int height = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.f5563b;
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            r11 = RecyclerView.n.r(i11, height, e0.d.d(recyclerView));
            int[] iArr = this.O;
            r10 = RecyclerView.n.r(i10, iArr[iArr.length - 1] + paddingRight, e0.d.e(this.f5563b));
        } else {
            int width = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.f5563b;
            WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
            r10 = RecyclerView.n.r(i10, width, e0.d.e(recyclerView2));
            int[] iArr2 = this.O;
            r11 = RecyclerView.n.r(i11, iArr2[iArr2.length - 1] + paddingBottom, e0.d.d(this.f5563b));
        }
        this.f5563b.setMeasuredDimension(r10, r11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int J(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (this.f5440x == 1) {
            return this.N;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return x1(a0Var.b() - 1, uVar, a0Var) + 1;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final boolean N0() {
        if (this.H == null && !this.M) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void P0(RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, RecyclerView.n.c cVar2) {
        boolean z10;
        int i10 = this.N;
        for (int i11 = 0; i11 < this.N; i11++) {
            int i12 = cVar.f5455d;
            if (i12 >= 0 && i12 < a0Var.b()) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && i10 > 0) {
                int i13 = cVar.f5455d;
                ((p.b) cVar2).a(i13, Math.max(0, cVar.f5458g));
                i10 -= this.S.c(i13);
                cVar.f5455d += cVar.f5456e;
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int R(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (this.f5440x == 0) {
            return this.N;
        }
        if (a0Var.b() < 1) {
            return 0;
        }
        return x1(a0Var.b() - 1, uVar, a0Var) + 1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e1, code lost:
    
        if (r13 == r5) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0111, code lost:
    
        if (r13 == r5) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x001e, code lost:
    
        if (r22.f5562a.j(r3) != false) goto L5;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x011d  */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View c0(View view, int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        View C;
        boolean z10;
        boolean z11;
        int H;
        int i11;
        int i12;
        boolean z12;
        View view2;
        View view3;
        int i13;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        RecyclerView.u uVar2 = uVar;
        RecyclerView.a0 a0Var2 = a0Var;
        RecyclerView recyclerView = this.f5563b;
        View view4 = null;
        if (recyclerView != null) {
            C = recyclerView.C(view);
            if (C != null) {
            }
        }
        C = null;
        if (C == null) {
            return null;
        }
        b bVar = (b) C.getLayoutParams();
        int i14 = bVar.f5436e;
        int i15 = bVar.f5437f + i14;
        if (super.c0(view, i10, uVar, a0Var) == null) {
            return null;
        }
        if (T0(i10) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 != this.C) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            i12 = H() - 1;
            H = -1;
            i11 = -1;
        } else {
            H = H();
            i11 = 1;
            i12 = 0;
        }
        if (this.f5440x == 1 && i1()) {
            z12 = true;
        } else {
            z12 = false;
        }
        int x12 = x1(i12, uVar2, a0Var2);
        int i16 = -1;
        int i17 = -1;
        int i18 = i11;
        int i19 = 0;
        int i20 = 0;
        int i21 = i12;
        View view5 = null;
        while (i21 != H) {
            int i22 = H;
            int x13 = x1(i21, uVar2, a0Var2);
            View G = G(i21);
            if (G == C) {
                break;
            }
            if (G.hasFocusable() && x13 != x12) {
                if (view4 != null) {
                    break;
                }
                view2 = C;
                view3 = view5;
                i13 = i19;
            } else {
                b bVar2 = (b) G.getLayoutParams();
                int i23 = bVar2.f5436e;
                view2 = C;
                int i24 = bVar2.f5437f + i23;
                if (G.hasFocusable() && i23 == i14 && i24 == i15) {
                    return G;
                }
                if ((G.hasFocusable() && view4 == null) || (!G.hasFocusable() && view5 == null)) {
                    view3 = view5;
                } else {
                    view3 = view5;
                    int min = Math.min(i24, i15) - Math.max(i23, i14);
                    if (G.hasFocusable()) {
                        if (min <= i19) {
                            if (min == i19) {
                                if (i23 > i17) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                            }
                        }
                    } else if (view4 == null) {
                        i13 = i19;
                        if (this.f5564c.b(G) && this.f5565d.b(G)) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            if (min <= i20) {
                                if (min == i20) {
                                    if (i23 > i16) {
                                        z15 = true;
                                    } else {
                                        z15 = false;
                                    }
                                }
                            }
                            z14 = true;
                            if (z14) {
                                if (G.hasFocusable()) {
                                    int i25 = bVar2.f5436e;
                                    i19 = Math.min(i24, i15) - Math.max(i23, i14);
                                    i17 = i25;
                                    view5 = view3;
                                    view4 = G;
                                } else {
                                    int i26 = bVar2.f5436e;
                                    i20 = Math.min(i24, i15) - Math.max(i23, i14);
                                    i16 = i26;
                                    i19 = i13;
                                    view5 = G;
                                }
                                i21 += i18;
                                uVar2 = uVar;
                                a0Var2 = a0Var;
                                H = i22;
                                C = view2;
                            }
                        }
                        z14 = false;
                        if (z14) {
                        }
                    }
                    i13 = i19;
                    z14 = false;
                    if (z14) {
                    }
                }
                i13 = i19;
                z14 = true;
                if (z14) {
                }
            }
            i19 = i13;
            view5 = view3;
            i21 += i18;
            uVar2 = uVar;
            a0Var2 = a0Var;
            H = i22;
            C = view2;
        }
        View view6 = view5;
        if (view4 == null) {
            return view6;
        }
        return view4;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final View d1(RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10, boolean z11) {
        int i10;
        int i11;
        int H = H();
        int i12 = 1;
        if (z11) {
            i11 = H() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = H;
            i11 = 0;
        }
        int b9 = a0Var.b();
        U0();
        int k10 = this.f5442z.k();
        int g4 = this.f5442z.g();
        View view = null;
        View view2 = null;
        while (i11 != i10) {
            View G = G(i11);
            int O = RecyclerView.n.O(G);
            if (O >= 0 && O < b9 && y1(O, uVar, a0Var) == 0) {
                if (((RecyclerView.o) G.getLayoutParams()).c()) {
                    if (view2 == null) {
                        view2 = G;
                    }
                } else {
                    if (this.f5442z.e(G) < g4 && this.f5442z.b(G) >= k10) {
                        return G;
                    }
                    if (view == null) {
                        view = G;
                    }
                }
            }
            i11 += i12;
        }
        if (view == null) {
            return view2;
        }
        return view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void f0(RecyclerView.u uVar, RecyclerView.a0 a0Var, View view, w0.f fVar) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof b)) {
            g0(fVar, view);
            return;
        }
        b bVar = (b) layoutParams;
        int x12 = x1(bVar.a(), uVar, a0Var);
        if (this.f5440x == 0) {
            fVar.j(f.c.a(bVar.f5436e, bVar.f5437f, x12, 1, false));
        } else {
            fVar.j(f.c.a(x12, 1, bVar.f5436e, bVar.f5437f, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(int i10, int i11) {
        this.S.d();
        this.S.f5439b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void i0() {
        this.S.d();
        this.S.f5439b.clear();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void j0(int i10, int i11) {
        this.S.d();
        this.S.f5439b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void j1(RecyclerView.u uVar, RecyclerView.a0 a0Var, LinearLayoutManager.c cVar, LinearLayoutManager.b bVar) {
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int I;
        int i20;
        boolean z12;
        boolean z13;
        View b9;
        int j10 = this.f5442z.j();
        int i21 = 1;
        if (j10 != 1073741824) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (H() > 0) {
            i10 = this.O[this.N];
        } else {
            i10 = 0;
        }
        if (z10) {
            C1();
        }
        if (cVar.f5456e == 1) {
            z11 = true;
        } else {
            z11 = false;
        }
        int i22 = this.N;
        if (!z11) {
            i22 = y1(cVar.f5455d, uVar, a0Var) + z1(cVar.f5455d, uVar, a0Var);
        }
        int i23 = 0;
        while (i23 < this.N) {
            int i24 = cVar.f5455d;
            if (i24 >= 0 && i24 < a0Var.b()) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (!z13 || i22 <= 0) {
                break;
            }
            int i25 = cVar.f5455d;
            int z14 = z1(i25, uVar, a0Var);
            if (z14 <= this.N) {
                i22 -= z14;
                if (i22 < 0 || (b9 = cVar.b(uVar)) == null) {
                    break;
                }
                this.P[i23] = b9;
                i23++;
            } else {
                throw new IllegalArgumentException(a0.f.k(androidx.activity.b.j("Item at position ", i25, " requires ", z14, " spans but GridLayoutManager has only "), this.N, " spans."));
            }
        }
        if (i23 == 0) {
            bVar.f5449b = true;
            return;
        }
        if (z11) {
            i11 = 0;
            i12 = i23;
        } else {
            i11 = i23 - 1;
            i21 = -1;
            i12 = -1;
        }
        int i26 = 0;
        while (i11 != i12) {
            View view = this.P[i11];
            b bVar2 = (b) view.getLayoutParams();
            int z15 = z1(RecyclerView.n.O(view), uVar, a0Var);
            bVar2.f5437f = z15;
            bVar2.f5436e = i26;
            i26 += z15;
            i11 += i21;
        }
        float f10 = 0.0f;
        int i27 = 0;
        for (int i28 = 0; i28 < i23; i28++) {
            View view2 = this.P[i28];
            if (cVar.f5461k == null) {
                if (z11) {
                    z12 = false;
                    l(-1, view2, false);
                } else {
                    z12 = false;
                    l(0, view2, false);
                }
            } else {
                z12 = false;
                if (z11) {
                    l(-1, view2, true);
                } else {
                    l(0, view2, true);
                }
            }
            n(view2, this.T);
            A1(j10, view2, z12);
            int c10 = this.f5442z.c(view2);
            if (c10 > i27) {
                i27 = c10;
            }
            float d5 = (this.f5442z.d(view2) * 1.0f) / ((b) view2.getLayoutParams()).f5437f;
            if (d5 > f10) {
                f10 = d5;
            }
        }
        if (z10) {
            v1(Math.max(Math.round(f10 * this.N), i10));
            i27 = 0;
            for (int i29 = 0; i29 < i23; i29++) {
                View view3 = this.P[i29];
                A1(1073741824, view3, true);
                int c11 = this.f5442z.c(view3);
                if (c11 > i27) {
                    i27 = c11;
                }
            }
        }
        for (int i30 = 0; i30 < i23; i30++) {
            View view4 = this.P[i30];
            if (this.f5442z.c(view4) != i27) {
                b bVar3 = (b) view4.getLayoutParams();
                Rect rect = bVar3.f5583b;
                int i31 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) bVar3).topMargin + ((ViewGroup.MarginLayoutParams) bVar3).bottomMargin;
                int i32 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) bVar3).leftMargin + ((ViewGroup.MarginLayoutParams) bVar3).rightMargin;
                int w12 = w1(bVar3.f5436e, bVar3.f5437f);
                if (this.f5440x == 1) {
                    i20 = RecyclerView.n.I(false, w12, 1073741824, i32, ((ViewGroup.MarginLayoutParams) bVar3).width);
                    I = View.MeasureSpec.makeMeasureSpec(i27 - i31, 1073741824);
                } else {
                    int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i27 - i32, 1073741824);
                    I = RecyclerView.n.I(false, w12, 1073741824, i31, ((ViewGroup.MarginLayoutParams) bVar3).height);
                    i20 = makeMeasureSpec;
                }
                if (K0(view4, i20, I, (RecyclerView.o) view4.getLayoutParams())) {
                    view4.measure(i20, I);
                }
            }
        }
        bVar.f5448a = i27;
        if (this.f5440x == 1) {
            if (cVar.f5457f == -1) {
                i19 = cVar.f5453b;
                i18 = i19 - i27;
            } else {
                i18 = cVar.f5453b;
                i19 = i27 + i18;
            }
            i16 = 0;
            i15 = i18;
            i17 = i19;
            i14 = 0;
        } else {
            if (cVar.f5457f == -1) {
                i14 = cVar.f5453b;
                i13 = i14 - i27;
            } else {
                i13 = cVar.f5453b;
                i14 = i27 + i13;
            }
            i15 = 0;
            i16 = i13;
            i17 = 0;
        }
        for (int i33 = 0; i33 < i23; i33++) {
            View view5 = this.P[i33];
            b bVar4 = (b) view5.getLayoutParams();
            if (this.f5440x == 1) {
                if (i1()) {
                    i14 = getPaddingLeft() + this.O[this.N - bVar4.f5436e];
                    i16 = i14 - this.f5442z.d(view5);
                } else {
                    i16 = this.O[bVar4.f5436e] + getPaddingLeft();
                    i14 = this.f5442z.d(view5) + i16;
                }
            } else {
                int paddingTop = getPaddingTop() + this.O[bVar4.f5436e];
                i15 = paddingTop;
                i17 = this.f5442z.d(view5) + paddingTop;
            }
            RecyclerView.n.W(view5, i16, i15, i14, i17);
            if (bVar4.c() || bVar4.b()) {
                bVar.f5450c = true;
            }
            bVar.f5451d = view5.hasFocusable() | bVar.f5451d;
        }
        Arrays.fill(this.P, (Object) null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void k0(int i10, int i11) {
        this.S.d();
        this.S.f5439b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void k1(RecyclerView.u uVar, RecyclerView.a0 a0Var, LinearLayoutManager.a aVar, int i10) {
        boolean z10;
        C1();
        if (a0Var.b() > 0 && !a0Var.f5514g) {
            if (i10 == 1) {
                z10 = true;
            } else {
                z10 = false;
            }
            int y12 = y1(aVar.f5444b, uVar, a0Var);
            if (z10) {
                while (y12 > 0) {
                    int i11 = aVar.f5444b;
                    if (i11 <= 0) {
                        break;
                    }
                    int i12 = i11 - 1;
                    aVar.f5444b = i12;
                    y12 = y1(i12, uVar, a0Var);
                }
            } else {
                int b9 = a0Var.b() - 1;
                int i13 = aVar.f5444b;
                while (i13 < b9) {
                    int i14 = i13 + 1;
                    int y13 = y1(i14, uVar, a0Var);
                    if (y13 <= y12) {
                        break;
                    }
                    i13 = i14;
                    y12 = y13;
                }
                aVar.f5444b = i13;
            }
        }
        View[] viewArr = this.P;
        if (viewArr == null || viewArr.length != this.N) {
            this.P = new View[this.N];
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m0(RecyclerView recyclerView, int i10, int i11) {
        this.S.d();
        this.S.f5439b.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void n0(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        boolean z10 = a0Var.f5514g;
        SparseIntArray sparseIntArray = this.R;
        SparseIntArray sparseIntArray2 = this.Q;
        if (z10) {
            int H = H();
            for (int i10 = 0; i10 < H; i10++) {
                b bVar = (b) G(i10).getLayoutParams();
                int a10 = bVar.a();
                sparseIntArray2.put(a10, bVar.f5437f);
                sparseIntArray.put(a10, bVar.f5436e);
            }
        }
        super.n0(uVar, a0Var);
        sparseIntArray2.clear();
        sparseIntArray.clear();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final void o0(RecyclerView.a0 a0Var) {
        super.o0(a0Var);
        this.M = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean q(RecyclerView.o oVar) {
        return oVar instanceof b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void r1(boolean z10) {
        if (!z10) {
            super.r1(false);
            return;
        }
        throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int v(RecyclerView.a0 a0Var) {
        return R0(a0Var);
    }

    public final void v1(int i10) {
        int i11;
        int[] iArr = this.O;
        int i12 = this.N;
        if (iArr == null || iArr.length != i12 + 1 || iArr[iArr.length - 1] != i10) {
            iArr = new int[i12 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i10 / i12;
        int i15 = i10 % i12;
        int i16 = 0;
        for (int i17 = 1; i17 <= i12; i17++) {
            i13 += i15;
            if (i13 > 0 && i12 - i13 < i15) {
                i11 = i14 + 1;
                i13 -= i12;
            } else {
                i11 = i14;
            }
            i16 += i11;
            iArr[i17] = i16;
        }
        this.O = iArr;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int w(RecyclerView.a0 a0Var) {
        return S0(a0Var);
    }

    public final int w1(int i10, int i11) {
        if (this.f5440x == 1 && i1()) {
            int[] iArr = this.O;
            int i12 = this.N;
            return iArr[i12 - i10] - iArr[(i12 - i10) - i11];
        }
        int[] iArr2 = this.O;
        return iArr2[i11 + i10] - iArr2[i10];
    }

    public final int x1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (!a0Var.f5514g) {
            return this.S.a(i10, this.N);
        }
        int b9 = uVar.b(i10);
        if (b9 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
            return 0;
        }
        return this.S.a(b9, this.N);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int y(RecyclerView.a0 a0Var) {
        return R0(a0Var);
    }

    public final int y1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (!a0Var.f5514g) {
            return this.S.b(i10, this.N);
        }
        int i11 = this.R.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int b9 = uVar.b(i10);
        if (b9 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
            return 0;
        }
        return this.S.b(b9, this.N);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.n
    public final int z(RecyclerView.a0 a0Var) {
        return S0(a0Var);
    }

    public final int z1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (!a0Var.f5514g) {
            return this.S.c(i10);
        }
        int i11 = this.Q.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int b9 = uVar.b(i10);
        if (b9 == -1) {
            Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
            return 1;
        }
        return this.S.c(b9);
    }

    /* loaded from: classes.dex */
    public static class b extends RecyclerView.o {

        /* renamed from: e, reason: collision with root package name */
        public int f5436e;

        /* renamed from: f, reason: collision with root package name */
        public int f5437f;

        public b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f5436e = -1;
            this.f5437f = 0;
        }

        public b(int i10, int i11) {
            super(i10, i11);
            this.f5436e = -1;
            this.f5437f = 0;
        }

        public b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f5436e = -1;
            this.f5437f = 0;
        }

        public b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f5436e = -1;
            this.f5437f = 0;
        }
    }

    public GridLayoutManager(int i10, int i11) {
        super(1);
        this.M = false;
        this.N = -1;
        this.Q = new SparseIntArray();
        this.R = new SparseIntArray();
        this.S = new a();
        this.T = new Rect();
        B1(i10);
    }

    public GridLayoutManager(int i10) {
        super(1);
        this.M = false;
        this.N = -1;
        this.Q = new SparseIntArray();
        this.R = new SparseIntArray();
        this.S = new a();
        this.T = new Rect();
        B1(i10);
    }
}
