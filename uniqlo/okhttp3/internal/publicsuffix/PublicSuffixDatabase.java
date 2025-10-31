package okhttp3.internal.publicsuffix;

import aj.t;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import mt.p;
import mt.s;
import mt.x;
import okhttp3.internal.Util;
import okhttp3.internal.platform.Platform;
import org.jetbrains.annotations.NotNull;
import zr.o;
import zr.z;

/* compiled from: PublicSuffixDatabase.kt */
@Metadata
/* loaded from: classes2.dex */
public final class PublicSuffixDatabase {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final Companion f26615e = new Companion(0);

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public static final byte[] f26616f = {42};

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public static final List<String> f26617g = o.b("*");

    @NotNull
    public static final PublicSuffixDatabase h = new PublicSuffixDatabase();

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final AtomicBoolean f26618a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final CountDownLatch f26619b = new CountDownLatch(1);

    /* renamed from: c, reason: collision with root package name */
    public byte[] f26620c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f26621d;

    /* compiled from: PublicSuffixDatabase.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(int i10) {
            this();
        }

        public static final String a(Companion companion, byte[] bArr, byte[][] bArr2, int i10) {
            int i11;
            boolean z10;
            int i12;
            int i13;
            companion.getClass();
            int length = bArr.length;
            int i14 = 0;
            while (i14 < length) {
                int i15 = (i14 + length) / 2;
                while (i15 > -1 && bArr[i15] != 10) {
                    i15--;
                }
                int i16 = i15 + 1;
                int i17 = 1;
                while (true) {
                    i11 = i16 + i17;
                    if (bArr[i11] == 10) {
                        break;
                    }
                    i17++;
                }
                int i18 = i11 - i16;
                int i19 = i10;
                boolean z11 = false;
                int i20 = 0;
                int i21 = 0;
                while (true) {
                    if (z11) {
                        i12 = 46;
                        z10 = false;
                    } else {
                        byte b9 = bArr2[i19][i20];
                        byte[] bArr3 = Util.f26162a;
                        int i22 = b9 & 255;
                        z10 = z11;
                        i12 = i22;
                    }
                    byte b10 = bArr[i16 + i21];
                    byte[] bArr4 = Util.f26162a;
                    i13 = i12 - (b10 & 255);
                    if (i13 != 0) {
                        break;
                    }
                    i21++;
                    i20++;
                    if (i21 == i18) {
                        break;
                    }
                    if (bArr2[i19].length == i20) {
                        if (i19 == bArr2.length - 1) {
                            break;
                        }
                        i19++;
                        i20 = -1;
                        z11 = true;
                    } else {
                        z11 = z10;
                    }
                }
                if (i13 >= 0) {
                    if (i13 <= 0) {
                        int i23 = i18 - i21;
                        int length2 = bArr2[i19].length - i20;
                        int length3 = bArr2.length;
                        for (int i24 = i19 + 1; i24 < length3; i24++) {
                            length2 += bArr2[i24].length;
                        }
                        if (length2 >= i23) {
                            if (length2 <= i23) {
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                return new String(bArr, i16, i18, UTF_8);
                            }
                        }
                    }
                    i14 = i11 + 1;
                }
                length = i16 - 1;
            }
            return null;
        }
    }

    public static List c(String str) {
        int i10 = 0;
        List K = r.K(str, new char[]{'.'});
        if (Intrinsics.a(z.A(K), "")) {
            Intrinsics.checkNotNullParameter(K, "<this>");
            List list = K;
            int size = K.size() - 1;
            if (size >= 0) {
                i10 = size;
            }
            return z.I(list, i10);
        }
        return K;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x00eb, code lost:
    
        kotlin.jvm.internal.Intrinsics.k("publicSuffixExceptionListBytes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x00f0, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00f1, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00cf, code lost:
    
        kotlin.jvm.internal.Intrinsics.k("publicSuffixListBytes");
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00d2, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x00d3, code lost:
    
        r10 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r1 != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0040, code lost:
    
        java.lang.Thread.currentThread().interrupt();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x003e, code lost:
    
        if (r1 == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ad, code lost:
    
        if (r1 <= 1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00af, code lost:
    
        r8 = (byte[][]) r4.clone();
        r9 = r8.length - 1;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b8, code lost:
    
        if (r10 >= r9) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00ba, code lost:
    
        r11 = r10 + 1;
        r8[r10] = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f26616f;
        r12 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f26615e;
        r13 = r14.f26620c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c4, code lost:
    
        if (r13 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c6, code lost:
    
        r10 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.Companion.a(r12, r13, r8, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ca, code lost:
    
        if (r10 == null) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00cd, code lost:
    
        r10 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d4, code lost:
    
        if (r10 == null) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d6, code lost:
    
        r1 = r1 - 1;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d8, code lost:
    
        if (r7 >= r1) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00da, code lost:
    
        r8 = r7 + 1;
        r9 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f26615e;
        r11 = r14.f26621d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e0, code lost:
    
        if (r11 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00e2, code lost:
    
        r7 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.Companion.a(r9, r11, r4, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e6, code lost:
    
        if (r7 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e9, code lost:
    
        r7 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f4, code lost:
    
        if (r7 == null) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f6, code lost:
    
        r1 = kotlin.text.r.K(kotlin.jvm.internal.Intrinsics.i(r7, "!"), new char[]{'.'});
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0141, code lost:
    
        if (r0.size() != r1.size()) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x014d, code lost:
    
        if (r1.get(0).charAt(0) == '!') goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x014f, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x015a, code lost:
    
        if (r1.get(0).charAt(0) != '!') goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x015c, code lost:
    
        r0 = r0.size();
        r1 = r1.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016e, code lost:
    
        r0 = r0 - r1;
        r15 = zr.z.o(c(r15));
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, "<this>");
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x017e, code lost:
    
        if (r0 < 0) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0180, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0183, code lost:
    
        if (r4 == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0185, code lost:
    
        if (r0 != 0) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018a, code lost:
    
        if ((r15 instanceof us.c) == false) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x018c, code lost:
    
        r15 = ((us.c) r15).a(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0193, code lost:
    
        r15 = new us.b(r15, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0199, code lost:
    
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(".", "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("", "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("", "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("...", "truncated");
        r11 = new java.lang.StringBuilder();
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, "<this>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, "buffer");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(".", "separator");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("", "prefix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("", "postfix");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter("...", "truncated");
        r11.append((java.lang.CharSequence) "");
        r15 = r15.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r15.hasNext() == false) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r1 = r15.next();
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e1, code lost:
    
        if (r2 <= 1) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01e3, code lost:
    
        r11.append((java.lang.CharSequence) ".");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01e6, code lost:
    
        kotlin.text.e.a(r11, r1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01ea, code lost:
    
        r11.append((java.lang.CharSequence) "");
        r15 = r11.toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r15, "toString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f6, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0208, code lost:
    
        throw new java.lang.IllegalArgumentException(androidx.activity.b.c("Requested element count ", r0, " is less than zero.").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0182, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0165, code lost:
    
        r0 = r0.size();
        r1 = r1.size() + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0105, code lost:
    
        if (r5 != null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0107, code lost:
    
        if (r10 != null) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0109, code lost:
    
        r1 = okhttp3.internal.publicsuffix.PublicSuffixDatabase.f26617g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x010c, code lost:
    
        if (r5 != null) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010e, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0118, code lost:
    
        if (r4 != null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x011a, code lost:
    
        r4 = zr.b0.f39229a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x011c, code lost:
    
        if (r10 != null) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x011e, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0128, code lost:
    
        if (r1 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x012a, code lost:
    
        r1 = zr.b0.f39229a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0134, code lost:
    
        if (r4.size() <= r1.size()) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0136, code lost:
    
        r1 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0120, code lost:
    
        r1 = kotlin.text.r.K(r10, new char[]{'.'});
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0110, code lost:
    
        r4 = kotlin.text.r.K(r5, new char[]{'.'});
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(@NotNull String domain) {
        boolean z10;
        String str;
        Intrinsics.checkNotNullParameter(domain, "domain");
        String unicodeDomain = IDN.toUnicode(domain);
        Intrinsics.checkNotNullExpressionValue(unicodeDomain, "unicodeDomain");
        List c10 = c(unicodeDomain);
        int i10 = 0;
        if (!this.f26618a.get() && this.f26618a.compareAndSet(false, true)) {
            boolean z11 = false;
            while (true) {
                try {
                    try {
                        b();
                        break;
                    } catch (InterruptedIOException unused) {
                        Thread.interrupted();
                        z11 = true;
                    } catch (IOException e10) {
                        Platform.f26585a.getClass();
                        Platform.f26586b.getClass();
                        Platform.i(5, "Failed to read public suffix list", e10);
                    }
                } catch (Throwable th2) {
                    if (z11) {
                        Thread.currentThread().interrupt();
                    }
                    throw th2;
                }
            }
        } else {
            try {
                this.f26619b.await();
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
            }
        }
        if (this.f26620c != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int size = c10.size();
            byte[][] bArr = new byte[size];
            for (int i11 = 0; i11 < size; i11++) {
                String str2 = (String) c10.get(i11);
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                byte[] bytes = str2.getBytes(UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
                bArr[i11] = bytes;
            }
            int i12 = 0;
            while (true) {
                if (i12 < size) {
                    int i13 = i12 + 1;
                    Companion companion = f26615e;
                    byte[] bArr2 = this.f26620c;
                    if (bArr2 != null) {
                        str = Companion.a(companion, bArr2, bArr, i12);
                        if (str != null) {
                            break;
                        }
                        i12 = i13;
                    } else {
                        Intrinsics.k("publicSuffixListBytes");
                        throw null;
                    }
                } else {
                    str = null;
                    break;
                }
            }
        } else {
            throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.".toString());
        }
    }

    public final void b() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        x b9 = s.b(new p(s.g(resourceAsStream)));
        try {
            long readInt = b9.readInt();
            b9.x0(readInt);
            byte[] t02 = b9.f23773b.t0(readInt);
            long readInt2 = b9.readInt();
            b9.x0(readInt2);
            byte[] t03 = b9.f23773b.t0(readInt2);
            Unit unit = Unit.f21786a;
            t.F(b9, null);
            synchronized (this) {
                this.f26620c = t02;
                this.f26621d = t03;
            }
            this.f26619b.countDown();
        } finally {
        }
    }
}
