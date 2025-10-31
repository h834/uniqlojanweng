package d4;

import d4.d0;

/* compiled from: PesReader.java */
/* loaded from: classes.dex */
public final class t implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final j f11701a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.p f11702b = new d2.p(new byte[10], 10);

    /* renamed from: c, reason: collision with root package name */
    public int f11703c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f11704d;

    /* renamed from: e, reason: collision with root package name */
    public d2.v f11705e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11706f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11707g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public int f11708i;

    /* renamed from: j, reason: collision with root package name */
    public int f11709j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11710k;

    /* renamed from: l, reason: collision with root package name */
    public long f11711l;

    public t(j jVar) {
        this.f11701a = jVar;
    }

    @Override // d4.d0
    public final void a(int i10, d2.q qVar) {
        int i11;
        int i12;
        boolean z10;
        int i13;
        ac.g.j(this.f11705e);
        int i14 = i10 & 1;
        j jVar = this.f11701a;
        int i15 = -1;
        int i16 = 3;
        int i17 = 2;
        if (i14 != 0) {
            int i18 = this.f11703c;
            if (i18 != 0 && i18 != 1) {
                if (i18 != 2) {
                    if (i18 == 3) {
                        if (this.f11709j != -1) {
                            d2.k.f("PesReader", "Unexpected start indicator: expected " + this.f11709j + " more bytes");
                        }
                        jVar.d();
                    } else {
                        throw new IllegalStateException();
                    }
                } else {
                    d2.k.f("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            this.f11703c = 1;
            this.f11704d = 0;
        }
        int i19 = i10;
        while (true) {
            int i20 = qVar.f11345c;
            int i21 = qVar.f11344b;
            int i22 = i20 - i21;
            if (i22 > 0) {
                int i23 = this.f11703c;
                if (i23 != 0) {
                    d2.p pVar = this.f11702b;
                    if (i23 != 1) {
                        if (i23 != i17) {
                            if (i23 == i16) {
                                int i24 = this.f11709j;
                                if (i24 == i15) {
                                    i11 = 0;
                                } else {
                                    i11 = i22 - i24;
                                }
                                if (i11 > 0) {
                                    i22 -= i11;
                                    qVar.F(i21 + i22);
                                }
                                jVar.a(qVar);
                                int i25 = this.f11709j;
                                if (i25 != i15) {
                                    int i26 = i25 - i22;
                                    this.f11709j = i26;
                                    if (i26 == 0) {
                                        jVar.d();
                                        this.f11703c = 1;
                                        this.f11704d = 0;
                                    }
                                }
                            } else {
                                throw new IllegalStateException();
                            }
                        } else {
                            if (d(Math.min(10, this.f11708i), qVar, pVar.f11336a) && d(this.f11708i, qVar, null)) {
                                pVar.k(0);
                                this.f11711l = -9223372036854775807L;
                                if (this.f11706f) {
                                    pVar.m(4);
                                    pVar.m(1);
                                    pVar.m(1);
                                    long g4 = (pVar.g(i16) << 30) | (pVar.g(15) << 15) | pVar.g(15);
                                    pVar.m(1);
                                    if (!this.h && this.f11707g) {
                                        pVar.m(4);
                                        pVar.m(1);
                                        pVar.m(1);
                                        pVar.m(1);
                                        this.f11705e.b((pVar.g(15) << 15) | (pVar.g(3) << 30) | pVar.g(15));
                                        this.h = true;
                                    }
                                    this.f11711l = this.f11705e.b(g4);
                                }
                                if (this.f11710k) {
                                    i12 = 4;
                                } else {
                                    i12 = 0;
                                }
                                i19 |= i12;
                                jVar.f(i19, this.f11711l);
                                i16 = 3;
                                this.f11703c = 3;
                                this.f11704d = 0;
                            }
                            i15 = -1;
                            i17 = 2;
                        }
                    } else if (!d(9, qVar, pVar.f11336a)) {
                        i15 = -1;
                        i17 = 2;
                    } else {
                        pVar.k(0);
                        int g10 = pVar.g(24);
                        if (g10 != 1) {
                            androidx.activity.b.n("Unexpected start code prefix: ", g10, "PesReader");
                            i15 = -1;
                            this.f11709j = -1;
                            i17 = 2;
                            z10 = false;
                        } else {
                            pVar.m(8);
                            int g11 = pVar.g(16);
                            pVar.m(5);
                            this.f11710k = pVar.f();
                            pVar.m(2);
                            this.f11706f = pVar.f();
                            this.f11707g = pVar.f();
                            pVar.m(6);
                            int g12 = pVar.g(8);
                            this.f11708i = g12;
                            if (g11 == 0) {
                                i15 = -1;
                                this.f11709j = -1;
                            } else {
                                int i27 = ((g11 + 6) - 9) - g12;
                                this.f11709j = i27;
                                if (i27 < 0) {
                                    d2.k.f("PesReader", "Found negative packet payload size: " + this.f11709j);
                                    i15 = -1;
                                    this.f11709j = -1;
                                } else {
                                    i15 = -1;
                                }
                            }
                            i17 = 2;
                            z10 = true;
                        }
                        if (z10) {
                            i13 = i17;
                        } else {
                            i13 = 0;
                        }
                        this.f11703c = i13;
                        this.f11704d = 0;
                    }
                } else {
                    qVar.H(i22);
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.d0
    public final void b(d2.v vVar, b3.p pVar, d0.d dVar) {
        this.f11705e = vVar;
        this.f11701a.e(pVar, dVar);
    }

    @Override // d4.d0
    public final void c() {
        this.f11703c = 0;
        this.f11704d = 0;
        this.h = false;
        this.f11701a.c();
    }

    public final boolean d(int i10, d2.q qVar, byte[] bArr) {
        int min = Math.min(qVar.f11345c - qVar.f11344b, i10 - this.f11704d);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            qVar.H(min);
        } else {
            qVar.d(bArr, this.f11704d, min);
        }
        int i11 = this.f11704d + min;
        this.f11704d = i11;
        if (i11 == i10) {
            return true;
        }
        return false;
    }
}
