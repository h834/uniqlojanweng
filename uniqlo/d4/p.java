package d4;

import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import b3.a;
import b3.f0;
import d4.d0;
import java.util.Collections;

/* compiled from: LatmReader.java */
/* loaded from: classes.dex */
public final class p implements j {

    /* renamed from: a, reason: collision with root package name */
    public final String f11663a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11664b;

    /* renamed from: c, reason: collision with root package name */
    public final d2.p f11665c;

    /* renamed from: d, reason: collision with root package name */
    public f0 f11666d;

    /* renamed from: e, reason: collision with root package name */
    public String f11667e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.media3.common.i f11668f;

    /* renamed from: g, reason: collision with root package name */
    public int f11669g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f11670i;

    /* renamed from: j, reason: collision with root package name */
    public int f11671j;

    /* renamed from: k, reason: collision with root package name */
    public long f11672k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11673l;

    /* renamed from: m, reason: collision with root package name */
    public int f11674m;

    /* renamed from: n, reason: collision with root package name */
    public int f11675n;

    /* renamed from: o, reason: collision with root package name */
    public int f11676o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11677p;

    /* renamed from: q, reason: collision with root package name */
    public long f11678q;

    /* renamed from: r, reason: collision with root package name */
    public int f11679r;

    /* renamed from: s, reason: collision with root package name */
    public long f11680s;

    /* renamed from: t, reason: collision with root package name */
    public int f11681t;
    public String u;

