package androidx.gridlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import com.uniqlo.sg.catalogue.R;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import v0.e0;
import v0.i0;
import v0.p0;

/* loaded from: classes.dex */
public class GridLayout extends ViewGroup {
    public static final d A;
    public static final c B;
    public static final d C;
    public static final androidx.gridlayout.widget.a D;
    public static final androidx.gridlayout.widget.a E;
    public static final e F;
    public static final f G;
    public static final g H;

    /* renamed from: q, reason: collision with root package name */
    public static final LogPrinter f3611q = new LogPrinter(3, GridLayout.class.getName());

    /* renamed from: r, reason: collision with root package name */
    public static final a f3612r = new a();

    /* renamed from: s, reason: collision with root package name */
    public static final int f3613s = 3;

    /* renamed from: t, reason: collision with root package name */
    public static final int f3614t = 4;
    public static final int u = 1;

    /* renamed from: v, reason: collision with root package name */
    public static final int f3615v = 6;

    /* renamed from: w, reason: collision with root package name */
    public static final int f3616w = 5;

    /* renamed from: x, reason: collision with root package name */
    public static final int f3617x = 2;

    /* renamed from: y, reason: collision with root package name */
    public static final b f3618y = new b();

    /* renamed from: z, reason: collision with root package name */
    public static final c f3619z;

    /* renamed from: a, reason: collision with root package name */
    public final k f3620a;

    /* renamed from: b, reason: collision with root package name */
    public final k f3621b;

    /* renamed from: c, reason: collision with root package name */
    public int f3622c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f3623d;

    /* renamed from: e, reason: collision with root package name */
    public int f3624e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3625f;

    /* renamed from: i, reason: collision with root package name */
    public int f3626i;

    /* renamed from: p, reason: collision with root package name */
    public Printer f3627p;

