package okhttp3.internal;

import com.facebook.stetho.server.http.HttpHeaders;
import com.google.android.gms.common.api.a;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.n;
import kotlin.text.r;
import mt.d0;
import mt.g;
import mt.j;
import mt.k;
import mt.u;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.ResponseBody$Companion$asResponseBody$1;
import okhttp3.internal.http2.Header;
import org.jetbrains.annotations.NotNull;
import yr.a;
import zr.p;
import zr.z;

/* compiled from: Util.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Util {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final byte[] f26162a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Headers f26163b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final ResponseBody$Companion$asResponseBody$1 f26164c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final u f26165d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final TimeZone f26166e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final Regex f26167f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final String f26168g;

    static {
        boolean F;
        byte[] bArr = new byte[0];
        f26162a = bArr;
        Headers.f26025b.getClass();
        f26163b = Headers.Companion.c(new String[0]);
        ResponseBody.Companion.getClass();
        f26164c = ResponseBody.Companion.c(bArr, null);
        RequestBody.f26120a.getClass();
        RequestBody.Companion.a(bArr, null, 0, 0);
        int i10 = u.f23764d;
        k kVar = k.f23745d;
        f26165d = u.a.b(k.a.b("efbbbf"), k.a.b("feff"), k.a.b("fffe"), k.a.b("0000ffff"), k.a.b("ffff0000"));
        TimeZone timeZone = TimeZone.getTimeZone("GMT");
        Intrinsics.c(timeZone);
        f26166e = timeZone;
        f26167f = new Regex("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");
        String name = OkHttpClient.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "OkHttpClient::class.java.name");
        String G = r.G("okhttp3.", name);
        Intrinsics.checkNotNullParameter(G, "<this>");
        Intrinsics.checkNotNullParameter("Client", "suffix");
        Intrinsics.checkNotNullParameter(G, "<this>");
        Intrinsics.checkNotNullParameter("Client", "suffix");
        if (G instanceof String) {
            F = n.i(G, "Client");
        } else {
            F = r.F(G, G.length() - "Client".length(), "Client", 0, "Client".length(), false);
        }
        if (F) {
            G = G.substring(0, G.length() - "Client".length());
            Intrinsics.checkNotNullExpressionValue(G, "substring(...)");
        }
        f26168g = G;
    }

    @NotNull
    public static final void A(@NotNull IOException iOException, @NotNull List suppressed) {
        Intrinsics.checkNotNullParameter(iOException, "<this>");
        Intrinsics.checkNotNullParameter(suppressed, "suppressed");
        if (suppressed.size() > 1) {
            System.out.println(suppressed);
        }
        Iterator it = suppressed.iterator();
        while (it.hasNext()) {
            a.a(iOException, (Exception) it.next());
        }
    }

    public static final boolean a(@NotNull HttpUrl httpUrl, @NotNull HttpUrl other) {
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.a(httpUrl.f26033d, other.f26033d) && httpUrl.f26034e == other.f26034e && Intrinsics.a(httpUrl.f26030a, other.f26030a)) {
            return true;
        }
        return false;
    }

    public static final int b(TimeUnit timeUnit) {
        boolean z10;
        boolean z11;
        Intrinsics.checkNotNullParameter("timeout", "name");
        boolean z12 = true;
        if (timeUnit != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            long millis = timeUnit.toMillis(30L);
            if (millis <= 2147483647L) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                if (millis == 0) {
                    z12 = false;
                }
                if (z12) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(Intrinsics.i(" too small.", "timeout").toString());
            }
            throw new IllegalArgumentException(Intrinsics.i(" too large.", "timeout").toString());
        }
        throw new IllegalStateException("unit == null".toString());
    }

    public static final void c(@NotNull Closeable closeable) {
        Intrinsics.checkNotNullParameter(closeable, "<this>");
        try {
            closeable.close();
        } catch (RuntimeException e10) {
            throw e10;
        } catch (Exception unused) {
        }
    }

    public static final void d(@NotNull Socket socket) {
        Intrinsics.checkNotNullParameter(socket, "<this>");
        try {
            socket.close();
        } catch (AssertionError e10) {
            throw e10;
        } catch (RuntimeException e11) {
            if (Intrinsics.a(e11.getMessage(), "bio == null")) {
            } else {
                throw e11;
            }
        } catch (Exception unused) {
        }
    }

    public static final int e(@NotNull String str, char c10, int i10, int i11) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        while (i10 < i11) {
            int i12 = i10 + 1;
            if (str.charAt(i10) == c10) {
                return i10;
            }
            i10 = i12;
        }
        return i11;
    }

    public static final int f(@NotNull String str, int i10, int i11, @NotNull String delimiters) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(delimiters, "delimiters");
        while (i10 < i11) {
            int i12 = i10 + 1;
            if (r.r(delimiters, str.charAt(i10))) {
                return i10;
            }
            i10 = i12;
        }
        return i11;
    }

    public static final boolean g(@NotNull d0 d0Var, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        try {
            return u(d0Var, 100, timeUnit);
        } catch (IOException unused) {
            return false;
        }
    }

    @NotNull
    public static final String h(@NotNull String format, @NotNull Object... args) {
        Intrinsics.checkNotNullParameter(format, "format");
        Intrinsics.checkNotNullParameter(args, "args");
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(args, args.length);
        String format2 = String.format(locale, format, Arrays.copyOf(copyOf, copyOf.length));
        Intrinsics.checkNotNullExpressionValue(format2, "format(locale, format, *args)");
        return format2;
    }

    public static final boolean i(@NotNull String[] strArr, String[] array, @NotNull Comparator<? super String> comparator) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        if (strArr.length == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 && array != null) {
            if (array.length == 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                int length = strArr.length;
                int i10 = 0;
                while (i10 < length) {
                    String str = strArr[i10];
                    i10++;
                    Intrinsics.checkNotNullParameter(array, "array");
                    Intrinsics.checkNotNullParameter(array, "array");
                    int i11 = 0;
                    while (true) {
                        if (i11 < array.length) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            int i12 = i11 + 1;
                            try {
                                if (comparator.compare(str, array[i11]) == 0) {
                                    return true;
                                }
                                i11 = i12;
                            } catch (ArrayIndexOutOfBoundsException e10) {
                                throw new NoSuchElementException(e10.getMessage());
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public static final long j(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "<this>");
        String a10 = response.f26132f.a(HttpHeaders.CONTENT_LENGTH);
        if (a10 != null) {
            Intrinsics.checkNotNullParameter(a10, "<this>");
            try {
                return Long.parseLong(a10);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    @SafeVarargs
    @NotNull
    public static final <T> List<T> k(@NotNull T... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Object[] objArr = (Object[]) elements.clone();
        List<T> unmodifiableList = Collections.unmodifiableList(p.e(Arrays.copyOf(objArr, objArr.length)));
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(listOf(*elements.clone()))");
        return unmodifiableList;
    }

    public static final int l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            char charAt = str.charAt(i10);
            if (Intrinsics.f(charAt, 31) > 0 && Intrinsics.f(charAt, ModuleDescriptor.MODULE_VERSION) < 0) {
                i10 = i11;
            } else {
                return i10;
            }
        }
        return -1;
    }

    public static final int m(int i10, int i11, @NotNull String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(str, "<this>");
        while (i10 < i11) {
            int i12 = i10 + 1;
            char charAt = str.charAt(i10);
            boolean z13 = false;
            if (charAt == '\t' || charAt == '\n') {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 || charAt == '\f') {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11 || charAt == '\r') {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12 || charAt == ' ') {
                z13 = true;
            }
            if (z13) {
                i10 = i12;
            } else {
                return i10;
            }
        }
        return i11;
    }

    public static final int n(int i10, int i11, @NotNull String str) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i12 = i11 - 1;
        if (i10 <= i12) {
            while (true) {
                int i13 = i12 - 1;
                char charAt = str.charAt(i12);
                boolean z13 = false;
                if (charAt == '\t' || charAt == '\n') {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 || charAt == '\f') {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 || charAt == '\r') {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (z12 || charAt == ' ') {
                    z13 = true;
                }
                if (z13) {
                    if (i12 == i10) {
                        break;
                    }
                    i12 = i13;
                } else {
                    return i12 + 1;
                }
            }
        }
        return i10;
    }

    @NotNull
    public static final String[] o(@NotNull String[] strArr, @NotNull String[] other, @NotNull Comparator<? super String> comparator) {
        Intrinsics.checkNotNullParameter(strArr, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        Intrinsics.checkNotNullParameter(comparator, "comparator");
        ArrayList arrayList = new ArrayList();
        int length = strArr.length;
        int i10 = 0;
        while (i10 < length) {
            String str = strArr[i10];
            i10++;
            int length2 = other.length;
            int i11 = 0;
            while (true) {
                if (i11 < length2) {
                    String str2 = other[i11];
                    i11++;
                    if (comparator.compare(str, str2) == 0) {
                        arrayList.add(str);
                        break;
                    }
                }
            }
        }
        Object[] array = arrayList.toArray(new String[0]);
        if (array != null) {
            return (String[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public static final boolean p(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (n.j(name, "Authorization", true) || n.j(name, "Cookie", true) || n.j(name, "Proxy-Authorization", true) || n.j(name, "Set-Cookie", true)) {
            return true;
        }
        return false;
    }

    public static final int q(char c10) {
        boolean z10;
        boolean z11;
        boolean z12 = true;
        if ('0' <= c10 && c10 < ':') {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            return c10 - '0';
        }
        char c11 = 'a';
        if ('a' <= c10 && c10 < 'g') {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            c11 = 'A';
            if ('A' > c10 || c10 >= 'G') {
                z12 = false;
            }
            if (!z12) {
                return -1;
            }
        }
        return (c10 - c11) + 10;
    }

    @NotNull
    public static final Charset r(@NotNull j jVar, @NotNull Charset charset) {
        Charset charset2;
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        Intrinsics.checkNotNullParameter(charset, "default");
        int j02 = jVar.j0(f26165d);
        if (j02 != -1) {
            if (j02 != 0) {
                if (j02 != 1) {
                    if (j02 != 2) {
                        if (j02 != 3) {
                            if (j02 == 4) {
                                Charsets.f21818a.getClass();
                                charset2 = Charsets.f21819b;
                                if (charset2 == null) {
                                    charset2 = Charset.forName("UTF-32LE");
                                    Intrinsics.checkNotNullExpressionValue(charset2, "forName(...)");
                                    Charsets.f21819b = charset2;
                                }
                            } else {
                                throw new AssertionError();
                            }
                        } else {
                            Charsets.f21818a.getClass();
                            charset2 = Charsets.f21820c;
                            if (charset2 == null) {
                                charset2 = Charset.forName("UTF-32BE");
                                Intrinsics.checkNotNullExpressionValue(charset2, "forName(...)");
                                Charsets.f21820c = charset2;
                            }
                        }
                        return charset2;
                    }
                    Charset UTF_16LE = StandardCharsets.UTF_16LE;
                    Intrinsics.checkNotNullExpressionValue(UTF_16LE, "UTF_16LE");
                    return UTF_16LE;
                }
                Charset UTF_16BE = StandardCharsets.UTF_16BE;
                Intrinsics.checkNotNullExpressionValue(UTF_16BE, "UTF_16BE");
                return UTF_16BE;
            }
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return UTF_8;
        }
        return charset;
    }

    public static final int s(@NotNull j jVar) {
        Intrinsics.checkNotNullParameter(jVar, "<this>");
        return (jVar.readByte() & 255) | ((jVar.readByte() & 255) << 16) | ((jVar.readByte() & 255) << 8);
    }

    public static final int t(@NotNull g gVar) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        int i10 = 0;
        while (!gVar.z() && gVar.m0(0L) == 61) {
            i10++;
            gVar.readByte();
        }
        return i10;
    }

    public static final boolean u(@NotNull d0 d0Var, int i10, @NotNull TimeUnit timeUnit) {
        long j10;
        Intrinsics.checkNotNullParameter(d0Var, "<this>");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        long nanoTime = System.nanoTime();
        if (d0Var.e().e()) {
            j10 = d0Var.e().c() - nanoTime;
        } else {
            j10 = Long.MAX_VALUE;
        }
        d0Var.e().d(Math.min(j10, timeUnit.toNanos(i10)) + nanoTime);
        try {
            g gVar = new g();
            while (d0Var.N(gVar, 8192L) != -1) {
                gVar.M();
            }
            if (j10 == Long.MAX_VALUE) {
                d0Var.e().a();
            } else {
                d0Var.e().d(nanoTime + j10);
            }
            return true;
        } catch (InterruptedIOException unused) {
            if (j10 == Long.MAX_VALUE) {
                d0Var.e().a();
            } else {
                d0Var.e().d(nanoTime + j10);
            }
            return false;
        } catch (Throwable th2) {
            if (j10 == Long.MAX_VALUE) {
                d0Var.e().a();
            } else {
                d0Var.e().d(nanoTime + j10);
            }
            throw th2;
        }
    }

    @NotNull
    public static final Headers v(@NotNull List<Header> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Headers.Builder builder = new Headers.Builder();
        for (Header header : list) {
            builder.c(header.f26406a.s(), header.f26407b.s());
        }
        return builder.d();
    }

    @NotNull
    public static final String w(@NotNull HttpUrl httpUrl, boolean z10) {
        Intrinsics.checkNotNullParameter(httpUrl, "<this>");
        boolean q10 = r.q(httpUrl.f26033d, ":", false);
        String str = httpUrl.f26033d;
        if (q10) {
            str = "[" + str + ']';
        }
        int i10 = httpUrl.f26034e;
        if (!z10) {
            HttpUrl.f26028k.getClass();
            if (i10 == HttpUrl.Companion.b(httpUrl.f26030a)) {
                return str;
            }
        }
        return str + ':' + i10;
    }

    @NotNull
    public static final <T> List<T> x(@NotNull List<? extends T> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<T> unmodifiableList = Collections.unmodifiableList(z.O(list));
        Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(toMutableList())");
        return unmodifiableList;
    }

    public static final int y(int i10, String str) {
        Long valueOf;
        if (str == null) {
            valueOf = null;
        } else {
            try {
                valueOf = Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                return i10;
            }
        }
        if (valueOf == null) {
            return i10;
        }
        long longValue = valueOf.longValue();
        if (longValue > 2147483647L) {
            return a.e.API_PRIORITY_OTHER;
        }
        if (longValue < 0) {
            return 0;
        }
        return (int) longValue;
    }

    @NotNull
    public static final String z(int i10, int i11, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int m4 = m(i10, i11, str);
        String substring = str.substring(m4, n(m4, i11, str));
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
