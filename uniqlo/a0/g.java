package a0;

import a0.e;
import a2.p;
import com.google.android.gms.common.api.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: ConstraintWidget.java */
/* loaded from: classes.dex */
public class g {
    public float A;
    public int B;
    public float C;
    public final int[] D;
    public float E;
    public boolean F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public final e K;
    public final e L;
    public final e M;
    public final e N;
    public final e O;
    public final e P;
    public final e Q;
    public final e R;
    public final e[] S;
    public final ArrayList<e> T;
    public final boolean[] U;
    public final b[] V;
    public g W;
    public int X;
    public int Y;
    public float Z;

    /* renamed from: a0, reason: collision with root package name */
    public int f34a0;

    /* renamed from: b, reason: collision with root package name */
    public b0.c f35b;

    /* renamed from: b0, reason: collision with root package name */
    public int f36b0;

    /* renamed from: c, reason: collision with root package name */
    public b0.c f37c;

    /* renamed from: c0, reason: collision with root package name */
    public int f38c0;

    /* renamed from: d0, reason: collision with root package name */
    public int f40d0;
    public int e0;

    /* renamed from: f0, reason: collision with root package name */
    public int f43f0;
    public float g0;

    /* renamed from: h0, reason: collision with root package name */
    public float f45h0;

    /* renamed from: i0, reason: collision with root package name */
    public Object f47i0;

    /* renamed from: j0, reason: collision with root package name */
    public int f49j0;

    /* renamed from: k, reason: collision with root package name */
    public String f50k;

    /* renamed from: k0, reason: collision with root package name */
    public String f51k0;

    /* renamed from: l, reason: collision with root package name */
    public boolean f52l;

    /* renamed from: l0, reason: collision with root package name */
    public int f53l0;

    /* renamed from: m, reason: collision with root package name */
    public boolean f54m;

    /* renamed from: m0, reason: collision with root package name */
    public int f55m0;

    /* renamed from: n, reason: collision with root package name */
    public boolean f56n;

    /* renamed from: n0, reason: collision with root package name */
    public final float[] f57n0;

    /* renamed from: o, reason: collision with root package name */
    public boolean f58o;

    /* renamed from: o0, reason: collision with root package name */
    public final g[] f59o0;

    /* renamed from: p, reason: collision with root package name */
    public int f60p;

    /* renamed from: p0, reason: collision with root package name */
    public final g[] f61p0;

    /* renamed from: q, reason: collision with root package name */
    public int f62q;

    /* renamed from: q0, reason: collision with root package name */
    public int f63q0;

    /* renamed from: r, reason: collision with root package name */
    public int f64r;

    /* renamed from: r0, reason: collision with root package name */
    public int f65r0;

    /* renamed from: s, reason: collision with root package name */
    public int f66s;

    /* renamed from: t, reason: collision with root package name */
    public int f67t;
    public final int[] u;

    /* renamed from: v, reason: collision with root package name */
    public int f68v;

    /* renamed from: w, reason: collision with root package name */
    public int f69w;

    /* renamed from: x, reason: collision with root package name */
    public float f70x;

    /* renamed from: y, reason: collision with root package name */
    public int f71y;

    /* renamed from: z, reason: collision with root package name */
    public int f72z;

    /* renamed from: a, reason: collision with root package name */
    public boolean f33a = false;

    /* renamed from: d, reason: collision with root package name */
    public b0.l f39d = null;

    /* renamed from: e, reason: collision with root package name */
    public b0.n f41e = null;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f42f = {true, true};

    /* renamed from: g, reason: collision with root package name */
    public boolean f44g = true;
    public final boolean h = true;

    /* renamed from: i, reason: collision with root package name */
    public int f46i = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f48j = -1;

    /* compiled from: ConstraintWidget.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f73a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f74b;

        static {
            int[] iArr = new int[b.values().length];
            f74b = iArr;
            try {
                iArr[b.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f74b[b.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f74b[b.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f74b[b.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e.b.values().length];
            f73a = iArr2;
            try {
                iArr2[e.b.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f73a[e.b.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f73a[e.b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f73a[e.b.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f73a[e.b.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f73a[e.b.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f73a[e.b.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f73a[e.b.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f73a[e.b.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    /* compiled from: ConstraintWidget.java */
    /* loaded from: classes.dex */
    public enum b {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public g() {
        new HashMap();
        this.f52l = false;
        this.f54m = false;
        this.f56n = false;
        this.f58o = false;
        this.f60p = -1;
        this.f62q = -1;
        this.f64r = 0;
        this.f66s = 0;
        this.f67t = 0;
        this.u = new int[2];
        this.f68v = 0;
        this.f69w = 0;
        this.f70x = 1.0f;
        this.f71y = 0;
        this.f72z = 0;
        this.A = 1.0f;
        this.B = -1;
        this.C = 1.0f;
        this.D = new int[]{a.e.API_PRIORITY_OTHER, a.e.API_PRIORITY_OTHER};
        this.E = 0.0f;
        this.F = false;
        this.H = false;
        this.I = 0;
        this.J = 0;
        e eVar = new e(this, e.b.LEFT);
        this.K = eVar;
        e eVar2 = new e(this, e.b.TOP);
        this.L = eVar2;
        e eVar3 = new e(this, e.b.RIGHT);
        this.M = eVar3;
        e eVar4 = new e(this, e.b.BOTTOM);
        this.N = eVar4;
        e eVar5 = new e(this, e.b.BASELINE);
        this.O = eVar5;
        e eVar6 = new e(this, e.b.CENTER_X);
        this.P = eVar6;
        e eVar7 = new e(this, e.b.CENTER_Y);
        this.Q = eVar7;
        e eVar8 = new e(this, e.b.CENTER);
        this.R = eVar8;
        this.S = new e[]{eVar, eVar3, eVar2, eVar4, eVar5, eVar8};
        ArrayList<e> arrayList = new ArrayList<>();
        this.T = arrayList;
        this.U = new boolean[2];
        b bVar = b.FIXED;
        this.V = new b[]{bVar, bVar};
        this.W = null;
        this.X = 0;
        this.Y = 0;
        this.Z = 0.0f;
        this.f34a0 = -1;
        this.f36b0 = 0;
        this.f38c0 = 0;
        this.f40d0 = 0;
        this.g0 = 0.5f;
        this.f45h0 = 0.5f;
        this.f49j0 = 0;
        this.f51k0 = null;
        this.f53l0 = 0;
        this.f55m0 = 0;
        this.f57n0 = new float[]{-1.0f, -1.0f};
        this.f59o0 = new g[]{null, null};
        this.f61p0 = new g[]{null, null};
        this.f63q0 = -1;
        this.f65r0 = -1;
        arrayList.add(eVar);
        arrayList.add(eVar2);
        arrayList.add(eVar3);
        arrayList.add(eVar4);
        arrayList.add(eVar6);
        arrayList.add(eVar7);
        arrayList.add(eVar8);
        arrayList.add(eVar5);
    }

    public static void H(int i10, int i11, String str, StringBuilder sb2) {
        if (i10 == i11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(i10);
        sb2.append(",\n");
    }

    public static void I(StringBuilder sb2, String str, float f10, float f11) {
        if (f10 == f11) {
            return;
        }
        sb2.append(str);
        sb2.append(" :   ");
        sb2.append(f10);
        sb2.append(",\n");
    }

    public static void p(StringBuilder sb2, String str, int i10, int i11, int i12, int i13, int i14, float f10) {
        sb2.append(str);
        sb2.append(" :  {\n");
        H(i10, 0, "      size", sb2);
        H(i11, 0, "      min", sb2);
        H(i12, a.e.API_PRIORITY_OTHER, "      max", sb2);
        H(i13, 0, "      matchMin", sb2);
        H(i14, 0, "      matchDef", sb2);
        I(sb2, "      matchPercent", f10, 1.0f);
        sb2.append("    },\n");
    }

    public static void q(StringBuilder sb2, String str, e eVar) {
        if (eVar.f29f == null) {
            return;
        }
        p.q(sb2, "    ", str, " : [ '");
        sb2.append(eVar.f29f);
        sb2.append("'");
        if (eVar.h != Integer.MIN_VALUE || eVar.f30g != 0) {
            sb2.append(",");
            sb2.append(eVar.f30g);
            if (eVar.h != Integer.MIN_VALUE) {
                sb2.append(",");
                sb2.append(eVar.h);
                sb2.append(",");
            }
        }
        sb2.append(" ] ,\n");
    }

    public final boolean A() {
        if (this.f44g && this.f49j0 != 8) {
            return true;
        }
        return false;
    }

    public boolean B() {
        if (!this.f52l && (!this.K.f26c || !this.M.f26c)) {
            return false;
        }
        return true;
    }

    public boolean C() {
        if (!this.f54m && (!this.L.f26c || !this.N.f26c)) {
            return false;
        }
        return true;
    }

    public void D() {
        this.K.j();
        this.L.j();
        this.M.j();
        this.N.j();
        this.O.j();
        this.P.j();
        this.Q.j();
        this.R.j();
        this.W = null;
        this.E = 0.0f;
        this.X = 0;
        this.Y = 0;
        this.Z = 0.0f;
        this.f34a0 = -1;
        this.f36b0 = 0;
        this.f38c0 = 0;
        this.f40d0 = 0;
        this.e0 = 0;
        this.f43f0 = 0;
        this.g0 = 0.5f;
        this.f45h0 = 0.5f;
        b bVar = b.FIXED;
        b[] bVarArr = this.V;
        bVarArr[0] = bVar;
        bVarArr[1] = bVar;
        this.f47i0 = null;
        this.f49j0 = 0;
        this.f53l0 = 0;
        this.f55m0 = 0;
        float[] fArr = this.f57n0;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f60p = -1;
        this.f62q = -1;
        int[] iArr = this.D;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f66s = 0;
        this.f67t = 0;
        this.f70x = 1.0f;
        this.A = 1.0f;
        this.f69w = a.e.API_PRIORITY_OTHER;
        this.f72z = a.e.API_PRIORITY_OTHER;
        this.f68v = 0;
        this.f71y = 0;
        this.B = -1;
        this.C = 1.0f;
        boolean[] zArr = this.f42f;
        zArr[0] = true;
        zArr[1] = true;
        this.H = false;
        boolean[] zArr2 = this.U;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f44g = true;
        int[] iArr2 = this.u;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f46i = -1;
        this.f48j = -1;
    }

    public final void E() {
        g gVar = this.W;
        if (gVar != null && (gVar instanceof h)) {
            ((h) gVar).getClass();
        }
        ArrayList<e> arrayList = this.T;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).j();
        }
    }

