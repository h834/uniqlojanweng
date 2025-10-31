package zh;

import java.util.Arrays;

/* compiled from: BitArray.java */
/* loaded from: classes2.dex */
public final class a implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public int[] f38382a;

    /* renamed from: b, reason: collision with root package name */
    public int f38383b;

    public a() {
        this.f38383b = 0;
        this.f38382a = new int[1];
    }

    public final void b(boolean z10) {
        d(this.f38383b + 1);
        if (z10) {
            int[] iArr = this.f38382a;
            int i10 = this.f38383b;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.f38383b++;
    }

    public final void c(int i10, int i11) {
        if (i11 >= 0 && i11 <= 32) {
            d(this.f38383b + i11);
            while (i11 > 0) {
                boolean z10 = true;
                if (((i10 >> (i11 - 1)) & 1) != 1) {
                    z10 = false;
                }
                b(z10);
                i11--;
            }
            return;
        }
        throw new IllegalArgumentException("Num bits must be between 0 and 32");
    }

    public final Object clone() {
        return new a((int[]) this.f38382a.clone(), this.f38383b);
    }

    public final void d(int i10) {
        int[] iArr = this.f38382a;
        if (i10 > (iArr.length << 5)) {
            int[] iArr2 = new int[(i10 + 31) / 32];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f38382a = iArr2;
        }
    }

    public final boolean e(int i10) {
        if (((1 << (i10 & 31)) & this.f38382a[i10 / 32]) != 0) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f38383b != aVar.f38383b || !Arrays.equals(this.f38382a, aVar.f38382a)) {
            return false;
        }
        return true;
    }

    public final int f(int i10) {
        int i11 = this.f38383b;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & this.f38382a[i12];
        while (i13 == 0) {
            i12++;
            int[] iArr = this.f38382a;
            if (i12 == iArr.length) {
                return this.f38383b;
            }
            i13 = iArr[i12];
        }
        return Math.min(Integer.numberOfTrailingZeros(i13) + (i12 << 5), this.f38383b);
    }

    public final int g(int i10) {
        int i11 = this.f38383b;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (-(1 << (i10 & 31))) & (~this.f38382a[i12]);
        while (i13 == 0) {
            i12++;
            int[] iArr = this.f38382a;
            if (i12 == iArr.length) {
                return this.f38383b;
            }
            i13 = ~iArr[i12];
        }
        return Math.min(Integer.numberOfTrailingZeros(i13) + (i12 << 5), this.f38383b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f38382a) + (this.f38383b * 31);
    }

    public final boolean i(int i10, int i11) {
        int i12;
        if (i11 >= i10 && i10 >= 0 && i11 <= this.f38383b) {
            if (i11 == i10) {
                return true;
            }
            int i13 = i11 - 1;
            int i14 = i10 / 32;
            int i15 = i13 / 32;
            for (int i16 = i14; i16 <= i15; i16++) {
                int i17 = 31;
                if (i16 > i14) {
                    i12 = 0;
                } else {
                    i12 = i10 & 31;
                }
                if (i16 >= i15) {
                    i17 = 31 & i13;
                }
                if ((((2 << i17) - (1 << i12)) & this.f38382a[i16]) != 0) {
                    return false;
                }
            }
            return true;
        }
        throw new IllegalArgumentException();
    }

    public final void j() {
        int[] iArr = new int[this.f38382a.length];
        int i10 = (this.f38383b - 1) / 32;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = this.f38382a[i12];
            long j11 = ((j10 & 1431655765) << 1) | ((j10 >> 1) & 1431655765);
            long j12 = ((j11 & 858993459) << 2) | ((j11 >> 2) & 858993459);
            long j13 = ((j12 & 252645135) << 4) | ((j12 >> 4) & 252645135);
            long j14 = ((j13 & 16711935) << 8) | ((j13 >> 8) & 16711935);
            iArr[i10 - i12] = (int) (((j14 & 65535) << 16) | ((j14 >> 16) & 65535));
        }
        int i13 = this.f38383b;
        int i14 = i11 << 5;
        if (i13 != i14) {
            int i15 = i14 - i13;
            int i16 = iArr[0] >>> i15;
            for (int i17 = 1; i17 < i11; i17++) {
                int i18 = iArr[i17];
                iArr[i17 - 1] = i16 | (i18 << (32 - i15));
                i16 = i18 >>> i15;
            }
            iArr[i11 - 1] = i16;
        }
        this.f38382a = iArr;
    }

    public final void k(int i10) {
        int[] iArr = this.f38382a;
        int i11 = i10 / 32;
        iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
    }

    public final String toString() {
        char c10;
        int i10 = this.f38383b;
        StringBuilder sb2 = new StringBuilder((i10 / 8) + i10 + 1);
        for (int i11 = 0; i11 < this.f38383b; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            if (e(i11)) {
                c10 = 'X';
            } else {
                c10 = '.';
            }
            sb2.append(c10);
        }
        return sb2.toString();
    }

    public a(int i10) {
        this.f38383b = i10;
        this.f38382a = new int[(i10 + 31) / 32];
    }

    public a(int[] iArr, int i10) {
        this.f38382a = iArr;
        this.f38383b = i10;
    }
}
