package com.google.android.material.carousel;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.fragment.app.x;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.api.a;
import com.google.android.material.carousel.b;
import com.uniqlo.sg.catalogue.R;
import f4.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import mc.d;
import mc.e;
import mc.f;
import mc.g;
import mc.h;

/* loaded from: classes2.dex */
public class CarouselLayoutManager extends RecyclerView.n implements RecyclerView.z.b {
    public final b A;

    @NonNull
    public x B;
    public com.google.android.material.carousel.c C;
    public com.google.android.material.carousel.b D;
    public int E;
    public HashMap F;
    public f G;
    public final View.OnLayoutChangeListener H;
    public int I;
    public int J;
    public int K;

    /* renamed from: x, reason: collision with root package name */
    public int f9124x;

    /* renamed from: y, reason: collision with root package name */
    public int f9125y;

    /* renamed from: z, reason: collision with root package name */
    public int f9126z;

    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final View f9127a;

        /* renamed from: b, reason: collision with root package name */
        public final float f9128b;

        /* renamed from: c, reason: collision with root package name */
        public final float f9129c;

        /* renamed from: d, reason: collision with root package name */
        public final c f9130d;

        public a(View view, float f10, float f11, c cVar) {
            this.f9127a = view;
            this.f9128b = f10;
            this.f9129c = f11;
            this.f9130d = cVar;
        }
    }

    /* loaded from: classes2.dex */
    public static class b extends RecyclerView.m {

        /* renamed from: a, reason: collision with root package name */
        public final Paint f9131a;

        /* renamed from: b, reason: collision with root package name */
        public List<b.C0117b> f9132b;

        public b() {
            Paint paint = new Paint();
            this.f9131a = paint;
            this.f9132b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void f(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.a0 a0Var) {
            Paint paint = this.f9131a;
            paint.setStrokeWidth(recyclerView.getResources().getDimension(R.dimen.m3_carousel_debug_keyline_width));
            for (b.C0117b c0117b : this.f9132b) {
                float f10 = c0117b.f9149c;
                ThreadLocal<double[]> threadLocal = m0.a.f23012a;
                float f11 = 1.0f - f10;
                paint.setColor(Color.argb((int) ((Color.alpha(-16776961) * f10) + (Color.alpha(-65281) * f11)), (int) ((Color.red(-16776961) * f10) + (Color.red(-65281) * f11)), (int) ((Color.green(-16776961) * f10) + (Color.green(-65281) * f11)), (int) ((Color.blue(-16776961) * f10) + (Color.blue(-65281) * f11))));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).c1()) {
                    canvas.drawLine(c0117b.f9148b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).G.i(), c0117b.f9148b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).G.d(), paint);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).G.f(), c0117b.f9148b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).G.g(), c0117b.f9148b, paint);
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public final b.C0117b f9133a;

        /* renamed from: b, reason: collision with root package name */
        public final b.C0117b f9134b;

        public c(b.C0117b c0117b, b.C0117b c0117b2) {
            boolean z10;
            if (c0117b.f9147a <= c0117b2.f9147a) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f9133a = c0117b;
                this.f9134b = c0117b2;
                return;
            }
            throw new IllegalArgumentException();
        }
    }

    public CarouselLayoutManager() {
        h hVar = new h();
        this.A = new b();
        this.E = 0;
        this.H = new mc.b(this, 0);
        this.J = -1;
        this.K = 0;
        this.B = hVar;
        j1();
        l1(0);
    }

    public static float Y0(float f10, c cVar) {
        b.C0117b c0117b = cVar.f9133a;
        float f11 = c0117b.f9150d;
        b.C0117b c0117b2 = cVar.f9134b;
        return ec.a.a(f11, c0117b2.f9150d, c0117b.f9148b, c0117b2.f9148b, f10);
    }

    public static c b1(float f10, List list, boolean z10) {
        float f11;
        float f12 = Float.MAX_VALUE;
        int i10 = -1;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        float f13 = -3.4028235E38f;
        float f14 = Float.MAX_VALUE;
        float f15 = Float.MAX_VALUE;
        for (int i14 = 0; i14 < list.size(); i14++) {
            b.C0117b c0117b = (b.C0117b) list.get(i14);
            if (z10) {
                f11 = c0117b.f9148b;
            } else {
                f11 = c0117b.f9147a;
            }
            float abs = Math.abs(f11 - f10);
            if (f11 <= f10 && abs <= f12) {
                i10 = i14;
                f12 = abs;
            }
            if (f11 > f10 && abs <= f14) {
                i12 = i14;
                f14 = abs;
            }
            if (f11 <= f15) {
                i11 = i14;
                f15 = f11;
            }
            if (f11 > f13) {
                i13 = i14;
                f13 = f11;
            }
        }
        if (i10 == -1) {
            i10 = i11;
        }
        if (i12 == -1) {
            i12 = i13;
        }
        return new c((b.C0117b) list.get(i10), (b.C0117b) list.get(i12));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int A0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (c1()) {
            return k1(i10, uVar, a0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void B0(int i10) {
        this.J = i10;
        if (this.C == null) {
            return;
        }
        this.f9124x = Z0(i10, X0(i10));
        this.E = fe.b.j(i10, 0, Math.max(0, L() - 1));
        n1(this.C);
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o C() {
        return new RecyclerView.o(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int C0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (p()) {
            return k1(i10, uVar, a0Var);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void K(@NonNull View view, @NonNull Rect rect) {
        float f10;
        RecyclerView.N(view, rect);
        float centerY = rect.centerY();
        if (c1()) {
            centerY = rect.centerX();
        }
        float Y0 = Y0(centerY, b1(centerY, this.D.f9136b, true));
        float f11 = 0.0f;
        if (c1()) {
            f10 = (rect.width() - Y0) / 2.0f;
        } else {
            f10 = 0.0f;
        }
        if (!c1()) {
            f11 = (rect.height() - Y0) / 2.0f;
        }
        rect.set((int) (rect.left + f10), (int) (rect.top + f11), (int) (rect.right - f10), (int) (rect.bottom - f11));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void L0(RecyclerView recyclerView, int i10) {
        mc.c cVar = new mc.c(this, recyclerView.getContext());
        cVar.f5601a = i10;
        M0(cVar);
    }

    public final void O0(View view, int i10, a aVar) {
        float f10 = this.D.f9135a / 2.0f;
        l(i10, view, false);
        float f11 = aVar.f9129c;
        this.G.j(view, (int) (f11 - f10), (int) (f11 + f10));
        m1(view, aVar.f9128b, aVar.f9130d);
    }

    public final float P0(float f10, float f11) {
        if (d1()) {
            return f10 - f11;
        }
        return f10 + f11;
    }

    public final void Q0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        float T0 = T0(i10);
        while (i10 < a0Var.b()) {
            a g12 = g1(uVar, T0, i10);
            float f10 = g12.f9129c;
            c cVar = g12.f9130d;
            if (!e1(f10, cVar)) {
                T0 = P0(T0, this.D.f9135a);
                if (!f1(f10, cVar)) {
                    O0(g12.f9127a, -1, g12);
                }
                i10++;
            } else {
                return;
            }
        }
    }

    public final void R0(int i10, RecyclerView.u uVar) {
        float T0 = T0(i10);
        while (i10 >= 0) {
            a g12 = g1(uVar, T0, i10);
            float f10 = g12.f9129c;
            c cVar = g12.f9130d;
            if (!f1(f10, cVar)) {
                float f11 = this.D.f9135a;
                if (d1()) {
                    T0 += f11;
                } else {
                    T0 -= f11;
                }
                if (!e1(f10, cVar)) {
                    O0(g12.f9127a, 0, g12);
                }
                i10--;
            } else {
                return;
            }
        }
    }

    public final float S0(View view, float f10, c cVar) {
        b.C0117b c0117b = cVar.f9133a;
        float f11 = c0117b.f9148b;
        b.C0117b c0117b2 = cVar.f9134b;
        float a10 = ec.a.a(f11, c0117b2.f9148b, c0117b.f9147a, c0117b2.f9147a, f10);
        if (c0117b2 != this.D.b()) {
            if (cVar.f9133a != this.D.d()) {
                return a10;
            }
        }
        float b9 = this.G.b((RecyclerView.o) view.getLayoutParams()) / this.D.f9135a;
        return a10 + (((1.0f - c0117b2.f9149c) + b9) * (f10 - c0117b2.f9147a));
    }

    public final float T0(int i10) {
        return P0(this.G.h() - this.f9124x, this.D.f9135a * i10);
    }

    public final void U0(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        while (H() > 0) {
            View G = G(0);
            float W0 = W0(G);
            if (!f1(W0, b1(W0, this.D.f9136b, true))) {
                break;
            } else {
                w0(G, uVar);
            }
        }
        while (H() - 1 >= 0) {
            View G2 = G(H() - 1);
            float W02 = W0(G2);
            if (!e1(W02, b1(W02, this.D.f9136b, true))) {
                break;
            } else {
                w0(G2, uVar);
            }
        }
        if (H() == 0) {
            R0(this.E - 1, uVar);
            Q0(this.E, uVar, a0Var);
        } else {
            int O = RecyclerView.n.O(G(0));
            int O2 = RecyclerView.n.O(G(H() - 1));
            R0(O - 1, uVar);
            Q0(O2 + 1, uVar, a0Var);
        }
    }

    public final int V0() {
        if (c1()) {
            return this.f5574v;
        }
        return this.f5575w;
    }

    public final float W0(View view) {
        int centerY;
        Rect rect = new Rect();
        RecyclerView.N(view, rect);
        if (c1()) {
            centerY = rect.centerX();
        } else {
            centerY = rect.centerY();
        }
        return centerY;
    }

    public final com.google.android.material.carousel.b X0(int i10) {
        com.google.android.material.carousel.b bVar;
        HashMap hashMap = this.F;
        if (hashMap != null && (bVar = (com.google.android.material.carousel.b) hashMap.get(Integer.valueOf(fe.b.j(i10, 0, Math.max(0, L() - 1))))) != null) {
            return bVar;
        }
        return this.C.f9153a;
    }

    public final int Z0(int i10, com.google.android.material.carousel.b bVar) {
        if (d1()) {
            float V0 = V0() - bVar.c().f9147a;
            float f10 = bVar.f9135a;
            return (int) ((V0 - (i10 * f10)) - (f10 / 2.0f));
        }
        return (int) ((bVar.f9135a / 2.0f) + ((i10 * bVar.f9135a) - bVar.a().f9147a));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void a0(RecyclerView recyclerView) {
        j1();
        recyclerView.addOnLayoutChangeListener(this.H);
    }

    public final int a1(int i10, @NonNull com.google.android.material.carousel.b bVar) {
        int i11;
        int i12 = a.e.API_PRIORITY_OTHER;
        for (b.C0117b c0117b : bVar.f9136b.subList(bVar.f9137c, bVar.f9138d + 1)) {
            float f10 = bVar.f9135a;
            float f11 = (f10 / 2.0f) + (i10 * f10);
            if (d1()) {
                i11 = (int) ((V0() - c0117b.f9147a) - f11);
            } else {
                i11 = (int) (f11 - c0117b.f9147a);
            }
            int i13 = i11 - this.f9124x;
            if (Math.abs(i12) > Math.abs(i13)) {
                i12 = i13;
            }
        }
        return i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public final PointF b(int i10) {
        if (this.C == null) {
            return null;
        }
        int Z0 = Z0(i10, X0(i10)) - this.f9124x;
        if (c1()) {
            return new PointF(Z0, 0.0f);
        }
        return new PointF(0.0f, Z0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void b0(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.H);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x0039, code lost:
    
        if (r9 == 1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0042, code lost:
    
        if (d1() != false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0045, code lost:
    
        if (r9 == 1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x004e, code lost:
    
        if (d1() != false) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View c0(@NonNull View view, int i10, @NonNull RecyclerView.u uVar, @NonNull RecyclerView.a0 a0Var) {
        char c10;
        if (H() == 0) {
            return null;
        }
        int i11 = this.G.f23172a;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 != 130) {
                                Log.d("CarouselLayoutManager", "Unknown focus request:" + i10);
                            }
                            c10 = 0;
                        } else {
                            if (i11 == 0) {
                            }
                            c10 = 0;
                        }
                    }
                } else {
                    if (i11 == 0) {
                    }
                    c10 = 0;
                }
                if (c10 == 0) {
                    return null;
                }
                int i12 = 0;
                if (c10 == 65535) {
                    if (RecyclerView.n.O(view) == 0) {
                        return null;
                    }
                    int O = RecyclerView.n.O(G(0)) - 1;
                    if (O >= 0 && O < L()) {
                        a g12 = g1(uVar, T0(O), O);
                        O0(g12.f9127a, 0, g12);
                    }
                    if (d1()) {
                        i12 = H() - 1;
                    }
                    return G(i12);
                }
                if (RecyclerView.n.O(view) == L() - 1) {
                    return null;
                }
                int O2 = RecyclerView.n.O(G(H() - 1)) + 1;
                if (O2 >= 0 && O2 < L()) {
                    a g13 = g1(uVar, T0(O2), O2);
                    O0(g13.f9127a, -1, g13);
                }
                if (!d1()) {
                    i12 = H() - 1;
                }
                return G(i12);
            }
            c10 = 1;
            if (c10 == 0) {
            }
        }
        c10 = 65535;
        if (c10 == 0) {
        }
    }

    public final boolean c1() {
        if (this.G.f23172a == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void d0(@NonNull AccessibilityEvent accessibilityEvent) {
        super.d0(accessibilityEvent);
        if (H() > 0) {
            accessibilityEvent.setFromIndex(RecyclerView.n.O(G(0)));
            accessibilityEvent.setToIndex(RecyclerView.n.O(G(H() - 1)));
        }
    }

    public final boolean d1() {
        if (c1() && M() == 1) {
            return true;
        }
        return false;
    }

    public final boolean e1(float f10, c cVar) {
        float f11;
        float Y0 = Y0(f10, cVar) / 2.0f;
        if (d1()) {
            f11 = f10 + Y0;
        } else {
            f11 = f10 - Y0;
        }
        if (!d1() ? f11 > V0() : f11 < 0.0f) {
            return true;
        }
        return false;
    }

    public final boolean f1(float f10, c cVar) {
        float P0 = P0(f10, Y0(f10, cVar) / 2.0f);
        if (!d1() ? P0 < 0.0f : P0 > V0()) {
            return true;
        }
        return false;
    }

    public final a g1(RecyclerView.u uVar, float f10, int i10) {
        View d5 = uVar.d(i10);
        h1(d5);
        float P0 = P0(f10, this.D.f9135a / 2.0f);
        c b12 = b1(P0, this.D.f9136b, false);
        return new a(d5, P0, S0(d5, P0, b12), b12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(int i10, int i11) {
        o1();
    }

    public final void h1(@NonNull View view) {
        float f10;
        float f11;
        if (view instanceof g) {
            RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
            Rect rect = new Rect();
            n(view, rect);
            int i10 = rect.left + rect.right + 0;
            int i11 = rect.top + rect.bottom + 0;
            com.google.android.material.carousel.c cVar = this.C;
            if (cVar != null && this.G.f23172a == 0) {
                f10 = cVar.f9153a.f9135a;
            } else {
                f10 = ((ViewGroup.MarginLayoutParams) oVar).width;
            }
            if (cVar != null && this.G.f23172a == 1) {
                f11 = cVar.f9153a.f9135a;
            } else {
                f11 = ((ViewGroup.MarginLayoutParams) oVar).height;
            }
            view.measure(RecyclerView.n.I(c1(), this.f5574v, this.f5573t, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) oVar).leftMargin + ((ViewGroup.MarginLayoutParams) oVar).rightMargin + i10, (int) f10), RecyclerView.n.I(p(), this.f5575w, this.u, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) oVar).topMargin + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin + i11, (int) f11));
            return;
        }
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0550  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0566  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0586 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0595  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0547 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i1(RecyclerView.u uVar) {
        float f10;
        int[] iArr;
        int[] iArr2;
        boolean z10;
        int i10;
        com.google.android.material.carousel.b d5;
        List<b.C0117b> list;
        int i11;
        int i12;
        int i13;
        int i14;
        int size;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        List<b.C0117b> list2;
        int i20;
        int i21;
        b.C0117b c0117b;
        int i22;
        int i23;
        b.C0117b c0117b2;
        boolean z11;
        View d10 = uVar.d(0);
        h1(d10);
        h hVar = (h) this.B;
        hVar.getClass();
        float f11 = this.f5575w;
        if (c1()) {
            f11 = this.f5574v;
        }
        RecyclerView.o oVar = (RecyclerView.o) d10.getLayoutParams();
        float f12 = ((ViewGroup.MarginLayoutParams) oVar).topMargin + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin;
        float measuredHeight = d10.getMeasuredHeight();
        if (c1()) {
            f12 = ((ViewGroup.MarginLayoutParams) oVar).leftMargin + ((ViewGroup.MarginLayoutParams) oVar).rightMargin;
            measuredHeight = d10.getMeasuredWidth();
        }
        float f13 = f12;
        float dimension = d10.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_min) + f13;
        float dimension2 = d10.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_max) + f13;
        float min = Math.min(measuredHeight + f13, f11);
        float f14 = (measuredHeight / 3.0f) + f13;
        float dimension3 = d10.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_min) + f13;
        float dimension4 = d10.getContext().getResources().getDimension(R.dimen.m3_carousel_small_item_size_max) + f13;
        if (f14 < dimension3) {
            f10 = dimension3;
        } else if (f14 > dimension4) {
            f10 = dimension4;
        } else {
            f10 = f14;
        }
        float f15 = (min + f10) / 2.0f;
        int[] iArr3 = h.f23173b;
        if (f11 < dimension * 2.0f) {
            iArr3 = new int[]{0};
        }
        int[] iArr4 = h.f23174c;
        if (this.K == 1) {
            int length = iArr3.length;
            int[] iArr5 = new int[length];
            for (int i24 = 0; i24 < length; i24++) {
                iArr5[i24] = iArr3[i24] * 2;
            }
            int[] iArr6 = new int[2];
            for (int i25 = 0; i25 < 2; i25++) {
                iArr6[i25] = iArr4[i25] * 2;
            }
            iArr2 = iArr6;
            iArr = iArr5;
        } else {
            iArr = iArr3;
            iArr2 = iArr4;
        }
        int i26 = Integer.MIN_VALUE;
        int i27 = Integer.MIN_VALUE;
        for (int i28 : iArr2) {
            if (i28 > i27) {
                i27 = i28;
            }
        }
        float f16 = f11 - (i27 * f15);
        for (int i29 : iArr) {
            if (i29 > i26) {
                i26 = i29;
            }
        }
        int max = (int) Math.max(1.0d, Math.floor((f16 - (i26 * dimension2)) / min));
        int ceil = (int) Math.ceil(f11 / min);
        int i30 = (ceil - max) + 1;
        int[] iArr7 = new int[i30];
        for (int i31 = 0; i31 < i30; i31++) {
            iArr7[i31] = ceil - i31;
        }
        mc.a a10 = mc.a.a(f11, f10, dimension, dimension2, iArr, f15, iArr2, min, iArr7);
        hVar.f23175a = a10.f23162c + a10.f23163d + a10.f23166g;
        int L = L();
        int i32 = a10.f23162c;
        int i33 = a10.f23163d;
        int i34 = a10.f23166g;
        int i35 = ((i32 + i33) + i34) - L;
        if (i35 > 0 && (i32 > 0 || i33 > 1)) {
            z10 = true;
        } else {
            z10 = false;
        }
        while (i35 > 0) {
            int i36 = a10.f23162c;
            if (i36 > 0) {
                a10.f23162c = i36 - 1;
            } else {
                int i37 = a10.f23163d;
                if (i37 > 1) {
                    a10.f23163d = i37 - 1;
                }
            }
            i35--;
        }
        if (z10) {
            i10 = 0;
            a10 = mc.a.a(f11, f10, dimension, dimension2, new int[]{a10.f23162c}, f15, new int[]{a10.f23163d}, min, new int[]{i34});
        } else {
            i10 = 0;
        }
        Context context = d10.getContext();
        float f17 = 0.0f;
        if (this.K == 1) {
            float min2 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f13, a10.f23165f);
            float f18 = min2 / 2.0f;
            float f19 = 0.0f - f18;
            float b9 = com.google.android.material.carousel.a.b(0.0f, a10.f23161b, a10.f23162c);
            float c10 = com.google.android.material.carousel.a.c(0.0f, com.google.android.material.carousel.a.a(b9, a10.f23161b, (int) Math.floor(a10.f23162c / 2.0f)), a10.f23161b, a10.f23162c);
            float b10 = com.google.android.material.carousel.a.b(c10, a10.f23164e, a10.f23163d);
            float c11 = com.google.android.material.carousel.a.c(c10, com.google.android.material.carousel.a.a(b10, a10.f23164e, (int) Math.floor(a10.f23163d / 2.0f)), a10.f23164e, a10.f23163d);
            float f20 = a10.f23165f;
            int i38 = a10.f23166g;
            float b11 = com.google.android.material.carousel.a.b(c11, f20, i38);
            float c12 = com.google.android.material.carousel.a.c(c11, com.google.android.material.carousel.a.a(b11, a10.f23165f, i38), a10.f23165f, i38);
            float b12 = com.google.android.material.carousel.a.b(c12, a10.f23164e, a10.f23163d);
            float b13 = com.google.android.material.carousel.a.b(com.google.android.material.carousel.a.c(c12, com.google.android.material.carousel.a.a(b12, a10.f23164e, (int) Math.ceil(a10.f23163d / 2.0f)), a10.f23164e, a10.f23163d), a10.f23161b, a10.f23162c);
            float f21 = f18 + f11;
            float d11 = x.d(min2, a10.f23165f, f13);
            float d12 = x.d(a10.f23161b, a10.f23165f, f13);
            float d13 = x.d(a10.f23164e, a10.f23165f, f13);
            b.a aVar = new b.a(a10.f23165f, f11);
            aVar.a(f19, d11, min2, false, true);
            if (a10.f23162c > 0) {
                aVar.c(b9, d12, a10.f23161b, (int) Math.floor(r8 / 2.0f), false);
            }
            if (a10.f23163d > 0) {
                aVar.c(b10, d13, a10.f23164e, (int) Math.floor(r6 / 2.0f), false);
            }
            aVar.c(b11, 0.0f, a10.f23165f, a10.f23166g, true);
            if (a10.f23163d > 0) {
                aVar.c(b12, d13, a10.f23164e, (int) Math.ceil(r4 / 2.0f), false);
            }
            if (a10.f23162c > 0) {
                aVar.c(b13, d12, a10.f23161b, (int) Math.ceil(r4 / 2.0f), false);
            }
            aVar.a(f21, d11, min2, false, true);
            d5 = aVar.d();
        } else {
            float min3 = Math.min(context.getResources().getDimension(R.dimen.m3_carousel_gone_size) + f13, a10.f23165f);
            float f22 = min3 / 2.0f;
            float f23 = 0.0f - f22;
            float f24 = a10.f23165f;
            int i39 = a10.f23166g;
            float b14 = com.google.android.material.carousel.a.b(0.0f, f24, i39);
            float c13 = com.google.android.material.carousel.a.c(0.0f, com.google.android.material.carousel.a.a(b14, a10.f23165f, i39), a10.f23165f, i39);
            float b15 = com.google.android.material.carousel.a.b(c13, a10.f23164e, a10.f23163d);
            float b16 = com.google.android.material.carousel.a.b(com.google.android.material.carousel.a.c(c13, b15, a10.f23164e, a10.f23163d), a10.f23161b, a10.f23162c);
            float f25 = f22 + f11;
            float d14 = x.d(min3, a10.f23165f, f13);
            float d15 = x.d(a10.f23161b, a10.f23165f, f13);
            float d16 = x.d(a10.f23164e, a10.f23165f, f13);
            b.a aVar2 = new b.a(a10.f23165f, f11);
            aVar2.a(f23, d14, min3, false, true);
            aVar2.c(b14, 0.0f, a10.f23165f, a10.f23166g, true);
            if (a10.f23163d > 0) {
                aVar2.a(b15, d16, a10.f23164e, false, false);
            }
            int i40 = a10.f23162c;
            if (i40 > 0) {
                aVar2.c(b16, d15, a10.f23161b, i40, false);
            }
            aVar2.a(f25, d14, min3, false, true);
            d5 = aVar2.d();
        }
        if (d1()) {
            float V0 = V0();
            b.a aVar3 = new b.a(d5.f9135a, V0);
            float f26 = (V0 - d5.d().f9148b) - (d5.d().f9150d / 2.0f);
            List<b.C0117b> list3 = d5.f9136b;
            for (int size2 = list3.size() - 1; size2 >= 0; size2--) {
                b.C0117b c0117b3 = list3.get(size2);
                float f27 = c0117b3.f9150d;
                float f28 = (f27 / 2.0f) + f26;
                if (size2 >= d5.f9137c && size2 <= d5.f9138d) {
                    z11 = 1;
                } else {
                    z11 = i10;
                }
                aVar3.a(f28, c0117b3.f9149c, f27, z11, c0117b3.f9151e);
                f26 += c0117b3.f9150d;
            }
            d5 = aVar3.d();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(d5);
        int i41 = i10;
        while (true) {
            list = d5.f9136b;
            i11 = -1;
            if (i41 < list.size()) {
                if (!list.get(i41).f9151e) {
                    break;
                } else {
                    i41++;
                }
            } else {
                i41 = -1;
                break;
            }
        }
        if (d5.a().f9148b - (d5.a().f9150d / 2.0f) >= 0.0f) {
            b.C0117b a11 = d5.a();
            int i42 = i10;
            while (true) {
                if (i42 < list.size()) {
                    c0117b2 = list.get(i42);
                    if (!c0117b2.f9151e) {
                        break;
                    } else {
                        i42++;
                    }
                } else {
                    c0117b2 = null;
                    break;
                }
            }
            if (a11 == c0117b2) {
                i12 = 1;
                int i43 = d5.f9138d;
                i13 = d5.f9137c;
                if (i12 != 0 && i41 != -1) {
                    int i44 = i13 - i41;
                    if (c1()) {
                        i22 = this.f5574v;
                    } else {
                        i22 = this.f5575w;
                    }
                    float f29 = i22;
                    float f30 = d5.b().f9148b - (d5.b().f9150d / 2.0f);
                    if (i44 <= 0 && d5.a().f9152f > 0.0f) {
                        i14 = i13;
                        arrayList.add(com.google.android.material.carousel.c.c(d5, 0, 0, f30 + d5.a().f9152f, d5.f9137c, d5.f9138d, f29));
                    } else {
                        i14 = i13;
                        float f31 = 0.0f;
                        int i45 = i10;
                        while (i45 < i44) {
                            com.google.android.material.carousel.b bVar = (com.google.android.material.carousel.b) arrayList.get(arrayList.size() - 1);
                            int i46 = i41 + i45;
                            int size3 = list.size() - 1;
                            float f32 = list.get(i46).f9152f + f31;
                            int i47 = i46 - 1;
                            if (i47 >= 0) {
                                float f33 = list.get(i47).f9149c;
                                int i48 = bVar.f9138d;
                                while (true) {
                                    List<b.C0117b> list4 = bVar.f9136b;
                                    if (i48 >= list4.size()) {
                                        i48 = list4.size() - 1;
                                        break;
                                    } else if (f33 == list4.get(i48).f9149c) {
                                        break;
                                    } else {
                                        i48++;
                                    }
                                }
                                i23 = i48 - 1;
                            } else {
                                i23 = size3;
                            }
                            arrayList.add(com.google.android.material.carousel.c.c(bVar, i41, i23, f30 + f32, (i14 - i45) - 1, (i43 - i45) - 1, f29));
                            i45++;
                            f31 = f32;
                            i44 = i44;
                        }
                    }
                } else {
                    i14 = i13;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(d5);
                size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        if (!list.get(size).f9151e) {
                            break;
                        } else {
                            size--;
                        }
                    } else {
                        size = -1;
                        break;
                    }
                }
                i15 = this.f5575w;
                if (c1()) {
                    i15 = this.f5574v;
                }
                if ((d5.c().f9150d / 2.0f) + d5.c().f9148b <= i15) {
                    b.C0117b c14 = d5.c();
                    int size4 = list.size();
                    while (true) {
                        size4--;
                        if (size4 >= 0) {
                            c0117b = list.get(size4);
                            if (!c0117b.f9151e) {
                                break;
                            }
                        } else {
                            c0117b = null;
                            break;
                        }
                    }
                    if (c14 == c0117b) {
                        i16 = 1;
                        if (i16 == 0 && size != -1) {
                            i17 = size - i43;
                            if (!c1()) {
                                i18 = this.f5574v;
                            } else {
                                i18 = this.f5575w;
                            }
                            float f34 = i18;
                            float f35 = d5.b().f9148b - (d5.b().f9150d / 2.0f);
                            if (i17 > 0 && d5.c().f9152f > 0.0f) {
                                arrayList2.add(com.google.android.material.carousel.c.c(d5, 0, 0, f35 - d5.c().f9152f, d5.f9137c, d5.f9138d, f34));
                            } else {
                                i19 = i10;
                                while (i19 < i17) {
                                    com.google.android.material.carousel.b bVar2 = (com.google.android.material.carousel.b) arrayList2.get(arrayList2.size() + i11);
                                    int i49 = size - i19;
                                    f17 += list.get(i49).f9152f;
                                    int i50 = i49 + 1;
                                    if (i50 < list.size()) {
                                        float f36 = list.get(i50).f9149c;
                                        i20 = -1;
                                        int i51 = bVar2.f9137c - 1;
                                        while (true) {
                                            if (i51 >= 0) {
                                                list2 = list;
                                                if (f36 == bVar2.f9136b.get(i51).f9149c) {
                                                    break;
                                                }
                                                i51--;
                                                list = list2;
                                            } else {
                                                list2 = list;
                                                i51 = i10;
                                                break;
                                            }
                                        }
                                        i21 = i51 + 1;
                                    } else {
                                        list2 = list;
                                        i20 = -1;
                                        i21 = i10;
                                    }
                                    arrayList2.add(com.google.android.material.carousel.c.c(bVar2, size, i21, f35 - f17, i14 + i19 + 1, i43 + i19 + 1, f34));
                                    i19++;
                                    i11 = i20;
                                    list = list2;
                                }
                            }
                        }
                        this.C = new com.google.android.material.carousel.c(d5, arrayList, arrayList2);
                    }
                }
                i16 = i10;
                if (i16 == 0) {
                    i17 = size - i43;
                    if (!c1()) {
                    }
                    float f342 = i18;
                    float f352 = d5.b().f9148b - (d5.b().f9150d / 2.0f);
                    if (i17 > 0) {
                    }
                    i19 = i10;
                    while (i19 < i17) {
                    }
                }
                this.C = new com.google.android.material.carousel.c(d5, arrayList, arrayList2);
            }
        }
        i12 = i10;
        int i432 = d5.f9138d;
        i13 = d5.f9137c;
        if (i12 != 0) {
        }
        i14 = i13;
        ArrayList arrayList22 = new ArrayList();
        arrayList22.add(d5);
        size = list.size() - 1;
        while (true) {
            if (size < 0) {
            }
            size--;
        }
        i15 = this.f5575w;
        if (c1()) {
        }
        if ((d5.c().f9150d / 2.0f) + d5.c().f9148b <= i15) {
        }
        i16 = i10;
        if (i16 == 0) {
        }
        this.C = new com.google.android.material.carousel.c(d5, arrayList, arrayList22);
    }

    public final void j1() {
        this.C = null;
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void k0(int i10, int i11) {
        o1();
    }

    public final int k1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        float f10;
        if (H() == 0 || i10 == 0) {
            return 0;
        }
        if (this.C == null) {
            i1(uVar);
        }
        int i11 = this.f9124x;
        int i12 = this.f9125y;
        int i13 = this.f9126z;
        int i14 = i11 + i10;
        if (i14 < i12) {
            i10 = i12 - i11;
        } else if (i14 > i13) {
            i10 = i13 - i11;
        }
        this.f9124x = i11 + i10;
        n1(this.C);
        float f11 = this.D.f9135a / 2.0f;
        float T0 = T0(RecyclerView.n.O(G(0)));
        Rect rect = new Rect();
        if (d1()) {
            f10 = this.D.c().f9148b;
        } else {
            f10 = this.D.a().f9148b;
        }
        float f12 = Float.MAX_VALUE;
        for (int i15 = 0; i15 < H(); i15++) {
            View G = G(i15);
            float P0 = P0(T0, f11);
            c b12 = b1(P0, this.D.f9136b, false);
            float S0 = S0(G, P0, b12);
            RecyclerView.N(G, rect);
            m1(G, P0, b12);
            this.G.l(f11, S0, rect, G);
            float abs = Math.abs(f10 - S0);
            if (abs < f12) {
                this.J = RecyclerView.n.O(G);
                f12 = abs;
            }
            T0 = P0(T0, this.D.f9135a);
        }
        U0(uVar, a0Var);
        return i10;
    }

    public final void l1(int i10) {
        f eVar;
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(ag.x.f("invalid orientation:", i10));
        }
        m(null);
        f fVar = this.G;
        if (fVar == null || i10 != fVar.f23172a) {
            if (i10 != 0) {
                if (i10 == 1) {
                    eVar = new d(this);
                } else {
                    throw new IllegalArgumentException("invalid orientation");
                }
            } else {
                eVar = new e(this);
            }
            this.G = eVar;
            j1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m1(View view, float f10, c cVar) {
        if (!(view instanceof g)) {
            return;
        }
        b.C0117b c0117b = cVar.f9133a;
        float f11 = c0117b.f9149c;
        b.C0117b c0117b2 = cVar.f9134b;
        float a10 = ec.a.a(f11, c0117b2.f9149c, c0117b.f9147a, c0117b2.f9147a, f10);
        float height = view.getHeight();
        float width = view.getWidth();
        RectF c10 = this.G.c(height, width, ec.a.a(0.0f, height / 2.0f, 0.0f, 1.0f, a10), ec.a.a(0.0f, width / 2.0f, 0.0f, 1.0f, a10));
        float S0 = S0(view, f10, cVar);
        RectF rectF = new RectF(S0 - (c10.width() / 2.0f), S0 - (c10.height() / 2.0f), (c10.width() / 2.0f) + S0, (c10.height() / 2.0f) + S0);
        RectF rectF2 = new RectF(this.G.f(), this.G.i(), this.G.g(), this.G.d());
        this.B.getClass();
        this.G.a(c10, rectF, rectF2);
        this.G.k(c10, rectF, rectF2);
        ((g) view).a();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        boolean z10;
        com.google.android.material.carousel.b bVar;
        b.C0117b a10;
        int i10;
        float f10;
        com.google.android.material.carousel.b bVar2;
        b.C0117b c10;
        float f11;
        int max;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if (a0Var.b() > 0 && V0() > 0.0f) {
            boolean d12 = d1();
            if (this.C == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i1(uVar);
            }
            com.google.android.material.carousel.c cVar = this.C;
            boolean d13 = d1();
            int i17 = -1;
            if (d13) {
                bVar = cVar.f9155c.get(r5.size() - 1);
            } else {
                bVar = cVar.f9154b.get(r5.size() - 1);
            }
            if (d13) {
                a10 = bVar.c();
            } else {
                a10 = bVar.a();
            }
            int paddingStart = getPaddingStart();
            if (d13) {
                i10 = 1;
            } else {
                i10 = -1;
            }
            float f12 = paddingStart * i10;
            float f13 = a10.f9147a;
            float f14 = bVar.f9135a / 2.0f;
            if (d1()) {
                f10 = f13 + f14;
            } else {
                f10 = f13 - f14;
            }
            int h = (int) ((f12 + this.G.h()) - f10);
            com.google.android.material.carousel.c cVar2 = this.C;
            boolean d14 = d1();
            if (d14) {
                bVar2 = cVar2.f9154b.get(r6.size() - 1);
            } else {
                bVar2 = cVar2.f9155c.get(r6.size() - 1);
            }
            if (d14) {
                c10 = bVar2.a();
            } else {
                c10 = bVar2.c();
            }
            float b9 = ((a0Var.b() - 1) * bVar2.f9135a) + getPaddingEnd();
            if (d14) {
                f11 = -1.0f;
            } else {
                f11 = 1.0f;
            }
            int h10 = (int) (((b9 * f11) - (c10.f9147a - this.G.h())) + (this.G.e() - c10.f9147a));
            if (d14) {
                max = Math.min(0, h10);
            } else {
                max = Math.max(0, h10);
            }
            if (d12) {
                i11 = max;
            } else {
                i11 = h;
            }
            this.f9125y = i11;
            if (d12) {
                max = h;
            }
            this.f9126z = max;
            if (z10) {
                this.f9124x = h;
                com.google.android.material.carousel.c cVar3 = this.C;
                int L = L();
                int i18 = this.f9125y;
                int i19 = this.f9126z;
                boolean d15 = d1();
                float f15 = cVar3.f9153a.f9135a;
                HashMap hashMap = new HashMap();
                int i20 = 0;
                int i21 = 0;
                while (i20 < L) {
                    if (d15) {
                        i15 = (L - i20) - 1;
                    } else {
                        i15 = i20;
                    }
                    float f16 = i15 * f15;
                    if (d15) {
                        i16 = i17;
                    } else {
                        i16 = 1;
                    }
                    float f17 = f16 * i16;
                    float f18 = i19 - cVar3.f9159g;
                    List<com.google.android.material.carousel.b> list = cVar3.f9155c;
                    if (f17 > f18 || i20 >= L - list.size()) {
                        hashMap.put(Integer.valueOf(i15), list.get(fe.b.j(i21, 0, list.size() - 1)));
                        i21++;
                    }
                    i20++;
                    i17 = -1;
                }
                int i22 = 0;
                for (int i23 = L - 1; i23 >= 0; i23--) {
                    if (d15) {
                        i13 = (L - i23) - 1;
                    } else {
                        i13 = i23;
                    }
                    float f19 = i13 * f15;
                    if (d15) {
                        i14 = -1;
                    } else {
                        i14 = 1;
                    }
                    float f20 = f19 * i14;
                    float f21 = i18 + cVar3.f9158f;
                    List<com.google.android.material.carousel.b> list2 = cVar3.f9154b;
                    if (f20 < f21 || i23 < list2.size()) {
                        hashMap.put(Integer.valueOf(i13), list2.get(fe.b.j(i22, 0, list2.size() - 1)));
                        i22++;
                    }
                }
                this.F = hashMap;
                int i24 = this.J;
                if (i24 != -1) {
                    this.f9124x = Z0(i24, X0(i24));
                }
            }
            int i25 = this.f9124x;
            int i26 = this.f9125y;
            int i27 = this.f9126z;
            int i28 = i25 + 0;
            if (i28 < i26) {
                i12 = i26 - i25;
            } else if (i28 > i27) {
                i12 = i27 - i25;
            } else {
                i12 = 0;
            }
            this.f9124x = i12 + i25;
            this.E = fe.b.j(this.E, 0, a0Var.b());
            n1(this.C);
            A(uVar);
            U0(uVar, a0Var);
            this.I = L();
            return;
        }
        u0(uVar);
        this.E = 0;
    }

    public final void n1(@NonNull com.google.android.material.carousel.c cVar) {
        com.google.android.material.carousel.b bVar;
        int i10 = this.f9126z;
        int i11 = this.f9125y;
        if (i10 <= i11) {
            if (d1()) {
                bVar = cVar.f9155c.get(r4.size() - 1);
            } else {
                bVar = cVar.f9154b.get(r4.size() - 1);
            }
            this.D = bVar;
        } else {
            this.D = cVar.a(this.f9124x, i11, i10);
        }
        List<b.C0117b> list = this.D.f9136b;
        b bVar2 = this.A;
        bVar2.getClass();
        bVar2.f9132b = Collections.unmodifiableList(list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean o() {
        return c1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            this.E = 0;
        } else {
            this.E = RecyclerView.n.O(G(0));
        }
    }

    public final void o1() {
        boolean z10;
        int L = L();
        int i10 = this.I;
        if (L != i10 && this.C != null) {
            h hVar = (h) this.B;
            if ((i10 < hVar.f23175a && L() >= hVar.f23175a) || (i10 >= hVar.f23175a && L() < hVar.f23175a)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                j1();
            }
            this.I = L;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean p() {
        return !c1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int u(@NonNull RecyclerView.a0 a0Var) {
        if (H() != 0 && this.C != null && L() > 1) {
            return (int) (this.f5574v * (this.C.f9153a.f9135a / (this.f9126z - this.f9125y)));
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int v(@NonNull RecyclerView.a0 a0Var) {
        return this.f9124x;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int w(@NonNull RecyclerView.a0 a0Var) {
        return this.f9126z - this.f9125y;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(@NonNull RecyclerView.a0 a0Var) {
        if (H() != 0 && this.C != null && L() > 1) {
            return (int) (this.f5575w * (this.C.f9153a.f9135a / (this.f9126z - this.f9125y)));
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int y(@NonNull RecyclerView.a0 a0Var) {
        return this.f9124x;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean y0(@NonNull RecyclerView recyclerView, @NonNull View view, @NonNull Rect rect, boolean z10, boolean z11) {
        int a12;
        if (this.C == null || (a12 = a1(RecyclerView.n.O(view), X0(RecyclerView.n.O(view)))) == 0) {
            return false;
        }
        int i10 = this.f9124x;
        int i11 = this.f9125y;
        int i12 = this.f9126z;
        int i13 = i10 + a12;
        if (i13 < i11) {
            a12 = i11 - i10;
        } else if (i13 > i12) {
            a12 = i12 - i10;
        }
        int a13 = a1(RecyclerView.n.O(view), this.C.a(i10 + a12, i11, i12));
        if (c1()) {
            recyclerView.scrollBy(a13, 0);
            return true;
        }
        recyclerView.scrollBy(0, a13);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int z(@NonNull RecyclerView.a0 a0Var) {
        return this.f9126z - this.f9125y;
    }

    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.A = new b();
        this.E = 0;
        this.H = new n(this, 1);
        this.J = -1;
        this.K = 0;
        this.B = new h();
        j1();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ac.g.f458p);
            this.K = obtainStyledAttributes.getInt(0, 0);
            j1();
            l1(obtainStyledAttributes.getInt(0, 0));
            obtainStyledAttributes.recycle();
        }
    }
}
