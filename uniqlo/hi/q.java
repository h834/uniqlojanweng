package hi;

import com.google.zxing.NotFoundException;
import com.google.zxing.ReaderException;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.Map;
import yb.q3;

/* compiled from: OneDReader.java */
/* loaded from: classes2.dex */
public abstract class q implements sh.j {
    public static float e(int[] iArr, int[] iArr2, float f10) {
        float f11;
        int length = iArr.length;
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            i10 += iArr[i12];
            i11 += iArr2[i12];
        }
        if (i10 < i11) {
            return Float.POSITIVE_INFINITY;
        }
        float f12 = i10;
        float f13 = f12 / i11;
        float f14 = f10 * f13;
        float f15 = 0.0f;
        for (int i13 = 0; i13 < length; i13++) {
            float f16 = iArr2[i13] * f13;
            float f17 = iArr[i13];
            if (f17 > f16) {
                f11 = f17 - f16;
            } else {
                f11 = f16 - f17;
            }
            if (f11 > f14) {
                return Float.POSITIVE_INFINITY;
            }
            f15 += f11;
        }
        return f15 / f12;
    }

    public static void f(int i10, zh.a aVar, int[] iArr) {
        int length = iArr.length;
        int i11 = 0;
        Arrays.fill(iArr, 0, length, 0);
        int i12 = aVar.f38383b;
        if (i10 < i12) {
            boolean z10 = !aVar.e(i10);
            while (i10 < i12) {
                if (aVar.e(i10) != z10) {
                    iArr[i11] = iArr[i11] + 1;
                } else {
                    i11++;
                    if (i11 == length) {
                        break;
                    }
                    iArr[i11] = 1;
                    z10 = !z10;
                }
                i10++;
            }
            if (i11 != length) {
                if (i11 != length - 1 || i10 != i12) {
                    throw NotFoundException.f10502c;
                }
                return;
            }
            return;
        }
        throw NotFoundException.f10502c;
    }

    public static void g(int i10, zh.a aVar, int[] iArr) {
        int length = iArr.length;
        boolean e10 = aVar.e(i10);
        while (i10 > 0 && length >= 0) {
            i10--;
            if (aVar.e(i10) != e10) {
                length--;
                e10 = !e10;
            }
        }
        if (length < 0) {
            f(i10 + 1, aVar, iArr);
            return;
        }
        throw NotFoundException.f10502c;
    }

    @Override // sh.j
    public sh.k a(q3 q3Var) {
        return b(q3Var, null);
    }

    @Override // sh.j
    public sh.k b(q3 q3Var, Map<sh.b, ?> map) {
        boolean z10;
        try {
            return d(q3Var, map);
        } catch (NotFoundException e10) {
            if (map != null && map.containsKey(sh.b.TRY_HARDER)) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10 && ((sh.f) ((o6.c) q3Var.f37225b).f25591a).c()) {
                o6.c cVar = (o6.c) q3Var.f37225b;
                zh.f b9 = cVar.b(((sh.f) cVar.f25591a).d());
                sh.k d5 = d(new q3(b9), map);
                Map<sh.l, Object> map2 = d5.f30823e;
                int i10 = 270;
                if (map2 != null) {
                    sh.l lVar = sh.l.ORIENTATION;
                    if (map2.containsKey(lVar)) {
                        i10 = (((Integer) map2.get(lVar)).intValue() + 270) % 360;
                    }
                }
                d5.b(sh.l.ORIENTATION, Integer.valueOf(i10));
                sh.m[] mVarArr = d5.f30821c;
                if (mVarArr != null) {
                    int i11 = ((sh.f) b9.f25591a).f30811b;
                    for (int i12 = 0; i12 < mVarArr.length; i12++) {
                        sh.m mVar = mVarArr[i12];
                        mVarArr[i12] = new sh.m((i11 - mVar.f30825b) - 1.0f, mVar.f30824a);
                    }
                }
                return d5;
            }
            throw e10;
        }
    }

    public abstract sh.k c(int i10, zh.a aVar, Map<sh.b, ?> map);

    /* JADX WARN: Removed duplicated region for block: B:35:0x008b A[Catch: ReaderException -> 0x00cb, TRY_LEAVE, TryCatch #2 {ReaderException -> 0x00cb, blocks: (B:33:0x0085, B:35:0x008b), top: B:32:0x0085 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ca A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sh.k d(q3 q3Var, Map<sh.b, ?> map) {
        boolean z10;
        int i10;
        int i11;
        int i12;
        q qVar;
        Map<sh.b, ?> map2;
        int i13;
        sh.m mVar;
        q3 q3Var2 = q3Var;
        Map<sh.b, ?> map3 = map;
        Object obj = q3Var2.f37225b;
        int i14 = ((sh.f) ((o6.c) obj).f25591a).f30810a;
        int i15 = ((sh.f) ((o6.c) obj).f25591a).f30811b;
        zh.a aVar = new zh.a(i14);
        int i16 = 0;
        int i17 = 1;
        if (map3 != null && map3.containsKey(sh.b.TRY_HARDER)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i10 = 8;
        } else {
            i10 = 5;
        }
        int max = Math.max(1, i15 >> i10);
        if (z10) {
            i11 = i15;
        } else {
            i11 = 15;
        }
        int i18 = i15 / 2;
        int i19 = 0;
        while (i19 < i11) {
            int i20 = i19 + 1;
            int i21 = i20 / 2;
            if ((i19 & 1) == 0) {
                i12 = i17;
            } else {
                i12 = i16;
            }
            if (i12 == 0) {
                i21 = -i21;
            }
            int i22 = (i21 * max) + i18;
            if (i22 < 0 || i22 >= i15) {
                break;
            }
            try {
                aVar = ((o6.c) q3Var2.f37225b).e(i22, aVar);
                int i23 = i16;
                while (i23 < 2) {
                    try {
                        if (i23 == i17) {
                            aVar.j();
                            if (map3 != null) {
                                sh.b bVar = sh.b.NEED_RESULT_POINT_CALLBACK;
                                if (map3.containsKey(bVar)) {
                                    EnumMap enumMap = new EnumMap(sh.b.class);
                                    enumMap.putAll(map3);
                                    enumMap.remove(bVar);
                                    qVar = this;
                                    map3 = enumMap;
                                    sh.k c10 = qVar.c(i22, aVar, map3);
                                    if (i23 != i17) {
                                        try {
                                            c10.b(sh.l.ORIENTATION, 180);
                                            sh.m[] mVarArr = c10.f30821c;
                                            if (mVarArr != null) {
                                                float f10 = i14;
                                                map2 = map3;
                                                try {
                                                    sh.m mVar2 = mVarArr[i16];
                                                    mVarArr[0] = new sh.m((f10 - mVar2.f30824a) - 1.0f, mVar2.f30825b);
                                                    try {
                                                        sh.m mVar3 = mVarArr[1];
                                                        mVar = new sh.m((f10 - mVar3.f30824a) - 1.0f, mVar3.f30825b);
                                                        i13 = 1;
                                                    } catch (ReaderException unused) {
                                                        i13 = 1;
                                                    }
                                                } catch (ReaderException unused2) {
                                                    i13 = 1;
                                                    i23++;
                                                    i17 = i13;
                                                    map3 = map2;
                                                    i16 = 0;
                                                }
                                                try {
                                                    mVarArr[1] = mVar;
                                                } catch (ReaderException unused3) {
                                                    continue;
                                                    i23++;
                                                    i17 = i13;
                                                    map3 = map2;
                                                    i16 = 0;
                                                }
                                            }
                                        } catch (ReaderException unused4) {
                                            map2 = map3;
                                        }
                                    }
                                    return c10;
                                }
                            }
                        }
                        sh.k c102 = qVar.c(i22, aVar, map3);
                        if (i23 != i17) {
                        }
                        return c102;
                    } catch (ReaderException unused5) {
                        map2 = map3;
                        i13 = i17;
                    }
                    qVar = this;
                }
            } catch (NotFoundException unused6) {
            }
            i17 = i17;
            i19 = i20;
            i16 = 0;
            q3Var2 = q3Var;
        }
        throw NotFoundException.f10502c;
    }

    @Override // sh.j
    public void reset() {
    }
}
