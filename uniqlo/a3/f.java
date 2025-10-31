package a3;

import a3.e;
import d2.p;
import d2.q;
import d2.y;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* compiled from: ProjectionDecoder.java */
/* loaded from: classes.dex */
public final class f {
    /* JADX WARN: Removed duplicated region for block: B:41:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01bf A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList<e.a> a(q qVar) {
        ArrayList<e.a> arrayList;
        boolean z10;
        int i10;
        ArrayList<e.a> arrayList2;
        e.a aVar;
        q qVar2 = qVar;
        if (qVar.v() != 0) {
            return null;
        }
        qVar2.H(7);
        int f10 = qVar.f();
        boolean z11 = true;
        if (f10 == 1684433976) {
            q qVar3 = new q();
            Inflater inflater = new Inflater(true);
            try {
                if (!y.F(qVar2, qVar3, inflater)) {
                    return null;
                }
                inflater.end();
                qVar2 = qVar3;
            } finally {
                inflater.end();
            }
        } else if (f10 != 1918990112) {
            return null;
        }
        ArrayList<e.a> arrayList3 = new ArrayList<>();
        int i11 = qVar2.f11344b;
        int i12 = qVar2.f11345c;
        while (i11 < i12) {
            int f11 = qVar2.f() + i11;
            if (f11 > i11 && f11 <= i12) {
                if (qVar2.f() == 1835365224) {
                    int f12 = qVar2.f();
                    if (f12 <= 10000) {
                        float[] fArr = new float[f12];
                        for (int i13 = 0; i13 < f12; i13++) {
                            fArr[i13] = Float.intBitsToFloat(qVar2.f());
                        }
                        int f13 = qVar2.f();
                        if (f13 <= 32000) {
                            double log = Math.log(2.0d);
                            arrayList2 = arrayList3;
                            int ceil = (int) Math.ceil(Math.log(f12 * 2.0d) / log);
                            byte[] bArr = qVar2.f11343a;
                            p pVar = new p(bArr, bArr.length);
                            pVar.k(qVar2.f11344b * 8);
                            float[] fArr2 = new float[f13 * 5];
                            int i14 = 5;
                            int[] iArr = new int[5];
                            int i15 = 0;
                            int i16 = 0;
                            while (true) {
                                if (i15 < f13) {
                                    int i17 = 0;
                                    while (i17 < i14) {
                                        int i18 = iArr[i17];
                                        int g4 = pVar.g(ceil);
                                        int i19 = ((-(g4 & 1)) ^ (g4 >> 1)) + i18;
                                        if (i19 >= f12 || i19 < 0) {
                                            break;
                                        }
                                        fArr2[i16] = fArr[i19];
                                        iArr[i17] = i19;
                                        i17++;
                                        i16++;
                                        i14 = 5;
                                    }
                                    i15++;
                                    i14 = 5;
                                } else {
                                    pVar.k((pVar.e() + 7) & (-8));
                                    int i20 = 32;
                                    int g10 = pVar.g(32);
                                    e.b[] bVarArr = new e.b[g10];
                                    int i21 = 0;
                                    while (i21 < g10) {
                                        int g11 = pVar.g(8);
                                        int g12 = pVar.g(8);
                                        int g13 = pVar.g(i20);
                                        if (g13 <= 128000) {
                                            i10 = i12;
                                            int ceil2 = (int) Math.ceil(Math.log(f13 * 2.0d) / log);
                                            float[] fArr3 = new float[g13 * 3];
                                            float[] fArr4 = new float[g13 * 2];
                                            int i22 = 0;
                                            int i23 = 0;
                                            while (i22 < g13) {
                                                int g14 = pVar.g(ceil2);
                                                int i24 = g14 >> 1;
                                                p pVar2 = pVar;
                                                int i25 = g14 & 1;
                                                int i26 = g10;
                                                float[] fArr5 = fArr4;
                                                int i27 = ((-i25) ^ i24) + i23;
                                                if (i27 >= 0 && i27 < f13) {
                                                    int i28 = i22 * 3;
                                                    int i29 = i27 * 5;
                                                    fArr3[i28] = fArr2[i29];
                                                    fArr3[i28 + 1] = fArr2[i29 + 1];
                                                    fArr3[i28 + 2] = fArr2[i29 + 2];
                                                    int i30 = i22 * 2;
                                                    fArr5[i30] = fArr2[i29 + 3];
                                                    fArr5[i30 + 1] = fArr2[i29 + 4];
                                                    i22++;
                                                    i23 = i27;
                                                    fArr4 = fArr5;
                                                    g10 = i26;
                                                    pVar = pVar2;
                                                } else {
                                                    z10 = true;
                                                }
                                            }
                                            bVarArr[i21] = new e.b(g11, fArr3, fArr4, g12);
                                            i21++;
                                            i12 = i10;
                                            z11 = true;
                                            g10 = g10;
                                            i20 = 32;
                                        }
                                    }
                                    z10 = z11;
                                    i10 = i12;
                                    aVar = new e.a(bVarArr);
                                }
                            }
                            z10 = z11;
                            i10 = i12;
                            aVar = null;
                            if (aVar == null) {
                                arrayList = arrayList2;
                                arrayList.add(aVar);
                            }
                        }
                    }
                    arrayList2 = arrayList3;
                    z10 = z11;
                    i10 = i12;
                    aVar = null;
                    if (aVar == null) {
                    }
                } else {
                    arrayList = arrayList3;
                    z10 = z11;
                    i10 = i12;
                }
                qVar2.G(f11);
                arrayList3 = arrayList;
                i11 = f11;
                i12 = i10;
                z11 = z10;
            }
            return null;
        }
        return arrayList3;
    }
}
