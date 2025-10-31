package hi;

import com.google.zxing.ChecksumException;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: Code128Reader.java */
/* loaded from: classes2.dex */
public final class c extends q {

    /* renamed from: a, reason: collision with root package name */
    public static final int[][] f15855a = {new int[]{2, 1, 2, 2, 2, 2}, new int[]{2, 2, 2, 1, 2, 2}, new int[]{2, 2, 2, 2, 2, 1}, new int[]{1, 2, 1, 2, 2, 3}, new int[]{1, 2, 1, 3, 2, 2}, new int[]{1, 3, 1, 2, 2, 2}, new int[]{1, 2, 2, 2, 1, 3}, new int[]{1, 2, 2, 3, 1, 2}, new int[]{1, 3, 2, 2, 1, 2}, new int[]{2, 2, 1, 2, 1, 3}, new int[]{2, 2, 1, 3, 1, 2}, new int[]{2, 3, 1, 2, 1, 2}, new int[]{1, 1, 2, 2, 3, 2}, new int[]{1, 2, 2, 1, 3, 2}, new int[]{1, 2, 2, 2, 3, 1}, new int[]{1, 1, 3, 2, 2, 2}, new int[]{1, 2, 3, 1, 2, 2}, new int[]{1, 2, 3, 2, 2, 1}, new int[]{2, 2, 3, 2, 1, 1}, new int[]{2, 2, 1, 1, 3, 2}, new int[]{2, 2, 1, 2, 3, 1}, new int[]{2, 1, 3, 2, 1, 2}, new int[]{2, 2, 3, 1, 1, 2}, new int[]{3, 1, 2, 1, 3, 1}, new int[]{3, 1, 1, 2, 2, 2}, new int[]{3, 2, 1, 1, 2, 2}, new int[]{3, 2, 1, 2, 2, 1}, new int[]{3, 1, 2, 2, 1, 2}, new int[]{3, 2, 2, 1, 1, 2}, new int[]{3, 2, 2, 2, 1, 1}, new int[]{2, 1, 2, 1, 2, 3}, new int[]{2, 1, 2, 3, 2, 1}, new int[]{2, 3, 2, 1, 2, 1}, new int[]{1, 1, 1, 3, 2, 3}, new int[]{1, 3, 1, 1, 2, 3}, new int[]{1, 3, 1, 3, 2, 1}, new int[]{1, 1, 2, 3, 1, 3}, new int[]{1, 3, 2, 1, 1, 3}, new int[]{1, 3, 2, 3, 1, 1}, new int[]{2, 1, 1, 3, 1, 3}, new int[]{2, 3, 1, 1, 1, 3}, new int[]{2, 3, 1, 3, 1, 1}, new int[]{1, 1, 2, 1, 3, 3}, new int[]{1, 1, 2, 3, 3, 1}, new int[]{1, 3, 2, 1, 3, 1}, new int[]{1, 1, 3, 1, 2, 3}, new int[]{1, 1, 3, 3, 2, 1}, new int[]{1, 3, 3, 1, 2, 1}, new int[]{3, 1, 3, 1, 2, 1}, new int[]{2, 1, 1, 3, 3, 1}, new int[]{2, 3, 1, 1, 3, 1}, new int[]{2, 1, 3, 1, 1, 3}, new int[]{2, 1, 3, 3, 1, 1}, new int[]{2, 1, 3, 1, 3, 1}, new int[]{3, 1, 1, 1, 2, 3}, new int[]{3, 1, 1, 3, 2, 1}, new int[]{3, 3, 1, 1, 2, 1}, new int[]{3, 1, 2, 1, 1, 3}, new int[]{3, 1, 2, 3, 1, 1}, new int[]{3, 3, 2, 1, 1, 1}, new int[]{3, 1, 4, 1, 1, 1}, new int[]{2, 2, 1, 4, 1, 1}, new int[]{4, 3, 1, 1, 1, 1}, new int[]{1, 1, 1, 2, 2, 4}, new int[]{1, 1, 1, 4, 2, 2}, new int[]{1, 2, 1, 1, 2, 4}, new int[]{1, 2, 1, 4, 2, 1}, new int[]{1, 4, 1, 1, 2, 2}, new int[]{1, 4, 1, 2, 2, 1}, new int[]{1, 1, 2, 2, 1, 4}, new int[]{1, 1, 2, 4, 1, 2}, new int[]{1, 2, 2, 1, 1, 4}, new int[]{1, 2, 2, 4, 1, 1}, new int[]{1, 4, 2, 1, 1, 2}, new int[]{1, 4, 2, 2, 1, 1}, new int[]{2, 4, 1, 2, 1, 1}, new int[]{2, 2, 1, 1, 1, 4}, new int[]{4, 1, 3, 1, 1, 1}, new int[]{2, 4, 1, 1, 1, 2}, new int[]{1, 3, 4, 1, 1, 1}, new int[]{1, 1, 1, 2, 4, 2}, new int[]{1, 2, 1, 1, 4, 2}, new int[]{1, 2, 1, 2, 4, 1}, new int[]{1, 1, 4, 2, 1, 2}, new int[]{1, 2, 4, 1, 1, 2}, new int[]{1, 2, 4, 2, 1, 1}, new int[]{4, 1, 1, 2, 1, 2}, new int[]{4, 2, 1, 1, 1, 2}, new int[]{4, 2, 1, 2, 1, 1}, new int[]{2, 1, 2, 1, 4, 1}, new int[]{2, 1, 4, 1, 2, 1}, new int[]{4, 1, 2, 1, 2, 1}, new int[]{1, 1, 1, 1, 4, 3}, new int[]{1, 1, 1, 3, 4, 1}, new int[]{1, 3, 1, 1, 4, 1}, new int[]{1, 1, 4, 1, 1, 3}, new int[]{1, 1, 4, 3, 1, 1}, new int[]{4, 1, 1, 1, 1, 3}, new int[]{4, 1, 1, 3, 1, 1}, new int[]{1, 1, 3, 1, 4, 1}, new int[]{1, 1, 4, 1, 3, 1}, new int[]{3, 1, 1, 1, 4, 1}, new int[]{4, 1, 1, 1, 3, 1}, new int[]{2, 1, 1, 4, 1, 2}, new int[]{2, 1, 1, 2, 1, 4}, new int[]{2, 1, 1, 2, 3, 2}, new int[]{2, 3, 3, 1, 1, 1, 2}};

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x019d, code lost:
    
