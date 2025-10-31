package d4;

import androidx.media3.common.i;
import b3.f0;
import com.facebook.stetho.websocket.CloseCodes;
import d4.d0;

/* compiled from: Ac3Reader.java */
/* loaded from: classes.dex */
public final class b implements j {

    /* renamed from: a, reason: collision with root package name */
    public final d2.p f11422a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11423b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11424c;

    /* renamed from: d, reason: collision with root package name */
    public String f11425d;

    /* renamed from: e, reason: collision with root package name */
    public f0 f11426e;

    /* renamed from: f, reason: collision with root package name */
    public int f11427f;

    /* renamed from: g, reason: collision with root package name */
    public int f11428g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public long f11429i;

    /* renamed from: j, reason: collision with root package name */
    public androidx.media3.common.i f11430j;

    /* renamed from: k, reason: collision with root package name */
    public int f11431k;

    /* renamed from: l, reason: collision with root package name */
    public long f11432l;

    public b(String str) {
        d2.p pVar = new d2.p(new byte[128], 128);
        this.f11422a = pVar;
        this.f11423b = new d2.q(pVar.f11336a);
        this.f11427f = 0;
        this.f11432l = -9223372036854775807L;
        this.f11424c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0286  */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        Object[] objArr;
        Object[] objArr2;
        String str;
        int i10;
        int a10;
        int i11;
        int i12;
        int i13;
        int i14;
        String str2;
        char c10;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        char c11;
        boolean z10;
        boolean z11;
        boolean z12;
        ac.g.j(this.f11426e);
        while (true) {
            int i26 = qVar.f11345c - qVar.f11344b;
            if (i26 > 0) {
                int i27 = this.f11427f;
                d2.q qVar2 = this.f11423b;
                if (i27 != 0) {
                    if (i27 != 1) {
                        if (i27 == 2) {
                            int min = Math.min(i26, this.f11431k - this.f11428g);
                            this.f11426e.a(min, qVar);
                            int i28 = this.f11428g + min;
                            this.f11428g = i28;
                            int i29 = this.f11431k;
                            if (i28 == i29) {
                                long j10 = this.f11432l;
                                if (j10 != -9223372036854775807L) {
                                    this.f11426e.b(j10, 1, i29, 0, null);
                                    this.f11432l += this.f11429i;
                                }
                                this.f11427f = 0;
                            }
                        }
                    } else {
                        byte[] bArr = qVar2.f11343a;
                        int min2 = Math.min(i26, 128 - this.f11428g);
                        qVar.d(bArr, this.f11428g, min2);
                        int i30 = this.f11428g + min2;
                        this.f11428g = i30;
                        if (i30 == 128) {
                            objArr = true;
                        } else {
                            objArr = false;
                        }
                        if (objArr != false) {
                            d2.p pVar = this.f11422a;
                            pVar.k(0);
                            int e10 = pVar.e();
                            pVar.m(40);
                            if (pVar.g(5) > 10) {
                                objArr2 = true;
                            } else {
                                objArr2 = false;
                            }
                            pVar.k(e10);
                            int[] iArr = b3.b.f6422d;
                            int[] iArr2 = b3.b.f6420b;
                            int i31 = -1;
                            if (objArr2 != false) {
                                pVar.m(16);
                                int g4 = pVar.g(2);
                                if (g4 != 0) {
                                    if (g4 != 1) {
                                        if (g4 != 2) {
                                            c10 = 65535;
                                        } else {
                                            c10 = 2;
                                        }
                                    } else {
                                        c10 = 1;
                                    }
                                } else {
                                    c10 = 0;
                                }
                                pVar.m(3);
                                a10 = (pVar.g(11) + 1) * 2;
                                int g10 = pVar.g(2);
                                if (g10 == 3) {
                                    i13 = b3.b.f6421c[pVar.g(2)];
                                    i15 = 3;
                                    i16 = 6;
                                } else {
                                    int g11 = pVar.g(2);
                                    int i32 = b3.b.f6419a[g11];
                                    i13 = iArr2[g10];
                                    i15 = g11;
                                    i16 = i32;
                                }
                                i14 = i16 * 256;
                                int i33 = (a10 * i13) / (i16 * 32);
                                int g12 = pVar.g(3);
                                boolean f10 = pVar.f();
                                i12 = iArr[g12] + (f10 ? 1 : 0);
                                pVar.m(10);
                                if (pVar.f()) {
                                    pVar.m(8);
                                }
                                if (g12 == 0) {
                                    pVar.m(5);
                                    if (pVar.f()) {
                                        pVar.m(8);
                                    }
                                }
                                if (c10 == 1 && pVar.f()) {
                                    pVar.m(16);
                                }
                                if (pVar.f()) {
                                    if (g12 > 2) {
                                        pVar.m(2);
                                    }
                                    if ((g12 & 1) != 0 && g12 > 2) {
                                        i21 = 6;
                                        pVar.m(6);
                                    } else {
                                        i21 = 6;
                                    }
                                    if ((g12 & 4) != 0) {
                                        pVar.m(i21);
                                    }
                                    if (f10 && pVar.f()) {
                                        pVar.m(5);
                                    }
                                    if (c10 == 0) {
                                        if (pVar.f()) {
                                            i22 = 6;
                                            pVar.m(6);
                                        } else {
                                            i22 = 6;
                                        }
                                        if (g12 == 0 && pVar.f()) {
                                            pVar.m(i22);
                                        }
                                        if (pVar.f()) {
                                            pVar.m(i22);
                                        }
                                        int g13 = pVar.g(2);
                                        if (g13 == 1) {
                                            pVar.m(5);
                                            i24 = 2;
                                        } else {
                                            if (g13 == 2) {
                                                pVar.m(12);
                                            } else if (g13 == 3) {
                                                int g14 = pVar.g(5);
                                                if (pVar.f()) {
                                                    pVar.m(5);
                                                    if (pVar.f()) {
                                                        i25 = 4;
                                                        pVar.m(4);
                                                    } else {
                                                        i25 = 4;
                                                    }
                                                    if (pVar.f()) {
                                                        pVar.m(i25);
                                                    }
                                                    if (pVar.f()) {
                                                        pVar.m(i25);
                                                    }
                                                    if (pVar.f()) {
                                                        pVar.m(i25);
                                                    }
                                                    if (pVar.f()) {
                                                        pVar.m(i25);
                                                    }
                                                    if (pVar.f()) {
                                                        pVar.m(i25);
                                                    }
                                                    if (pVar.f()) {
                                                        pVar.m(i25);
                                                    }
                                                    if (pVar.f()) {
                                                        if (pVar.f()) {
                                                            pVar.m(i25);
                                                        }
                                                        if (pVar.f()) {
                                                            pVar.m(i25);
                                                        }
                                                    }
                                                }
                                                if (pVar.f()) {
                                                    pVar.m(5);
                                                    if (pVar.f()) {
                                                        pVar.m(7);
                                                        if (pVar.f()) {
                                                            i23 = 8;
                                                            pVar.m(8);
                                                            i24 = 2;
                                                            pVar.m((g14 + 2) * i23);
                                                            pVar.c();
                                                        }
                                                    }
                                                }
                                                i23 = 8;
                                                i24 = 2;
                                                pVar.m((g14 + 2) * i23);
                                                pVar.c();
                                            }
                                            i24 = 2;
                                        }
                                        if (g12 < i24) {
                                            if (pVar.f()) {
                                                pVar.m(14);
                                            }
                                            if (g12 == 0 && pVar.f()) {
                                                pVar.m(14);
                                            }
                                        }
                                        if (pVar.f()) {
                                            i17 = i15;
                                            if (i17 == 0) {
                                                pVar.m(5);
                                            } else {
                                                int i34 = 5;
                                                int i35 = 0;
                                                while (i35 < i16) {
                                                    if (pVar.f()) {
                                                        pVar.m(i34);
                                                    }
                                                    i35++;
                                                    i34 = 5;
                                                }
                                            }
                                            if (!pVar.f()) {
                                                pVar.m(5);
                                                if (g12 == 2) {
                                                    pVar.m(4);
                                                }
                                                if (g12 >= 6) {
                                                    pVar.m(2);
                                                }
                                                if (pVar.f()) {
                                                    i20 = 8;
                                                    pVar.m(8);
                                                } else {
                                                    i20 = 8;
                                                }
                                                if (g12 == 0 && pVar.f()) {
                                                    pVar.m(i20);
                                                }
                                                i18 = 3;
                                                if (g10 < 3) {
                                                    pVar.l();
                                                }
                                            } else {
                                                i18 = 3;
                                            }
                                            if (c10 == 0 && i17 != i18) {
                                                pVar.l();
                                            }
                                            if (c10 != 2 && (i17 == i18 || pVar.f())) {
                                                i19 = 6;
                                                pVar.m(6);
                                            } else {
                                                i19 = 6;
                                            }
                                            if (!pVar.f() && pVar.g(i19) == 1 && pVar.g(8) == 1) {
                                                str2 = "audio/eac3-joc";
                                            } else {
                                                str2 = "audio/eac3";
                                            }
                                            i10 = i33;
                                        }
                                    }
                                }
                                i17 = i15;
                                if (!pVar.f()) {
                                }
                                if (c10 == 0) {
                                    pVar.l();
                                }
                                if (c10 != 2) {
                                }
                                i19 = 6;
                                if (!pVar.f()) {
                                }
                                str2 = "audio/eac3";
                                i10 = i33;
                            } else {
                                pVar.m(32);
                                int g15 = pVar.g(2);
                                if (g15 != 3) {
                                    str = "audio/ac3";
                                } else {
                                    str = null;
                                }
                                int g16 = pVar.g(6);
                                i10 = b3.b.f6423e[g16 / 2] * CloseCodes.NORMAL_CLOSURE;
                                a10 = b3.b.a(g15, g16);
                                pVar.m(8);
                                int g17 = pVar.g(3);
                                if ((g17 & 1) != 0 && g17 != 1) {
                                    i11 = 2;
                                    pVar.m(2);
                                } else {
                                    i11 = 2;
                                }
                                if ((g17 & 4) != 0) {
                                    pVar.m(i11);
                                }
                                if (g17 == i11) {
                                    pVar.m(i11);
                                }
                                if (g15 < 3) {
                                    i31 = iArr2[g15];
                                }
                                i12 = iArr[g17] + (pVar.f() ? 1 : 0);
                                i13 = i31;
                                String str3 = str;
                                i14 = 1536;
                                str2 = str3;
                            }
                            androidx.media3.common.i iVar = this.f11430j;
                            if (iVar == null || i12 != iVar.G || i13 != iVar.H || !d2.y.a(str2, iVar.f3973t)) {
                                i.a aVar = new i.a();
                                aVar.f3979a = this.f11425d;
                                aVar.f3988k = str2;
                                aVar.f4000x = i12;
                                aVar.f4001y = i13;
                                aVar.f3981c = this.f11424c;
                                aVar.f3985g = i10;
                                if ("audio/ac3".equals(str2)) {
                                    aVar.f3984f = i10;
                                }
                                androidx.media3.common.i iVar2 = new androidx.media3.common.i(aVar);
                                this.f11430j = iVar2;
                                this.f11426e.c(iVar2);
                            }
                            this.f11431k = a10;
                            this.f11429i = (i14 * 1000000) / this.f11430j.H;
                            qVar2.G(0);
                            this.f11426e.a(128, qVar2);
                            this.f11427f = 2;
                        }
                    }
                } else {
                    while (true) {
                        if (qVar.f11345c - qVar.f11344b > 0) {
                            if (!this.h) {
                                if (qVar.v() == 11) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                this.h = z11;
                            } else {
                                int v4 = qVar.v();
                                if (v4 == 119) {
                                    c11 = 0;
                                    this.h = false;
                                    z10 = true;
                                    break;
                                } else {
                                    if (v4 == 11) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    this.h = z12;
                                }
                            }
                        } else {
                            c11 = 0;
                            z10 = false;
                            break;
                        }
                    }
                    if (z10) {
                        this.f11427f = 1;
                        byte[] bArr2 = qVar2.f11343a;
                        bArr2[c11] = 11;
                        bArr2[1] = 119;
                        this.f11428g = 2;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11427f = 0;
        this.f11428g = 0;
        this.h = false;
        this.f11432l = -9223372036854775807L;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11425d = dVar.f11489e;
        dVar.b();
        this.f11426e = pVar.t(dVar.f11488d, 1);
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11432l = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
