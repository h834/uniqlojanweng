package androidx.media3.common;

import android.net.Uri;
import android.util.Pair;
import androidx.media3.common.a;
import androidx.media3.common.k;

/* compiled from: Timeline.java */
/* loaded from: classes.dex */
public abstract class t implements d {

    /* renamed from: a, reason: collision with root package name */
    public static final a f4207a = new a();

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public class a extends t {
        @Override // androidx.media3.common.t
        public final int b(Object obj) {
            return -1;
        }

        @Override // androidx.media3.common.t
        public final b f(int i10, b bVar, boolean z10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.t
        public final int h() {
            return 0;
        }

        @Override // androidx.media3.common.t
        public final Object l(int i10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.t
        public final c n(int i10, c cVar, long j10) {
            throw new IndexOutOfBoundsException();
        }

        @Override // androidx.media3.common.t
        public final int o() {
            return 0;
        }
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class b implements d {

        /* renamed from: p, reason: collision with root package name */
        public static final String f4208p = d2.y.G(0);

        /* renamed from: q, reason: collision with root package name */
        public static final String f4209q = d2.y.G(1);

        /* renamed from: r, reason: collision with root package name */
        public static final String f4210r = d2.y.G(2);

        /* renamed from: s, reason: collision with root package name */
        public static final String f4211s = d2.y.G(3);

        /* renamed from: t, reason: collision with root package name */
        public static final String f4212t = d2.y.G(4);

        /* renamed from: a, reason: collision with root package name */
        public Object f4213a;

        /* renamed from: b, reason: collision with root package name */
        public Object f4214b;

        /* renamed from: c, reason: collision with root package name */
        public int f4215c;

        /* renamed from: d, reason: collision with root package name */
        public long f4216d;

        /* renamed from: e, reason: collision with root package name */
        public long f4217e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f4218f;

        /* renamed from: i, reason: collision with root package name */
        public androidx.media3.common.a f4219i = androidx.media3.common.a.f3872i;

        static {
            new a2.k(3);
        }

        public final long a(int i10, int i11) {
            a.C0036a a10 = this.f4219i.a(i10);
            if (a10.f3893b != -1) {
                return a10.f3897f[i11];
            }
            return -9223372036854775807L;
        }

        public final int b(long j10) {
            int i10;
            boolean z10;
            androidx.media3.common.a aVar = this.f4219i;
            long j11 = this.f4216d;
            aVar.getClass();
            if (j10 == Long.MIN_VALUE) {
                return -1;
            }
            if (j11 != -9223372036854775807L && j10 >= j11) {
                return -1;
            }
            int i11 = aVar.f3882e;
            while (true) {
                i10 = aVar.f3879b;
                if (i11 >= i10) {
                    break;
                }
                if (aVar.a(i11).f3892a == Long.MIN_VALUE || aVar.a(i11).f3892a > j10) {
                    a.C0036a a10 = aVar.a(i11);
                    int i12 = a10.f3893b;
                    if (i12 != -1 && a10.a(-1) >= i12) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (z10) {
                        break;
                    }
                }
                i11++;
            }
            if (i11 >= i10) {
                return -1;
            }
            return i11;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0033 A[LOOP:0: B:2:0x0008->B:14:0x0033, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0036 A[EDGE_INSN: B:15:0x0036->B:16:0x0036 BREAK  A[LOOP:0: B:2:0x0008->B:14:0x0033], SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final int c(long j10) {
            boolean z10;
            androidx.media3.common.a aVar = this.f4219i;
            long j11 = this.f4216d;
            boolean z11 = true;
            int i10 = aVar.f3879b - 1;
            while (i10 >= 0) {
                if (j10 != Long.MIN_VALUE) {
                    long j12 = aVar.a(i10).f3892a;
                    if (j12 != Long.MIN_VALUE ? j10 < j12 : !(j11 != -9223372036854775807L && j10 >= j11)) {
                        z10 = true;
                        if (z10) {
                            break;
                        }
                        i10--;
                    }
                }
                z10 = false;
                if (z10) {
                }
            }
            if (i10 >= 0) {
                a.C0036a a10 = aVar.a(i10);
                int i11 = a10.f3893b;
                if (i11 != -1) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < i11) {
                            int i13 = a10.f3896e[i12];
                            if (i13 == 0 || i13 == 1) {
                                break;
                            }
                            i12++;
                        } else {
                            z11 = false;
                            break;
                        }
                    }
                }
                if (z11) {
                    return i10;
                }
            }
            return -1;
        }

        public final long d(int i10) {
            return this.f4219i.a(i10).f3892a;
        }

        public final int e(int i10, int i11) {
            a.C0036a a10 = this.f4219i.a(i10);
            if (a10.f3893b != -1) {
                return a10.f3896e[i11];
            }
            return 0;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            if (d2.y.a(this.f4213a, bVar.f4213a) && d2.y.a(this.f4214b, bVar.f4214b) && this.f4215c == bVar.f4215c && this.f4216d == bVar.f4216d && this.f4217e == bVar.f4217e && this.f4218f == bVar.f4218f && d2.y.a(this.f4219i, bVar.f4219i)) {
                return true;
            }
            return false;
        }

        public final int f(int i10) {
            return this.f4219i.a(i10).a(-1);
        }

        public final boolean g(int i10) {
            return this.f4219i.a(i10).f3899p;
        }

        public final void h(Object obj, Object obj2, int i10, long j10, long j11, androidx.media3.common.a aVar, boolean z10) {
            this.f4213a = obj;
            this.f4214b = obj2;
            this.f4215c = i10;
            this.f4216d = j10;
            this.f4217e = j11;
            this.f4219i = aVar;
            this.f4218f = z10;
        }

        public final int hashCode() {
            int hashCode;
            Object obj = this.f4213a;
            int i10 = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            int i11 = (217 + hashCode) * 31;
            Object obj2 = this.f4214b;
            if (obj2 != null) {
                i10 = obj2.hashCode();
            }
            int i12 = (((i11 + i10) * 31) + this.f4215c) * 31;
            long j10 = this.f4216d;
            int i13 = (i12 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f4217e;
            return this.f4219i.hashCode() + ((((i13 + ((int) (j11 ^ (j11 >>> 32)))) * 31) + (this.f4218f ? 1 : 0)) * 31);
        }
    }

    /* compiled from: Timeline.java */
    /* loaded from: classes.dex */
    public static final class c implements d {
        public static final k B;
        public static final String C;
        public static final String D;
        public static final String E;
        public static final String F;
        public static final String G;
        public static final String H;
        public static final String I;
        public static final String J;
        public static final String K;
        public static final String L;
        public static final String M;
        public static final String N;
        public static final String O;

        /* renamed from: b, reason: collision with root package name */
        @Deprecated
        public Object f4222b;

        /* renamed from: d, reason: collision with root package name */
        public Object f4224d;

        /* renamed from: e, reason: collision with root package name */
        public long f4225e;

        /* renamed from: f, reason: collision with root package name */
        public long f4226f;

        /* renamed from: i, reason: collision with root package name */
        public long f4227i;

        /* renamed from: p, reason: collision with root package name */
        public boolean f4228p;

        /* renamed from: q, reason: collision with root package name */
        public boolean f4229q;

        /* renamed from: r, reason: collision with root package name */
        @Deprecated
        public boolean f4230r;

        /* renamed from: s, reason: collision with root package name */
        public k.e f4231s;

        /* renamed from: t, reason: collision with root package name */
        public boolean f4232t;
        public long u;

        /* renamed from: v, reason: collision with root package name */
        public long f4233v;

        /* renamed from: w, reason: collision with root package name */
        public int f4234w;

        /* renamed from: x, reason: collision with root package name */
        public int f4235x;

        /* renamed from: y, reason: collision with root package name */
        public long f4236y;

        /* renamed from: z, reason: collision with root package name */
        public static final Object f4220z = new Object();
        public static final Object A = new Object();

        /* renamed from: a, reason: collision with root package name */
        public Object f4221a = f4220z;

        /* renamed from: c, reason: collision with root package name */
        public k f4223c = B;

        static {
            k.a aVar = new k.a();
            aVar.f4020a = "androidx.media3.common.Timeline";
            aVar.f4021b = Uri.EMPTY;
            B = aVar.a();
            C = d2.y.G(1);
            D = d2.y.G(2);
            E = d2.y.G(3);
            F = d2.y.G(4);
            G = d2.y.G(5);
            H = d2.y.G(6);
            I = d2.y.G(7);
            J = d2.y.G(8);
            K = d2.y.G(9);
            L = d2.y.G(10);
            M = d2.y.G(11);
            N = d2.y.G(12);
            O = d2.y.G(13);
            new a2.b(5);
        }

        public final boolean a() {
            boolean z10;
            boolean z11;
            boolean z12 = this.f4230r;
            if (this.f4231s != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z12 == z10) {
                z11 = true;
            } else {
                z11 = false;
            }
            ac.g.i(z11);
            if (this.f4231s != null) {
                return true;
            }
            return false;
        }

        public final void b(Object obj, k kVar, Object obj2, long j10, long j11, long j12, boolean z10, boolean z11, k.e eVar, long j13, long j14, int i10, int i11, long j15) {
            k kVar2;
            Object obj3;
            boolean z12;
            k.g gVar;
            this.f4221a = obj;
            if (kVar != null) {
                kVar2 = kVar;
            } else {
                kVar2 = B;
            }
            this.f4223c = kVar2;
            if (kVar != null && (gVar = kVar.f4015b) != null) {
                obj3 = gVar.f4085g;
            } else {
                obj3 = null;
            }
            this.f4222b = obj3;
            this.f4224d = obj2;
            this.f4225e = j10;
            this.f4226f = j11;
            this.f4227i = j12;
            this.f4228p = z10;
            this.f4229q = z11;
            if (eVar != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            this.f4230r = z12;
            this.f4231s = eVar;
            this.u = j13;
            this.f4233v = j14;
            this.f4234w = i10;
            this.f4235x = i11;
            this.f4236y = j15;
            this.f4232t = false;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            if (d2.y.a(this.f4221a, cVar.f4221a) && d2.y.a(this.f4223c, cVar.f4223c) && d2.y.a(this.f4224d, cVar.f4224d) && d2.y.a(this.f4231s, cVar.f4231s) && this.f4225e == cVar.f4225e && this.f4226f == cVar.f4226f && this.f4227i == cVar.f4227i && this.f4228p == cVar.f4228p && this.f4229q == cVar.f4229q && this.f4232t == cVar.f4232t && this.u == cVar.u && this.f4233v == cVar.f4233v && this.f4234w == cVar.f4234w && this.f4235x == cVar.f4235x && this.f4236y == cVar.f4236y) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2 = (this.f4223c.hashCode() + ((this.f4221a.hashCode() + 217) * 31)) * 31;
            Object obj = this.f4224d;
            int i10 = 0;
            if (obj == null) {
                hashCode = 0;
            } else {
                hashCode = obj.hashCode();
            }
            int i11 = (hashCode2 + hashCode) * 31;
            k.e eVar = this.f4231s;
            if (eVar != null) {
                i10 = eVar.hashCode();
            }
            int i12 = (i11 + i10) * 31;
            long j10 = this.f4225e;
            int i13 = (i12 + ((int) (j10 ^ (j10 >>> 32)))) * 31;
            long j11 = this.f4226f;
            int i14 = (i13 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f4227i;
            int i15 = (((((((i14 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f4228p ? 1 : 0)) * 31) + (this.f4229q ? 1 : 0)) * 31) + (this.f4232t ? 1 : 0)) * 31;
            long j13 = this.u;
            int i16 = (i15 + ((int) (j13 ^ (j13 >>> 32)))) * 31;
            long j14 = this.f4233v;
            int i17 = (((((i16 + ((int) (j14 ^ (j14 >>> 32)))) * 31) + this.f4234w) * 31) + this.f4235x) * 31;
            long j15 = this.f4236y;
            return i17 + ((int) (j15 ^ (j15 >>> 32)));
        }
    }

    static {
        d2.y.G(0);
        d2.y.G(1);
        d2.y.G(2);
    }

    public int a(boolean z10) {
        if (p()) {
            return -1;
        }
        return 0;
    }

    public abstract int b(Object obj);

    public int c(boolean z10) {
        if (p()) {
            return -1;
        }
        return o() - 1;
    }

    public final int d(int i10, b bVar, c cVar, int i11, boolean z10) {
        int i12 = f(i10, bVar, false).f4215c;
        if (m(i12, cVar).f4235x == i10) {
            int e10 = e(i12, i11, z10);
            if (e10 == -1) {
                return -1;
            }
            return m(e10, cVar).f4234w;
        }
        return i10 + 1;
    }

    public int e(int i10, int i11, boolean z10) {
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == c(z10)) {
                        return a(z10);
                    }
                    return i10 + 1;
                }
                throw new IllegalStateException();
            }
            return i10;
        }
        if (i10 == c(z10)) {
            return -1;
        }
        return i10 + 1;
    }

    public final boolean equals(Object obj) {
        int c10;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (tVar.o() != o() || tVar.h() != h()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i10 = 0; i10 < o(); i10++) {
            if (!m(i10, cVar).equals(tVar.m(i10, cVar2))) {
                return false;
            }
        }
        for (int i11 = 0; i11 < h(); i11++) {
            if (!f(i11, bVar, true).equals(tVar.f(i11, bVar2, true))) {
                return false;
            }
        }
        int a10 = a(true);
        if (a10 != tVar.a(true) || (c10 = c(true)) != tVar.c(true)) {
            return false;
        }
        while (a10 != c10) {
            int e10 = e(a10, 0, true);
            if (e10 != tVar.e(a10, 0, true)) {
                return false;
            }
            a10 = e10;
        }
        return true;
    }

    public abstract b f(int i10, b bVar, boolean z10);

    public b g(Object obj, b bVar) {
        return f(b(obj), bVar, true);
    }

    public abstract int h();

    public final int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int o10 = o() + 217;
        for (int i10 = 0; i10 < o(); i10++) {
            o10 = (o10 * 31) + m(i10, cVar).hashCode();
        }
        int h = h() + (o10 * 31);
        for (int i11 = 0; i11 < h(); i11++) {
            h = (h * 31) + f(i11, bVar, true).hashCode();
        }
        int a10 = a(true);
        while (a10 != -1) {
            h = (h * 31) + a10;
            a10 = e(a10, 0, true);
        }
        return h;
    }

    public final Pair<Object, Long> i(c cVar, b bVar, int i10, long j10) {
        Pair<Object, Long> j11 = j(cVar, bVar, i10, j10, 0L);
        j11.getClass();
        return j11;
    }

    public final Pair<Object, Long> j(c cVar, b bVar, int i10, long j10, long j11) {
        ac.g.e(i10, o());
        n(i10, cVar, j11);
        if (j10 == -9223372036854775807L) {
            j10 = cVar.u;
            if (j10 == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = cVar.f4234w;
        f(i11, bVar, false);
        while (i11 < cVar.f4235x && bVar.f4217e != j10) {
            int i12 = i11 + 1;
            if (f(i12, bVar, false).f4217e > j10) {
                break;
            }
            i11 = i12;
        }
        f(i11, bVar, true);
        long j12 = j10 - bVar.f4217e;
        long j13 = bVar.f4216d;
        if (j13 != -9223372036854775807L) {
            j12 = Math.min(j12, j13 - 1);
        }
        long max = Math.max(0L, j12);
        Object obj = bVar.f4214b;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(max));
    }

    public int k(int i10, int i11, boolean z10) {
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 == 2) {
                    if (i10 == a(z10)) {
                        return c(z10);
                    }
                    return i10 - 1;
                }
                throw new IllegalStateException();
            }
            return i10;
        }
        if (i10 == a(z10)) {
            return -1;
        }
        return i10 - 1;
    }

    public abstract Object l(int i10);

    public final c m(int i10, c cVar) {
        return n(i10, cVar, 0L);
    }

    public abstract c n(int i10, c cVar, long j10);

    public abstract int o();

    public final boolean p() {
        if (o() == 0) {
            return true;
        }
        return false;
    }
}
