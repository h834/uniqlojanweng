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
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.WeakHashMap;
import v0.e0;
import v0.p0;

/* loaded from: classes.dex */
public class StaggeredGridLayoutManager extends RecyclerView.n implements RecyclerView.z.b {

    @NonNull
    public w A;
    public int B;
    public int C;

    @NonNull
    public final q D;
    public boolean E;
    public BitSet G;
    public final d J;
    public final int K;
    public boolean L;
    public boolean M;
    public e N;
    public final Rect O;
    public final b P;
    public final boolean Q;
    public int[] R;
    public final a S;

    /* renamed from: x, reason: collision with root package name */
    public int f5615x;

    /* renamed from: y, reason: collision with root package name */
    public f[] f5616y;

    /* renamed from: z, reason: collision with root package name */
    @NonNull
    public w f5617z;
    public boolean F = false;
    public int H = -1;
    public int I = Integer.MIN_VALUE;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            StaggeredGridLayoutManager.this.P0();
        }
    }

    /* loaded from: classes.dex */
    public class b {

        /* renamed from: a, reason: collision with root package name */
        public int f5619a;

        /* renamed from: b, reason: collision with root package name */
        public int f5620b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f5621c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f5622d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f5623e;

        /* renamed from: f, reason: collision with root package name */
        public int[] f5624f;

        public b() {
            a();
        }

        public final void a() {
            this.f5619a = -1;
            this.f5620b = Integer.MIN_VALUE;
            this.f5621c = false;
            this.f5622d = false;
            this.f5623e = false;
            int[] iArr = this.f5624f;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class c extends RecyclerView.o {

        /* renamed from: e, reason: collision with root package name */
        public f f5626e;

        public c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public c(int i10, int i11) {
            super(i10, i11);
        }

        public c(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
        }

        public c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* loaded from: classes.dex */
    public static class e implements Parcelable {
        public static final Parcelable.Creator<e> CREATOR = new a();

        /* renamed from: a, reason: collision with root package name */
        public int f5633a;

        /* renamed from: b, reason: collision with root package name */
        public int f5634b;

        /* renamed from: c, reason: collision with root package name */
        public int f5635c;

        /* renamed from: d, reason: collision with root package name */
        public int[] f5636d;

        /* renamed from: e, reason: collision with root package name */
        public int f5637e;

        /* renamed from: f, reason: collision with root package name */
        public int[] f5638f;

        /* renamed from: i, reason: collision with root package name */
        public List<d.a> f5639i;

        /* renamed from: p, reason: collision with root package name */
        public boolean f5640p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f5641q;

        /* renamed from: r, reason: collision with root package name */
        public boolean f5642r;

        /* loaded from: classes.dex */
        public class a implements Parcelable.Creator<e> {
            @Override // android.os.Parcelable.Creator
            public final e createFromParcel(Parcel parcel) {
                return new e(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final e[] newArray(int i10) {
                return new e[i10];
            }
        }

        public e() {
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.f5633a);
            parcel.writeInt(this.f5634b);
            parcel.writeInt(this.f5635c);
            if (this.f5635c > 0) {
                parcel.writeIntArray(this.f5636d);
            }
            parcel.writeInt(this.f5637e);
            if (this.f5637e > 0) {
                parcel.writeIntArray(this.f5638f);
            }
            parcel.writeInt(this.f5640p ? 1 : 0);
            parcel.writeInt(this.f5641q ? 1 : 0);
            parcel.writeInt(this.f5642r ? 1 : 0);
            parcel.writeList(this.f5639i);
        }

        public e(Parcel parcel) {
            this.f5633a = parcel.readInt();
            this.f5634b = parcel.readInt();
            int readInt = parcel.readInt();
            this.f5635c = readInt;
            if (readInt > 0) {
                int[] iArr = new int[readInt];
                this.f5636d = iArr;
                parcel.readIntArray(iArr);
            }
            int readInt2 = parcel.readInt();
            this.f5637e = readInt2;
            if (readInt2 > 0) {
                int[] iArr2 = new int[readInt2];
                this.f5638f = iArr2;
                parcel.readIntArray(iArr2);
            }
            this.f5640p = parcel.readInt() == 1;
            this.f5641q = parcel.readInt() == 1;
            this.f5642r = parcel.readInt() == 1;
            this.f5639i = parcel.readArrayList(d.a.class.getClassLoader());
        }

        public e(e eVar) {
            this.f5635c = eVar.f5635c;
            this.f5633a = eVar.f5633a;
            this.f5634b = eVar.f5634b;
            this.f5636d = eVar.f5636d;
            this.f5637e = eVar.f5637e;
            this.f5638f = eVar.f5638f;
            this.f5640p = eVar.f5640p;
            this.f5641q = eVar.f5641q;
            this.f5642r = eVar.f5642r;
            this.f5639i = eVar.f5639i;
        }
    }

    /* loaded from: classes.dex */
    public class f {

        /* renamed from: a, reason: collision with root package name */
        public final ArrayList<View> f5643a = new ArrayList<>();

        /* renamed from: b, reason: collision with root package name */
        public int f5644b = Integer.MIN_VALUE;

        /* renamed from: c, reason: collision with root package name */
        public int f5645c = Integer.MIN_VALUE;

        /* renamed from: d, reason: collision with root package name */
        public int f5646d = 0;

        /* renamed from: e, reason: collision with root package name */
        public final int f5647e;

        public f(int i10) {
            this.f5647e = i10;
        }

        public static c h(View view) {
            return (c) view.getLayoutParams();
        }

        public final void a() {
            View view = this.f5643a.get(r0.size() - 1);
            c h = h(view);
            this.f5645c = StaggeredGridLayoutManager.this.f5617z.b(view);
            h.getClass();
        }

        public final void b() {
            this.f5643a.clear();
            this.f5644b = Integer.MIN_VALUE;
            this.f5645c = Integer.MIN_VALUE;
            this.f5646d = 0;
        }

        public final int c() {
            boolean z10 = StaggeredGridLayoutManager.this.E;
            ArrayList<View> arrayList = this.f5643a;
            if (z10) {
                return e(arrayList.size() - 1, -1);
            }
            return e(0, arrayList.size());
        }

        public final int d() {
            boolean z10 = StaggeredGridLayoutManager.this.E;
            ArrayList<View> arrayList = this.f5643a;
            if (z10) {
                return e(0, arrayList.size());
            }
            return e(arrayList.size() - 1, -1);
        }

        public final int e(int i10, int i11) {
            int i12;
            boolean z10;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            int k10 = staggeredGridLayoutManager.f5617z.k();
            int g4 = staggeredGridLayoutManager.f5617z.g();
            if (i11 > i10) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            while (i10 != i11) {
                View view = this.f5643a.get(i10);
                int e10 = staggeredGridLayoutManager.f5617z.e(view);
                int b9 = staggeredGridLayoutManager.f5617z.b(view);
                boolean z11 = false;
                if (e10 <= g4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (b9 >= k10) {
                    z11 = true;
                }
                if (z10 && z11 && (e10 < k10 || b9 > g4)) {
                    return RecyclerView.n.O(view);
                }
                i10 += i12;
            }
            return -1;
        }

        public final int f(int i10) {
            int i11 = this.f5645c;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            if (this.f5643a.size() == 0) {
                return i10;
            }
            a();
            return this.f5645c;
        }

        public final View g(int i10, int i11) {
            ArrayList<View> arrayList = this.f5643a;
            StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
            View view = null;
            if (i11 == -1) {
                int size = arrayList.size();
                int i12 = 0;
                while (i12 < size) {
                    View view2 = arrayList.get(i12);
                    if ((staggeredGridLayoutManager.E && RecyclerView.n.O(view2) <= i10) || ((!staggeredGridLayoutManager.E && RecyclerView.n.O(view2) >= i10) || !view2.hasFocusable())) {
                        break;
                    }
                    i12++;
                    view = view2;
                }
            } else {
                int size2 = arrayList.size() - 1;
                while (size2 >= 0) {
                    View view3 = arrayList.get(size2);
                    if ((staggeredGridLayoutManager.E && RecyclerView.n.O(view3) >= i10) || ((!staggeredGridLayoutManager.E && RecyclerView.n.O(view3) <= i10) || !view3.hasFocusable())) {
                        break;
                    }
                    size2--;
                    view = view3;
                }
            }
            return view;
        }

        public final int i(int i10) {
            int i11 = this.f5644b;
            if (i11 != Integer.MIN_VALUE) {
                return i11;
            }
            ArrayList<View> arrayList = this.f5643a;
            if (arrayList.size() == 0) {
                return i10;
            }
            View view = arrayList.get(0);
            c h = h(view);
            this.f5644b = StaggeredGridLayoutManager.this.f5617z.e(view);
            h.getClass();
            return this.f5644b;
        }
    }

    public StaggeredGridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        this.f5615x = -1;
        this.E = false;
        d dVar = new d();
        this.J = dVar;
        this.K = 2;
        this.O = new Rect();
        this.P = new b();
        this.Q = true;
        this.S = new a();
        RecyclerView.n.d P = RecyclerView.n.P(context, attributeSet, i10, i11);
        int i12 = P.f5578a;
        if (i12 != 0 && i12 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        m(null);
        if (i12 != this.B) {
            this.B = i12;
            w wVar = this.f5617z;
            this.f5617z = this.A;
            this.A = wVar;
            z0();
        }
        int i13 = P.f5579b;
        m(null);
        if (i13 != this.f5615x) {
            dVar.a();
            z0();
            this.f5615x = i13;
            this.G = new BitSet(this.f5615x);
            this.f5616y = new f[this.f5615x];
            for (int i14 = 0; i14 < this.f5615x; i14++) {
                this.f5616y[i14] = new f(i14);
            }
            z0();
        }
        boolean z10 = P.f5580c;
        m(null);
        e eVar = this.N;
        if (eVar != null && eVar.f5640p != z10) {
            eVar.f5640p = z10;
        }
        this.E = z10;
        z0();
        this.D = new q();
        this.f5617z = w.a(this.B, this);
        this.A = w.a(1 - this.B, this);
    }

    public static int r1(int i10, int i11, int i12) {
        if (i11 == 0 && i12 == 0) {
            return i10;
        }
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != Integer.MIN_VALUE && mode != 1073741824) {
            return i10;
        }
        return View.MeasureSpec.makeMeasureSpec(Math.max(0, (View.MeasureSpec.getSize(i10) - i11) - i12), mode);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int A0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        return n1(i10, uVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void B0(int i10) {
        e eVar = this.N;
        if (eVar != null && eVar.f5633a != i10) {
            eVar.f5636d = null;
            eVar.f5635c = 0;
            eVar.f5633a = -1;
            eVar.f5634b = -1;
        }
        this.H = i10;
        this.I = Integer.MIN_VALUE;
        z0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o C() {
        if (this.B == 0) {
            return new c(-2, -1);
        }
        return new c(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int C0(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        return n1(i10, uVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o D(Context context, AttributeSet attributeSet) {
        return new c(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final RecyclerView.o E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new c((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new c(layoutParams);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void F0(Rect rect, int i10, int i11) {
        int r10;
        int r11;
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (this.B == 1) {
            int height = rect.height() + paddingBottom;
            RecyclerView recyclerView = this.f5563b;
            WeakHashMap<View, p0> weakHashMap = v0.e0.f32846a;
            r11 = RecyclerView.n.r(i11, height, e0.d.d(recyclerView));
            r10 = RecyclerView.n.r(i10, (this.C * this.f5615x) + paddingRight, e0.d.e(this.f5563b));
        } else {
            int width = rect.width() + paddingRight;
            RecyclerView recyclerView2 = this.f5563b;
            WeakHashMap<View, p0> weakHashMap2 = v0.e0.f32846a;
            r10 = RecyclerView.n.r(i10, width, e0.d.e(recyclerView2));
            r11 = RecyclerView.n.r(i11, (this.C * this.f5615x) + paddingBottom, e0.d.d(this.f5563b));
        }
        this.f5563b.setMeasuredDimension(r10, r11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void L0(RecyclerView recyclerView, int i10) {
        r rVar = new r(recyclerView.getContext());
        rVar.f5601a = i10;
        M0(rVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean N0() {
        if (this.N == null) {
            return true;
        }
        return false;
    }

    public final int O0(int i10) {
        boolean z10;
        if (H() == 0) {
            if (!this.F) {
                return -1;
            }
            return 1;
        }
        if (i10 < Y0()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 != this.F) {
            return -1;
        }
        return 1;
    }

    public final boolean P0() {
        int Y0;
        if (H() != 0 && this.K != 0 && this.f5568i) {
            if (this.F) {
                Y0 = Z0();
                Y0();
            } else {
                Y0 = Y0();
                Z0();
            }
            if (Y0 == 0 && d1() != null) {
                this.J.a();
                this.f5567f = true;
                z0();
                return true;
            }
        }
        return false;
    }

    public final int Q0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        w wVar = this.f5617z;
        boolean z10 = this.Q;
        return b0.a(a0Var, wVar, V0(!z10), U0(!z10), this, this.Q);
    }

    public final int R0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        w wVar = this.f5617z;
        boolean z10 = this.Q;
        return b0.b(a0Var, wVar, V0(!z10), U0(!z10), this, this.Q, this.F);
    }

    public final int S0(RecyclerView.a0 a0Var) {
        if (H() == 0) {
            return 0;
        }
        w wVar = this.f5617z;
        boolean z10 = this.Q;
        return b0.c(a0Var, wVar, V0(!z10), U0(!z10), this, this.Q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v19 */
    public final int T0(RecyclerView.u uVar, q qVar, RecyclerView.a0 a0Var) {
        int i10;
        int k10;
        int i11;
        int a12;
        int i12;
        int i13;
        f fVar;
        ?? r82;
        int i14;
        int c10;
        int k11;
        int c11;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19 = 0;
        int i20 = 1;
        this.G.set(0, this.f5615x, true);
        q qVar2 = this.D;
        if (qVar2.f5819i) {
            if (qVar.f5816e == 1) {
                i10 = a.e.API_PRIORITY_OTHER;
            } else {
                i10 = Integer.MIN_VALUE;
            }
        } else if (qVar.f5816e == 1) {
            i10 = qVar.f5818g + qVar.f5813b;
        } else {
            i10 = qVar.f5817f - qVar.f5813b;
        }
        int i21 = qVar.f5816e;
        for (int i22 = 0; i22 < this.f5615x; i22++) {
            if (!this.f5616y[i22].f5643a.isEmpty()) {
                q1(this.f5616y[i22], i21, i10);
            }
        }
        if (this.F) {
            k10 = this.f5617z.g();
        } else {
            k10 = this.f5617z.k();
        }
        boolean z10 = false;
        while (true) {
            int i23 = qVar.f5814c;
            if (i23 >= 0 && i23 < a0Var.b()) {
                i11 = i20;
            } else {
                i11 = i19;
            }
            if (i11 == 0 || (!qVar2.f5819i && this.G.isEmpty())) {
                break;
            }
            View d5 = uVar.d(qVar.f5814c);
            qVar.f5814c += qVar.f5815d;
            c cVar = (c) d5.getLayoutParams();
            int a10 = cVar.a();
            d dVar = this.J;
            int[] iArr = dVar.f5627a;
            if (iArr != null && a10 < iArr.length) {
                i12 = iArr[a10];
            } else {
                i12 = -1;
            }
            if (i12 == -1) {
                i13 = i20;
            } else {
                i13 = i19;
            }
            if (i13 != 0) {
                if (h1(qVar.f5816e)) {
                    i18 = this.f5615x - i20;
                    i17 = -1;
                    i16 = -1;
                } else {
                    i16 = i20;
                    i17 = this.f5615x;
                    i18 = i19;
                }
                f fVar2 = null;
                if (qVar.f5816e == i20) {
                    int k12 = this.f5617z.k();
                    int i24 = a.e.API_PRIORITY_OTHER;
                    while (i18 != i17) {
                        f fVar3 = this.f5616y[i18];
                        int f10 = fVar3.f(k12);
                        if (f10 < i24) {
                            i24 = f10;
                            fVar2 = fVar3;
                        }
                        i18 += i16;
                    }
                } else {
                    int g4 = this.f5617z.g();
                    int i25 = Integer.MIN_VALUE;
                    while (i18 != i17) {
                        f fVar4 = this.f5616y[i18];
                        int i26 = fVar4.i(g4);
                        if (i26 > i25) {
                            fVar2 = fVar4;
                            i25 = i26;
                        }
                        i18 += i16;
                    }
                }
                fVar = fVar2;
                dVar.b(a10);
                dVar.f5627a[a10] = fVar.f5647e;
            } else {
                fVar = this.f5616y[i12];
            }
            cVar.f5626e = fVar;
            if (qVar.f5816e == 1) {
                r82 = 0;
                l(-1, d5, false);
            } else {
                r82 = 0;
                l(0, d5, false);
            }
            if (this.B == 1) {
                f1(d5, RecyclerView.n.I(r82, this.C, this.f5573t, r82, ((ViewGroup.MarginLayoutParams) cVar).width), RecyclerView.n.I(true, this.f5575w, this.u, getPaddingBottom() + getPaddingTop(), ((ViewGroup.MarginLayoutParams) cVar).height), r82);
            } else {
                f1(d5, RecyclerView.n.I(true, this.f5574v, this.f5573t, getPaddingRight() + getPaddingLeft(), ((ViewGroup.MarginLayoutParams) cVar).width), RecyclerView.n.I(false, this.C, this.u, 0, ((ViewGroup.MarginLayoutParams) cVar).height), false);
            }
            if (qVar.f5816e == 1) {
                c10 = fVar.f(k10);
                i14 = this.f5617z.c(d5) + c10;
            } else {
                i14 = fVar.i(k10);
                c10 = i14 - this.f5617z.c(d5);
            }
            if (qVar.f5816e == 1) {
                f fVar5 = cVar.f5626e;
                fVar5.getClass();
                c cVar2 = (c) d5.getLayoutParams();
                cVar2.f5626e = fVar5;
                ArrayList<View> arrayList = fVar5.f5643a;
                arrayList.add(d5);
                fVar5.f5645c = Integer.MIN_VALUE;
                if (arrayList.size() == 1) {
                    fVar5.f5644b = Integer.MIN_VALUE;
                }
                if (cVar2.c() || cVar2.b()) {
                    fVar5.f5646d = StaggeredGridLayoutManager.this.f5617z.c(d5) + fVar5.f5646d;
                }
            } else {
                f fVar6 = cVar.f5626e;
                fVar6.getClass();
                c cVar3 = (c) d5.getLayoutParams();
                cVar3.f5626e = fVar6;
                ArrayList<View> arrayList2 = fVar6.f5643a;
                arrayList2.add(0, d5);
                fVar6.f5644b = Integer.MIN_VALUE;
                if (arrayList2.size() == 1) {
                    fVar6.f5645c = Integer.MIN_VALUE;
                }
                if (cVar3.c() || cVar3.b()) {
                    fVar6.f5646d = StaggeredGridLayoutManager.this.f5617z.c(d5) + fVar6.f5646d;
                }
            }
            if (e1() && this.B == 1) {
                c11 = this.A.g() - (((this.f5615x - 1) - fVar.f5647e) * this.C);
                k11 = c11 - this.A.c(d5);
            } else {
                k11 = this.A.k() + (fVar.f5647e * this.C);
                c11 = this.A.c(d5) + k11;
            }
            if (this.B == 1) {
                RecyclerView.n.W(d5, k11, c10, c11, i14);
            } else {
                RecyclerView.n.W(d5, c10, k11, i14, c11);
            }
            q1(fVar, qVar2.f5816e, i10);
            j1(uVar, qVar2);
            if (qVar2.h && d5.hasFocusable()) {
                i15 = 0;
                this.G.set(fVar.f5647e, false);
            } else {
                i15 = 0;
            }
            i19 = i15;
            i20 = 1;
            z10 = true;
        }
        int i27 = i19;
        if (!z10) {
            j1(uVar, qVar2);
        }
        if (qVar2.f5816e == -1) {
            a12 = this.f5617z.k() - b1(this.f5617z.k());
        } else {
            a12 = a1(this.f5617z.g()) - this.f5617z.g();
        }
        if (a12 > 0) {
            return Math.min(qVar.f5813b, a12);
        }
        return i27;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean U() {
        if (this.K != 0) {
            return true;
        }
        return false;
    }

    public final View U0(boolean z10) {
        int k10 = this.f5617z.k();
        int g4 = this.f5617z.g();
        View view = null;
        for (int H = H() - 1; H >= 0; H--) {
            View G = G(H);
            int e10 = this.f5617z.e(G);
            int b9 = this.f5617z.b(G);
            if (b9 > k10 && e10 < g4) {
                if (b9 > g4 && z10) {
                    if (view == null) {
                        view = G;
                    }
                } else {
                    return G;
                }
            }
        }
        return view;
    }

    public final View V0(boolean z10) {
        int k10 = this.f5617z.k();
        int g4 = this.f5617z.g();
        int H = H();
        View view = null;
        for (int i10 = 0; i10 < H; i10++) {
            View G = G(i10);
            int e10 = this.f5617z.e(G);
            if (this.f5617z.b(G) > k10 && e10 < g4) {
                if (e10 < k10 && z10) {
                    if (view == null) {
                        view = G;
                    }
                } else {
                    return G;
                }
            }
        }
        return view;
    }

    public final void W0(RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        int g4;
        int a12 = a1(Integer.MIN_VALUE);
        if (a12 != Integer.MIN_VALUE && (g4 = this.f5617z.g() - a12) > 0) {
            int i10 = g4 - (-n1(-g4, uVar, a0Var));
            if (z10 && i10 > 0) {
                this.f5617z.p(i10);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void X(int i10) {
        super.X(i10);
        for (int i11 = 0; i11 < this.f5615x; i11++) {
            f fVar = this.f5616y[i11];
            int i12 = fVar.f5644b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f5644b = i12 + i10;
            }
            int i13 = fVar.f5645c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f5645c = i13 + i10;
            }
        }
    }

    public final void X0(RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        int k10;
        int b12 = b1(a.e.API_PRIORITY_OTHER);
        if (b12 != Integer.MAX_VALUE && (k10 = b12 - this.f5617z.k()) > 0) {
            int n12 = k10 - n1(k10, uVar, a0Var);
            if (z10 && n12 > 0) {
                this.f5617z.p(-n12);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void Y(int i10) {
        super.Y(i10);
        for (int i11 = 0; i11 < this.f5615x; i11++) {
            f fVar = this.f5616y[i11];
            int i12 = fVar.f5644b;
            if (i12 != Integer.MIN_VALUE) {
                fVar.f5644b = i12 + i10;
            }
            int i13 = fVar.f5645c;
            if (i13 != Integer.MIN_VALUE) {
                fVar.f5645c = i13 + i10;
            }
        }
    }

    public final int Y0() {
        if (H() == 0) {
            return 0;
        }
        return RecyclerView.n.O(G(0));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void Z() {
        this.J.a();
        for (int i10 = 0; i10 < this.f5615x; i10++) {
            this.f5616y[i10].b();
        }
    }

    public final int Z0() {
        int H = H();
        if (H == 0) {
            return 0;
        }
        return RecyclerView.n.O(G(H - 1));
    }

    public final int a1(int i10) {
        int f10 = this.f5616y[0].f(i10);
        for (int i11 = 1; i11 < this.f5615x; i11++) {
            int f11 = this.f5616y[i11].f(i10);
            if (f11 > f10) {
                f10 = f11;
            }
        }
        return f10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public final PointF b(int i10) {
        int O0 = O0(i10);
        PointF pointF = new PointF();
        if (O0 == 0) {
            return null;
        }
        if (this.B == 0) {
            pointF.x = O0;
            pointF.y = 0.0f;
        } else {
            pointF.x = 0.0f;
            pointF.y = O0;
        }
        return pointF;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void b0(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f5563b;
        if (recyclerView2 != null) {
            recyclerView2.removeCallbacks(this.S);
        }
        for (int i10 = 0; i10 < this.f5615x; i10++) {
            this.f5616y[i10].b();
        }
        recyclerView.requestLayout();
    }

    public final int b1(int i10) {
        int i11 = this.f5616y[0].i(i10);
        for (int i12 = 1; i12 < this.f5615x; i12++) {
            int i13 = this.f5616y[i12].i(i10);
            if (i13 < i11) {
                i11 = i13;
            }
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x004a, code lost:
    
        if (r8.B == 1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x004f, code lost:
    
        if (r8.B == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x005d, code lost:
    
        if (e1() == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0069, code lost:
    
        if (e1() == false) goto L54;
     */
    @Override // androidx.recyclerview.widget.RecyclerView.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View c0(View view, int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        View C;
        int i11;
        int Y0;
        boolean z10;
        boolean z11;
        int d5;
        int d10;
        int d11;
        if (H() == 0) {
            return null;
        }
        RecyclerView recyclerView = this.f5563b;
        if (recyclerView == null || (C = recyclerView.C(view)) == null || this.f5562a.j(C)) {
            C = null;
        }
        if (C == null) {
            return null;
        }
        m1();
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 17) {
                    if (i10 != 33) {
                        if (i10 == 66) {
                        }
                    }
                    i11 = Integer.MIN_VALUE;
                }
            } else {
                if (this.B != 1) {
                }
                i11 = 1;
            }
        } else {
            if (this.B != 1) {
            }
            i11 = -1;
        }
        if (i11 == Integer.MIN_VALUE) {
            return null;
        }
        c cVar = (c) C.getLayoutParams();
        cVar.getClass();
        f fVar = cVar.f5626e;
        if (i11 == 1) {
            Y0 = Z0();
        } else {
            Y0 = Y0();
        }
        p1(Y0, a0Var);
        o1(i11);
        q qVar = this.D;
        qVar.f5814c = qVar.f5815d + Y0;
        qVar.f5813b = (int) (this.f5617z.l() * 0.33333334f);
        qVar.h = true;
        qVar.f5812a = false;
        T0(uVar, qVar, a0Var);
        this.L = this.F;
        View g4 = fVar.g(Y0, i11);
        if (g4 != null && g4 != C) {
            return g4;
        }
        if (h1(i11)) {
            for (int i12 = this.f5615x - 1; i12 >= 0; i12--) {
                View g10 = this.f5616y[i12].g(Y0, i11);
                if (g10 != null && g10 != C) {
                    return g10;
                }
            }
        } else {
            for (int i13 = 0; i13 < this.f5615x; i13++) {
                View g11 = this.f5616y[i13].g(Y0, i11);
                if (g11 != null && g11 != C) {
                    return g11;
                }
            }
        }
        boolean z12 = !this.E;
        if (i11 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z12 == z10) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            d5 = fVar.c();
        } else {
            d5 = fVar.d();
        }
        View B = B(d5);
        if (B != null && B != C) {
            return B;
        }
        if (h1(i11)) {
            for (int i14 = this.f5615x - 1; i14 >= 0; i14--) {
                if (i14 != fVar.f5647e) {
                    if (z11) {
                        d11 = this.f5616y[i14].c();
                    } else {
                        d11 = this.f5616y[i14].d();
                    }
                    View B2 = B(d11);
                    if (B2 != null && B2 != C) {
                        return B2;
                    }
                }
            }
        } else {
            for (int i15 = 0; i15 < this.f5615x; i15++) {
                if (z11) {
                    d10 = this.f5616y[i15].c();
                } else {
                    d10 = this.f5616y[i15].d();
                }
                View B3 = B(d10);
                if (B3 != null && B3 != C) {
                    return B3;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c1(int i10, int i11, int i12) {
        int Y0;
        int i13;
        int i14;
        int Z0;
        if (this.F) {
            Y0 = Z0();
        } else {
            Y0 = Y0();
        }
        if (i12 == 8) {
            if (i10 < i11) {
                i13 = i11 + 1;
            } else {
                i13 = i10 + 1;
                i14 = i11;
                d dVar = this.J;
                dVar.c(i14);
                if (i12 == 1) {
                    if (i12 != 2) {
                        if (i12 == 8) {
                            dVar.e(i10, 1);
                            dVar.d(i11, 1);
                        }
                    } else {
                        dVar.e(i10, i11);
                    }
                } else {
                    dVar.d(i10, i11);
                }
                if (i13 > Y0) {
                    return;
                }
                if (this.F) {
                    Z0 = Y0();
                } else {
                    Z0 = Z0();
                }
                if (i14 <= Z0) {
                    z0();
                    return;
                }
                return;
            }
        } else {
            i13 = i10 + i11;
        }
        i14 = i10;
        d dVar2 = this.J;
        dVar2.c(i14);
        if (i12 == 1) {
        }
        if (i13 > Y0) {
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void d0(AccessibilityEvent accessibilityEvent) {
        super.d0(accessibilityEvent);
        if (H() > 0) {
            View V0 = V0(false);
            View U0 = U0(false);
            if (V0 != null && U0 != null) {
                int O = RecyclerView.n.O(V0);
                int O2 = RecyclerView.n.O(U0);
                if (O < O2) {
                    accessibilityEvent.setFromIndex(O);
                    accessibilityEvent.setToIndex(O2);
                } else {
                    accessibilityEvent.setFromIndex(O2);
                    accessibilityEvent.setToIndex(O);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d1, code lost:
    
        if (r10 == r11) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e7, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e5, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00e3, code lost:
    
        if (r10 == r11) goto L51;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final View d1() {
        char c10;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int H = H() - 1;
        BitSet bitSet = new BitSet(this.f5615x);
        bitSet.set(0, this.f5615x, true);
        int i11 = -1;
        if (this.B == 1 && e1()) {
            c10 = 1;
        } else {
            c10 = 65535;
        }
        if (this.F) {
            i10 = -1;
        } else {
            i10 = H + 1;
            H = 0;
        }
        if (H < i10) {
            i11 = 1;
        }
        while (H != i10) {
            View G = G(H);
            c cVar = (c) G.getLayoutParams();
            if (bitSet.get(cVar.f5626e.f5647e)) {
                f fVar = cVar.f5626e;
                if (this.F) {
                    int i12 = fVar.f5645c;
                    if (i12 == Integer.MIN_VALUE) {
                        fVar.a();
                        i12 = fVar.f5645c;
                    }
                    if (i12 < this.f5617z.g()) {
                        ArrayList<View> arrayList = fVar.f5643a;
                        f.h(arrayList.get(arrayList.size() - 1)).getClass();
                        z13 = true;
                    }
                    z13 = false;
                } else {
                    int i13 = fVar.f5644b;
                    if (i13 == Integer.MIN_VALUE) {
                        View view = fVar.f5643a.get(0);
                        c h = f.h(view);
                        fVar.f5644b = StaggeredGridLayoutManager.this.f5617z.e(view);
                        h.getClass();
                        i13 = fVar.f5644b;
                    }
                    if (i13 > this.f5617z.k()) {
                        f.h(fVar.f5643a.get(0)).getClass();
                        z13 = true;
                    }
                    z13 = false;
                }
                if (z13) {
                    return G;
                }
                bitSet.clear(cVar.f5626e.f5647e);
            }
            H += i11;
            if (H != i10) {
                View G2 = G(H);
                if (this.F) {
                    int b9 = this.f5617z.b(G);
                    int b10 = this.f5617z.b(G2);
                    if (b9 < b10) {
                        return G;
                    }
                } else {
                    int e10 = this.f5617z.e(G);
                    int e11 = this.f5617z.e(G2);
                    if (e10 > e11) {
                        return G;
                    }
                }
                if (z10) {
                    if (cVar.f5626e.f5647e - ((c) G2.getLayoutParams()).f5626e.f5647e < 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c10 < 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z11 != z12) {
                        return G;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    public final boolean e1() {
        if (M() == 1) {
            return true;
        }
        return false;
    }

    public final void f1(View view, int i10, int i11, boolean z10) {
        Rect rect = this.O;
        n(view, rect);
        c cVar = (c) view.getLayoutParams();
        int r1 = r1(i10, ((ViewGroup.MarginLayoutParams) cVar).leftMargin + rect.left, ((ViewGroup.MarginLayoutParams) cVar).rightMargin + rect.right);
        int r12 = r1(i11, ((ViewGroup.MarginLayoutParams) cVar).topMargin + rect.top, ((ViewGroup.MarginLayoutParams) cVar).bottomMargin + rect.bottom);
        if (I0(view, r1, r12, cVar)) {
            view.measure(r1, r12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:261:0x0408, code lost:
    
        if (P0() != false) goto L254;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g1(RecyclerView.u uVar, RecyclerView.a0 a0Var, boolean z10) {
        boolean z11;
        boolean z12;
        e eVar;
        int i10;
        boolean z13;
        int i11;
        int i12;
        boolean z14;
        int k10;
        int Y0;
        int k11;
        int k12;
        e eVar2 = this.N;
        b bVar = this.P;
        if ((eVar2 != null || this.H != -1) && a0Var.b() == 0) {
            u0(uVar);
            bVar.a();
            return;
        }
        boolean z15 = true;
        if (bVar.f5623e && this.H == -1 && this.N == null) {
            z11 = false;
        } else {
            z11 = true;
        }
        StaggeredGridLayoutManager staggeredGridLayoutManager = StaggeredGridLayoutManager.this;
        d dVar = this.J;
        if (z11) {
            bVar.a();
            e eVar3 = this.N;
            if (eVar3 != null) {
                int i13 = eVar3.f5635c;
                if (i13 > 0) {
                    if (i13 == this.f5615x) {
                        for (int i14 = 0; i14 < this.f5615x; i14++) {
                            this.f5616y[i14].b();
                            e eVar4 = this.N;
                            int i15 = eVar4.f5636d[i14];
                            if (i15 != Integer.MIN_VALUE) {
                                if (eVar4.f5641q) {
                                    k12 = this.f5617z.g();
                                } else {
                                    k12 = this.f5617z.k();
                                }
                                i15 += k12;
                            }
                            f fVar = this.f5616y[i14];
                            fVar.f5644b = i15;
                            fVar.f5645c = i15;
                        }
                    } else {
                        eVar3.f5636d = null;
                        eVar3.f5635c = 0;
                        eVar3.f5637e = 0;
                        eVar3.f5638f = null;
                        eVar3.f5639i = null;
                        eVar3.f5633a = eVar3.f5634b;
                    }
                }
                e eVar5 = this.N;
                this.M = eVar5.f5642r;
                boolean z16 = eVar5.f5640p;
                m(null);
                e eVar6 = this.N;
                if (eVar6 != null && eVar6.f5640p != z16) {
                    eVar6.f5640p = z16;
                }
                this.E = z16;
                z0();
                m1();
                e eVar7 = this.N;
                int i16 = eVar7.f5633a;
                if (i16 != -1) {
                    this.H = i16;
                    bVar.f5621c = eVar7.f5641q;
                } else {
                    bVar.f5621c = this.F;
                }
                if (eVar7.f5637e > 1) {
                    dVar.f5627a = eVar7.f5638f;
                    dVar.f5628b = eVar7.f5639i;
                }
            } else {
                m1();
                bVar.f5621c = this.F;
            }
            if (!a0Var.f5514g && (i12 = this.H) != -1) {
                if (i12 >= 0 && i12 < a0Var.b()) {
                    e eVar8 = this.N;
                    if (eVar8 != null && eVar8.f5633a != -1 && eVar8.f5635c >= 1) {
                        bVar.f5620b = Integer.MIN_VALUE;
                        bVar.f5619a = this.H;
                    } else {
                        View B = B(this.H);
                        if (B != null) {
                            if (this.F) {
                                Y0 = Z0();
                            } else {
                                Y0 = Y0();
                            }
                            bVar.f5619a = Y0;
                            if (this.I != Integer.MIN_VALUE) {
                                if (bVar.f5621c) {
                                    bVar.f5620b = (this.f5617z.g() - this.I) - this.f5617z.b(B);
                                } else {
                                    bVar.f5620b = (this.f5617z.k() + this.I) - this.f5617z.e(B);
                                }
                            } else if (this.f5617z.c(B) > this.f5617z.l()) {
                                if (bVar.f5621c) {
                                    k11 = this.f5617z.g();
                                } else {
                                    k11 = this.f5617z.k();
                                }
                                bVar.f5620b = k11;
                            } else {
                                int e10 = this.f5617z.e(B) - this.f5617z.k();
                                if (e10 < 0) {
                                    bVar.f5620b = -e10;
                                } else {
                                    int g4 = this.f5617z.g() - this.f5617z.b(B);
                                    if (g4 < 0) {
                                        bVar.f5620b = g4;
                                    } else {
                                        bVar.f5620b = Integer.MIN_VALUE;
                                    }
                                }
                            }
                        } else {
                            int i17 = this.H;
                            bVar.f5619a = i17;
                            int i18 = this.I;
                            if (i18 == Integer.MIN_VALUE) {
                                if (O0(i17) == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                bVar.f5621c = z14;
                                if (z14) {
                                    k10 = staggeredGridLayoutManager.f5617z.g();
                                } else {
                                    k10 = staggeredGridLayoutManager.f5617z.k();
                                }
                                bVar.f5620b = k10;
                            } else if (bVar.f5621c) {
                                bVar.f5620b = staggeredGridLayoutManager.f5617z.g() - i18;
                            } else {
                                bVar.f5620b = staggeredGridLayoutManager.f5617z.k() + i18;
                            }
                            bVar.f5622d = true;
                        }
                    }
                    z13 = true;
                    if (!z13) {
                        if (this.L) {
                            int b9 = a0Var.b();
                            int H = H();
                            while (true) {
                                H--;
                                if (H < 0) {
                                    break;
                                }
                                i11 = RecyclerView.n.O(G(H));
                                if (i11 >= 0 && i11 < b9) {
                                    break;
                                }
                            }
                            i11 = 0;
                            bVar.f5619a = i11;
                            bVar.f5620b = Integer.MIN_VALUE;
                        } else {
                            int b10 = a0Var.b();
                            int H2 = H();
                            for (int i19 = 0; i19 < H2; i19++) {
                                int O = RecyclerView.n.O(G(i19));
                                if (O >= 0 && O < b10) {
                                    i11 = O;
                                    break;
                                }
                            }
                            i11 = 0;
                            bVar.f5619a = i11;
                            bVar.f5620b = Integer.MIN_VALUE;
                        }
                    }
                    bVar.f5623e = true;
                } else {
                    this.H = -1;
                    this.I = Integer.MIN_VALUE;
                }
            }
            z13 = false;
            if (!z13) {
            }
            bVar.f5623e = true;
        }
        if (this.N == null && this.H == -1 && (bVar.f5621c != this.L || e1() != this.M)) {
            dVar.a();
            bVar.f5622d = true;
        }
        if (H() > 0 && ((eVar = this.N) == null || eVar.f5635c < 1)) {
            if (bVar.f5622d) {
                for (int i20 = 0; i20 < this.f5615x; i20++) {
                    this.f5616y[i20].b();
                    int i21 = bVar.f5620b;
                    if (i21 != Integer.MIN_VALUE) {
                        f fVar2 = this.f5616y[i20];
                        fVar2.f5644b = i21;
                        fVar2.f5645c = i21;
                    }
                }
            } else if (!z11 && bVar.f5624f != null) {
                for (int i22 = 0; i22 < this.f5615x; i22++) {
                    f fVar3 = this.f5616y[i22];
                    fVar3.b();
                    int i23 = bVar.f5624f[i22];
                    fVar3.f5644b = i23;
                    fVar3.f5645c = i23;
                }
            } else {
                for (int i24 = 0; i24 < this.f5615x; i24++) {
                    f fVar4 = this.f5616y[i24];
                    boolean z17 = this.F;
                    int i25 = bVar.f5620b;
                    if (z17) {
                        i10 = fVar4.f(Integer.MIN_VALUE);
                    } else {
                        i10 = fVar4.i(Integer.MIN_VALUE);
                    }
                    fVar4.b();
                    if (i10 != Integer.MIN_VALUE) {
                        StaggeredGridLayoutManager staggeredGridLayoutManager2 = StaggeredGridLayoutManager.this;
                        if ((!z17 || i10 >= staggeredGridLayoutManager2.f5617z.g()) && (z17 || i10 <= staggeredGridLayoutManager2.f5617z.k())) {
                            if (i25 != Integer.MIN_VALUE) {
                                i10 += i25;
                            }
                            fVar4.f5645c = i10;
                            fVar4.f5644b = i10;
                        }
                    }
                }
                f[] fVarArr = this.f5616y;
                int length = fVarArr.length;
                int[] iArr = bVar.f5624f;
                if (iArr == null || iArr.length < length) {
                    bVar.f5624f = new int[staggeredGridLayoutManager.f5616y.length];
                }
                for (int i26 = 0; i26 < length; i26++) {
                    bVar.f5624f[i26] = fVarArr[i26].i(Integer.MIN_VALUE);
                }
            }
        }
        A(uVar);
        q qVar = this.D;
        qVar.f5812a = false;
        int l10 = this.A.l();
        this.C = l10 / this.f5615x;
        View.MeasureSpec.makeMeasureSpec(l10, this.A.i());
        p1(bVar.f5619a, a0Var);
        if (bVar.f5621c) {
            o1(-1);
            T0(uVar, qVar, a0Var);
            o1(1);
            qVar.f5814c = bVar.f5619a + qVar.f5815d;
            T0(uVar, qVar, a0Var);
        } else {
            o1(1);
            T0(uVar, qVar, a0Var);
            o1(-1);
            qVar.f5814c = bVar.f5619a + qVar.f5815d;
            T0(uVar, qVar, a0Var);
        }
        if (this.A.i() != 1073741824) {
            int H3 = H();
            float f10 = 0.0f;
            for (int i27 = 0; i27 < H3; i27++) {
                View G = G(i27);
                float c10 = this.A.c(G);
                if (c10 >= f10) {
                    ((c) G.getLayoutParams()).getClass();
                    f10 = Math.max(f10, c10);
                }
            }
            int i28 = this.C;
            int round = Math.round(f10 * this.f5615x);
            if (this.A.i() == Integer.MIN_VALUE) {
                round = Math.min(round, this.A.l());
            }
            this.C = round / this.f5615x;
            View.MeasureSpec.makeMeasureSpec(round, this.A.i());
            if (this.C != i28) {
                for (int i29 = 0; i29 < H3; i29++) {
                    View G2 = G(i29);
                    c cVar = (c) G2.getLayoutParams();
                    cVar.getClass();
                    if (e1() && this.B == 1) {
                        int i30 = this.f5615x;
                        int i31 = cVar.f5626e.f5647e;
                        G2.offsetLeftAndRight(((-((i30 - 1) - i31)) * this.C) - ((-((i30 - 1) - i31)) * i28));
                    } else {
                        int i32 = cVar.f5626e.f5647e;
                        int i33 = this.C * i32;
                        int i34 = i32 * i28;
                        if (this.B == 1) {
                            G2.offsetLeftAndRight(i33 - i34);
                        } else {
                            G2.offsetTopAndBottom(i33 - i34);
                        }
                    }
                }
            }
        }
        if (H() > 0) {
            if (this.F) {
                W0(uVar, a0Var, true);
                X0(uVar, a0Var, false);
            } else {
                X0(uVar, a0Var, true);
                W0(uVar, a0Var, false);
            }
        }
        if (z10 && !a0Var.f5514g) {
            if (this.K != 0 && H() > 0 && d1() != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                RecyclerView recyclerView = this.f5563b;
                if (recyclerView != null) {
                    recyclerView.removeCallbacks(this.S);
                }
            }
        }
        z15 = false;
        if (a0Var.f5514g) {
            bVar.a();
        }
        this.L = bVar.f5621c;
        this.M = e1();
        if (z15) {
            bVar.a();
            g1(uVar, a0Var, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void h0(int i10, int i11) {
        c1(i10, i11, 1);
    }

    public final boolean h1(int i10) {
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.B == 0) {
            if (i10 == -1) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 != this.F) {
                return true;
            }
            return false;
        }
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 == this.F) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11 == e1()) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void i0() {
        this.J.a();
        z0();
    }

    public final void i1(int i10, RecyclerView.a0 a0Var) {
        int Y0;
        int i11;
        if (i10 > 0) {
            Y0 = Z0();
            i11 = 1;
        } else {
            Y0 = Y0();
            i11 = -1;
        }
        q qVar = this.D;
        qVar.f5812a = true;
        p1(Y0, a0Var);
        o1(i11);
        qVar.f5814c = Y0 + qVar.f5815d;
        qVar.f5813b = Math.abs(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void j0(int i10, int i11) {
        c1(i10, i11, 8);
    }

    public final void j1(RecyclerView.u uVar, q qVar) {
        int min;
        int min2;
        if (qVar.f5812a && !qVar.f5819i) {
            if (qVar.f5813b == 0) {
                if (qVar.f5816e == -1) {
                    k1(qVar.f5818g, uVar);
                    return;
                } else {
                    l1(qVar.f5817f, uVar);
                    return;
                }
            }
            int i10 = 1;
            if (qVar.f5816e == -1) {
                int i11 = qVar.f5817f;
                int i12 = this.f5616y[0].i(i11);
                while (i10 < this.f5615x) {
                    int i13 = this.f5616y[i10].i(i11);
                    if (i13 > i12) {
                        i12 = i13;
                    }
                    i10++;
                }
                int i14 = i11 - i12;
                if (i14 < 0) {
                    min2 = qVar.f5818g;
                } else {
                    min2 = qVar.f5818g - Math.min(i14, qVar.f5813b);
                }
                k1(min2, uVar);
                return;
            }
            int i15 = qVar.f5818g;
            int f10 = this.f5616y[0].f(i15);
            while (i10 < this.f5615x) {
                int f11 = this.f5616y[i10].f(i15);
                if (f11 < f10) {
                    f10 = f11;
                }
                i10++;
            }
            int i16 = f10 - qVar.f5818g;
            if (i16 < 0) {
                min = qVar.f5817f;
            } else {
                min = Math.min(i16, qVar.f5813b) + qVar.f5817f;
            }
            l1(min, uVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void k0(int i10, int i11) {
        c1(i10, i11, 2);
    }

    public final void k1(int i10, RecyclerView.u uVar) {
        for (int H = H() - 1; H >= 0; H--) {
            View G = G(H);
            if (this.f5617z.e(G) >= i10 && this.f5617z.o(G) >= i10) {
                c cVar = (c) G.getLayoutParams();
                cVar.getClass();
                if (cVar.f5626e.f5643a.size() == 1) {
                    return;
                }
                f fVar = cVar.f5626e;
                ArrayList<View> arrayList = fVar.f5643a;
                int size = arrayList.size();
                View remove = arrayList.remove(size - 1);
                c h = f.h(remove);
                h.f5626e = null;
                if (h.c() || h.b()) {
                    fVar.f5646d -= StaggeredGridLayoutManager.this.f5617z.c(remove);
                }
                if (size == 1) {
                    fVar.f5644b = Integer.MIN_VALUE;
                }
                fVar.f5645c = Integer.MIN_VALUE;
                w0(G, uVar);
            } else {
                return;
            }
        }
    }

    public final void l1(int i10, RecyclerView.u uVar) {
        while (H() > 0) {
            View G = G(0);
            if (this.f5617z.b(G) <= i10 && this.f5617z.n(G) <= i10) {
                c cVar = (c) G.getLayoutParams();
                cVar.getClass();
                if (cVar.f5626e.f5643a.size() == 1) {
                    return;
                }
                f fVar = cVar.f5626e;
                ArrayList<View> arrayList = fVar.f5643a;
                View remove = arrayList.remove(0);
                c h = f.h(remove);
                h.f5626e = null;
                if (arrayList.size() == 0) {
                    fVar.f5645c = Integer.MIN_VALUE;
                }
                if (h.c() || h.b()) {
                    fVar.f5646d -= StaggeredGridLayoutManager.this.f5617z.c(remove);
                }
                fVar.f5644b = Integer.MIN_VALUE;
                w0(G, uVar);
            } else {
                return;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m(String str) {
        if (this.N == null) {
            super.m(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void m0(RecyclerView recyclerView, int i10, int i11) {
        c1(i10, i11, 4);
    }

    public final void m1() {
        if (this.B != 1 && e1()) {
            this.F = !this.E;
        } else {
            this.F = this.E;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void n0(RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        g1(uVar, a0Var, true);
    }

    public final int n1(int i10, RecyclerView.u uVar, RecyclerView.a0 a0Var) {
        if (H() == 0 || i10 == 0) {
            return 0;
        }
        i1(i10, a0Var);
        q qVar = this.D;
        int T0 = T0(uVar, qVar, a0Var);
        if (qVar.f5813b >= T0) {
            if (i10 < 0) {
                i10 = -T0;
            } else {
                i10 = T0;
            }
        }
        this.f5617z.p(-i10);
        this.L = this.F;
        qVar.f5813b = 0;
        j1(uVar, qVar);
        return i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean o() {
        if (this.B == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void o0(RecyclerView.a0 a0Var) {
        this.H = -1;
        this.I = Integer.MIN_VALUE;
        this.N = null;
        this.P.a();
    }

    public final void o1(int i10) {
        boolean z10;
        q qVar = this.D;
        qVar.f5816e = i10;
        boolean z11 = this.F;
        int i11 = 1;
        if (i10 == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z11 != z10) {
            i11 = -1;
        }
        qVar.f5815d = i11;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean p() {
        if (this.B == 1) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void p0(Parcelable parcelable) {
        if (parcelable instanceof e) {
            e eVar = (e) parcelable;
            this.N = eVar;
            if (this.H != -1) {
                eVar.f5636d = null;
                eVar.f5635c = 0;
                eVar.f5633a = -1;
                eVar.f5634b = -1;
                eVar.f5636d = null;
                eVar.f5635c = 0;
                eVar.f5637e = 0;
                eVar.f5638f = null;
                eVar.f5639i = null;
            }
            z0();
        }
    }

    public final void p1(int i10, RecyclerView.a0 a0Var) {
        boolean z10;
        int i11;
        int i12;
        boolean z11;
        int i13;
        boolean z12;
        q qVar = this.D;
        boolean z13 = false;
        qVar.f5813b = 0;
        qVar.f5814c = i10;
        RecyclerView.z zVar = this.f5566e;
        if (zVar != null && zVar.f5605e) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && (i13 = a0Var.f5508a) != -1) {
            boolean z14 = this.F;
            if (i13 < i10) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z14 == z12) {
                i11 = this.f5617z.l();
                i12 = 0;
            } else {
                i12 = this.f5617z.l();
                i11 = 0;
            }
        } else {
            i11 = 0;
            i12 = 0;
        }
        RecyclerView recyclerView = this.f5563b;
        if (recyclerView != null && recyclerView.f5478i) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            qVar.f5817f = this.f5617z.k() - i12;
            qVar.f5818g = this.f5617z.g() + i11;
        } else {
            qVar.f5818g = this.f5617z.f() + i11;
            qVar.f5817f = -i12;
        }
        qVar.h = false;
        qVar.f5812a = true;
        if (this.f5617z.i() == 0 && this.f5617z.f() == 0) {
            z13 = true;
        }
        qVar.f5819i = z13;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final boolean q(RecyclerView.o oVar) {
        return oVar instanceof c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final Parcelable q0() {
        int Y0;
        View V0;
        int i10;
        int k10;
        int[] iArr;
        e eVar = this.N;
        if (eVar != null) {
            return new e(eVar);
        }
        e eVar2 = new e();
        eVar2.f5640p = this.E;
        eVar2.f5641q = this.L;
        eVar2.f5642r = this.M;
        d dVar = this.J;
        if (dVar != null && (iArr = dVar.f5627a) != null) {
            eVar2.f5638f = iArr;
            eVar2.f5637e = iArr.length;
            eVar2.f5639i = dVar.f5628b;
        } else {
            eVar2.f5637e = 0;
        }
        int i11 = -1;
        if (H() > 0) {
            if (this.L) {
                Y0 = Z0();
            } else {
                Y0 = Y0();
            }
            eVar2.f5633a = Y0;
            if (this.F) {
                V0 = U0(true);
            } else {
                V0 = V0(true);
            }
            if (V0 != null) {
                i11 = RecyclerView.n.O(V0);
            }
            eVar2.f5634b = i11;
            int i12 = this.f5615x;
            eVar2.f5635c = i12;
            eVar2.f5636d = new int[i12];
            for (int i13 = 0; i13 < this.f5615x; i13++) {
                if (this.L) {
                    i10 = this.f5616y[i13].f(Integer.MIN_VALUE);
                    if (i10 != Integer.MIN_VALUE) {
                        k10 = this.f5617z.g();
                        i10 -= k10;
                        eVar2.f5636d[i13] = i10;
                    } else {
                        eVar2.f5636d[i13] = i10;
                    }
                } else {
                    i10 = this.f5616y[i13].i(Integer.MIN_VALUE);
                    if (i10 != Integer.MIN_VALUE) {
                        k10 = this.f5617z.k();
                        i10 -= k10;
                        eVar2.f5636d[i13] = i10;
                    } else {
                        eVar2.f5636d[i13] = i10;
                    }
                }
            }
        } else {
            eVar2.f5633a = -1;
            eVar2.f5634b = -1;
            eVar2.f5635c = 0;
        }
        return eVar2;
    }

    public final void q1(f fVar, int i10, int i11) {
        int i12 = fVar.f5646d;
        int i13 = fVar.f5647e;
        if (i10 == -1) {
            int i14 = fVar.f5644b;
            if (i14 == Integer.MIN_VALUE) {
                View view = fVar.f5643a.get(0);
                c h = f.h(view);
                fVar.f5644b = StaggeredGridLayoutManager.this.f5617z.e(view);
                h.getClass();
                i14 = fVar.f5644b;
            }
            if (i14 + i12 <= i11) {
                this.G.set(i13, false);
                return;
            }
            return;
        }
        int i15 = fVar.f5645c;
        if (i15 == Integer.MIN_VALUE) {
            fVar.a();
            i15 = fVar.f5645c;
        }
        if (i15 - i12 >= i11) {
            this.G.set(i13, false);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void r0(int i10) {
        if (i10 == 0) {
            P0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final void s(int i10, int i11, RecyclerView.a0 a0Var, RecyclerView.n.c cVar) {
        q qVar;
        boolean z10;
        int f10;
        int i12;
        if (this.B != 0) {
            i10 = i11;
        }
        if (H() != 0 && i10 != 0) {
            i1(i10, a0Var);
            int[] iArr = this.R;
            if (iArr == null || iArr.length < this.f5615x) {
                this.R = new int[this.f5615x];
            }
            int i13 = 0;
            int i14 = 0;
            while (true) {
                int i15 = this.f5615x;
                qVar = this.D;
                if (i13 >= i15) {
                    break;
                }
                if (qVar.f5815d == -1) {
                    f10 = qVar.f5817f;
                    i12 = this.f5616y[i13].i(f10);
                } else {
                    f10 = this.f5616y[i13].f(qVar.f5818g);
                    i12 = qVar.f5818g;
                }
                int i16 = f10 - i12;
                if (i16 >= 0) {
                    this.R[i14] = i16;
                    i14++;
                }
                i13++;
            }
            Arrays.sort(this.R, 0, i14);
            for (int i17 = 0; i17 < i14; i17++) {
                int i18 = qVar.f5814c;
                if (i18 >= 0 && i18 < a0Var.b()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    ((p.b) cVar).a(qVar.f5814c, this.R[i17]);
                    qVar.f5814c += qVar.f5815d;
                } else {
                    return;
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int u(RecyclerView.a0 a0Var) {
        return Q0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int v(RecyclerView.a0 a0Var) {
        return R0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int w(RecyclerView.a0 a0Var) {
        return S0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int x(RecyclerView.a0 a0Var) {
        return Q0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int y(RecyclerView.a0 a0Var) {
        return R0(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.n
    public final int z(RecyclerView.a0 a0Var) {
        return S0(a0Var);
    }

    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a, reason: collision with root package name */
        public int[] f5627a;

        /* renamed from: b, reason: collision with root package name */
        public List<a> f5628b;

        public final void a() {
            int[] iArr = this.f5627a;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f5628b = null;
        }

        public final void b(int i10) {
            int[] iArr = this.f5627a;
            if (iArr == null) {
                int[] iArr2 = new int[Math.max(i10, 10) + 1];
                this.f5627a = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i10 >= iArr.length) {
                int length = iArr.length;
                while (length <= i10) {
                    length *= 2;
                }
                int[] iArr3 = new int[length];
                this.f5627a = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
                int[] iArr4 = this.f5627a;
                Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x006b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int c(int i10) {
            int i11;
            int[] iArr = this.f5627a;
            if (iArr == null || i10 >= iArr.length) {
                return -1;
            }
            List<a> list = this.f5628b;
            if (list != null) {
                a aVar = null;
                if (list != null) {
                    int size = list.size() - 1;
                    while (true) {
                        if (size < 0) {
                            break;
                        }
                        a aVar2 = this.f5628b.get(size);
                        if (aVar2.f5629a == i10) {
                            aVar = aVar2;
                            break;
                        }
                        size--;
                    }
                }
                if (aVar != null) {
                    this.f5628b.remove(aVar);
                }
                int size2 = this.f5628b.size();
                int i12 = 0;
                while (true) {
                    if (i12 < size2) {
                        if (this.f5628b.get(i12).f5629a >= i10) {
                            break;
                        }
                        i12++;
                    } else {
                        i12 = -1;
                        break;
                    }
                }
                if (i12 != -1) {
                    a aVar3 = this.f5628b.get(i12);
                    this.f5628b.remove(i12);
                    i11 = aVar3.f5629a;
                    if (i11 != -1) {
                        int[] iArr2 = this.f5627a;
                        Arrays.fill(iArr2, i10, iArr2.length, -1);
                        return this.f5627a.length;
                    }
                    int min = Math.min(i11 + 1, this.f5627a.length);
                    Arrays.fill(this.f5627a, i10, min, -1);
                    return min;
                }
            }
            i11 = -1;
            if (i11 != -1) {
            }
        }

        public final void d(int i10, int i11) {
            int[] iArr = this.f5627a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                b(i12);
                int[] iArr2 = this.f5627a;
                System.arraycopy(iArr2, i10, iArr2, i12, (iArr2.length - i10) - i11);
                Arrays.fill(this.f5627a, i10, i12, -1);
                List<a> list = this.f5628b;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        a aVar = this.f5628b.get(size);
                        int i13 = aVar.f5629a;
                        if (i13 >= i10) {
                            aVar.f5629a = i13 + i11;
                        }
                    }
                }
            }
        }

        public final void e(int i10, int i11) {
            int[] iArr = this.f5627a;
            if (iArr != null && i10 < iArr.length) {
                int i12 = i10 + i11;
                b(i12);
                int[] iArr2 = this.f5627a;
                System.arraycopy(iArr2, i12, iArr2, i10, (iArr2.length - i10) - i11);
                int[] iArr3 = this.f5627a;
                Arrays.fill(iArr3, iArr3.length - i11, iArr3.length, -1);
                List<a> list = this.f5628b;
                if (list != null) {
                    for (int size = list.size() - 1; size >= 0; size--) {
                        a aVar = this.f5628b.get(size);
                        int i13 = aVar.f5629a;
                        if (i13 >= i10) {
                            if (i13 < i12) {
                                this.f5628b.remove(size);
                            } else {
                                aVar.f5629a = i13 - i11;
                            }
                        }
                    }
                }
            }
        }

        /* loaded from: classes.dex */
        public static class a implements Parcelable {
            public static final Parcelable.Creator<a> CREATOR = new C0055a();

            /* renamed from: a, reason: collision with root package name */
            public int f5629a;

            /* renamed from: b, reason: collision with root package name */
            public int f5630b;

            /* renamed from: c, reason: collision with root package name */
            public int[] f5631c;

            /* renamed from: d, reason: collision with root package name */
            public boolean f5632d;

            /* renamed from: androidx.recyclerview.widget.StaggeredGridLayoutManager$d$a$a, reason: collision with other inner class name */
            /* loaded from: classes.dex */
            public class C0055a implements Parcelable.Creator<a> {
                @Override // android.os.Parcelable.Creator
                public final a createFromParcel(Parcel parcel) {
                    return new a(parcel);
                }

                @Override // android.os.Parcelable.Creator
                public final a[] newArray(int i10) {
                    return new a[i10];
                }
            }

            public a(Parcel parcel) {
                this.f5629a = parcel.readInt();
                this.f5630b = parcel.readInt();
                this.f5632d = parcel.readInt() == 1;
                int readInt = parcel.readInt();
                if (readInt > 0) {
                    int[] iArr = new int[readInt];
                    this.f5631c = iArr;
                    parcel.readIntArray(iArr);
                }
            }

            @Override // android.os.Parcelable
            public final int describeContents() {
                return 0;
            }

            public final String toString() {
                return "FullSpanItem{mPosition=" + this.f5629a + ", mGapDir=" + this.f5630b + ", mHasUnwantedGapAfter=" + this.f5632d + ", mGapPerSpan=" + Arrays.toString(this.f5631c) + '}';
            }

            @Override // android.os.Parcelable
            public final void writeToParcel(Parcel parcel, int i10) {
                parcel.writeInt(this.f5629a);
                parcel.writeInt(this.f5630b);
                parcel.writeInt(this.f5632d ? 1 : 0);
                int[] iArr = this.f5631c;
                if (iArr != null && iArr.length > 0) {
                    parcel.writeInt(iArr.length);
                    parcel.writeIntArray(this.f5631c);
                } else {
                    parcel.writeInt(0);
                }
            }

            public a() {
            }
        }
    }
}
