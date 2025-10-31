package qi;

import ac.g;
import com.google.zxing.FormatException;
import com.google.zxing.NotFoundException;
import di.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ri.h;
import ri.i;
import sh.b;
import sh.j;
import sh.k;
import sh.l;
import sh.m;
import sh.n;
import si.d;
import yb.d3;
import yb.q3;
import zh.e;

/* compiled from: QRCodeReader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: b, reason: collision with root package name */
    public static final m[] f28491b = new m[0];

    /* renamed from: a, reason: collision with root package name */
    public final c f28492a = new c(1);

    @Override // sh.j
    public final k a(q3 q3Var) {
        return b(q3Var, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:212:0x02dc, code lost:
    
        if (r1 < r12) goto L168;
     */
    /* JADX WARN: Removed duplicated region for block: B:202:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0316 A[SYNTHETIC] */
    @Override // sh.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k b(q3 q3Var, Map<b, ?> map) {
        n nVar;
        boolean z10;
        ArrayList arrayList;
        si.c cVar;
        si.c cVar2;
        si.c cVar3;
        si.c cVar4;
        si.c cVar5;
        char c10;
        si.a aVar;
        float f10;
        float f11;
        float f12;
        int i10;
        m[] mVarArr;
        e d5;
        m[] mVarArr2;
        q3 q3Var2;
        zh.b bVar;
        float f13;
        si.c cVar6;
        float f14;
        ArrayList arrayList2;
        double d10;
        double abs;
        int i11;
        boolean z11;
        boolean z12;
        int i12;
        boolean z13;
        int i13;
        int abs2;
        boolean z14;
        int i14;
        int i15;
        c cVar7 = this.f28492a;
        boolean z15 = false;
        boolean z16 = true;
        if (map != null && map.containsKey(b.PURE_BARCODE)) {
            zh.b e10 = q3Var.e();
            int[] f15 = e10.f();
            int[] d11 = e10.d();
            if (f15 != null && d11 != null) {
                int i16 = f15[0];
                int i17 = f15[1];
                int i18 = 0;
                boolean z17 = true;
                while (true) {
                    i14 = e10.f38384a;
                    i15 = e10.f38385b;
                    if (i16 >= i14 || i17 >= i15) {
                        break;
                    }
                    if (z17 != e10.c(i16, i17)) {
                        i18++;
                        if (i18 == 5) {
                            break;
                        }
                        z17 = !z17;
                    }
                    i16++;
                    i17++;
                }
                if (i16 != i14 && i17 != i15) {
                    int i19 = f15[0];
                    float f16 = (i16 - i19) / 7.0f;
                    int i20 = f15[1];
                    int i21 = d11[1];
                    int i22 = d11[0];
                    if (i19 < i22 && i20 < i21) {
                        int i23 = i21 - i20;
                        if (i23 != i22 - i19 && (i22 = i19 + i23) >= i14) {
                            throw NotFoundException.f10502c;
                        }
                        int round = Math.round(((i22 - i19) + 1) / f16);
                        int round2 = Math.round((i23 + 1) / f16);
                        if (round > 0 && round2 > 0) {
                            if (round2 == round) {
                                int i24 = (int) (f16 / 2.0f);
                                int i25 = i20 + i24;
                                int i26 = i19 + i24;
                                int i27 = (((int) ((round - 1) * f16)) + i26) - i22;
                                if (i27 > 0) {
                                    if (i27 <= i24) {
                                        i26 -= i27;
                                    } else {
                                        throw NotFoundException.f10502c;
                                    }
                                }
                                int i28 = (((int) ((round2 - 1) * f16)) + i25) - i21;
                                if (i28 > 0) {
                                    if (i28 <= i24) {
                                        i25 -= i28;
                                    } else {
                                        throw NotFoundException.f10502c;
                                    }
                                }
                                zh.b bVar2 = new zh.b(round, round2);
                                for (int i29 = 0; i29 < round2; i29++) {
                                    int i30 = ((int) (i29 * f16)) + i25;
                                    for (int i31 = 0; i31 < round; i31++) {
                                        if (e10.c(((int) (i31 * f16)) + i26, i30)) {
                                            bVar2.g(i31, i29);
                                        }
                                    }
                                }
                                d5 = cVar7.d(bVar2, map);
                                mVarArr2 = f28491b;
                            } else {
                                throw NotFoundException.f10502c;
                            }
                        } else {
                            throw NotFoundException.f10502c;
                        }
                    } else {
                        throw NotFoundException.f10502c;
                    }
                } else {
                    throw NotFoundException.f10502c;
                }
            } else {
                throw NotFoundException.f10502c;
            }
        } else {
            zh.b e11 = q3Var.e();
            q3 q3Var3 = new q3(e11);
            if (map == null) {
                nVar = null;
            } else {
                nVar = (n) map.get(b.NEED_RESULT_POINT_CALLBACK);
            }
            q3Var3.f37226c = nVar;
            d dVar = new d(e11, nVar);
            if (map != null && map.containsKey(b.TRY_HARDER)) {
                z10 = true;
            } else {
                z10 = false;
            }
            int i32 = e11.f38385b;
            int i33 = (i32 * 3) / 388;
            if (i33 < 3 || z10) {
                i33 = 3;
            }
            int[] iArr = new int[5];
            int i34 = i33;
            int i35 = i33 - 1;
            int i36 = 1;
            int i37 = 0;
            while (true) {
                arrayList = dVar.f30839b;
                if (i35 >= i32 || z15) {
                    break;
                }
                Arrays.fill(iArr, i37);
                int i38 = i34;
                int i39 = i35;
                int i40 = i36;
                int i41 = i37;
                while (true) {
                    i11 = e11.f38384a;
                    if (i37 >= i11) {
                        break;
                    }
                    if (e11.c(i37, i39)) {
                        if ((i41 & 1) == i40) {
                            i41++;
                        }
                        iArr[i41] = iArr[i41] + i40;
                    } else {
                        if ((i41 & 1) == 0) {
                            if (i41 == 4) {
                                if (d.b(iArr)) {
                                    if (dVar.c(i39, i37, iArr)) {
                                        if (dVar.f30840c) {
                                            z15 = dVar.d();
                                            i41 = 0;
                                            i38 = 2;
                                        } else {
                                            if (arrayList.size() > 1) {
                                                Iterator it = arrayList.iterator();
                                                si.c cVar8 = null;
                                                while (it.hasNext()) {
                                                    si.c cVar9 = (si.c) it.next();
                                                    z13 = z15;
                                                    if (cVar9.f30836d >= 2) {
                                                        if (cVar8 == null) {
                                                            cVar8 = cVar9;
                                                        } else {
                                                            dVar.f30840c = true;
                                                            i13 = 2;
                                                            abs2 = ((int) (Math.abs(cVar8.f30824a - cVar9.f30824a) - Math.abs(cVar8.f30825b - cVar9.f30825b))) / 2;
                                                            break;
                                                        }
                                                    }
                                                    z15 = z13;
                                                }
                                            }
                                            z13 = z15;
                                            i13 = 2;
                                            abs2 = 0;
                                            if (abs2 > iArr[i13]) {
                                                i39 += (abs2 - r8) - 2;
                                                i37 = i11 - 1;
                                            }
                                            i41 = 0;
                                            i38 = i13;
                                            z15 = z13;
                                        }
                                        Arrays.fill(iArr, i41);
                                        i12 = 1;
                                        i40 = i12;
                                    } else {
                                        z12 = z15;
                                        iArr[0] = iArr[2];
                                        iArr[1] = iArr[3];
                                        iArr[2] = iArr[4];
                                        iArr[3] = 1;
                                        iArr[4] = 0;
                                        i12 = 1;
                                    }
                                } else {
                                    z12 = z15;
                                    iArr[0] = iArr[2];
                                    iArr[1] = iArr[3];
                                    iArr[2] = iArr[4];
                                    iArr[3] = 1;
                                    iArr[4] = 0;
                                    i12 = 1;
                                }
                                i41 = 3;
                                z15 = z12;
                                i40 = i12;
                            } else {
                                z11 = z15;
                                i40 = 1;
                                i41++;
                                iArr[i41] = iArr[i41] + 1;
                            }
                        } else {
                            z11 = z15;
                            iArr[i41] = iArr[i41] + i40;
                        }
                        z15 = z11;
                    }
                    i37 += i40;
                }
                boolean z18 = z15;
                if (d.b(iArr) && dVar.c(i39, i11, iArr)) {
                    int i42 = iArr[0];
                    if (dVar.f30840c) {
                        z15 = dVar.d();
                    } else {
                        z15 = z18;
                    }
                    i38 = i42;
                } else {
                    z15 = z18;
                }
                i35 = i39 + i38;
                i37 = 0;
                i36 = 1;
                i34 = i38;
            }
            if (arrayList.size() >= 3) {
                arrayList.sort(d.f30837f);
                si.c[] cVarArr = new si.c[3];
                int i43 = 0;
                double d12 = Double.MAX_VALUE;
                while (i43 < arrayList.size() - 2) {
                    si.c cVar10 = (si.c) arrayList.get(i43);
                    float f17 = cVar10.f30835c;
                    i43++;
                    int i44 = i43;
                    while (i44 < arrayList.size() - 1) {
                        si.c cVar11 = (si.c) arrayList.get(i44);
                        float f18 = cVar11.f30824a;
                        float f19 = cVar10.f30824a;
                        int i45 = i43;
                        double d13 = f19 - f18;
                        float f20 = cVar11.f30825b;
                        float f21 = cVar10.f30825b;
                        c cVar12 = cVar7;
                        double d14 = f21 - f20;
                        double d15 = (d14 * d14) + (d13 * d13);
                        i44++;
                        int i46 = i44;
                        d12 = d12;
                        while (i46 < arrayList.size()) {
                            si.c cVar13 = (si.c) arrayList.get(i46);
                            int i47 = i44;
                            if (cVar13.f30835c <= 1.4f * f17) {
                                float f22 = cVar11.f30824a;
                                f13 = f17;
                                float f23 = cVar13.f30824a;
                                q3Var2 = q3Var3;
                                bVar = e11;
                                double d16 = f22 - f23;
                                float f24 = cVar11.f30825b;
                                arrayList2 = arrayList;
                                float f25 = cVar13.f30825b;
                                cVar6 = cVar11;
                                double d17 = f24 - f25;
                                double d18 = (d17 * d17) + (d16 * d16);
                                double d19 = f19 - f23;
                                f14 = f21;
                                double d20 = f21 - f25;
                                double d21 = (d20 * d20) + (d19 * d19);
                                if (d15 < d18) {
                                    if (d18 > d21) {
                                        if (d15 < d21) {
                                            d10 = d15;
                                            d18 = d21;
                                            d21 = d18;
                                        } else {
                                            d18 = d21;
                                            d21 = d18;
                                            d10 = d18;
                                            d18 = d15;
                                        }
                                    } else {
                                        d10 = d15;
                                    }
                                    abs = Math.abs(d21 - (d10 * 2.0d)) + Math.abs(d21 - (d18 * 2.0d));
                                    if (abs >= d12) {
                                        cVarArr[0] = cVar10;
                                        cVarArr[1] = cVar6;
                                        cVarArr[2] = cVar13;
                                        d12 = abs;
                                    }
                                } else {
                                    if (d18 >= d21) {
                                        d18 = d21;
                                        d21 = d18;
                                    }
                                    d10 = d18;
                                    d18 = d21;
                                    d21 = d15;
                                    abs = Math.abs(d21 - (d10 * 2.0d)) + Math.abs(d21 - (d18 * 2.0d));
                                    if (abs >= d12) {
                                    }
                                }
                            } else {
                                q3Var2 = q3Var3;
                                bVar = e11;
                                f13 = f17;
                                cVar6 = cVar11;
                                f14 = f21;
                                arrayList2 = arrayList;
                            }
                            i46++;
                            i44 = i47;
                            f17 = f13;
                            q3Var3 = q3Var2;
                            e11 = bVar;
                            arrayList = arrayList2;
                            cVar11 = cVar6;
                            f21 = f14;
                        }
                        i43 = i45;
                        cVar7 = cVar12;
                    }
                }
                c cVar14 = cVar7;
                q3 q3Var4 = q3Var3;
                zh.b bVar3 = e11;
                if (d12 != Double.MAX_VALUE) {
                    float a10 = m.a(cVarArr[0], cVarArr[1]);
                    float a11 = m.a(cVarArr[1], cVarArr[2]);
                    float a12 = m.a(cVarArr[0], cVarArr[2]);
                    if (a11 >= a10 && a11 >= a12) {
                        cVar5 = cVarArr[0];
                        cVar4 = cVarArr[1];
                        cVar3 = cVarArr[2];
                    } else {
                        if (a12 >= a11 && a12 >= a10) {
                            cVar = cVarArr[1];
                            cVar2 = cVarArr[0];
                            cVar3 = cVarArr[2];
                        } else {
                            cVar = cVarArr[2];
                            cVar2 = cVarArr[0];
                            cVar3 = cVarArr[1];
                        }
                        si.c cVar15 = cVar;
                        cVar4 = cVar2;
                        cVar5 = cVar15;
                    }
                    float f26 = cVar5.f30824a;
                    float f27 = cVar3.f30824a - f26;
                    float f28 = cVar4.f30825b;
                    float f29 = cVar5.f30825b;
                    if (((f28 - f29) * f27) - ((cVar4.f30824a - f26) * (cVar3.f30825b - f29)) < 0.0f) {
                        c10 = 0;
                        si.c cVar16 = cVar3;
                        cVar3 = cVar4;
                        cVar4 = cVar16;
                    } else {
                        c10 = 0;
                    }
                    cVarArr[c10] = cVar4;
                    cVarArr[1] = cVar5;
                    cVarArr[2] = cVar3;
                    q3 q3Var5 = q3Var4;
                    float b9 = (q3Var5.b(cVar5, cVar4) + q3Var5.b(cVar5, cVar3)) / 2.0f;
                    if (b9 >= 1.0f) {
                        int A = ((g.A(m.a(cVar5, cVar4) / b9) + g.A(m.a(cVar5, cVar3) / b9)) / 2) + 7;
                        int i48 = A & 3;
                        if (i48 != 0) {
                            if (i48 == 2) {
                                A--;
                            } else if (i48 == 3) {
                                throw NotFoundException.f10502c;
                            }
                        } else {
                            A++;
                        }
                        int[] iArr2 = i.f29702e;
                        if (A % 4 == 1) {
                            try {
                                i c11 = i.c((A - 17) / 4);
                                int i49 = ((c11.f29704a * 4) + 17) - 7;
                                int length = c11.f29705b.length;
                                float f30 = cVar3.f30825b;
                                float f31 = cVar4.f30825b;
                                float f32 = cVar3.f30824a;
                                float f33 = cVar4.f30824a;
                                float f34 = cVar5.f30824a;
                                if (length > 0) {
                                    float f35 = 1.0f - (3.0f / i49);
                                    int a13 = (int) androidx.activity.b.a((f32 - f34) + f33, f34, f35, f34);
                                    int a14 = (int) androidx.activity.b.a((f30 - f29) + f31, f29, f35, f29);
                                    for (int i50 = 4; i50 <= 16; i50 <<= 1) {
                                        try {
                                            aVar = q3Var5.d(b9, i50, a13, a14);
                                            break;
                                        } catch (NotFoundException unused) {
                                        }
                                    }
                                }
                                aVar = null;
                                float f36 = A - 3.5f;
                                if (aVar != null) {
                                    f12 = f36 - 3.0f;
                                    f11 = aVar.f30824a;
                                    f10 = aVar.f30825b;
                                } else {
                                    f10 = (f30 - f29) + f31;
                                    f11 = (f32 - f34) + f33;
                                    f12 = f36;
                                }
                                zh.b a15 = d3.a(bVar3, A, A, zh.g.a(3.5f, 3.5f, f36, 3.5f, f12, f12, 3.5f, f36, cVar5.f30824a, cVar5.f30825b, cVar3.f30824a, cVar3.f30825b, f11, f10, cVar4.f30824a, cVar4.f30825b));
                                if (aVar == null) {
                                    i10 = 2;
                                    mVarArr = new m[]{cVar4, cVar5, cVar3};
                                    z16 = true;
                                } else {
                                    m[] mVarArr3 = {cVar4, cVar5, cVar3, aVar};
                                    z16 = true;
                                    i10 = 2;
                                    mVarArr = mVarArr3;
                                }
                                q3 q3Var6 = new q3(i10, a15, mVarArr);
                                d5 = cVar14.d(a15, map);
                                mVarArr2 = (m[]) q3Var6.f37226c;
                            } catch (IllegalArgumentException unused2) {
                                throw FormatException.a();
                            }
                        } else {
                            throw FormatException.a();
                        }
                    } else {
                        throw NotFoundException.f10502c;
                    }
                } else {
                    throw NotFoundException.f10502c;
                }
            } else {
                throw NotFoundException.f10502c;
            }
        }
        Object obj = d5.f38395e;
        if ((obj instanceof h) && ((h) obj).f29701a && mVarArr2 != null && mVarArr2.length >= 3) {
            z14 = false;
            m mVar = mVarArr2[0];
            mVarArr2[0] = mVarArr2[2];
            mVarArr2[2] = mVar;
        } else {
            z14 = false;
        }
        k kVar = new k(d5.f38392b, d5.f38391a, mVarArr2, sh.a.QR_CODE);
        List<byte[]> list = d5.f38393c;
        if (list != null) {
            kVar.b(l.BYTE_SEGMENTS, list);
        }
        String str = d5.f38394d;
        if (str != null) {
            kVar.b(l.ERROR_CORRECTION_LEVEL, str);
        }
        int i51 = d5.f38397g;
        int i52 = d5.f38396f;
        if (i52 < 0 || i51 < 0) {
            z16 = z14;
        }
        if (z16) {
            kVar.b(l.STRUCTURED_APPEND_SEQUENCE, Integer.valueOf(i51));
            kVar.b(l.STRUCTURED_APPEND_PARITY, Integer.valueOf(i52));
        }
        return kVar;
    }

    @Override // sh.j
    public final void reset() {
    }
}
