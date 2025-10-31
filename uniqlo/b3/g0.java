package b3;

import b3.f0;

/* compiled from: TrueHdSampleRechunker.java */
/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6479a = new byte[10];

    /* renamed from: b, reason: collision with root package name */
    public boolean f6480b;

    /* renamed from: c, reason: collision with root package name */
    public int f6481c;

    /* renamed from: d, reason: collision with root package name */
    public long f6482d;

    /* renamed from: e, reason: collision with root package name */
    public int f6483e;

    /* renamed from: f, reason: collision with root package name */
    public int f6484f;

    /* renamed from: g, reason: collision with root package name */
    public int f6485g;

    public final void a(f0 f0Var, f0.a aVar) {
        if (this.f6481c > 0) {
            f0Var.b(this.f6482d, this.f6483e, this.f6484f, this.f6485g, aVar);
            this.f6481c = 0;
        }
    }

    public final void b(f0 f0Var, long j10, int i10, int i11, int i12, f0.a aVar) {
        boolean z10;
        if (this.f6485g <= i11 + i12) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (!this.f6480b) {
                return;
            }
            int i13 = this.f6481c;
            int i14 = i13 + 1;
            this.f6481c = i14;
            if (i13 == 0) {
                this.f6482d = j10;
                this.f6483e = i10;
                this.f6484f = 0;
            }
            this.f6484f += i11;
            this.f6485g = i12;
            if (i14 >= 16) {
                a(f0Var, aVar);
                return;
            }
            return;
        }
        throw new IllegalStateException("TrueHD chunk samples must be contiguous in the sample queue.");
    }

    public final void c(o oVar) {
        char c10;
        if (this.f6480b) {
            return;
        }
        byte[] bArr = this.f6479a;
        int i10 = 0;
        oVar.l(bArr, 0, 10);
        oVar.i();
        if (bArr[4] == -8 && bArr[5] == 114 && bArr[6] == 111) {
            byte b9 = bArr[7];
            if ((b9 & 254) == 186) {
                if ((b9 & 255) == 187) {
                    i10 = 1;
                }
                if (i10 != 0) {
                    c10 = '\t';
                } else {
                    c10 = '\b';
                }
                i10 = 40 << ((bArr[c10] >> 4) & 7);
            }
        }
        if (i10 == 0) {
            return;
        }
        this.f6480b = true;
    }
}
