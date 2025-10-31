package mi;

import java.util.Arrays;
import sh.m;

/* compiled from: PDF417ScanningDecoder.java */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final hb.b f23223a = new hb.b(8);

    /* JADX WARN: Removed duplicated region for block: B:51:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c a(f fVar) {
        m mVar;
        m mVar2;
        int i10;
        int[] iArr;
        int i11;
        m mVar3;
        m mVar4;
        m mVar5;
        m mVar6;
        m mVar7;
        m mVar8;
        int i12;
        if (fVar == null) {
            return null;
        }
        a l10 = fVar.l();
        boolean z10 = fVar.f23221d;
        Object obj = fVar.f37225b;
        if (l10 == null) {
            iArr = null;
        } else {
            c cVar = (c) obj;
            if (z10) {
                mVar = cVar.f23205b;
            } else {
                mVar = cVar.f23207d;
            }
            if (z10) {
                mVar2 = cVar.f23206c;
            } else {
                mVar2 = cVar.f23208e;
            }
            int g4 = fVar.g((int) mVar.f30825b);
            int g10 = fVar.g((int) mVar2.f30825b);
            d[] dVarArr = (d[]) fVar.f37226c;
            int i13 = 1;
            int i14 = -1;
            int i15 = 0;
            while (true) {
                i10 = l10.f23202e;
                if (g4 >= g10) {
                    break;
                }
                d dVar = dVarArr[g4];
                if (dVar != null) {
                    int i16 = (dVar.f23214c / 3) + ((dVar.f23215d / 30) * 3);
                    dVar.f23216e = i16;
                    int i17 = i16 - i14;
                    if (i17 == 0) {
                        i15++;
                    } else {
                        if (i17 == 1) {
                            i13 = Math.max(i13, i15);
                            i16 = dVar.f23216e;
                        } else if (i16 >= i10) {
                            dVarArr[g4] = null;
                        }
                        i14 = i16;
                        i15 = 1;
                    }
                }
                g4++;
            }
            iArr = new int[i10];
            for (d dVar2 : (d[]) fVar.f37226c) {
                if (dVar2 != null && (i11 = dVar2.f23216e) < i10) {
                    iArr[i11] = iArr[i11] + 1;
                }
            }
        }
        if (iArr == null) {
            return null;
        }
        int i18 = -1;
        for (int i19 : iArr) {
            i18 = Math.max(i18, i19);
        }
        int i20 = 0;
        for (int i21 : iArr) {
            i20 += i18 - i21;
            if (i21 > 0) {
                break;
            }
        }
        d[] dVarArr2 = (d[]) fVar.f37226c;
        for (int i22 = 0; i20 > 0 && dVarArr2[i22] == null; i22++) {
            i20--;
        }
        int i23 = 0;
        for (int length = iArr.length - 1; length >= 0; length--) {
            int i24 = iArr[length];
            i23 += i18 - i24;
            if (i24 > 0) {
                break;
            }
        }
        for (int length2 = dVarArr2.length - 1; i23 > 0 && dVarArr2[length2] == null; length2--) {
            i23--;
        }
        c cVar2 = (c) obj;
        m mVar9 = cVar2.f23205b;
        m mVar10 = cVar2.f23207d;
        if (i20 > 0) {
            if (z10) {
                mVar8 = mVar9;
            } else {
                mVar8 = mVar10;
            }
            int i25 = ((int) mVar8.f30825b) - i20;
            if (i25 < 0) {
                i12 = 0;
            } else {
                i12 = i25;
            }
            m mVar11 = new m(mVar8.f30824a, i12);
            if (z10) {
                mVar9 = mVar11;
            } else {
                mVar3 = mVar9;
                mVar4 = mVar11;
                m mVar12 = cVar2.f23206c;
                m mVar13 = cVar2.f23208e;
                if (i23 > 0) {
                    if (z10) {
                        mVar7 = mVar12;
                    } else {
                        mVar7 = mVar13;
                    }
                    int i26 = ((int) mVar7.f30825b) + i23;
                    int i27 = cVar2.f23204a.f38385b;
                    if (i26 >= i27) {
                        i26 = i27 - 1;
                    }
                    m mVar14 = new m(mVar7.f30824a, i26);
                    if (z10) {
                        mVar12 = mVar14;
                    } else {
                        mVar5 = mVar12;
                        mVar6 = mVar14;
                        return new c(cVar2.f23204a, mVar3, mVar5, mVar4, mVar6);
                    }
                }
                mVar5 = mVar12;
                mVar6 = mVar13;
                return new c(cVar2.f23204a, mVar3, mVar5, mVar4, mVar6);
            }
        }
        mVar3 = mVar9;
        mVar4 = mVar10;
        m mVar122 = cVar2.f23206c;
        m mVar132 = cVar2.f23208e;
        if (i23 > 0) {
        }
        mVar5 = mVar122;
        mVar6 = mVar132;
        return new c(cVar2.f23204a, mVar3, mVar5, mVar4, mVar6);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.RegionMaker.calcSwitchOut(RegionMaker.java:923)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:797)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processFallThroughCases(RegionMaker.java:841)
        	at jadx.core.dex.visitors.regions.RegionMaker.processSwitch(RegionMaker.java:800)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:157)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeEndlessLoop(RegionMaker.java:411)
        	at jadx.core.dex.visitors.regions.RegionMaker.processLoop(RegionMaker.java:201)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:135)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:740)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:735)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:152)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:91)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:129:0x0290. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:232:0x03db. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:245:0x042f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03eb A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0401 A[ADDED_TO_REGION, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zh.e b(int r22, int[] r23, int[] r24) {
        /*
            Method dump skipped, instructions count: 1330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mi.h.b(int, int[], int[]):zh.e");
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0032, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060 A[EDGE_INSN: B:32:0x0060->B:33:0x0060 BREAK  A[LOOP:2: B:20:0x0045->B:28:0x0045], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static d c(zh.b bVar, int i10, int i11, boolean z10, int i12, int i13, int i14, int i15) {
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        int i20;
        int i21;
        int i22 = i10;
        if (z10) {
            i16 = -1;
        } else {
            i16 = 1;
        }
        boolean z12 = z10;
        int i23 = i12;
        int i24 = 0;
        loop0: while (true) {
            if (i24 >= 2) {
                break;
            }
            while (true) {
                if (z12) {
                    if (i23 < i22) {
                        break;
                    }
                    if (z12 != bVar.c(i23, i13)) {
                        if (Math.abs(i12 - i23) > 2) {
                            i23 = i12;
                            break loop0;
                        }
                        i23 += i16;
                    }
                } else {
                    if (i23 >= i11) {
                        break;
                    }
                    if (z12 != bVar.c(i23, i13)) {
                        break;
                    }
                }
            }
            i16 = -i16;
            z12 = !z12;
            i24++;
        }
        int[] iArr = new int[8];
        if (z10) {
            i17 = 1;
        } else {
            i17 = -1;
        }
        boolean z13 = z10;
        int i25 = 0;
        int i26 = i23;
        while (true) {
            if (z10) {
                if (i26 >= i11) {
                    break;
                }
                if (i25 < 8) {
                    break;
                }
                if (bVar.c(i26, i13) == z13) {
                    iArr[i25] = iArr[i25] + 1;
                    i26 += i17;
                } else {
                    i25++;
                    z13 = !z13;
                }
            } else {
                if (i26 < i22) {
                    break;
                }
                if (i25 < 8) {
                }
            }
        }
        if (i25 != 8) {
            if (z10) {
                i22 = i11;
            }
            if (i26 != i22 || i25 != 7) {
                iArr = null;
            }
        }
        if (iArr == null) {
            return null;
        }
        int E = ac.g.E(iArr);
        if (z10) {
            i18 = i23 + E;
        } else {
            for (int i27 = 0; i27 < iArr.length / 2; i27++) {
                int i28 = iArr[i27];
                iArr[i27] = iArr[(iArr.length - 1) - i27];
                iArr[(iArr.length - 1) - i27] = i28;
            }
            int i29 = i23;
            i23 -= E;
            i18 = i29;
        }
        if (i14 - 2 <= E && E <= i15 + 2) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (!z11) {
            return null;
        }
        float[][] fArr = g.f23222a;
        float E2 = ac.g.E(iArr);
        int[] iArr2 = new int[8];
        int i30 = 0;
        int i31 = 0;
        for (int i32 = 0; i32 < 17; i32++) {
            float f10 = ((i32 * E2) / 17.0f) + (E2 / 34.0f);
            int i33 = iArr[i30] + i31;
            if (i33 <= f10) {
                i30++;
                i31 = i33;
            }
            iArr2[i30] = iArr2[i30] + 1;
        }
        long j10 = 0;
        for (int i34 = 0; i34 < 8; i34++) {
            for (int i35 = 0; i35 < iArr2[i34]; i35++) {
                long j11 = j10 << 1;
                if (i34 % 2 == 0) {
                    i21 = 1;
                } else {
                    i21 = 0;
                }
                j10 = j11 | i21;
            }
        }
        int i36 = (int) j10;
        int[] iArr3 = a7.g.f355v;
        int binarySearch = Arrays.binarySearch(iArr3, i36 & 262143);
        int[] iArr4 = a7.g.f356w;
        if (binarySearch < 0) {
            i19 = -1;
        } else {
            i19 = (iArr4[binarySearch] - 1) % 929;
        }
        if (i19 == -1) {
            i36 = -1;
        }
        if (i36 == -1) {
            int E3 = ac.g.E(iArr);
            float[] fArr2 = new float[8];
            if (E3 > 1) {
                for (int i37 = 0; i37 < 8; i37++) {
                    fArr2[i37] = iArr[i37] / E3;
                }
            }
            float f11 = Float.MAX_VALUE;
            i36 = -1;
            int i38 = 0;
            while (true) {
                float[][] fArr3 = g.f23222a;
                if (i38 >= fArr3.length) {
                    break;
                }
                float[] fArr4 = fArr3[i38];
                float f12 = 0.0f;
                for (int i39 = 0; i39 < 8; i39++) {
                    float f13 = fArr4[i39] - fArr2[i39];
                    f12 = (f13 * f13) + f12;
                    if (f12 >= f11) {
                        break;
                    }
                }
                if (f12 < f11) {
                    i36 = iArr3[i38];
                    f11 = f12;
                }
                i38++;
            }
        }
        if (Arrays.binarySearch(iArr3, i36 & 262143) < 0) {
            i20 = -1;
        } else {
            i20 = (iArr4[r1] - 1) % 929;
        }
        if (i20 == -1) {
            return null;
        }
        int[] iArr5 = new int[8];
        int i40 = 0;
        int i41 = 7;
        while (true) {
            int i42 = i36 & 1;
            if (i42 != i40) {
                i41--;
                if (i41 >= 0) {
                    i40 = i42;
                } else {
                    return new d(i23, i18, ((((iArr5[0] - iArr5[2]) + iArr5[4]) - iArr5[6]) + 9) % 9, i20);
                }
            }
            iArr5[i41] = iArr5[i41] + 1;
            i36 >>= 1;
        }
    }

    public static f d(zh.b bVar, c cVar, m mVar, boolean z10, int i10, int i11) {
        int i12;
        int i13;
        f fVar = new f(cVar, z10);
        for (int i14 = 0; i14 < 2; i14++) {
            if (i14 == 0) {
                i12 = 1;
            } else {
                i12 = -1;
            }
            int i15 = i12;
            int i16 = (int) mVar.f30824a;
            for (int i17 = (int) mVar.f30825b; i17 <= cVar.f23211i && i17 >= cVar.h; i17 += i15) {
                d c10 = c(bVar, 0, bVar.f38384a, z10, i16, i17, i10, i11);
                if (c10 != null) {
                    ((d[]) fVar.f37226c)[fVar.g(i17)] = c10;
                    if (z10) {
                        i13 = c10.f23212a;
                    } else {
                        i13 = c10.f23213b;
                    }
                    i16 = i13;
                }
            }
        }
        return fVar;
    }
}
