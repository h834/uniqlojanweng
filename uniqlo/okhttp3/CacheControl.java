package okhttp3;

import com.google.android.gms.common.api.a;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import kotlin.text.r;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: CacheControl.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CacheControl {

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public static final Companion f25928n = new Companion(0);

    /* renamed from: a, reason: collision with root package name */
    public final boolean f25929a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f25930b;

    /* renamed from: c, reason: collision with root package name */
    public final int f25931c;

    /* renamed from: d, reason: collision with root package name */
    public final int f25932d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f25933e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f25934f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f25935g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    public final int f25936i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f25937j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f25938k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f25939l;

    /* renamed from: m, reason: collision with root package name */
    public String f25940m;

    /* compiled from: CacheControl.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public boolean f25941a;

        /* renamed from: b, reason: collision with root package name */
        public int f25942b = -1;

        /* renamed from: c, reason: collision with root package name */
        public int f25943c = -1;

        /* renamed from: d, reason: collision with root package name */
        public final int f25944d = -1;

        /* renamed from: e, reason: collision with root package name */
        public boolean f25945e;

        @NotNull
        public final CacheControl a() {
            return new CacheControl(this.f25941a, false, this.f25942b, -1, false, false, false, this.f25943c, this.f25944d, this.f25945e, false, false, null);
        }

        @NotNull
        public final void b(int i10, @NotNull TimeUnit timeUnit) {
            boolean z10;
            int i11;
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            if (i10 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                long seconds = timeUnit.toSeconds(i10);
                if (seconds > 2147483647L) {
                    i11 = a.e.API_PRIORITY_OTHER;
                } else {
                    i11 = (int) seconds;
                }
                this.f25942b = i11;
                return;
            }
            throw new IllegalArgumentException(Intrinsics.i(Integer.valueOf(i10), "maxAge < 0: ").toString());
        }
    }

    /* compiled from: CacheControl.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static int a(int i10, String str, String str2) {
            int length = str.length();
            while (i10 < length) {
                int i11 = i10 + 1;
                if (r.r(str2, str.charAt(i10))) {
                    return i10;
                }
                i10 = i11;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x004b  */
        @NotNull
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static CacheControl b(@NotNull Headers headers) {
            String str;
            int i10;
            int i11;
            int i12;
            String str2;
            Headers headers2 = headers;
            Intrinsics.checkNotNullParameter(headers2, "headers");
            int length = headers2.f26026a.length / 2;
            boolean z10 = true;
            boolean z11 = true;
            int i13 = 0;
            String str3 = null;
            boolean z12 = false;
            boolean z13 = false;
            int i14 = -1;
            int i15 = -1;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            int i16 = -1;
            int i17 = -1;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            while (i13 < length) {
                int i18 = i13 + 1;
                String h = headers2.h(i13);
                String m4 = headers2.m(i13);
                if (n.j(h, "Cache-Control", z10)) {
                    if (str3 == null) {
                        str3 = m4;
                        i10 = 0;
                        while (i10 < m4.length()) {
                            int a10 = a(i10, m4, "=,;");
                            String substring = m4.substring(i10, a10);
                            Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                            String obj = r.S(substring).toString();
                            if (a10 != m4.length() && m4.charAt(a10) != ',' && m4.charAt(a10) != ';') {
                                int i19 = a10 + 1;
                                byte[] bArr = Util.f26162a;
                                Intrinsics.checkNotNullParameter(m4, "<this>");
                                int length2 = m4.length();
                                while (true) {
                                    if (i19 < length2) {
                                        int i20 = i19 + 1;
                                        int i21 = length2;
                                        char charAt = m4.charAt(i19);
                                        i11 = length;
                                        if (charAt != ' ' && charAt != '\t') {
                                            break;
                                        }
                                        i19 = i20;
                                        length2 = i21;
                                        length = i11;
                                    } else {
                                        i11 = length;
                                        i19 = m4.length();
                                        break;
                                    }
                                }
                                if (i19 < m4.length() && m4.charAt(i19) == '\"') {
                                    int i22 = i19 + 1;
                                    int w10 = r.w(m4, '\"', i22, false, 4);
                                    str2 = m4.substring(i22, w10);
                                    Intrinsics.checkNotNullExpressionValue(str2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    i12 = w10 + 1;
                                } else {
                                    i12 = a(i19, m4, ",;");
                                    String substring2 = m4.substring(i19, i12);
                                    Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
                                    str2 = r.S(substring2).toString();
                                }
                            } else {
                                i11 = length;
                                i12 = a10 + 1;
                                str2 = null;
                            }
                            if (n.j("no-cache", obj, true)) {
                                z12 = true;
                            } else if (n.j("no-store", obj, true)) {
                                z13 = true;
                            } else {
                                if (n.j("max-age", obj, true)) {
                                    i14 = Util.y(-1, str2);
                                } else if (n.j("s-maxage", obj, true)) {
                                    i15 = Util.y(-1, str2);
                                } else if (n.j("private", obj, true)) {
                                    z14 = true;
                                } else if (n.j("public", obj, true)) {
                                    z15 = true;
                                } else if (n.j("must-revalidate", obj, true)) {
                                    z16 = true;
                                } else if (n.j("max-stale", obj, true)) {
                                    i16 = Util.y(a.e.API_PRIORITY_OTHER, str2);
                                } else if (n.j("min-fresh", obj, true)) {
                                    i17 = Util.y(-1, str2);
                                } else if (n.j("only-if-cached", obj, true)) {
                                    z17 = true;
                                } else if (n.j("no-transform", obj, true)) {
                                    z18 = true;
                                } else if (n.j("immutable", obj, true)) {
                                    z19 = true;
                                }
                                i10 = i12;
                                z10 = true;
                                length = i11;
                            }
                            i10 = i12;
                            z10 = true;
                            length = i11;
                        }
                        headers2 = headers;
                        z10 = z10;
                        i13 = i18;
                        length = length;
                    }
                } else if (!n.j(h, "Pragma", z10)) {
                    headers2 = headers;
                    z10 = z10;
                    i13 = i18;
                    length = length;
                }
                z11 = false;
                i10 = 0;
                while (i10 < m4.length()) {
                }
                headers2 = headers;
                z10 = z10;
                i13 = i18;
                length = length;
            }
            if (!z11) {
                str = null;
            } else {
                str = str3;
            }
            return new CacheControl(z12, z13, i14, i15, z14, z15, z16, i16, i17, z17, z18, z19, str);
        }
    }

    static {
        Builder builder = new Builder();
        builder.f25941a = true;
        builder.a();
        Builder builder2 = new Builder();
        builder2.f25945e = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        int i10 = a.e.API_PRIORITY_OTHER;
        long seconds = timeUnit.toSeconds(a.e.API_PRIORITY_OTHER);
        if (seconds <= 2147483647L) {
            i10 = (int) seconds;
        }
        builder2.f25943c = i10;
        builder2.a();
    }

    public CacheControl(boolean z10, boolean z11, int i10, int i11, boolean z12, boolean z13, boolean z14, int i12, int i13, boolean z15, boolean z16, boolean z17, String str) {
        this.f25929a = z10;
        this.f25930b = z11;
        this.f25931c = i10;
        this.f25932d = i11;
        this.f25933e = z12;
        this.f25934f = z13;
        this.f25935g = z14;
        this.h = i12;
        this.f25936i = i13;
        this.f25937j = z15;
        this.f25938k = z16;
        this.f25939l = z17;
        this.f25940m = str;
    }

    @NotNull
    public final String toString() {
        boolean z10;
        String str = this.f25940m;
        if (str == null) {
            StringBuilder sb2 = new StringBuilder();
            if (this.f25929a) {
                sb2.append("no-cache, ");
            }
            if (this.f25930b) {
                sb2.append("no-store, ");
            }
            int i10 = this.f25931c;
            if (i10 != -1) {
                sb2.append("max-age=");
                sb2.append(i10);
                sb2.append(", ");
            }
            int i11 = this.f25932d;
            if (i11 != -1) {
                sb2.append("s-maxage=");
                sb2.append(i11);
                sb2.append(", ");
            }
            if (this.f25933e) {
                sb2.append("private, ");
            }
            if (this.f25934f) {
                sb2.append("public, ");
            }
            if (this.f25935g) {
                sb2.append("must-revalidate, ");
            }
            int i12 = this.h;
            if (i12 != -1) {
                sb2.append("max-stale=");
                sb2.append(i12);
                sb2.append(", ");
            }
            int i13 = this.f25936i;
            if (i13 != -1) {
                sb2.append("min-fresh=");
                sb2.append(i13);
                sb2.append(", ");
            }
            if (this.f25937j) {
                sb2.append("only-if-cached, ");
            }
            if (this.f25938k) {
                sb2.append("no-transform, ");
            }
            if (this.f25939l) {
                sb2.append("immutable, ");
            }
            if (sb2.length() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return "";
            }
            sb2.delete(sb2.length() - 2, sb2.length());
            String sb3 = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(sb3, "StringBuilder().apply(builderAction).toString()");
            this.f25940m = sb3;
            return sb3;
        }
        return str;
    }
}
