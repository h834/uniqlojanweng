package d4;

import androidx.media3.common.i;
import b3.a;
import b3.f0;
import d4.d0;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: AdtsReader.java */
/* loaded from: classes.dex */
public final class f implements j {

    /* renamed from: v, reason: collision with root package name */
    public static final byte[] f11503v = {73, 68, 51};

    /* renamed from: a, reason: collision with root package name */
    public final boolean f11504a;

    /* renamed from: d, reason: collision with root package name */
    public final String f11507d;

    /* renamed from: e, reason: collision with root package name */
    public String f11508e;

    /* renamed from: f, reason: collision with root package name */
    public f0 f11509f;

    /* renamed from: g, reason: collision with root package name */
    public f0 f11510g;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11513k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11514l;

    /* renamed from: o, reason: collision with root package name */
    public int f11517o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11518p;

    /* renamed from: r, reason: collision with root package name */
    public int f11520r;

    /* renamed from: t, reason: collision with root package name */
    public f0 f11522t;
    public long u;

    /* renamed from: b, reason: collision with root package name */
    public final d2.p f11505b = new d2.p(new byte[7], 7);

    /* renamed from: c, reason: collision with root package name */
    public final d2.q f11506c = new d2.q(Arrays.copyOf(f11503v, 10));
    public int h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f11511i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f11512j = 256;

    /* renamed from: m, reason: collision with root package name */
    public int f11515m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f11516n = -1;

    /* renamed from: q, reason: collision with root package name */
    public long f11519q = -9223372036854775807L;

    /* renamed from: s, reason: collision with root package name */
    public long f11521s = -9223372036854775807L;

