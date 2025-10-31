package f3;

import ac.g;
import b3.c0;
import b3.d0;
import b3.i;
import b3.n;
import b3.o;
import b3.p;
import b3.y;
import d2.q;

/* compiled from: FlvExtractor.java */
/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: f, reason: collision with root package name */
    public p f13479f;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public long f13481i;

    /* renamed from: j, reason: collision with root package name */
    public int f13482j;

    /* renamed from: k, reason: collision with root package name */
    public int f13483k;

    /* renamed from: l, reason: collision with root package name */
    public int f13484l;

    /* renamed from: m, reason: collision with root package name */
    public long f13485m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f13486n;

    /* renamed from: o, reason: collision with root package name */
    public androidx.media3.extractor.flv.a f13487o;

    /* renamed from: p, reason: collision with root package name */
    public androidx.media3.extractor.flv.b f13488p;

    /* renamed from: a, reason: collision with root package name */
    public final q f13474a = new q(4);

    /* renamed from: b, reason: collision with root package name */
    public final q f13475b = new q(9);

    /* renamed from: c, reason: collision with root package name */
    public final q f13476c = new q(11);

    /* renamed from: d, reason: collision with root package name */
    public final q f13477d = new q();

    /* renamed from: e, reason: collision with root package name */
    public final c f13478e = new c();

    /* renamed from: g, reason: collision with root package name */
    public int f13480g = 1;

    public final q b(o oVar) {
        int i10 = this.f13484l;
        q qVar = this.f13477d;
        byte[] bArr = qVar.f11343a;
        if (i10 > bArr.length) {
            qVar.E(new byte[Math.max(bArr.length * 2, i10)], 0);
        } else {
            qVar.G(0);
        }
        qVar.F(this.f13484l);
        oVar.readFully(qVar.f11343a, 0, this.f13484l);
        return qVar;
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f13479f = pVar;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        if (j10 == 0) {
            this.f13480g = 1;
            this.h = false;
        } else {
            this.f13480g = 3;
        }
        this.f13482j = 0;
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        q qVar = this.f13474a;
        i iVar = (i) oVar;
        iVar.d(qVar.f11343a, 0, 3, false);
        qVar.G(0);
        if (qVar.x() != 4607062) {
            return false;
        }
        iVar.d(qVar.f11343a, 0, 2, false);
        qVar.G(0);
        if ((qVar.A() & 250) != 0) {
            return false;
        }
        iVar.d(qVar.f11343a, 0, 4, false);
        qVar.G(0);
        int f10 = qVar.f();
        iVar.f6502f = 0;
        iVar.k(f10, false);
        iVar.d(qVar.f11343a, 0, 4, false);
        qVar.G(0);
        if (qVar.f() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x005e, code lost:
    
        if (r2.b(r14, r7) != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0060, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0088, code lost:
    
        if (r2.b(r14, r7) != false) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0009 A[SYNTHETIC] */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        long j10;
        boolean z10;
        boolean z11;
        long j11;
        boolean z12;
        g.j(this.f13479f);
        while (true) {
            int i10 = this.f13480g;
            boolean z13 = false;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            boolean z14 = this.h;
                            c cVar = this.f13478e;
                            if (z14) {
                                j10 = this.f13481i + this.f13485m;
                            } else if (cVar.f13489b == -9223372036854775807L) {
                                j10 = 0;
                            } else {
                                j10 = this.f13485m;
                            }
                            int i11 = this.f13483k;
                            if (i11 == 8 && this.f13487o != null) {
                                if (!this.f13486n) {
                                    this.f13479f.l(new d0.b(-9223372036854775807L));
                                    this.f13486n = true;
                                }
                                androidx.media3.extractor.flv.a aVar = this.f13487o;
                                q b9 = b(oVar);
                                aVar.a(b9);
                            } else {
                                if (i11 == 9 && this.f13488p != null) {
                                    if (!this.f13486n) {
                                        this.f13479f.l(new d0.b(-9223372036854775807L));
                                        this.f13486n = true;
                                    }
                                    androidx.media3.extractor.flv.b bVar = this.f13488p;
                                    q b10 = b(oVar);
                                    if (bVar.a(b10)) {
                                    }
                                } else if (i11 == 18 && !this.f13486n) {
                                    q b11 = b(oVar);
                                    cVar.getClass();
                                    cVar.a(j10, b11);
                                    long j12 = cVar.f13489b;
                                    if (j12 != -9223372036854775807L) {
                                        this.f13479f.l(new y(cVar.f13491d, cVar.f13490c, j12));
                                        this.f13486n = true;
                                    }
                                } else {
                                    oVar.j(this.f13484l);
                                    z10 = false;
                                    z11 = false;
                                    if (!this.h && z10) {
                                        this.h = true;
                                        if (cVar.f13489b != -9223372036854775807L) {
                                            j11 = -this.f13485m;
                                        } else {
                                            j11 = 0;
                                        }
                                        this.f13481i = j11;
                                    }
                                    this.f13482j = 4;
                                    this.f13480g = 2;
                                    if (!z11) {
                                        return 0;
                                    }
                                }
                                z10 = false;
                            }
                            z11 = true;
                            if (!this.h) {
                                this.h = true;
                                if (cVar.f13489b != -9223372036854775807L) {
                                }
                                this.f13481i = j11;
                            }
                            this.f13482j = 4;
                            this.f13480g = 2;
                            if (!z11) {
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        q qVar = this.f13476c;
                        if (oVar.c(qVar.f11343a, 0, 11, true)) {
                            qVar.G(0);
                            this.f13483k = qVar.v();
                            this.f13484l = qVar.x();
                            this.f13485m = qVar.x();
                            this.f13485m = ((qVar.v() << 24) | this.f13485m) * 1000;
                            qVar.H(3);
                            this.f13480g = 4;
                            z13 = true;
                        }
                        if (!z13) {
                            return -1;
                        }
                    }
                } else {
                    oVar.j(this.f13482j);
                    this.f13482j = 0;
                    this.f13480g = 3;
                }
            } else {
                q qVar2 = this.f13475b;
                if (oVar.c(qVar2.f11343a, 0, 9, true)) {
                    qVar2.G(0);
                    qVar2.H(4);
                    int v4 = qVar2.v();
                    if ((v4 & 4) != 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if ((v4 & 1) != 0) {
                        z13 = true;
                    }
                    if (z12 && this.f13487o == null) {
                        this.f13487o = new androidx.media3.extractor.flv.a(this.f13479f.t(8, 1));
                    }
                    if (z13 && this.f13488p == null) {
                        this.f13488p = new androidx.media3.extractor.flv.b(this.f13479f.t(9, 2));
                    }
                    this.f13479f.o();
                    this.f13482j = (qVar2.f() - 9) + 4;
                    this.f13480g = 2;
                    z13 = true;
                }
                if (!z13) {
                    return -1;
                }
            }
        }
    }

    @Override // b3.n
    public final void a() {
    }
}
