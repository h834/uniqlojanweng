package vh;

import ac.g;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.zxing.NotFoundException;
import com.google.zxing.common.reedsolomon.ReedSolomonException;
import sh.m;
import yb.d3;
import zh.b;

/* compiled from: Detector.java */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f33432g = {3808, 476, 2107, 1799};

    /* renamed from: a, reason: collision with root package name */
    public final b f33433a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f33434b;

    /* renamed from: c, reason: collision with root package name */
    public int f33435c;

    /* renamed from: d, reason: collision with root package name */
    public int f33436d;

    /* renamed from: e, reason: collision with root package name */
    public int f33437e;

    /* renamed from: f, reason: collision with root package name */
    public int f33438f;

    /* compiled from: Detector.java */
    /* renamed from: vh.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0480a {

        /* renamed from: a, reason: collision with root package name */
        public final int f33439a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33440b;

        public C0480a(int i10, int i11) {
            this.f33439a = i10;
            this.f33440b = i11;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("<");
            sb2.append(this.f33439a);
            sb2.append(' ');
            return androidx.activity.b.g(sb2, this.f33440b, '>');
        }
    }

    public a(b bVar) {
        this.f33433a = bVar;
    }

    public static m[] b(m[] mVarArr, int i10, int i11) {
        float f10 = i11 / (i10 * 2.0f);
        m mVar = mVarArr[0];
        float f11 = mVar.f30824a;
        m mVar2 = mVarArr[2];
        float f12 = mVar2.f30824a;
        float f13 = f11 - f12;
        float f14 = mVar.f30825b;
        float f15 = mVar2.f30825b;
        float f16 = f14 - f15;
        float f17 = (f11 + f12) / 2.0f;
        float f18 = (f14 + f15) / 2.0f;
        float f19 = f13 * f10;
        float f20 = f16 * f10;
        m mVar3 = new m(f17 + f19, f18 + f20);
        m mVar4 = new m(f17 - f19, f18 - f20);
        m mVar5 = mVarArr[1];
        float f21 = mVar5.f30824a;
        m mVar6 = mVarArr[3];
        float f22 = mVar6.f30824a;
        float f23 = f21 - f22;
        float f24 = mVar5.f30825b;
        float f25 = mVar6.f30825b;
        float f26 = f24 - f25;
        float f27 = (f21 + f22) / 2.0f;
        float f28 = (f24 + f25) / 2.0f;
        float f29 = f23 * f10;
        float f30 = f10 * f26;
        return new m[]{mVar3, new m(f27 + f29, f28 + f30), mVar4, new m(f27 - f29, f28 - f30)};
    }

    public final th.a a(boolean z10) {
        m mVar;
        m mVar2;
        m mVar3;
        m mVar4;
        m mVar5;
        m mVar6;
        m mVar7;
        m mVar8;
        C0480a c0480a;
        C0480a c0480a2;
        boolean z11;
        int i10;
        int i11;
        long j10;
        int i12;
        C0480a c0480a3;
        boolean z12;
        b bVar = this.f33433a;
        int i13 = 2;
        int i14 = -1;
        int i15 = 1;
        try {
            m[] b9 = new ai.a(bVar).b();
            mVar4 = b9[0];
            mVar3 = b9[1];
            mVar2 = b9[2];
            mVar = b9[3];
        } catch (NotFoundException unused) {
            int i16 = bVar.f38384a / 2;
            int i17 = bVar.f38385b / 2;
            int i18 = i17 - 7;
            int i19 = i16 + 7 + 1;
            int i20 = i19;
            int i21 = i18;
            while (true) {
                i21--;
                if (!f(i20, i21) || bVar.c(i20, i21)) {
                    break;
                }
                i20++;
            }
            int i22 = i20 - 1;
            int i23 = i21 + 1;
            while (f(i22, i23) && !bVar.c(i22, i23)) {
                i22++;
            }
            int i24 = i22 - 1;
            while (f(i24, i23) && !bVar.c(i24, i23)) {
                i23--;
            }
            m mVar9 = new m(i24, i23 + 1);
            int i25 = i17 + 7;
            int i26 = i25;
            while (true) {
                i26++;
                if (!f(i19, i26) || bVar.c(i19, i26)) {
                    break;
                }
                i19++;
            }
            int i27 = i19 - 1;
            int i28 = i26 - 1;
            while (f(i27, i28) && !bVar.c(i27, i28)) {
                i27++;
            }
            int i29 = i27 - 1;
            while (f(i29, i28) && !bVar.c(i29, i28)) {
                i28++;
            }
            m mVar10 = new m(i29, i28 - 1);
            int i30 = i16 - 7;
            int i31 = i30 - 1;
            while (true) {
                i25++;
                if (!f(i31, i25) || bVar.c(i31, i25)) {
                    break;
                }
                i31--;
            }
            int i32 = i31 + 1;
            int i33 = i25 - 1;
            while (f(i32, i33) && !bVar.c(i32, i33)) {
                i32--;
            }
            int i34 = i32 + 1;
            while (f(i34, i33) && !bVar.c(i34, i33)) {
                i33++;
            }
            m mVar11 = new m(i34, i33 - 1);
            do {
                i30--;
                i18--;
                if (!f(i30, i18)) {
                    break;
                }
            } while (!bVar.c(i30, i18));
            int i35 = i30 + 1;
            int i36 = i18 + 1;
            while (f(i35, i36) && !bVar.c(i35, i36)) {
                i35--;
            }
            int i37 = i35 + 1;
            while (f(i37, i36) && !bVar.c(i37, i36)) {
                i36--;
            }
            mVar = new m(i37, i36 + 1);
            mVar2 = mVar11;
            mVar3 = mVar10;
            mVar4 = mVar9;
        }
        int A = g.A((((mVar4.f30824a + mVar.f30824a) + mVar3.f30824a) + mVar2.f30824a) / 4.0f);
        int A2 = g.A((((mVar4.f30825b + mVar.f30825b) + mVar3.f30825b) + mVar2.f30825b) / 4.0f);
        try {
            m[] b10 = new ai.a(bVar, 15, A, A2).b();
            mVar6 = b10[0];
            mVar8 = b10[1];
            mVar7 = b10[2];
            mVar5 = b10[3];
        } catch (NotFoundException unused2) {
            int i38 = A2 - 7;
            int i39 = A + 7 + 1;
            int i40 = i39;
            int i41 = i38;
            while (true) {
                i41--;
                if (!f(i40, i41) || bVar.c(i40, i41)) {
                    break;
                }
                i40++;
            }
            int i42 = i40 - 1;
            int i43 = i41 + 1;
            while (f(i42, i43) && !bVar.c(i42, i43)) {
                i42++;
            }
            int i44 = i42 - 1;
            while (f(i44, i43) && !bVar.c(i44, i43)) {
                i43--;
            }
            m mVar12 = new m(i44, i43 + 1);
            int i45 = A2 + 7;
            int i46 = i45;
            while (true) {
                i46++;
                if (!f(i39, i46) || bVar.c(i39, i46)) {
                    break;
                }
                i39++;
            }
            int i47 = i39 - 1;
            int i48 = i46 - 1;
            while (f(i47, i48) && !bVar.c(i47, i48)) {
                i47++;
            }
            int i49 = i47 - 1;
            while (f(i49, i48) && !bVar.c(i49, i48)) {
                i48++;
            }
            m mVar13 = new m(i49, i48 - 1);
            int i50 = A - 7;
            int i51 = i50 - 1;
            while (true) {
                i45++;
                if (!f(i51, i45) || bVar.c(i51, i45)) {
                    break;
                }
                i51--;
            }
            int i52 = i51 + 1;
            int i53 = i45 - 1;
            while (f(i52, i53) && !bVar.c(i52, i53)) {
                i52--;
            }
            int i54 = i52 + 1;
            while (f(i54, i53) && !bVar.c(i54, i53)) {
                i53++;
            }
            m mVar14 = new m(i54, i53 - 1);
            do {
                i50--;
                i38--;
                if (!f(i50, i38)) {
                    break;
                }
            } while (!bVar.c(i50, i38));
            int i55 = i50 + 1;
            int i56 = i38 + 1;
            while (f(i55, i56) && !bVar.c(i55, i56)) {
                i55--;
            }
            int i57 = i55 + 1;
            while (f(i57, i56) && !bVar.c(i57, i56)) {
                i56--;
            }
            mVar5 = new m(i57, i56 + 1);
            mVar6 = mVar12;
            mVar7 = mVar14;
            mVar8 = mVar13;
        }
        C0480a c0480a4 = new C0480a(g.A((((mVar6.f30824a + mVar5.f30824a) + mVar8.f30824a) + mVar7.f30824a) / 4.0f), g.A((((mVar6.f30825b + mVar5.f30825b) + mVar8.f30825b) + mVar7.f30825b) / 4.0f));
        this.f33437e = 1;
        boolean z13 = true;
        C0480a c0480a5 = c0480a4;
        C0480a c0480a6 = c0480a5;
        C0480a c0480a7 = c0480a6;
        while (true) {
            if (this.f33437e < 9) {
                C0480a e10 = e(c0480a4, z13, i15, i14);
                C0480a e11 = e(c0480a5, z13, i15, i15);
                C0480a e12 = e(c0480a6, z13, i14, i15);
                C0480a e13 = e(c0480a7, z13, i14, i14);
                if (this.f33437e > i13) {
                    int i58 = e13.f33439a;
                    int i59 = e10.f33439a;
                    double d5 = i58 - i59;
                    int i60 = e13.f33440b;
                    int i61 = e10.f33440b;
                    c0480a3 = e13;
                    c0480a = c0480a5;
                    c0480a2 = c0480a6;
                    double d10 = i60 - i61;
                    float sqrt = ((float) Math.sqrt((d10 * d10) + (d5 * d5))) * this.f33437e;
                    double d11 = c0480a7.f33439a - c0480a4.f33439a;
                    double d12 = c0480a7.f33440b - c0480a4.f33440b;
                    double sqrt2 = sqrt / (((float) Math.sqrt((d12 * d12) + (d11 * d11))) * (this.f33437e + 2));
                    if (sqrt2 < 0.75d || sqrt2 > 1.25d) {
                        break;
                    }
                    C0480a c0480a8 = new C0480a(i59 - 3, i61 + 3);
                    C0480a c0480a9 = new C0480a(e11.f33439a - 3, e11.f33440b - 3);
                    C0480a c0480a10 = new C0480a(e12.f33439a + 3, e12.f33440b - 3);
                    C0480a c0480a11 = new C0480a(i58 + 3, i60 + 3);
                    int c10 = c(c0480a11, c0480a8);
                    if (c10 != 0 && c(c0480a8, c0480a9) == c10 && c(c0480a9, c0480a10) == c10 && c(c0480a10, c0480a11) == c10) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        break;
                    }
                } else {
                    c0480a3 = e13;
                }
                z13 = !z13;
                this.f33437e++;
                c0480a4 = e10;
                c0480a5 = e11;
                c0480a6 = e12;
                c0480a7 = c0480a3;
                i13 = 2;
                i14 = -1;
                i15 = 1;
            } else {
                c0480a = c0480a5;
                c0480a2 = c0480a6;
                break;
            }
        }
        int i62 = this.f33437e;
        if (i62 != 5 && i62 != 7) {
            throw NotFoundException.f10502c;
        }
        if (i62 == 5) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f33434b = z11;
        C0480a c0480a12 = c0480a;
        C0480a c0480a13 = c0480a2;
        int i63 = i62 * 2;
        m[] b11 = b(new m[]{new m(c0480a4.f33439a + 0.5f, c0480a4.f33440b - 0.5f), new m(c0480a12.f33439a + 0.5f, c0480a12.f33440b + 0.5f), new m(c0480a13.f33439a - 0.5f, c0480a13.f33440b + 0.5f), new m(c0480a7.f33439a - 0.5f, c0480a7.f33440b - 0.5f)}, i63 - 3, i63);
        if (z10) {
            m mVar15 = b11[0];
            b11[0] = b11[2];
            b11[2] = mVar15;
        }
        if (g(b11[0]) && g(b11[1]) && g(b11[2]) && g(b11[3])) {
            int i64 = this.f33437e * 2;
            int i65 = 0;
            int[] iArr = {h(b11[0], b11[1], i64), h(b11[1], b11[2], i64), h(b11[2], b11[3], i64), h(b11[3], b11[0], i64)};
            int i66 = 0;
            for (int i67 = 0; i67 < 4; i67++) {
                int i68 = iArr[i67];
                i66 = (i66 << 3) + ((i68 >> (i64 - 2)) << 1) + (i68 & 1);
            }
            int i69 = ((i66 & 1) << 11) + (i66 >> 1);
            for (int i70 = 0; i70 < 4; i70++) {
                if (Integer.bitCount(f33432g[i70] ^ i69) <= 2) {
                    this.f33438f = i70;
                    long j11 = 0;
                    int i71 = 0;
                    while (true) {
                        i10 = 10;
                        if (i71 >= 4) {
                            break;
                        }
                        int i72 = iArr[(this.f33438f + i71) % 4];
                        if (this.f33434b) {
                            j10 = j11 << 7;
                            i12 = (i72 >> 1) & ModuleDescriptor.MODULE_VERSION;
                        } else {
                            j10 = j11 << 10;
                            i12 = ((i72 >> 2) & 992) + ((i72 >> 1) & 31);
                        }
                        j11 = j10 + i12;
                        i71++;
                    }
                    if (this.f33434b) {
                        i10 = 7;
                        i11 = 2;
                    } else {
                        i11 = 4;
                    }
                    int i73 = i10 - i11;
                    int[] iArr2 = new int[i10];
                    while (true) {
                        i10--;
                        if (i10 >= 0) {
                            iArr2[i10] = ((int) j11) & 15;
                            j11 >>= 4;
                        } else {
                            try {
                                break;
                            } catch (ReedSolomonException unused3) {
                                throw NotFoundException.f10502c;
                            }
                        }
                    }
                    new l2.m(bi.a.f6814k).a(iArr2, i73);
                    for (int i74 = 0; i74 < i11; i74++) {
                        i65 = (i65 << 4) + iArr2[i74];
                    }
                    if (this.f33434b) {
                        this.f33435c = (i65 >> 6) + 1;
                        this.f33436d = (i65 & 63) + 1;
                    } else {
                        this.f33435c = (i65 >> 11) + 1;
                        this.f33436d = (i65 & 2047) + 1;
                    }
                    int i75 = this.f33438f;
                    m mVar16 = b11[i75 % 4];
                    m mVar17 = b11[(i75 + 1) % 4];
                    m mVar18 = b11[(i75 + 2) % 4];
                    m mVar19 = b11[(i75 + 3) % 4];
                    int d13 = d();
                    float f10 = d13 / 2.0f;
                    float f11 = this.f33437e;
                    float f12 = f10 - f11;
                    float f13 = f10 + f11;
                    return new th.a(d3.a(bVar, d13, d13, zh.g.a(f12, f12, f13, f12, f13, f13, f12, f13, mVar16.f30824a, mVar16.f30825b, mVar17.f30824a, mVar17.f30825b, mVar18.f30824a, mVar18.f30825b, mVar19.f30824a, mVar19.f30825b)), b(b11, this.f33437e * 2, d()), this.f33434b, this.f33436d, this.f33435c);
                }
            }
            throw NotFoundException.f10502c;
        }
        throw NotFoundException.f10502c;
    }

    public final int c(C0480a c0480a, C0480a c0480a2) {
        int i10 = c0480a.f33439a;
        double d5 = i10 - c0480a2.f33439a;
        int i11 = c0480a.f33440b;
        double d10 = i11 - c0480a2.f33440b;
        float sqrt = (float) Math.sqrt((d10 * d10) + (d5 * d5));
        float f10 = (r1 - i10) / sqrt;
        float f11 = (r13 - i11) / sqrt;
        float f12 = i10;
        float f13 = i11;
        b bVar = this.f33433a;
        boolean c10 = bVar.c(i10, i11);
        int ceil = (int) Math.ceil(sqrt);
        boolean z10 = false;
        int i12 = 0;
        for (int i13 = 0; i13 < ceil; i13++) {
            f12 += f10;
            f13 += f11;
            if (bVar.c(g.A(f12), g.A(f13)) != c10) {
                i12++;
            }
        }
        float f14 = i12 / sqrt;
        if (f14 > 0.1f && f14 < 0.9f) {
            return 0;
        }
        if (f14 <= 0.1f) {
            z10 = true;
        }
        if (z10 == c10) {
            return 1;
        }
        return -1;
    }

    public final int d() {
        if (this.f33434b) {
            return (this.f33435c * 4) + 11;
        }
        int i10 = this.f33435c;
        if (i10 <= 4) {
            return (i10 * 4) + 15;
        }
        return ((((i10 - 4) / 8) + 1) * 2) + (i10 * 4) + 15;
    }

    public final C0480a e(C0480a c0480a, boolean z10, int i10, int i11) {
        b bVar;
        int i12 = c0480a.f33439a + i10;
        int i13 = c0480a.f33440b;
        while (true) {
            i13 += i11;
            boolean f10 = f(i12, i13);
            bVar = this.f33433a;
            if (!f10 || bVar.c(i12, i13) != z10) {
                break;
            }
            i12 += i10;
        }
        int i14 = i12 - i10;
        int i15 = i13 - i11;
        while (f(i14, i15) && bVar.c(i14, i15) == z10) {
            i14 += i10;
        }
        int i16 = i14 - i10;
        while (f(i16, i15) && bVar.c(i16, i15) == z10) {
            i15 += i11;
        }
        return new C0480a(i16, i15 - i11);
    }

    public final boolean f(int i10, int i11) {
        if (i10 >= 0) {
            b bVar = this.f33433a;
            if (i10 < bVar.f38384a && i11 > 0 && i11 < bVar.f38385b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean g(m mVar) {
        return f(g.A(mVar.f30824a), g.A(mVar.f30825b));
    }

    public final int h(m mVar, m mVar2, int i10) {
        double d5 = mVar.f30824a - mVar2.f30824a;
        float f10 = mVar.f30825b;
        float f11 = mVar2.f30825b;
        double d10 = f10 - f11;
        float sqrt = (float) Math.sqrt((d10 * d10) + (d5 * d5));
        float f12 = sqrt / i10;
        float f13 = mVar2.f30824a;
        float f14 = mVar.f30824a;
        float f15 = ((f13 - f14) * f12) / sqrt;
        float f16 = ((f11 - f10) * f12) / sqrt;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            float f17 = i12;
            if (this.f33433a.c(g.A((f17 * f15) + f14), g.A((f17 * f16) + f10))) {
                i11 |= 1 << ((i10 - i12) - 1);
            }
        }
        return i11;
    }
}
