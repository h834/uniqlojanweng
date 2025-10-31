package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p;
import com.google.android.gms.common.api.a;
import java.util.List;

/* loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.n implements RecyclerView.z.b {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public final boolean E;
    public int F;
    public int G;
    public d H;
    public final a I;
    public final b J;
    public final int K;
    public final int[] L;

    /* renamed from: x, reason: collision with root package name */
    public int f5440x;

    /* renamed from: y, reason: collision with root package name */
    public c f5441y;

    /* renamed from: z, reason: collision with root package name */
    public w f5442z;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public w f5443a;

        /* renamed from: b, reason: collision with root package name */
        public int f5444b;

        /* renamed from: c, reason: collision with root package name */
        public int f5445c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5446d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f5447e;

        public a() {
            d();
        }

        public final void a() {
            int k10;
            if (this.f5446d) {
                k10 = this.f5443a.g();
            } else {
                k10 = this.f5443a.k();
            }
            this.f5445c = k10;
        }

        public final void b(View view, int i10) {
            if (this.f5446d) {
                this.f5445c = this.f5443a.m() + this.f5443a.b(view);
            } else {
                this.f5445c = this.f5443a.e(view);
            }
            this.f5444b = i10;
        }

        public final void c(View view, int i10) {
            int m4 = this.f5443a.m();
            if (m4 >= 0) {
                b(view, i10);
                return;
            }
            this.f5444b = i10;
            if (this.f5446d) {
                int g4 = (this.f5443a.g() - m4) - this.f5443a.b(view);
                this.f5445c = this.f5443a.g() - g4;
                if (g4 > 0) {
                    int c10 = this.f5445c - this.f5443a.c(view);
                    int k10 = this.f5443a.k();
                    int min = c10 - (Math.min(this.f5443a.e(view) - k10, 0) + k10);
                    if (min < 0) {
                        this.f5445c = Math.min(g4, -min) + this.f5445c;
                        return;
                    }
                    return;
                }
                return;
            }
            int e10 = this.f5443a.e(view);
            int k11 = e10 - this.f5443a.k();
            this.f5445c = e10;
            if (k11 > 0) {
                int g10 = (this.f5443a.g() - Math.min(0, (this.f5443a.g() - m4) - this.f5443a.b(view))) - (this.f5443a.c(view) + e10);
                if (g10 < 0) {
                    this.f5445c -= Math.min(k11, -g10);
                }
            }
        }

        public final void d() {
            this.f5444b = -1;
            this.f5445c = Integer.MIN_VALUE;
            this.f5446d = false;
            this.f5447e = false;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AnchorInfo{mPosition=");
            sb2.append(this.f5444b);
            sb2.append(", mCoordinate=");
            sb2.append(this.f5445c);
            sb2.append(", mLayoutFromEnd=");
            sb2.append(this.f5446d);
            sb2.append(", mValid=");
            return a0.f.l(sb2, this.f5447e, '}');
        }
    }

    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public int f5448a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f5449b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f5450c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5451d;
    }

    /* loaded from: classes.dex */
    public static class c {

        /* renamed from: b, reason: collision with root package name */
        public int f5453b;

        /* renamed from: c, reason: collision with root package name */
        public int f5454c;

        /* renamed from: d, reason: collision with root package name */
        public int f5455d;

        /* renamed from: e, reason: collision with root package name */
        public int f5456e;

        /* renamed from: f, reason: collision with root package name */
        public int f5457f;

        /* renamed from: g, reason: collision with root package name */
        public int f5458g;

        /* renamed from: j, reason: collision with root package name */
        public int f5460j;

        /* renamed from: l, reason: collision with root package name */
        public boolean f5462l;

        /* renamed from: a, reason: collision with root package name */
        public boolean f5452a = true;
        public int h = 0;

        /* renamed from: i, reason: collision with root package name */
        public int f5459i = 0;

        /* renamed from: k, reason: collision with root package name */
        public List<RecyclerView.d0> f5461k = null;

        public final void a(View view) {
            int a10;
            int size = this.f5461k.size();
            View view2 = null;
            int i10 = a.e.API_PRIORITY_OTHER;
            for (int i11 = 0; i11 < size; i11++) {
                View view3 = this.f5461k.get(i11).f5531a;
                RecyclerView.o oVar = (RecyclerView.o) view3.getLayoutParams();
                if (view3 != view && !oVar.c() && (a10 = (oVar.a() - this.f5455d) * this.f5456e) >= 0 && a10 < i10) {
                    view2 = view3;
                    if (a10 == 0) {
                        break;
                    } else {
                        i10 = a10;
                    }
                }
            }
            if (view2 == null) {
                this.f5455d = -1;
            } else {
                this.f5455d = ((RecyclerView.o) view2.getLayoutParams()).a();
            }
        }

        public final View b(RecyclerView.u uVar) {
            List<RecyclerView.d0> list = this.f5461k;
            if (list != null) {
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    View view = this.f5461k.get(i10).f5531a;
                    RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
                    if (!oVar.c() && this.f5455d == oVar.a()) {
                        a(view);
                        return view;
                    }
                }
                return null;
            }
            View d5 = uVar.d(this.f5455d);
            this.f5455d += this.f5456e;
            return d5;
        }
    }

    /* loaded from: classes.dex */
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f5463a;

        /* renamed from: b, reason: collision with root package name */
        public int f5464b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f5465c;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<d> {
            @Override // android.os.Parcelable.Creator
            public final d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final d[] newArray(int i10) {
                return new d[i10];
            }
        }

        public d() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f5463a);
            parcel.writeInt(this.f5464b);
            parcel.writeInt(this.f5465c ? 1 : 0);
        }

        public d(Parcel parcel) {
            this.f5463a = parcel.readInt();
            this.f5464b = parcel.readInt();
            this.f5465c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.f5463a = dVar.f5463a;
            this.f5464b = dVar.f5464b;
            this.f5465c = dVar.f5465c;
        }
    }

    public LinearLayoutManager() {
        this(1);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public int A0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (this.f5440x == 1) {
            return 0;
        }
        return o1(i10, uVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final View B(int i10) {
        int H = H();
        if (H == 0) {
            return null;
        }
        int O = i10 - RecyclerView.n.O(G(0));
        if (O >= 0 && O < H) {
            View G = G(O);
            if (RecyclerView.n.O(G) == i10) {
                return G;
            }
        }
        return super.B(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void B0(int i10) {
        this.F = i10;
        this.G = Integer.MIN_VALUE;
        d dVar = this.H;
        if (dVar != null) {
            dVar.f5463a = -1;
        }
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public RecyclerView.o C() {
        return new RecyclerView.o(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public int C0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (this.f5440x == 0) {
            return 0;
        }
        return o1(i10, uVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean J0() {
        boolean z10;
        if (this.u == 1073741824 || this.f5573t == 1073741824) {
            return false;
        }
        int H = H();
        int i10 = 0;
        while (true) {
            if (i10 < H) {
                ViewGroup.LayoutParams layoutParams = G(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    z10 = true;
                    break;
                }
                i10++;
            } else {
                z10 = false;
                break;
            }
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void L0(RecyclerView recyclerView, int i10) {
        r rVar = new r(recyclerView.getContext());
        rVar.f5601a = i10;
        M0(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean N0() {
        if (this.H == null && this.A == this.D) {
            return true;
        }
        return false;
    }

    public void O0(@NonNull RecyclerView.a0 a0Var, @NonNull int[] iArr) {
        boolean z10;
        int i10;
        int i11;
        if (a0Var.f5508a != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = this.f5442z.l();
        } else {
            i10 = 0;
        }
        if (this.f5441y.f5457f == -1) {
            i11 = 0;
        } else {
            i11 = i10;
            i10 = 0;
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    public void P0(RecyclerView.a0 a0Var, c cVar, RecyclerView.n.c cVar2) {
        int i10 = cVar.f5455d;
        if (i10 >= 0 && i10 < a0Var.b()) {
            ((p.b) cVar2).a(i10, Math.max(0, cVar.f5458g));
        }
    }

    public final int Q0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        U0();
        w wVar = this.f5442z;
        boolean z10 = !this.E;
        return b0.a(a0Var, wVar, Y0(z10), X0(z10), this, this.E);
    }

    public final int R0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        U0();
        w wVar = this.f5442z;
        boolean z10 = !this.E;
        return b0.b(a0Var, wVar, Y0(z10), X0(z10), this, this.E, this.C);
    }

    public final int S0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        U0();
        w wVar = this.f5442z;
        boolean z10 = !this.E;
        return b0.c(a0Var, wVar, Y0(z10), X0(z10), this, this.E);
    }

    public final int T0(int i10) {
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 != 66) {
                            if (i10 == 130 && this.f5440x == 1) {
                                return 1;
                            }
                            return Integer.MIN_VALUE;
                        }
                        if (this.f5440x == 0) {
                            return 1;
                        }
                        return Integer.MIN_VALUE;
                    }
                    if (this.f5440x == 1) {
                        return -1;
                    }
                    return Integer.MIN_VALUE;
                }
                if (this.f5440x == 0) {
                    return -1;
                }
                return Integer.MIN_VALUE;
            }
            if (this.f5440x != 1 && i1()) {
                return -1;
            }
            return 1;
        }
        if (this.f5440x == 1 || !i1()) {
            return -1;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean U() {
        return true;
    }

    public final void U0() {
        if (this.f5441y == null) {
            this.f5441y = new c();
        }
    }

    public final int V0(RecyclerView.u uVar, c cVar, RecyclerView.a0 a0Var, boolean z10) {
        boolean z11;
        int i10 = cVar.f5454c;
        int i11 = cVar.f5458g;
        if (i11 != Integer.MIN_VALUE) {
            if (i10 < 0) {
                cVar.f5458g = i11 + i10;
            }
            l1(uVar, cVar);
        }
        int i12 = cVar.f5454c + cVar.h;
        while (true) {
            if (!cVar.f5462l && i12 <= 0) {
                break;
            }
            int i13 = cVar.f5455d;
            if (i13 >= 0 && i13 < a0Var.b()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                break;
            }
            b bVar = this.J;
            bVar.f5448a = 0;
            bVar.f5449b = false;
            bVar.f5450c = false;
            bVar.f5451d = false;
            j1(uVar, a0Var, cVar, bVar);
            if (!bVar.f5449b) {
                int i14 = cVar.f5453b;
                int i15 = bVar.f5448a;
                cVar.f5453b = (cVar.f5457f * i15) + i14;
                if (!bVar.f5450c || cVar.f5461k != null || !a0Var.f5514g) {
                    cVar.f5454c -= i15;
                    i12 -= i15;
                }
                int i16 = cVar.f5458g;
                if (i16 != Integer.MIN_VALUE) {
                    int i17 = i16 + i15;
                    cVar.f5458g = i17;
                    int i18 = cVar.f5454c;
                    if (i18 < 0) {
                        cVar.f5458g = i17 + i18;
                    }
                    l1(uVar, cVar);
                }
                if (z10 && bVar.f5451d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i10 - cVar.f5454c;
    }

    public final int W0() {
        View c12 = c1(0, H(), true, false);
        if (c12 == null) {
            return -1;
        }
        return RecyclerView.n.O(c12);
    }

    public final View X0(boolean z10) {
        if (this.C) {
            return c1(0, H(), z10, true);
        }
        return c1(H() - 1, -1, z10, true);
    }

    public final View Y0(boolean z10) {
        if (this.C) {
            return c1(H() - 1, -1, z10, true);
        }
        return c1(0, H(), z10, true);
    }

    public final int Z0() {
        View c12 = c1(0, H(), false, true);
        if (c12 == null) {
            return -1;
        }
        return RecyclerView.n.O(c12);
    }

    public final int a1() {
        View c12 = c1(H() - 1, -1, false, true);
        if (c12 == null) {
            return -1;
        }
        return RecyclerView.n.O(c12);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public final PointF b(int i10) {
        if (H() == 0) {
            return null;
        }
        boolean z10 = false;
        int i11 = 1;
        if (i10 < RecyclerView.n.O(G(0))) {
            z10 = true;
        }
        if (z10 != this.C) {
            i11 = -1;
        }
        if (this.f5440x == 0) {
            return new PointF(i11, 0.0f);
        }
        return new PointF(0.0f, i11);
    }

    public final View b1(int i10, int i11) {
        char c10;
        int i12;
        int i13;
        U0();
        if (i11 > i10) {
            c10 = 1;
        } else if (i11 < i10) {
            c10 = 65535;
        } else {
            c10 = 0;
        }
        if (c10 == 0) {
            return G(i10);
        }
        if (this.f5442z.e(G(i10)) < this.f5442z.k()) {
            i12 = 16644;
            i13 = 16388;
        } else {
            i12 = 4161;
            i13 = 4097;
        }
        if (this.f5440x == 0) {
            return this.f5564c.a(i10, i11, i12, i13);
        }
        return this.f5565d.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public View c0(View view, int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        int T0;
        View b12;
        View g12;
        n1();
        if (H() == 0 || (T0 = T0(i10)) == Integer.MIN_VALUE) {
            return null;
        }
        U0();
        s1(T0, (int) (this.f5442z.l() * 0.33333334f), false, a0Var);
        c cVar = this.f5441y;
        cVar.f5458g = Integer.MIN_VALUE;
        cVar.f5452a = false;
        V0(uVar, cVar, a0Var, true);
        if (T0 == -1) {
            if (this.C) {
                b12 = b1(H() - 1, -1);
            } else {
                b12 = b1(0, H());
            }
        } else if (this.C) {
            b12 = b1(0, H());
        } else {
            b12 = b1(H() - 1, -1);
        }
        if (T0 == -1) {
            g12 = h1();
        } else {
            g12 = g1();
        }
        if (g12.hasFocusable()) {
            if (b12 == null) {
                return null;
            }
            return g12;
        }
        return b12;
    }

    public final View c1(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        U0();
        int i13 = 320;
        if (z10) {
            i12 = 24579;
        } else {
            i12 = 320;
        }
        if (!z11) {
            i13 = 0;
        }
        if (this.f5440x == 0) {
            return this.f5564c.a(i10, i11, i12, i13);
        }
        return this.f5565d.a(i10, i11, i12, i13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void d0(AccessibilityEvent accessibilityEvent) {
        super.d0(accessibilityEvent);
        if (H() > 0) {
            accessibilityEvent.setFromIndex(Z0());
            accessibilityEvent.setToIndex(a1());
        }
    }

    public View d1(RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10, boolean z11) {
        int i10;
        int i11;
        int i12;
        boolean z12;
        boolean z13;
        U0();
        int H = H();
        if (z11) {
            i11 = H() - 1;
            i10 = -1;
            i12 = -1;
        } else {
            i10 = H;
            i11 = 0;
            i12 = 1;
        }
        int b9 = a0Var.b();
        int k10 = this.f5442z.k();
        int g4 = this.f5442z.g();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (i11 != i10) {
            View G = G(i11);
            int O = RecyclerView.n.O(G);
            int e10 = this.f5442z.e(G);
            int b10 = this.f5442z.b(G);
            if (O >= 0 && O < b9) {
                if (((RecyclerView.o) G.getLayoutParams()).c()) {
                    if (view3 == null) {
                        view3 = G;
                    }
                } else {
                    if (b10 <= k10 && e10 < k10) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (e10 >= g4 && b10 > g4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    if (!z12 && !z13) {
                        return G;
                    }
                    if (z10) {
                        if (!z13) {
                            if (view != null) {
                            }
                            view = G;
                        }
                        view2 = G;
                    } else {
                        if (!z12) {
                            if (view != null) {
                            }
                            view = G;
                        }
                        view2 = G;
                    }
                }
            }
            i11 += i12;
        }
        if (view == null) {
            if (view2 != null) {
                return view2;
            }
            return view3;
        }
        return view;
    }

    public final int e1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        int g4;
        int g10 = this.f5442z.g() - i10;
        if (g10 > 0) {
            int i11 = -o1(-g10, uVar, a0Var);
            int i12 = i10 + i11;
            if (z10 && (g4 = this.f5442z.g() - i12) > 0) {
                this.f5442z.p(g4);
                return g4 + i11;
            }
            return i11;
        }
        return 0;
    }

    public final int f1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        int k10;
        int k11 = i10 - this.f5442z.k();
        if (k11 > 0) {
            int i11 = -o1(k11, uVar, a0Var);
            int i12 = i10 + i11;
            if (z10 && (k10 = i12 - this.f5442z.k()) > 0) {
                this.f5442z.p(-k10);
                return i11 - k10;
            }
            return i11;
        }
        return 0;
    }

    public final View g1() {
        int H;
        if (this.C) {
            H = 0;
        } else {
            H = H() - 1;
        }
        return G(H);
    }

    public final View h1() {
        int i10;
        if (this.C) {
            i10 = H() - 1;
        } else {
            i10 = 0;
        }
        return G(i10);
    }

    public final boolean i1() {
        if (M() == 1) {
            return true;
        }
        return false;
    }

    public void j1(RecyclerView.u uVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean z11;
        View b9 = cVar.b(uVar);
        if (b9 == null) {
            bVar.f5449b = true;
            return;
        }
        RecyclerView.o oVar = (RecyclerView.o) b9.getLayoutParams();
        if (cVar.f5461k == null) {
            boolean z12 = this.C;
            if (cVar.f5457f == -1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z12 == z11) {
                l(-1, b9, false);
            } else {
                l(0, b9, false);
            }
        } else {
            boolean z13 = this.C;
            if (cVar.f5457f == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z13 == z10) {
                l(-1, b9, true);
            } else {
                l(0, b9, true);
            }
        }
        RecyclerView.o oVar2 = (RecyclerView.o) b9.getLayoutParams();
        Rect O = this.f5563b.O(b9);
        int i14 = O.left + O.right + 0;
        int i15 = O.top + O.bottom + 0;
        int I = RecyclerView.n.I(o(), this.f5574v, this.f5573t, getPaddingRight() + getPaddingLeft() + ((ViewGroup.MarginLayoutParams) oVar2).leftMargin + ((ViewGroup.MarginLayoutParams) oVar2).rightMargin + i14, ((ViewGroup.MarginLayoutParams) oVar2).width);
        int I2 = RecyclerView.n.I(p(), this.f5575w, this.u, getPaddingBottom() + getPaddingTop() + ((ViewGroup.MarginLayoutParams) oVar2).topMargin + ((ViewGroup.MarginLayoutParams) oVar2).bottomMargin + i15, ((ViewGroup.MarginLayoutParams) oVar2).height);
        if (I0(b9, I, I2, oVar2)) {
            b9.measure(I, I2);
        }
        bVar.f5448a = this.f5442z.c(b9);
        if (this.f5440x == 1) {
            if (i1()) {
                i13 = this.f5574v - getPaddingRight();
                i10 = i13 - this.f5442z.d(b9);
            } else {
                i10 = getPaddingLeft();
                i13 = this.f5442z.d(b9) + i10;
            }
            if (cVar.f5457f == -1) {
                i11 = cVar.f5453b;
                i12 = i11 - bVar.f5448a;
            } else {
                i12 = cVar.f5453b;
                i11 = bVar.f5448a + i12;
            }
        } else {
            int paddingTop = getPaddingTop();
            int d5 = this.f5442z.d(b9) + paddingTop;
            if (cVar.f5457f == -1) {
                int i16 = cVar.f5453b;
                int i17 = i16 - bVar.f5448a;
                i13 = i16;
                i11 = d5;
                i10 = i17;
                i12 = paddingTop;
            } else {
                int i18 = cVar.f5453b;
                int i19 = bVar.f5448a + i18;
                i10 = i18;
                i11 = d5;
                i12 = paddingTop;
                i13 = i19;
            }
        }
        RecyclerView.n.W(b9, i10, i12, i13, i11);
        if (oVar.c() || oVar.b()) {
            bVar.f5450c = true;
        }
        bVar.f5451d = b9.hasFocusable();
    }

    public final void l1(RecyclerView.u uVar, c cVar) {
        if (cVar.f5452a && !cVar.f5462l) {
            int i10 = cVar.f5458g;
            int i11 = cVar.f5459i;
            if (cVar.f5457f == -1) {
                int H = H();
                if (i10 >= 0) {
                    int f10 = (this.f5442z.f() - i10) + i11;
                    if (this.C) {
                        for (int i12 = 0; i12 < H; i12++) {
                            View G = G(i12);
                            if (this.f5442z.e(G) < f10 || this.f5442z.o(G) < f10) {
                                m1(uVar, 0, i12);
                                return;
                            }
                        }
                        return;
                    }
                    int i13 = H - 1;
                    for (int i14 = i13; i14 >= 0; i14--) {
                        View G2 = G(i14);
                        if (this.f5442z.e(G2) < f10 || this.f5442z.o(G2) < f10) {
                            m1(uVar, i13, i14);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            if (i10 >= 0) {
                int i15 = i10 - i11;
                int H2 = H();
                if (this.C) {
                    int i16 = H2 - 1;
                    for (int i17 = i16; i17 >= 0; i17--) {
                        View G3 = G(i17);
                        if (this.f5442z.b(G3) > i15 || this.f5442z.n(G3) > i15) {
                            m1(uVar, i16, i17);
                            return;
                        }
                    }
                    return;
                }
                for (int i18 = 0; i18 < H2; i18++) {
                    View G4 = G(i18);
                    if (this.f5442z.b(G4) > i15 || this.f5442z.n(G4) > i15) {
                        m1(uVar, 0, i18);
                        return;
                    }
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m(String str) {
        if (this.H == null) {
            super.m(str);
        }
    }

    public final void m1(RecyclerView.u uVar, int i10, int i11) {
        if (i10 == i11) {
            return;
        }
        if (i11 <= i10) {
            while (i10 > i11) {
                x0(i10, uVar);
                i10--;
            }
        } else {
            while (true) {
                i11--;
                if (i11 >= i10) {
                    x0(i11, uVar);
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:146:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x022a  */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void n0(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        View focusedChild;
        boolean z10;
        boolean z11;
        int i10;
        View focusedChild2;
        View d12;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11;
        boolean z15;
        boolean z16;
        int e10;
        boolean z17;
        int i12;
        int i13;
        boolean z18;
        int i14;
        int i15;
        ?? r42;
        List<RecyclerView.d0> list;
        boolean z19;
        char c10;
        int i16;
        int i17;
        int e12;
        int i18;
        View B;
        int e11;
        int i19;
        boolean z20;
        if ((this.H != null || this.F != -1) && a0Var.b() == 0) {
            u0(uVar);
            return;
        }
        d dVar = this.H;
        boolean z21 = false;
        if (dVar != null) {
            int i20 = dVar.f5463a;
            if (i20 >= 0) {
                z20 = true;
            } else {
                z20 = false;
            }
            if (z20) {
                this.F = i20;
            }
        }
        U0();
        this.f5441y.f5452a = false;
        n1();
        RecyclerView recyclerView = this.f5563b;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f5562a.j(focusedChild)) {
            focusedChild = null;
        }
        a aVar = this.I;
        if (aVar.f5447e && this.F == -1 && this.H == null) {
            if (focusedChild != null && (this.f5442z.e(focusedChild) >= this.f5442z.g() || this.f5442z.b(focusedChild) <= this.f5442z.k())) {
                aVar.c(focusedChild, RecyclerView.n.O(focusedChild));
            }
        } else {
            aVar.d();
            aVar.f5446d = this.C ^ this.D;
            if (!a0Var.f5514g && (i11 = this.F) != -1) {
                if (i11 >= 0 && i11 < a0Var.b()) {
                    int i21 = this.F;
                    aVar.f5444b = i21;
                    d dVar2 = this.H;
                    if (dVar2 != null) {
                        if (dVar2.f5463a >= 0) {
                            z17 = true;
                        } else {
                            z17 = false;
                        }
                        if (z17) {
                            boolean z22 = dVar2.f5465c;
                            aVar.f5446d = z22;
                            if (z22) {
                                aVar.f5445c = this.f5442z.g() - this.H.f5464b;
                            } else {
                                aVar.f5445c = this.f5442z.k() + this.H.f5464b;
                            }
                            z10 = true;
                            if (!z10) {
                                if (H() != 0) {
                                    RecyclerView recyclerView2 = this.f5563b;
                                    if (recyclerView2 == null || (focusedChild2 = recyclerView2.getFocusedChild()) == null || this.f5562a.j(focusedChild2)) {
                                        focusedChild2 = null;
                                    }
                                    if (focusedChild2 != null) {
                                        RecyclerView.o oVar = (RecyclerView.o) focusedChild2.getLayoutParams();
                                        if (!oVar.c() && oVar.a() >= 0 && oVar.a() < a0Var.b()) {
                                            z14 = true;
                                        } else {
                                            z14 = false;
                                        }
                                        if (z14) {
                                            aVar.c(focusedChild2, RecyclerView.n.O(focusedChild2));
                                            z11 = true;
                                            if (!z11) {
                                                aVar.a();
                                                if (this.D) {
                                                    i10 = a0Var.b() - 1;
                                                } else {
                                                    i10 = 0;
                                                }
                                                aVar.f5444b = i10;
                                            }
                                        }
                                    }
                                    boolean z23 = this.A;
                                    boolean z24 = this.D;
                                    if (z23 == z24 && (d12 = d1(uVar, a0Var, aVar.f5446d, z24)) != null) {
                                        aVar.b(d12, RecyclerView.n.O(d12));
                                        if (!a0Var.f5514g && N0()) {
                                            int e13 = this.f5442z.e(d12);
                                            int b9 = this.f5442z.b(d12);
                                            int k10 = this.f5442z.k();
                                            int g4 = this.f5442z.g();
                                            if (b9 <= k10 && e13 < k10) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            if (e13 >= g4 && b9 > g4) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (z12 || z13) {
                                                if (aVar.f5446d) {
                                                    k10 = g4;
                                                }
                                                aVar.f5445c = k10;
                                            }
                                        }
                                        z11 = true;
                                        if (!z11) {
                                        }
                                    }
                                }
                                z11 = false;
                                if (!z11) {
                                }
                            }
                            aVar.f5447e = true;
                        }
                    }
                    if (this.G == Integer.MIN_VALUE) {
                        View B2 = B(i21);
                        if (B2 != null) {
                            if (this.f5442z.c(B2) > this.f5442z.l()) {
                                aVar.a();
                            } else if (this.f5442z.e(B2) - this.f5442z.k() < 0) {
                                aVar.f5445c = this.f5442z.k();
                                aVar.f5446d = false;
                            } else if (this.f5442z.g() - this.f5442z.b(B2) < 0) {
                                aVar.f5445c = this.f5442z.g();
                                aVar.f5446d = true;
                            } else {
                                if (aVar.f5446d) {
                                    e10 = this.f5442z.m() + this.f5442z.b(B2);
                                } else {
                                    e10 = this.f5442z.e(B2);
                                }
                                aVar.f5445c = e10;
                            }
                        } else {
                            if (H() > 0) {
                                if (this.F < RecyclerView.n.O(G(0))) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (z15 == this.C) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                aVar.f5446d = z16;
                            }
                            aVar.a();
                        }
                    } else {
                        boolean z25 = this.C;
                        aVar.f5446d = z25;
                        if (z25) {
                            aVar.f5445c = this.f5442z.g() - this.G;
                        } else {
                            aVar.f5445c = this.f5442z.k() + this.G;
                        }
                    }
                    z10 = true;
                    if (!z10) {
                    }
                    aVar.f5447e = true;
                } else {
                    this.F = -1;
                    this.G = Integer.MIN_VALUE;
                }
            }
            z10 = false;
            if (!z10) {
            }
            aVar.f5447e = true;
        }
        c cVar = this.f5441y;
        if (cVar.f5460j >= 0) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        cVar.f5457f = i12;
        int[] iArr = this.L;
        iArr[0] = 0;
        iArr[1] = 0;
        O0(a0Var, iArr);
        int k11 = this.f5442z.k() + Math.max(0, iArr[0]);
        int h = this.f5442z.h() + Math.max(0, iArr[1]);
        if (a0Var.f5514g && (i18 = this.F) != -1 && this.G != Integer.MIN_VALUE && (B = B(i18)) != null) {
            if (this.C) {
                i19 = this.f5442z.g() - this.f5442z.b(B);
                e11 = this.G;
            } else {
                e11 = this.f5442z.e(B) - this.f5442z.k();
                i19 = this.G;
            }
            int i22 = i19 - e11;
            if (i22 > 0) {
                k11 += i22;
            } else {
                h -= i22;
            }
        }
        if (!aVar.f5446d ? this.C : !this.C) {
            i13 = -1;
        } else {
            i13 = 1;
        }
        k1(uVar, a0Var, aVar, i13);
        A(uVar);
        c cVar2 = this.f5441y;
        if (this.f5442z.i() == 0 && this.f5442z.f() == 0) {
            z18 = true;
        } else {
            z18 = false;
        }
        cVar2.f5462l = z18;
        this.f5441y.getClass();
        this.f5441y.f5459i = 0;
        if (aVar.f5446d) {
            u1(aVar.f5444b, aVar.f5445c);
            c cVar3 = this.f5441y;
            cVar3.h = k11;
            V0(uVar, cVar3, a0Var, false);
            c cVar4 = this.f5441y;
            i15 = cVar4.f5453b;
            int i23 = cVar4.f5455d;
            int i24 = cVar4.f5454c;
            if (i24 > 0) {
                h += i24;
            }
            t1(aVar.f5444b, aVar.f5445c);
            c cVar5 = this.f5441y;
            cVar5.h = h;
            cVar5.f5455d += cVar5.f5456e;
            V0(uVar, cVar5, a0Var, false);
            c cVar6 = this.f5441y;
            i14 = cVar6.f5453b;
            int i25 = cVar6.f5454c;
            if (i25 > 0) {
                u1(i23, i15);
                c cVar7 = this.f5441y;
                cVar7.h = i25;
                V0(uVar, cVar7, a0Var, false);
                i15 = this.f5441y.f5453b;
            }
        } else {
            t1(aVar.f5444b, aVar.f5445c);
            c cVar8 = this.f5441y;
            cVar8.h = h;
            V0(uVar, cVar8, a0Var, false);
            c cVar9 = this.f5441y;
            i14 = cVar9.f5453b;
            int i26 = cVar9.f5455d;
            int i27 = cVar9.f5454c;
            if (i27 > 0) {
                k11 += i27;
            }
            u1(aVar.f5444b, aVar.f5445c);
            c cVar10 = this.f5441y;
            cVar10.h = k11;
            cVar10.f5455d += cVar10.f5456e;
            V0(uVar, cVar10, a0Var, false);
            c cVar11 = this.f5441y;
            int i28 = cVar11.f5453b;
            int i29 = cVar11.f5454c;
            if (i29 > 0) {
                t1(i26, i14);
                c cVar12 = this.f5441y;
                cVar12.h = i29;
                V0(uVar, cVar12, a0Var, false);
                i14 = this.f5441y.f5453b;
            }
            i15 = i28;
        }
        if (H() > 0) {
            if (this.C ^ this.D) {
                int e14 = e1(i14, uVar, a0Var, true);
                i16 = i15 + e14;
                i17 = i14 + e14;
                e12 = f1(i16, uVar, a0Var, false);
            } else {
                int f12 = f1(i15, uVar, a0Var, true);
                i16 = i15 + f12;
                i17 = i14 + f12;
                e12 = e1(i17, uVar, a0Var, false);
            }
            i15 = i16 + e12;
            i14 = i17 + e12;
        }
        if (a0Var.f5517k && H() != 0 && !a0Var.f5514g && N0()) {
            List<RecyclerView.d0> list2 = uVar.f5595d;
            int size = list2.size();
            int O = RecyclerView.n.O(G(0));
            int i30 = 0;
            int i31 = 0;
            int i32 = 0;
            while (i30 < size) {
                RecyclerView.d0 d0Var = list2.get(i30);
                if (!d0Var.j()) {
                    if (d0Var.d() < O) {
                        z19 = true;
                    } else {
                        z19 = z21;
                    }
                    if (z19 != this.C) {
                        c10 = 65535;
                    } else {
                        c10 = 1;
                    }
                    View view = d0Var.f5531a;
                    if (c10 == 65535) {
                        i31 += this.f5442z.c(view);
                    } else {
                        i32 += this.f5442z.c(view);
                    }
                }
                i30++;
                z21 = false;
            }
            this.f5441y.f5461k = list2;
            if (i31 > 0) {
                u1(RecyclerView.n.O(h1()), i15);
                c cVar13 = this.f5441y;
                cVar13.h = i31;
                r42 = 0;
                cVar13.f5454c = 0;
                cVar13.a(null);
                V0(uVar, this.f5441y, a0Var, false);
            } else {
                r42 = 0;
            }
            if (i32 > 0) {
                t1(RecyclerView.n.O(g1()), i14);
                c cVar14 = this.f5441y;
                cVar14.h = i32;
                cVar14.f5454c = r42;
                list = null;
                cVar14.a(null);
                V0(uVar, this.f5441y, a0Var, r42);
            } else {
                list = null;
            }
            this.f5441y.f5461k = list;
        }
        if (!a0Var.f5514g) {
            w wVar = this.f5442z;
            wVar.f5830b = wVar.l();
        } else {
            aVar.d();
        }
        this.A = this.D;
    }

    public final void n1() {
        if (this.f5440x != 1 && i1()) {
            this.C = !this.B;
        } else {
            this.C = this.B;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean o() {
        if (this.f5440x == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public void o0(RecyclerView.a0 a0Var) {
        this.H = null;
        this.F = -1;
        this.G = Integer.MIN_VALUE;
        this.I.d();
    }

    public final int o1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        int i11;
        if (H() == 0 || i10 == 0) {
            return 0;
        }
        U0();
        this.f5441y.f5452a = true;
        if (i10 > 0) {
            i11 = 1;
        } else {
            i11 = -1;
        }
        int abs = Math.abs(i10);
        s1(i11, abs, true, a0Var);
        c cVar = this.f5441y;
        int V0 = V0(uVar, cVar, a0Var, false) + cVar.f5458g;
        if (V0 < 0) {
            return 0;
        }
        if (abs > V0) {
            i10 = i11 * V0;
        }
        this.f5442z.p(-i10);
        this.f5441y.f5460j = i10;
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public boolean p() {
        if (this.f5440x == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.H = dVar;
            if (this.F != -1) {
                dVar.f5463a = -1;
            }
            z0();
        }
    }

    public final void p1(int i10, int i11) {
        this.F = i10;
        this.G = i11;
        d dVar = this.H;
        if (dVar != null) {
            dVar.f5463a = -1;
        }
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable q0() {
        d dVar = this.H;
        if (dVar != null) {
            return new d(dVar);
        }
        d dVar2 = new d();
        if (H() > 0) {
            U0();
            boolean z10 = this.A ^ this.C;
            dVar2.f5465c = z10;
            if (z10) {
                View g12 = g1();
                dVar2.f5464b = this.f5442z.g() - this.f5442z.b(g12);
                dVar2.f5463a = RecyclerView.n.O(g12);
            } else {
                View h12 = h1();
                dVar2.f5463a = RecyclerView.n.O(h12);
                dVar2.f5464b = this.f5442z.e(h12) - this.f5442z.k();
            }
        } else {
            dVar2.f5463a = -1;
        }
        return dVar2;
    }

    public final void q1(int i10) {
        if (i10 != 0 && i10 != 1) {
            throw new IllegalArgumentException(ag.x.f("invalid orientation:", i10));
        }
        m(null);
        if (i10 != this.f5440x || this.f5442z == null) {
            w a10 = w.a(i10, this);
            this.f5442z = a10;
            this.I.f5443a = a10;
            this.f5440x = i10;
            z0();
        }
    }

    public void r1(boolean z10) {
        m(null);
        if (this.D == z10) {
            return;
        }
        this.D = z10;
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void s(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.n.c cVar) {
        int i12;
        if (this.f5440x != 0) {
            i10 = i11;
        }
        if (H() != 0 && i10 != 0) {
            U0();
            if (i10 > 0) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            s1(i12, Math.abs(i10), true, a0Var);
            P0(a0Var, this.f5441y, cVar);
        }
    }

    public final void s1(int i10, int i11, boolean z10, RecyclerView.a0 a0Var) {
        boolean z11;
        int i12;
        int k10;
        c cVar = this.f5441y;
        int i13 = 1;
        boolean z12 = false;
        if (this.f5442z.i() == 0 && this.f5442z.f() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        cVar.f5462l = z11;
        this.f5441y.f5457f = i10;
        int[] iArr = this.L;
        iArr[0] = 0;
        iArr[1] = 0;
        O0(a0Var, iArr);
        int max = Math.max(0, iArr[0]);
        int max2 = Math.max(0, iArr[1]);
        if (i10 == 1) {
            z12 = true;
        }
        c cVar2 = this.f5441y;
        if (z12) {
            i12 = max2;
        } else {
            i12 = max;
        }
        cVar2.h = i12;
        if (!z12) {
            max = max2;
        }
        cVar2.f5459i = max;
        if (z12) {
            cVar2.h = this.f5442z.h() + i12;
            View g12 = g1();
            c cVar3 = this.f5441y;
            if (this.C) {
                i13 = -1;
            }
            cVar3.f5456e = i13;
            int O = RecyclerView.n.O(g12);
            c cVar4 = this.f5441y;
            cVar3.f5455d = O + cVar4.f5456e;
            cVar4.f5453b = this.f5442z.b(g12);
            k10 = this.f5442z.b(g12) - this.f5442z.g();
        } else {
            View h12 = h1();
            c cVar5 = this.f5441y;
            cVar5.h = this.f5442z.k() + cVar5.h;
            c cVar6 = this.f5441y;
            if (!this.C) {
                i13 = -1;
            }
            cVar6.f5456e = i13;
            int O2 = RecyclerView.n.O(h12);
            c cVar7 = this.f5441y;
            cVar6.f5455d = O2 + cVar7.f5456e;
            cVar7.f5453b = this.f5442z.e(h12);
            k10 = (-this.f5442z.e(h12)) + this.f5442z.k();
        }
        c cVar8 = this.f5441y;
        cVar8.f5454c = i11;
        if (z10) {
            cVar8.f5454c = i11 - k10;
        }
        cVar8.f5458g = k10;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(int i10, RecyclerView.n.c cVar) {
        boolean z10;
        int i11;
        int i12;
        boolean z11;
        d dVar = this.H;
        int i13 = 1;
        if (dVar != null) {
            i11 = dVar.f5463a;
            if (i11 >= 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                z10 = dVar.f5465c;
                if (z10) {
                    i13 = -1;
                }
                for (i12 = 0; i12 < this.K && i11 >= 0 && i11 < i10; i12++) {
                    ((p.b) cVar).a(i11, 0);
                    i11 += i13;
                }
                return;
            }
        }
        n1();
        z10 = this.C;
        i11 = this.F;
        if (i11 == -1) {
            i11 = z10 ? i10 - 1 : 0;
        }
        if (z10) {
        }
        while (i12 < this.K) {
            ((p.b) cVar).a(i11, 0);
            i11 += i13;
        }
    }

    public final void t1(int i10, int i11) {
        int i12;
        this.f5441y.f5454c = this.f5442z.g() - i11;
        c cVar = this.f5441y;
        if (this.C) {
            i12 = -1;
        } else {
            i12 = 1;
        }
        cVar.f5456e = i12;
        cVar.f5455d = i10;
        cVar.f5457f = 1;
        cVar.f5453b = i11;
        cVar.f5458g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int u(RecyclerView.a0 a0Var) {
        return Q0(a0Var);
    }

    public final void u1(int i10, int i11) {
        int i12;
        this.f5441y.f5454c = i11 - this.f5442z.k();
        c cVar = this.f5441y;
        cVar.f5455d = i10;
        if (this.C) {
            i12 = 1;
        } else {
            i12 = -1;
        }
        cVar.f5456e = i12;
        cVar.f5457f = -1;
        cVar.f5453b = i11;
        cVar.f5458g = Integer.MIN_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public int v(RecyclerView.a0 a0Var) {
        return R0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public int w(RecyclerView.a0 a0Var) {
        return S0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(RecyclerView.a0 a0Var) {
        return Q0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public int y(RecyclerView.a0 a0Var) {
        return R0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public int z(RecyclerView.a0 a0Var) {
        return S0(a0Var);
    }

    public LinearLayoutManager(int i10) {
        this.f5440x = 1;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = true;
        this.F = -1;
        this.G = Integer.MIN_VALUE;
        this.H = null;
        this.I = new a();
        this.J = new b();
        this.K = 2;
        this.L = new int[2];
        q1(i10);
        m(null);
        if (this.B) {
            this.B = false;
            z0();
        }
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f5440x = 1;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = true;
        this.F = -1;
        this.G = Integer.MIN_VALUE;
        this.H = null;
        this.I = new a();
        this.J = new b();
        this.K = 2;
        this.L = new int[2];
        RecyclerView.n.d P = RecyclerView.n.P(context, attributeSet, i10, i11);
        q1(P.f5578a);
        boolean z10 = P.f5580c;
        m(null);
        if (z10 != this.B) {
            this.B = z10;
            z0();
        }
        r1(P.f5581d);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void b0(RecyclerView recyclerView) {
    }

    public void k1(RecyclerView.u uVar, RecyclerView.a0 a0Var, a aVar, int i10) {
    }
}
