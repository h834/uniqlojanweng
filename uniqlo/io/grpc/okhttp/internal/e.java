package io.grpc.okhttp.internal;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: OkHostnameVerifier.java */
/* loaded from: classes2.dex */
public final class e implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    public static final e f17276a = new e();

    /* renamed from: b, reason: collision with root package name */
    public static final Pattern f17277b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    public static List<String> a(X509Certificate x509Certificate, int i10) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i10 && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean b(String str, X509Certificate x509Certificate) {
        String str2;
        int i10;
        char[] cArr;
        char c10;
        char[] cArr2;
        int i11;
        char c11;
        if (f17277b.matcher(str).matches()) {
            List<String> a10 = a(x509Certificate, 7);
            int size = a10.size();
            for (int i12 = 0; i12 < size; i12++) {
                if (!str.equalsIgnoreCase(a10.get(i12))) {
                }
            }
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.US);
        int i13 = 2;
        List<String> a11 = a(x509Certificate, 2);
        int size2 = a11.size();
        int i14 = 0;
        boolean z10 = false;
        while (i14 < size2) {
            if (!c(lowerCase, a11.get(i14))) {
                i14++;
                z10 = true;
            }
        }
        if (!z10) {
            c cVar = new c(x509Certificate.getSubjectX500Principal());
            cVar.f17269c = 0;
            cVar.f17270d = 0;
            cVar.f17271e = 0;
            cVar.f17272f = 0;
            String str3 = cVar.f17267a;
            cVar.f17273g = str3.toCharArray();
            String c12 = cVar.c();
            if (c12 != null) {
                do {
                    int i15 = cVar.f17269c;
                    int i16 = cVar.f17268b;
                    if (i15 != i16) {
                        char c13 = cVar.f17273g[i15];
                        char c14 = '\\';
                        if (c13 != '\"') {
                            if (c13 != '#') {
                                if (c13 != '+' && c13 != ',' && c13 != ';') {
                                    cVar.f17270d = i15;
                                    cVar.f17271e = i15;
                                    while (true) {
                                        int i17 = cVar.f17269c;
                                        if (i17 >= i16) {
                                            char[] cArr3 = cVar.f17273g;
                                            int i18 = cVar.f17270d;
                                            str2 = new String(cArr3, i18, cVar.f17271e - i18);
                                            break;
                                        }
                                        cArr2 = cVar.f17273g;
                                        char c15 = cArr2[i17];
                                        if (c15 != ' ') {
                                            if (c15 == ';') {
                                                break;
                                            }
                                            if (c15 != c14) {
                                                if (c15 == '+' || c15 == ',') {
                                                    break;
                                                }
                                                int i19 = cVar.f17271e;
                                                cVar.f17271e = i19 + 1;
                                                cArr2[i19] = c15;
                                                cVar.f17269c = i17 + 1;
                                            } else {
                                                int i20 = cVar.f17271e;
                                                cVar.f17271e = i20 + 1;
                                                cArr2[i20] = cVar.b();
                                                cVar.f17269c++;
                                            }
                                            c14 = '\\';
                                        } else {
                                            int i21 = cVar.f17271e;
                                            cVar.f17272f = i21;
                                            cVar.f17269c = i17 + 1;
                                            cVar.f17271e = i21 + 1;
                                            cArr2[i21] = ' ';
                                            while (true) {
                                                i11 = cVar.f17269c;
                                                if (i11 >= i16) {
                                                    break;
                                                }
                                                char[] cArr4 = cVar.f17273g;
                                                if (cArr4[i11] != ' ') {
                                                    break;
                                                }
                                                int i22 = cVar.f17271e;
                                                cVar.f17271e = i22 + 1;
                                                cArr4[i22] = ' ';
                                                cVar.f17269c = i11 + 1;
                                            }
                                            if (i11 == i16 || (c11 = cVar.f17273g[i11]) == ',' || c11 == '+' || c11 == ';') {
                                                break;
                                            }
                                            c14 = '\\';
                                        }
                                    }
                                    int i23 = cVar.f17270d;
                                    str2 = new String(cArr2, i23, cVar.f17271e - i23);
                                } else {
                                    str2 = "";
                                }
                            } else if (i15 + 4 < i16) {
                                cVar.f17270d = i15;
                                cVar.f17269c = i15 + 1;
                                while (true) {
                                    i10 = cVar.f17269c;
                                    if (i10 == i16 || (c10 = (cArr = cVar.f17273g)[i10]) == '+' || c10 == ',' || c10 == ';') {
                                        break;
                                    }
                                    if (c10 == ' ') {
                                        cVar.f17271e = i10;
                                        cVar.f17269c = i10 + 1;
                                        while (true) {
                                            int i24 = cVar.f17269c;
                                            if (i24 >= i16 || cVar.f17273g[i24] != ' ') {
                                                break;
                                            }
                                            cVar.f17269c = i24 + 1;
                                        }
                                    } else {
                                        if (c10 >= 'A' && c10 <= 'F') {
                                            cArr[i10] = (char) (c10 + ' ');
                                        }
                                        cVar.f17269c = i10 + 1;
                                    }
                                }
                                cVar.f17271e = i10;
                                int i25 = cVar.f17271e;
                                int i26 = cVar.f17270d;
                                int i27 = i25 - i26;
                                if (i27 >= 5 && (i27 & 1) != 0) {
                                    int i28 = i27 / 2;
                                    byte[] bArr = new byte[i28];
                                    int i29 = i26 + 1;
                                    for (int i30 = 0; i30 < i28; i30++) {
                                        bArr[i30] = (byte) cVar.a(i29);
                                        i29 += i13;
                                    }
                                    str2 = new String(cVar.f17273g, cVar.f17270d, i27);
                                } else {
                                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                                }
                            } else {
                                throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                            }
                        } else {
                            int i31 = i15 + 1;
                            cVar.f17269c = i31;
                            cVar.f17270d = i31;
                            cVar.f17271e = i31;
                            while (true) {
                                int i32 = cVar.f17269c;
                                if (i32 != i16) {
                                    char[] cArr5 = cVar.f17273g;
                                    char c16 = cArr5[i32];
                                    if (c16 == '\"') {
                                        cVar.f17269c = i32 + 1;
                                        while (true) {
                                            int i33 = cVar.f17269c;
                                            if (i33 >= i16 || cVar.f17273g[i33] != ' ') {
                                                break;
                                            }
                                            cVar.f17269c = i33 + 1;
                                        }
                                        char[] cArr6 = cVar.f17273g;
                                        int i34 = cVar.f17270d;
                                        str2 = new String(cArr6, i34, cVar.f17271e - i34);
                                    } else {
                                        if (c16 == '\\') {
                                            cArr5[cVar.f17271e] = cVar.b();
                                        } else {
                                            cArr5[cVar.f17271e] = c16;
                                        }
                                        cVar.f17269c++;
                                        cVar.f17271e++;
                                        i13 = 2;
                                    }
                                } else {
                                    throw new IllegalStateException("Unexpected end of DN: ".concat(str3));
                                }
                            }
                        }
                        if (!"cn".equalsIgnoreCase(c12)) {
                            int i35 = cVar.f17269c;
                            if (i35 < i16) {
                                char c17 = cVar.f17273g[i35];
                                if (c17 != ',' && c17 != ';' && c17 != '+') {
                                    throw new IllegalStateException("Malformed DN: ".concat(str3));
                                }
                                cVar.f17269c = i35 + 1;
                                c12 = cVar.c();
                            }
                        } else if (str2 != null) {
                            return c(lowerCase, str2);
                        }
                    }
                } while (c12 != null);
                throw new IllegalStateException("Malformed DN: ".concat(str3));
            }
            str2 = null;
            if (str2 != null) {
            }
        }
        return false;
        return true;
    }

    public static boolean c(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            if (length > 0 && str.lastIndexOf(46, length - 1) != -1) {
                return false;
            }
            return true;
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return b(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}
