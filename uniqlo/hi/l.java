package hi;

import com.google.zxing.FormatException;
import java.util.Collections;
import java.util.Set;

/* compiled from: EAN8Writer.java */
/* loaded from: classes2.dex */
public final class l extends w {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f15868b;

    public /* synthetic */ l(int i10) {
        this.f15868b = i10;
    }

    @Override // hi.r
    public final boolean[] c(String str) {
        switch (this.f15868b) {
            case 0:
                int length = str.length();
                if (length != 7) {
                    if (length == 8) {
                        try {
                            if (!v.i(str)) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (FormatException unused) {
                            throw new IllegalArgumentException("Illegal contents");
                        }
                    } else {
                        throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length)));
                    }
                } else {
                    try {
                        str = str + v.q(str);
                    } catch (FormatException e10) {
                        throw new IllegalArgumentException(e10);
                    }
                }
                r.b(str);
                boolean[] zArr = new boolean[67];
                int a10 = r.a(zArr, 0, v.f15889d, true) + 0;
                for (int i10 = 0; i10 <= 3; i10++) {
                    a10 += r.a(zArr, a10, v.f15892g[Character.digit(str.charAt(i10), 10)], false);
                }
                int a11 = r.a(zArr, a10, v.f15890e, false) + a10;
                for (int i11 = 4; i11 <= 7; i11++) {
                    a11 += r.a(zArr, a11, v.f15892g[Character.digit(str.charAt(i11), 10)], true);
                }
                r.a(zArr, a11, v.f15889d, true);
                return zArr;
            default:
                int length2 = str.length();
                if (length2 != 7) {
                    if (length2 == 8) {
                        try {
                            if (!v.i(x.r(str))) {
                                throw new IllegalArgumentException("Contents do not pass checksum");
                            }
                        } catch (FormatException unused2) {
                            throw new IllegalArgumentException("Illegal contents");
                        }
                    } else {
                        throw new IllegalArgumentException("Requested contents should be 7 or 8 digits long, but got ".concat(String.valueOf(length2)));
                    }
                } else {
                    try {
                        str = str + v.q(x.r(str));
                    } catch (FormatException e11) {
                        throw new IllegalArgumentException(e11);
                    }
                }
                r.b(str);
                int digit = Character.digit(str.charAt(0), 10);
                if (digit != 0 && digit != 1) {
                    throw new IllegalArgumentException("Number system must be 0 or 1");
                }
                int i12 = x.f15897k[digit][Character.digit(str.charAt(7), 10)];
                boolean[] zArr2 = new boolean[51];
                int a12 = r.a(zArr2, 0, v.f15889d, true);
                for (int i13 = 1; i13 <= 6; i13++) {
                    int digit2 = Character.digit(str.charAt(i13), 10);
                    if (((i12 >> (6 - i13)) & 1) == 1) {
                        digit2 += 10;
                    }
                    a12 += r.a(zArr2, a12, v.h[digit2], false);
                }
                r.a(zArr2, a12, v.f15891f, false);
                return zArr2;
        }
    }

    @Override // hi.r
    public final Set f() {
        switch (this.f15868b) {
            case 0:
                return Collections.singleton(sh.a.EAN_8);
            default:
                return Collections.singleton(sh.a.UPC_E);
        }
    }
}
