package okhttp3.internal.http;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.g;
import mt.k;
import okhttp3.Challenge;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Response;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.l0;

/* compiled from: HttpHeaders.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HttpHeaders {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final k f26356a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final k f26357b;

    static {
        k kVar = k.f23745d;
        f26356a = k.a.c("\"\\");
        f26357b = k.a.c("\t ,=");
    }

    public static final boolean a(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        if (Intrinsics.a(response.f26127a.f26110b, "HEAD")) {
            return false;
        }
        int i10 = response.f26130d;
        if (((i10 >= 100 && i10 < 200) || i10 == 204 || i10 == 304) && Util.j(response) == -1 && !n.j("chunked", Response.h(response, "Transfer-Encoding"), true)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:111:0x00f0, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("=", "<this>");
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004d, code lost:
    
        if (r6 < 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
    
        r10 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0052, code lost:
    
        if (r10 == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0054, code lost:
    
        if (r6 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        if (r6 == 1) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0058, code lost:
    
        r10 = "=".length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005c, code lost:
    
        if (r10 == 0) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005e, code lost:
    
        if (r10 == 1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0060, code lost:
    
        r9 = new java.lang.StringBuilder("=".length() * r6);
        r6 = new kotlin.ranges.IntRange(1, r6).iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0075, code lost:
    
        if (r6.f31349c == false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        r6.nextInt();
        r9.append((java.lang.CharSequence) "=");
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        r6 = r9.toString();
        kotlin.jvm.internal.Intrinsics.c(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0086, code lost:
    
        r7 = "=".charAt(0);
        r8 = new char[r6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008c, code lost:
    
        if (r9 >= r6) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008e, code lost:
    
        r8[r9] = r7;
        r9 = r9 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0093, code lost:
    
        r6 = new java.lang.String(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0099, code lost:
    
        r6 = "=".toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x009e, code lost:
    
        r6 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d1, code lost:
    
        throw new java.lang.IllegalArgumentException(("Count 'n' must be non-negative, but was " + r6 + '.').toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0051, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f0, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void b(g gVar, ArrayList arrayList) {
        String c10;
        LinkedHashMap linkedHashMap;
        boolean z10;
        String str;
        String c11;
        boolean z11;
        String str2;
        while (true) {
            String str3 = null;
            String str4 = null;
            while (true) {
                if (str4 == null) {
                    e(gVar);
                    str4 = c(gVar);
                    if (str4 == null) {
                        return;
                    }
                }
                boolean e10 = e(gVar);
                c10 = c(gVar);
                if (c10 == null) {
                    if (!gVar.z()) {
                        return;
                    }
                    arrayList.add(new Challenge(str4, l0.d()));
                    return;
                }
                int t7 = Util.t(gVar);
                boolean e11 = e(gVar);
                int i10 = 0;
                if (e10 || (!e11 && !gVar.z())) {
                    linkedHashMap = new LinkedHashMap();
                    int t10 = Util.t(gVar) + t7;
                    while (true) {
                        if (c10 == null) {
                            c10 = c(gVar);
                            if (e(gVar)) {
                                break;
                            } else {
                                t10 = Util.t(gVar);
                            }
                        }
                        if (t10 == 0) {
                            break;
                        }
                        if (t10 > 1 || e(gVar)) {
                            return;
                        }
                        if (!gVar.z() && gVar.m0(0L) == 34) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            if (gVar.readByte() == 34) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                g gVar2 = new g();
                                while (true) {
                                    long P = gVar.P(f26356a);
                                    if (P == -1) {
                                        c11 = str3;
                                        break;
                                    }
                                    if (gVar.m0(P) == 34) {
                                        gVar2.A(gVar, P);
                                        gVar.readByte();
                                        c11 = gVar2.G0();
                                        break;
                                    }
                                    str = str4;
                                    if (gVar.f23741b == P + 1) {
                                        c11 = null;
                                        break;
                                    }
                                    gVar2.A(gVar, P);
                                    gVar.readByte();
                                    gVar2.A(gVar, 1L);
                                    str4 = str;
                                    str3 = null;
                                }
                                str = str4;
                            } else {
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                        } else {
                            str = str4;
                            c11 = c(gVar);
                        }
                        if (c11 == null || ((String) linkedHashMap.put(c10, c11)) != null) {
                            return;
                        }
                        if (!e(gVar) && !gVar.z()) {
                            return;
                        }
                        str4 = str;
                        str3 = null;
                        c10 = null;
                    }
                }
                arrayList.add(new Challenge(str4, linkedHashMap));
                str4 = c10;
            }
            Map singletonMap = Collections.singletonMap(str3, Intrinsics.i(str2, c10));
            Intrinsics.checkNotNullExpressionValue(singletonMap, "singletonMap<String, Str…ek + \"=\".repeat(eqCount))");
            arrayList.add(new Challenge(str4, singletonMap));
        }
    }

    public static final String c(g gVar) {
        long P = gVar.P(f26357b);
        if (P == -1) {
            P = gVar.f23741b;
        }
        if (P != 0) {
            return gVar.H0(P);
        }
        return null;
    }

    public static final void d(@NotNull CookieJar cookieJar, @NotNull HttpUrl url, @NotNull Headers headers) {
        List<Cookie> list;
        Intrinsics.checkNotNullParameter(cookieJar, "<this>");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (cookieJar == CookieJar.f25999a) {
            return;
        }
        Cookie.f25986j.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        List<String> n10 = headers.n("Set-Cookie");
        int size = n10.size();
        ArrayList arrayList = null;
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            Cookie b9 = Cookie.Companion.b(n10.get(i10), url);
            if (b9 != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(b9);
            }
            i10 = i11;
        }
        if (arrayList != null) {
            list = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(list, "{\n        Collections.un…ableList(cookies)\n      }");
        } else {
            list = b0.f39229a;
        }
        if (list.isEmpty()) {
            return;
        }
        cookieJar.a(url, list);
    }

    public static final boolean e(g gVar) {
        boolean z10 = false;
        while (!gVar.z()) {
            byte m02 = gVar.m0(0L);
            boolean z11 = true;
            if (m02 == 44) {
                gVar.readByte();
                z10 = true;
            } else {
                if (m02 != 32 && m02 != 9) {
                    z11 = false;
                }
                if (!z11) {
                    break;
                }
                gVar.readByte();
            }
        }
        return z10;
    }
}
