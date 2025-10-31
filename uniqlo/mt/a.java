package mt;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mt.k;
import org.jetbrains.annotations.NotNull;

/* compiled from: Base64.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final byte[] f23719a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final byte[] f23720b;

    static {
        k kVar = k.f23745d;
        f23719a = k.a.c("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").f23746a;
        f23720b = k.a.c("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").f23746a;
    }

    @NotNull
    public static final String a(@NotNull byte[] bArr, @NotNull byte[] map) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            int i12 = i10 + 1;
            byte b9 = bArr[i10];
            int i13 = i12 + 1;
            byte b10 = bArr[i12];
            int i14 = i13 + 1;
            byte b11 = bArr[i13];
            int i15 = i11 + 1;
            bArr2[i11] = map[(b9 & 255) >> 2];
            int i16 = i15 + 1;
            bArr2[i15] = map[((b9 & 3) << 4) | ((b10 & 255) >> 4)];
            int i17 = i16 + 1;
            bArr2[i16] = map[((b10 & 15) << 2) | ((b11 & 255) >> 6)];
            i11 = i17 + 1;
            bArr2[i17] = map[b11 & 63];
            i10 = i14;
        }
        int length2 = bArr.length - length;
        if (length2 != 1) {
            if (length2 == 2) {
                int i18 = i10 + 1;
                byte b12 = bArr[i10];
                byte b13 = bArr[i18];
                int i19 = i11 + 1;
                bArr2[i11] = map[(b12 & 255) >> 2];
                int i20 = i19 + 1;
                bArr2[i19] = map[((b12 & 3) << 4) | ((b13 & 255) >> 4)];
                bArr2[i20] = map[(b13 & 15) << 2];
                bArr2[i20 + 1] = 61;
            }
        } else {
            byte b14 = bArr[i10];
            int i21 = i11 + 1;
            bArr2[i11] = map[(b14 & 255) >> 2];
            int i22 = i21 + 1;
            bArr2[i21] = map[(b14 & 3) << 4];
            bArr2[i22] = 61;
            bArr2[i22 + 1] = 61;
        }
        Intrinsics.checkNotNullParameter(bArr2, "<this>");
        return new String(bArr2, Charsets.UTF_8);
    }
}
