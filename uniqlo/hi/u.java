package hi;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.EnumMap;

/* compiled from: UPCEANExtensionSupport.java */
/* loaded from: classes2.dex */
public final class u {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f15886c = {1, 1, 2};

    /* renamed from: a, reason: collision with root package name */
    public final n6.s f15887a = new n6.s(5);

    /* renamed from: b, reason: collision with root package name */
    public final t f15888b = new t();

    public final sh.k a(int i10, int i11, zh.a aVar) {
        EnumMap enumMap;
        int[] n10 = v.n(aVar, i11, false, f15886c, new int[3]);
        try {
            return this.f15888b.a(i10, aVar, n10);
        } catch (ReaderException unused) {
            n6.s sVar = this.f15887a;
            StringBuilder sb2 = (StringBuilder) sVar.f24249b;
            sb2.setLength(0);
            int[] iArr = (int[]) sVar.f24248a;
            iArr[0] = 0;
            iArr[1] = 0;
            iArr[2] = 0;
            iArr[3] = 0;
            int i12 = aVar.f38383b;
            int i13 = n10[1];
            int i14 = 0;
            for (int i15 = 0; i15 < 2 && i13 < i12; i15++) {
                int j10 = v.j(aVar, iArr, i13, v.h);
                sb2.append((char) ((j10 % 10) + 48));
                for (int i16 : iArr) {
                    i13 += i16;
                }
                if (j10 >= 10) {
                    i14 |= 1 << (1 - i15);
                }
                if (i15 != 1) {
                    i13 = aVar.g(aVar.f(i13));
                }
            }
            if (sb2.length() == 2) {
                if (Integer.parseInt(sb2.toString()) % 4 == i14) {
                    String sb3 = sb2.toString();
                    if (sb3.length() != 2) {
                        enumMap = null;
                    } else {
                        enumMap = new EnumMap(sh.l.class);
                        enumMap.put((EnumMap) sh.l.ISSUE_NUMBER, (sh.l) Integer.valueOf(sb3));
                    }
                    float f10 = i10;
                    sh.k kVar = new sh.k(sb3, null, new sh.m[]{new sh.m((n10[0] + n10[1]) / 2.0f, f10), new sh.m(i13, f10)}, sh.a.UPC_EAN_EXTENSION);
                    if (enumMap != null) {
                        kVar.a(enumMap);
                    }
                    return kVar;
                }
                throw NotFoundException.f10502c;
            }
            throw NotFoundException.f10502c;
        }
    }
}
