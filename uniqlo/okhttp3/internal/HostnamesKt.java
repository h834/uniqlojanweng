package okhttp3.internal;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.net.IDN;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import mt.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: hostnames.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HostnamesKt {
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00de, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0050, code lost:
    
        r0 = r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00b0  */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1, types: [int] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InetAddress a(int i10, int i11, String str) {
        int i12;
        boolean z10;
        int i13;
        int i14;
        int i15 = 16;
        byte[] bArr = new byte[16];
        boolean z11 = false;
        int i16 = -1;
        int i17 = i10;
        int i18 = 0;
        int i19 = -1;
        int i20 = -1;
        while (true) {
            if (i17 < i11) {
                if (i18 == i15) {
                    return null;
                }
                int i21 = i17 + 2;
                if (i21 <= i11 && n.o(i17, str, "::", z11)) {
                    if (i19 != i16) {
                        return null;
                    }
                    i18 += 2;
                    if (i21 == i11) {
                        i12 = i15;
                        i19 = i18;
                        break;
                    }
                    i19 = i18;
                    i20 = i21;
                    i17 = i20;
                    int i22 = 0;
                    while (i17 < i11) {
                    }
                    i14 = i17 - i20;
                    if (i14 == 0) {
                        break;
                    }
                    break;
                }
                if (i18 != 0) {
                    if (n.o(i17, str, ":", z11)) {
                        i17++;
                    } else {
                        if (!n.o(i17, str, ".", z11)) {
                            return null;
                        }
                        int i23 = i18 - 2;
                        int i24 = i23;
                        loop2: while (true) {
                            if (i20 < i11) {
                                if (i24 == i15) {
                                    break;
                                }
                                if (i24 != i23) {
                                    if (str.charAt(i20) != '.') {
                                        break;
                                    }
                                    i20++;
                                }
                                ?? r15 = z11;
                                int i25 = i20;
                                while (i25 < i11) {
                                    char charAt = str.charAt(i25);
                                    if (Intrinsics.f(charAt, 48) < 0 || Intrinsics.f(charAt, 57) > 0) {
                                        break;
                                    }
                                    if ((r15 == 0 && i20 != i25) || (i13 = ((r15 * 10) + charAt) - 48) > 255) {
                                        break loop2;
                                    }
                                    i25++;
                                    r15 = i13;
                                }
                                if (i25 - i20 == 0) {
                                    break;
                                }
                                bArr[i24] = (byte) r15;
                                i24++;
                                i20 = i25;
                                i15 = 16;
                                z11 = false;
                            } else if (i24 == i23 + 4) {
                                z10 = true;
                            }
                        }
                        z10 = false;
                        if (!z10) {
                            return null;
                        }
                        i18 += 2;
                        i12 = 16;
                    }
                }
                i20 = i17;
                i17 = i20;
                int i222 = 0;
                while (i17 < i11) {
                    int q10 = Util.q(str.charAt(i17));
                    if (q10 == -1) {
                        break;
                    }
                    i222 = (i222 << 4) + q10;
                    i17++;
                }
                i14 = i17 - i20;
                if (i14 == 0 || i14 > 4) {
                    break;
                }
                int i26 = i18 + 1;
                bArr[i18] = (byte) ((i222 >>> 8) & 255);
                i18 = i26 + 1;
                bArr[i26] = (byte) (i222 & 255);
                i15 = 16;
                z11 = false;
                i16 = -1;
            } else {
                i12 = i15;
                break;
            }
        }
        if (i18 != i12) {
            if (i19 == -1) {
                return null;
            }
            int i27 = i18 - i19;
            System.arraycopy(bArr, i19, bArr, 16 - i27, i27);
            Arrays.fill(bArr, i19, (16 - i18) + i19, (byte) 0);
        }
        return InetAddress.getByAddress(bArr);
    }

    public static final String b(@NotNull String str) {
        boolean z10;
        InetAddress a10;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i10 = 0;
        int i11 = -1;
        if (r.q(str, ":", false)) {
            if (n.p(str, "[") && n.i(str, "]")) {
                a10 = a(1, str.length() - 1, str);
            } else {
                a10 = a(0, str.length(), str);
            }
            if (a10 == null) {
                return null;
            }
            byte[] address = a10.getAddress();
            if (address.length == 16) {
                Intrinsics.checkNotNullExpressionValue(address, "address");
                int i12 = 0;
                int i13 = 0;
                while (i12 < address.length) {
                    int i14 = i12;
                    while (i14 < 16 && address[i14] == 0 && address[i14 + 1] == 0) {
                        i14 += 2;
                    }
                    int i15 = i14 - i12;
                    if (i15 > i13 && i15 >= 4) {
                        i11 = i12;
                        i13 = i15;
                    }
                    i12 = i14 + 2;
                }
                g gVar = new g();
                while (i10 < address.length) {
                    if (i10 == i11) {
                        gVar.N0(58);
                        i10 += i13;
                        if (i10 == 16) {
                            gVar.N0(58);
                        }
                    } else {
                        if (i10 > 0) {
                            gVar.N0(58);
                        }
                        byte b9 = address[i10];
                        byte[] bArr = Util.f26162a;
                        gVar.P0(((b9 & 255) << 8) | (address[i10 + 1] & 255));
                        i10 += 2;
                    }
                }
                return gVar.G0();
            }
            if (address.length == 4) {
                return a10.getHostAddress();
            }
            throw new AssertionError("Invalid IPv6 address: '" + str + '\'');
        }
        try {
            String ascii = IDN.toASCII(str);
            Intrinsics.checkNotNullExpressionValue(ascii, "toASCII(host)");
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            String lowerCase = ascii.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (lowerCase.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return null;
            }
            int length = lowerCase.length();
            int i16 = 0;
            while (i16 < length) {
                int i17 = i16 + 1;
                char charAt = lowerCase.charAt(i16);
                if (Intrinsics.f(charAt, 31) > 0 && Intrinsics.f(charAt, ModuleDescriptor.MODULE_VERSION) < 0 && r.w(" #%/:?@[\\]", charAt, 0, false, 6) == -1) {
                    i16 = i17;
                }
                i10 = 1;
                break;
            }
            if (i10 != 0) {
                return null;
            }
            return lowerCase;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
