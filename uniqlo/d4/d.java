package d4;

import androidx.media3.common.i;
import b3.c;
import b3.f0;
import d4.d0;

/* compiled from: Ac4Reader.java */
/* loaded from: classes.dex */
public final class d implements j {

    /* renamed from: a, reason: collision with root package name */
    public final d2.p f11468a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11469b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11470c;

    /* renamed from: d, reason: collision with root package name */
    public String f11471d;

    /* renamed from: e, reason: collision with root package name */
    public f0 f11472e;

    /* renamed from: f, reason: collision with root package name */
    public int f11473f;

    /* renamed from: g, reason: collision with root package name */
    public int f11474g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11475i;

    /* renamed from: j, reason: collision with root package name */
    public long f11476j;

    /* renamed from: k, reason: collision with root package name */
    public androidx.media3.common.i f11477k;

    /* renamed from: l, reason: collision with root package name */
    public int f11478l;

    /* renamed from: m, reason: collision with root package name */
    public long f11479m;

    public d(String str) {
        d2.p pVar = new d2.p(new byte[16], 16);
        this.f11468a = pVar;
        this.f11469b = new d2.q(pVar.f11336a);
        this.f11473f = 0;
        this.f11474g = 0;
        this.h = false;
        this.f11475i = false;
        this.f11479m = -9223372036854775807L;
        this.f11470c = str;
    }

    @Override // d4.j
    public final void a(d2.q qVar) {
        int i10;
        boolean z10;
        boolean z11;
        int v4;
        boolean z12;
        boolean z13;
        ac.g.j(this.f11472e);
        while (true) {
            int i11 = qVar.f11345c - qVar.f11344b;
            if (i11 > 0) {
                int i12 = this.f11473f;
                d2.q qVar2 = this.f11469b;
                boolean z14 = true;
                if (i12 != 0) {
                    if (i12 != 1) {
                        if (i12 == 2) {
                            int min = Math.min(i11, this.f11478l - this.f11474g);
                            this.f11472e.a(min, qVar);
                            int i13 = this.f11474g + min;
                            this.f11474g = i13;
                            int i14 = this.f11478l;
                            if (i13 == i14) {
                                long j10 = this.f11479m;
                                if (j10 != -9223372036854775807L) {
                                    this.f11472e.b(j10, 1, i14, 0, null);
                                    this.f11479m += this.f11476j;
                                }
                                this.f11473f = 0;
                            }
                        }
                    } else {
                        byte[] bArr = qVar2.f11343a;
                        int min2 = Math.min(i11, 16 - this.f11474g);
                        qVar.d(bArr, this.f11474g, min2);
                        int i15 = this.f11474g + min2;
                        this.f11474g = i15;
                        if (i15 != 16) {
                            z14 = false;
                        }
                        if (z14) {
                            d2.p pVar = this.f11468a;
                            pVar.k(0);
                            c.a b9 = b3.c.b(pVar);
                            androidx.media3.common.i iVar = this.f11477k;
                            int i16 = b9.f6430a;
                            if (iVar == null || 2 != iVar.G || i16 != iVar.H || !"audio/ac4".equals(iVar.f3973t)) {
                                i.a aVar = new i.a();
                                aVar.f3979a = this.f11471d;
                                aVar.f3988k = "audio/ac4";
                                aVar.f4000x = 2;
                                aVar.f4001y = i16;
                                aVar.f3981c = this.f11470c;
                                androidx.media3.common.i iVar2 = new androidx.media3.common.i(aVar);
                                this.f11477k = iVar2;
                                this.f11472e.c(iVar2);
                            }
                            this.f11478l = b9.f6431b;
                            this.f11476j = (b9.f6432c * 1000000) / this.f11477k.H;
                            qVar2.G(0);
                            this.f11472e.a(16, qVar2);
                            this.f11473f = 2;
                        }
                    }
                } else {
                    while (true) {
                        i10 = 65;
                        if (qVar.f11345c - qVar.f11344b > 0) {
                            if (!this.h) {
                                if (qVar.v() == 172) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                this.h = z11;
                            } else {
                                v4 = qVar.v();
                                if (v4 == 172) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                this.h = z12;
                                if (v4 == 64 || v4 == 65) {
                                    break;
                                }
                            }
                        } else {
                            z10 = false;
                            break;
                        }
                    }
                    if (v4 == 65) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    this.f11475i = z13;
                    z10 = true;
                    if (z10) {
                        this.f11473f = 1;
                        byte[] bArr2 = qVar2.f11343a;
                        bArr2[0] = -84;
                        if (!this.f11475i) {
                            i10 = 64;
                        }
                        bArr2[1] = (byte) i10;
                        this.f11474g = 2;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11473f = 0;
        this.f11474g = 0;
        this.h = false;
        this.f11475i = false;
        this.f11479m = -9223372036854775807L;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11471d = dVar.f11489e;
        dVar.b();
        this.f11472e = pVar.t(dVar.f11488d, 1);
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11479m = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
