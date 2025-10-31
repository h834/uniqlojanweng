package ri;

import com.google.android.gms.common.api.a;

/* compiled from: FormatInformation.java */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: c, reason: collision with root package name */
    public static final int[][] f29698c = {new int[]{21522, 0}, new int[]{20773, 1}, new int[]{24188, 2}, new int[]{23371, 3}, new int[]{17913, 4}, new int[]{16590, 5}, new int[]{20375, 6}, new int[]{19104, 7}, new int[]{30660, 8}, new int[]{29427, 9}, new int[]{32170, 10}, new int[]{30877, 11}, new int[]{26159, 12}, new int[]{25368, 13}, new int[]{27713, 14}, new int[]{26998, 15}, new int[]{5769, 16}, new int[]{5054, 17}, new int[]{7399, 18}, new int[]{6608, 19}, new int[]{1890, 20}, new int[]{597, 21}, new int[]{3340, 22}, new int[]{2107, 23}, new int[]{13663, 24}, new int[]{12392, 25}, new int[]{16177, 26}, new int[]{14854, 27}, new int[]{9396, 28}, new int[]{8579, 29}, new int[]{11994, 30}, new int[]{11245, 31}};

    /* renamed from: a, reason: collision with root package name */
    public final e f29699a;

    /* renamed from: b, reason: collision with root package name */
    public final byte f29700b;

    public f(int i10) {
        this.f29699a = e.forBits((i10 >> 3) & 3);
        this.f29700b = (byte) (i10 & 7);
    }

    public static f a(int i10, int i11) {
        int bitCount;
        int[][] iArr = f29698c;
        int i12 = a.e.API_PRIORITY_OTHER;
        int i13 = 0;
        for (int i14 = 0; i14 < 32; i14++) {
            int[] iArr2 = iArr[i14];
            int i15 = iArr2[0];
            if (i15 != i10 && i15 != i11) {
                int bitCount2 = Integer.bitCount(i10 ^ i15);
                if (bitCount2 < i12) {
                    i13 = iArr2[1];
                    i12 = bitCount2;
                }
                if (i10 != i11 && (bitCount = Integer.bitCount(i15 ^ i11)) < i12) {
                    i13 = iArr2[1];
                    i12 = bitCount;
                }
            } else {
                return new f(iArr2[1]);
            }
        }
        if (i12 <= 3) {
            return new f(i13);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f29699a != fVar.f29699a || this.f29700b != fVar.f29700b) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (this.f29699a.ordinal() << 3) | this.f29700b;
    }
}