    public p(String str) {
        this.f11663a = str;
        d2.q qVar = new d2.q(1024);
        this.f11664b = qVar;
        byte[] bArr = qVar.f11343a;
        this.f11665c = new d2.p(bArr, bArr.length);
        this.f11672k = -9223372036854775807L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:126:0x017e, code lost:
    
        throw androidx.media3.common.ParserException.a(null, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x018b, code lost:
    
        if (r23.f11673l == false) goto L68;
     */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        int g4;
        int i10;
        boolean f10;
        ac.g.j(this.f11666d);
        while (true) {
            int i11 = qVar.f11345c - qVar.f11344b;
            if (i11 > 0) {
                int i12 = this.f11669g;
                if (i12 != 0) {
                    if (i12 != 1) {
                        d2.q qVar2 = this.f11664b;
                        d2.p pVar = this.f11665c;
                        if (i12 != 2) {
                            if (i12 == 3) {
                                int min = Math.min(i11, this.f11670i - this.h);
                                qVar.d(pVar.f11336a, this.h, min);
                                int i13 = this.h + min;
                                this.h = i13;
                                if (i13 == this.f11670i) {
                                    pVar.k(0);
                                    if (!pVar.f()) {
                                        this.f11673l = true;
                                        int g10 = pVar.g(1);
                                        if (g10 == 1) {
                                            i10 = pVar.g(1);
                                        } else {
                                            i10 = 0;
                                        }
                                        this.f11674m = i10;
                                        if (i10 == 0) {
                                            if (g10 == 1) {
                                                pVar.g((pVar.g(2) + 1) * 8);
                                            }
                                            if (pVar.f()) {
                                                this.f11675n = pVar.g(6);
                                                int g11 = pVar.g(4);
                                                int g12 = pVar.g(3);
                                                if (g11 != 0 || g12 != 0) {
                                                    break;
                                                }
                                                if (g10 == 0) {
                                                    int e10 = pVar.e();
                                                    int b9 = pVar.b();
                                                    a.C0070a c10 = b3.a.c(pVar, true);
                                                    this.u = c10.f6389c;
                                                    this.f11679r = c10.f6387a;
                                                    this.f11681t = c10.f6388b;
                                                    int b10 = b9 - pVar.b();
                                                    pVar.k(e10);
                                                    byte[] bArr = new byte[(b10 + 7) / 8];
                                                    pVar.h(bArr, b10);
                                                    i.a aVar = new i.a();
                                                    aVar.f3979a = this.f11667e;
                                                    aVar.f3988k = "audio/mp4a-latm";
                                                    aVar.h = this.u;
                                                    aVar.f4000x = this.f11681t;
                                                    aVar.f4001y = this.f11679r;
                                                    aVar.f3990m = Collections.singletonList(bArr);
                                                    aVar.f3981c = this.f11663a;
                                                    androidx.media3.common.i iVar = new androidx.media3.common.i(aVar);
                                                    if (!iVar.equals(this.f11668f)) {
                                                        this.f11668f = iVar;
                                                        this.f11680s = 1024000000 / iVar.H;
                                                        this.f11666d.c(iVar);
                                                    }
                                                } else {
                                                    int b11 = pVar.b();
                                                    a.C0070a c11 = b3.a.c(pVar, true);
                                                    this.u = c11.f6389c;
                                                    this.f11679r = c11.f6387a;
                                                    this.f11681t = c11.f6388b;
                                                    pVar.m(pVar.g((pVar.g(2) + 1) * 8) - (b11 - pVar.b()));
                                                }
                                                int g13 = pVar.g(3);
                                                this.f11676o = g13;
                                                if (g13 != 0) {
                                                    if (g13 != 1) {
                                                        if (g13 != 3 && g13 != 4 && g13 != 5) {
                                                            if (g13 != 6 && g13 != 7) {
                                                                throw new IllegalStateException();
                                                            }
                                                            pVar.m(1);
                                                        } else {
                                                            pVar.m(6);
                                                        }
                                                    } else {
                                                        pVar.m(9);
                                                    }
                                                } else {
                                                    pVar.m(8);
                                                }
                                                boolean f11 = pVar.f();
                                                this.f11677p = f11;
                                                this.f11678q = 0L;
                                                if (f11) {
                                                    if (g10 == 1) {
                                                        this.f11678q = pVar.g((pVar.g(2) + 1) * 8);
                                                    }
                                                    do {
                                                        f10 = pVar.f();
                                                        this.f11678q = (this.f11678q << 8) + pVar.g(8);
                                                    } while (f10);
                                                }
                                                if (pVar.f()) {
                                                    pVar.m(8);
                                                }
                                            } else {
                                                throw ParserException.a(null, null);
                                            }
                                        } else {
                                            throw ParserException.a(null, null);
                                        }
                                    }
                                    if (this.f11674m == 0) {
                                        if (this.f11675n == 0) {
                                            if (this.f11676o == 0) {
                                                int i14 = 0;
                                                do {
                                                    g4 = pVar.g(8);
                                                    i14 += g4;
                                                } while (g4 == 255);
                                                int e11 = pVar.e();
                                                if ((e11 & 7) == 0) {
                                                    qVar2.G(e11 >> 3);
                                                } else {
                                                    pVar.h(qVar2.f11343a, i14 * 8);
                                                    qVar2.G(0);
                                                }
                                                this.f11666d.a(i14, qVar2);
                                                long j10 = this.f11672k;
                                                if (j10 != -9223372036854775807L) {
                                                    this.f11666d.b(j10, 1, i14, 0, null);
                                                    this.f11672k += this.f11680s;
                                                }
                                                if (this.f11677p) {
                                                    pVar.m((int) this.f11678q);
                                                }
                                                this.f11669g = 0;
                                            } else {
                                                throw ParserException.a(null, null);
                                            }
                                        } else {
                                            throw ParserException.a(null, null);
                                        }
                                    } else {
                                        throw ParserException.a(null, null);
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            int v4 = ((this.f11671j & (-225)) << 8) | qVar.v();
                            this.f11670i = v4;
                            if (v4 > qVar2.f11343a.length) {
                                qVar2.D(v4);
                                byte[] bArr2 = qVar2.f11343a;
                                pVar.getClass();
                                pVar.j(bArr2, bArr2.length);
                            }
                            this.h = 0;
                            this.f11669g = 3;
                        }
                    } else {
                        int v10 = qVar.v();
                        if ((v10 & 224) == 224) {
                            this.f11671j = v10;
                            this.f11669g = 2;
                        } else if (v10 != 86) {
                            this.f11669g = 0;
                        }
                    }
                } else if (qVar.v() == 86) {
                    this.f11669g = 1;
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11669g = 0;
        this.f11672k = -9223372036854775807L;
        this.f11673l = false;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11666d = pVar.t(dVar.f11488d, 1);
        dVar.b();
        this.f11667e = dVar.f11489e;
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11672k = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
