package b3;

/* compiled from: VorbisBitArray.java */
/* loaded from: classes.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f6493a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6494b;

    /* renamed from: c, reason: collision with root package name */
    public int f6495c;

    /* renamed from: d, reason: collision with root package name */
    public int f6496d;

    public h0(byte[] bArr) {
        this.f6493a = bArr;
        this.f6494b = bArr.length;
    }

    public final boolean a() {
        boolean z10;
        if ((((this.f6493a[this.f6495c] & 255) >> this.f6496d) & 1) == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        c(1);
        return z10;
    }

    public final int b(int i10) {
        int i11 = this.f6495c;
        int min = Math.min(i10, 8 - this.f6496d);
        int i12 = i11 + 1;
        byte[] bArr = this.f6493a;
        int i13 = ((bArr[i11] & 255) >> this.f6496d) & (255 >> (8 - min));
        while (min < i10) {
            i13 |= (bArr[i12] & 255) << min;
            min += 8;
            i12++;
        }
        int i14 = i13 & ((-1) >>> (32 - i10));
        c(i10);
        return i14;
    }

    public final void c(int i10) {
        int i11;
        int i12 = i10 / 8;
        int i13 = this.f6495c + i12;
        this.f6495c = i13;
        int i14 = (i10 - (i12 * 8)) + this.f6496d;
        this.f6496d = i14;
        boolean z10 = true;
        if (i14 > 7) {
            this.f6495c = i13 + 1;
            this.f6496d = i14 - 8;
        }
        int i15 = this.f6495c;
        if (i15 < 0 || (i15 >= (i11 = this.f6494b) && (i15 != i11 || this.f6496d != 0))) {
            z10 = false;
        }
        ac.g.i(z10);
    }
}