    /* loaded from: classes.dex */
    public static class b extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(View view, int i10, int i11) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "UNDEFINED";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(View view, int i10) {
            return Integer.MIN_VALUE;
        }
    }

    /* loaded from: classes.dex */
    public static class c extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(View view, int i10, int i11) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "LEADING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(View view, int i10) {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static class e extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(View view, int i10, int i11) {
            return i10 >> 1;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "CENTER";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(View view, int i10) {
            return i10 >> 1;
        }
    }

    /* loaded from: classes.dex */
    public static class f extends h {

        /* loaded from: classes.dex */
        public class a extends l {

            /* renamed from: d, reason: collision with root package name */
            public int f3628d;

            @Override // androidx.gridlayout.widget.GridLayout.l
            public final int a(GridLayout gridLayout, View view, h hVar, int i10, boolean z10) {
                return Math.max(0, super.a(gridLayout, view, hVar, i10, z10));
            }

            @Override // androidx.gridlayout.widget.GridLayout.l
            public final void b(int i10, int i11) {
                super.b(i10, i11);
                this.f3628d = Math.max(this.f3628d, i10 + i11);
            }

            @Override // androidx.gridlayout.widget.GridLayout.l
            public final void c() {
                super.c();
                this.f3628d = Integer.MIN_VALUE;
            }

            @Override // androidx.gridlayout.widget.GridLayout.l
            public final int d(boolean z10) {
                return Math.max(super.d(z10), this.f3628d);
            }
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(View view, int i10, int i11) {
            if (view.getVisibility() == 8) {
                return 0;
            }
            int baseline = view.getBaseline();
            if (baseline == -1) {
                return Integer.MIN_VALUE;
            }
            return baseline;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final l b() {
            return new a();
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "BASELINE";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(View view, int i10) {
            return 0;
        }
    }

    /* loaded from: classes.dex */
    public static final class i {

        /* renamed from: a, reason: collision with root package name */
        public final m f3629a;

        /* renamed from: b, reason: collision with root package name */
        public final o f3630b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f3631c = true;

        public i(m mVar, o oVar) {
            this.f3629a = mVar;
            this.f3630b = oVar;
        }

        public final String toString() {
            String str;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.f3629a);
            sb2.append(" ");
            if (!this.f3631c) {
                str = "+>";
            } else {
                str = "->";
            }
            sb2.append(str);
            sb2.append(" ");
            sb2.append(this.f3630b);
            return sb2.toString();
        }
    }

    /* loaded from: classes.dex */
    public static final class j<K, V> extends ArrayList<Pair<K, V>> {

        /* renamed from: a, reason: collision with root package name */
        public final Class<K> f3632a;

        /* renamed from: b, reason: collision with root package name */
        public final Class<V> f3633b;

        public j(Class<K> cls, Class<V> cls2) {
            this.f3632a = cls;
            this.f3633b = cls2;
        }

        public final p<K, V> i() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.f3632a, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.f3633b, size);
            for (int i10 = 0; i10 < size; i10++) {
                objArr[i10] = get(i10).first;
                objArr2[i10] = get(i10).second;
            }
            return new p<>(objArr, objArr2);
        }
    }

    /* loaded from: classes.dex */
    public final class k {

        /* renamed from: a, reason: collision with root package name */
        public final boolean f3634a;

        /* renamed from: d, reason: collision with root package name */
        public p<q, l> f3637d;

        /* renamed from: f, reason: collision with root package name */
        public p<m, o> f3639f;
        public p<m, o> h;

        /* renamed from: j, reason: collision with root package name */
        public int[] f3642j;

        /* renamed from: l, reason: collision with root package name */
        public int[] f3644l;

        /* renamed from: n, reason: collision with root package name */
        public i[] f3646n;

        /* renamed from: p, reason: collision with root package name */
        public int[] f3648p;

        /* renamed from: r, reason: collision with root package name */
        public boolean f3650r;

        /* renamed from: t, reason: collision with root package name */
        public int[] f3652t;

        /* renamed from: b, reason: collision with root package name */
        public int f3635b = Integer.MIN_VALUE;

        /* renamed from: c, reason: collision with root package name */
        public int f3636c = Integer.MIN_VALUE;

        /* renamed from: e, reason: collision with root package name */
        public boolean f3638e = false;

        /* renamed from: g, reason: collision with root package name */
        public boolean f3640g = false;

        /* renamed from: i, reason: collision with root package name */
        public boolean f3641i = false;

        /* renamed from: k, reason: collision with root package name */
        public boolean f3643k = false;

        /* renamed from: m, reason: collision with root package name */
        public boolean f3645m = false;

        /* renamed from: o, reason: collision with root package name */
        public boolean f3647o = false;

        /* renamed from: q, reason: collision with root package name */
        public boolean f3649q = false;

        /* renamed from: s, reason: collision with root package name */
        public boolean f3651s = false;
        public boolean u = true;

        /* renamed from: v, reason: collision with root package name */
        public final o f3653v = new o(0);

        /* renamed from: w, reason: collision with root package name */
        public final o f3654w = new o(-100000);

        public k(boolean z10) {
            this.f3634a = z10;
        }

        public static void k(ArrayList arrayList, m mVar, o oVar, boolean z10) {
            if (mVar.f3660b - mVar.f3659a == 0) {
                return;
            }
            if (z10) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((i) it.next()).f3629a.equals(mVar)) {
                        return;
                    }
                }
            }
            arrayList.add(new i(mVar, oVar));
        }

        public final String a(ArrayList arrayList) {
            String str;
            if (this.f3634a) {
                str = "x";
            } else {
                str = "y";
            }
            StringBuilder sb2 = new StringBuilder();
            Iterator it = arrayList.iterator();
            boolean z10 = true;
            while (it.hasNext()) {
                i iVar = (i) it.next();
                if (z10) {
                    z10 = false;
                } else {
                    sb2.append(", ");
                }
                m mVar = iVar.f3629a;
                int i10 = mVar.f3659a;
                int i11 = iVar.f3630b.f3664a;
                int i12 = mVar.f3660b;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(str);
                if (i10 < i12) {
                    sb3.append(i12);
                    sb3.append("-");
                    sb3.append(str);
                    sb3.append(i10);
                    sb3.append(">=");
                } else {
                    sb3.append(i10);
                    sb3.append("-");
                    sb3.append(str);
                    sb3.append(i12);
                    sb3.append("<=");
                    i11 = -i11;
                }
                sb3.append(i11);
                sb2.append(sb3.toString());
            }
            return sb2.toString();
        }

        public final void b(p<m, o> pVar, boolean z10) {
            for (o oVar : pVar.f3667c) {
                oVar.f3664a = Integer.MIN_VALUE;
            }
            l[] lVarArr = g().f3667c;
            for (int i10 = 0; i10 < lVarArr.length; i10++) {
                int d5 = lVarArr[i10].d(z10);
                o oVar2 = pVar.f3667c[pVar.f3665a[i10]];
                int i11 = oVar2.f3664a;
                if (!z10) {
                    d5 = -d5;
                }
                oVar2.f3664a = Math.max(i11, d5);
            }
        }

        public final void c(boolean z10) {
            int[] iArr;
            q qVar;
            int i10;
            if (z10) {
                iArr = this.f3642j;
            } else {
                iArr = this.f3644l;
            }
            GridLayout gridLayout = GridLayout.this;
            int childCount = gridLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = gridLayout.getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    gridLayout.getClass();
                    n nVar = (n) childAt.getLayoutParams();
                    boolean z11 = this.f3634a;
                    if (z11) {
                        qVar = nVar.f3663b;
                    } else {
                        qVar = nVar.f3662a;
                    }
                    m mVar = qVar.f3670b;
                    if (z10) {
                        i10 = mVar.f3659a;
                    } else {
                        i10 = mVar.f3660b;
                    }
                    iArr[i10] = Math.max(iArr[i10], gridLayout.f(childAt, z11, z10));
                }
            }
        }

        public final p<m, o> d(boolean z10) {
            m mVar;
            j jVar = new j(m.class, o.class);
            q[] qVarArr = g().f3666b;
            int length = qVarArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (z10) {
                    mVar = qVarArr[i10].f3670b;
                } else {
                    m mVar2 = qVarArr[i10].f3670b;
                    mVar = new m(mVar2.f3660b, mVar2.f3659a);
                }
                jVar.add(Pair.create(mVar, new o()));
            }
            return jVar.i();
        }

        public final i[] e() {
            if (this.f3646n == null) {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (this.f3639f == null) {
                    this.f3639f = d(true);
                }
                if (!this.f3640g) {
                    b(this.f3639f, true);
                    this.f3640g = true;
                }
                p<m, o> pVar = this.f3639f;
                int i10 = 0;
                while (true) {
                    m[] mVarArr = pVar.f3666b;
                    if (i10 >= mVarArr.length) {
                        break;
                    }
                    k(arrayList, mVarArr[i10], pVar.f3667c[i10], false);
                    i10++;
                }
                if (this.h == null) {
                    this.h = d(false);
                }
                if (!this.f3641i) {
                    b(this.h, false);
                    this.f3641i = true;
                }
                p<m, o> pVar2 = this.h;
                int i11 = 0;
                while (true) {
                    m[] mVarArr2 = pVar2.f3666b;
                    if (i11 >= mVarArr2.length) {
                        break;
                    }
                    k(arrayList2, mVarArr2[i11], pVar2.f3667c[i11], false);
                    i11++;
                }
                if (this.u) {
                    int i12 = 0;
                    while (i12 < f()) {
                        int i13 = i12 + 1;
                        k(arrayList, new m(i12, i13), new o(0), true);
                        i12 = i13;
                    }
                }
                int f10 = f();
                k(arrayList, new m(0, f10), this.f3653v, false);
                k(arrayList2, new m(f10, 0), this.f3654w, false);
                i[] q10 = q(arrayList);
                i[] q11 = q(arrayList2);
                LogPrinter logPrinter = GridLayout.f3611q;
                Object[] objArr = (Object[]) Array.newInstance(q10.getClass().getComponentType(), q10.length + q11.length);
                System.arraycopy(q10, 0, objArr, 0, q10.length);
                System.arraycopy(q11, 0, objArr, q10.length, q11.length);
                this.f3646n = (i[]) objArr;
            }
            if (!this.f3647o) {
                if (this.f3639f == null) {
                    this.f3639f = d(true);
                }
                if (!this.f3640g) {
                    b(this.f3639f, true);
                    this.f3640g = true;
                }
                if (this.h == null) {
                    this.h = d(false);
                }
                if (!this.f3641i) {
                    b(this.h, false);
                    this.f3641i = true;
                }
                this.f3647o = true;
            }
            return this.f3646n;
        }

        public final int f() {
            return Math.max(this.f3635b, i());
        }

        public final p<q, l> g() {
            q qVar;
            int measuredHeight;
            int e10;
            int i10;
            int i11;
            q qVar2;
            p<q, l> pVar = this.f3637d;
            boolean z10 = this.f3634a;
            GridLayout gridLayout = GridLayout.this;
            if (pVar == null) {
                j jVar = new j(q.class, l.class);
                int childCount = gridLayout.getChildCount();
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = gridLayout.getChildAt(i12);
                    LogPrinter logPrinter = GridLayout.f3611q;
                    n nVar = (n) childAt.getLayoutParams();
                    if (z10) {
                        qVar2 = nVar.f3663b;
                    } else {
                        qVar2 = nVar.f3662a;
                    }
                    jVar.add(Pair.create(qVar2, qVar2.a(z10).b()));
                }
                this.f3637d = jVar.i();
            }
            if (!this.f3638e) {
                for (l lVar : this.f3637d.f3667c) {
                    lVar.c();
                }
                int childCount2 = gridLayout.getChildCount();
                for (int i13 = 0; i13 < childCount2; i13++) {
                    View childAt2 = gridLayout.getChildAt(i13);
                    LogPrinter logPrinter2 = GridLayout.f3611q;
                    n nVar2 = (n) childAt2.getLayoutParams();
                    if (z10) {
                        qVar = nVar2.f3663b;
                    } else {
                        qVar = nVar2.f3662a;
                    }
                    if (childAt2.getVisibility() == 8) {
                        e10 = 0;
                    } else {
                        if (z10) {
                            measuredHeight = childAt2.getMeasuredWidth();
                        } else {
                            measuredHeight = childAt2.getMeasuredHeight();
                        }
                        e10 = gridLayout.e(childAt2, z10, false) + gridLayout.e(childAt2, z10, true) + measuredHeight;
                    }
                    if (qVar.f3672d == 0.0f) {
                        i10 = 0;
                    } else {
                        if (this.f3652t == null) {
                            this.f3652t = new int[gridLayout.getChildCount()];
                        }
                        i10 = this.f3652t[i13];
                    }
                    int i14 = e10 + i10;
                    p<q, l> pVar2 = this.f3637d;
                    l lVar2 = pVar2.f3667c[pVar2.f3665a[i13]];
                    int i15 = lVar2.f3658c;
                    if (qVar.f3671c == GridLayout.f3618y && qVar.f3672d == 0.0f) {
                        i11 = 0;
                    } else {
                        i11 = 2;
                    }
                    lVar2.f3658c = i11 & i15;
                    int a10 = qVar.a(z10).a(childAt2, i14, i0.a(gridLayout));
                    lVar2.b(a10, i14 - a10);
                }
                this.f3638e = true;
            }
            return this.f3637d;
        }

        public final int[] h() {
            q qVar;
            boolean z10;
            q qVar2;
            if (this.f3648p == null) {
                this.f3648p = new int[f() + 1];
            }
            if (!this.f3649q) {
                int[] iArr = this.f3648p;
                boolean z11 = this.f3651s;
                GridLayout gridLayout = GridLayout.this;
                float f10 = 0.0f;
                boolean z12 = this.f3634a;
                if (!z11) {
                    int childCount = gridLayout.getChildCount();
                    int i10 = 0;
                    while (true) {
                        if (i10 < childCount) {
                            View childAt = gridLayout.getChildAt(i10);
                            if (childAt.getVisibility() != 8) {
                                n nVar = (n) childAt.getLayoutParams();
                                if (z12) {
                                    qVar2 = nVar.f3663b;
                                } else {
                                    qVar2 = nVar.f3662a;
                                }
                                if (qVar2.f3672d != 0.0f) {
                                    z10 = true;
                                    break;
                                }
                            }
                            i10++;
                        } else {
                            z10 = false;
                            break;
                        }
                    }
                    this.f3650r = z10;
                    this.f3651s = true;
                }
                if (!this.f3650r) {
                    p(e(), iArr, true);
                } else {
                    if (this.f3652t == null) {
                        this.f3652t = new int[gridLayout.getChildCount()];
                    }
                    Arrays.fill(this.f3652t, 0);
                    p(e(), iArr, true);
                    int childCount2 = (gridLayout.getChildCount() * this.f3653v.f3664a) + 1;
                    if (childCount2 >= 2) {
                        int childCount3 = gridLayout.getChildCount();
                        for (int i11 = 0; i11 < childCount3; i11++) {
                            View childAt2 = gridLayout.getChildAt(i11);
                            if (childAt2.getVisibility() != 8) {
                                n nVar2 = (n) childAt2.getLayoutParams();
                                if (z12) {
                                    qVar = nVar2.f3663b;
                                } else {
                                    qVar = nVar2.f3662a;
                                }
                                f10 += qVar.f3672d;
                            }
                        }
                        int i12 = -1;
                        boolean z13 = true;
                        int i13 = 0;
                        while (i13 < childCount2) {
                            int i14 = (int) ((i13 + childCount2) / 2);
                            m();
                            o(i14, f10);
                            boolean p10 = p(e(), iArr, false);
                            if (p10) {
                                i13 = i14 + 1;
                                i12 = i14;
                            } else {
                                childCount2 = i14;
                            }
                            z13 = p10;
                        }
                        if (i12 > 0 && !z13) {
                            m();
                            o(i12, f10);
                            p(e(), iArr, true);
                        }
                    }
                }
                if (!this.u) {
                    int i15 = iArr[0];
                    int length = iArr.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        iArr[i16] = iArr[i16] - i15;
                    }
                }
                this.f3649q = true;
            }
            return this.f3648p;
        }

        public final int i() {
            q qVar;
            int i10 = Integer.MIN_VALUE;
            if (this.f3636c == Integer.MIN_VALUE) {
                GridLayout gridLayout = GridLayout.this;
                int childCount = gridLayout.getChildCount();
                int i11 = -1;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = gridLayout.getChildAt(i12);
                    LogPrinter logPrinter = GridLayout.f3611q;
                    n nVar = (n) childAt.getLayoutParams();
                    if (this.f3634a) {
                        qVar = nVar.f3663b;
                    } else {
                        qVar = nVar.f3662a;
                    }
                    m mVar = qVar.f3670b;
                    int max = Math.max(i11, mVar.f3659a);
                    int i13 = mVar.f3660b;
                    i11 = Math.max(Math.max(max, i13), i13 - mVar.f3659a);
                }
                if (i11 != -1) {
                    i10 = i11;
                }
                this.f3636c = Math.max(0, i10);
            }
            return this.f3636c;
        }

        public final int j(int i10) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            o oVar = this.f3654w;
            o oVar2 = this.f3653v;
            if (mode != Integer.MIN_VALUE) {
                if (mode != 0) {
                    if (mode != 1073741824) {
                        return 0;
                    }
                    oVar2.f3664a = size;
                    oVar.f3664a = -size;
                    this.f3649q = false;
                    return h()[f()];
                }
                oVar2.f3664a = 0;
                oVar.f3664a = -100000;
                this.f3649q = false;
                return h()[f()];
            }
            oVar2.f3664a = 0;
            oVar.f3664a = -size;
            this.f3649q = false;
            return h()[f()];
        }

        public final void l() {
            this.f3636c = Integer.MIN_VALUE;
            this.f3637d = null;
            this.f3639f = null;
            this.h = null;
            this.f3642j = null;
            this.f3644l = null;
            this.f3646n = null;
            this.f3648p = null;
            this.f3652t = null;
            this.f3651s = false;
            m();
        }

        public final void m() {
            this.f3638e = false;
            this.f3640g = false;
            this.f3641i = false;
            this.f3643k = false;
            this.f3645m = false;
            this.f3647o = false;
            this.f3649q = false;
        }

        public final void n(int i10) {
            String str;
            if (i10 != Integer.MIN_VALUE && i10 < i()) {
                if (this.f3634a) {
                    str = "column";
                } else {
                    str = "row";
                }
                GridLayout.g(str.concat("Count must be greater than or equal to the maximum of all grid indices (and spans) defined in the LayoutParams of each child"));
                throw null;
            }
            this.f3635b = i10;
        }

        public final void o(int i10, float f10) {
            q qVar;
            Arrays.fill(this.f3652t, 0);
            GridLayout gridLayout = GridLayout.this;
            int childCount = gridLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = gridLayout.getChildAt(i11);
                if (childAt.getVisibility() != 8) {
                    gridLayout.getClass();
                    n nVar = (n) childAt.getLayoutParams();
                    if (this.f3634a) {
                        qVar = nVar.f3663b;
                    } else {
                        qVar = nVar.f3662a;
                    }
                    float f11 = qVar.f3672d;
                    if (f11 != 0.0f) {
                        int round = Math.round((i10 * f11) / f10);
                        this.f3652t[i11] = round;
                        i10 -= round;
                        f10 -= f11;
                    }
                }
            }
        }

        public final boolean p(i[] iVarArr, int[] iArr, boolean z10) {
            String str;
            boolean z11;
            boolean z12;
            if (this.f3634a) {
                str = "horizontal";
            } else {
                str = "vertical";
            }
            boolean z13 = true;
            int f10 = f() + 1;
            boolean[] zArr = null;
            int i10 = 0;
            while (i10 < iVarArr.length) {
                Arrays.fill(iArr, 0);
                for (int i11 = 0; i11 < f10; i11++) {
                    boolean z14 = false;
                    for (i iVar : iVarArr) {
                        if (iVar.f3631c) {
                            m mVar = iVar.f3629a;
                            int i12 = iArr[mVar.f3659a] + iVar.f3630b.f3664a;
                            int i13 = mVar.f3660b;
                            if (i12 > iArr[i13]) {
                                iArr[i13] = i12;
                                z12 = z13;
                                z14 |= z12;
                            }
                        }
                        z12 = false;
                        z14 |= z12;
                    }
                    if (!z14) {
                        if (zArr != null) {
                            ArrayList arrayList = new ArrayList();
                            ArrayList arrayList2 = new ArrayList();
                            for (int i14 = 0; i14 < iVarArr.length; i14++) {
                                i iVar2 = iVarArr[i14];
                                if (zArr[i14]) {
                                    arrayList.add(iVar2);
                                }
                                if (!iVar2.f3631c) {
                                    arrayList2.add(iVar2);
                                }
                            }
                            Printer printer = GridLayout.this.f3627p;
                            StringBuilder m4 = a2.p.m(str, " constraints: ");
                            m4.append(a(arrayList));
                            m4.append(" are inconsistent; permanently removing: ");
                            m4.append(a(arrayList2));
                            m4.append(". ");
                            printer.println(m4.toString());
                        }
                        return z13;
                    }
                }
                if (!z10) {
                    return false;
                }
                boolean[] zArr2 = new boolean[iVarArr.length];
                for (int i15 = 0; i15 < f10; i15++) {
                    int length = iVarArr.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        boolean z15 = zArr2[i16];
                        i iVar3 = iVarArr[i16];
                        if (iVar3.f3631c) {
                            m mVar2 = iVar3.f3629a;
                            int i17 = iArr[mVar2.f3659a] + iVar3.f3630b.f3664a;
                            int i18 = mVar2.f3660b;
                            if (i17 > iArr[i18]) {
                                iArr[i18] = i17;
                                z11 = true;
                                zArr2[i16] = z15 | z11;
                            }
                        }
                        z11 = false;
                        zArr2[i16] = z15 | z11;
                    }
                }
                if (i10 == 0) {
                    zArr = zArr2;
                }
                int i19 = 0;
                while (true) {
                    if (i19 >= iVarArr.length) {
                        break;
                    }
                    if (zArr2[i19]) {
                        i iVar4 = iVarArr[i19];
                        m mVar3 = iVar4.f3629a;
                        if (mVar3.f3659a >= mVar3.f3660b) {
                            iVar4.f3631c = false;
                            break;
                        }
                    }
                    i19++;
                }
                i10++;
                z13 = true;
            }
            return z13;
        }

        public final i[] q(ArrayList arrayList) {
            androidx.gridlayout.widget.b bVar = new androidx.gridlayout.widget.b(this, (i[]) arrayList.toArray(new i[arrayList.size()]));
            int length = bVar.f3677c.length;
            for (int i10 = 0; i10 < length; i10++) {
                bVar.a(i10);
            }
            return bVar.f3675a;
        }
    }

    /* loaded from: classes.dex */
    public static class l {

        /* renamed from: a, reason: collision with root package name */
        public int f3656a;

        /* renamed from: b, reason: collision with root package name */
        public int f3657b;

        /* renamed from: c, reason: collision with root package name */
        public int f3658c;

        public l() {
            c();
        }

        public int a(GridLayout gridLayout, View view, h hVar, int i10, boolean z10) {
            return this.f3656a - hVar.a(view, i10, i0.a(gridLayout));
        }

        public void b(int i10, int i11) {
            this.f3656a = Math.max(this.f3656a, i10);
            this.f3657b = Math.max(this.f3657b, i11);
        }

        public void c() {
            this.f3656a = Integer.MIN_VALUE;
            this.f3657b = Integer.MIN_VALUE;
            this.f3658c = 2;
        }

        public int d(boolean z10) {
            boolean z11;
            if (!z10) {
                int i10 = this.f3658c;
                LogPrinter logPrinter = GridLayout.f3611q;
                if ((i10 & 2) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    return 100000;
                }
            }
            return this.f3656a + this.f3657b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Bounds{before=");
            sb2.append(this.f3656a);
            sb2.append(", after=");
            return androidx.activity.b.g(sb2, this.f3657b, '}');
        }
    }

    /* loaded from: classes.dex */
    public static final class m {

        /* renamed from: a, reason: collision with root package name */
        public final int f3659a;

        /* renamed from: b, reason: collision with root package name */
        public final int f3660b;

        public m(int i10, int i11) {
            this.f3659a = i10;
            this.f3660b = i11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || m.class != obj.getClass()) {
                return false;
            }
            m mVar = (m) obj;
            if (this.f3660b == mVar.f3660b && this.f3659a == mVar.f3659a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (this.f3659a * 31) + this.f3660b;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(this.f3659a);
            sb2.append(", ");
            return a0.f.k(sb2, this.f3660b, "]");
        }
    }

    /* loaded from: classes.dex */
    public static final class p<K, V> {

        /* renamed from: a, reason: collision with root package name */
        public final int[] f3665a;

        /* renamed from: b, reason: collision with root package name */
        public final K[] f3666b;

        /* renamed from: c, reason: collision with root package name */
        public final V[] f3667c;

        public p(K[] kArr, V[] vArr) {
            int length = kArr.length;
            int[] iArr = new int[length];
            HashMap hashMap = new HashMap();
            for (int i10 = 0; i10 < length; i10++) {
                K k10 = kArr[i10];
                Integer num = (Integer) hashMap.get(k10);
                if (num == null) {
                    num = Integer.valueOf(hashMap.size());
                    hashMap.put(k10, num);
                }
                iArr[i10] = num.intValue();
            }
            this.f3665a = iArr;
            this.f3666b = (K[]) a(kArr, iArr);
            this.f3667c = (V[]) a(vArr, iArr);
        }

        public static <K> K[] a(K[] kArr, int[] iArr) {
            int length = kArr.length;
            Class<?> componentType = kArr.getClass().getComponentType();
            LogPrinter logPrinter = GridLayout.f3611q;
            int i10 = -1;
            for (int i11 : iArr) {
                i10 = Math.max(i10, i11);
            }
            K[] kArr2 = (K[]) ((Object[]) Array.newInstance(componentType, i10 + 1));
            for (int i12 = 0; i12 < length; i12++) {
                kArr2[iArr[i12]] = kArr[i12];
            }
            return kArr2;
        }
    }

    /* loaded from: classes.dex */
    public static class q {

        /* renamed from: e, reason: collision with root package name */
        public static final q f3668e = GridLayout.l(Integer.MIN_VALUE, 1, GridLayout.f3618y, 0.0f);

        /* renamed from: a, reason: collision with root package name */
        public final boolean f3669a;

        /* renamed from: b, reason: collision with root package name */
        public final m f3670b;

        /* renamed from: c, reason: collision with root package name */
        public final h f3671c;

        /* renamed from: d, reason: collision with root package name */
        public final float f3672d;

        public q(boolean z10, m mVar, h hVar, float f10) {
            this.f3669a = z10;
            this.f3670b = mVar;
            this.f3671c = hVar;
            this.f3672d = f10;
        }

        public final h a(boolean z10) {
            b bVar = GridLayout.f3618y;
            h hVar = this.f3671c;
            if (hVar != bVar) {
                return hVar;
            }
            if (this.f3672d == 0.0f) {
                if (z10) {
                    return GridLayout.B;
                }
                return GridLayout.G;
            }
            return GridLayout.H;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || q.class != obj.getClass()) {
                return false;
            }
            q qVar = (q) obj;
            if (this.f3671c.equals(qVar.f3671c) && this.f3670b.equals(qVar.f3670b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f3671c.hashCode() + (this.f3670b.hashCode() * 31);
        }
    }

    static {
        c cVar = new c();
        d dVar = new d();
        f3619z = cVar;
        A = dVar;
        B = cVar;
        C = dVar;
        D = new androidx.gridlayout.widget.a(cVar, dVar);
        E = new androidx.gridlayout.widget.a(dVar, cVar);
        F = new e();
        G = new f();
        H = new g();
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f3620a = new k(true);
        this.f3621b = new k(false);
        this.f3622c = 0;
        this.f3623d = false;
        this.f3624e = 1;
        this.f3626i = 0;
        this.f3627p = f3611q;
        this.f3625f = context.getResources().getDimensionPixelOffset(R.dimen.default_gap);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, fe.b.f13773i);
        try {
            setRowCount(obtainStyledAttributes.getInt(f3614t, Integer.MIN_VALUE));
            setColumnCount(obtainStyledAttributes.getInt(u, Integer.MIN_VALUE));
            setOrientation(obtainStyledAttributes.getInt(f3613s, 0));
            setUseDefaultMargins(obtainStyledAttributes.getBoolean(f3615v, false));
            setAlignmentMode(obtainStyledAttributes.getInt(0, 1));
            setRowOrderPreserved(obtainStyledAttributes.getBoolean(f3616w, true));
            setColumnOrderPreserved(obtainStyledAttributes.getBoolean(f3617x, true));
        } finally {
            obtainStyledAttributes.recycle();
        }
    }

    public static h d(int i10, boolean z10) {
        int i11;
        int i12;
        if (z10) {
            i11 = 7;
        } else {
            i11 = 112;
        }
        if (z10) {
            i12 = 0;
        } else {
            i12 = 4;
        }
        int i13 = (i10 & i11) >> i12;
        if (i13 != 1) {
            if (i13 != 3) {
                if (i13 != 5) {
                    if (i13 != 7) {
                        if (i13 != 8388611) {
                            if (i13 != 8388613) {
                                return f3618y;
                            }
                            return C;
                        }
                        return B;
                    }
                    return H;
                }
                if (z10) {
                    return E;
                }
                return A;
            }
            if (z10) {
                return D;
            }
            return f3619z;
        }
        return F;
    }

    public static void g(String str) {
        throw new IllegalArgumentException(a0.f.h(str, ". "));
    }

    public static void k(n nVar, int i10, int i11, int i12, int i13) {
        m mVar = new m(i10, i11 + i10);
        q qVar = nVar.f3662a;
        nVar.f3662a = new q(qVar.f3669a, mVar, qVar.f3671c, qVar.f3672d);
        m mVar2 = new m(i12, i13 + i12);
        q qVar2 = nVar.f3663b;
        nVar.f3663b = new q(qVar2.f3669a, mVar2, qVar2.f3671c, qVar2.f3672d);
    }

    public static q l(int i10, int i11, h hVar, float f10) {
        boolean z10;
        if (i10 != Integer.MIN_VALUE) {
            z10 = true;
        } else {
            z10 = false;
        }
        return new q(z10, new m(i10, i11 + i10), hVar, f10);
    }

    public final void a(n nVar, boolean z10) {
        String str;
        q qVar;
        k kVar;
        if (z10) {
            str = "column";
        } else {
            str = "row";
        }
        if (z10) {
            qVar = nVar.f3663b;
        } else {
            qVar = nVar.f3662a;
        }
        m mVar = qVar.f3670b;
        int i10 = mVar.f3659a;
        if (i10 != Integer.MIN_VALUE && i10 < 0) {
            g(str.concat(" indices must be positive"));
            throw null;
        }
        if (z10) {
            kVar = this.f3620a;
        } else {
            kVar = this.f3621b;
        }
        int i11 = kVar.f3635b;
        if (i11 != Integer.MIN_VALUE) {
            int i12 = mVar.f3660b;
            if (i12 <= i11) {
                if (i12 - i10 > i11) {
                    g(str + " span mustn't exceed the " + str + " count");
                    throw null;
                }
                return;
            }
            g(str + " indices (start + span) mustn't exceed the " + str + " count");
            throw null;
        }
    }

    public final int b() {
        int childCount = getChildCount();
        int i10 = 1;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                i10 = ((n) childAt.getLayoutParams()).hashCode() + (i10 * 31);
            }
        }
        return i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0092 A[EDGE_INSN: B:58:0x0092->B:32:0x0092 BREAK  A[LOOP:1: B:34:0x0070->B:51:0x0070], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c() {
        boolean z10;
        k kVar;
        q qVar;
        q qVar2;
        boolean z11;
        int i10;
        int i11 = this.f3626i;
        if (i11 == 0) {
            if (this.f3622c == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                kVar = this.f3620a;
            } else {
                kVar = this.f3621b;
            }
            int i12 = kVar.f3635b;
            if (i12 == Integer.MIN_VALUE) {
                i12 = 0;
            }
            int[] iArr = new int[i12];
            int childCount = getChildCount();
            int i13 = 0;
            int i14 = 0;
            for (int i15 = 0; i15 < childCount; i15++) {
                n nVar = (n) getChildAt(i15).getLayoutParams();
                if (z10) {
                    qVar = nVar.f3662a;
                } else {
                    qVar = nVar.f3663b;
                }
                m mVar = qVar.f3670b;
                int i16 = mVar.f3660b;
                int i17 = mVar.f3659a;
                int i18 = i16 - i17;
                boolean z12 = qVar.f3669a;
                if (z12) {
                    i13 = i17;
                }
                if (z10) {
                    qVar2 = nVar.f3663b;
                } else {
                    qVar2 = nVar.f3662a;
                }
                m mVar2 = qVar2.f3670b;
                int i19 = mVar2.f3660b;
                int i20 = mVar2.f3659a;
                int i21 = i19 - i20;
                boolean z13 = qVar2.f3669a;
                if (i12 != 0) {
                    if (z13) {
                        i10 = Math.min(i20, i12);
                    } else {
                        i10 = 0;
                    }
                    i21 = Math.min(i21, i12 - i10);
                }
                if (z13) {
                    i14 = i20;
                }
                if (i12 != 0) {
                    if (!z12 || !z13) {
                        while (true) {
                            int i22 = i14 + i21;
                            if (i22 <= i12) {
                                for (int i23 = i14; i23 < i22; i23++) {
                                    if (iArr[i23] <= i13) {
                                    }
                                }
                                z11 = true;
                                if (!z11) {
                                    break;
                                }
                                if (z13) {
                                    i13++;
                                } else if (i22 <= i12) {
                                    i14++;
                                } else {
                                    i13++;
                                    i14 = 0;
                                }
                            }
                            z11 = false;
                            if (!z11) {
                            }
                        }
                    }
                    Arrays.fill(iArr, Math.min(i14, i12), Math.min(i14 + i21, i12), i13 + i18);
                }
                if (z10) {
                    k(nVar, i13, i18, i14, i21);
                } else {
                    k(nVar, i14, i21, i13, i18);
                }
                i14 += i21;
            }
            this.f3626i = b();
            return;
        }
        if (i11 != b()) {
            this.f3627p.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            h();
            c();
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof n)) {
            return false;
        }
        n nVar = (n) layoutParams;
        a(nVar, true);
        a(nVar, false);
        return true;
    }

    public final int e(View view, boolean z10, boolean z11) {
        k kVar;
        int[] iArr;
        q qVar;
        int i10;
        if (this.f3624e == 1) {
            return f(view, z10, z11);
        }
        if (z10) {
            kVar = this.f3620a;
        } else {
            kVar = this.f3621b;
        }
        if (z11) {
            if (kVar.f3642j == null) {
                kVar.f3642j = new int[kVar.f() + 1];
            }
            if (!kVar.f3643k) {
                kVar.c(true);
                kVar.f3643k = true;
            }
            iArr = kVar.f3642j;
        } else {
            if (kVar.f3644l == null) {
                kVar.f3644l = new int[kVar.f() + 1];
            }
            if (!kVar.f3645m) {
                kVar.c(false);
                kVar.f3645m = true;
            }
            iArr = kVar.f3644l;
        }
        n nVar = (n) view.getLayoutParams();
        if (z10) {
            qVar = nVar.f3663b;
        } else {
            qVar = nVar.f3662a;
        }
        m mVar = qVar.f3670b;
        if (z11) {
            i10 = mVar.f3659a;
        } else {
            i10 = mVar.f3660b;
        }
        return iArr[i10];
    }

    public final int f(View view, boolean z10, boolean z11) {
        int i10;
        q qVar;
        k kVar;
        boolean z12;
        n nVar = (n) view.getLayoutParams();
        if (z10) {
            if (z11) {
                i10 = ((ViewGroup.MarginLayoutParams) nVar).leftMargin;
            } else {
                i10 = ((ViewGroup.MarginLayoutParams) nVar).rightMargin;
            }
        } else if (z11) {
            i10 = ((ViewGroup.MarginLayoutParams) nVar).topMargin;
        } else {
            i10 = ((ViewGroup.MarginLayoutParams) nVar).bottomMargin;
        }
        if (i10 == Integer.MIN_VALUE) {
            if (this.f3623d) {
                if (z10) {
                    qVar = nVar.f3663b;
                } else {
                    qVar = nVar.f3662a;
                }
                if (z10) {
                    kVar = this.f3620a;
                } else {
                    kVar = this.f3621b;
                }
                m mVar = qVar.f3670b;
                if (z10) {
                    WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                    if (e0.e.d(this) == 1) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        if (!z11) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                    }
                }
                if (z11) {
                    int i11 = mVar.f3659a;
                } else {
                    int i12 = mVar.f3660b;
                    kVar.f();
                }
                if (view.getClass() != v1.a.class && view.getClass() != Space.class) {
                    return this.f3625f / 2;
                }
            }
            return 0;
        }
        return i10;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new n();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new n(getContext(), attributeSet);
    }

    public int getAlignmentMode() {
        return this.f3624e;
    }

    public int getColumnCount() {
        return this.f3620a.f();
    }

    public int getOrientation() {
        return this.f3622c;
    }

    public Printer getPrinter() {
        return this.f3627p;
    }

    public int getRowCount() {
        return this.f3621b.f();
    }

    public boolean getUseDefaultMargins() {
        return this.f3623d;
    }

    public final void h() {
        this.f3626i = 0;
        k kVar = this.f3620a;
        if (kVar != null) {
            kVar.l();
        }
        k kVar2 = this.f3621b;
        if (kVar2 != null) {
            kVar2.l();
        }
        if (kVar != null && kVar2 != null) {
            kVar.m();
            kVar2.m();
        }
    }

    public final void i(View view, int i10, int i11, int i12, int i13) {
        view.measure(ViewGroup.getChildMeasureSpec(i10, e(view, true, false) + e(view, true, true), i12), ViewGroup.getChildMeasureSpec(i11, e(view, false, false) + e(view, false, true), i13));
    }

    public final void j(int i10, int i11, boolean z10) {
        boolean z11;
        q qVar;
        k kVar;
        int childCount = getChildCount();
        for (int i12 = 0; i12 < childCount; i12++) {
            View childAt = getChildAt(i12);
            if (childAt.getVisibility() != 8) {
                n nVar = (n) childAt.getLayoutParams();
                if (z10) {
                    i(childAt, i10, i11, ((ViewGroup.MarginLayoutParams) nVar).width, ((ViewGroup.MarginLayoutParams) nVar).height);
                } else {
                    if (this.f3622c == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        qVar = nVar.f3663b;
                    } else {
                        qVar = nVar.f3662a;
                    }
                    if (qVar.a(z11) == H) {
                        if (z11) {
                            kVar = this.f3620a;
                        } else {
                            kVar = this.f3621b;
                        }
                        int[] h10 = kVar.h();
                        m mVar = qVar.f3670b;
                        int e10 = (h10[mVar.f3660b] - h10[mVar.f3659a]) - (e(childAt, z11, false) + e(childAt, z11, true));
                        if (z11) {
                            i(childAt, i10, i11, e10, ((ViewGroup.MarginLayoutParams) nVar).height);
                        } else {
                            i(childAt, i10, i11, ((ViewGroup.MarginLayoutParams) nVar).width, e10);
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int[] iArr;
        k kVar;
        int i14;
        boolean z11;
        int i15;
        boolean z12;
        int i16;
        View view;
        GridLayout gridLayout = this;
        c();
        int i17 = i12 - i10;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int i18 = (i17 - paddingLeft) - paddingRight;
        k kVar2 = gridLayout.f3620a;
        kVar2.f3653v.f3664a = i18;
        kVar2.f3654w.f3664a = -i18;
        boolean z13 = false;
        kVar2.f3649q = false;
        kVar2.h();
        int i19 = ((i13 - i11) - paddingTop) - paddingBottom;
        k kVar3 = gridLayout.f3621b;
        kVar3.f3653v.f3664a = i19;
        kVar3.f3654w.f3664a = -i19;
        kVar3.f3649q = false;
        kVar3.h();
        int[] h10 = kVar2.h();
        int[] h11 = kVar3.h();
        int childCount = getChildCount();
        int i20 = 0;
        while (i20 < childCount) {
            View childAt = gridLayout.getChildAt(i20);
            if (childAt.getVisibility() == 8) {
                i14 = i20;
                i15 = childCount;
                kVar = kVar2;
                z11 = z13;
                iArr = h10;
            } else {
                n nVar = (n) childAt.getLayoutParams();
                q qVar = nVar.f3663b;
                q qVar2 = nVar.f3662a;
                m mVar = qVar.f3670b;
                m mVar2 = qVar2.f3670b;
                int i21 = childCount;
                int i22 = h10[mVar.f3659a];
                int i23 = h11[mVar2.f3659a];
                int i24 = h10[mVar.f3660b];
                int i25 = h11[mVar2.f3660b];
                int i26 = i24 - i22;
                int i27 = i25 - i23;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                iArr = h10;
                h a10 = qVar.a(true);
                h a11 = qVar2.a(false);
                p<q, l> g4 = kVar2.g();
                l lVar = g4.f3667c[g4.f3665a[i20]];
                p<q, l> g10 = kVar3.g();
                kVar = kVar2;
                l lVar2 = g10.f3667c[g10.f3665a[i20]];
                i14 = i20;
                int d5 = a10.d(childAt, i26 - lVar.d(true));
                int d10 = a11.d(childAt, i27 - lVar2.d(true));
                int e10 = gridLayout.e(childAt, true, true);
                int e11 = gridLayout.e(childAt, false, true);
                int e12 = gridLayout.e(childAt, true, false);
                int i28 = e10 + e12;
                int e13 = e11 + gridLayout.e(childAt, false, false);
                z11 = false;
                i15 = i21;
                int a12 = lVar.a(this, childAt, a10, measuredWidth + i28, true);
                int a13 = lVar2.a(this, childAt, a11, measuredHeight + e13, false);
                int e14 = a10.e(measuredWidth, i26 - i28);
                int e15 = a11.e(measuredHeight, i27 - e13);
                int i29 = i22 + d5 + a12;
                WeakHashMap<View, p0> weakHashMap = e0.f32846a;
                if (e0.e.d(this) == 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!z12) {
                    i16 = paddingLeft + e10 + i29;
                } else {
                    i16 = (((i17 - e14) - paddingRight) - e12) - i29;
                }
                int i30 = i16;
                int i31 = paddingTop + i23 + d10 + a13 + e11;
                if (e14 == childAt.getMeasuredWidth() && e15 == childAt.getMeasuredHeight()) {
                    view = childAt;
                } else {
                    view = childAt;
                    view.measure(View.MeasureSpec.makeMeasureSpec(e14, 1073741824), View.MeasureSpec.makeMeasureSpec(e15, 1073741824));
                }
                view.layout(i30, i31, e14 + i30, e15 + i31);
            }
            i20 = i14 + 1;
            gridLayout = this;
            h10 = iArr;
            kVar2 = kVar;
            childCount = i15;
            z13 = z11;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int j10;
        int j11;
        c();
        k kVar = this.f3621b;
        k kVar2 = this.f3620a;
        if (kVar2 != null && kVar != null) {
            kVar2.m();
            kVar.m();
        }
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingRight) + i10), View.MeasureSpec.getMode(i10));
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingBottom) + i11), View.MeasureSpec.getMode(i11));
        j(makeMeasureSpec, makeMeasureSpec2, true);
        if (this.f3622c == 0) {
            j11 = kVar2.j(makeMeasureSpec);
            j(makeMeasureSpec, makeMeasureSpec2, false);
            j10 = kVar.j(makeMeasureSpec2);
        } else {
            j10 = kVar.j(makeMeasureSpec2);
            j(makeMeasureSpec, makeMeasureSpec2, false);
            j11 = kVar2.j(makeMeasureSpec);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(j11 + paddingRight, getSuggestedMinimumWidth()), i10, 0), View.resolveSizeAndState(Math.max(j10 + paddingBottom, getSuggestedMinimumHeight()), i11, 0));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        h();
    }

    public void setAlignmentMode(int i10) {
        this.f3624e = i10;
        requestLayout();
    }

    public void setColumnCount(int i10) {
        this.f3620a.n(i10);
        h();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z10) {
        k kVar = this.f3620a;
        kVar.u = z10;
        kVar.l();
        h();
        requestLayout();
    }

    public void setOrientation(int i10) {
        if (this.f3622c != i10) {
            this.f3622c = i10;
            h();
            requestLayout();
        }
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = f3612r;
        }
        this.f3627p = printer;
    }

    public void setRowCount(int i10) {
        this.f3621b.n(i10);
        h();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z10) {
        k kVar = this.f3621b;
        kVar.u = z10;
        kVar.l();
        h();
        requestLayout();
    }

    public void setUseDefaultMargins(boolean z10) {
        this.f3623d = z10;
        requestLayout();
    }

    /* loaded from: classes.dex */
    public static final class o {

        /* renamed from: a, reason: collision with root package name */
        public int f3664a;

        public o() {
            this.f3664a = Integer.MIN_VALUE;
        }

        public final String toString() {
            return Integer.toString(this.f3664a);
        }

        public o(int i10) {
            this.f3664a = i10;
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof n) {
            return new n((n) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new n((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new n(layoutParams);
    }

    /* loaded from: classes.dex */
    public static class n extends ViewGroup.MarginLayoutParams {

        /* renamed from: c, reason: collision with root package name */
        public static final int f3661c = 1;

        /* renamed from: a, reason: collision with root package name */
        public q f3662a;

        /* renamed from: b, reason: collision with root package name */
        public q f3663b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n() {
            super(-2, -2);
            q qVar = q.f3668e;
            this.f3662a = qVar;
            this.f3663b = qVar;
            setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.f3662a = qVar;
            this.f3663b = qVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || n.class != obj.getClass()) {
                return false;
            }
            n nVar = (n) obj;
            if (this.f3663b.equals(nVar.f3663b) && this.f3662a.equals(nVar.f3662a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f3663b.hashCode() + (this.f3662a.hashCode() * 31);
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i10, int i11) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i10, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i11, -2);
        }

        public n(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            q qVar = q.f3668e;
            this.f3662a = qVar;
            this.f3663b = qVar;
        }

        public n(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            q qVar = q.f3668e;
            this.f3662a = qVar;
            this.f3663b = qVar;
        }

        public n(n nVar) {
            super((ViewGroup.MarginLayoutParams) nVar);
            q qVar = q.f3668e;
            this.f3662a = qVar;
            this.f3663b = qVar;
            this.f3662a = nVar.f3662a;
            this.f3663b = nVar.f3663b;
        }

        public n(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            q qVar = q.f3668e;
            this.f3662a = qVar;
            this.f3663b = qVar;
            int[] iArr = fe.b.f13774p;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
            try {
                int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = obtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = obtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = obtainStyledAttributes.getDimensionPixelSize(5, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = obtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
                obtainStyledAttributes.recycle();
                obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
                try {
                    int i10 = obtainStyledAttributes.getInt(10, 0);
                    int i11 = obtainStyledAttributes.getInt(7, Integer.MIN_VALUE);
                    int i12 = f3661c;
                    this.f3663b = GridLayout.l(i11, obtainStyledAttributes.getInt(8, i12), GridLayout.d(i10, true), obtainStyledAttributes.getFloat(9, 0.0f));
                    this.f3662a = GridLayout.l(obtainStyledAttributes.getInt(11, Integer.MIN_VALUE), obtainStyledAttributes.getInt(12, i12), GridLayout.d(i10, false), obtainStyledAttributes.getFloat(13, 0.0f));
                } finally {
                }
            } finally {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class a implements Printer {
        @Override // android.util.Printer
        public final void println(String str) {
        }
    }

    /* loaded from: classes.dex */
    public static class d extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "TRAILING";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(View view, int i10) {
            return i10;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(View view, int i10, int i11) {
            return i10;
        }
    }

    /* loaded from: classes.dex */
    public static class g extends h {
        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int a(View view, int i10, int i11) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final String c() {
            return "FILL";
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int d(View view, int i10) {
            return 0;
        }

        @Override // androidx.gridlayout.widget.GridLayout.h
        public final int e(int i10, int i11) {
            return i11;
        }
    }

    /* loaded from: classes.dex */
    public static abstract class h {
        public abstract int a(View view, int i10, int i11);

        public l b() {
            return new l();
        }

        public abstract String c();

        public abstract int d(View view, int i10);

        public final String toString() {
            return "Alignment:" + c();
        }

        public int e(int i10, int i11) {
            return i10;
        }
    }
}
