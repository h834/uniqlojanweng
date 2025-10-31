package zh;

import java.util.Arrays;

/* compiled from: BitMatrix.java */
/* loaded from: classes2.dex */
public final class b implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public final int f38384a;

    /* renamed from: b, reason: collision with root package name */
    public final int f38385b;

    /* renamed from: c, reason: collision with root package name */
    public final int f38386c;

    /* renamed from: d, reason: collision with root package name */
    public final int[] f38387d;

    public b() {
        throw null;
    }

    public b(int i10, int i11) {
        if (i10 > 0 && i11 > 0) {
            this.f38384a = i10;
            this.f38385b = i11;
            int i12 = (i10 + 31) / 32;
            this.f38386c = i12;
            this.f38387d = new int[i12 * i11];
            return;
        }
        throw new IllegalArgumentException("Both dimensions must be greater than 0");
    }

    public final void b(int i10, int i11) {
        int i12 = (i10 / 32) + (i11 * this.f38386c);
        int[] iArr = this.f38387d;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public final boolean c(int i10, int i11) {
        if (((this.f38387d[(i10 / 32) + (i11 * this.f38386c)] >>> (i10 & 31)) & 1) != 0) {
            return true;
        }
        return false;
    }

    public final Object clone() {
        int[] iArr = (int[]) this.f38387d.clone();
        return new b(this.f38384a, this.f38385b, this.f38386c, iArr);
    }

    public final int[] d() {
        int[] iArr = this.f38387d;
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.f38386c;
        int i11 = length / i10;
        int i12 = (length % i10) << 5;
        int i13 = iArr[length];
        int i14 = 31;
        while ((i13 >>> i14) == 0) {
            i14--;
        }
        return new int[]{i12 + i14, i11};
    }

    public final a e(int i10, a aVar) {
        int i11 = aVar.f38383b;
        int i12 = this.f38384a;
        if (i11 < i12) {
            aVar = new a(i12);
        } else {
            int length = aVar.f38382a.length;
            for (int i13 = 0; i13 < length; i13++) {
                aVar.f38382a[i13] = 0;
            }
        }
        int i14 = this.f38386c;
        int i15 = i10 * i14;
        for (int i16 = 0; i16 < i14; i16++) {
            aVar.f38382a[(i16 << 5) / 32] = this.f38387d[i15 + i16];
        }
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f38384a != bVar.f38384a || this.f38385b != bVar.f38385b || this.f38386c != bVar.f38386c || !Arrays.equals(this.f38387d, bVar.f38387d)) {
            return false;
        }
        return true;
    }

    public final int[] f() {
        int[] iArr;
        int i10 = 0;
        while (true) {
            iArr = this.f38387d;
            if (i10 >= iArr.length || iArr[i10] != 0) {
                break;
            }
            i10++;
        }
        if (i10 == iArr.length) {
            return null;
        }
        int i11 = this.f38386c;
        int i12 = i10 / i11;
        int i13 = (i10 % i11) << 5;
        int i14 = iArr[i10];
        int i15 = 0;
        while ((i14 << (31 - i15)) == 0) {
            i15++;
        }
        return new int[]{i13 + i15, i12};
    }

    public final void g(int i10, int i11) {
        int i12 = (i10 / 32) + (i11 * this.f38386c);
        int[] iArr = this.f38387d;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public final int hashCode() {
        int i10 = this.f38384a;
        return Arrays.hashCode(this.f38387d) + (((((((i10 * 31) + i10) * 31) + this.f38385b) * 31) + this.f38386c) * 31);
    }

    public final void i(int i10, int i11, int i12, int i13) {
        if (i11 >= 0 && i10 >= 0) {
            if (i13 > 0 && i12 > 0) {
                int i14 = i12 + i10;
                int i15 = i13 + i11;
                if (i15 <= this.f38385b && i14 <= this.f38384a) {
                    while (i11 < i15) {
                        int i16 = this.f38386c * i11;
                        for (int i17 = i10; i17 < i14; i17++) {
                            int i18 = (i17 / 32) + i16;
                            int[] iArr = this.f38387d;
                            iArr[i18] = iArr[i18] | (1 << (i17 & 31));
                        }
                        i11++;
                    }
                    return;
                }
                throw new IllegalArgumentException("The region must fit inside the matrix");
            }
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        throw new IllegalArgumentException("Left and top must be nonnegative");
    }

    public final String toString() {
        String str;
        int i10 = this.f38384a;
        int i11 = this.f38385b;
        StringBuilder sb2 = new StringBuilder((i10 + 1) * i11);
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                if (c(i13, i12)) {
                    str = "X ";
                } else {
                    str = "  ";
                }
                sb2.append(str);
            }
            sb2.append("\n");
        }
        return sb2.toString();
    }

    public b(int i10, int i11, int i12, int[] iArr) {
        this.f38384a = i10;
        this.f38385b = i11;
        this.f38386c = i12;
        this.f38387d = iArr;
    }
}
