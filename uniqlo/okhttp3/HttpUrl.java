package okhttp3;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.c;
import kotlin.ranges.f;
import kotlin.text.Regex;
import kotlin.text.n;
import kotlin.text.r;
import kotlin.text.u;
import mt.g;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.q;

/* compiled from: HttpUrl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class HttpUrl {

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public static final Companion f26028k = new Companion(0);

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public static final char[] f26029l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f26030a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f26031b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f26032c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f26033d;

    /* renamed from: e, reason: collision with root package name */
    public final int f26034e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<String> f26035f;

    /* renamed from: g, reason: collision with root package name */
    public final List<String> f26036g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final String f26037i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f26038j;

    /* compiled from: HttpUrl.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public static final Companion f26039i = new Companion(0);

        /* renamed from: a, reason: collision with root package name */
        public String f26040a;

        /* renamed from: d, reason: collision with root package name */
        public String f26043d;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final ArrayList f26045f;

        /* renamed from: g, reason: collision with root package name */
        public List<String> f26046g;
        public String h;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public String f26041b = "";

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public String f26042c = "";

        /* renamed from: e, reason: collision with root package name */
        public int f26044e = -1;

        /* compiled from: HttpUrl.kt */
        @Metadata
        /* loaded from: classes2.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(int i10) {
                this();
            }
        }

        public Builder() {
            ArrayList arrayList = new ArrayList();
            this.f26045f = arrayList;
            arrayList.add("");
        }

        @NotNull
        public final void a(@NotNull String encodedName, String str) {
            String a10;
            Intrinsics.checkNotNullParameter(encodedName, "encodedName");
            if (this.f26046g == null) {
                this.f26046g = new ArrayList();
            }
            List<String> list = this.f26046g;
            Intrinsics.c(list);
            Companion companion = HttpUrl.f26028k;
            list.add(Companion.a(companion, encodedName, 0, 0, " \"'<>#&=", true, false, true, false, null, 211));
            List<String> list2 = this.f26046g;
            Intrinsics.c(list2);
            if (str == null) {
                a10 = null;
            } else {
                a10 = Companion.a(companion, str, 0, 0, " \"'<>#&=", true, false, true, false, null, 211);
            }
            list2.add(a10);
        }

        @NotNull
        public final void b(@NotNull String name, String str) {
            String a10;
            Intrinsics.checkNotNullParameter(name, "name");
            if (this.f26046g == null) {
                this.f26046g = new ArrayList();
            }
            List<String> list = this.f26046g;
            Intrinsics.c(list);
            Companion companion = HttpUrl.f26028k;
            list.add(Companion.a(companion, name, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219));
            List<String> list2 = this.f26046g;
            Intrinsics.c(list2);
            if (str == null) {
                a10 = null;
            } else {
                a10 = Companion.a(companion, str, 0, 0, " !\"#$&'(),/:;<=>?@[]\\^`{|}~", false, false, true, false, null, 219);
            }
            list2.add(a10);
        }

        @NotNull
        public final HttpUrl c() {
            int b9;
            ArrayList arrayList;
            String f10;
            String f11;
            String str = this.f26040a;
            if (str != null) {
                Companion companion = HttpUrl.f26028k;
                String f12 = Companion.f(companion, this.f26041b, 0, 0, false, 7);
                String f13 = Companion.f(companion, this.f26042c, 0, 0, false, 7);
                String str2 = this.f26043d;
                if (str2 != null) {
                    int i10 = this.f26044e;
                    if (i10 != -1) {
                        b9 = i10;
                    } else {
                        String str3 = this.f26040a;
                        Intrinsics.c(str3);
                        companion.getClass();
                        b9 = Companion.b(str3);
                    }
                    ArrayList arrayList2 = this.f26045f;
                    ArrayList arrayList3 = new ArrayList(q.i(arrayList2));
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        arrayList3.add(Companion.f(HttpUrl.f26028k, (String) it.next(), 0, 0, false, 7));
                    }
                    List<String> list = this.f26046g;
                    if (list == null) {
                        arrayList = null;
                    } else {
                        List<String> list2 = list;
                        arrayList = new ArrayList(q.i(list2));
                        for (String str4 : list2) {
                            if (str4 == null) {
                                f10 = null;
                            } else {
                                f10 = Companion.f(HttpUrl.f26028k, str4, 0, 0, true, 3);
                            }
                            arrayList.add(f10);
                        }
                    }
                    String str5 = this.h;
                    if (str5 == null) {
                        f11 = null;
                    } else {
                        f11 = Companion.f(HttpUrl.f26028k, str5, 0, 0, false, 7);
                    }
                    return new HttpUrl(str, f12, f13, str2, b9, arrayList3, arrayList, f11, toString());
                }
                throw new IllegalStateException("host == null");
            }
            throw new IllegalStateException("scheme == null");
        }

        @NotNull
        public final void d(String str) {
            ArrayList arrayList;
            String a10;
            if (str == null || (a10 = Companion.a(HttpUrl.f26028k, str, 0, 0, " \"'<>#", true, false, true, false, null, 211)) == null) {
                arrayList = null;
            } else {
                arrayList = Companion.g(a10);
            }
            this.f26046g = arrayList;
        }

        @NotNull
        public final void e(@NotNull String host) {
            Intrinsics.checkNotNullParameter(host, "host");
            String b9 = HostnamesKt.b(Companion.f(HttpUrl.f26028k, host, 0, 0, false, 7));
            if (b9 != null) {
                this.f26043d = b9;
                return;
            }
            throw new IllegalArgumentException(Intrinsics.i(host, "unexpected host: "));
        }

        /* JADX WARN: Code restructure failed: missing block: B:131:0x02a7, code lost:
        
            if (r9 != 0) goto L144;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00a3, code lost:
        
            if (r8 == ':') goto L58;
         */
        /* JADX WARN: Removed duplicated region for block: B:140:0x030d  */
        /* JADX WARN: Removed duplicated region for block: B:142:0x0314  */
        /* JADX WARN: Removed duplicated region for block: B:143:0x036e  */
        /* JADX WARN: Removed duplicated region for block: B:145:0x0310  */
        /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void f(@NotNull String input, HttpUrl httpUrl) {
            int i10;
            String str;
            char c10;
            char c11;
            int f10;
            char c12;
            int i11;
            int i12;
            int i13;
            int i14;
            char c13;
            String str2;
            int i15;
            int i16;
            int i17;
            int i18;
            int i19;
            char c14;
            char c15;
            String str3;
            int i20;
            char c16;
            boolean z10;
            int i21;
            int f11;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            boolean z16;
            Intrinsics.checkNotNullParameter(input, "input");
            byte[] bArr = Util.f26162a;
            int m4 = Util.m(0, input.length(), input);
            int n10 = Util.n(m4, input.length(), input);
            f26039i.getClass();
            char c17 = ':';
            char c18 = 65535;
            if (n10 - m4 >= 2) {
                char charAt = input.charAt(m4);
                char c19 = 'a';
                if ((Intrinsics.f(charAt, 97) >= 0 && Intrinsics.f(charAt, 122) <= 0) || (Intrinsics.f(charAt, 65) >= 0 && Intrinsics.f(charAt, 90) <= 0)) {
                    i10 = m4 + 1;
                    while (true) {
                        if (i10 >= n10) {
                            break;
                        }
                        int i22 = i10 + 1;
                        char charAt2 = input.charAt(i10);
                        if (c19 <= charAt2 && charAt2 < '{') {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11 || ('A' <= charAt2 && charAt2 < '[')) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12 || ('0' <= charAt2 && charAt2 < ':')) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (z13 || charAt2 == '+') {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        if (z14 || charAt2 == '-') {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (z15 || charAt2 == '.') {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16) {
                            i10 = i22;
                            c19 = 'a';
                        }
                    }
                }
            }
            i10 = -1;
            String str4 = "this as java.lang.String…ing(startIndex, endIndex)";
            if (i10 != -1) {
                if (n.o(m4, input, "https:", true)) {
                    this.f26040a = "https";
                    m4 += 6;
                } else if (n.o(m4, input, "http:", true)) {
                    this.f26040a = "http";
                    m4 += 5;
                } else {
                    StringBuilder sb2 = new StringBuilder("Expected URL scheme 'http' or 'https' but was '");
                    String substring = input.substring(0, i10);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    sb2.append(substring);
                    sb2.append('\'');
                    throw new IllegalArgumentException(sb2.toString());
                }
            } else if (httpUrl != null) {
                this.f26040a = httpUrl.f26030a;
            } else {
                if (input.length() > 6) {
                    str = Intrinsics.i("...", u.X(6, input));
                } else {
                    str = input;
                }
                throw new IllegalArgumentException(Intrinsics.i(str, "Expected URL scheme 'http' or 'https' but no scheme was found for "));
            }
            int i23 = m4;
            int i24 = 0;
            while (true) {
                c10 = '/';
                c11 = '\\';
                if (i23 >= n10) {
                    break;
                }
                int i25 = i23 + 1;
                char charAt3 = input.charAt(i23);
                if (charAt3 != '\\' && charAt3 != '/') {
                    break;
                }
                i24++;
                i23 = i25;
            }
            char c20 = '?';
            char c21 = '#';
            if (i24 < 2 && httpUrl != null) {
                if (Intrinsics.a(httpUrl.f26030a, this.f26040a)) {
                    this.f26041b = httpUrl.e();
                    this.f26042c = httpUrl.a();
                    this.f26043d = httpUrl.f26033d;
                    this.f26044e = httpUrl.f26034e;
                    ArrayList arrayList = this.f26045f;
                    arrayList.clear();
                    arrayList.addAll(httpUrl.c());
                    if (m4 == n10 || input.charAt(m4) == '#') {
                        d(httpUrl.d());
                    }
                    i11 = n10;
                    i21 = i11;
                    f11 = Util.f(input, m4, i21, "?#");
                    h(m4, f11, input);
                    if (f11 < i21 && input.charAt(f11) == '?') {
                        int e10 = Util.e(input, '#', f11, i21);
                        this.f26046g = Companion.g(Companion.a(HttpUrl.f26028k, input, f11 + 1, e10, " \"'<>#", true, false, true, false, null, 208));
                        f11 = e10;
                    }
                    if (f11 >= i21 && input.charAt(f11) == '#') {
                        this.h = Companion.a(HttpUrl.f26028k, input, f11 + 1, i21, "", true, false, false, true, null, 176);
                        return;
                    }
                    return;
                }
            }
            int i26 = m4 + i24;
            boolean z17 = false;
            boolean z18 = false;
            while (true) {
                f10 = Util.f(input, i26, n10, "@/\\?#");
                if (f10 != n10) {
                    c12 = input.charAt(f10);
                } else {
                    c12 = c18;
                }
                if (c12 == c18 || c12 == c21 || c12 == c10 || c12 == c11 || c12 == c20) {
                    break;
                }
                if (c12 == '@') {
                    if (!z17) {
                        int e11 = Util.e(input, c17, i26, f10);
                        Companion companion = HttpUrl.f26028k;
                        i19 = f10;
                        c14 = c11;
                        c15 = c10;
                        str3 = str4;
                        i20 = n10;
                        c16 = c17;
                        String a10 = Companion.a(companion, input, i26, e11, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                        if (z18) {
                            a10 = this.f26041b + "%40" + a10;
                        }
                        this.f26041b = a10;
                        if (e11 != i19) {
                            this.f26042c = Companion.a(companion, input, e11 + 1, i19, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                            z10 = true;
                        } else {
                            z10 = z17;
                        }
                        z17 = z10;
                        z18 = true;
                    } else {
                        i19 = f10;
                        c14 = c11;
                        c15 = c10;
                        str3 = str4;
                        i20 = n10;
                        c16 = c17;
                        this.f26042c += "%40" + Companion.a(HttpUrl.f26028k, input, i26, i19, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240);
                    }
                    i26 = i19 + 1;
                    c17 = c16;
                    c11 = c14;
                    c10 = c15;
                    n10 = i20;
                    str4 = str3;
                    c20 = '?';
                    c18 = 65535;
                    c21 = '#';
                }
            }
            String str5 = str4;
            i11 = n10;
            char c22 = c17;
            int i27 = i26;
            while (true) {
                if (i27 < f10) {
                    char charAt4 = input.charAt(i27);
                    if (charAt4 == '[') {
                        i12 = 1;
                        do {
                            i27++;
                            if (i27 < f10) {
                            }
                        } while (input.charAt(i27) != ']');
                    } else {
                        i12 = 1;
                        if (charAt4 == c22) {
                            i13 = i27;
                            break;
                        }
                    }
                    i27 += i12;
                } else {
                    i12 = 1;
                    i13 = f10;
                    break;
                }
            }
            int i28 = i13 + 1;
            if (i28 < f10) {
                Companion companion2 = HttpUrl.f26028k;
                this.f26043d = HostnamesKt.b(Companion.f(companion2, input, i26, i13, false, 4));
                i14 = i26;
                try {
                    i16 = Integer.parseInt(Companion.a(companion2, input, i28, f10, "", false, false, false, false, null, 248));
                    if (i12 <= i16 && i16 < 65536) {
                        i18 = i12;
                    } else {
                        i18 = 0;
                    }
                } catch (NumberFormatException unused) {
                }
            } else {
                i14 = i26;
                c13 = '\"';
                str2 = str5;
                this.f26043d = HostnamesKt.b(Companion.f(HttpUrl.f26028k, input, i14, i13, false, 4));
                String str6 = this.f26040a;
                Intrinsics.c(str6);
                this.f26044e = Companion.b(str6);
            }
            if (this.f26043d == null) {
                i15 = i12;
            } else {
                i15 = 0;
            }
            if (i15 == 0) {
                m4 = f10;
                i21 = i11;
                f11 = Util.f(input, m4, i21, "?#");
                h(m4, f11, input);
                if (f11 < i21) {
                    int e102 = Util.e(input, '#', f11, i21);
                    this.f26046g = Companion.g(Companion.a(HttpUrl.f26028k, input, f11 + 1, e102, " \"'<>#", true, false, true, false, null, 208));
                    f11 = e102;
                }
                if (f11 >= i21) {
                    return;
                } else {
                    return;
                }
            }
            StringBuilder sb3 = new StringBuilder("Invalid URL host: \"");
            String substring2 = input.substring(i14, i13);
            Intrinsics.checkNotNullExpressionValue(substring2, str2);
            sb3.append(substring2);
            sb3.append(c13);
            throw new IllegalArgumentException(sb3.toString().toString());
            i16 = -1;
            this.f26044e = i16;
            if (i16 != -1) {
                i17 = i12;
            } else {
                i17 = 0;
            }
            if (i17 != 0) {
                str2 = str5;
                c13 = '\"';
                if (this.f26043d == null) {
                }
                if (i15 == 0) {
                }
            } else {
                StringBuilder sb4 = new StringBuilder("Invalid URL port: \"");
                String substring3 = input.substring(i28, f10);
                Intrinsics.checkNotNullExpressionValue(substring3, str5);
                sb4.append(substring3);
                sb4.append('\"');
                throw new IllegalArgumentException(sb4.toString().toString());
            }
        }

        public final void g(int i10, int i11, String str, boolean z10, boolean z11) {
            boolean z12;
            Builder builder;
            boolean z13;
            String a10 = Companion.a(HttpUrl.f26028k, str, i10, i11, " \"<>^`{}|/\\?#", z11, false, false, false, null, 240);
            boolean z14 = false;
            if (!Intrinsics.a(a10, ".") && !n.j(a10, "%2e", true)) {
                z12 = false;
            } else {
                z12 = true;
            }
            if (z12) {
                return;
            }
            if (!Intrinsics.a(a10, "..") && !n.j(a10, "%2e.", true) && !n.j(a10, ".%2e", true) && !n.j(a10, "%2e%2e", true)) {
                builder = this;
                z13 = false;
            } else {
                builder = this;
                z13 = true;
            }
            ArrayList arrayList = builder.f26045f;
            if (z13) {
                if (((String) arrayList.remove(arrayList.size() - 1)).length() == 0) {
                    z14 = true;
                }
                if (z14 && (!arrayList.isEmpty())) {
                    arrayList.set(arrayList.size() - 1, "");
                    return;
                } else {
                    arrayList.add("");
                    return;
                }
            }
            if (((CharSequence) arrayList.get(arrayList.size() - 1)).length() == 0) {
                z14 = true;
            }
            if (z14) {
                arrayList.set(arrayList.size() - 1, a10);
            } else {
                arrayList.add(a10);
            }
            if (z10) {
                arrayList.add("");
            }
        }

        public final void h(int i10, int i11, String str) {
            boolean z10;
            if (i10 == i11) {
                return;
            }
            char charAt = str.charAt(i10);
            ArrayList arrayList = this.f26045f;
            if (charAt != '/' && charAt != '\\') {
                arrayList.set(arrayList.size() - 1, "");
            } else {
                arrayList.clear();
                arrayList.add("");
                i10++;
            }
            while (true) {
                int i12 = i10;
                while (i12 < i11) {
                    i10 = Util.f(str, i12, i11, "/\\");
                    if (i10 < i11) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    g(i12, i10, str, z10, true);
                    if (z10) {
                        i12 = i10 + 1;
                    }
                }
                return;
            }
        }

        @NotNull
        public final void i(@NotNull String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (n.j(scheme, "http", true)) {
                this.f26040a = "http";
            } else {
                if (n.j(scheme, "https", true)) {
                    this.f26040a = "https";
                    return;
                }
                throw new IllegalArgumentException(Intrinsics.i(scheme, "unexpected scheme: "));
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:12:0x0033, code lost:
        
            if (r1 != false) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x0099, code lost:
        
            if (r1 != okhttp3.HttpUrl.Companion.b(r2)) goto L41;
         */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String toString() {
            boolean z10;
            boolean z11;
            StringBuilder out = new StringBuilder();
            String str = this.f26040a;
            if (str != null) {
                out.append(str);
                out.append("://");
            } else {
                out.append("//");
            }
            boolean z12 = true;
            if (this.f26041b.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                if (this.f26042c.length() > 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            out.append(this.f26041b);
            if (this.f26042c.length() <= 0) {
                z12 = false;
            }
            if (z12) {
                out.append(':');
                out.append(this.f26042c);
            }
            out.append('@');
            String str2 = this.f26043d;
            if (str2 != null) {
                if (r.r(str2, ':')) {
                    out.append('[');
                    out.append(this.f26043d);
                    out.append(']');
                } else {
                    out.append(this.f26043d);
                }
            }
            int i10 = this.f26044e;
            if (i10 != -1 || this.f26040a != null) {
                if (i10 == -1) {
                    Companion companion = HttpUrl.f26028k;
                    String str3 = this.f26040a;
                    Intrinsics.c(str3);
                    companion.getClass();
                    i10 = Companion.b(str3);
                }
                String str4 = this.f26040a;
                if (str4 != null) {
                    HttpUrl.f26028k.getClass();
                }
                out.append(':');
                out.append(i10);
            }
            Companion companion2 = HttpUrl.f26028k;
            ArrayList arrayList = this.f26045f;
            companion2.getClass();
            Intrinsics.checkNotNullParameter(arrayList, "<this>");
            Intrinsics.checkNotNullParameter(out, "out");
            int size = arrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                out.append('/');
                out.append((String) arrayList.get(i11));
            }
            if (this.f26046g != null) {
                out.append('?');
                Companion companion3 = HttpUrl.f26028k;
                List<String> list = this.f26046g;
                Intrinsics.c(list);
                companion3.getClass();
                Companion.h(list, out);
            }
            if (this.h != null) {
                out.append('#');
                out.append(this.h);
            }
            String sb2 = out.toString();
            Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
            return sb2;
        }
    }

    /* compiled from: HttpUrl.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static String a(Companion companion, String str, int i10, int i11, String encodeSet, boolean z10, boolean z11, boolean z12, boolean z13, Charset charset, int i12) {
            int i13;
            int i14;
            boolean z14;
            boolean z15;
            boolean z16;
            Charset charset2;
            String str2;
            boolean z17 = false;
            if ((i12 & 1) != 0) {
                i13 = 0;
            } else {
                i13 = i10;
            }
            if ((i12 & 2) != 0) {
                i14 = str.length();
            } else {
                i14 = i11;
            }
            if ((i12 & 8) != 0) {
                z14 = false;
            } else {
                z14 = z10;
            }
            if ((i12 & 16) != 0) {
                z15 = false;
            } else {
                z15 = z11;
            }
            if ((i12 & 32) != 0) {
                z16 = false;
            } else {
                z16 = z12;
            }
            if ((i12 & 64) == 0) {
                z17 = z13;
            }
            int i15 = 128;
            if ((i12 & 128) != 0) {
                charset2 = null;
            } else {
                charset2 = charset;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(encodeSet, "encodeSet");
            int i16 = i13;
            while (i16 < i14) {
                int codePointAt = str.codePointAt(i16);
                int i17 = 43;
                int i18 = 32;
                if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < i15 || z17) && !r.r(encodeSet, (char) codePointAt) && ((codePointAt != 37 || (z14 && (!z15 || d(i16, i14, str)))) && (codePointAt != 43 || !z16)))) {
                    i16 += Character.charCount(codePointAt);
                    i15 = 128;
                } else {
                    g gVar = new g();
                    gVar.T0(i13, i16, str);
                    g gVar2 = null;
                    while (i16 < i14) {
                        int codePointAt2 = str.codePointAt(i16);
                        if (!z14 || (codePointAt2 != 9 && codePointAt2 != 10 && codePointAt2 != 12 && codePointAt2 != 13)) {
                            if (codePointAt2 == i17 && z16) {
                                if (z14) {
                                    str2 = "+";
                                } else {
                                    str2 = "%2B";
                                }
                                gVar.U0(str2);
                            } else {
                                if (codePointAt2 >= i18 && codePointAt2 != 127) {
                                    if ((codePointAt2 < 128 || z17) && !r.r(encodeSet, (char) codePointAt2) && (codePointAt2 != 37 || (z14 && (!z15 || d(i16, i14, str))))) {
                                        gVar.V0(codePointAt2);
                                        i16 += Character.charCount(codePointAt2);
                                        i18 = 32;
                                        i17 = 43;
                                    }
                                }
                                if (gVar2 == null) {
                                    gVar2 = new g();
                                }
                                if (charset2 != null && !Intrinsics.a(charset2, StandardCharsets.UTF_8)) {
                                    gVar2.S0(str, i16, Character.charCount(codePointAt2) + i16, charset2);
                                } else {
                                    gVar2.V0(codePointAt2);
                                }
                                while (!gVar2.z()) {
                                    int readByte = gVar2.readByte() & 255;
                                    gVar.N0(37);
                                    char[] cArr = HttpUrl.f26029l;
                                    gVar.N0(cArr[(readByte >> 4) & 15]);
                                    gVar.N0(cArr[readByte & 15]);
                                }
                                i16 += Character.charCount(codePointAt2);
                                i18 = 32;
                                i17 = 43;
                            }
                        }
                        i16 += Character.charCount(codePointAt2);
                        i18 = 32;
                        i17 = 43;
                    }
                    return gVar.G0();
                }
            }
            String substring = str.substring(i13, i14);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        public static int b(@NotNull String scheme) {
            Intrinsics.checkNotNullParameter(scheme, "scheme");
            if (Intrinsics.a(scheme, "http")) {
                return 80;
            }
            if (Intrinsics.a(scheme, "https")) {
                return 443;
            }
            return -1;
        }

        @NotNull
        public static HttpUrl c(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Builder builder = new Builder();
            builder.f(str, null);
            return builder.c();
        }

        public static boolean d(int i10, int i11, String str) {
            int i12 = i10 + 2;
            if (i12 < i11 && str.charAt(i10) == '%' && Util.q(str.charAt(i10 + 1)) != -1 && Util.q(str.charAt(i12)) != -1) {
                return true;
            }
            return false;
        }

        public static HttpUrl e(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            try {
                return c(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public static String f(Companion companion, String str, int i10, int i11, boolean z10, int i12) {
            int i13;
            if ((i12 & 1) != 0) {
                i10 = 0;
            }
            if ((i12 & 2) != 0) {
                i11 = str.length();
            }
            if ((i12 & 4) != 0) {
                z10 = false;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(str, "<this>");
            int i14 = i10;
            while (i14 < i11) {
                int i15 = i14 + 1;
                char charAt = str.charAt(i14);
                if (charAt != '%' && (charAt != '+' || !z10)) {
                    i14 = i15;
                } else {
                    g gVar = new g();
                    gVar.T0(i10, i14, str);
                    while (i14 < i11) {
                        int codePointAt = str.codePointAt(i14);
                        if (codePointAt == 37 && (i13 = i14 + 2) < i11) {
                            int q10 = Util.q(str.charAt(i14 + 1));
                            int q11 = Util.q(str.charAt(i13));
                            if (q10 != -1 && q11 != -1) {
                                gVar.N0((q10 << 4) + q11);
                                i14 = Character.charCount(codePointAt) + i13;
                            }
                            gVar.V0(codePointAt);
                            i14 += Character.charCount(codePointAt);
                        } else {
                            if (codePointAt == 43 && z10) {
                                gVar.N0(32);
                                i14++;
                            }
                            gVar.V0(codePointAt);
                            i14 += Character.charCount(codePointAt);
                        }
                    }
                    return gVar.G0();
                }
            }
            String substring = str.substring(i10, i11);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            return substring;
        }

        @NotNull
        public static ArrayList g(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            ArrayList arrayList = new ArrayList();
            int i10 = 0;
            while (i10 <= str.length()) {
                int w10 = r.w(str, '&', i10, false, 4);
                if (w10 == -1) {
                    w10 = str.length();
                }
                int w11 = r.w(str, '=', i10, false, 4);
                if (w11 != -1 && w11 <= w10) {
                    String substring = str.substring(i10, w11);
                    Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring);
                    String substring2 = str.substring(w11 + 1, w10);
                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring2);
                } else {
                    String substring3 = str.substring(i10, w10);
                    Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String…ing(startIndex, endIndex)");
                    arrayList.add(substring3);
                    arrayList.add(null);
                }
                i10 = w10 + 1;
            }
            return arrayList;
        }

        public static void h(@NotNull List list, @NotNull StringBuilder out) {
            Intrinsics.checkNotNullParameter(list, "<this>");
            Intrinsics.checkNotNullParameter(out, "out");
            c b9 = f.b(f.c(0, list.size()), 2);
            int i10 = b9.f21807a;
            int i11 = b9.f21808b;
            int i12 = b9.f21809c;
            if ((i12 <= 0 || i10 > i11) && (i12 >= 0 || i11 > i10)) {
                return;
            }
            while (true) {
                int i13 = i10 + i12;
                String str = (String) list.get(i10);
                String str2 = (String) list.get(i10 + 1);
                if (i10 > 0) {
                    out.append('&');
                }
                out.append(str);
                if (str2 != null) {
                    out.append('=');
                    out.append(str2);
                }
                if (i10 != i11) {
                    i10 = i13;
                } else {
                    return;
                }
            }
        }
    }

    public HttpUrl(@NotNull String scheme, @NotNull String username, @NotNull String password, @NotNull String host, int i10, @NotNull ArrayList pathSegments, ArrayList arrayList, String str, @NotNull String url) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathSegments, "pathSegments");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f26030a = scheme;
        this.f26031b = username;
        this.f26032c = password;
        this.f26033d = host;
        this.f26034e = i10;
        this.f26035f = pathSegments;
        this.f26036g = arrayList;
        this.h = str;
        this.f26037i = url;
        this.f26038j = Intrinsics.a(scheme, "https");
    }

    @NotNull
    public final String a() {
        boolean z10;
        if (this.f26032c.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "";
        }
        int length = this.f26030a.length() + 3;
        String str = this.f26037i;
        String substring = str.substring(r.w(str, ':', length, false, 4) + 1, r.w(str, '@', 0, false, 6));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public final String b() {
        int length = this.f26030a.length() + 3;
        String str = this.f26037i;
        int w10 = r.w(str, '/', length, false, 4);
        String substring = str.substring(w10, Util.f(str, w10, str.length(), "?#"));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public final ArrayList c() {
        int length = this.f26030a.length() + 3;
        String str = this.f26037i;
        int w10 = r.w(str, '/', length, false, 4);
        int f10 = Util.f(str, w10, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (w10 < f10) {
            int i10 = w10 + 1;
            int e10 = Util.e(str, '/', i10, f10);
            String substring = str.substring(i10, e10);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            w10 = e10;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f26036g == null) {
            return null;
        }
        String str = this.f26037i;
        int w10 = r.w(str, '?', 0, false, 6) + 1;
        String substring = str.substring(w10, Util.e(str, '#', w10, str.length()));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    @NotNull
    public final String e() {
        boolean z10;
        if (this.f26031b.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return "";
        }
        int length = this.f26030a.length() + 3;
        String str = this.f26037i;
        String substring = str.substring(length, Util.f(str, length, str.length(), ":@"));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof HttpUrl) && Intrinsics.a(((HttpUrl) obj).f26037i, this.f26037i)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Builder f() {
        String substring;
        Builder builder = new Builder();
        String str = this.f26030a;
        builder.f26040a = str;
        String e10 = e();
        Intrinsics.checkNotNullParameter(e10, "<set-?>");
        builder.f26041b = e10;
        String a10 = a();
        Intrinsics.checkNotNullParameter(a10, "<set-?>");
        builder.f26042c = a10;
        builder.f26043d = this.f26033d;
        f26028k.getClass();
        int b9 = Companion.b(str);
        int i10 = this.f26034e;
        if (i10 == b9) {
            i10 = -1;
        }
        builder.f26044e = i10;
        ArrayList arrayList = builder.f26045f;
        arrayList.clear();
        arrayList.addAll(c());
        builder.d(d());
        if (this.h == null) {
            substring = null;
        } else {
            String str2 = this.f26037i;
            substring = str2.substring(r.w(str2, '#', 0, false, 6) + 1);
            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
        }
        builder.h = substring;
        return builder;
    }

    @NotNull
    public final URI g() {
        String replace;
        String a10;
        Builder f10 = f();
        String str = f10.f26043d;
        String str2 = null;
        if (str == null) {
            replace = null;
        } else {
            replace = new Regex("[\"<>^`{|}]").replace(str, "");
        }
        f10.f26043d = replace;
        ArrayList arrayList = f10.f26045f;
        int size = arrayList.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.set(i11, Companion.a(f26028k, (String) arrayList.get(i11), 0, 0, "[]", true, true, false, false, null, 227));
        }
        List<String> list = f10.f26046g;
        if (list != null) {
            int size2 = list.size();
            while (i10 < size2) {
                int i12 = i10 + 1;
                String str3 = list.get(i10);
                if (str3 == null) {
                    a10 = null;
                } else {
                    a10 = Companion.a(f26028k, str3, 0, 0, "\\^`{|}", true, true, true, false, null, 195);
                }
                list.set(i10, a10);
                i10 = i12;
            }
        }
        String str4 = f10.h;
        if (str4 != null) {
            str2 = Companion.a(f26028k, str4, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163);
        }
        f10.h = str2;
        String builder = f10.toString();
        try {
            return new URI(builder);
        } catch (URISyntaxException e10) {
            try {
                URI create = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(builder, ""));
                Intrinsics.checkNotNullExpressionValue(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    @NotNull
    public final URL h() {
        try {
            return new URL(this.f26037i);
        } catch (MalformedURLException e10) {
            throw new RuntimeException(e10);
        }
    }

    public final int hashCode() {
        return this.f26037i.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f26037i;
    }
}
