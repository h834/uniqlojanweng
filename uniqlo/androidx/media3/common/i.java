package androidx.media3.common;

import androidx.media3.common.g;
import androidx.media3.common.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: Format.java */
/* loaded from: classes.dex */
public final class i implements d {
    public static final i Q = new i(new a());
    public static final String R = d2.y.G(0);
    public static final String S = d2.y.G(1);
    public static final String T = d2.y.G(2);
    public static final String U = d2.y.G(3);
    public static final String V = d2.y.G(4);
    public static final String W = d2.y.G(5);
    public static final String X = d2.y.G(6);
    public static final String Y = d2.y.G(7);
    public static final String Z = d2.y.G(8);

    /* renamed from: a0, reason: collision with root package name */
    public static final String f3940a0 = d2.y.G(9);

    /* renamed from: b0, reason: collision with root package name */
    public static final String f3941b0 = d2.y.G(10);

    /* renamed from: c0, reason: collision with root package name */
    public static final String f3942c0 = d2.y.G(11);

    /* renamed from: d0, reason: collision with root package name */
    public static final String f3943d0 = d2.y.G(12);
    public static final String e0 = d2.y.G(13);

    /* renamed from: f0, reason: collision with root package name */
    public static final String f3944f0 = d2.y.G(14);
    public static final String g0 = d2.y.G(15);

    /* renamed from: h0, reason: collision with root package name */
    public static final String f3945h0 = d2.y.G(16);

    /* renamed from: i0, reason: collision with root package name */
    public static final String f3946i0 = d2.y.G(17);

    /* renamed from: j0, reason: collision with root package name */
    public static final String f3947j0 = d2.y.G(18);

    /* renamed from: k0, reason: collision with root package name */
    public static final String f3948k0 = d2.y.G(19);

    /* renamed from: l0, reason: collision with root package name */
    public static final String f3949l0 = d2.y.G(20);

    /* renamed from: m0, reason: collision with root package name */
    public static final String f3950m0 = d2.y.G(21);

    /* renamed from: n0, reason: collision with root package name */
    public static final String f3951n0 = d2.y.G(22);

    /* renamed from: o0, reason: collision with root package name */
    public static final String f3952o0 = d2.y.G(23);

    /* renamed from: p0, reason: collision with root package name */
    public static final String f3953p0 = d2.y.G(24);

    /* renamed from: q0, reason: collision with root package name */
    public static final String f3954q0 = d2.y.G(25);

    /* renamed from: r0, reason: collision with root package name */
    public static final String f3955r0 = d2.y.G(26);

    /* renamed from: s0, reason: collision with root package name */
    public static final String f3956s0 = d2.y.G(27);

    /* renamed from: t0, reason: collision with root package name */
    public static final String f3957t0 = d2.y.G(28);

    /* renamed from: u0, reason: collision with root package name */
    public static final String f3958u0 = d2.y.G(29);

    /* renamed from: v0, reason: collision with root package name */
    public static final String f3959v0 = d2.y.G(30);

    /* renamed from: w0, reason: collision with root package name */
    public static final String f3960w0 = d2.y.G(31);

    /* renamed from: x0, reason: collision with root package name */
    public static final a2.j f3961x0 = new a2.j(0);
    public final float A;
    public final int B;
    public final float C;
    public final byte[] D;
    public final int E;
    public final e F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public final int L;
    public final int M;
    public final int N;
    public final int O;
    public int P;

    /* renamed from: a, reason: collision with root package name */
    public final String f3962a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3963b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3964c;

    /* renamed from: d, reason: collision with root package name */
    public final int f3965d;

    /* renamed from: e, reason: collision with root package name */
    public final int f3966e;

    /* renamed from: f, reason: collision with root package name */
    public final int f3967f;

    /* renamed from: i, reason: collision with root package name */
    public final int f3968i;

    /* renamed from: p, reason: collision with root package name */
    public final int f3969p;

