package nt;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mt.g;
import mt.u;
import mt.y;
import org.jetbrains.annotations.NotNull;

/* compiled from: Buffer.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final byte[] f25520a;

    static {
        Intrinsics.checkNotNullParameter("0123456789abcdef", "<this>");
        byte[] bytes = "0123456789abcdef".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        f25520a = bytes;
    }

    @NotNull
    public static final String a(@NotNull g gVar, long j10) {
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        if (j10 > 0) {
            long j11 = j10 - 1;
            if (gVar.m0(j11) == 13) {
                String H0 = gVar.H0(j11);
                gVar.skip(2L);
                return H0;
            }
        }
        String H02 = gVar.H0(j10);
        gVar.skip(1L);
        return H02;
    }

    public static final int b(@NotNull g gVar, @NotNull u options, boolean z10) {
        int i10;
        byte[] bArr;
        int i11;
        int i12;
        boolean z11;
        byte[] bArr2;
        int i13;
        y yVar;
        Intrinsics.checkNotNullParameter(gVar, "<this>");
        Intrinsics.checkNotNullParameter(options, "options");
        y yVar2 = gVar.f23740a;
        if (yVar2 == null) {
            if (z10) {
                return -2;
            }
            return -1;
        }
        int i14 = yVar2.f23777b;
        int i15 = yVar2.f23778c;
        int[] iArr = options.f23766c;
        byte[] bArr3 = yVar2.f23776a;
        y yVar3 = yVar2;
        int i16 = -1;
        int i17 = 0;
        loop0: while (true) {
            int i18 = i17 + 1;
            int i19 = iArr[i17];
            int i20 = i18 + 1;
            int i21 = iArr[i18];
            if (i21 != -1) {
                i16 = i21;
            }
            if (yVar3 == null) {
                break;
            }
            if (i19 < 0) {
                int i22 = (i19 * (-1)) + i20;
                while (true) {
                    int i23 = i14 + 1;
                    int i24 = i20 + 1;
                    if ((bArr3[i14] & 255) != iArr[i20]) {
                        return i16;
                    }
                    if (i24 == i22) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (i23 == i15) {
                        Intrinsics.c(yVar3);
                        y yVar4 = yVar3.f23781f;
                        Intrinsics.c(yVar4);
                        i13 = yVar4.f23777b;
                        int i25 = yVar4.f23778c;
                        bArr2 = yVar4.f23776a;
                        if (yVar4 == yVar2) {
                            if (!z11) {
                                break loop0;
                            }
                            i15 = i25;
                            yVar = null;
                        } else {
                            yVar = yVar4;
                            i15 = i25;
                        }
                    } else {
                        y yVar5 = yVar3;
                        bArr2 = bArr3;
                        i13 = i23;
                        yVar = yVar5;
                    }
                    if (z11) {
                        i10 = iArr[i24];
                        int i26 = i13;
                        i11 = i15;
                        i12 = i26;
                        byte[] bArr4 = bArr2;
                        yVar3 = yVar;
                        bArr = bArr4;
                        break;
                    }
                    i14 = i13;
                    bArr3 = bArr2;
                    i20 = i24;
                    yVar3 = yVar;
                }
            } else {
                int i27 = i14 + 1;
                int i28 = bArr3[i14] & 255;
                int i29 = i20 + i19;
                while (i20 != i29) {
                    if (i28 == iArr[i20]) {
                        i10 = iArr[i20 + i19];
                        if (i27 == i15) {
                            yVar3 = yVar3.f23781f;
                            Intrinsics.c(yVar3);
                            i12 = yVar3.f23777b;
                            i11 = yVar3.f23778c;
                            bArr = yVar3.f23776a;
                            if (yVar3 == yVar2) {
                                yVar3 = null;
                            }
                        } else {
                            bArr = bArr3;
                            i11 = i15;
                            i12 = i27;
                        }
                    } else {
                        i20++;
                    }
                }
                return i16;
            }
            if (i10 >= 0) {
                return i10;
            }
            byte[] bArr5 = bArr;
            i17 = -i10;
            i14 = i12;
            i15 = i11;
            bArr3 = bArr5;
        }
        if (z10) {
            return -2;
        }
        return i16;
    }
}
