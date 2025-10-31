package zh;

import com.google.zxing.NotFoundException;
import java.lang.reflect.Array;

/* compiled from: HybridBinarizer.java */
/* loaded from: classes2.dex */
public final class f extends o6.c {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f38398e = new byte[0];

    /* renamed from: b, reason: collision with root package name */
    public byte[] f38399b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f38400c;

    /* renamed from: d, reason: collision with root package name */
    public b f38401d;

    public f(sh.f fVar) {
        super(fVar);
        this.f38399b = f38398e;
        this.f38400c = new int[32];
    }

    public static int g(int[] iArr) {
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < length; i13++) {
            int i14 = iArr[i13];
            if (i14 > i10) {
                i12 = i13;
                i10 = i14;
            }
            if (i14 > i11) {
                i11 = i14;
            }
        }
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            int i18 = i17 - i12;
            int i19 = iArr[i17] * i18 * i18;
            if (i19 > i16) {
                i15 = i17;
                i16 = i19;
            }
        }
        if (i12 <= i15) {
            int i20 = i12;
            i12 = i15;
            i15 = i20;
        }
        if (i12 - i15 > length / 16) {
            int i21 = i12 - 1;
            int i22 = -1;
            int i23 = i21;
            while (i21 > i15) {
                int i24 = i21 - i15;
                int i25 = (i11 - iArr[i21]) * (i12 - i21) * i24 * i24;
                if (i25 > i22) {
                    i23 = i21;
                    i22 = i25;
                }
                i21--;
            }
            return i23 << 3;
        }
        throw NotFoundException.f10502c;
    }

    @Override // o6.c
    public final f b(sh.f fVar) {
        return new f(fVar);
    }

    @Override // o6.c
    public final b d() {
        int[] iArr;
        int i10;
        int min;
        int min2;
        int i11;
        int i12;
        b bVar = this.f38401d;
        if (bVar != null) {
            return bVar;
        }
        sh.f fVar = (sh.f) this.f25591a;
        int i13 = fVar.f30810a;
        int i14 = 0;
        if (i13 >= 40 && (i10 = fVar.f30811b) >= 40) {
            byte[] a10 = fVar.a();
            int i15 = i13 >> 3;
            if ((i13 & 7) != 0) {
                i15++;
            }
            int i16 = i10 >> 3;
            if ((i10 & 7) != 0) {
                i16++;
            }
            int i17 = i10 - 8;
            int i18 = i13 - 8;
            int[][] iArr2 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i16, i15);
            int i19 = 0;
            while (true) {
                int i20 = 8;
                if (i19 >= i16) {
                    break;
                }
                int i21 = i19 << 3;
                if (i21 > i17) {
                    i21 = i17;
                }
                while (i14 < i15) {
                    int i22 = i14 << 3;
                    if (i22 > i18) {
                        i22 = i18;
                    }
                    int i23 = (i21 * i13) + i22;
                    int i24 = 0;
                    int i25 = 0;
                    int i26 = 255;
                    int i27 = 0;
                    while (i24 < i20) {
                        int i28 = i26;
                        int i29 = i27;
                        int i30 = 0;
                        while (i30 < i20) {
                            int i31 = i24;
                            int i32 = a10[i23 + i30] & 255;
                            i25 += i32;
                            if (i32 < i28) {
                                i28 = i32;
                            }
                            int i33 = i29;
                            if (i32 > i33) {
                                i29 = i32;
                            } else {
                                i29 = i33;
                            }
                            i30++;
                            i24 = i31;
                            i20 = 8;
                        }
                        int i34 = i24;
                        int i35 = i29;
                        if (i35 - i28 > 24) {
                            while (true) {
                                i12 = i34 + 1;
                                i23 += i13;
                                if (i12 >= 8) {
                                    break;
                                }
                                int i36 = i28;
                                int i37 = 0;
                                for (int i38 = 8; i37 < i38; i38 = 8) {
                                    i25 += a10[i23 + i37] & 255;
                                    i37++;
                                    i35 = i35;
                                }
                                i34 = i12;
                                i28 = i36;
                            }
                            i26 = i28;
                            i27 = i35;
                            i11 = i12;
                        } else {
                            i26 = i28;
                            i27 = i35;
                            i11 = i34;
                        }
                        i24 = i11 + 1;
                        i23 += i13;
                        i20 = 8;
                    }
                    int i39 = i25 >> 6;
                    int i40 = i26;
                    if (i27 - i40 <= 24) {
                        i39 = i40 / 2;
                        if (i19 > 0 && i14 > 0) {
                            int[] iArr3 = iArr2[i19 - 1];
                            int i41 = i14 - 1;
                            int i42 = (((iArr2[i19][i41] * 2) + iArr3[i14]) + iArr3[i41]) / 4;
                            if (i40 < i42) {
                                i39 = i42;
                            }
                        }
                    }
                    iArr2[i19][i14] = i39;
                    i14++;
                    i20 = 8;
                }
                i19++;
                i14 = 0;
            }
            b bVar2 = new b(i13, i10);
            for (int i43 = 0; i43 < i16; i43++) {
                int i44 = i43 << 3;
                if (i44 > i17) {
                    i44 = i17;
                }
                int i45 = i16 - 3;
                if (i43 < 2) {
                    min = 2;
                } else {
                    min = Math.min(i43, i45);
                }
                int i46 = 0;
                while (i46 < i15) {
                    int i47 = i46 << 3;
                    if (i47 > i18) {
                        i47 = i18;
                    }
                    int i48 = i15 - 3;
                    if (i46 < 2) {
                        min2 = 2;
                    } else {
                        min2 = Math.min(i46, i48);
                    }
                    int i49 = i15;
                    int i50 = -2;
                    int i51 = 0;
                    for (int i52 = 2; i50 <= i52; i52 = 2) {
                        int[] iArr4 = iArr2[min + i50];
                        i51 = iArr4[min2 - 2] + iArr4[min2 - 1] + iArr4[min2] + iArr4[min2 + 1] + iArr4[min2 + 2] + i51;
                        i50++;
                    }
                    int i53 = i51 / 25;
                    int i54 = (i44 * i13) + i47;
                    int i55 = min;
                    int i56 = 8;
                    int i57 = 0;
                    while (i57 < i56) {
                        int i58 = i16;
                        int i59 = 0;
                        while (i59 < i56) {
                            byte[] bArr = a10;
                            if ((a10[i54 + i59] & 255) <= i53) {
                                bVar2.g(i47 + i59, i44 + i57);
                            }
                            i59++;
                            a10 = bArr;
                            i56 = 8;
                        }
                        i57++;
                        i54 += i13;
                        i16 = i58;
                        i56 = 8;
                    }
                    i46++;
                    i15 = i49;
                    min = i55;
                }
            }
            this.f38401d = bVar2;
        } else {
            int i60 = fVar.f30811b;
            b bVar3 = new b(i13, i60);
            if (this.f38399b.length < i13) {
                this.f38399b = new byte[i13];
            }
            int i61 = 0;
            while (true) {
                iArr = this.f38400c;
                if (i61 >= 32) {
                    break;
                }
                iArr[i61] = 0;
                i61++;
            }
            for (int i62 = 1; i62 < 5; i62++) {
                byte[] b9 = fVar.b(this.f38399b, (i60 * i62) / 5);
                int i63 = (i13 << 2) / 5;
                for (int i64 = i13 / 5; i64 < i63; i64++) {
                    int i65 = (b9[i64] & 255) >> 3;
                    iArr[i65] = iArr[i65] + 1;
                }
            }
            int g4 = g(iArr);
            byte[] a11 = fVar.a();
            for (int i66 = 0; i66 < i60; i66++) {
                int i67 = i66 * i13;
                for (int i68 = 0; i68 < i13; i68++) {
                    if ((a11[i67 + i68] & 255) < g4) {
                        bVar3.g(i68, i66);
                    }
                }
            }
            this.f38401d = bVar3;
        }
        return this.f38401d;
    }

    @Override // o6.c
    public final a e(int i10, a aVar) {
        int[] iArr;
        int i11;
        sh.f fVar = (sh.f) this.f25591a;
        int i12 = fVar.f30810a;
        if (aVar != null && aVar.f38383b >= i12) {
            int length = aVar.f38382a.length;
            for (int i13 = 0; i13 < length; i13++) {
                aVar.f38382a[i13] = 0;
            }
        } else {
            aVar = new a(i12);
        }
        if (this.f38399b.length < i12) {
            this.f38399b = new byte[i12];
        }
        int i14 = 0;
        while (true) {
            iArr = this.f38400c;
            if (i14 >= 32) {
                break;
            }
            iArr[i14] = 0;
            i14++;
        }
        byte[] b9 = fVar.b(this.f38399b, i10);
        int i15 = 0;
        while (true) {
            i11 = 1;
            if (i15 >= i12) {
                break;
            }
            int i16 = (b9[i15] & 255) >> 3;
            iArr[i16] = iArr[i16] + 1;
            i15++;
        }
        int g4 = g(iArr);
        if (i12 < 3) {
            for (int i17 = 0; i17 < i12; i17++) {
                if ((b9[i17] & 255) < g4) {
                    aVar.k(i17);
                }
            }
        } else {
            int i18 = b9[0] & 255;
            int i19 = b9[1] & 255;
            while (i11 < i12 - 1) {
                int i20 = i11 + 1;
                int i21 = b9[i20] & 255;
                if ((((i19 << 2) - i18) - i21) / 2 < g4) {
                    aVar.k(i11);
                }
                i18 = i19;
                i11 = i20;
                i19 = i21;
            }
        }
        return aVar;
    }
}