    /* renamed from: q, reason: collision with root package name */
    public final String f3970q;

    /* renamed from: r, reason: collision with root package name */
    public final m f3971r;

    /* renamed from: s, reason: collision with root package name */
    public final String f3972s;

    /* renamed from: t, reason: collision with root package name */
    public final String f3973t;
    public final int u;

    /* renamed from: v, reason: collision with root package name */
    public final List<byte[]> f3974v;

    /* renamed from: w, reason: collision with root package name */
    public final g f3975w;

    /* renamed from: x, reason: collision with root package name */
    public final long f3976x;

    /* renamed from: y, reason: collision with root package name */
    public final int f3977y;

    /* renamed from: z, reason: collision with root package name */
    public final int f3978z;

    public i(a aVar) {
        this.f3962a = aVar.f3979a;
        this.f3963b = aVar.f3980b;
        this.f3964c = d2.y.L(aVar.f3981c);
        this.f3965d = aVar.f3982d;
        this.f3966e = aVar.f3983e;
        int i10 = aVar.f3984f;
        this.f3967f = i10;
        int i11 = aVar.f3985g;
        this.f3968i = i11;
        this.f3969p = i11 != -1 ? i11 : i10;
        this.f3970q = aVar.h;
        this.f3971r = aVar.f3986i;
        this.f3972s = aVar.f3987j;
        this.f3973t = aVar.f3988k;
        this.u = aVar.f3989l;
        List<byte[]> list = aVar.f3990m;
        this.f3974v = list == null ? Collections.emptyList() : list;
        g gVar = aVar.f3991n;
        this.f3975w = gVar;
        this.f3976x = aVar.f3992o;
        this.f3977y = aVar.f3993p;
        this.f3978z = aVar.f3994q;
        this.A = aVar.f3995r;
        int i12 = aVar.f3996s;
        this.B = i12 == -1 ? 0 : i12;
        float f10 = aVar.f3997t;
        this.C = f10 == -1.0f ? 1.0f : f10;
        this.D = aVar.u;
        this.E = aVar.f3998v;
        this.F = aVar.f3999w;
        this.G = aVar.f4000x;
        this.H = aVar.f4001y;
        this.I = aVar.f4002z;
        int i13 = aVar.A;
        this.J = i13 == -1 ? 0 : i13;
        int i14 = aVar.B;
        this.K = i14 != -1 ? i14 : 0;
        this.L = aVar.C;
        this.M = aVar.D;
        this.N = aVar.E;
        int i15 = aVar.F;
        if (i15 == 0 && gVar != null) {
            this.O = 1;
        } else {
            this.O = i15;
        }
    }

    public static String d(int i10) {
        return f3943d0 + "_" + Integer.toString(i10, 36);
    }

    public final a a() {
        return new a(this);
    }

    public final i b(int i10) {
        a a10 = a();
        a10.F = i10;
        return a10.a();
    }

