package zh;

/* compiled from: BitSource.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f38388a;

    /* renamed from: b, reason: collision with root package name */
    public int f38389b;

    /* renamed from: c, reason: collision with root package name */
    public int f38390c;

    public c(byte[] bArr) {
        this.f38388a = bArr;
    }

    public final int a() {
        return ((this.f38388a.length - this.f38389b) * 8) - this.f38390c;
    }

    public final int b(int i10) {
        if (i10 > 0 && i10 <= 32 && i10 <= a()) {
            int i11 = this.f38390c;
            int i12 = 0;
            byte[] bArr = this.f38388a;
            if (i11 > 0) {
                int i13 = 8 - i11;
                int min = Math.min(i10, i13);
                int i14 = i13 - min;
                int i15 = this.f38389b;
                int i16 = (((255 >> (8 - min)) << i14) & bArr[i15]) >> i14;
                i10 -= min;
                int i17 = this.f38390c + min;
                this.f38390c = i17;
                if (i17 == 8) {
                    this.f38390c = 0;
                    this.f38389b = i15 + 1;
                }
                i12 = i16;
            }
            if (i10 > 0) {
                while (i10 >= 8) {
                    int i18 = i12 << 8;
                    int i19 = this.f38389b;
                    int i20 = i18 | (bArr[i19] & 255);
                    this.f38389b = i19 + 1;
                    i10 -= 8;
                    i12 = i20;
                }
                if (i10 > 0) {
                    int i21 = 8 - i10;
                    int i22 = (i12 << i10) | ((bArr[this.f38389b] & ((255 >> i21) << i21)) >> i21);
                    this.f38390c += i10;
                    return i22;
                }
                return i12;
            }
            return i12;
        }
        throw new IllegalArgumentException(String.valueOf(i10));
    }
}
