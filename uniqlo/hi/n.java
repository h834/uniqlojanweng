package hi;

import java.util.Collections;
import java.util.Set;

/* compiled from: ITFWriter.java */
/* loaded from: classes2.dex */
public final class n extends r {

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f15874b = {1, 1, 1, 1};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f15875c = {3, 1, 1};

    /* renamed from: d, reason: collision with root package name */
    public static final int[][] f15876d = {new int[]{1, 1, 3, 3, 1}, new int[]{3, 1, 1, 1, 3}, new int[]{1, 3, 1, 1, 3}, new int[]{3, 3, 1, 1, 1}, new int[]{1, 1, 3, 1, 3}, new int[]{3, 1, 3, 1, 1}, new int[]{1, 3, 3, 1, 1}, new int[]{1, 1, 1, 3, 3}, new int[]{3, 1, 1, 3, 1}, new int[]{1, 3, 1, 3, 1}};

    @Override // hi.r
    public final boolean[] c(String str) {
        int length = str.length();
        if (length % 2 == 0) {
            if (length <= 80) {
                r.b(str);
                boolean[] zArr = new boolean[(length * 9) + 9];
                int a10 = r.a(zArr, 0, f15874b, true);
                for (int i10 = 0; i10 < length; i10 += 2) {
                    int digit = Character.digit(str.charAt(i10), 10);
                    int digit2 = Character.digit(str.charAt(i10 + 1), 10);
                    int[] iArr = new int[10];
                    for (int i11 = 0; i11 < 5; i11++) {
                        int i12 = i11 * 2;
                        int[][] iArr2 = f15876d;
                        iArr[i12] = iArr2[digit][i11];
                        iArr[i12 + 1] = iArr2[digit2][i11];
                    }
                    a10 += r.a(zArr, a10, iArr, true);
                }
                r.a(zArr, a10, f15875c, true);
                return zArr;
            }
            throw new IllegalArgumentException("Requested contents should be less than 80 digits long, but got ".concat(String.valueOf(length)));
        }
        throw new IllegalArgumentException("The length of the input should be even");
    }

    @Override // hi.r
    public final Set f() {
        return Collections.singleton(sh.a.ITF);
    }
}