    public final boolean c(i iVar) {
        List<byte[]> list = this.f3974v;
        if (list.size() != iVar.f3974v.size()) {
            return false;
        }
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (!Arrays.equals(list.get(i10), iVar.f3974v.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public final i e(i iVar) {
        String str;
        String str2;
        float f10;
        g gVar;
        boolean z10;
        float f11;
        int i10;
        boolean z11;
        boolean z12;
        if (this == iVar) {
            return this;
        }
        int i11 = a2.n.i(this.f3973t);
        String str3 = iVar.f3962a;
        String str4 = iVar.f3963b;
        if (str4 == null) {
            str4 = this.f3963b;
        }
        if ((i11 != 3 && i11 != 1) || (str = iVar.f3964c) == null) {
            str = this.f3964c;
        }
        int i12 = this.f3967f;
        if (i12 == -1) {
            i12 = iVar.f3967f;
        }
        int i13 = this.f3968i;
        if (i13 == -1) {
            i13 = iVar.f3968i;
        }
        String str5 = this.f3970q;
        if (str5 == null) {
            String p10 = d2.y.p(i11, iVar.f3970q);
            if (d2.y.S(p10).length == 1) {
                str5 = p10;
            }
        }
        m mVar = iVar.f3971r;
        m mVar2 = this.f3971r;
        if (mVar2 != null) {
            if (mVar != null) {
                m.b[] bVarArr = mVar.f4174a;
                if (bVarArr.length != 0) {
                    int i14 = d2.y.f11361a;
                    m.b[] bVarArr2 = mVar2.f4174a;
                    Object[] copyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, copyOf, bVarArr2.length, bVarArr.length);
                    mVar2 = new m(mVar2.f4175b, (m.b[]) copyOf);
                }
            }
            mVar = mVar2;
        }
        float f12 = this.A;
        if (f12 == -1.0f && i11 == 2) {
            f12 = iVar.A;
        }
        int i15 = this.f3965d | iVar.f3965d;
        int i16 = this.f3966e | iVar.f3966e;
        ArrayList arrayList = new ArrayList();
        g gVar2 = iVar.f3975w;
        if (gVar2 != null) {
            g.b[] bVarArr3 = gVar2.f3928a;
            int length = bVarArr3.length;
            int i17 = 0;
            while (i17 < length) {
                int i18 = length;
                g.b bVar = bVarArr3[i17];
                g.b[] bVarArr4 = bVarArr3;
                if (bVar.f3936e != null) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12) {
                    arrayList.add(bVar);
                }
                i17++;
                length = i18;
                bVarArr3 = bVarArr4;
            }
            str2 = gVar2.f3930c;
        } else {
            str2 = null;
        }
        g gVar3 = this.f3975w;
        if (gVar3 != null) {
            if (str2 == null) {
                str2 = gVar3.f3930c;
            }
            int size = arrayList.size();
            g.b[] bVarArr5 = gVar3.f3928a;
            int length2 = bVarArr5.length;
            String str6 = str2;
            int i19 = 0;
            while (i19 < length2) {
                int i20 = length2;
                g.b bVar2 = bVarArr5[i19];
                g.b[] bVarArr6 = bVarArr5;
                if (bVar2.f3936e != null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    int i21 = 0;
                    while (true) {
                        if (i21 < size) {
                            i10 = size;
                            f11 = f12;
                            if (((g.b) arrayList.get(i21)).f3933b.equals(bVar2.f3933b)) {
                                z11 = true;
                                break;
                            }
                            i21++;
                            f12 = f11;
                            size = i10;
                        } else {
                            f11 = f12;
                            i10 = size;
                            z11 = false;
                            break;
                        }
                    }
                    if (!z11) {
                        arrayList.add(bVar2);
                    }
                } else {
                    f11 = f12;
                    i10 = size;
                }
                i19++;
                length2 = i20;
                bVarArr5 = bVarArr6;
                f12 = f11;
                size = i10;
            }
            f10 = f12;
            str2 = str6;
        } else {
            f10 = f12;
        }
        if (arrayList.isEmpty()) {
            gVar = null;
        } else {
            gVar = new g(str2, arrayList);
        }
        a aVar = new a(this);
        aVar.f3979a = str3;
        aVar.f3980b = str4;
        aVar.f3981c = str;
        aVar.f3982d = i15;
        aVar.f3983e = i16;
        aVar.f3984f = i12;
        aVar.f3985g = i13;
        aVar.h = str5;
        aVar.f3986i = mVar;
        aVar.f3991n = gVar;
        aVar.f3995r = f10;
        return new i(aVar);
    }

    public final boolean equals(Object obj) {
        int i10;
        if (this == obj) {
            return true;
        }
        if (obj == null || i.class != obj.getClass()) {
            return false;
        }
        i iVar = (i) obj;
        int i11 = this.P;
        if (i11 != 0 && (i10 = iVar.P) != 0 && i11 != i10) {
            return false;
        }
        if (this.f3965d == iVar.f3965d && this.f3966e == iVar.f3966e && this.f3967f == iVar.f3967f && this.f3968i == iVar.f3968i && this.u == iVar.u && this.f3976x == iVar.f3976x && this.f3977y == iVar.f3977y && this.f3978z == iVar.f3978z && this.B == iVar.B && this.E == iVar.E && this.G == iVar.G && this.H == iVar.H && this.I == iVar.I && this.J == iVar.J && this.K == iVar.K && this.L == iVar.L && this.M == iVar.M && this.N == iVar.N && this.O == iVar.O && Float.compare(this.A, iVar.A) == 0 && Float.compare(this.C, iVar.C) == 0 && d2.y.a(this.f3962a, iVar.f3962a) && d2.y.a(this.f3963b, iVar.f3963b) && d2.y.a(this.f3970q, iVar.f3970q) && d2.y.a(this.f3972s, iVar.f3972s) && d2.y.a(this.f3973t, iVar.f3973t) && d2.y.a(this.f3964c, iVar.f3964c) && Arrays.equals(this.D, iVar.D) && d2.y.a(this.f3971r, iVar.f3971r) && d2.y.a(this.F, iVar.F) && d2.y.a(this.f3975w, iVar.f3975w) && c(iVar)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        if (this.P == 0) {
            int i11 = 0;
            String str = this.f3962a;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i12 = (527 + hashCode) * 31;
            String str2 = this.f3963b;
            if (str2 != null) {
                i10 = str2.hashCode();
            } else {
                i10 = 0;
            }
            int i13 = (i12 + i10) * 31;
            String str3 = this.f3964c;
            if (str3 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str3.hashCode();
            }
            int i14 = (((((((((i13 + hashCode2) * 31) + this.f3965d) * 31) + this.f3966e) * 31) + this.f3967f) * 31) + this.f3968i) * 31;
            String str4 = this.f3970q;
            if (str4 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str4.hashCode();
            }
            int i15 = (i14 + hashCode3) * 31;
            m mVar = this.f3971r;
            if (mVar == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = mVar.hashCode();
            }
            int i16 = (i15 + hashCode4) * 31;
            String str5 = this.f3972s;
            if (str5 == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = str5.hashCode();
            }
            int i17 = (i16 + hashCode5) * 31;
            String str6 = this.f3973t;
            if (str6 != null) {
                i11 = str6.hashCode();
            }
            this.P = ((((((((((((((((((((Float.floatToIntBits(this.C) + ((((Float.floatToIntBits(this.A) + ((((((((((i17 + i11) * 31) + this.u) * 31) + ((int) this.f3976x)) * 31) + this.f3977y) * 31) + this.f3978z) * 31)) * 31) + this.B) * 31)) * 31) + this.E) * 31) + this.G) * 31) + this.H) * 31) + this.I) * 31) + this.J) * 31) + this.K) * 31) + this.L) * 31) + this.M) * 31) + this.N) * 31) + this.O;
        }
        return this.P;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Format(");
        sb2.append(this.f3962a);
        sb2.append(", ");
        sb2.append(this.f3963b);
        sb2.append(", ");
        sb2.append(this.f3972s);
        sb2.append(", ");
        sb2.append(this.f3973t);
        sb2.append(", ");
        sb2.append(this.f3970q);
        sb2.append(", ");
        sb2.append(this.f3969p);
        sb2.append(", ");
        sb2.append(this.f3964c);
        sb2.append(", [");
        sb2.append(this.f3977y);
        sb2.append(", ");
        sb2.append(this.f3978z);
        sb2.append(", ");
        sb2.append(this.A);
        sb2.append("], [");
        sb2.append(this.G);
        sb2.append(", ");
        return a0.f.k(sb2, this.H, "])");
    }

    /* compiled from: Format.java */
    /* loaded from: classes.dex */
    public static final class a {
        public int A;
        public int B;
        public int C;
        public int D;
        public int E;
        public int F;

        /* renamed from: a, reason: collision with root package name */
        public String f3979a;

        /* renamed from: b, reason: collision with root package name */
        public String f3980b;

        /* renamed from: c, reason: collision with root package name */
        public String f3981c;

        /* renamed from: d, reason: collision with root package name */
        public int f3982d;

        /* renamed from: e, reason: collision with root package name */
        public int f3983e;

        /* renamed from: f, reason: collision with root package name */
        public int f3984f;

        /* renamed from: g, reason: collision with root package name */
        public int f3985g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public m f3986i;

        /* renamed from: j, reason: collision with root package name */
        public String f3987j;

        /* renamed from: k, reason: collision with root package name */
        public String f3988k;

        /* renamed from: l, reason: collision with root package name */
        public int f3989l;

        /* renamed from: m, reason: collision with root package name */
        public List<byte[]> f3990m;

        /* renamed from: n, reason: collision with root package name */
        public g f3991n;

        /* renamed from: o, reason: collision with root package name */
        public long f3992o;

        /* renamed from: p, reason: collision with root package name */
        public int f3993p;

        /* renamed from: q, reason: collision with root package name */
        public int f3994q;

        /* renamed from: r, reason: collision with root package name */
        public float f3995r;

        /* renamed from: s, reason: collision with root package name */
        public int f3996s;

        /* renamed from: t, reason: collision with root package name */
        public float f3997t;
        public byte[] u;

        /* renamed from: v, reason: collision with root package name */
        public int f3998v;

        /* renamed from: w, reason: collision with root package name */
        public e f3999w;

        /* renamed from: x, reason: collision with root package name */
        public int f4000x;

        /* renamed from: y, reason: collision with root package name */
        public int f4001y;

        /* renamed from: z, reason: collision with root package name */
        public int f4002z;

        public a() {
            this.f3984f = -1;
            this.f3985g = -1;
            this.f3989l = -1;
            this.f3992o = Long.MAX_VALUE;
            this.f3993p = -1;
            this.f3994q = -1;
            this.f3995r = -1.0f;
            this.f3997t = 1.0f;
            this.f3998v = -1;
            this.f4000x = -1;
            this.f4001y = -1;
            this.f4002z = -1;
            this.C = -1;
            this.D = -1;
            this.E = -1;
            this.F = 0;
        }

        public final i a() {
            return new i(this);
        }

        public final void b(int i10) {
            this.f3979a = Integer.toString(i10);
        }

        public a(i iVar) {
            this.f3979a = iVar.f3962a;
            this.f3980b = iVar.f3963b;
            this.f3981c = iVar.f3964c;
            this.f3982d = iVar.f3965d;
            this.f3983e = iVar.f3966e;
            this.f3984f = iVar.f3967f;
            this.f3985g = iVar.f3968i;
            this.h = iVar.f3970q;
            this.f3986i = iVar.f3971r;
            this.f3987j = iVar.f3972s;
            this.f3988k = iVar.f3973t;
            this.f3989l = iVar.u;
            this.f3990m = iVar.f3974v;
            this.f3991n = iVar.f3975w;
            this.f3992o = iVar.f3976x;
            this.f3993p = iVar.f3977y;
            this.f3994q = iVar.f3978z;
            this.f3995r = iVar.A;
            this.f3996s = iVar.B;
            this.f3997t = iVar.C;
            this.u = iVar.D;
            this.f3998v = iVar.E;
            this.f3999w = iVar.F;
            this.f4000x = iVar.G;
            this.f4001y = iVar.H;
            this.f4002z = iVar.I;
            this.A = iVar.J;
            this.B = iVar.K;
            this.C = iVar.L;
            this.D = iVar.M;
            this.E = iVar.N;
            this.F = iVar.O;
        }
    }
}
