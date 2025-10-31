package d4;

import androidx.media3.common.i;
import b3.f0;
import b3.z;
import d4.d0;

/* compiled from: MpegAudioReader.java */
/* loaded from: classes.dex */
public final class q implements j {

    /* renamed from: a, reason: collision with root package name */
    public final d2.q f11682a;

    /* renamed from: b, reason: collision with root package name */
    public final z.a f11683b;

    /* renamed from: c, reason: collision with root package name */
    public final String f11684c;

    /* renamed from: d, reason: collision with root package name */
    public f0 f11685d;

    /* renamed from: e, reason: collision with root package name */
    public String f11686e;

    /* renamed from: f, reason: collision with root package name */
    public int f11687f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f11688g;
    public boolean h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11689i;

    /* renamed from: j, reason: collision with root package name */
    public long f11690j;

    /* renamed from: k, reason: collision with root package name */
    public int f11691k;

    /* renamed from: l, reason: collision with root package name */
    public long f11692l;

    public q(String str) {
        d2.q qVar = new d2.q(4);
        this.f11682a = qVar;
        qVar.f11343a[0] = -1;
        this.f11683b = new z.a();
        this.f11692l = -9223372036854775807L;
        this.f11684c = str;
    }

    @Override // d4.j
    public final void a(d2.q qVar) {
        boolean z10;
        boolean z11;
        ac.g.j(this.f11685d);
        while (true) {
            int i10 = qVar.f11345c;
            int i11 = qVar.f11344b;
            int i12 = i10 - i11;
            if (i12 > 0) {
                int i13 = this.f11687f;
                d2.q qVar2 = this.f11682a;
                if (i13 != 0) {
                    if (i13 != 1) {
                        if (i13 == 2) {
                            int min = Math.min(i12, this.f11691k - this.f11688g);
                            this.f11685d.a(min, qVar);
                            int i14 = this.f11688g + min;
                            this.f11688g = i14;
                            int i15 = this.f11691k;
                            if (i14 >= i15) {
                                long j10 = this.f11692l;
                                if (j10 != -9223372036854775807L) {
                                    this.f11685d.b(j10, 1, i15, 0, null);
                                    this.f11692l += this.f11690j;
                                }
                                this.f11688g = 0;
                                this.f11687f = 0;
                            }
                        } else {
                            throw new IllegalStateException();
                        }
                    } else {
                        int min2 = Math.min(i12, 4 - this.f11688g);
                        qVar.d(qVar2.f11343a, this.f11688g, min2);
                        int i16 = this.f11688g + min2;
                        this.f11688g = i16;
                        if (i16 >= 4) {
                            qVar2.G(0);
                            int f10 = qVar2.f();
                            z.a aVar = this.f11683b;
                            if (!aVar.a(f10)) {
                                this.f11688g = 0;
                                this.f11687f = 1;
                            } else {
                                this.f11691k = aVar.f6565c;
                                if (!this.h) {
                                    int i17 = aVar.f6566d;
                                    this.f11690j = (aVar.f6569g * 1000000) / i17;
                                    i.a aVar2 = new i.a();
                                    aVar2.f3979a = this.f11686e;
                                    aVar2.f3988k = aVar.f6564b;
                                    aVar2.f3989l = 4096;
                                    aVar2.f4000x = aVar.f6567e;
                                    aVar2.f4001y = i17;
                                    aVar2.f3981c = this.f11684c;
                                    this.f11685d.c(new androidx.media3.common.i(aVar2));
                                    this.h = true;
                                }
                                qVar2.G(0);
                                this.f11685d.a(4, qVar2);
                                this.f11687f = 2;
                            }
                        }
                    }
                } else {
                    byte[] bArr = qVar.f11343a;
                    while (true) {
                        if (i11 < i10) {
                            byte b9 = bArr[i11];
                            if ((b9 & 255) == 255) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (this.f11689i && (b9 & 224) == 224) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            this.f11689i = z10;
                            if (z11) {
                                qVar.G(i11 + 1);
                                this.f11689i = false;
                                qVar2.f11343a[1] = bArr[i11];
                                this.f11688g = 2;
                                this.f11687f = 1;
                                break;
                            }
                            i11++;
                        } else {
                            qVar.G(i10);
                            break;
                        }
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11687f = 0;
        this.f11688g = 0;
        this.f11689i = false;
        this.f11692l = -9223372036854775807L;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11686e = dVar.f11489e;
        dVar.b();
        this.f11685d = pVar.t(dVar.f11488d, 1);
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11692l = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
