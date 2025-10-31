package h2;

import android.util.Pair;
import androidx.media3.common.a;
import androidx.media3.common.t;
import androidx.media3.exoplayer.source.i;
import xd.t;

/* compiled from: MediaPeriodQueue.java */
/* loaded from: classes.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    public final t.b f15390a = new t.b();

    /* renamed from: b, reason: collision with root package name */
    public final t.c f15391b = new t.c();

    /* renamed from: c, reason: collision with root package name */
    public final i2.a f15392c;

    /* renamed from: d, reason: collision with root package name */
    public final d2.g f15393d;

    /* renamed from: e, reason: collision with root package name */
    public long f15394e;

    /* renamed from: f, reason: collision with root package name */
    public int f15395f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15396g;
    public n0 h;

    /* renamed from: i, reason: collision with root package name */
    public n0 f15397i;

    /* renamed from: j, reason: collision with root package name */
    public n0 f15398j;

    /* renamed from: k, reason: collision with root package name */
    public int f15399k;

    /* renamed from: l, reason: collision with root package name */
    public Object f15400l;

    /* renamed from: m, reason: collision with root package name */
    public long f15401m;

    public q0(i2.a aVar, d2.g gVar) {
        this.f15392c = aVar;
        this.f15393d = gVar;
    }

    public static i.b l(androidx.media3.common.t tVar, Object obj, long j10, long j11, t.c cVar, t.b bVar) {
        tVar.g(obj, bVar);
        tVar.m(bVar.f4215c, cVar);
        int b9 = tVar.b(obj);
        Object obj2 = obj;
        while (bVar.f4216d == 0) {
            androidx.media3.common.a aVar = bVar.f4219i;
            if (aVar.f3879b <= 0 || !bVar.g(aVar.f3882e) || bVar.c(0L) != -1) {
                break;
            }
            int i10 = b9 + 1;
            if (b9 >= cVar.f4235x) {
                break;
            }
            tVar.f(i10, bVar, true);
            obj2 = bVar.f4214b;
            obj2.getClass();
            b9 = i10;
        }
        tVar.g(obj2, bVar);
        int c10 = bVar.c(j10);
        if (c10 == -1) {
            return new i.b(obj2, bVar.b(j10), j11);
        }
        return new i.b(obj2, c10, bVar.f(c10), j11);
    }

    public final n0 a() {
        n0 n0Var = this.h;
        if (n0Var == null) {
            return null;
        }
        if (n0Var == this.f15397i) {
            this.f15397i = n0Var.f15369l;
        }
        n0Var.f();
        int i10 = this.f15399k - 1;
        this.f15399k = i10;
        if (i10 == 0) {
            this.f15398j = null;
            n0 n0Var2 = this.h;
            this.f15400l = n0Var2.f15360b;
            this.f15401m = n0Var2.f15364f.f15375a.f159d;
        }
        this.h = this.h.f15369l;
        j();
        return this.h;
    }

    public final void b() {
        if (this.f15399k == 0) {
            return;
        }
        n0 n0Var = this.h;
        ac.g.j(n0Var);
        this.f15400l = n0Var.f15360b;
        this.f15401m = n0Var.f15364f.f15375a.f159d;
        while (n0Var != null) {
            n0Var.f();
            n0Var = n0Var.f15369l;
        }
        this.h = null;
        this.f15398j = null;
        this.f15397i = null;
        this.f15399k = 0;
        j();
    }

    public final o0 c(androidx.media3.common.t tVar, n0 n0Var, long j10) {
        boolean z10;
        long j11;
        Object obj;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        o0 o0Var = n0Var.f15364f;
        long j18 = (n0Var.f15372o + o0Var.f15379e) - j10;
        boolean z11 = o0Var.f15381g;
        t.b bVar = this.f15390a;
        long j19 = o0Var.f15377c;
        i.b bVar2 = o0Var.f15375a;
        if (z11) {
            boolean z12 = true;
            int d5 = tVar.d(tVar.b(bVar2.f156a), this.f15390a, this.f15391b, this.f15395f, this.f15396g);
            if (d5 == -1) {
                return null;
            }
            int i10 = tVar.f(d5, bVar, true).f4215c;
            Object obj2 = bVar.f4214b;
            obj2.getClass();
            if (tVar.m(i10, this.f15391b).f4234w == d5) {
                Pair<Object, Long> j20 = tVar.j(this.f15391b, this.f15390a, i10, -9223372036854775807L, Math.max(0L, j18));
                if (j20 == null) {
                    return null;
                }
                obj2 = j20.first;
                long longValue = ((Long) j20.second).longValue();
                n0 n0Var2 = n0Var.f15369l;
                if (n0Var2 != null && n0Var2.f15360b.equals(obj2)) {
                    j13 = n0Var2.f15364f.f15375a.f159d;
                } else {
                    j13 = this.f15394e;
                    this.f15394e = 1 + j13;
                }
                j14 = longValue;
                j15 = -9223372036854775807L;
            } else {
                j13 = bVar2.f159d;
                j14 = 0;
                j15 = 0;
            }
            i.b l10 = l(tVar, obj2, j14, j13, this.f15391b, this.f15390a);
            if (j15 != -9223372036854775807L && j19 != -9223372036854775807L) {
                if (tVar.g(bVar2.f156a, bVar).f4219i.f3879b <= 0 || !bVar.g(bVar.f4219i.f3882e)) {
                    z12 = false;
                }
                if (l10.a() && z12) {
                    j17 = j19;
                    j16 = j14;
                    return d(tVar, l10, j17, j16);
                }
                if (z12) {
                    j16 = j19;
                    j17 = j15;
                    return d(tVar, l10, j17, j16);
                }
            }
            j16 = j14;
            j17 = j15;
            return d(tVar, l10, j17, j16);
        }
        tVar.g(bVar2.f156a, bVar);
        boolean a10 = bVar2.a();
        Object obj3 = bVar2.f156a;
        if (a10) {
            int i11 = bVar2.f157b;
            int i12 = bVar.f4219i.a(i11).f3893b;
            if (i12 == -1) {
                return null;
            }
            int a11 = bVar.f4219i.a(i11).a(bVar2.f158c);
            if (a11 < i12) {
                return e(tVar, bVar2.f156a, i11, a11, o0Var.f15377c, bVar2.f159d);
            }
            if (j19 == -9223372036854775807L) {
                obj = obj3;
                Pair<Object, Long> j21 = tVar.j(this.f15391b, bVar, bVar.f4215c, -9223372036854775807L, Math.max(0L, j18));
                if (j21 == null) {
                    return null;
                }
                j19 = ((Long) j21.second).longValue();
            } else {
                obj = obj3;
            }
            tVar.g(obj, bVar);
            int i13 = bVar2.f157b;
            long d10 = bVar.d(i13);
            if (d10 == Long.MIN_VALUE) {
                j12 = bVar.f4216d;
            } else {
                j12 = d10 + bVar.f4219i.a(i13).f3898i;
            }
            return f(tVar, bVar2.f156a, Math.max(j12, j19), o0Var.f15377c, bVar2.f159d);
        }
        int i14 = bVar2.f160e;
        int f10 = bVar.f(i14);
        if (bVar.g(i14) && bVar.e(i14, f10) == 3) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (f10 != bVar.f4219i.a(i14).f3893b && !z10) {
            return e(tVar, bVar2.f156a, bVar2.f160e, f10, o0Var.f15379e, bVar2.f159d);
        }
        tVar.g(obj3, bVar);
        long d11 = bVar.d(i14);
        if (d11 == Long.MIN_VALUE) {
            j11 = bVar.f4216d;
        } else {
            j11 = d11 + bVar.f4219i.a(i14).f3898i;
        }
        return f(tVar, bVar2.f156a, j11, o0Var.f15379e, bVar2.f159d);
    }

    public final o0 d(androidx.media3.common.t tVar, i.b bVar, long j10, long j11) {
        tVar.g(bVar.f156a, this.f15390a);
        if (bVar.a()) {
            return e(tVar, bVar.f156a, bVar.f157b, bVar.f158c, j10, bVar.f159d);
        }
        return f(tVar, bVar.f156a, j11, j10, bVar.f159d);
    }

    public final o0 e(androidx.media3.common.t tVar, Object obj, int i10, int i11, long j10, long j11) {
        long j12;
        long j13;
        i.b bVar = new i.b(obj, i10, i11, j11);
        t.b bVar2 = this.f15390a;
        long a10 = tVar.g(obj, bVar2).a(i10, i11);
        if (i11 == bVar2.f(i10)) {
            j12 = bVar2.f4219i.f3880c;
        } else {
            j12 = 0;
        }
        boolean g4 = bVar2.g(i10);
        if (a10 != -9223372036854775807L && j12 >= a10) {
            j13 = Math.max(0L, a10 - 1);
        } else {
            j13 = j12;
        }
        return new o0(bVar, j13, j10, -9223372036854775807L, a10, g4, false, false, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0021, code lost:
    
        if (r5.g(r10.f3882e) != false) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o0 f(androidx.media3.common.t tVar, Object obj, long j10, long j11, long j12) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        long j13;
        long j14;
        int i10;
        long j15 = j10;
        t.b bVar = this.f15390a;
        tVar.g(obj, bVar);
        int b9 = bVar.b(j15);
        if (b9 == -1) {
            androidx.media3.common.a aVar = bVar.f4219i;
            if (aVar.f3879b > 0) {
            }
            z11 = false;
        } else {
            if (bVar.g(b9) && bVar.d(b9) == bVar.f4216d) {
                a.C0036a a10 = bVar.f4219i.a(b9);
                int i11 = a10.f3893b;
                if (i11 != -1) {
                    for (int i12 = 0; i12 < i11; i12++) {
                        int i13 = a10.f3896e[i12];
                        if (i13 != 0 && i13 != 1) {
                        }
                    }
                    z10 = false;
                    if (!z10) {
                        b9 = -1;
                        z11 = true;
                    }
                }
                z10 = true;
                if (!z10) {
                }
            }
            z11 = false;
        }
        i.b bVar2 = new i.b(obj, b9, j12);
        if (!bVar2.a() && b9 == -1) {
            z12 = true;
        } else {
            z12 = false;
        }
        boolean i14 = i(tVar, bVar2);
        boolean h = h(tVar, bVar2, z12);
        if (b9 != -1 && bVar.g(b9)) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (b9 != -1) {
            j13 = bVar.d(b9);
        } else if (z11) {
            j13 = bVar.f4216d;
        } else {
            j13 = -9223372036854775807L;
        }
        if (j13 != -9223372036854775807L && j13 != Long.MIN_VALUE) {
            j14 = j13;
        } else {
            j14 = bVar.f4216d;
        }
        if (j14 != -9223372036854775807L && j15 >= j14) {
            if (!h && z11) {
                i10 = 0;
            } else {
                i10 = 1;
            }
            j15 = Math.max(0L, j14 - i10);
        }
        return new o0(bVar2, j15, j11, j13, j14, z13, z12, i14, h);
    }

    public final o0 g(androidx.media3.common.t tVar, o0 o0Var) {
        boolean z10;
        long j10;
        long j11;
        boolean z11;
        i.b bVar = o0Var.f15375a;
        if (!bVar.a() && bVar.f160e == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean i10 = i(tVar, bVar);
        boolean h = h(tVar, bVar, z10);
        Object obj = o0Var.f15375a.f156a;
        t.b bVar2 = this.f15390a;
        tVar.g(obj, bVar2);
        boolean a10 = bVar.a();
        int i11 = bVar.f160e;
        if (!a10 && i11 != -1) {
            j10 = bVar2.d(i11);
        } else {
            j10 = -9223372036854775807L;
        }
        boolean a11 = bVar.a();
        int i12 = bVar.f157b;
        if (a11) {
            j11 = bVar2.a(i12, bVar.f158c);
        } else if (j10 != -9223372036854775807L && j10 != Long.MIN_VALUE) {
            j11 = j10;
        } else {
            j11 = bVar2.f4216d;
        }
        if (bVar.a()) {
            z11 = bVar2.g(i12);
        } else if (i11 != -1 && bVar2.g(i11)) {
            z11 = true;
        } else {
            z11 = false;
        }
        return new o0(bVar, o0Var.f15376b, o0Var.f15377c, j10, j11, z11, z10, i10, h);
    }

    public final boolean h(androidx.media3.common.t tVar, i.b bVar, boolean z10) {
        boolean z11;
        int b9 = tVar.b(bVar.f156a);
        if (tVar.m(tVar.f(b9, this.f15390a, false).f4215c, this.f15391b).f4229q) {
            return false;
        }
        if (tVar.d(b9, this.f15390a, this.f15391b, this.f15395f, this.f15396g) == -1) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11 || !z10) {
            return false;
        }
        return true;
    }

    public final boolean i(androidx.media3.common.t tVar, i.b bVar) {
        boolean z10;
        if (!bVar.a() && bVar.f160e == -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        Object obj = bVar.f156a;
        if (tVar.m(tVar.g(obj, this.f15390a).f4215c, this.f15391b).f4235x == tVar.b(obj)) {
            return true;
        }
        return false;
    }

    public final void j() {
        i.b bVar;
        t.b bVar2 = xd.t.f35504b;
        t.a aVar = new t.a();
        for (n0 n0Var = this.h; n0Var != null; n0Var = n0Var.f15369l) {
            aVar.b(n0Var.f15364f.f15375a);
        }
        n0 n0Var2 = this.f15397i;
        if (n0Var2 == null) {
            bVar = null;
        } else {
            bVar = n0Var2.f15364f.f15375a;
        }
        this.f15393d.c(new p0(0, this, aVar, bVar));
    }

    public final boolean k(n0 n0Var) {
        boolean z10;
        boolean z11 = false;
        if (n0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        if (n0Var.equals(this.f15398j)) {
            return false;
        }
        this.f15398j = n0Var;
        while (true) {
            n0Var = n0Var.f15369l;
            if (n0Var == null) {
                break;
            }
            if (n0Var == this.f15397i) {
                this.f15397i = this.h;
                z11 = true;
            }
            n0Var.f();
            this.f15399k--;
        }
        n0 n0Var2 = this.f15398j;
        if (n0Var2.f15369l != null) {
            n0Var2.b();
            n0Var2.f15369l = null;
            n0Var2.c();
        }
        j();
        return z11;
    }

    public final i.b m(androidx.media3.common.t tVar, Object obj, long j10) {
        long j11;
        int b9;
        Object obj2 = obj;
        t.b bVar = this.f15390a;
        int i10 = tVar.g(obj2, bVar).f4215c;
        Object obj3 = this.f15400l;
        if (obj3 != null && (b9 = tVar.b(obj3)) != -1 && tVar.f(b9, bVar, false).f4215c == i10) {
            j11 = this.f15401m;
        } else {
            n0 n0Var = this.h;
            while (true) {
                if (n0Var != null) {
                    if (n0Var.f15360b.equals(obj2)) {
                        j11 = n0Var.f15364f.f15375a.f159d;
                        break;
                    }
                    n0Var = n0Var.f15369l;
                } else {
                    n0 n0Var2 = this.h;
                    while (true) {
                        if (n0Var2 != null) {
                            int b10 = tVar.b(n0Var2.f15360b);
                            if (b10 != -1 && tVar.f(b10, bVar, false).f4215c == i10) {
                                j11 = n0Var2.f15364f.f15375a.f159d;
                                break;
                            }
                            n0Var2 = n0Var2.f15369l;
                        } else {
                            j11 = this.f15394e;
                            this.f15394e = 1 + j11;
                            if (this.h == null) {
                                this.f15400l = obj2;
                                this.f15401m = j11;
                            }
                        }
                    }
                }
            }
        }
        long j12 = j11;
        tVar.g(obj2, bVar);
        int i11 = bVar.f4215c;
        t.c cVar = this.f15391b;
        tVar.m(i11, cVar);
        boolean z10 = false;
        for (int b11 = tVar.b(obj); b11 >= cVar.f4234w; b11--) {
            boolean z11 = true;
            tVar.f(b11, bVar, true);
            if (bVar.f4219i.f3879b <= 0) {
                z11 = false;
            }
            z10 |= z11;
            if (bVar.c(bVar.f4216d) != -1) {
                obj2 = bVar.f4214b;
                obj2.getClass();
            }
            if (z10 && (!z11 || bVar.f4216d != 0)) {
                break;
            }
        }
        return l(tVar, obj2, j10, j12, this.f15391b, this.f15390a);
    }

    public final boolean n(androidx.media3.common.t tVar) {
        n0 n0Var;
        n0 n0Var2 = this.h;
        if (n0Var2 == null) {
            return true;
        }
        int b9 = tVar.b(n0Var2.f15360b);
        while (true) {
            b9 = tVar.d(b9, this.f15390a, this.f15391b, this.f15395f, this.f15396g);
            while (true) {
                n0Var = n0Var2.f15369l;
                if (n0Var == null || n0Var2.f15364f.f15381g) {
                    break;
                }
                n0Var2 = n0Var;
            }
            if (b9 == -1 || n0Var == null || tVar.b(n0Var.f15360b) != b9) {
                break;
            }
            n0Var2 = n0Var;
        }
        boolean k10 = k(n0Var2);
        n0Var2.f15364f = g(tVar, n0Var2.f15364f);
        return !k10;
    }

    public final boolean o(androidx.media3.common.t tVar, long j10, long j11) {
        boolean k10;
        boolean z10;
        o0 o0Var;
        boolean z11;
        long j12;
        boolean z12;
        n0 n0Var = null;
        for (n0 n0Var2 = this.h; n0Var2 != null; n0Var2 = n0Var2.f15369l) {
            o0 o0Var2 = n0Var2.f15364f;
            if (n0Var == null) {
                o0Var = g(tVar, o0Var2);
            } else {
                o0 c10 = c(tVar, n0Var, j10);
                if (c10 == null) {
                    k10 = k(n0Var);
                } else {
                    if (o0Var2.f15376b == c10.f15376b && o0Var2.f15375a.equals(c10.f15375a)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        k10 = k(n0Var);
                    } else {
                        o0Var = c10;
                    }
                }
                return !k10;
            }
            n0Var2.f15364f = o0Var.a(o0Var2.f15377c);
            long j13 = o0Var2.f15379e;
            long j14 = o0Var.f15379e;
            if (j13 != -9223372036854775807L && j13 != j14) {
                z11 = false;
            } else {
                z11 = true;
            }
            if (!z11) {
                n0Var2.h();
                if (j14 == -9223372036854775807L) {
                    j12 = Long.MAX_VALUE;
                } else {
                    j12 = n0Var2.f15372o + j14;
                }
                if (n0Var2 == this.f15397i && !n0Var2.f15364f.f15380f && (j11 == Long.MIN_VALUE || j11 >= j12)) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (!k(n0Var2) && !z12) {
                    return true;
                }
                return false;
            }
            n0Var = n0Var2;
        }
        return true;
    }
}