    public final void F() {
        this.f52l = false;
        this.f54m = false;
        this.f56n = false;
        this.f58o = false;
        ArrayList<e> arrayList = this.T;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            e eVar = arrayList.get(i10);
            eVar.f26c = false;
            eVar.f25b = 0;
        }
    }

    public void G(y.c cVar) {
        this.K.k();
        this.L.k();
        this.M.k();
        this.N.k();
        this.O.k();
        this.R.k();
        this.P.k();
        this.Q.k();
    }

    public final void J(int i10, int i11) {
        if (this.f52l) {
            return;
        }
        this.K.l(i10);
        this.M.l(i11);
        this.f36b0 = i10;
        this.X = i11 - i10;
        this.f52l = true;
    }

    public final void K(int i10, int i11) {
        if (this.f54m) {
            return;
        }
        this.L.l(i10);
        this.N.l(i11);
        this.f38c0 = i10;
        this.Y = i11 - i10;
        if (this.F) {
            this.O.l(i10 + this.f40d0);
        }
        this.f54m = true;
    }

    public final void L(int i10) {
        this.Y = i10;
        int i11 = this.f43f0;
        if (i10 < i11) {
            this.Y = i11;
        }
    }

    public final void M(b bVar) {
        this.V[0] = bVar;
    }

    public final void N(b bVar) {
        this.V[1] = bVar;
    }

    public final void O(int i10) {
        this.X = i10;
        int i11 = this.e0;
        if (i10 < i11) {
            this.X = i11;
        }
    }

    public void P(boolean z10, boolean z11) {
        int i10;
        int i11;
        b0.l lVar = this.f39d;
        boolean z12 = z10 & lVar.f6380g;
        b0.n nVar = this.f41e;
        boolean z13 = z11 & nVar.f6380g;
        int i12 = lVar.h.f6354g;
        int i13 = nVar.h.f6354g;
        int i14 = lVar.f6381i.f6354g;
        int i15 = nVar.f6381i.f6354g;
        int i16 = i15 - i13;
        if (i14 - i12 < 0 || i16 < 0 || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE || i15 == Integer.MIN_VALUE || i15 == Integer.MAX_VALUE) {
            i14 = 0;
            i15 = 0;
            i12 = 0;
            i13 = 0;
        }
        int i17 = i14 - i12;
        int i18 = i15 - i13;
        if (z12) {
            this.f36b0 = i12;
        }
        if (z13) {
            this.f38c0 = i13;
        }
        if (this.f49j0 == 8) {
            this.X = 0;
            this.Y = 0;
            return;
        }
        b[] bVarArr = this.V;
        if (z12) {
            if (bVarArr[0] == b.FIXED && i17 < (i11 = this.X)) {
                i17 = i11;
            }
            this.X = i17;
            int i19 = this.e0;
            if (i17 < i19) {
                this.X = i19;
            }
        }
        if (z13) {
            if (bVarArr[1] == b.FIXED && i18 < (i10 = this.Y)) {
                i18 = i10;
            }
            this.Y = i18;
            int i20 = this.f43f0;
            if (i18 < i20) {
                this.Y = i20;
            }
        }
    }

    public void Q(y.d dVar, boolean z10) {
        int i10;
        int i11;
        b0.n nVar;
        b0.l lVar;
        dVar.getClass();
        int n10 = y.d.n(this.K);
        int n11 = y.d.n(this.L);
        int n12 = y.d.n(this.M);
        int n13 = y.d.n(this.N);
        if (z10 && (lVar = this.f39d) != null) {
            b0.f fVar = lVar.h;
            if (fVar.f6356j) {
                b0.f fVar2 = lVar.f6381i;
                if (fVar2.f6356j) {
                    n10 = fVar.f6354g;
                    n12 = fVar2.f6354g;
                }
            }
        }
        if (z10 && (nVar = this.f41e) != null) {
            b0.f fVar3 = nVar.h;
            if (fVar3.f6356j) {
                b0.f fVar4 = nVar.f6381i;
                if (fVar4.f6356j) {
                    n11 = fVar3.f6354g;
                    n13 = fVar4.f6354g;
                }
            }
        }
        int i12 = n13 - n11;
        if (n12 - n10 < 0 || i12 < 0 || n10 == Integer.MIN_VALUE || n10 == Integer.MAX_VALUE || n11 == Integer.MIN_VALUE || n11 == Integer.MAX_VALUE || n12 == Integer.MIN_VALUE || n12 == Integer.MAX_VALUE || n13 == Integer.MIN_VALUE || n13 == Integer.MAX_VALUE) {
            n10 = 0;
            n11 = 0;
            n12 = 0;
            n13 = 0;
        }
        int i13 = n12 - n10;
        int i14 = n13 - n11;
        this.f36b0 = n10;
        this.f38c0 = n11;
        if (this.f49j0 == 8) {
            this.X = 0;
            this.Y = 0;
            return;
        }
        b[] bVarArr = this.V;
        b bVar = bVarArr[0];
        b bVar2 = b.FIXED;
        if (bVar == bVar2 && i13 < (i11 = this.X)) {
            i13 = i11;
        }
        if (bVarArr[1] == bVar2 && i14 < (i10 = this.Y)) {
            i14 = i10;
        }
        this.X = i13;
        this.Y = i14;
        int i15 = this.f43f0;
        if (i14 < i15) {
            this.Y = i15;
        }
        int i16 = this.e0;
        if (i13 < i16) {
            this.X = i16;
        }
        int i17 = this.f69w;
        if (i17 > 0 && bVar == b.MATCH_CONSTRAINT) {
            this.X = Math.min(this.X, i17);
        }
        int i18 = this.f72z;
        if (i18 > 0 && bVarArr[1] == b.MATCH_CONSTRAINT) {
            this.Y = Math.min(this.Y, i18);
        }
        int i19 = this.X;
        if (i13 != i19) {
            this.f46i = i19;
        }
        int i20 = this.Y;
        if (i14 != i20) {
            this.f48j = i20;
        }
    }

    public final void b(h hVar, y.d dVar, HashSet<g> hashSet, int i10, boolean z10) {
        if (z10) {
            if (!hashSet.contains(this)) {
                return;
            }
            m.a(hVar, dVar, this);
            hashSet.remove(this);
            c(dVar, hVar.W(64));
        }
        if (i10 == 0) {
            HashSet<e> hashSet2 = this.K.f24a;
            if (hashSet2 != null) {
                Iterator<e> it = hashSet2.iterator();
                while (it.hasNext()) {
                    it.next().f27d.b(hVar, dVar, hashSet, i10, true);
                }
            }
            HashSet<e> hashSet3 = this.M.f24a;
            if (hashSet3 != null) {
                Iterator<e> it2 = hashSet3.iterator();
                while (it2.hasNext()) {
                    it2.next().f27d.b(hVar, dVar, hashSet, i10, true);
                }
                return;
            }
            return;
        }
        HashSet<e> hashSet4 = this.L.f24a;
        if (hashSet4 != null) {
            Iterator<e> it3 = hashSet4.iterator();
            while (it3.hasNext()) {
                it3.next().f27d.b(hVar, dVar, hashSet, i10, true);
            }
        }
        HashSet<e> hashSet5 = this.N.f24a;
        if (hashSet5 != null) {
            Iterator<e> it4 = hashSet5.iterator();
            while (it4.hasNext()) {
                it4.next().f27d.b(hVar, dVar, hashSet, i10, true);
            }
        }
        HashSet<e> hashSet6 = this.O.f24a;
        if (hashSet6 != null) {
            Iterator<e> it5 = hashSet6.iterator();
            while (it5.hasNext()) {
                it5.next().f27d.b(hVar, dVar, hashSet, i10, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:364:0x00d8, code lost:
    
        if (r0.d() > r3.J0.get().d()) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0453  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05a0  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0616  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x061b  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x06a0  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0746  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0602  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x04e7  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0520  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(y.d dVar, boolean z10) {
        boolean z11;
        boolean z12;
        boolean z13;
        int i10;
        boolean[] zArr;
        boolean z14;
        boolean[] zArr2;
        boolean z15;
        boolean z16;
        g gVar;
        g gVar2;
        e eVar;
        boolean z17;
        boolean z18;
        int i11;
        int i12;
        int i13;
        int i14;
        b bVar;
        b bVar2;
        boolean z19;
        b bVar3;
        boolean z20;
        float f10;
        b[] bVarArr;
        char c10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean z21;
        int i21;
        boolean z22;
        char c11;
        boolean z23;
        b bVar4;
        b bVar5;
        boolean z24;
        int i22;
        e eVar2;
        boolean z25;
        boolean z26;
        int i23;
        int[] iArr;
        b bVar6;
        e eVar3;
        b bVar7;
        e eVar4;
        y.g gVar3;
        y.g gVar4;
        y.g gVar5;
        y.g gVar6;
        y.g gVar7;
        e eVar5;
        int[] iArr2;
        b[] bVarArr2;
        int i24;
        int i25;
        int i26;
        g gVar8;
        y.d dVar2;
        y.g gVar9;
        y.g gVar10;
        y.g gVar11;
        int i27;
        int i28;
        y.g gVar12;
        y.g gVar13;
        g gVar14;
        y.d dVar3;
        boolean z27;
        y.g gVar15;
        y.g gVar16;
        boolean z28;
        boolean z29;
        g gVar17;
        y.g gVar18;
        g gVar19;
        y.g gVar20;
        boolean z30;
        b0.l lVar;
        b0.f fVar;
        int i29;
        boolean y10;
        boolean z31;
        boolean z32;
        b0.l lVar2;
        b0.n nVar;
        boolean z33;
        boolean z34;
        boolean z35;
        boolean z36;
        e eVar6 = this.K;
        y.g k10 = dVar.k(eVar6);
        e eVar7 = this.M;
        y.g k11 = dVar.k(eVar7);
        e eVar8 = this.L;
        y.g k12 = dVar.k(eVar8);
        e eVar9 = this.N;
        y.g k13 = dVar.k(eVar9);
        e eVar10 = this.O;
        y.g k14 = dVar.k(eVar10);
        g gVar21 = this.W;
        if (gVar21 != null) {
            b[] bVarArr3 = gVar21.V;
            b bVar8 = bVarArr3[0];
            b bVar9 = b.WRAP_CONTENT;
            if (bVar8 == bVar9) {
                z36 = true;
            } else {
                z36 = false;
            }
            if (bVarArr3[1] == bVar9) {
                z11 = true;
            } else {
                z11 = false;
            }
            int i30 = this.f64r;
            if (i30 != 1) {
                if (i30 != 2) {
                    if (i30 != 3) {
                        z12 = z11;
                        z13 = z36;
                    }
                }
                z12 = z11;
                z13 = false;
            } else {
                z13 = z36;
                z12 = false;
            }
            i10 = this.f49j0;
            zArr = this.U;
            if (i10 == 8) {
                ArrayList<e> arrayList = this.T;
                int size = arrayList.size();
                int i31 = 0;
                while (true) {
                    if (i31 < size) {
                        ArrayList<e> arrayList2 = arrayList;
                        HashSet<e> hashSet = arrayList.get(i31).f24a;
                        if (hashSet != null && hashSet.size() > 0) {
                            z35 = true;
                        } else {
                            z35 = false;
                        }
                        if (z35) {
                            z34 = true;
                            break;
                        } else {
                            i31++;
                            arrayList = arrayList2;
                        }
                    } else {
                        z34 = false;
                        break;
                    }
                }
                if (!z34 && !zArr[0] && !zArr[1]) {
                    return;
                }
            }
            z14 = this.f52l;
            if (z14 && !this.f54m) {
                zArr2 = zArr;
            } else {
                boolean z37 = this.h;
                if (z14) {
                    dVar.d(k10, this.f36b0);
                    dVar.d(k11, this.f36b0 + this.X);
                    if (z13 && (gVar2 = this.W) != null) {
                        if (z37) {
                            h hVar = (h) gVar2;
                            WeakReference<e> weakReference = hVar.J0;
                            if (weakReference != null && weakReference.get() != null) {
                                zArr2 = zArr;
                            } else {
                                zArr2 = zArr;
                            }
                            hVar.J0 = new WeakReference<>(eVar6);
                            WeakReference<e> weakReference2 = hVar.L0;
                            if (weakReference2 == null || weakReference2.get() == null || eVar7.d() > hVar.L0.get().d()) {
                                hVar.L0 = new WeakReference<>(eVar7);
                            }
                        } else {
                            zArr2 = zArr;
                            dVar.f(dVar.k(gVar2.M), k11, 0, 5);
                        }
                        if (this.f54m) {
                            dVar.d(k12, this.f38c0);
                            dVar.d(k13, this.f38c0 + this.Y);
                            HashSet<e> hashSet2 = eVar10.f24a;
                            if (hashSet2 != null && hashSet2.size() > 0) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                dVar.d(k14, this.f38c0 + this.f40d0);
                            }
                            if (z12 && (gVar = this.W) != null) {
                                if (z37) {
                                    h hVar2 = (h) gVar;
                                    WeakReference<e> weakReference3 = hVar2.I0;
                                    if (weakReference3 == null || weakReference3.get() == null || eVar8.d() > hVar2.I0.get().d()) {
                                        hVar2.I0 = new WeakReference<>(eVar8);
                                    }
                                    WeakReference<e> weakReference4 = hVar2.K0;
                                    if (weakReference4 == null || weakReference4.get() == null || eVar9.d() > hVar2.K0.get().d()) {
                                        hVar2.K0 = new WeakReference<>(eVar9);
                                    }
                                } else {
                                    z15 = false;
                                    dVar.f(dVar.k(gVar.N), k13, 0, 5);
                                    if (this.f52l && this.f54m) {
                                        this.f52l = z15;
                                        this.f54m = z15;
                                        return;
                                    }
                                }
                            }
                        }
                        z15 = false;
                        if (this.f52l) {
                            this.f52l = z15;
                            this.f54m = z15;
                            return;
                        }
                    }
                }
                zArr2 = zArr;
                if (this.f54m) {
                }
                z15 = false;
                if (this.f52l) {
                }
            }
            boolean[] zArr3 = this.f42f;
            if (!z10 && (lVar2 = this.f39d) != null && (nVar = this.f41e) != null) {
                b0.f fVar2 = lVar2.h;
                eVar = eVar10;
                if (fVar2.f6356j && lVar2.f6381i.f6356j && nVar.h.f6356j && nVar.f6381i.f6356j) {
                    dVar.d(k10, fVar2.f6354g);
                    dVar.d(k11, this.f39d.f6381i.f6354g);
                    dVar.d(k12, this.f41e.h.f6354g);
                    dVar.d(k13, this.f41e.f6381i.f6354g);
                    dVar.d(k14, this.f41e.f6365k.f6354g);
                    if (this.W != null) {
                        if (z13 && zArr3[0] && !y()) {
                            dVar.f(dVar.k(this.W.M), k11, 0, 8);
                        }
                        if (z12 && zArr3[1] && !z()) {
                            z33 = false;
                            dVar.f(dVar.k(this.W.N), k13, 0, 8);
                            this.f52l = z33;
                            this.f54m = z33;
                            return;
                        }
                    }
                    z33 = false;
                    this.f52l = z33;
                    this.f54m = z33;
                    return;
                }
            } else {
                eVar = eVar10;
            }
            if (this.W == null) {
                if (x(0)) {
                    ((h) this.W).S(0, this);
                    y10 = true;
                } else {
                    y10 = y();
                }
                if (x(1)) {
                    ((h) this.W).S(1, this);
                    z31 = true;
                } else {
                    z31 = z();
                }
                if (!y10 && z13 && this.f49j0 != 8 && eVar6.f29f == null && eVar7.f29f == null) {
                    z32 = y10;
                    dVar.f(dVar.k(this.W.M), k11, 0, 1);
                } else {
                    z32 = y10;
                }
                if (!z31 && z12 && this.f49j0 != 8 && eVar8.f29f == null && eVar9.f29f == null && eVar == null) {
                    dVar.f(dVar.k(this.W.N), k13, 0, 1);
                }
                z17 = z31;
                z18 = z32;
            } else {
                z17 = false;
                z18 = false;
            }
            i11 = this.X;
            i12 = this.e0;
            if (i11 >= i12) {
                i12 = i11;
            }
            i13 = this.Y;
            i14 = this.f43f0;
            if (i13 >= i14) {
                i14 = i13;
            }
            b[] bVarArr4 = this.V;
            int i32 = i12;
            bVar = bVarArr4[0];
            bVar2 = b.MATCH_CONSTRAINT;
            if (bVar == bVar2) {
                z19 = true;
            } else {
                z19 = false;
            }
            bVar3 = bVarArr4[1];
            int i33 = i14;
            if (bVar3 == bVar2) {
                z20 = true;
            } else {
                z20 = false;
            }
            int i34 = this.f34a0;
            this.B = i34;
            f10 = this.Z;
            this.C = f10;
            int i35 = this.f66s;
            int i36 = this.f67t;
            if (f10 <= 0.0f) {
                bVarArr = bVarArr4;
                if (this.f49j0 != 8) {
                    if (bVar == bVar2 && i35 == 0) {
                        i35 = 3;
                    }
                    if (bVar3 == bVar2 && i36 == 0) {
                        i36 = 3;
                    }
                    if (bVar == bVar2 && bVar3 == bVar2 && i35 == 3 && i36 == 3) {
                        if (i34 == -1) {
                            if (z19 && !z20) {
                                this.B = 0;
                            } else if (!z19 && z20) {
                                this.B = 1;
                                if (i34 == -1) {
                                    this.C = 1.0f / f10;
                                }
                            }
                        }
                        if (this.B == 0 && (!eVar8.h() || !eVar9.h())) {
                            this.B = 1;
                        } else if (this.B == 1 && (!eVar6.h() || !eVar7.h())) {
                            this.B = 0;
                        }
                        if (this.B == -1 && (!eVar8.h() || !eVar9.h() || !eVar6.h() || !eVar7.h())) {
                            if (eVar8.h() && eVar9.h()) {
                                this.B = 0;
                            } else if (eVar6.h() && eVar7.h()) {
                                this.C = 1.0f / this.C;
                                this.B = 1;
                            }
                        }
                        if (this.B == -1) {
                            int i37 = this.f68v;
                            if (i37 > 0 && this.f71y == 0) {
                                this.B = 0;
                            } else if (i37 == 0 && this.f71y > 0) {
                                this.C = 1.0f / this.C;
                                this.B = 1;
                            }
                        }
                    } else {
                        i17 = 4;
                        if (bVar == bVar2 && i35 == 3) {
                            this.B = 0;
                            i15 = (int) (f10 * i13);
                            if (bVar3 != bVar2) {
                                i35 = 4;
                                c10 = 0;
                                i17 = i36;
                                i16 = i33;
                                i18 = i17;
                                i19 = i16;
                                i20 = i35;
                                z21 = false;
                                int[] iArr3 = this.u;
                                iArr3[0] = i20;
                                iArr3[1] = i18;
                                if (z21) {
                                }
                                z22 = false;
                                if (!z21) {
                                }
                                c11 = 0;
                                z23 = false;
                                bVar4 = bVarArr[c11];
                                bVar5 = b.WRAP_CONTENT;
                                if (bVar4 != bVar5) {
                                }
                                z24 = false;
                                if (!z24) {
                                }
                                eVar2 = this.R;
                                z25 = !eVar2.h();
                                z26 = zArr2[0];
                                boolean z38 = zArr2[1];
                                i23 = this.f60p;
                                iArr = this.D;
                                if (i23 != 2) {
                                }
                                bVar6 = bVar2;
                                eVar3 = eVar9;
                                bVar7 = bVar5;
                                eVar4 = eVar;
                                gVar3 = k12;
                                gVar4 = k13;
                                gVar5 = k14;
                                gVar6 = k11;
                                gVar7 = k10;
                                bVarArr2 = bVarArr;
                                iArr2 = iArr;
                                eVar5 = eVar2;
                                if (z10) {
                                }
                                i27 = i26;
                                if (gVar8.f62q != 2) {
                                }
                                if (i28 == 0) {
                                }
                                gVar12 = gVar10;
                                gVar13 = gVar11;
                                if (!z21) {
                                }
                                if (eVar5.h()) {
                                }
                                gVar14.f52l = false;
                                gVar14.f54m = false;
                            }
                            c10 = 0;
                            i16 = i33;
                            i19 = i16;
                            i20 = i35;
                            i18 = i36;
                            z21 = true;
                            int[] iArr32 = this.u;
                            iArr32[0] = i20;
                            iArr32[1] = i18;
                            if (z21) {
                            }
                            z22 = false;
                            if (!z21) {
                            }
                            c11 = 0;
                            z23 = false;
                            bVar4 = bVarArr[c11];
                            bVar5 = b.WRAP_CONTENT;
                            if (bVar4 != bVar5) {
                            }
                            z24 = false;
                            if (!z24) {
                            }
                            eVar2 = this.R;
                            z25 = !eVar2.h();
                            z26 = zArr2[0];
                            boolean z382 = zArr2[1];
                            i23 = this.f60p;
                            iArr = this.D;
                            if (i23 != 2) {
                            }
                            bVar6 = bVar2;
                            eVar3 = eVar9;
                            bVar7 = bVar5;
                            eVar4 = eVar;
                            gVar3 = k12;
                            gVar4 = k13;
                            gVar5 = k14;
                            gVar6 = k11;
                            gVar7 = k10;
                            bVarArr2 = bVarArr;
                            iArr2 = iArr;
                            eVar5 = eVar2;
                            if (z10) {
                            }
                            i27 = i26;
                            if (gVar8.f62q != 2) {
                            }
                            if (i28 == 0) {
                            }
                            gVar12 = gVar10;
                            gVar13 = gVar11;
                            if (!z21) {
                            }
                            if (eVar5.h()) {
                            }
                            gVar14.f52l = false;
                            gVar14.f54m = false;
                        }
                        if (bVar3 == bVar2 && i36 == 3) {
                            this.B = 1;
                            if (i34 == -1) {
                                c10 = 0;
                                this.C = 1.0f / f10;
                            } else {
                                c10 = 0;
                            }
                            i16 = (int) (this.C * i11);
                            if (bVar != bVar2) {
                                i15 = i32;
                                i18 = i17;
                                i19 = i16;
                                i20 = i35;
                                z21 = false;
                                int[] iArr322 = this.u;
                                iArr322[0] = i20;
                                iArr322[1] = i18;
                                if (z21) {
                                    int i38 = this.B;
                                    i21 = -1;
                                    if (i38 == 0 || i38 == -1) {
                                        z22 = true;
                                        if (!z21 && ((i29 = this.B) == 1 || i29 == i21)) {
                                            c11 = 0;
                                            z23 = true;
                                        } else {
                                            c11 = 0;
                                            z23 = false;
                                        }
                                        bVar4 = bVarArr[c11];
                                        bVar5 = b.WRAP_CONTENT;
                                        if (bVar4 != bVar5 && (this instanceof h)) {
                                            z24 = true;
                                        } else {
                                            z24 = false;
                                        }
                                        if (!z24) {
                                            i22 = 0;
                                        } else {
                                            i22 = i15;
                                        }
                                        eVar2 = this.R;
                                        z25 = !eVar2.h();
                                        z26 = zArr2[0];
                                        boolean z3822 = zArr2[1];
                                        i23 = this.f60p;
                                        iArr = this.D;
                                        if (i23 != 2 && !this.f52l) {
                                            if (z10 && (lVar = this.f39d) != null) {
                                                fVar = lVar.h;
                                                if (fVar.f6356j && lVar.f6381i.f6356j) {
                                                    if (!z10) {
                                                        dVar.d(k10, fVar.f6354g);
                                                        dVar.d(k11, this.f39d.f6381i.f6354g);
                                                        if (this.W != null && z13 && zArr3[0] && !y()) {
                                                            dVar.f(dVar.k(this.W.M), k11, 0, 8);
                                                        }
                                                        gVar6 = k11;
                                                        gVar7 = k10;
                                                        bVar6 = bVar2;
                                                        eVar3 = eVar9;
                                                        bVar7 = bVar5;
                                                        eVar4 = eVar;
                                                        gVar3 = k12;
                                                        gVar4 = k13;
                                                        gVar5 = k14;
                                                        bVarArr2 = bVarArr;
                                                        iArr2 = iArr;
                                                        eVar5 = eVar2;
                                                        if (z10) {
                                                            gVar8 = this;
                                                            b0.n nVar2 = gVar8.f41e;
                                                            if (nVar2 != null) {
                                                                b0.f fVar3 = nVar2.h;
                                                                if (fVar3.f6356j && nVar2.f6381i.f6356j) {
                                                                    dVar2 = dVar;
                                                                    gVar11 = gVar3;
                                                                    dVar2.d(gVar11, fVar3.f6354g);
                                                                    gVar10 = gVar4;
                                                                    dVar2.d(gVar10, gVar8.f41e.f6381i.f6354g);
                                                                    gVar9 = gVar5;
                                                                    dVar2.d(gVar9, gVar8.f41e.f6365k.f6354g);
                                                                    g gVar22 = gVar8.W;
                                                                    if (gVar22 != null && !z17 && z12) {
                                                                        i26 = 1;
                                                                        if (zArr3[1]) {
                                                                            i24 = 8;
                                                                            i25 = 0;
                                                                            dVar2.f(dVar2.k(gVar22.N), gVar10, 0, 8);
                                                                        } else {
                                                                            i24 = 8;
                                                                            i25 = 0;
                                                                        }
                                                                    } else {
                                                                        i24 = 8;
                                                                        i25 = 0;
                                                                        i26 = 1;
                                                                    }
                                                                    i27 = i25;
                                                                    if (gVar8.f62q != 2) {
                                                                        i28 = i25;
                                                                    } else {
                                                                        i28 = i27;
                                                                    }
                                                                    if (i28 == 0 && !gVar8.f54m) {
                                                                        if (bVarArr2[i26] == bVar7 && (gVar8 instanceof h)) {
                                                                            z27 = i26;
                                                                        } else {
                                                                            z27 = i25;
                                                                        }
                                                                        if (z27) {
                                                                            i19 = i25;
                                                                        }
                                                                        g gVar23 = gVar8.W;
                                                                        if (gVar23 != null) {
                                                                            gVar15 = dVar2.k(gVar23.N);
                                                                        } else {
                                                                            gVar15 = null;
                                                                        }
                                                                        g gVar24 = gVar8.W;
                                                                        if (gVar24 != null) {
                                                                            gVar16 = dVar2.k(gVar24.L);
                                                                        } else {
                                                                            gVar16 = null;
                                                                        }
                                                                        int i39 = gVar8.f40d0;
                                                                        if (i39 > 0 || gVar8.f49j0 == i24) {
                                                                            e eVar11 = eVar4;
                                                                            if (eVar11.f29f != null) {
                                                                                dVar2.e(gVar9, gVar11, i39, i24);
                                                                                dVar2.e(gVar9, dVar2.k(eVar11.f29f), eVar11.e(), i24);
                                                                                if (z12) {
                                                                                    dVar2.f(gVar15, dVar2.k(eVar3), i25, 5);
                                                                                }
                                                                                z28 = i25;
                                                                                boolean z39 = zArr3[i26];
                                                                                b bVar10 = bVarArr2[i26];
                                                                                e eVar12 = gVar8.L;
                                                                                e eVar13 = gVar8.N;
                                                                                int i40 = gVar8.f38c0;
                                                                                int i41 = gVar8.f43f0;
                                                                                int i42 = iArr2[i26];
                                                                                float f11 = gVar8.f45h0;
                                                                                if (bVarArr2[i25] != bVar6) {
                                                                                    z29 = true;
                                                                                } else {
                                                                                    z29 = false;
                                                                                }
                                                                                gVar12 = gVar10;
                                                                                gVar13 = gVar11;
                                                                                e(dVar, false, z12, z13, z39, gVar16, gVar15, bVar10, z27, eVar12, eVar13, i40, i19, i41, i42, f11, z23, z29, z17, z18, z3822, i18, i20, gVar8.f71y, gVar8.f72z, gVar8.A, z28);
                                                                            } else if (gVar8.f49j0 == i24) {
                                                                                dVar2.e(gVar9, gVar11, eVar11.e(), i24);
                                                                            } else {
                                                                                dVar2.e(gVar9, gVar11, i39, i24);
                                                                            }
                                                                        }
                                                                        z28 = z25;
                                                                        boolean z392 = zArr3[i26];
                                                                        b bVar102 = bVarArr2[i26];
                                                                        e eVar122 = gVar8.L;
                                                                        e eVar132 = gVar8.N;
                                                                        int i402 = gVar8.f38c0;
                                                                        int i412 = gVar8.f43f0;
                                                                        int i422 = iArr2[i26];
                                                                        float f112 = gVar8.f45h0;
                                                                        if (bVarArr2[i25] != bVar6) {
                                                                        }
                                                                        gVar12 = gVar10;
                                                                        gVar13 = gVar11;
                                                                        e(dVar, false, z12, z13, z392, gVar16, gVar15, bVar102, z27, eVar122, eVar132, i402, i19, i412, i422, f112, z23, z29, z17, z18, z3822, i18, i20, gVar8.f71y, gVar8.f72z, gVar8.A, z28);
                                                                    } else {
                                                                        gVar12 = gVar10;
                                                                        gVar13 = gVar11;
                                                                    }
                                                                    if (!z21) {
                                                                        gVar14 = this;
                                                                        if (gVar14.B == 1) {
                                                                            float f12 = gVar14.C;
                                                                            y.b l10 = dVar.l();
                                                                            l10.f36408d.j(gVar12, -1.0f);
                                                                            l10.f36408d.j(gVar13, 1.0f);
                                                                            l10.f36408d.j(gVar6, f12);
                                                                            l10.f36408d.j(gVar7, -f12);
                                                                            dVar3 = dVar;
                                                                            dVar3.c(l10);
                                                                        } else {
                                                                            dVar3 = dVar;
                                                                            float f13 = gVar14.C;
                                                                            y.b l11 = dVar.l();
                                                                            l11.f36408d.j(gVar6, -1.0f);
                                                                            l11.f36408d.j(gVar7, 1.0f);
                                                                            l11.f36408d.j(gVar12, f13);
                                                                            l11.f36408d.j(gVar13, -f13);
                                                                            dVar3.c(l11);
                                                                        }
                                                                    } else {
                                                                        gVar14 = this;
                                                                        dVar3 = dVar;
                                                                    }
                                                                    if (eVar5.h()) {
                                                                        e eVar14 = eVar5;
                                                                        g gVar25 = eVar14.f29f.f27d;
                                                                        float radians = (float) Math.toRadians(gVar14.E + 90.0f);
                                                                        int e10 = eVar14.e();
                                                                        e.b bVar11 = e.b.LEFT;
                                                                        y.g k15 = dVar3.k(gVar14.j(bVar11));
                                                                        e.b bVar12 = e.b.TOP;
                                                                        y.g k16 = dVar3.k(gVar14.j(bVar12));
                                                                        e.b bVar13 = e.b.RIGHT;
                                                                        y.g k17 = dVar3.k(gVar14.j(bVar13));
                                                                        e.b bVar14 = e.b.BOTTOM;
                                                                        y.g k18 = dVar3.k(gVar14.j(bVar14));
                                                                        y.g k19 = dVar3.k(gVar25.j(bVar11));
                                                                        y.g k20 = dVar3.k(gVar25.j(bVar12));
                                                                        y.g k21 = dVar3.k(gVar25.j(bVar13));
                                                                        y.g k22 = dVar3.k(gVar25.j(bVar14));
                                                                        y.b l12 = dVar.l();
                                                                        double d5 = radians;
                                                                        double d10 = e10;
                                                                        float sin = (float) (Math.sin(d5) * d10);
                                                                        l12.f36408d.j(k20, 0.5f);
                                                                        l12.f36408d.j(k22, 0.5f);
                                                                        l12.f36408d.j(k16, -0.5f);
                                                                        l12.f36408d.j(k18, -0.5f);
                                                                        l12.f36406b = -sin;
                                                                        dVar3.c(l12);
                                                                        y.b l13 = dVar.l();
                                                                        float cos = (float) (Math.cos(d5) * d10);
                                                                        l13.f36408d.j(k19, 0.5f);
                                                                        l13.f36408d.j(k21, 0.5f);
                                                                        l13.f36408d.j(k15, -0.5f);
                                                                        l13.f36408d.j(k17, -0.5f);
                                                                        l13.f36406b = -cos;
                                                                        dVar3.c(l13);
                                                                    }
                                                                    gVar14.f52l = false;
                                                                    gVar14.f54m = false;
                                                                }
                                                            }
                                                            dVar2 = dVar;
                                                            gVar9 = gVar5;
                                                            gVar10 = gVar4;
                                                            gVar11 = gVar3;
                                                            i24 = 8;
                                                            i25 = 0;
                                                            i26 = 1;
                                                        } else {
                                                            i24 = 8;
                                                            i25 = 0;
                                                            i26 = 1;
                                                            gVar8 = this;
                                                            dVar2 = dVar;
                                                            gVar9 = gVar5;
                                                            gVar10 = gVar4;
                                                            gVar11 = gVar3;
                                                        }
                                                        i27 = i26;
                                                        if (gVar8.f62q != 2) {
                                                        }
                                                        if (i28 == 0) {
                                                        }
                                                        gVar12 = gVar10;
                                                        gVar13 = gVar11;
                                                        if (!z21) {
                                                        }
                                                        if (eVar5.h()) {
                                                        }
                                                        gVar14.f52l = false;
                                                        gVar14.f54m = false;
                                                    }
                                                }
                                            }
                                            gVar17 = this.W;
                                            if (gVar17 == null) {
                                                gVar18 = dVar.k(gVar17.M);
                                            } else {
                                                gVar18 = null;
                                            }
                                            gVar19 = this.W;
                                            if (gVar19 == null) {
                                                gVar20 = dVar.k(gVar19.K);
                                            } else {
                                                gVar20 = null;
                                            }
                                            boolean z40 = zArr3[0];
                                            b bVar15 = bVarArr[0];
                                            e eVar15 = this.K;
                                            e eVar16 = this.M;
                                            int i43 = this.f36b0;
                                            int i44 = this.e0;
                                            int i45 = iArr[0];
                                            float f14 = this.g0;
                                            if (bVarArr[1] != bVar2) {
                                                z30 = true;
                                            } else {
                                                z30 = false;
                                            }
                                            gVar5 = k14;
                                            iArr2 = iArr;
                                            eVar4 = eVar;
                                            bVar6 = bVar2;
                                            gVar4 = k13;
                                            eVar3 = eVar9;
                                            gVar3 = k12;
                                            bVarArr2 = bVarArr;
                                            eVar5 = eVar2;
                                            gVar6 = k11;
                                            gVar7 = k10;
                                            bVar7 = bVar5;
                                            e(dVar, true, z13, z12, z40, gVar20, gVar18, bVar15, z24, eVar15, eVar16, i43, i22, i44, i45, f14, z22, z30, z18, z17, z26, i20, i18, this.f68v, this.f69w, this.f70x, z25);
                                            if (z10) {
                                            }
                                            i27 = i26;
                                            if (gVar8.f62q != 2) {
                                            }
                                            if (i28 == 0) {
                                            }
                                            gVar12 = gVar10;
                                            gVar13 = gVar11;
                                            if (!z21) {
                                            }
                                            if (eVar5.h()) {
                                            }
                                            gVar14.f52l = false;
                                            gVar14.f54m = false;
                                        }
                                        bVar6 = bVar2;
                                        eVar3 = eVar9;
                                        bVar7 = bVar5;
                                        eVar4 = eVar;
                                        gVar3 = k12;
                                        gVar4 = k13;
                                        gVar5 = k14;
                                        gVar6 = k11;
                                        gVar7 = k10;
                                        bVarArr2 = bVarArr;
                                        iArr2 = iArr;
                                        eVar5 = eVar2;
                                        if (z10) {
                                        }
                                        i27 = i26;
                                        if (gVar8.f62q != 2) {
                                        }
                                        if (i28 == 0) {
                                        }
                                        gVar12 = gVar10;
                                        gVar13 = gVar11;
                                        if (!z21) {
                                        }
                                        if (eVar5.h()) {
                                        }
                                        gVar14.f52l = false;
                                        gVar14.f54m = false;
                                    }
                                } else {
                                    i21 = -1;
                                }
                                z22 = false;
                                if (!z21) {
                                }
                                c11 = 0;
                                z23 = false;
                                bVar4 = bVarArr[c11];
                                bVar5 = b.WRAP_CONTENT;
                                if (bVar4 != bVar5) {
                                }
                                z24 = false;
                                if (!z24) {
                                }
                                eVar2 = this.R;
                                z25 = !eVar2.h();
                                z26 = zArr2[0];
                                boolean z38222 = zArr2[1];
                                i23 = this.f60p;
                                iArr = this.D;
                                if (i23 != 2) {
                                    if (z10) {
                                        fVar = lVar.h;
                                        if (fVar.f6356j) {
                                            if (!z10) {
                                            }
                                        }
                                    }
                                    gVar17 = this.W;
                                    if (gVar17 == null) {
                                    }
                                    gVar19 = this.W;
                                    if (gVar19 == null) {
                                    }
                                    boolean z402 = zArr3[0];
                                    b bVar152 = bVarArr[0];
                                    e eVar152 = this.K;
                                    e eVar162 = this.M;
                                    int i432 = this.f36b0;
                                    int i442 = this.e0;
                                    int i452 = iArr[0];
                                    float f142 = this.g0;
                                    if (bVarArr[1] != bVar2) {
                                    }
                                    gVar5 = k14;
                                    iArr2 = iArr;
                                    eVar4 = eVar;
                                    bVar6 = bVar2;
                                    gVar4 = k13;
                                    eVar3 = eVar9;
                                    gVar3 = k12;
                                    bVarArr2 = bVarArr;
                                    eVar5 = eVar2;
                                    gVar6 = k11;
                                    gVar7 = k10;
                                    bVar7 = bVar5;
                                    e(dVar, true, z13, z12, z402, gVar20, gVar18, bVar152, z24, eVar152, eVar162, i432, i22, i442, i452, f142, z22, z30, z18, z17, z26, i20, i18, this.f68v, this.f69w, this.f70x, z25);
                                    if (z10) {
                                    }
                                    i27 = i26;
                                    if (gVar8.f62q != 2) {
                                    }
                                    if (i28 == 0) {
                                    }
                                    gVar12 = gVar10;
                                    gVar13 = gVar11;
                                    if (!z21) {
                                    }
                                    if (eVar5.h()) {
                                    }
                                    gVar14.f52l = false;
                                    gVar14.f54m = false;
                                }
                                bVar6 = bVar2;
                                eVar3 = eVar9;
                                bVar7 = bVar5;
                                eVar4 = eVar;
                                gVar3 = k12;
                                gVar4 = k13;
                                gVar5 = k14;
                                gVar6 = k11;
                                gVar7 = k10;
                                bVarArr2 = bVarArr;
                                iArr2 = iArr;
                                eVar5 = eVar2;
                                if (z10) {
                                }
                                i27 = i26;
                                if (gVar8.f62q != 2) {
                                }
                                if (i28 == 0) {
                                }
                                gVar12 = gVar10;
                                gVar13 = gVar11;
                                if (!z21) {
                                }
                                if (eVar5.h()) {
                                }
                                gVar14.f52l = false;
                                gVar14.f54m = false;
                            }
                            i15 = i32;
                            i19 = i16;
                            i20 = i35;
                            i18 = i36;
                            z21 = true;
                            int[] iArr3222 = this.u;
                            iArr3222[0] = i20;
                            iArr3222[1] = i18;
                            if (z21) {
                            }
                            z22 = false;
                            if (!z21) {
                            }
                            c11 = 0;
                            z23 = false;
                            bVar4 = bVarArr[c11];
                            bVar5 = b.WRAP_CONTENT;
                            if (bVar4 != bVar5) {
                            }
                            z24 = false;
                            if (!z24) {
                            }
                            eVar2 = this.R;
                            z25 = !eVar2.h();
                            z26 = zArr2[0];
                            boolean z382222 = zArr2[1];
                            i23 = this.f60p;
                            iArr = this.D;
                            if (i23 != 2) {
                            }
                            bVar6 = bVar2;
                            eVar3 = eVar9;
                            bVar7 = bVar5;
                            eVar4 = eVar;
                            gVar3 = k12;
                            gVar4 = k13;
                            gVar5 = k14;
                            gVar6 = k11;
                            gVar7 = k10;
                            bVarArr2 = bVarArr;
                            iArr2 = iArr;
                            eVar5 = eVar2;
                            if (z10) {
                            }
                            i27 = i26;
                            if (gVar8.f62q != 2) {
                            }
                            if (i28 == 0) {
                            }
                            gVar12 = gVar10;
                            gVar13 = gVar11;
                            if (!z21) {
                            }
                            if (eVar5.h()) {
                            }
                            gVar14.f52l = false;
                            gVar14.f54m = false;
                        }
                    }
                    c10 = 0;
                    i15 = i32;
                    i16 = i33;
                    i19 = i16;
                    i20 = i35;
                    i18 = i36;
                    z21 = true;
                    int[] iArr32222 = this.u;
                    iArr32222[0] = i20;
                    iArr32222[1] = i18;
                    if (z21) {
                    }
                    z22 = false;
                    if (!z21) {
                    }
                    c11 = 0;
                    z23 = false;
                    bVar4 = bVarArr[c11];
                    bVar5 = b.WRAP_CONTENT;
                    if (bVar4 != bVar5) {
                    }
                    z24 = false;
                    if (!z24) {
                    }
                    eVar2 = this.R;
                    z25 = !eVar2.h();
                    z26 = zArr2[0];
                    boolean z3822222 = zArr2[1];
                    i23 = this.f60p;
                    iArr = this.D;
                    if (i23 != 2) {
                    }
                    bVar6 = bVar2;
                    eVar3 = eVar9;
                    bVar7 = bVar5;
                    eVar4 = eVar;
                    gVar3 = k12;
                    gVar4 = k13;
                    gVar5 = k14;
                    gVar6 = k11;
                    gVar7 = k10;
                    bVarArr2 = bVarArr;
                    iArr2 = iArr;
                    eVar5 = eVar2;
                    if (z10) {
                    }
                    i27 = i26;
                    if (gVar8.f62q != 2) {
                    }
                    if (i28 == 0) {
                    }
                    gVar12 = gVar10;
                    gVar13 = gVar11;
                    if (!z21) {
                    }
                    if (eVar5.h()) {
                    }
                    gVar14.f52l = false;
                    gVar14.f54m = false;
                }
            } else {
                bVarArr = bVarArr4;
            }
            c10 = 0;
            i15 = i32;
            i17 = i36;
            i16 = i33;
            i18 = i17;
            i19 = i16;
            i20 = i35;
            z21 = false;
            int[] iArr322222 = this.u;
            iArr322222[0] = i20;
            iArr322222[1] = i18;
            if (z21) {
            }
            z22 = false;
            if (!z21) {
            }
            c11 = 0;
            z23 = false;
            bVar4 = bVarArr[c11];
            bVar5 = b.WRAP_CONTENT;
            if (bVar4 != bVar5) {
            }
            z24 = false;
            if (!z24) {
            }
            eVar2 = this.R;
            z25 = !eVar2.h();
            z26 = zArr2[0];
            boolean z38222222 = zArr2[1];
            i23 = this.f60p;
            iArr = this.D;
            if (i23 != 2) {
            }
            bVar6 = bVar2;
            eVar3 = eVar9;
            bVar7 = bVar5;
            eVar4 = eVar;
            gVar3 = k12;
            gVar4 = k13;
            gVar5 = k14;
            gVar6 = k11;
            gVar7 = k10;
            bVarArr2 = bVarArr;
            iArr2 = iArr;
            eVar5 = eVar2;
            if (z10) {
            }
            i27 = i26;
            if (gVar8.f62q != 2) {
            }
            if (i28 == 0) {
            }
            gVar12 = gVar10;
            gVar13 = gVar11;
            if (!z21) {
            }
            if (eVar5.h()) {
            }
            gVar14.f52l = false;
            gVar14.f54m = false;
        }
        z11 = false;
        z12 = z11;
        z13 = false;
        i10 = this.f49j0;
        zArr = this.U;
        if (i10 == 8) {
        }
        z14 = this.f52l;
        if (z14) {
        }
        boolean z372 = this.h;
        if (z14) {
        }
        zArr2 = zArr;
        if (this.f54m) {
        }
        z15 = false;
        if (this.f52l) {
        }
        boolean[] zArr32 = this.f42f;
        if (!z10) {
        }
        eVar = eVar10;
        if (this.W == null) {
        }
        i11 = this.X;
        i12 = this.e0;
        if (i11 >= i12) {
        }
        i13 = this.Y;
        i14 = this.f43f0;
        if (i13 >= i14) {
        }
        b[] bVarArr42 = this.V;
        int i322 = i12;
        bVar = bVarArr42[0];
        bVar2 = b.MATCH_CONSTRAINT;
        if (bVar == bVar2) {
        }
        bVar3 = bVarArr42[1];
        int i332 = i14;
        if (bVar3 == bVar2) {
        }
        int i342 = this.f34a0;
        this.B = i342;
        f10 = this.Z;
        this.C = f10;
        int i352 = this.f66s;
        int i362 = this.f67t;
        if (f10 <= 0.0f) {
        }
        c10 = 0;
        i15 = i322;
        i17 = i362;
        i16 = i332;
        i18 = i17;
        i19 = i16;
        i20 = i352;
        z21 = false;
        int[] iArr3222222 = this.u;
        iArr3222222[0] = i20;
        iArr3222222[1] = i18;
        if (z21) {
        }
        z22 = false;
        if (!z21) {
        }
        c11 = 0;
        z23 = false;
        bVar4 = bVarArr[c11];
        bVar5 = b.WRAP_CONTENT;
        if (bVar4 != bVar5) {
        }
        z24 = false;
        if (!z24) {
        }
        eVar2 = this.R;
        z25 = !eVar2.h();
        z26 = zArr2[0];
        boolean z382222222 = zArr2[1];
        i23 = this.f60p;
        iArr = this.D;
        if (i23 != 2) {
        }
        bVar6 = bVar2;
        eVar3 = eVar9;
        bVar7 = bVar5;
        eVar4 = eVar;
        gVar3 = k12;
        gVar4 = k13;
        gVar5 = k14;
        gVar6 = k11;
        gVar7 = k10;
        bVarArr2 = bVarArr;
        iArr2 = iArr;
        eVar5 = eVar2;
        if (z10) {
        }
        i27 = i26;
        if (gVar8.f62q != 2) {
        }
        if (i28 == 0) {
        }
        gVar12 = gVar10;
        gVar13 = gVar11;
        if (!z21) {
        }
        if (eVar5.h()) {
        }
        gVar14.f52l = false;
        gVar14.f54m = false;
    }

    public boolean d() {
        if (this.f49j0 != 8) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0380 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0431 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x049c  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04af A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x04fc A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:301:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01be A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(y.d dVar, boolean z10, boolean z11, boolean z12, boolean z13, y.g gVar, y.g gVar2, b bVar, boolean z14, e eVar, e eVar2, int i10, int i11, int i12, int i13, float f10, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, int i14, int i15, int i16, int i17, float f11, boolean z20) {
        int i18;
        boolean z21;
        int i19;
        int i20;
        int i21;
        boolean z22;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean z23;
        y.g k10;
        y.g k11;
        e eVar3;
        y.g gVar3;
        int i26;
        y.g gVar4;
        int i27;
        int i28;
        int i29;
        boolean z24;
        boolean z25;
        y.g gVar5;
        int i30;
        boolean z26;
        boolean z27;
        boolean z28;
        e eVar4;
        y.g gVar6;
        y.g gVar7;
        boolean z29;
        int i31;
        g gVar8;
        int i32;
        g gVar9;
        g gVar10;
        y.g gVar11;
        y.g gVar12;
        boolean z30;
        y.g gVar13;
        y.g gVar14;
        g gVar15;
        int i33;
        boolean z31;
        int i34;
        int i35;
        int i36;
        int i37;
        boolean z32;
        boolean z33;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        boolean z34;
        boolean z35;
        y.g gVar16;
        int i43;
        int i44 = i16;
        int i45 = i17;
        y.g k12 = dVar.k(eVar);
        y.g k13 = dVar.k(eVar2);
        y.g k14 = dVar.k(eVar.f29f);
        y.g k15 = dVar.k(eVar2.f29f);
        boolean h = eVar.h();
        boolean h10 = eVar2.h();
        boolean h11 = this.R.h();
        int i46 = h10 ? (h ? 1 : 0) + 1 : h ? 1 : 0;
        if (h11) {
            i46++;
        }
        int i47 = i46;
        int i48 = z15 ? 3 : i14;
        int i49 = a.f74b[bVar.ordinal()];
        if (i49 == 1 || i49 == 2 || i49 == 3 || i49 != 4) {
            i18 = i48;
        } else {
            i18 = i48;
            if (i18 != 4) {
                z21 = true;
                i19 = this.f46i;
                if (i19 != -1 && z10) {
                    this.f46i = -1;
                    i11 = i19;
                    z21 = false;
                }
                i20 = this.f48j;
                if (i20 != -1 || z10) {
                    i20 = i11;
                } else {
                    this.f48j = -1;
                    z21 = false;
                }
                int i50 = i20;
                if (this.f49j0 != 8) {
                    i21 = 0;
                    z21 = false;
                } else {
                    i21 = i50;
                }
                if (z20) {
                    z22 = h11;
                    i22 = 8;
                } else {
                    if (!h && !h10 && !h11) {
                        dVar.d(k12, i10);
                    } else if (h && !h10) {
                        z22 = h11;
                        i22 = 8;
                        dVar.e(k12, k14, eVar.e(), 8);
                    }
                    z22 = h11;
                    i22 = 8;
                }
                if (!z21) {
                    if (i47 == 2 || z15 || !(i18 == 1 || i18 == 0)) {
                        if (i44 == -2) {
                            i44 = i21;
                        }
                        if (i45 == -2) {
                            i45 = i21;
                        }
                        if (i21 > 0 && i18 != 1) {
                            i21 = 0;
                        }
                        if (i44 > 0) {
                            dVar.f(k13, k12, i44, 8);
                            i21 = Math.max(i21, i44);
                        }
                        if (i45 > 0) {
                            if ((z11 && i18 == 1) ? false : true) {
                                i23 = 8;
                                dVar.g(k13, k12, i45, 8);
                            } else {
                                i23 = 8;
                            }
                            i21 = Math.min(i21, i45);
                        } else {
                            i23 = 8;
                        }
                        if (i18 == 1) {
                            if (z11) {
                                dVar.e(k13, k12, i21, i23);
                            } else if (z17) {
                                dVar.e(k13, k12, i21, 5);
                                dVar.g(k13, k12, i21, i23);
                            } else {
                                dVar.e(k13, k12, i21, 5);
                                dVar.g(k13, k12, i21, i23);
                            }
                        } else if (i18 == 2) {
                            e.b bVar2 = e.b.TOP;
                            e.b bVar3 = eVar.f28e;
                            if (bVar3 != bVar2 && bVar3 != e.b.BOTTOM) {
                                k10 = dVar.k(this.W.j(e.b.LEFT));
                                k11 = dVar.k(this.W.j(e.b.RIGHT));
                            } else {
                                k10 = dVar.k(this.W.j(bVar2));
                                k11 = dVar.k(this.W.j(e.b.BOTTOM));
                            }
                            y.b l10 = dVar.l();
                            i24 = i47;
                            l10.f36408d.j(k13, -1.0f);
                            l10.f36408d.j(k12, 1.0f);
                            l10.f36408d.j(k11, f11);
                            l10.f36408d.j(k10, -f11);
                            dVar.c(l10);
                            if (z11) {
                                z21 = false;
                            }
                            z23 = z13;
                            i25 = i44;
                        } else {
                            i24 = i47;
                            i25 = i44;
                            z23 = true;
                        }
                    } else {
                        int max = Math.max(i44, i21);
                        if (i45 > 0) {
                            max = Math.min(i45, max);
                        }
                        dVar.e(k13, k12, max, 8);
                        z23 = z13;
                        i24 = i47;
                        i25 = i44;
                        z21 = false;
                    }
                    if (z20 || z17) {
                        boolean z36 = z23;
                        if (i24 < 2 && z11 && z36) {
                            dVar.f(k12, gVar, 0, 8);
                            e eVar5 = this.O;
                            boolean z37 = z10 || eVar5.f29f == null;
                            if (!z10 && (eVar3 = eVar5.f29f) != null) {
                                g gVar17 = eVar3.f27d;
                                if (gVar17.Z != 0.0f) {
                                    b[] bVarArr = gVar17.V;
                                    b bVar4 = bVarArr[0];
                                    b bVar5 = b.MATCH_CONSTRAINT;
                                    if (bVar4 == bVar5 && bVarArr[1] == bVar5) {
                                        z37 = true;
                                    }
                                }
                                z37 = false;
                            }
                            if (z37) {
                                dVar.f(gVar2, k13, 0, 8);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    if (h || h10 || z22) {
                        if (!h || h10) {
                            if (h || !h10) {
                                gVar3 = k15;
                                if (h && h10) {
                                    g gVar18 = eVar.f29f.f27d;
                                    g gVar19 = eVar2.f29f.f27d;
                                    g gVar20 = this.W;
                                    int i51 = 6;
                                    if (!z21) {
                                        i26 = i18;
                                        if (k14.f36442f && gVar3.f36442f) {
                                            dVar.b(k12, k14, eVar.e(), f10, gVar3, k13, eVar2.e(), 8);
                                            if (z11 && z23) {
                                                if (eVar2.f29f != null) {
                                                    i30 = eVar2.e();
                                                    gVar5 = gVar2;
                                                } else {
                                                    gVar5 = gVar2;
                                                    i30 = 0;
                                                }
                                                if (gVar3 != gVar5) {
                                                    dVar.f(gVar5, k13, i30, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        gVar4 = gVar2;
                                        i27 = 6;
                                        i28 = 5;
                                        i29 = 4;
                                        z24 = true;
                                        z25 = true;
                                    } else {
                                        if (i18 == 0) {
                                            if (i45 != 0 || i25 != 0) {
                                                i41 = 5;
                                                i42 = 5;
                                                z34 = true;
                                                z35 = false;
                                                z25 = true;
                                            } else if (k14.f36442f && gVar3.f36442f) {
                                                dVar.e(k12, k14, eVar.e(), 8);
                                                dVar.e(k13, gVar3, -eVar2.e(), 8);
                                                return;
                                            } else {
                                                i41 = 8;
                                                i42 = 8;
                                                z34 = false;
                                                z35 = true;
                                                z25 = false;
                                            }
                                            if ((gVar18 instanceof a0.b) || (gVar19 instanceof a0.b)) {
                                                i27 = 6;
                                                i28 = i42;
                                                z26 = z35;
                                                i26 = i18;
                                                z24 = z34;
                                                i29 = 4;
                                            } else {
                                                i27 = 6;
                                                i28 = i42;
                                                z26 = z35;
                                                i26 = i18;
                                                z24 = z34;
                                                i29 = i41;
                                            }
                                        } else {
                                            if (i18 == 2) {
                                                if ((gVar18 instanceof a0.b) || (gVar19 instanceof a0.b)) {
                                                    i26 = i18;
                                                    i27 = 6;
                                                    i28 = 5;
                                                } else {
                                                    i26 = i18;
                                                    i27 = 6;
                                                    i28 = 5;
                                                    i29 = 5;
                                                    z24 = true;
                                                    z25 = true;
                                                    z26 = false;
                                                }
                                            } else if (i18 == 1) {
                                                i26 = i18;
                                                i27 = 6;
                                                i28 = 8;
                                            } else if (i18 == 3) {
                                                i26 = i18;
                                                if (this.B == -1) {
                                                    gVar4 = gVar2;
                                                    i27 = z18 ? z11 ? 5 : 4 : 8;
                                                    i28 = 8;
                                                } else if (z15) {
                                                    if (i15 == 2 || i15 == 1) {
                                                        i39 = 5;
                                                        i40 = 4;
                                                    } else {
                                                        i39 = 8;
                                                        i40 = 5;
                                                    }
                                                    i28 = i39;
                                                    i29 = i40;
                                                    i27 = 6;
                                                    z24 = true;
                                                    z25 = true;
                                                    z26 = true;
                                                } else if (i45 > 0) {
                                                    gVar4 = gVar2;
                                                    i27 = 6;
                                                    i28 = 5;
                                                } else {
                                                    if (i45 != 0 || i25 != 0) {
                                                        gVar4 = gVar2;
                                                        i27 = 6;
                                                        i28 = 5;
                                                    } else if (z18) {
                                                        gVar4 = gVar2;
                                                        i28 = (gVar18 == gVar20 || gVar19 == gVar20) ? 5 : 4;
                                                        i27 = 6;
                                                    } else {
                                                        gVar4 = gVar2;
                                                        i27 = 6;
                                                        i28 = 5;
                                                        i29 = 8;
                                                        z24 = true;
                                                        z25 = true;
                                                        z26 = true;
                                                        if (z25 || k14 != gVar3 || gVar18 == gVar20) {
                                                            z27 = z25;
                                                            z28 = true;
                                                        } else {
                                                            z28 = false;
                                                            z27 = false;
                                                        }
                                                        if (z24) {
                                                            if (z21 || z16 || z18 || k14 != gVar || gVar3 != gVar4) {
                                                                i37 = i28;
                                                                z32 = z28;
                                                                z33 = z11;
                                                                i38 = i27;
                                                            } else {
                                                                z33 = false;
                                                                i37 = 8;
                                                                i38 = 8;
                                                                z32 = false;
                                                            }
                                                            boolean z38 = z33;
                                                            gVar9 = gVar19;
                                                            eVar4 = eVar2;
                                                            z29 = z23;
                                                            gVar10 = gVar18;
                                                            i31 = i25;
                                                            gVar6 = gVar3;
                                                            gVar11 = k14;
                                                            gVar8 = gVar20;
                                                            gVar7 = k13;
                                                            gVar12 = k12;
                                                            dVar.b(k12, k14, eVar.e(), f10, gVar3, k13, eVar2.e(), i38);
                                                            z30 = z38;
                                                            i32 = i37;
                                                            z28 = z32;
                                                        } else {
                                                            eVar4 = eVar2;
                                                            gVar6 = gVar3;
                                                            gVar7 = k13;
                                                            z29 = z23;
                                                            i31 = i25;
                                                            gVar8 = gVar20;
                                                            i32 = i28;
                                                            gVar9 = gVar19;
                                                            gVar10 = gVar18;
                                                            gVar11 = k14;
                                                            gVar12 = k12;
                                                            z30 = z11;
                                                        }
                                                        if (this.f49j0 == 8) {
                                                            HashSet<e> hashSet = eVar4.f24a;
                                                            if (!(hashSet != null && hashSet.size() > 0)) {
                                                                return;
                                                            }
                                                        }
                                                        if (z27) {
                                                            if (z30) {
                                                                gVar13 = gVar6;
                                                                if (gVar11 != gVar13 && !z21 && ((gVar10 instanceof a0.b) || (gVar9 instanceof a0.b))) {
                                                                    i32 = 6;
                                                                }
                                                            } else {
                                                                gVar13 = gVar6;
                                                            }
                                                            dVar.f(gVar12, gVar11, eVar.e(), i32);
                                                            gVar14 = gVar7;
                                                            dVar.g(gVar14, gVar13, -eVar2.e(), i32);
                                                        } else {
                                                            gVar13 = gVar6;
                                                            gVar14 = gVar7;
                                                        }
                                                        if (z30 || !z19 || (gVar10 instanceof a0.b) || (gVar9 instanceof a0.b)) {
                                                            gVar15 = gVar8;
                                                        } else {
                                                            gVar15 = gVar8;
                                                            if (gVar9 != gVar15) {
                                                                i32 = 6;
                                                                i33 = 6;
                                                                z31 = true;
                                                                if (z31) {
                                                                    if (z26 && (!z18 || z12)) {
                                                                        if (gVar10 != gVar15 && gVar9 != gVar15) {
                                                                            i51 = i33;
                                                                        }
                                                                        if ((gVar10 instanceof j) || (gVar9 instanceof j)) {
                                                                            i51 = 5;
                                                                        }
                                                                        if ((gVar10 instanceof a0.b) || (gVar9 instanceof a0.b)) {
                                                                            i51 = 5;
                                                                        }
                                                                        i33 = Math.max(z18 ? 5 : i51, i33);
                                                                    }
                                                                    if (z30) {
                                                                        i36 = (z15 && !z18 && (gVar10 == gVar15 || gVar9 == gVar15)) ? 4 : Math.min(i32, i33);
                                                                    } else {
                                                                        i36 = i33;
                                                                    }
                                                                    dVar.e(gVar12, gVar11, eVar.e(), i36);
                                                                    dVar.e(gVar14, gVar13, -eVar2.e(), i36);
                                                                }
                                                                if (z30) {
                                                                    y.g gVar21 = gVar11;
                                                                    int e10 = gVar == gVar21 ? eVar.e() : 0;
                                                                    if (gVar21 != gVar) {
                                                                        dVar.f(gVar12, gVar, e10, 5);
                                                                    }
                                                                }
                                                                if (z30 || !z21 || i12 != 0 || i31 != 0) {
                                                                    i34 = 5;
                                                                } else if (z21 && i26 == 3) {
                                                                    dVar.f(gVar14, gVar12, 0, 8);
                                                                    i35 = 5;
                                                                } else {
                                                                    i34 = 5;
                                                                    dVar.f(gVar14, gVar12, 0, 5);
                                                                }
                                                                i35 = i34;
                                                            }
                                                        }
                                                        i33 = i29;
                                                        z31 = z28;
                                                        if (z31) {
                                                        }
                                                        if (z30) {
                                                        }
                                                        if (z30) {
                                                        }
                                                        i34 = 5;
                                                        i35 = i34;
                                                    }
                                                    i29 = 4;
                                                    z24 = true;
                                                    z25 = true;
                                                    z26 = true;
                                                    if (z25) {
                                                    }
                                                    z27 = z25;
                                                    z28 = true;
                                                    if (z24) {
                                                    }
                                                    if (this.f49j0 == 8) {
                                                    }
                                                    if (z27) {
                                                    }
                                                    if (z30) {
                                                    }
                                                    gVar15 = gVar8;
                                                    i33 = i29;
                                                    z31 = z28;
                                                    if (z31) {
                                                    }
                                                    if (z30) {
                                                    }
                                                    if (z30) {
                                                    }
                                                    i34 = 5;
                                                    i35 = i34;
                                                }
                                                i29 = 5;
                                                z24 = true;
                                                z25 = true;
                                                z26 = true;
                                                if (z25) {
                                                }
                                                z27 = z25;
                                                z28 = true;
                                                if (z24) {
                                                }
                                                if (this.f49j0 == 8) {
                                                }
                                                if (z27) {
                                                }
                                                if (z30) {
                                                }
                                                gVar15 = gVar8;
                                                i33 = i29;
                                                z31 = z28;
                                                if (z31) {
                                                }
                                                if (z30) {
                                                }
                                                if (z30) {
                                                }
                                                i34 = 5;
                                                i35 = i34;
                                            } else {
                                                i26 = i18;
                                                gVar4 = gVar2;
                                                i27 = 6;
                                                i28 = 5;
                                                i29 = 4;
                                                z24 = false;
                                                z25 = false;
                                            }
                                            i29 = 4;
                                            z24 = true;
                                            z25 = true;
                                            z26 = false;
                                        }
                                        gVar4 = gVar2;
                                        if (z25) {
                                        }
                                        z27 = z25;
                                        z28 = true;
                                        if (z24) {
                                        }
                                        if (this.f49j0 == 8) {
                                        }
                                        if (z27) {
                                        }
                                        if (z30) {
                                        }
                                        gVar15 = gVar8;
                                        i33 = i29;
                                        z31 = z28;
                                        if (z31) {
                                        }
                                        if (z30) {
                                        }
                                        if (z30) {
                                        }
                                        i34 = 5;
                                        i35 = i34;
                                    }
                                    z26 = false;
                                    if (z25) {
                                    }
                                    z27 = z25;
                                    z28 = true;
                                    if (z24) {
                                    }
                                    if (this.f49j0 == 8) {
                                    }
                                    if (z27) {
                                    }
                                    if (z30) {
                                    }
                                    gVar15 = gVar8;
                                    i33 = i29;
                                    z31 = z28;
                                    if (z31) {
                                    }
                                    if (z30) {
                                    }
                                    if (z30) {
                                    }
                                    i34 = 5;
                                    i35 = i34;
                                }
                            } else {
                                gVar3 = k15;
                                dVar.e(k13, gVar3, -eVar2.e(), 8);
                                if (z11) {
                                    dVar.f(k12, gVar, 0, 5);
                                    eVar4 = eVar2;
                                    i34 = 5;
                                    gVar13 = gVar3;
                                    gVar14 = k13;
                                    z29 = z23;
                                    z30 = z11;
                                    i35 = i34;
                                }
                            }
                            eVar4 = eVar2;
                            gVar13 = gVar3;
                            gVar14 = k13;
                            z29 = z23;
                        } else {
                            eVar4 = eVar2;
                            gVar14 = k13;
                            z29 = z23;
                            gVar13 = k15;
                            i35 = (z11 && (eVar.f29f.f27d instanceof a0.b)) ? 8 : 5;
                            z30 = z11;
                        }
                        if (z30 || !z29) {
                            return;
                        }
                        if (eVar4.f29f != null) {
                            i43 = eVar2.e();
                            gVar16 = gVar2;
                        } else {
                            gVar16 = gVar2;
                            i43 = 0;
                        }
                        if (gVar13 != gVar16) {
                            dVar.f(gVar16, gVar14, i43, i35);
                            return;
                        }
                        return;
                    }
                    eVar4 = eVar2;
                    gVar14 = k13;
                    z29 = z23;
                    gVar13 = k15;
                    i34 = 5;
                    z30 = z11;
                    i35 = i34;
                    if (z30) {
                        return;
                    } else {
                        return;
                    }
                }
                if (z14) {
                    dVar.e(k13, k12, 0, 3);
                    if (i12 > 0) {
                        dVar.f(k13, k12, i12, i22);
                    }
                    if (i13 < Integer.MAX_VALUE) {
                        dVar.g(k13, k12, i13, i22);
                    }
                } else {
                    dVar.e(k13, k12, i21, i22);
                }
                z23 = z13;
                i24 = i47;
                i25 = i44;
                if (z20) {
                }
                boolean z362 = z23;
                if (i24 < 2) {
                    return;
                } else {
                    return;
                }
            }
        }
        z21 = false;
        i19 = this.f46i;
        if (i19 != -1) {
            this.f46i = -1;
            i11 = i19;
            z21 = false;
        }
        i20 = this.f48j;
        if (i20 != -1) {
        }
        i20 = i11;
        int i502 = i20;
        if (this.f49j0 != 8) {
        }
        if (z20) {
        }
        if (!z21) {
        }
        z23 = z13;
        i24 = i47;
        i25 = i44;
        if (z20) {
        }
        boolean z3622 = z23;
        if (i24 < 2) {
        }
    }

    public final void f(e.b bVar, g gVar, e.b bVar2, int i10) {
        e.b bVar3;
        e.b bVar4;
        boolean z10;
        e.b bVar5 = e.b.CENTER;
        if (bVar == bVar5) {
            if (bVar2 == bVar5) {
                e.b bVar6 = e.b.LEFT;
                e j10 = j(bVar6);
                e.b bVar7 = e.b.RIGHT;
                e j11 = j(bVar7);
                e.b bVar8 = e.b.TOP;
                e j12 = j(bVar8);
                e.b bVar9 = e.b.BOTTOM;
                e j13 = j(bVar9);
                boolean z11 = true;
                if ((j10 != null && j10.h()) || (j11 != null && j11.h())) {
                    z10 = false;
                } else {
                    f(bVar6, gVar, bVar6, 0);
                    f(bVar7, gVar, bVar7, 0);
                    z10 = true;
                }
                if ((j12 != null && j12.h()) || (j13 != null && j13.h())) {
                    z11 = false;
                } else {
                    f(bVar8, gVar, bVar8, 0);
                    f(bVar9, gVar, bVar9, 0);
                }
                if (z10 && z11) {
                    j(bVar5).a(gVar.j(bVar5), 0);
                    return;
                }
                if (z10) {
                    e.b bVar10 = e.b.CENTER_X;
                    j(bVar10).a(gVar.j(bVar10), 0);
                    return;
                } else {
                    if (z11) {
                        e.b bVar11 = e.b.CENTER_Y;
                        j(bVar11).a(gVar.j(bVar11), 0);
                        return;
                    }
                    return;
                }
            }
            e.b bVar12 = e.b.LEFT;
            if (bVar2 != bVar12 && bVar2 != e.b.RIGHT) {
                e.b bVar13 = e.b.TOP;
                if (bVar2 == bVar13 || bVar2 == e.b.BOTTOM) {
                    f(bVar13, gVar, bVar2, 0);
                    f(e.b.BOTTOM, gVar, bVar2, 0);
                    j(bVar5).a(gVar.j(bVar2), 0);
                    return;
                }
                return;
            }
            f(bVar12, gVar, bVar2, 0);
            f(e.b.RIGHT, gVar, bVar2, 0);
            j(bVar5).a(gVar.j(bVar2), 0);
            return;
        }
        e.b bVar14 = e.b.CENTER_X;
        if (bVar == bVar14 && (bVar2 == (bVar4 = e.b.LEFT) || bVar2 == e.b.RIGHT)) {
            e j14 = j(bVar4);
            e j15 = gVar.j(bVar2);
            e j16 = j(e.b.RIGHT);
            j14.a(j15, 0);
            j16.a(j15, 0);
            j(bVar14).a(j15, 0);
            return;
        }
        e.b bVar15 = e.b.CENTER_Y;
        if (bVar == bVar15 && (bVar2 == (bVar3 = e.b.TOP) || bVar2 == e.b.BOTTOM)) {
            e j17 = gVar.j(bVar2);
            j(bVar3).a(j17, 0);
            j(e.b.BOTTOM).a(j17, 0);
            j(bVar15).a(j17, 0);
            return;
        }
        if (bVar == bVar14 && bVar2 == bVar14) {
            e.b bVar16 = e.b.LEFT;
            j(bVar16).a(gVar.j(bVar16), 0);
            e.b bVar17 = e.b.RIGHT;
            j(bVar17).a(gVar.j(bVar17), 0);
            j(bVar14).a(gVar.j(bVar2), 0);
            return;
        }
        if (bVar == bVar15 && bVar2 == bVar15) {
            e.b bVar18 = e.b.TOP;
            j(bVar18).a(gVar.j(bVar18), 0);
            e.b bVar19 = e.b.BOTTOM;
            j(bVar19).a(gVar.j(bVar19), 0);
            j(bVar15).a(gVar.j(bVar2), 0);
            return;
        }
        e j18 = j(bVar);
        e j19 = gVar.j(bVar2);
        if (j18.i(j19)) {
            e.b bVar20 = e.b.BASELINE;
            if (bVar == bVar20) {
                e j20 = j(e.b.TOP);
                e j21 = j(e.b.BOTTOM);
                if (j20 != null) {
                    j20.j();
                }
                if (j21 != null) {
                    j21.j();
                }
            } else if (bVar != e.b.TOP && bVar != e.b.BOTTOM) {
                if (bVar == e.b.LEFT || bVar == e.b.RIGHT) {
                    e j22 = j(bVar5);
                    if (j22.f29f != j19) {
                        j22.j();
                    }
                    e f10 = j(bVar).f();
                    e j23 = j(bVar14);
                    if (j23.h()) {
                        f10.j();
                        j23.j();
                    }
                }
            } else {
                e j24 = j(bVar20);
                if (j24 != null) {
                    j24.j();
                }
                e j25 = j(bVar5);
                if (j25.f29f != j19) {
                    j25.j();
                }
                e f11 = j(bVar).f();
                e j26 = j(bVar15);
                if (j26.h()) {
                    f11.j();
                    j26.j();
                }
            }
            j18.a(j19, i10);
        }
    }

    public final void g(e eVar, e eVar2, int i10) {
        if (eVar.f27d == this) {
            f(eVar.f28e, eVar2.f27d, eVar2.f28e, i10);
        }
    }

    public final void h(y.d dVar) {
        dVar.k(this.K);
        dVar.k(this.L);
        dVar.k(this.M);
        dVar.k(this.N);
        if (this.f40d0 > 0) {
            dVar.k(this.O);
        }
    }

    public final void i() {
        if (this.f39d == null) {
            this.f39d = new b0.l(this);
        }
        if (this.f41e == null) {
            this.f41e = new b0.n(this);
        }
    }

    public e j(e.b bVar) {
        switch (a.f73a[bVar.ordinal()]) {
            case 1:
                return this.K;
            case 2:
                return this.L;
            case 3:
                return this.M;
            case 4:
                return this.N;
            case 5:
                return this.O;
            case 6:
                return this.R;
            case 7:
                return this.P;
            case 8:
                return this.Q;
            case 9:
                return null;
            default:
                throw new AssertionError(bVar.name());
        }
    }

    public final b k(int i10) {
        b[] bVarArr = this.V;
        if (i10 == 0) {
            return bVarArr[0];
        }
        if (i10 == 1) {
            return bVarArr[1];
        }
        return null;
    }

    public final int l() {
        if (this.f49j0 == 8) {
            return 0;
        }
        return this.Y;
    }

    public final g m(int i10) {
        e eVar;
        e eVar2;
        if (i10 == 0) {
            e eVar3 = this.M;
            e eVar4 = eVar3.f29f;
            if (eVar4 != null && eVar4.f29f == eVar3) {
                return eVar4.f27d;
            }
            return null;
        }
        if (i10 == 1 && (eVar2 = (eVar = this.N).f29f) != null && eVar2.f29f == eVar) {
            return eVar2.f27d;
        }
        return null;
    }

    public final g n(int i10) {
        e eVar;
        e eVar2;
        if (i10 == 0) {
            e eVar3 = this.K;
            e eVar4 = eVar3.f29f;
            if (eVar4 != null && eVar4.f29f == eVar3) {
                return eVar4.f27d;
            }
            return null;
        }
        if (i10 == 1 && (eVar2 = (eVar = this.L).f29f) != null && eVar2.f29f == eVar) {
            return eVar2.f27d;
        }
        return null;
    }

    public void o(StringBuilder sb2) {
        sb2.append("  " + this.f50k + ":{\n");
        StringBuilder sb3 = new StringBuilder("    actualWidth:");
        sb3.append(this.X);
        sb2.append(sb3.toString());
        sb2.append("\n");
        sb2.append("    actualHeight:" + this.Y);
        sb2.append("\n");
        sb2.append("    actualLeft:" + this.f36b0);
        sb2.append("\n");
        sb2.append("    actualTop:" + this.f38c0);
        sb2.append("\n");
        q(sb2, "left", this.K);
        q(sb2, "top", this.L);
        q(sb2, "right", this.M);
        q(sb2, "bottom", this.N);
        q(sb2, "baseline", this.O);
        q(sb2, "centerX", this.P);
        q(sb2, "centerY", this.Q);
        int i10 = this.X;
        int i11 = this.e0;
        int[] iArr = this.D;
        int i12 = iArr[0];
        int i13 = this.f68v;
        int i14 = this.f66s;
        float f10 = this.f70x;
        float[] fArr = this.f57n0;
        float f11 = fArr[0];
        p(sb2, "    width", i10, i11, i12, i13, i14, f10);
        int i15 = this.Y;
        int i16 = this.f43f0;
        int i17 = iArr[1];
        int i18 = this.f71y;
        int i19 = this.f67t;
        float f12 = this.A;
        float f13 = fArr[1];
        p(sb2, "    height", i15, i16, i17, i18, i19, f12);
        float f14 = this.Z;
        int i20 = this.f34a0;
        if (f14 != 0.0f) {
            sb2.append("    dimensionRatio");
            sb2.append(" :  [");
            sb2.append(f14);
            sb2.append(",");
            sb2.append(i20);
            sb2.append("");
            sb2.append("],\n");
        }
        I(sb2, "    horizontalBias", this.g0, 0.5f);
        I(sb2, "    verticalBias", this.f45h0, 0.5f);
        H(this.f53l0, 0, "    horizontalChainStyle", sb2);
        H(this.f55m0, 0, "    verticalChainStyle", sb2);
        sb2.append("  }");
    }

    public final int r() {
        if (this.f49j0 == 8) {
            return 0;
        }
        return this.X;
    }

    public final int s() {
        g gVar = this.W;
        if (gVar != null && (gVar instanceof h)) {
            return ((h) gVar).f81z0 + this.f36b0;
        }
        return this.f36b0;
    }

    public final int t() {
        g gVar = this.W;
        if (gVar != null && (gVar instanceof h)) {
            return ((h) gVar).A0 + this.f38c0;
        }
        return this.f38c0;
    }

    public String toString() {
        String str = "";
        StringBuilder o10 = a0.a.o("");
        if (this.f51k0 != null) {
            str = a0.a.n(new StringBuilder("id: "), this.f51k0, " ");
        }
        o10.append(str);
        o10.append("(");
        o10.append(this.f36b0);
        o10.append(", ");
        o10.append(this.f38c0);
        o10.append(") - (");
        o10.append(this.X);
        o10.append(" x ");
        return f.k(o10, this.Y, ")");
    }

    public final boolean u(int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        if (i10 == 0) {
            if (this.K.f29f != null) {
                i14 = 1;
            } else {
                i14 = 0;
            }
            if (this.M.f29f != null) {
                i15 = 1;
            } else {
                i15 = 0;
            }
            if (i14 + i15 < 2) {
                return true;
            }
            return false;
        }
        if (this.L.f29f != null) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        if (this.N.f29f != null) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        int i16 = i11 + i12;
        if (this.O.f29f != null) {
            i13 = 1;
        } else {
            i13 = 0;
        }
        if (i16 + i13 < 2) {
            return true;
        }
        return false;
    }

    public final boolean v(int i10, int i11) {
        e eVar;
        e eVar2;
        e eVar3;
        e eVar4;
        if (i10 == 0) {
            e eVar5 = this.K;
            e eVar6 = eVar5.f29f;
            if (eVar6 != null && eVar6.f26c && (eVar4 = (eVar3 = this.M).f29f) != null && eVar4.f26c) {
                if ((eVar4.d() - eVar3.e()) - (eVar5.e() + eVar5.f29f.d()) >= i11) {
                    return true;
                }
                return false;
            }
        } else {
            e eVar7 = this.L;
            e eVar8 = eVar7.f29f;
            if (eVar8 != null && eVar8.f26c && (eVar2 = (eVar = this.N).f29f) != null && eVar2.f26c) {
                if ((eVar2.d() - eVar.e()) - (eVar7.e() + eVar7.f29f.d()) >= i11) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void w(e.b bVar, g gVar, e.b bVar2, int i10, int i11) {
        j(bVar).b(gVar.j(bVar2), i10, i11, true);
    }

    public final boolean x(int i10) {
        e eVar;
        e eVar2;
        int i11 = i10 * 2;
        e[] eVarArr = this.S;
        e eVar3 = eVarArr[i11];
        e eVar4 = eVar3.f29f;
        if (eVar4 != null && eVar4.f29f != eVar3 && (eVar2 = (eVar = eVarArr[i11 + 1]).f29f) != null && eVar2.f29f == eVar) {
            return true;
        }
        return false;
    }

    public final boolean y() {
        e eVar = this.K;
        e eVar2 = eVar.f29f;
        if (eVar2 == null || eVar2.f29f != eVar) {
            e eVar3 = this.M;
            e eVar4 = eVar3.f29f;
            if (eVar4 != null && eVar4.f29f == eVar3) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean z() {
        e eVar = this.L;
        e eVar2 = eVar.f29f;
        if (eVar2 == null || eVar2.f29f != eVar) {
            e eVar3 = this.N;
            e eVar4 = eVar3.f29f;
            if (eVar4 != null && eVar4.f29f == eVar3) {
                return true;
            }
            return false;
        }
        return true;
    }
}
