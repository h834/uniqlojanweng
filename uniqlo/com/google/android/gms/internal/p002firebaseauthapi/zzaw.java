package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes.dex */
public final class zzaw<K, V> extends zzap<K, V> {
    private static final zzap<Object, Object> zza = new zzaw(null, new Object[0], 0);
    private final transient Object zzb;
    private final transient Object[] zzc;
    private final transient int zzd;

    private zzaw(Object obj, Object[] objArr, int i10) {
        this.zzb = obj;
        this.zzc = objArr;
        this.zzd = i10;
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x009e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x009f A[RETURN] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzap, java.util.Map
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final V get(Object obj) {
        V v4;
        Object obj2 = this.zzb;
        Object[] objArr = this.zzc;
        int i10 = this.zzd;
        if (obj != null) {
            if (i10 == 1) {
                Object obj3 = objArr[0];
                Objects.requireNonNull(obj3);
                if (obj3.equals(obj)) {
                    v4 = (V) objArr[1];
                    Objects.requireNonNull(v4);
                }
            } else if (obj2 != null) {
                if (obj2 instanceof byte[]) {
                    byte[] bArr = (byte[]) obj2;
                    int length = bArr.length - 1;
                    int zza2 = zzah.zza(obj.hashCode());
                    while (true) {
                        int i11 = zza2 & length;
                        int i12 = bArr[i11] & 255;
                        if (i12 == 255) {
                            break;
                        }
                        if (obj.equals(objArr[i12])) {
                            v4 = (V) objArr[i12 ^ 1];
                            break;
                        }
                        zza2 = i11 + 1;
                    }
                } else if (obj2 instanceof short[]) {
                    short[] sArr = (short[]) obj2;
                    int length2 = sArr.length - 1;
                    int zza3 = zzah.zza(obj.hashCode());
                    while (true) {
                        int i13 = zza3 & length2;
                        int i14 = sArr[i13] & 65535;
                        if (i14 == 65535) {
                            break;
                        }
                        if (obj.equals(objArr[i14])) {
                            v4 = (V) objArr[i14 ^ 1];
                            break;
                        }
                        zza3 = i13 + 1;
                    }
                } else {
                    int[] iArr = (int[]) obj2;
                    int length3 = iArr.length - 1;
                    int zza4 = zzah.zza(obj.hashCode());
                    while (true) {
                        int i15 = zza4 & length3;
                        int i16 = iArr[i15];
                        if (i16 == -1) {
                            break;
                        }
                        if (obj.equals(objArr[i16])) {
                            v4 = (V) objArr[i16 ^ 1];
                            break;
                        }
                        zza4 = i15 + 1;
                    }
                }
            }
            if (v4 != null) {
                return null;
            }
            return v4;
        }
        v4 = null;
        if (v4 != null) {
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzap
    public final zzak<V> zza() {
        return new zzba(this.zzc, 1, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzap
    public final zzau<Map.Entry<K, V>> zzb() {
        return new zzav(this, this.zzc, 0, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzap
    public final zzau<K> zzc() {
        return new zzax(this, new zzba(this.zzc, 0, this.zzd));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzap
    public final boolean zzd() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [int[]] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    public static <K, V> zzaw<K, V> zza(int i10, Object[] objArr, zzas<K, V> zzasVar) {
        int i11;
        short[] sArr;
        char c10;
        char c11;
        int i12 = i10;
        Object[] objArr2 = objArr;
        if (i12 == 0) {
            return (zzaw) zza;
        }
        Object obj = null;
        int i13 = 1;
        if (i12 == 1) {
            Object obj2 = objArr2[0];
            Objects.requireNonNull(obj2);
            Object obj3 = objArr2[1];
            Objects.requireNonNull(obj3);
            zzai.zza(obj2, obj3);
            return new zzaw<>(null, objArr2, 1);
        }
        zzy.zzb(i12, objArr2.length >> 1);
        int max = Math.max(i12, 2);
        if (max < 751619276) {
            i11 = Integer.highestOneBit(max - 1) << 1;
            while (i11 * 0.7d < max) {
                i11 <<= 1;
            }
        } else {
            i11 = 1073741824;
            if (!(max < 1073741824)) {
                throw new IllegalArgumentException("collection too large");
            }
        }
        if (i12 == 1) {
            Object obj4 = objArr2[0];
            Objects.requireNonNull(obj4);
            Object obj5 = objArr2[1];
            Objects.requireNonNull(obj5);
            zzai.zza(obj4, obj5);
            c10 = 1;
            c11 = 2;
        } else {
            int i14 = i11 - 1;
            char c12 = 65535;
            if (i11 <= 128) {
                byte[] bArr = new byte[i11];
                Arrays.fill(bArr, (byte) -1);
                int i15 = 0;
                int i16 = 0;
                while (i15 < i12) {
                    int i17 = i15 * 2;
                    int i18 = i16 * 2;
                    Object obj6 = objArr2[i17];
                    Objects.requireNonNull(obj6);
                    Object obj7 = objArr2[i17 ^ i13];
                    Objects.requireNonNull(obj7);
                    zzai.zza(obj6, obj7);
                    int zza2 = zzah.zza(obj6.hashCode());
                    while (true) {
                        int i19 = zza2 & i14;
                        int i20 = bArr[i19] & 255;
                        if (i20 == 255) {
                            bArr[i19] = (byte) i18;
                            if (i16 < i15) {
                                objArr2[i18] = obj6;
                                objArr2[i18 ^ 1] = obj7;
                            }
                            i16++;
                        } else {
                            if (obj6.equals(objArr2[i20])) {
                                int i21 = i20 ^ 1;
                                Object obj8 = objArr2[i21];
                                Objects.requireNonNull(obj8);
                                obj = new zzar(obj6, obj7, obj8);
                                objArr2[i21] = obj7;
                                break;
                            }
                            zza2 = i19 + 1;
                        }
                    }
                    i15++;
                    i13 = 1;
                }
                if (i16 == i12) {
                    obj = bArr;
                    c11 = 2;
                    c10 = 1;
                } else {
                    obj = new Object[]{bArr, Integer.valueOf(i16), obj};
                    c11 = 2;
                    c10 = 1;
                }
            } else {
                if (i11 <= 32768) {
                    sArr = new short[i11];
                    Arrays.fill(sArr, (short) -1);
                    int i22 = 0;
                    for (int i23 = 0; i23 < i12; i23++) {
                        int i24 = i23 * 2;
                        int i25 = i22 * 2;
                        Object obj9 = objArr2[i24];
                        Objects.requireNonNull(obj9);
                        Object obj10 = objArr2[i24 ^ 1];
                        Objects.requireNonNull(obj10);
                        zzai.zza(obj9, obj10);
                        int zza3 = zzah.zza(obj9.hashCode());
                        while (true) {
                            int i26 = zza3 & i14;
                            int i27 = sArr[i26] & 65535;
                            if (i27 == 65535) {
                                sArr[i26] = (short) i25;
                                if (i22 < i23) {
                                    objArr2[i25] = obj9;
                                    objArr2[i25 ^ 1] = obj10;
                                }
                                i22++;
                            } else {
                                if (obj9.equals(objArr2[i27])) {
                                    int i28 = i27 ^ 1;
                                    Object obj11 = objArr2[i28];
                                    Objects.requireNonNull(obj11);
                                    obj = new zzar(obj9, obj10, obj11);
                                    objArr2[i28] = obj10;
                                    break;
                                }
                                zza3 = i26 + 1;
                            }
                        }
                    }
                    if (i22 != i12) {
                        c11 = 2;
                        obj = new Object[]{sArr, Integer.valueOf(i22), obj};
                        c10 = 1;
                    }
                } else {
                    sArr = new int[i11];
                    Arrays.fill((int[]) sArr, -1);
                    int i29 = 0;
                    int i30 = 0;
                    while (i29 < i12) {
                        int i31 = i29 * 2;
                        int i32 = i30 * 2;
                        Object obj12 = objArr2[i31];
                        Objects.requireNonNull(obj12);
                        Object obj13 = objArr2[i31 ^ 1];
                        Objects.requireNonNull(obj13);
                        zzai.zza(obj12, obj13);
                        int zza4 = zzah.zza(obj12.hashCode());
                        while (true) {
                            int i33 = zza4 & i14;
                            ?? r15 = sArr[i33];
                            if (r15 == c12) {
                                sArr[i33] = i32;
                                if (i30 < i29) {
                                    objArr2[i32] = obj12;
                                    objArr2[i32 ^ 1] = obj13;
                                }
                                i30++;
                            } else {
                                if (obj12.equals(objArr2[r15])) {
                                    int i34 = r15 ^ 1;
                                    Object obj14 = objArr2[i34];
                                    Objects.requireNonNull(obj14);
                                    obj = new zzar(obj12, obj13, obj14);
                                    objArr2[i34] = obj13;
                                    break;
                                }
                                zza4 = i33 + 1;
                                c12 = 65535;
                            }
                        }
                        i29++;
                        c12 = 65535;
                    }
                    if (i30 != i12) {
                        c10 = 1;
                        c11 = 2;
                        obj = new Object[]{sArr, Integer.valueOf(i30), obj};
                    }
                }
                obj = sArr;
                c11 = 2;
                c10 = 1;
            }
        }
        boolean z10 = obj instanceof Object[];
        Object obj15 = obj;
        if (z10) {
            Object[] objArr3 = (Object[]) obj;
            zzar zzarVar = (zzar) objArr3[c11];
            if (zzasVar != null) {
                zzasVar.zza = zzarVar;
                Object obj16 = objArr3[0];
                int intValue = ((Integer) objArr3[c10]).intValue();
                objArr2 = Arrays.copyOf(objArr2, intValue << 1);
                obj15 = obj16;
                i12 = intValue;
            } else {
                throw zzarVar.zza();
            }
        }
        return new zzaw<>(obj15, objArr2, i12);
    }
}
