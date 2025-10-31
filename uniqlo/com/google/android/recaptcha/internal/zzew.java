package com.google.android.recaptcha.internal;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import zr.m;
import zr.z;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzew implements zzfe {

    @NotNull
    public static final zzew zza = new zzew();

    private zzew() {
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        String z10;
        String str;
        if (zzrrVarArr.length == 1) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                if (zza2 instanceof int[]) {
                    int[] iArr = (int[]) zza2;
                    Intrinsics.checkNotNullParameter(iArr, "<this>");
                    Intrinsics.checkNotNullParameter(",", "separator");
                    Intrinsics.checkNotNullParameter("[", "prefix");
                    Intrinsics.checkNotNullParameter("]", "postfix");
                    Intrinsics.checkNotNullParameter("...", "truncated");
                    StringBuilder buffer = new StringBuilder();
                    Intrinsics.checkNotNullParameter(iArr, "<this>");
                    Intrinsics.checkNotNullParameter(buffer, "buffer");
                    Intrinsics.checkNotNullParameter(",", "separator");
                    Intrinsics.checkNotNullParameter("[", "prefix");
                    Intrinsics.checkNotNullParameter("]", "postfix");
                    Intrinsics.checkNotNullParameter("...", "truncated");
                    buffer.append((CharSequence) "[");
                    int length = iArr.length;
                    int i11 = 0;
                    int i12 = 0;
                    while (i11 < length) {
                        int i13 = iArr[i11];
                        int i14 = i12 + 1;
                        if (i14 > 1) {
                            buffer.append((CharSequence) ",");
                        }
                        buffer.append((CharSequence) String.valueOf(i13));
                        i11++;
                        i12 = i14;
                    }
                    buffer.append((CharSequence) "]");
                    z10 = buffer.toString();
                    Intrinsics.checkNotNullExpressionValue(z10, "toString(...)");
                } else {
                    if (zza2 instanceof byte[]) {
                        str = new String((byte[]) zza2, Charsets.UTF_8);
                    } else if (zza2 instanceof long[]) {
                        long[] jArr = (long[]) zza2;
                        Intrinsics.checkNotNullParameter(jArr, "<this>");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        StringBuilder buffer2 = new StringBuilder();
                        Intrinsics.checkNotNullParameter(jArr, "<this>");
                        Intrinsics.checkNotNullParameter(buffer2, "buffer");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        buffer2.append((CharSequence) "[");
                        int length2 = jArr.length;
                        int i15 = 0;
                        int i16 = 0;
                        while (i15 < length2) {
                            long j10 = jArr[i15];
                            int i17 = i16 + 1;
                            if (i17 > 1) {
                                buffer2.append((CharSequence) ",");
                            }
                            buffer2.append((CharSequence) String.valueOf(j10));
                            i15++;
                            i16 = i17;
                        }
                        buffer2.append((CharSequence) "]");
                        z10 = buffer2.toString();
                        Intrinsics.checkNotNullExpressionValue(z10, "toString(...)");
                    } else if (zza2 instanceof short[]) {
                        short[] sArr = (short[]) zza2;
                        Intrinsics.checkNotNullParameter(sArr, "<this>");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        StringBuilder buffer3 = new StringBuilder();
                        Intrinsics.checkNotNullParameter(sArr, "<this>");
                        Intrinsics.checkNotNullParameter(buffer3, "buffer");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        buffer3.append((CharSequence) "[");
                        int length3 = sArr.length;
                        int i18 = 0;
                        int i19 = 0;
                        while (i18 < length3) {
                            short s10 = sArr[i18];
                            int i20 = i19 + 1;
                            if (i20 > 1) {
                                buffer3.append((CharSequence) ",");
                            }
                            buffer3.append((CharSequence) String.valueOf((int) s10));
                            i18++;
                            i19 = i20;
                        }
                        buffer3.append((CharSequence) "]");
                        z10 = buffer3.toString();
                        Intrinsics.checkNotNullExpressionValue(z10, "toString(...)");
                    } else if (zza2 instanceof float[]) {
                        float[] fArr = (float[]) zza2;
                        Intrinsics.checkNotNullParameter(fArr, "<this>");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        StringBuilder buffer4 = new StringBuilder();
                        Intrinsics.checkNotNullParameter(fArr, "<this>");
                        Intrinsics.checkNotNullParameter(buffer4, "buffer");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        buffer4.append((CharSequence) "[");
                        int length4 = fArr.length;
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < length4) {
                            float f10 = fArr[i21];
                            int i23 = i22 + 1;
                            if (i23 > 1) {
                                buffer4.append((CharSequence) ",");
                            }
                            buffer4.append((CharSequence) String.valueOf(f10));
                            i21++;
                            i22 = i23;
                        }
                        buffer4.append((CharSequence) "]");
                        z10 = buffer4.toString();
                        Intrinsics.checkNotNullExpressionValue(z10, "toString(...)");
                    } else if (zza2 instanceof double[]) {
                        double[] dArr = (double[]) zza2;
                        Intrinsics.checkNotNullParameter(dArr, "<this>");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        StringBuilder buffer5 = new StringBuilder();
                        Intrinsics.checkNotNullParameter(dArr, "<this>");
                        Intrinsics.checkNotNullParameter(buffer5, "buffer");
                        Intrinsics.checkNotNullParameter(",", "separator");
                        Intrinsics.checkNotNullParameter("[", "prefix");
                        Intrinsics.checkNotNullParameter("]", "postfix");
                        Intrinsics.checkNotNullParameter("...", "truncated");
                        buffer5.append((CharSequence) "[");
                        int length5 = dArr.length;
                        int i24 = 0;
                        int i25 = 0;
                        while (i24 < length5) {
                            double d5 = dArr[i24];
                            int i26 = i25 + 1;
                            if (i26 > 1) {
                                buffer5.append((CharSequence) ",");
                            }
                            buffer5.append((CharSequence) String.valueOf(d5));
                            i24++;
                            i25 = i26;
                        }
                        buffer5.append((CharSequence) "]");
                        z10 = buffer5.toString();
                        Intrinsics.checkNotNullExpressionValue(z10, "toString(...)");
                    } else if (zza2 instanceof char[]) {
                        str = new String((char[]) zza2);
                    } else if (zza2 instanceof Object[]) {
                        z10 = m.j((Object[]) zza2, ",", "[", "]", 56);
                    } else if (zza2 instanceof Collection) {
                        z10 = z.z((Iterable) zza2, ",", "[", "]", null, 56);
                    } else {
                        throw new zzby(4, 5, null);
                    }
                    z10 = str;
                }
                zzekVar.zzc().zze(i10, z10);
                return;
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }
}
