package c4;

import d2.q;
import java.util.regex.Pattern;

/* compiled from: WebvttCssParser.java */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: c, reason: collision with root package name */
    public static final Pattern f7088c = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f7089d = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");

    /* renamed from: a, reason: collision with root package name */
    public final q f7090a = new q();

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f7091b = new StringBuilder();

    public static String a(q qVar, StringBuilder sb2) {
        boolean z10 = false;
        sb2.setLength(0);
        int i10 = qVar.f11344b;
        int i11 = qVar.f11345c;
        while (i10 < i11 && !z10) {
            char c10 = (char) qVar.f11343a[i10];
            if ((c10 < 'A' || c10 > 'Z') && ((c10 < 'a' || c10 > 'z') && ((c10 < '0' || c10 > '9') && c10 != '#' && c10 != '-' && c10 != '.' && c10 != '_'))) {
                z10 = true;
            } else {
                i10++;
                sb2.append(c10);
            }
        }
        qVar.H(i10 - qVar.f11344b);
        return sb2.toString();
    }

    public static String b(q qVar, StringBuilder sb2) {
        c(qVar);
        if (qVar.f11345c - qVar.f11344b == 0) {
            return null;
        }
        String a10 = a(qVar, sb2);
        if (!"".equals(a10)) {
            return a10;
        }
        return "" + ((char) qVar.v());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0067 A[LOOP:1: B:3:0x0002->B:41:0x0067, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(q qVar) {
        boolean z10;
        boolean z11;
        while (true) {
            boolean z12 = true;
            while (true) {
                int i10 = qVar.f11345c;
                int i11 = qVar.f11344b;
                if (i10 - i11 > 0 && z12) {
                    char c10 = (char) qVar.f11343a[i11];
                    if (c10 != '\t' && c10 != '\n' && c10 != '\f' && c10 != '\r' && c10 != ' ') {
                        z10 = false;
                    } else {
                        qVar.H(1);
                        z10 = true;
                    }
                    if (!z10) {
                        int i12 = qVar.f11344b;
                        int i13 = qVar.f11345c;
                        byte[] bArr = qVar.f11343a;
                        if (i12 + 2 <= i13) {
                            int i14 = i12 + 1;
                            if (bArr[i12] == 47) {
                                int i15 = i14 + 1;
                                if (bArr[i14] == 42) {
                                    while (true) {
                                        int i16 = i15 + 1;
                                        if (i16 >= i13) {
                                            break;
                                        }
                                        if (((char) bArr[i15]) == '*' && ((char) bArr[i16]) == '/') {
                                            i13 = i16 + 1;
                                            i15 = i13;
                                        } else {
                                            i15 = i16;
                                        }
                                    }
                                    qVar.H(i13 - qVar.f11344b);
                                    z11 = true;
                                    if (!z11) {
                                        break;
                                    } else {
                                        z12 = false;
                                    }
                                }
                            }
                        }
                        z11 = false;
                        if (!z11) {
                        }
                    }
                } else {
                    return;
                }
            }
        }
    }
}
