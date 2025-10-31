package okhttp3;

import a0.a;
import a0.f;
import a2.p;
import com.facebook.stetho.websocket.CloseCodes;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.n;
import kotlin.text.r;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import okhttp3.internal.http.DatesKt$STANDARD_DATE_FORMAT$1;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import org.jetbrains.annotations.NotNull;

/* compiled from: Cookie.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Cookie {

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public static final Companion f25986j = new Companion(0);

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f25987k = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f25988l = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* renamed from: m, reason: collision with root package name */
    public static final Pattern f25989m = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* renamed from: n, reason: collision with root package name */
    public static final Pattern f25990n = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25991a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f25992b;

    /* renamed from: c, reason: collision with root package name */
    public final long f25993c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f25994d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f25995e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25996f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f25997g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f25998i;

    /* compiled from: Cookie.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {
    }

    /* compiled from: Cookie.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:34:0x003f, code lost:
        
            if (r1 != ':') goto L33;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static int a(int i10, int i11, String str, boolean z10) {
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            while (i10 < i11) {
                int i12 = i10 + 1;
                char charAt = str.charAt(i10);
                if ((charAt >= ' ' || charAt == '\t') && charAt < 127) {
                    z11 = false;
                    if (charAt <= '9' && '0' <= charAt) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        if (charAt <= 'z' && 'a' <= charAt) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            if (charAt <= 'Z' && 'A' <= charAt) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (!z14) {
                            }
                        }
                    }
                }
                z11 = true;
                if (z11 == (!z10)) {
                    return i10;
                }
                i10 = i12;
            }
            return i11;
        }

        /* JADX WARN: Code restructure failed: missing block: B:101:0x018e, code lost:
        
            if (okhttp3.internal.Util.f26167f.c(r0) == false) goto L94;
         */
        /* JADX WARN: Code restructure failed: missing block: B:82:0x01ab, code lost:
        
            if (okhttp3.internal.publicsuffix.PublicSuffixDatabase.h.a(r15) == null) goto L113;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static Cookie b(@NotNull String setCookie, @NotNull HttpUrl url) {
            boolean z10;
            long j10;
            String str;
            String str2;
            String str3;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            long currentTimeMillis = System.currentTimeMillis();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(setCookie, "setCookie");
            byte[] bArr = Util.f26162a;
            char c10 = ';';
            int e10 = Util.e(setCookie, ';', 0, setCookie.length());
            char c11 = '=';
            int e11 = Util.e(setCookie, '=', 0, e10);
            if (e11 != e10) {
                String z11 = Util.z(0, e11, setCookie);
                boolean z12 = true;
                if (z11.length() == 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10 && Util.l(z11) == -1) {
                    String z13 = Util.z(e11 + 1, e10, setCookie);
                    if (Util.l(z13) == -1) {
                        int i10 = e10 + 1;
                        int length = setCookie.length();
                        boolean z14 = false;
                        boolean z15 = false;
                        boolean z16 = false;
                        boolean z17 = true;
                        long j11 = -1;
                        String str4 = null;
                        String str5 = null;
                        long j12 = 253402300799999L;
                        while (true) {
                            long j13 = Long.MAX_VALUE;
                            long j14 = Long.MIN_VALUE;
                            if (i10 < length) {
                                int e12 = Util.e(setCookie, c10, i10, length);
                                int e13 = Util.e(setCookie, c11, i10, e12);
                                String z18 = Util.z(i10, e13, setCookie);
                                if (e13 < e12) {
                                    str3 = Util.z(e13 + 1, e12, setCookie);
                                } else {
                                    str3 = "";
                                }
                                if (n.j(z18, "expires", true)) {
                                    try {
                                        j12 = c(str3.length(), str3);
                                        z16 = true;
                                    } catch (NumberFormatException | IllegalArgumentException unused) {
                                    }
                                    i10 = e12 + 1;
                                    c10 = ';';
                                    c11 = '=';
                                } else if (n.j(z18, "max-age", true)) {
                                    try {
                                        long parseLong = Long.parseLong(str3);
                                        if (parseLong > 0) {
                                            j14 = parseLong;
                                        }
                                        j11 = j14;
                                    } catch (NumberFormatException e14) {
                                        if (new Regex("-?\\d+").c(str3)) {
                                            if (n.p(str3, "-")) {
                                                j13 = Long.MIN_VALUE;
                                            }
                                            j11 = j13;
                                        } else {
                                            throw e14;
                                        }
                                    }
                                    z16 = true;
                                    i10 = e12 + 1;
                                    c10 = ';';
                                    c11 = '=';
                                } else {
                                    if (n.j(z18, "domain", true)) {
                                        if (!n.i(str3, ".")) {
                                            String b9 = HostnamesKt.b(r.G(".", str3));
                                            if (b9 != null) {
                                                str5 = b9;
                                                z17 = false;
                                            } else {
                                                throw new IllegalArgumentException();
                                            }
                                        } else {
                                            throw new IllegalArgumentException("Failed requirement.".toString());
                                        }
                                    } else if (n.j(z18, "path", true)) {
                                        str4 = str3;
                                    } else if (n.j(z18, "secure", true)) {
                                        z14 = true;
                                    } else if (n.j(z18, "httponly", true)) {
                                        z15 = true;
                                    }
                                    i10 = e12 + 1;
                                    c10 = ';';
                                    c11 = '=';
                                }
                            } else {
                                if (j11 == Long.MIN_VALUE) {
                                    j10 = Long.MIN_VALUE;
                                } else if (j11 != -1) {
                                    if (j11 <= 9223372036854775L) {
                                        j13 = j11 * CloseCodes.NORMAL_CLOSURE;
                                    }
                                    long j15 = currentTimeMillis + j13;
                                    if (j15 >= currentTimeMillis && j15 <= 253402300799999L) {
                                        j10 = j15;
                                    } else {
                                        j10 = 253402300799999L;
                                    }
                                } else {
                                    j10 = j12;
                                }
                                String str6 = url.f26033d;
                                if (str5 == null) {
                                    str = str6;
                                } else {
                                    if (!Intrinsics.a(str6, str5)) {
                                        if (n.i(str6, str5) && str6.charAt((str6.length() - str5.length()) - 1) == '.') {
                                            Intrinsics.checkNotNullParameter(str6, "<this>");
                                        }
                                        z12 = false;
                                    }
                                    if (z12) {
                                        str = str5;
                                    }
                                }
                                if (str6.length() != str.length()) {
                                    PublicSuffixDatabase.f26615e.getClass();
                                }
                                String str7 = "/";
                                if (str4 != null && n.p(str4, "/")) {
                                    str2 = str4;
                                } else {
                                    String b10 = url.b();
                                    int z19 = r.z(b10, '/', 0, 6);
                                    if (z19 != 0) {
                                        str7 = b10.substring(0, z19);
                                        Intrinsics.checkNotNullExpressionValue(str7, "this as java.lang.String…ing(startIndex, endIndex)");
                                    }
                                    str2 = str7;
                                }
                                return new Cookie(z11, z13, j10, str, str2, z14, z15, z16, z17);
                            }
                        }
                    }
                }
            }
            return null;
        }

        public static long c(int i10, String str) {
            boolean z10;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            boolean z17;
            int a10 = a(0, i10, str, false);
            Matcher matcher = Cookie.f25990n.matcher(str);
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            int i16 = -1;
            while (a10 < i10) {
                int a11 = a(a10 + 1, i10, str, true);
                matcher.region(a10, a11);
                if (i12 == -1 && matcher.usePattern(Cookie.f25990n).matches()) {
                    String group = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(group, "matcher.group(1)");
                    i12 = Integer.parseInt(group);
                    String group2 = matcher.group(2);
                    Intrinsics.checkNotNullExpressionValue(group2, "matcher.group(2)");
                    i15 = Integer.parseInt(group2);
                    String group3 = matcher.group(3);
                    Intrinsics.checkNotNullExpressionValue(group3, "matcher.group(3)");
                    i16 = Integer.parseInt(group3);
                } else if (i13 == -1 && matcher.usePattern(Cookie.f25989m).matches()) {
                    String group4 = matcher.group(1);
                    Intrinsics.checkNotNullExpressionValue(group4, "matcher.group(1)");
                    i13 = Integer.parseInt(group4);
                } else {
                    if (i14 == -1) {
                        Pattern pattern = Cookie.f25988l;
                        if (matcher.usePattern(pattern).matches()) {
                            String group5 = matcher.group(1);
                            Intrinsics.checkNotNullExpressionValue(group5, "matcher.group(1)");
                            Locale locale = Locale.US;
                            String k10 = p.k(locale, "US", group5, locale, "this as java.lang.String).toLowerCase(locale)");
                            String pattern2 = pattern.pattern();
                            Intrinsics.checkNotNullExpressionValue(pattern2, "MONTH_PATTERN.pattern()");
                            i14 = r.x(pattern2, k10, 0, false, 6) / 4;
                        }
                    }
                    if (i11 == -1 && matcher.usePattern(Cookie.f25987k).matches()) {
                        String group6 = matcher.group(1);
                        Intrinsics.checkNotNullExpressionValue(group6, "matcher.group(1)");
                        i11 = Integer.parseInt(group6);
                    }
                }
                a10 = a(a11 + 1, i10, str, false);
            }
            if (70 <= i11 && i11 < 100) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                i11 += 1900;
            }
            if (i11 >= 0 && i11 < 70) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                i11 += 2000;
            }
            if (i11 >= 1601) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                if (i14 != -1) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (z13) {
                    if (1 <= i13 && i13 < 32) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    if (z14) {
                        if (i12 >= 0 && i12 < 24) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15) {
                            if (i15 >= 0 && i15 < 60) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            if (z16) {
                                if (i16 >= 0 && i16 < 60) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    GregorianCalendar gregorianCalendar = new GregorianCalendar(Util.f26166e);
                                    gregorianCalendar.setLenient(false);
                                    gregorianCalendar.set(1, i11);
                                    gregorianCalendar.set(2, i14 - 1);
                                    gregorianCalendar.set(5, i13);
                                    gregorianCalendar.set(11, i12);
                                    gregorianCalendar.set(12, i15);
                                    gregorianCalendar.set(13, i16);
                                    gregorianCalendar.set(14, 0);
                                    return gregorianCalendar.getTimeInMillis();
                                }
                                throw new IllegalArgumentException("Failed requirement.".toString());
                            }
                            throw new IllegalArgumentException("Failed requirement.".toString());
                        }
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    throw new IllegalArgumentException("Failed requirement.".toString());
                }
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public Cookie(String str, String str2, long j10, String str3, String str4, boolean z10, boolean z11, boolean z12, boolean z13) {
        this.f25991a = str;
        this.f25992b = str2;
        this.f25993c = j10;
        this.f25994d = str3;
        this.f25995e = str4;
        this.f25996f = z10;
        this.f25997g = z11;
        this.h = z12;
        this.f25998i = z13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Cookie) {
            Cookie cookie = (Cookie) obj;
            if (Intrinsics.a(cookie.f25991a, this.f25991a) && Intrinsics.a(cookie.f25992b, this.f25992b) && cookie.f25993c == this.f25993c && Intrinsics.a(cookie.f25994d, this.f25994d) && Intrinsics.a(cookie.f25995e, this.f25995e) && cookie.f25996f == this.f25996f && cookie.f25997g == this.f25997g && cookie.h == this.h && cookie.f25998i == this.f25998i) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25998i) + f.d(this.h, f.d(this.f25997g, f.d(this.f25996f, a.d(this.f25995e, a.d(this.f25994d, p.b(this.f25993c, a.d(this.f25992b, a.d(this.f25991a, 527, 31), 31), 31), 31), 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f25991a);
        sb2.append('=');
        sb2.append(this.f25992b);
        if (this.h) {
            long j10 = this.f25993c;
            if (j10 == Long.MIN_VALUE) {
                sb2.append("; max-age=0");
            } else {
                sb2.append("; expires=");
                Date date = new Date(j10);
                DatesKt$STANDARD_DATE_FORMAT$1 datesKt$STANDARD_DATE_FORMAT$1 = DatesKt.f26353a;
                Intrinsics.checkNotNullParameter(date, "<this>");
                String format = DatesKt.f26353a.get().format(date);
                Intrinsics.checkNotNullExpressionValue(format, "STANDARD_DATE_FORMAT.get().format(this)");
                sb2.append(format);
            }
        }
        if (!this.f25998i) {
            sb2.append("; domain=");
            sb2.append(this.f25994d);
        }
        sb2.append("; path=");
        sb2.append(this.f25995e);
        if (this.f25996f) {
            sb2.append("; secure");
        }
        if (this.f25997g) {
            sb2.append("; httponly");
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString()");
        return sb3;
    }
}
