package okhttp3.internal.tls;

import a2.p;
import androidx.activity.b;
import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: OkHostnameVerifier.kt */
@Metadata
/* loaded from: classes2.dex */
public final class OkHostnameVerifier implements HostnameVerifier {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final OkHostnameVerifier f26625a = new OkHostnameVerifier();

    private OkHostnameVerifier() {
    }

    public static List a(X509Certificate x509Certificate, int i10) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return b0.f39229a;
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && Intrinsics.a(list.get(0), Integer.valueOf(i10)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return b0.f39229a;
        }
    }

    public static boolean b(String str) {
        boolean z10;
        boolean z11;
        int i10;
        char c10;
        int length = str.length();
        int length2 = str.length();
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (length2 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (length2 <= str.length()) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                long j10 = 0;
                int i11 = 0;
                while (i11 < length2) {
                    char charAt = str.charAt(i11);
                    if (charAt < 128) {
                        j10++;
                    } else {
                        if (charAt < 2048) {
                            i10 = 2;
                        } else if (charAt >= 55296 && charAt <= 57343) {
                            int i12 = i11 + 1;
                            if (i12 < length2) {
                                c10 = str.charAt(i12);
                            } else {
                                c10 = 0;
                            }
                            if (charAt <= 56319 && c10 >= 56320 && c10 <= 57343) {
                                j10 += 4;
                                i11 += 2;
                            } else {
                                j10++;
                                i11 = i12;
                            }
                        } else {
                            i10 = 3;
                        }
                        j10 += i10;
                    }
                    i11++;
                }
                if (length != ((int) j10)) {
                    return false;
                }
                return true;
            }
            StringBuilder l10 = p.l("endIndex > string.length: ", length2, " > ");
            l10.append(str.length());
            throw new IllegalArgumentException(l10.toString().toString());
        }
        throw new IllegalArgumentException(b.c("endIndex < beginIndex: ", length2, " < 0").toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[LOOP:1: B:27:0x007b->B:64:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean c(@NotNull String host, @NotNull X509Certificate certificate) {
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        int length;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        byte[] bArr = Util.f26162a;
        Intrinsics.checkNotNullParameter(host, "<this>");
        if (Util.f26167f.c(host)) {
            String b9 = HostnamesKt.b(host);
            List a10 = a(certificate, 7);
            if (!(a10 instanceof Collection) || !a10.isEmpty()) {
                Iterator it = a10.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.a(b9, HostnamesKt.b((String) it.next()))) {
                        return true;
                    }
                }
            }
        } else {
            if (b(host)) {
                Locale locale = Locale.US;
                host = p.k(locale, "US", host, locale, "this as java.lang.String).toLowerCase(locale)");
            }
            List<String> a11 = a(certificate, 2);
            if (!(a11 instanceof Collection) || !a11.isEmpty()) {
                for (String str2 : a11) {
                    f26625a.getClass();
                    if (host != null && host.length() != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10 && !n.p(host, ".") && !n.i(host, "..")) {
                        if (str2 != null && str2.length() != 0) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (!z12 && !n.p(str2, ".") && !n.i(str2, "..")) {
                            if (!n.i(host, ".")) {
                                str = Intrinsics.i(".", host);
                            } else {
                                str = host;
                            }
                            if (!n.i(str2, ".")) {
                                str2 = Intrinsics.i(".", str2);
                            }
                            if (b(str2)) {
                                Locale locale2 = Locale.US;
                                str2 = p.k(locale2, "US", str2, locale2, "this as java.lang.String).toLowerCase(locale)");
                            }
                            if (!r.q(str2, "*", false)) {
                                z11 = Intrinsics.a(str, str2);
                            } else if (n.p(str2, "*.") && r.w(str2, '*', 1, false, 4) == -1 && str.length() >= str2.length() && !Intrinsics.a("*.", str2)) {
                                String substring = str2.substring(1);
                                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                                if (n.i(str, substring) && ((length = str.length() - substring.length()) <= 0 || r.z(str, '.', length - 1, 4) == -1)) {
                                    z11 = true;
                                }
                            }
                            if (!z11) {
                                return true;
                            }
                        }
                    }
                    z11 = false;
                    if (!z11) {
                    }
                }
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(@NotNull String host, @NotNull SSLSession session) {
        Certificate certificate;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(session, "session");
        if (b(host)) {
            try {
                certificate = session.getPeerCertificates()[0];
                if (certificate == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                }
            } catch (SSLException unused) {
                return false;
            }
        }
        return c(host, (X509Certificate) certificate);
    }
}
