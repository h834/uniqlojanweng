package d4;

import d4.d0;

/* compiled from: SectionReader.java */
/* loaded from: classes.dex */
public final class y implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final x f11738a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11739b = new d2.q(32);

    /* renamed from: c, reason: collision with root package name */
    public int f11740c;

    /* renamed from: d, reason: collision with root package name */
    public int f11741d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11742e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11743f;

    public y(x xVar) {
        this.f11738a = xVar;
    }

    @Override // d4.d0
    public final void a(int i10, d2.q qVar) {
        boolean z10;
        int i11;
        boolean z11;
        if ((i10 & 1) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i11 = qVar.f11344b + qVar.v();
        } else {
            i11 = -1;
        }
        if (this.f11743f) {
            if (!z10) {
                return;
            }
            this.f11743f = false;
            qVar.G(i11);
            this.f11741d = 0;
        }
        while (true) {
            int i12 = qVar.f11345c;
            int i13 = qVar.f11344b;
            if (i12 - i13 > 0) {
                int i14 = this.f11741d;
                d2.q qVar2 = this.f11739b;
                if (i14 < 3) {
                    if (i14 == 0) {
                        int v4 = qVar.v();
                        qVar.G(qVar.f11344b - 1);
                        if (v4 == 255) {
                            this.f11743f = true;
                            return;
                        }
                    }
                    int min = Math.min(qVar.f11345c - qVar.f11344b, 3 - this.f11741d);
                    qVar.d(qVar2.f11343a, this.f11741d, min);
                    int i15 = this.f11741d + min;
                    this.f11741d = i15;
                    if (i15 == 3) {
                        qVar2.G(0);
                        qVar2.F(3);
                        qVar2.H(1);
                        int v10 = qVar2.v();
                        int v11 = qVar2.v();
                        if ((v10 & 128) != 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.f11742e = z11;
                        int i16 = (((v10 & 15) << 8) | v11) + 3;
                        this.f11740c = i16;
                        byte[] bArr = qVar2.f11343a;
                        if (bArr.length < i16) {
                            qVar2.a(Math.min(4098, Math.max(i16, bArr.length * 2)));
                        }
                    }
                } else {
                    int min2 = Math.min(i12 - i13, this.f11740c - i14);
                    qVar.d(qVar2.f11343a, this.f11741d, min2);
                    int i17 = this.f11741d + min2;
                    this.f11741d = i17;
                    int i18 = this.f11740c;
                    if (i17 != i18) {
                        continue;
                    } else {
                        if (this.f11742e) {
                            byte[] bArr2 = qVar2.f11343a;
                            int i19 = d2.y.f11361a;
                            int i20 = -1;
                            for (int i21 = 0; i21 < i18; i21++) {
                                i20 = d2.y.f11372m[((i20 >>> 24) ^ (bArr2[i21] & 255)) & 255] ^ (i20 << 8);
                            }
                            if (i20 != 0) {
                                this.f11743f = true;
                                return;
                            }
                            qVar2.F(this.f11740c - 4);
                        } else {
                            qVar2.F(i18);
                        }
                        qVar2.G(0);
                        this.f11738a.a(qVar2);
                        this.f11741d = 0;
                    }
                }
            } else {
                return;
            }
        }
    }

    @Override // d4.d0
    public final void b(d2.v vVar, b3.p pVar, d0.d dVar) {
        this.f11738a.b(vVar, pVar, dVar);
        this.f11743f = true;
    }

    @Override // d4.d0
    public final void c() {
        this.f11743f = true;
    }
}
