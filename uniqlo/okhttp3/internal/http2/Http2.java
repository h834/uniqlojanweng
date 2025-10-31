package okhttp3.internal.http2;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.n;
import mt.k;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

/* compiled from: Http2.kt */
@Metadata
/* loaded from: classes2.dex */
public final class Http2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Http2 f26427a = new Http2();

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final k f26428b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final String[] f26429c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final String[] f26430d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final String[] f26431e;

    static {
        k kVar = k.f23745d;
        f26428b = k.a.c("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
        f26429c = new String[]{"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
        f26430d = new String[64];
        String[] strArr = new String[256];
        int i10 = 0;
        for (int i11 = 0; i11 < 256; i11++) {
            String binaryString = Integer.toBinaryString(i11);
            Intrinsics.checkNotNullExpressionValue(binaryString, "toBinaryString(it)");
            strArr[i11] = n.m(Util.h("%8s", binaryString), ' ', '0');
        }
        f26431e = strArr;
        String[] strArr2 = f26430d;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        strArr2[9] = Intrinsics.i("|PADDED", "END_STREAM");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        int i12 = 0;
        while (i12 < 3) {
            int i13 = iArr2[i12];
            i12++;
            int i14 = iArr[0];
            String[] strArr3 = f26430d;
            int i15 = i14 | i13;
            StringBuilder sb2 = new StringBuilder();
            sb2.append((Object) strArr3[i14]);
            sb2.append('|');
            sb2.append((Object) strArr3[i13]);
            strArr3[i15] = sb2.toString();
            strArr3[i15 | 8] = ((Object) strArr3[i14]) + '|' + ((Object) strArr3[i13]) + "|PADDED";
        }
        int length = f26430d.length;
        while (i10 < length) {
            int i16 = i10 + 1;
            String[] strArr4 = f26430d;
            if (strArr4[i10] == null) {
                strArr4[i10] = f26431e[i10];
            }
            i10 = i16;
        }
    }

    private Http2() {
    }

    @NotNull
    public static String a(boolean z10, int i10, int i11, int i12, int i13) {
        String h;
        String str;
        String str2;
        String str3;
        String[] strArr = f26429c;
        if (i12 < strArr.length) {
            h = strArr[i12];
        } else {
            h = Util.h("0x%02x", Integer.valueOf(i12));
        }
        if (i13 == 0) {
            str = "";
        } else {
            String[] strArr2 = f26431e;
            if (i12 != 2 && i12 != 3) {
                if (i12 != 4 && i12 != 6) {
                    if (i12 != 7 && i12 != 8) {
                        String[] strArr3 = f26430d;
                        if (i13 < strArr3.length) {
                            str2 = strArr3[i13];
                            Intrinsics.c(str2);
                        } else {
                            str2 = strArr2[i13];
                        }
                        if (i12 == 5 && (i13 & 4) != 0) {
                            str = n.n(str2, "HEADERS", "PUSH_PROMISE");
                        } else if (i12 == 0 && (i13 & 32) != 0) {
                            str = n.n(str2, "PRIORITY", "COMPRESSED");
                        } else {
                            str = str2;
                        }
                    }
                } else if (i13 == 1) {
                    str = "ACK";
                } else {
                    str = strArr2[i13];
                }
            }
            str = strArr2[i13];
        }
        if (z10) {
            str3 = "<<";
        } else {
            str3 = ">>";
        }
        return Util.h("%s 0x%08x %5d %-13s %s", str3, Integer.valueOf(i10), Integer.valueOf(i11), h, str);
    }
}
