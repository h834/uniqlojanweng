package d2;

/* compiled from: ParsableBitArray.java */
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public byte[] f11336a;

    /* renamed from: b, reason: collision with root package name */
    public int f11337b;

    /* renamed from: c, reason: collision with root package name */
    public int f11338c;

    /* renamed from: d, reason: collision with root package name */
    public int f11339d;

    public p() {
        this.f11336a = y.f11366f;
    }

    public final void a() {
        boolean z10;
        int i10;
        int i11 = this.f11337b;
        if (i11 >= 0 && (i11 < (i10 = this.f11339d) || (i11 == i10 && this.f11338c == 0))) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
    }

    public final int b() {
        return ((this.f11339d - this.f11337b) * 8) - this.f11338c;
    }

    public final void c() {
        if (this.f11338c == 0) {
            return;
        }
        this.f11338c = 0;
        this.f11337b++;
        a();
    }

    public final int d() {
        boolean z10;
        if (this.f11338c == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        return this.f11337b;
    }

    public final int e() {
        return (this.f11337b * 8) + this.f11338c;
    }

    public final boolean f() {
        boolean z10;
        if ((this.f11336a[this.f11337b] & (128 >> this.f11338c)) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        l();
        return z10;
    }

    public final int g(int i10) {
        int i11;
        if (i10 == 0) {
            return 0;
        }
        this.f11338c += i10;
        int i12 = 0;
        while (true) {
            i11 = this.f11338c;
            if (i11 <= 8) {
                break;
            }
            int i13 = i11 - 8;
            this.f11338c = i13;
            byte[] bArr = this.f11336a;
            int i14 = this.f11337b;
            this.f11337b = i14 + 1;
            i12 |= (bArr[i14] & 255) << i13;
        }
        byte[] bArr2 = this.f11336a;
        int i15 = this.f11337b;
        int i16 = ((-1) >>> (32 - i10)) & (i12 | ((bArr2[i15] & 255) >> (8 - i11)));
        if (i11 == 8) {
            this.f11338c = 0;
            this.f11337b = i15 + 1;
        }
        a();
        return i16;
    }

    public final void h(byte[] bArr, int i10) {
        int i11 = (i10 >> 3) + 0;
        for (int i12 = 0; i12 < i11; i12++) {
            byte[] bArr2 = this.f11336a;
            int i13 = this.f11337b;
            int i14 = i13 + 1;
            this.f11337b = i14;
            byte b9 = bArr2[i13];
            int i15 = this.f11338c;
            byte b10 = (byte) (b9 << i15);
            bArr[i12] = b10;
            bArr[i12] = (byte) (((255 & bArr2[i14]) >> (8 - i15)) | b10);
        }
        int i16 = i10 & 7;
        if (i16 == 0) {
            return;
        }
        byte b11 = (byte) (bArr[i11] & (255 >> i16));
        bArr[i11] = b11;
        int i17 = this.f11338c;
        if (i17 + i16 > 8) {
            byte[] bArr3 = this.f11336a;
            int i18 = this.f11337b;
            this.f11337b = i18 + 1;
            bArr[i11] = (byte) (b11 | ((bArr3[i18] & 255) << i17));
            this.f11338c = i17 - 8;
        }
        int i19 = this.f11338c + i16;
        this.f11338c = i19;
        byte[] bArr4 = this.f11336a;
        int i20 = this.f11337b;
        bArr[i11] = (byte) (((byte) (((255 & bArr4[i20]) >> (8 - i19)) << (8 - i16))) | bArr[i11]);
        if (i19 == 8) {
            this.f11338c = 0;
            this.f11337b = i20 + 1;
        }
        a();
    }

    public final void i(byte[] bArr, int i10) {
        boolean z10;
        if (this.f11338c == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        System.arraycopy(this.f11336a, this.f11337b, bArr, 0, i10);
        this.f11337b += i10;
        a();
    }

    public final void j(byte[] bArr, int i10) {
        this.f11336a = bArr;
        this.f11337b = 0;
        this.f11338c = 0;
        this.f11339d = i10;
    }

    public final void k(int i10) {
        int i11 = i10 / 8;
        this.f11337b = i11;
        this.f11338c = i10 - (i11 * 8);
        a();
    }

    public final void l() {
        int i10 = this.f11338c + 1;
        this.f11338c = i10;
        if (i10 == 8) {
            this.f11338c = 0;
            this.f11337b++;
        }
        a();
    }

    public final void m(int i10) {
        int i11 = i10 / 8;
        int i12 = this.f11337b + i11;
        this.f11337b = i12;
        int i13 = (i10 - (i11 * 8)) + this.f11338c;
        this.f11338c = i13;
        if (i13 > 7) {
            this.f11337b = i12 + 1;
            this.f11338c = i13 - 8;
        }
        a();
    }

    public final void n(int i10) {
        boolean z10;
        if (this.f11338c == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        this.f11337b += i10;
        a();
    }

    public p(byte[] bArr, int i10) {
        this.f11336a = bArr;
        this.f11339d = i10;
    }
}
