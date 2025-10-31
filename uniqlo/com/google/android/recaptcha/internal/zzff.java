package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.m;
import zr.o;
import zr.q;

/* compiled from: com.google.android.recaptcha:recaptcha@@18.5.1 */
/* loaded from: classes2.dex */
public final class zzff implements zzfe {

    @NotNull
    public static final zzff zza = new zzff();

    private zzff() {
    }

    private static final List zzc(Object obj) {
        List list;
        int i10 = 0;
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            int length = bArr.length;
            if (length != 0) {
                if (length != 1) {
                    Intrinsics.checkNotNullParameter(bArr, "<this>");
                    ArrayList arrayList = new ArrayList(bArr.length);
                    int length2 = bArr.length;
                    while (i10 < length2) {
                        arrayList.add(Byte.valueOf(bArr[i10]));
                        i10++;
                    }
                    return arrayList;
                }
                return o.b(Byte.valueOf(bArr[0]));
            }
            return b0.f39229a;
        }
        if (obj instanceof short[]) {
            short[] sArr = (short[]) obj;
            Intrinsics.checkNotNullParameter(sArr, "<this>");
            int length3 = sArr.length;
            if (length3 != 0) {
                if (length3 != 1) {
                    Intrinsics.checkNotNullParameter(sArr, "<this>");
                    ArrayList arrayList2 = new ArrayList(sArr.length);
                    int length4 = sArr.length;
                    while (i10 < length4) {
                        arrayList2.add(Short.valueOf(sArr[i10]));
                        i10++;
                    }
                    return arrayList2;
                }
                list = o.b(Short.valueOf(sArr[0]));
            } else {
                list = b0.f39229a;
            }
        } else if (obj instanceof int[]) {
            int[] iArr = (int[]) obj;
            Intrinsics.checkNotNullParameter(iArr, "<this>");
            int length5 = iArr.length;
            if (length5 != 0) {
                if (length5 != 1) {
                    Intrinsics.checkNotNullParameter(iArr, "<this>");
                    ArrayList arrayList3 = new ArrayList(iArr.length);
                    int length6 = iArr.length;
                    while (i10 < length6) {
                        arrayList3.add(Integer.valueOf(iArr[i10]));
                        i10++;
                    }
                    return arrayList3;
                }
                list = o.b(Integer.valueOf(iArr[0]));
            } else {
                list = b0.f39229a;
            }
        } else {
            if (obj instanceof long[]) {
                return m.l((long[]) obj);
            }
            if (obj instanceof float[]) {
                float[] fArr = (float[]) obj;
                Intrinsics.checkNotNullParameter(fArr, "<this>");
                int length7 = fArr.length;
                if (length7 != 0) {
                    if (length7 != 1) {
                        Intrinsics.checkNotNullParameter(fArr, "<this>");
                        ArrayList arrayList4 = new ArrayList(fArr.length);
                        int length8 = fArr.length;
                        while (i10 < length8) {
                            arrayList4.add(Float.valueOf(fArr[i10]));
                            i10++;
                        }
                        return arrayList4;
                    }
                    list = o.b(Float.valueOf(fArr[0]));
                } else {
                    list = b0.f39229a;
                }
            } else {
                if (!(obj instanceof double[])) {
                    return null;
                }
                double[] dArr = (double[]) obj;
                Intrinsics.checkNotNullParameter(dArr, "<this>");
                int length9 = dArr.length;
                if (length9 != 0) {
                    if (length9 != 1) {
                        Intrinsics.checkNotNullParameter(dArr, "<this>");
                        ArrayList arrayList5 = new ArrayList(dArr.length);
                        int length10 = dArr.length;
                        while (i10 < length10) {
                            arrayList5.add(Double.valueOf(dArr[i10]));
                            i10++;
                        }
                        return arrayList5;
                    }
                    return o.b(Double.valueOf(dArr[0]));
                }
                return b0.f39229a;
            }
        }
        return list;
    }

    @Override // com.google.android.recaptcha.internal.zzfe
    public final void zza(int i10, @NotNull zzek zzekVar, @NotNull zzrr... zzrrVarArr) {
        if (zzrrVarArr.length == 2) {
            Object zza2 = zzekVar.zzc().zza(zzrrVarArr[0]);
            if (true != (zza2 instanceof Object)) {
                zza2 = null;
            }
            if (zza2 != null) {
                Object zza3 = zzekVar.zzc().zza(zzrrVarArr[1]);
                if (true != (zza3 instanceof Object)) {
                    zza3 = null;
                }
                if (zza3 != null) {
                    zzekVar.zzc().zze(i10, zzb(zza2, zza3));
                    return;
                }
                throw new zzby(4, 5, null);
            }
            throw new zzby(4, 5, null);
        }
        throw new zzby(4, 3, null);
    }

    @NotNull
    public final Object zzb(@NotNull Object obj, @NotNull Object obj2) {
        List zzc = zzc(obj);
        List zzc2 = zzc(obj2);
        if (obj instanceof Number) {
            if (obj2 instanceof Number) {
                return Double.valueOf(Math.pow(((Number) obj).doubleValue(), ((Number) obj2).doubleValue()));
            }
            if (zzc2 != null) {
                ArrayList arrayList = new ArrayList(q.i(zzc2));
                Iterator it = zzc2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Double.valueOf(Math.pow(((Number) it.next()).doubleValue(), ((Number) obj).doubleValue())));
                }
                return arrayList.toArray(new Double[0]);
            }
        }
        if (zzc != null && (obj2 instanceof Number)) {
            ArrayList arrayList2 = new ArrayList(q.i(zzc));
            Iterator it2 = zzc.iterator();
            while (it2.hasNext()) {
                arrayList2.add(Double.valueOf(Math.pow(((Number) it2.next()).doubleValue(), ((Number) obj2).doubleValue())));
            }
            return arrayList2.toArray(new Double[0]);
        }
        if (zzc != null && zzc2 != null) {
            zzfd.zza(this, zzc.size(), zzc2.size());
            int size = zzc.size();
            Double[] dArr = new Double[size];
            for (int i10 = 0; i10 < size; i10++) {
                dArr[i10] = Double.valueOf(Math.pow(((Number) zzc.get(i10)).doubleValue(), ((Number) zzc2.get(i10)).doubleValue()));
            }
            return dArr;
        }
        throw new zzby(4, 5, null);
    }
}