    public f(String str, boolean z10) {
        this.f11504a = z10;
        this.f11507d = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0265, code lost:
    
        if (r5[r7] != 51) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x026c, code lost:
    
        r24.f11517o = (r3 & 8) >> 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0274, code lost:
    
        if ((r3 & 1) != 0) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0276, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0279, code lost:
    
        r24.f11513k = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x027d, code lost:
    
        if (r24.f11514l != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x027f, code lost:
    
        r24.h = 1;
        r24.f11511i = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x028b, code lost:
    
        r25.G(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0285, code lost:
    
        r24.h = 3;
        r24.f11511i = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0278, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0248, code lost:
    
        if (((r5 & 8) >> 3) == r9) goto L122;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x02d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x026c A[EDGE_INSN: B:59:0x026c->B:60:0x026c BREAK  A[LOOP:1: B:8:0x017d->B:48:0x02de], SYNTHETIC] */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        int i10;
        int i11;
        int i12;
        char c10;
        char c11;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        this.f11509f.getClass();
        int i13 = d2.y.f11361a;
        while (true) {
            int i14 = qVar.f11345c;
            int i15 = qVar.f11344b;
            int i16 = i14 - i15;
            if (i16 > 0) {
                int i17 = this.h;
                int i18 = -1;
                int i19 = 13;
                int i20 = 4;
                d2.q qVar2 = this.f11506c;
                d2.p pVar = this.f11505b;
                if (i17 != 0) {
                    if (i17 != 1) {
                        if (i17 != 2) {
                            if (i17 != 3) {
                                if (i17 == 4) {
                                    int min = Math.min(i16, this.f11520r - this.f11511i);
                                    this.f11522t.a(min, qVar);
                                    int i21 = this.f11511i + min;
                                    this.f11511i = i21;
                                    int i22 = this.f11520r;
                                    if (i21 == i22) {
                                        long j10 = this.f11521s;
                                        if (j10 != -9223372036854775807L) {
                                            this.f11522t.b(j10, 1, i22, 0, null);
                                            this.f11521s += this.u;
                                        }
                                        this.h = 0;
                                        this.f11511i = 0;
                                        this.f11512j = 256;
                                    }
                                } else {
                                    throw new IllegalStateException();
                                }
                            } else {
                                if (this.f11513k) {
                                    i10 = 7;
                                } else {
                                    i10 = 5;
                                }
                                if (b(i10, qVar, pVar.f11336a)) {
                                    pVar.k(0);
                                    if (!this.f11518p) {
                                        int g4 = pVar.g(2) + 1;
                                        if (g4 != 2) {
                                            d2.k.f("AdtsReader", "Detected audio object type: " + g4 + ", but assuming AAC LC.");
                                            g4 = 2;
                                        }
                                        pVar.m(5);
                                        byte[] a10 = b3.a.a(g4, this.f11516n, pVar.g(3));
                                        a.C0070a c12 = b3.a.c(new d2.p(a10, 2), false);
                                        i.a aVar = new i.a();
                                        aVar.f3979a = this.f11508e;
                                        aVar.f3988k = "audio/mp4a-latm";
                                        aVar.h = c12.f6389c;
                                        aVar.f4000x = c12.f6388b;
                                        aVar.f4001y = c12.f6387a;
                                        aVar.f3990m = Collections.singletonList(a10);
                                        aVar.f3981c = this.f11507d;
                                        androidx.media3.common.i iVar = new androidx.media3.common.i(aVar);
                                        this.f11519q = 1024000000 / iVar.H;
                                        this.f11509f.c(iVar);
                                        this.f11518p = true;
                                    } else {
                                        pVar.m(10);
                                    }
                                    pVar.m(4);
                                    int g10 = (pVar.g(13) - 2) - 5;
                                    if (this.f11513k) {
                                        g10 -= 2;
                                    }
                                    f0 f0Var = this.f11509f;
                                    long j11 = this.f11519q;
                                    this.h = 4;
                                    this.f11511i = 0;
                                    this.f11522t = f0Var;
                                    this.u = j11;
                                    this.f11520r = g10;
                                }
                            }
                        } else if (b(10, qVar, qVar2.f11343a)) {
                            this.f11510g.a(10, qVar2);
                            qVar2.G(6);
                            f0 f0Var2 = this.f11510g;
                            int u = qVar2.u() + 10;
                            this.h = 4;
                            this.f11511i = 10;
                            this.f11522t = f0Var2;
                            this.u = 0L;
                            this.f11520r = u;
                        }
                    } else if (i16 != 0) {
                        pVar.f11336a[0] = qVar.f11343a[i15];
                        pVar.k(2);
                        int g11 = pVar.g(4);
                        int i23 = this.f11516n;
                        if (i23 != -1 && g11 != i23) {
                            this.f11514l = false;
                            this.h = 0;
                            this.f11511i = 0;
                            this.f11512j = 256;
                        } else {
                            if (!this.f11514l) {
                                this.f11514l = true;
                                this.f11515m = this.f11517o;
                                this.f11516n = g11;
                            }
                            this.h = 3;
                            this.f11511i = 0;
                        }
                    }
                } else {
                    byte[] bArr = qVar.f11343a;
                    while (true) {
                        if (i15 < i14) {
                            int i24 = i15 + 1;
                            int i25 = bArr[i15] & 255;
                            if (this.f11512j == 512) {
                                if ((((((byte) i25) & 255) | 65280) & 65526) == 65520) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (z10) {
                                    if (this.f11514l) {
                                        break;
                                    }
                                    int i26 = i24 - 2;
                                    qVar.G(i26 + 1);
                                    byte[] bArr2 = pVar.f11336a;
                                    if (qVar.f11345c - qVar.f11344b < 1) {
                                        z11 = false;
                                    } else {
                                        qVar.d(bArr2, 0, 1);
                                        z11 = true;
                                    }
                                    if (z11) {
                                        pVar.k(i20);
                                        int g12 = pVar.g(1);
                                        int i27 = this.f11515m;
                                        if (i27 == i18 || g12 == i27) {
                                            if (this.f11516n != i18) {
                                                byte[] bArr3 = pVar.f11336a;
                                                if (qVar.f11345c - qVar.f11344b < 1) {
                                                    z15 = false;
                                                } else {
                                                    qVar.d(bArr3, 0, 1);
                                                    z15 = true;
                                                }
                                                if (z15) {
                                                    pVar.k(2);
                                                    if (pVar.g(i20) == this.f11516n) {
                                                        qVar.G(i26 + 2);
                                                    }
                                                }
                                                i11 = -1;
                                                z12 = true;
                                                if (z12) {
                                                    break;
                                                }
                                                int i28 = this.f11512j;
                                                i12 = i25 | i28;
                                                if (i12 != 329) {
                                                    if (i12 != 511) {
                                                        if (i12 != 836) {
                                                            if (i12 != 1075) {
                                                                c11 = 256;
                                                                if (i28 != 256) {
                                                                    this.f11512j = 256;
                                                                    i15 = i24 - 1;
                                                                    c10 = 3;
                                                                    i19 = 13;
                                                                    i20 = 4;
                                                                    i18 = i11;
                                                                } else {
                                                                    c10 = 3;
                                                                }
                                                            } else {
                                                                this.h = 2;
                                                                this.f11511i = 3;
                                                                this.f11520r = 0;
                                                                qVar2.G(0);
                                                                qVar.G(i24);
                                                                break;
                                                            }
                                                        } else {
                                                            c10 = 3;
                                                            c11 = 256;
                                                            this.f11512j = 1024;
                                                        }
                                                    } else {
                                                        c10 = 3;
                                                        c11 = 256;
                                                        this.f11512j = 512;
                                                    }
                                                } else {
                                                    c10 = 3;
                                                    c11 = 256;
                                                    this.f11512j = 768;
                                                }
                                                i15 = i24;
                                                i19 = 13;
                                                i20 = 4;
                                                i18 = i11;
                                            }
                                            byte[] bArr4 = pVar.f11336a;
                                            if (qVar.f11345c - qVar.f11344b < i20) {
                                                z13 = false;
                                            } else {
                                                qVar.d(bArr4, 0, i20);
                                                z13 = true;
                                            }
                                            if (z13) {
                                                pVar.k(14);
                                                int g13 = pVar.g(i19);
                                                if (g13 >= 7) {
                                                    byte[] bArr5 = qVar.f11343a;
                                                    int i29 = qVar.f11345c;
                                                    int i30 = i26 + g13;
                                                    if (i30 < i29) {
                                                        byte b9 = bArr5[i30];
                                                        i11 = -1;
                                                        if (b9 == -1) {
                                                            int i31 = i30 + 1;
                                                            if (i31 != i29) {
                                                                byte b10 = bArr5[i31];
                                                                if ((((b10 & 255) | 65280) & 65526) == 65520) {
                                                                    z14 = true;
                                                                } else {
                                                                    z14 = false;
                                                                }
                                                                if (z14) {
                                                                }
                                                                z12 = false;
                                                            }
                                                            z12 = true;
                                                        } else {
                                                            if (b9 == 73) {
                                                                int i32 = i30 + 1;
                                                                if (i32 != i29) {
                                                                    if (bArr5[i32] == 68) {
                                                                        int i33 = i30 + 2;
                                                                        if (i33 != i29) {
                                                                        }
                                                                    }
                                                                }
                                                                z12 = true;
                                                            }
                                                            z12 = false;
                                                        }
                                                        if (z12) {
                                                        }
                                                        int i282 = this.f11512j;
                                                        i12 = i25 | i282;
                                                        if (i12 != 329) {
                                                        }
                                                        i15 = i24;
                                                        i19 = 13;
                                                        i20 = 4;
                                                        i18 = i11;
                                                    }
                                                }
                                            }
                                            i11 = -1;
                                            z12 = true;
                                            if (z12) {
                                            }
                                            int i2822 = this.f11512j;
                                            i12 = i25 | i2822;
                                            if (i12 != 329) {
                                            }
                                            i15 = i24;
                                            i19 = 13;
                                            i20 = 4;
                                            i18 = i11;
                                        }
                                    }
                                    i11 = -1;
                                    z12 = false;
                                    if (z12) {
                                    }
                                    int i28222 = this.f11512j;
                                    i12 = i25 | i28222;
                                    if (i12 != 329) {
                                    }
                                    i15 = i24;
                                    i19 = 13;
                                    i20 = 4;
                                    i18 = i11;
                                }
                            }
                            i11 = i18;
                            int i282222 = this.f11512j;
                            i12 = i25 | i282222;
                            if (i12 != 329) {
                            }
                            i15 = i24;
                            i19 = 13;
                            i20 = 4;
                            i18 = i11;
                        } else {
                            qVar.G(i15);
                            break;
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    public final boolean b(int i10, d2.q qVar, byte[] bArr) {
        int min = Math.min(qVar.f11345c - qVar.f11344b, i10 - this.f11511i);
        qVar.d(bArr, this.f11511i, min);
        int i11 = this.f11511i + min;
        this.f11511i = i11;
        if (i11 == i10) {
            return true;
        }
        return false;
    }

    @Override // d4.j
    public final void c() {
        this.f11521s = -9223372036854775807L;
        this.f11514l = false;
        this.h = 0;
        this.f11511i = 0;
        this.f11512j = 256;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11508e = dVar.f11489e;
        dVar.b();
        f0 t7 = pVar.t(dVar.f11488d, 1);
        this.f11509f = t7;
        this.f11522t = t7;
        if (this.f11504a) {
            dVar.a();
            dVar.b();
            f0 t10 = pVar.t(dVar.f11488d, 5);
            this.f11510g = t10;
            i.a aVar = new i.a();
            dVar.b();
            aVar.f3979a = dVar.f11489e;
            aVar.f3988k = "application/id3";
            t10.c(new androidx.media3.common.i(aVar));
            return;
        }
        this.f11510g = new b3.m();
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11521s = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
