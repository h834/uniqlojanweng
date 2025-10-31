package hi;

import com.google.zxing.NotFoundException;
import java.util.EnumMap;

/* compiled from: UPCEANExtension5Support.java */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f15883c = {24, 20, 18, 17, 12, 6, 3, 10, 9, 5};

    /* renamed from: a, reason: collision with root package name */
    public final int[] f15884a = new int[4];

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f15885b = new StringBuilder();

    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0151  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh.k a(int i10, zh.a aVar, int[] iArr) {
        EnumMap enumMap;
        String str;
        String valueOf;
        String str2;
        StringBuilder sb2 = this.f15885b;
        sb2.setLength(0);
        int[] iArr2 = this.f15884a;
        iArr2[0] = 0;
        iArr2[1] = 0;
        iArr2[2] = 0;
        iArr2[3] = 0;
        int i11 = aVar.f38383b;
        int i12 = iArr[1];
        int i13 = 0;
        for (int i14 = 0; i14 < 5 && i12 < i11; i14++) {
            int j10 = v.j(aVar, iArr2, i12, v.h);
            sb2.append((char) ((j10 % 10) + 48));
            for (int i15 : iArr2) {
                i12 += i15;
            }
            if (j10 >= 10) {
                i13 |= 1 << (4 - i14);
            }
            if (i14 != 4) {
                i12 = aVar.g(aVar.f(i12));
            }
        }
        if (sb2.length() == 5) {
            for (int i16 = 0; i16 < 10; i16++) {
                if (i13 == f15883c[i16]) {
                    int length = sb2.toString().length();
                    int i17 = 0;
                    for (int i18 = length - 2; i18 >= 0; i18 -= 2) {
                        i17 += r4.charAt(i18) - '0';
                    }
                    int i19 = i17 * 3;
                    char c10 = 65535;
                    for (int i20 = length - 1; i20 >= 0; i20 -= 2) {
                        i19 += r4.charAt(i20) - '0';
                    }
                    if ((i19 * 3) % 10 == i16) {
                        String sb3 = sb2.toString();
                        if (sb3.length() == 5) {
                            char charAt = sb3.charAt(0);
                            if (charAt != '0') {
                                if (charAt != '5') {
                                    if (charAt == '9') {
                                        switch (sb3.hashCode()) {
                                            case 54118329:
                                                if (sb3.equals("90000")) {
                                                    c10 = 0;
                                                    break;
                                                }
                                                break;
                                            case 54395376:
                                                if (sb3.equals("99990")) {
                                                    c10 = 1;
                                                    break;
                                                }
                                                break;
                                            case 54395377:
                                                if (sb3.equals("99991")) {
                                                    c10 = 2;
                                                    break;
                                                }
                                                break;
                                        }
                                        switch (c10) {
                                            case 0:
                                                str2 = null;
                                                break;
                                            case 1:
                                                str2 = "Used";
                                                break;
                                            case 2:
                                                str2 = "0.00";
                                                break;
                                        }
                                        if (str2 != null) {
                                            enumMap = new EnumMap(sh.l.class);
                                            enumMap.put((EnumMap) sh.l.SUGGESTED_PRICE, (sh.l) str2);
                                            float f10 = i10;
                                            sh.k kVar = new sh.k(sb3, null, new sh.m[]{new sh.m((iArr[0] + iArr[1]) / 2.0f, f10), new sh.m(i12, f10)}, sh.a.UPC_EAN_EXTENSION);
                                            if (enumMap != null) {
                                                kVar.a(enumMap);
                                            }
                                            return kVar;
                                        }
                                    }
                                    str = "";
                                } else {
                                    str = "$";
                                }
                            } else {
                                str = "£";
                            }
                            int parseInt = Integer.parseInt(sb3.substring(1));
                            String valueOf2 = String.valueOf(parseInt / 100);
                            int i21 = parseInt % 100;
                            if (i21 < 10) {
                                valueOf = "0".concat(String.valueOf(i21));
                            } else {
                                valueOf = String.valueOf(i21);
                            }
                            str2 = str + valueOf2 + '.' + valueOf;
                            if (str2 != null) {
                            }
                        }
                        enumMap = null;
                        float f102 = i10;
                        sh.k kVar2 = new sh.k(sb3, null, new sh.m[]{new sh.m((iArr[0] + iArr[1]) / 2.0f, f102), new sh.m(i12, f102)}, sh.a.UPC_EAN_EXTENSION);
                        if (enumMap != null) {
                        }
                        return kVar2;
                    }
                    throw NotFoundException.f10502c;
                }
            }
            throw NotFoundException.f10502c;
        }
        throw NotFoundException.f10502c;
    }
}