        if (r12 != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0159, code lost:
    
        if (r12 != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019f, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:111:0x017f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:134:0x01d1. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:60:0x00fd. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:85:0x013b. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01aa A[PHI: r23
      0x01aa: PHI (r23v10 int) = (r23v6 int), (r23v15 int) binds: [B:111:0x017f, B:85:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01b6 A[FALL_THROUGH, PHI: r19 r23
      0x01b6: PHI (r19v4 boolean) = 
      (r19v1 boolean)
      (r19v1 boolean)
      (r19v1 boolean)
      (r19v1 boolean)
      (r19v3 boolean)
      (r19v1 boolean)
      (r19v1 boolean)
      (r19v1 boolean)
      (r19v1 boolean)
     binds: [B:111:0x017f, B:112:0x0183, B:116:0x018f, B:115:0x018b, B:103:0x01b4, B:85:0x013b, B:86:0x0140, B:90:0x014d, B:89:0x0148] A[DONT_GENERATE, DONT_INLINE]
      0x01b6: PHI (r23v9 int) = (r23v6 int), (r23v6 int), (r23v6 int), (r23v6 int), (r23v8 int), (r23v15 int), (r23v15 int), (r23v15 int), (r23v15 int) binds: [B:111:0x017f, B:112:0x0183, B:116:0x018f, B:115:0x018b, B:103:0x01b4, B:85:0x013b, B:86:0x0140, B:90:0x014d, B:89:0x0148] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // hi.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map) {
        boolean z10;
        int i11;
        int i12;
        int[][] iArr;
        float f10;
        char c10;
        char c11;
        boolean z11;
        char c12;
        int i13 = 1;
        int i14 = 0;
        if (map != null && map.containsKey(sh.b.ASSUME_GS1)) {
            z10 = true;
        } else {
            z10 = false;
        }
        int i15 = aVar.f38383b;
        int f11 = aVar.f(0);
        int i16 = 6;
        int[] iArr2 = new int[6];
        boolean z12 = false;
        int i17 = 0;
        int i18 = f11;
        while (f11 < i15) {
            if (aVar.e(f11) != z12) {
                iArr2[i17] = iArr2[i17] + i13;
                int i19 = i14;
                i12 = i13;
                i11 = i19;
            } else {
                if (i17 == 5) {
                    int i20 = 103;
                    int i21 = -1;
                    float f12 = 0.25f;
                    while (true) {
                        iArr = f15855a;
                        f10 = 0.7f;
                        if (i20 > 105) {
                            break;
                        }
                        float e10 = q.e(iArr2, iArr[i20], 0.7f);
                        if (e10 < f12) {
                            f12 = e10;
                            i21 = i20;
                        }
                        i20++;
                    }
                    if (i21 >= 0 && aVar.i(Math.max(i14, i18 - ((f11 - i18) / 2)), i18)) {
                        int[] iArr3 = new int[3];
                        iArr3[i14] = i18;
                        iArr3[i13] = f11;
                        iArr3[2] = i21;
                        ArrayList arrayList = new ArrayList(20);
                        arrayList.add(Byte.valueOf((byte) i21));
                        switch (i21) {
                            case 103:
                                c10 = 'e';
                                break;
                            case 104:
                                c10 = 'd';
                                break;
                            case 105:
                                c10 = 'c';
                                break;
                            default:
                                throw FormatException.a();
                        }
                        StringBuilder sb2 = new StringBuilder(20);
                        int i22 = iArr3[i14];
                        int i23 = iArr3[i13];
                        int[] iArr4 = new int[i16];
                        int i24 = i13;
                        int i25 = 0;
                        boolean z13 = false;
                        boolean z14 = false;
                        boolean z15 = false;
                        int i26 = 0;
                        boolean z16 = false;
                        int i27 = 0;
                        char c13 = c10;
                        int i28 = i22;
                        int i29 = i23;
                        int i30 = i21;
                        char c14 = c13;
                        while (!z15) {
                            q.f(i29, aVar, iArr4);
                            int i31 = -1;
                            float f13 = 0.25f;
                            for (int i32 = 0; i32 < 107; i32++) {
                                float e11 = q.e(iArr4, iArr[i32], f10);
                                if (e11 < f13) {
                                    i31 = i32;
                                    f13 = e11;
                                }
                            }
                            if (i31 >= 0) {
                                arrayList.add(Byte.valueOf((byte) i31));
                                if (i31 != 106) {
                                    i24 = 1;
                                }
                                if (i31 != 106) {
                                    i26++;
                                    i30 = (i26 * i31) + i30;
                                }
                                int i33 = i29;
                                for (int i34 = 0; i34 < i16; i34++) {
                                    i33 += iArr4[i34];
                                }
                                switch (i31) {
                                    case 103:
                                    case 104:
                                    case 105:
                                        throw FormatException.a();
                                    default:
                                        switch (c14) {
                                            case 'c':
                                                c11 = 'd';
                                                if (i31 < 100) {
                                                    if (i31 < 10) {
                                                        sb2.append('0');
                                                    }
                                                    sb2.append(i31);
                                                } else {
                                                    if (i31 != 106) {
                                                        i24 = 0;
                                                    }
                                                    if (i31 != 106) {
                                                        switch (i31) {
                                                            case 100:
                                                                c14 = 'd';
                                                                break;
                                                            case 101:
                                                                z11 = false;
                                                                c14 = 'e';
                                                                break;
                                                            case 102:
                                                                if (z10) {
                                                                    if (sb2.length() == 0) {
                                                                        sb2.append("]C1");
                                                                        break;
                                                                    } else {
                                                                        sb2.append((char) 29);
                                                                        break;
                                                                    }
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        z11 = false;
                                                        z15 = true;
                                                        break;
                                                    }
                                                }
                                                z11 = false;
                                                break;
                                            case 'd':
                                                if (i31 < 96) {
                                                    if (z13 == z14) {
                                                        sb2.append((char) (i31 + 32));
                                                    } else {
                                                        sb2.append((char) (i31 + 32 + 128));
                                                    }
                                                    z11 = false;
                                                    c11 = 'd';
                                                    z13 = false;
                                                    break;
                                                } else {
                                                    if (i31 != 106) {
                                                        i24 = 0;
                                                    }
                                                    if (i31 != 106) {
                                                        switch (i31) {
                                                            case 98:
                                                                z11 = true;
                                                                c11 = 'd';
                                                                c14 = 'e';
                                                                break;
                                                            case 99:
                                                                z11 = false;
                                                                c11 = 'd';
                                                                c14 = 'c';
                                                                break;
                                                            case 100:
                                                                if (z14 || !z13) {
                                                                    if (z14) {
                                                                    }
                                                                    z11 = false;
                                                                    c11 = 'd';
                                                                    z13 = true;
                                                                    break;
                                                                }
                                                                z14 = true;
                                                                z11 = false;
                                                                c11 = 'd';
                                                                z13 = false;
                                                                break;
                                                            case 101:
                                                                z11 = false;
                                                                c11 = 'd';
                                                                c14 = 'e';
                                                                break;
                                                            case 102:
                                                                if (z10) {
                                                                    if (sb2.length() == 0) {
                                                                        sb2.append("]C1");
                                                                    } else {
                                                                        sb2.append((char) 29);
                                                                    }
                                                                }
                                                            default:
                                                                z11 = false;
                                                                c11 = 'd';
                                                                break;
                                                        }
                                                    }
                                                    z15 = true;
                                                    z11 = false;
                                                    c11 = 'd';
                                                }
                                                break;
                                            case 'e':
                                                if (i31 < 64) {
                                                    if (z13 == z14) {
                                                        sb2.append((char) (i31 + 32));
                                                    } else {
                                                        sb2.append((char) (i31 + 32 + 128));
                                                    }
                                                } else if (i31 < 96) {
                                                    if (z13 == z14) {
                                                        sb2.append((char) (i31 - 64));
                                                    } else {
                                                        sb2.append((char) (i31 + 64));
                                                    }
                                                } else {
                                                    if (i31 != 106) {
                                                        i24 = 0;
                                                    }
                                                    if (i31 != 106) {
                                                        switch (i31) {
                                                            case 98:
                                                                z11 = true;
                                                                c11 = 'd';
                                                                c14 = 'd';
                                                                break;
                                                            case 100:
                                                                z11 = false;
                                                                c11 = 'd';
                                                                c14 = 'd';
                                                                break;
                                                            case 101:
                                                                if (z14 || !z13) {
                                                                    if (z14) {
                                                                    }
                                                                    z11 = false;
                                                                    c11 = 'd';
                                                                    z13 = true;
                                                                    break;
                                                                }
                                                                z14 = true;
                                                                break;
                                                            case 102:
                                                                if (z10) {
                                                                    if (sb2.length() == 0) {
                                                                        sb2.append("]C1");
                                                                    } else {
                                                                        sb2.append((char) 29);
                                                                    }
                                                                }
                                                        }
                                                    }
                                                    z15 = true;
                                                    z11 = false;
                                                    c11 = 'd';
                                                    break;
                                                }
                                                z11 = false;
                                                c11 = 'd';
                                                z13 = false;
                                                break;
                                            default:
                                                c11 = 'd';
                                                z11 = false;
                                                break;
                                        }
                                        if (z16) {
                                            if (c14 == 'e') {
                                                c12 = c11;
                                            } else {
                                                c12 = 'e';
                                            }
                                            c14 = c12;
                                        }
                                        z16 = z11;
                                        i25 = i27;
                                        i16 = 6;
                                        f10 = 0.7f;
                                        i27 = i31;
                                        i28 = i29;
                                        i29 = i33;
                                        break;
                                }
                            } else {
                                throw NotFoundException.f10502c;
                            }
                        }
                        int i35 = i29 - i28;
                        int g4 = aVar.g(i29);
                        if (aVar.i(g4, Math.min(aVar.f38383b, ((g4 - i28) / 2) + g4))) {
                            if ((i30 - (i26 * i25)) % 103 == i25) {
                                int length = sb2.length();
                                if (length != 0) {
                                    if (length > 0 && i24 != 0) {
                                        if (c14 == 'c') {
                                            sb2.delete(length - 2, length);
                                        } else {
                                            sb2.delete(length - 1, length);
                                        }
                                    }
                                    float f14 = (iArr3[1] + iArr3[0]) / 2.0f;
                                    float f15 = (i35 / 2.0f) + i28;
                                    int size = arrayList.size();
                                    byte[] bArr = new byte[size];
                                    for (int i36 = 0; i36 < size; i36++) {
                                        bArr[i36] = ((Byte) arrayList.get(i36)).byteValue();
                                    }
                                    float f16 = i10;
                                    return new sh.k(sb2.toString(), bArr, new sh.m[]{new sh.m(f14, f16), new sh.m(f15, f16)}, sh.a.CODE_128);
                                }
                                throw NotFoundException.f10502c;
                            }
                            throw ChecksumException.a();
                        }
                        throw NotFoundException.f10502c;
                    }
                    i11 = i14;
                    i18 += iArr2[i11] + iArr2[1];
                    int i37 = i17 - 1;
                    System.arraycopy(iArr2, 2, iArr2, i11, i37);
                    iArr2[i37] = i11;
                    iArr2[i17] = i11;
                    i17 = i37;
                } else {
                    i11 = i14;
                    i17++;
                }
                i12 = 1;
                iArr2[i17] = 1;
                z12 = !z12;
            }
            f11++;
            i16 = 6;
            int i38 = i12;
            i14 = i11;
            i13 = i38;
        }
        throw NotFoundException.f10502c;
    }
}
