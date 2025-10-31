package okhttp3;

import a2.p;
import fe.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import ms.b0;
import ns.a;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;
import zr.u;

/* compiled from: Headers.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, a {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final Companion f26025b = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String[] f26026a;

    /* compiled from: Headers.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final ArrayList f26027a = new ArrayList(20);

        @NotNull
        public final void a(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            Headers.f26025b.getClass();
            Companion.a(name);
            Companion.b(value, name);
            c(name, value);
        }

        @NotNull
        public final void b(@NotNull String line) {
            Intrinsics.checkNotNullParameter(line, "line");
            int w10 = r.w(line, ':', 1, false, 4);
            if (w10 != -1) {
                String substring = line.substring(0, w10);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                String substring2 = line.substring(w10 + 1);
                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                c(substring, substring2);
                return;
            }
            if (line.charAt(0) == ':') {
                String substring3 = line.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring3, "this as java.lang.String).substring(startIndex)");
                c("", substring3);
                return;
            }
            c("", line);
        }

        @NotNull
        public final void c(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            ArrayList arrayList = this.f26027a;
            arrayList.add(name);
            arrayList.add(r.S(value).toString());
        }

        @NotNull
        public final Headers d() {
            Object[] array = this.f26027a.toArray(new String[0]);
            if (array != null) {
                return new Headers((String[]) array);
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public final String e(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            ArrayList arrayList = this.f26027a;
            int size = arrayList.size() - 2;
            int m4 = b.m(size, 0, -2);
            if (m4 > size) {
                return null;
            }
            while (true) {
                int i10 = size - 2;
                if (n.j(name, (String) arrayList.get(size), true)) {
                    return (String) arrayList.get(size + 1);
                }
                if (size != m4) {
                    size = i10;
                } else {
                    return null;
                }
            }
        }

        @NotNull
        public final void f(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            int i10 = 0;
            while (true) {
                ArrayList arrayList = this.f26027a;
                if (i10 < arrayList.size()) {
                    if (n.j(name, (String) arrayList.get(i10), true)) {
                        arrayList.remove(i10);
                        arrayList.remove(i10);
                        i10 -= 2;
                    }
                    i10 += 2;
                } else {
                    return;
                }
            }
        }
    }

    /* compiled from: Headers.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static void a(String str) {
            boolean z10;
            boolean z11;
            if (str.length() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                int length = str.length();
                int i10 = 0;
                while (i10 < length) {
                    int i11 = i10 + 1;
                    char charAt = str.charAt(i10);
                    if ('!' <= charAt && charAt < 127) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        i10 = i11;
                    } else {
                        throw new IllegalArgumentException(Util.h("Unexpected char %#04x at %d in header name: %s", Integer.valueOf(charAt), Integer.valueOf(i10), str).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005b A[LOOP:0: B:2:0x0006->B:13:0x005b, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void b(String str, String str2) {
            boolean z10;
            String i10;
            boolean z11;
            int length = str.length();
            int i11 = 0;
            while (i11 < length) {
                int i12 = i11 + 1;
                char charAt = str.charAt(i11);
                if (charAt != '\t') {
                    if (' ' <= charAt && charAt < 127) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        z10 = false;
                        if (z10) {
                            String h = Util.h("Unexpected char %#04x at %d in %s value", Integer.valueOf(charAt), Integer.valueOf(i11), str2);
                            if (Util.p(str2)) {
                                i10 = "";
                            } else {
                                i10 = Intrinsics.i(str, ": ");
                            }
                            throw new IllegalArgumentException(Intrinsics.i(i10, h).toString());
                        }
                        i11 = i12;
                    }
                }
                z10 = true;
                if (z10) {
                }
            }
        }

        @NotNull
        public static Headers c(@NotNull String... namesAndValues) {
            boolean z10;
            boolean z11;
            Intrinsics.checkNotNullParameter(namesAndValues, "namesAndValues");
            int i10 = 0;
            if (namesAndValues.length % 2 == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                String[] strArr = (String[]) namesAndValues.clone();
                int length = strArr.length;
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i11 + 1;
                    String str = strArr[i11];
                    if (str != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        strArr[i11] = r.S(str).toString();
                        i11 = i12;
                    } else {
                        throw new IllegalArgumentException("Headers cannot be null".toString());
                    }
                }
                int m4 = b.m(0, strArr.length - 1, 2);
                if (m4 >= 0) {
                    while (true) {
                        int i13 = i10 + 2;
                        String str2 = strArr[i10];
                        String str3 = strArr[i10 + 1];
                        a(str2);
                        b(str3, str2);
                        if (i10 == m4) {
                            break;
                        }
                        i10 = i13;
                    }
                }
                return new Headers(strArr);
            }
            throw new IllegalArgumentException("Expected alternating header names and values".toString());
        }
    }

    public Headers(String[] strArr) {
        this.f26026a = strArr;
    }

    public final String a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        f26025b.getClass();
        String[] strArr = this.f26026a;
        int length = strArr.length - 2;
        int m4 = b.m(length, 0, -2);
        if (m4 <= length) {
            while (true) {
                int i10 = length - 2;
                if (n.j(name, strArr[length], true)) {
                    return strArr[length + 1];
                }
                if (length == m4) {
                    break;
                }
                length = i10;
            }
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof Headers) {
            if (Arrays.equals(this.f26026a, ((Headers) obj).f26026a)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final String h(int i10) {
        return this.f26026a[i10 * 2];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f26026a);
    }

    @Override // java.lang.Iterable
    @NotNull
    public final Iterator<Pair<? extends String, ? extends String>> iterator() {
        int length = this.f26026a.length / 2;
        Pair[] array = new Pair[length];
        for (int i10 = 0; i10 < length; i10++) {
            array[i10] = new Pair(h(i10), m(i10));
        }
        Intrinsics.checkNotNullParameter(array, "array");
        return new ms.a(array);
    }

    @NotNull
    public final Builder j() {
        Builder builder = new Builder();
        u.m(builder.f26027a, this.f26026a);
        return builder;
    }

    @NotNull
    public final TreeMap l() {
        Intrinsics.checkNotNullParameter(b0.f23703a, "<this>");
        Comparator CASE_INSENSITIVE_ORDER = String.CASE_INSENSITIVE_ORDER;
        Intrinsics.checkNotNullExpressionValue(CASE_INSENSITIVE_ORDER, "CASE_INSENSITIVE_ORDER");
        TreeMap treeMap = new TreeMap(CASE_INSENSITIVE_ORDER);
        int length = this.f26026a.length / 2;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            String h = h(i10);
            Locale locale = Locale.US;
            String k10 = p.k(locale, "US", h, locale, "this as java.lang.String).toLowerCase(locale)");
            List list = (List) treeMap.get(k10);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(k10, list);
            }
            list.add(m(i10));
            i10 = i11;
        }
        return treeMap;
    }

    @NotNull
    public final String m(int i10) {
        return this.f26026a[(i10 * 2) + 1];
    }

    @NotNull
    public final List<String> n(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int length = this.f26026a.length / 2;
        ArrayList arrayList = null;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (n.j(name, h(i10), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(m(i10));
            }
            i10 = i11;
        }
        if (arrayList != null) {
            List<String> unmodifiableList = Collections.unmodifiableList(arrayList);
            Intrinsics.checkNotNullExpressionValue(unmodifiableList, "{\n      Collections.unmodifiableList(result)\n    }");
            return unmodifiableList;
        }
        return zr.b0.f39229a;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int length = this.f26026a.length / 2;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            String h = h(i10);
            String m4 = m(i10);
            sb2.append(h);
            sb2.append(": ");
            if (Util.p(h)) {
                m4 = "██";
            }
            sb2.append(m4);
            sb2.append("\n");
            i10 = i11;
        }
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
        return sb3;
    }
}
