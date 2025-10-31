package ci;

import com.google.zxing.NotFoundException;
import di.c;
import java.util.List;
import java.util.Map;
import n6.s;
import sh.j;
import sh.k;
import sh.l;
import sh.m;
import yb.d3;
import yb.q3;
import zh.e;
import zh.g;

/* compiled from: DataMatrixReader.java */
/* loaded from: classes2.dex */
public final class a implements j {

    /* renamed from: b, reason: collision with root package name */
    public static final m[] f7437b = new m[0];

    /* renamed from: a, reason: collision with root package name */
    public final c f7438a = new c(0);

    @Override // sh.j
    public final k a(q3 q3Var) {
        return b(q3Var, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:93:0x0185, code lost:
    
        if ((r1.f(r11, r15) + r1.f(r12, r15)) > (r1.f(r11, r7) + r1.f(r12, r7))) goto L64;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b2  */
    @Override // sh.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final k b(q3 q3Var, Map<sh.b, ?> map) {
        char c10;
        m[] mVarArr;
        e eVar;
        int i10;
        c cVar = this.f7438a;
        if (map != null && map.containsKey(sh.b.PURE_BARCODE)) {
            zh.b e10 = q3Var.e();
            int[] f10 = e10.f();
            int[] d5 = e10.d();
            if (f10 != null && d5 != null) {
                int i11 = f10[0];
                int i12 = f10[1];
                while (true) {
                    i10 = e10.f38384a;
                    if (i11 >= i10 || !e10.c(i11, i12)) {
                        break;
                    }
                    i11++;
                }
                if (i11 != i10) {
                    int i13 = f10[0];
                    int i14 = i11 - i13;
                    if (i14 != 0) {
                        int i15 = f10[1];
                        int i16 = d5[1];
                        int i17 = ((d5[0] - i13) + 1) / i14;
                        int i18 = ((i16 - i15) + 1) / i14;
                        if (i17 > 0 && i18 > 0) {
                            int i19 = i14 / 2;
                            int i20 = i15 + i19;
                            int i21 = i13 + i19;
                            zh.b bVar = new zh.b(i17, i18);
                            for (int i22 = 0; i22 < i18; i22++) {
                                int i23 = (i22 * i14) + i20;
                                for (int i24 = 0; i24 < i17; i24++) {
                                    if (e10.c((i24 * i14) + i21, i23)) {
                                        bVar.g(i24, i22);
                                    }
                                }
                            }
                            eVar = cVar.c(bVar);
                            mVarArr = f7437b;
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
            s sVar = new s(q3Var.e());
            m[] b9 = ((ai.a) sVar.f24249b).b();
            m mVar = b9[0];
            m mVar2 = b9[1];
            m mVar3 = b9[3];
            m mVar4 = b9[2];
            int f11 = sVar.f(mVar, mVar2);
            int f12 = sVar.f(mVar2, mVar3);
            int f13 = sVar.f(mVar3, mVar4);
            int f14 = sVar.f(mVar4, mVar);
            m[] mVarArr2 = {mVar4, mVar, mVar2, mVar3};
            if (f11 > f12) {
                mVarArr2[0] = mVar;
                mVarArr2[1] = mVar2;
                mVarArr2[2] = mVar3;
                mVarArr2[3] = mVar4;
                f11 = f12;
            }
            if (f11 > f13) {
                mVarArr2[0] = mVar2;
                mVarArr2[1] = mVar3;
                mVarArr2[2] = mVar4;
                mVarArr2[3] = mVar;
            } else {
                f13 = f11;
            }
            if (f13 > f14) {
                mVarArr2[0] = mVar3;
                mVarArr2[1] = mVar4;
                mVarArr2[2] = mVar;
                mVarArr2[3] = mVar2;
            }
            m mVar5 = mVarArr2[0];
            m mVar6 = mVarArr2[1];
            m mVar7 = mVarArr2[2];
            m mVar8 = mVarArr2[3];
            int f15 = (sVar.f(mVar5, mVar8) + 1) << 2;
            if (sVar.f(s.e(mVar6, mVar7, f15), mVar5) < sVar.f(s.e(mVar7, mVar6, f15), mVar8)) {
                mVarArr2[0] = mVar5;
                mVarArr2[1] = mVar6;
                mVarArr2[2] = mVar7;
                c10 = 3;
                mVarArr2[3] = mVar8;
            } else {
                c10 = 3;
                mVarArr2[0] = mVar6;
                mVarArr2[1] = mVar7;
                mVarArr2[2] = mVar8;
                mVarArr2[3] = mVar5;
            }
            m mVar9 = mVarArr2[0];
            m mVar10 = mVarArr2[1];
            m mVar11 = mVarArr2[2];
            m mVar12 = mVarArr2[c10];
            int f16 = sVar.f(mVar9, mVar12);
            m e11 = s.e(mVar9, mVar10, (sVar.f(mVar10, mVar12) + 1) << 2);
            m e12 = s.e(mVar11, mVar10, (f16 + 1) << 2);
            int f17 = sVar.f(e11, mVar12);
            int f18 = sVar.f(e12, mVar12);
            float f19 = mVar11.f30824a;
            float f20 = mVar10.f30824a;
            float f21 = f17 + 1;
            float f22 = mVar12.f30824a;
            float f23 = mVar11.f30825b;
            float f24 = mVar10.f30825b;
            float f25 = mVar12.f30825b;
            m mVar13 = new m(((f19 - f20) / f21) + f22, ((f23 - f24) / f21) + f25);
            float f26 = mVar9.f30824a - f20;
            float f27 = f18 + 1;
            m mVar14 = new m((f26 / f27) + f22, ((mVar9.f30825b - f24) / f27) + f25);
            if (!sVar.b(mVar13)) {
                if (!sVar.b(mVar14)) {
                    mVar13 = null;
                    mVarArr2[3] = mVar13;
                    if (mVar13 != null) {
                        m mVar15 = mVarArr2[0];
                        m mVar16 = mVarArr2[1];
                        m mVar17 = mVarArr2[2];
                        int f28 = sVar.f(mVar15, mVar13) + 1;
                        m e13 = s.e(mVar15, mVar16, (sVar.f(mVar17, mVar13) + 1) << 2);
                        m e14 = s.e(mVar17, mVar16, f28 << 2);
                        int f29 = sVar.f(e13, mVar13) + 1;
                        int f30 = sVar.f(e14, mVar13) + 1;
                        if ((f29 & 1) == 1) {
                            f29++;
                        }
                        if ((f30 & 1) == 1) {
                            f30++;
                        }
                        float f31 = (((mVar15.f30824a + mVar16.f30824a) + mVar17.f30824a) + mVar13.f30824a) / 4.0f;
                        float f32 = (((mVar15.f30825b + mVar16.f30825b) + mVar17.f30825b) + mVar13.f30825b) / 4.0f;
                        m c11 = s.c(mVar15, f31, f32);
                        m c12 = s.c(mVar16, f31, f32);
                        m c13 = s.c(mVar17, f31, f32);
                        m c14 = s.c(mVar13, f31, f32);
                        int i25 = f30 << 2;
                        int i26 = f29 << 2;
                        m e15 = s.e(s.e(c11, c12, i25), c14, i26);
                        m e16 = s.e(s.e(c12, c11, i25), c13, i26);
                        m e17 = s.e(s.e(c13, c14, i25), c12, i26);
                        m e18 = s.e(s.e(c14, c13, i25), c11, i26);
                        int f33 = sVar.f(e15, e18) + 1;
                        int f34 = sVar.f(e17, e18) + 1;
                        if ((f33 & 1) == 1) {
                            f33++;
                        }
                        if ((f34 & 1) == 1) {
                            f34++;
                        }
                        if (f33 * 4 < f34 * 7 && f34 * 4 < f33 * 7) {
                            f33 = Math.max(f33, f34);
                            f34 = f33;
                        }
                        float f35 = f33 - 0.5f;
                        float f36 = f34 - 0.5f;
                        zh.b a10 = d3.a((zh.b) sVar.f24248a, f33, f34, g.a(0.5f, 0.5f, f35, 0.5f, f35, f36, 0.5f, f36, e15.f30824a, e15.f30825b, e18.f30824a, e18.f30825b, e17.f30824a, e17.f30825b, e16.f30824a, e16.f30825b));
                        q3 q3Var2 = new q3(2, a10, new m[]{e15, e16, e17, e18});
                        e c15 = cVar.c(a10);
                        mVarArr = (m[]) q3Var2.f37226c;
                        eVar = c15;
                    } else {
                        throw NotFoundException.f10502c;
                    }
                }
                mVar13 = mVar14;
                mVarArr2[3] = mVar13;
                if (mVar13 != null) {
                }
            } else {
                if (sVar.b(mVar14)) {
                }
                mVarArr2[3] = mVar13;
                if (mVar13 != null) {
                }
            }
        }
        k kVar = new k(eVar.f38392b, eVar.f38391a, mVarArr, sh.a.DATA_MATRIX);
        List<byte[]> list = eVar.f38393c;
        if (list != null) {
            kVar.b(l.BYTE_SEGMENTS, list);
        }
        String str = eVar.f38394d;
        if (str != null) {
            kVar.b(l.ERROR_CORRECTION_LEVEL, str);
        }
        return kVar;
    }

    @Override // sh.j
    public final void reset() {
    }
}
