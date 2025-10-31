package b3;

import java.util.Arrays;

/* compiled from: NalUnitUtil.java */
/* loaded from: classes.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f6390a = {0, 0, 0, 1};

    /* renamed from: b, reason: collision with root package name */
    public static final float[] f6391b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* renamed from: c, reason: collision with root package name */
    public static final Object f6392c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static int[] f6393d = new int[10];

    /* compiled from: NalUnitUtil.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f6394a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f6395b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6396c;

        /* renamed from: d, reason: collision with root package name */
        public final int f6397d;

        /* renamed from: e, reason: collision with root package name */
        public final int[] f6398e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6399f;

        /* renamed from: g, reason: collision with root package name */
        public final int f6400g;
        public final int h;

        /* renamed from: i, reason: collision with root package name */
        public final float f6401i;

        /* renamed from: j, reason: collision with root package name */
        public final int f6402j;

        /* renamed from: k, reason: collision with root package name */
        public final int f6403k;

        /* renamed from: l, reason: collision with root package name */
        public final int f6404l;

        public a(int i10, boolean z10, int i11, int i12, int[] iArr, int i13, int i14, int i15, float f10, int i16, int i17, int i18) {
            this.f6394a = i10;
            this.f6395b = z10;
            this.f6396c = i11;
            this.f6397d = i12;
            this.f6398e = iArr;
            this.f6399f = i13;
            this.f6400g = i14;
            this.h = i15;
            this.f6401i = f10;
            this.f6402j = i16;
            this.f6403k = i17;
            this.f6404l = i18;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final int f6405a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f6406b;

        public b(int i10, int i11, boolean z10) {
            this.f6405a = i11;
            this.f6406b = z10;
        }
    }

    /* compiled from: NalUnitUtil.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f6407a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6408b;

        /* renamed from: c, reason: collision with root package name */
        public final int f6409c;

        /* renamed from: d, reason: collision with root package name */
        public final int f6410d;

        /* renamed from: e, reason: collision with root package name */
        public final int f6411e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6412f;

        /* renamed from: g, reason: collision with root package name */
        public final float f6413g;
        public final boolean h;

        /* renamed from: i, reason: collision with root package name */
        public final boolean f6414i;

        /* renamed from: j, reason: collision with root package name */
        public final int f6415j;

        /* renamed from: k, reason: collision with root package name */
        public final int f6416k;

        /* renamed from: l, reason: collision with root package name */
        public final int f6417l;

        /* renamed from: m, reason: collision with root package name */
        public final boolean f6418m;

        public c(int i10, int i11, int i12, int i13, int i14, int i15, float f10, boolean z10, boolean z11, int i16, int i17, int i18, boolean z12) {
            this.f6407a = i10;
            this.f6408b = i11;
            this.f6409c = i12;
            this.f6410d = i13;
            this.f6411e = i14;
            this.f6412f = i15;
            this.f6413g = f10;
            this.h = z10;
            this.f6414i = z11;
            this.f6415j = i16;
            this.f6416k = i17;
            this.f6417l = i18;
            this.f6418m = z12;
        }
    }

    public static void a(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int b(byte[] bArr, int i10, int i11, boolean[] zArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        int i12 = i11 - i10;
        boolean z13 = false;
        if (i12 >= 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        if (i12 == 0) {
            return i11;
        }
        if (zArr[0]) {
            a(zArr);
            return i10 - 3;
        }
        if (i12 > 1 && zArr[1] && bArr[i10] == 1) {
            a(zArr);
            return i10 - 2;
        }
        if (i12 > 2 && zArr[2] && bArr[i10] == 0 && bArr[i10 + 1] == 1) {
            a(zArr);
            return i10 - 1;
        }
        int i13 = i11 - 1;
        int i14 = i10 + 2;
        while (i14 < i13) {
            byte b9 = bArr[i14];
            if ((b9 & 254) == 0) {
                int i15 = i14 - 2;
                if (bArr[i15] == 0 && bArr[i14 - 1] == 0 && b9 == 1) {
                    a(zArr);
                    return i15;
                }
                i14 -= 2;
            }
            i14 += 3;
        }
        if (i12 <= 2 ? i12 != 2 ? !zArr[1] || bArr[i13] != 1 : !zArr[2] || bArr[i11 - 2] != 0 || bArr[i13] != 1 : bArr[i11 - 3] != 0 || bArr[i11 - 2] != 0 || bArr[i13] != 1) {
            z11 = false;
        } else {
            z11 = true;
        }
        zArr[0] = z11;
        if (i12 <= 1 ? !(!zArr[2] || bArr[i13] != 0) : !(bArr[i11 - 2] != 0 || bArr[i13] != 0)) {
            z12 = true;
        } else {
            z12 = false;
        }
        zArr[1] = z12;
        if (bArr[i13] == 0) {
            z13 = true;
        }
        zArr[2] = z13;
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0338  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static a c(byte[] bArr, int i10, int i11) {
        int i12;
        float f10;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z10;
        int i18;
        int i19;
        int i20;
        int[] iArr;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26 = 2;
        b0 b0Var = new b0(bArr, i10 + 2, i11);
        b0Var.l(4);
        int g4 = b0Var.g(3);
        b0Var.k();
        int g10 = b0Var.g(2);
        boolean f11 = b0Var.f();
        int g11 = b0Var.g(5);
        int i27 = 0;
        for (int i28 = 0; i28 < 32; i28++) {
            if (b0Var.f()) {
                i27 |= 1 << i28;
            }
        }
        int i29 = 6;
        int[] iArr2 = new int[6];
        for (int i30 = 0; i30 < 6; i30++) {
            iArr2[i30] = b0Var.g(8);
        }
        int g12 = b0Var.g(8);
        int i31 = 0;
        for (int i32 = 0; i32 < g4; i32++) {
            if (b0Var.f()) {
                i31 += 89;
            }
            if (b0Var.f()) {
                i31 += 8;
            }
        }
        b0Var.l(i31);
        if (g4 > 0) {
            b0Var.l((8 - g4) * 2);
        }
        b0Var.h();
        int h = b0Var.h();
        if (h == 3) {
            b0Var.k();
        }
        int h10 = b0Var.h();
        int h11 = b0Var.h();
        if (b0Var.f()) {
            int h12 = b0Var.h();
            int h13 = b0Var.h();
            int h14 = b0Var.h();
            int h15 = b0Var.h();
            if (h != 1 && h != 2) {
                i24 = 1;
            } else {
                i24 = 2;
            }
            if (h == 1) {
                i25 = 2;
            } else {
                i25 = 1;
            }
            h10 -= (h12 + h13) * i24;
            h11 -= (h14 + h15) * i25;
        }
        b0Var.h();
        b0Var.h();
        int h16 = b0Var.h();
        if (b0Var.f()) {
            i12 = 0;
        } else {
            i12 = g4;
        }
        for (int i33 = i12; i33 <= g4; i33++) {
            b0Var.h();
            b0Var.h();
            b0Var.h();
        }
        b0Var.h();
        b0Var.h();
        b0Var.h();
        b0Var.h();
        b0Var.h();
        b0Var.h();
        if (b0Var.f() && b0Var.f()) {
            int i34 = 0;
            int i35 = 4;
            while (i34 < i35) {
                int i36 = 0;
                while (i36 < i29) {
                    if (!b0Var.f()) {
                        b0Var.h();
                    } else {
                        int min = Math.min(64, 1 << ((i34 << 1) + 4));
                        if (i34 > 1) {
                            b0Var.i();
                        }
                        for (int i37 = 0; i37 < min; i37++) {
                            b0Var.i();
                        }
                    }
                    if (i34 == 3) {
                        i23 = 3;
                    } else {
                        i23 = 1;
                    }
                    i36 += i23;
                    i29 = 6;
                }
                i34++;
                i35 = 4;
                i29 = 6;
                i26 = 2;
            }
        }
        b0Var.l(i26);
        if (b0Var.f()) {
            b0Var.l(8);
            b0Var.h();
            b0Var.h();
            b0Var.k();
        }
        int h17 = b0Var.h();
        int i38 = 0;
        int[] iArr3 = new int[0];
        int[] iArr4 = new int[0];
        boolean z11 = true;
        int i39 = -1;
        int i40 = -1;
        while (i38 < h17) {
            if (i38 != 0 && b0Var.f()) {
                z10 = z11;
            } else {
                z10 = false;
            }
            if (z10) {
                i18 = h17;
                int i41 = i39 + i40;
                int h18 = (1 - ((b0Var.f() ? 1 : 0) * 2)) * (b0Var.h() + 1);
                i22 = h10;
                int i42 = i41 + 1;
                i21 = g12;
                boolean[] zArr = new boolean[i42];
                iArr = iArr2;
                for (int i43 = 0; i43 <= i41; i43++) {
                    if (!b0Var.f()) {
                        zArr[i43] = b0Var.f();
                    } else {
                        zArr[i43] = true;
                    }
                }
                int[] iArr5 = new int[i42];
                int[] iArr6 = new int[i42];
                int i44 = 0;
                for (int i45 = i40 - 1; i45 >= 0; i45--) {
                    int i46 = iArr4[i45] + h18;
                    if (i46 < 0 && zArr[i39 + i45]) {
                        iArr5[i44] = i46;
                        i44++;
                    }
                }
                if (h18 < 0 && zArr[i41]) {
                    iArr5[i44] = h18;
                    i44++;
                }
                i20 = i27;
                i19 = g11;
                int i47 = i44;
                for (int i48 = 0; i48 < i39; i48++) {
                    int i49 = iArr3[i48] + h18;
                    if (i49 < 0 && zArr[i48]) {
                        iArr5[i47] = i49;
                        i47++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr5, i47);
                int i50 = 0;
                for (int i51 = i39 - 1; i51 >= 0; i51--) {
                    int i52 = iArr3[i51] + h18;
                    if (i52 > 0 && zArr[i51]) {
                        iArr6[i50] = i52;
                        i50++;
                    }
                }
                if (h18 > 0 && zArr[i41]) {
                    iArr6[i50] = h18;
                    i50++;
                }
                int i53 = i50;
                for (int i54 = 0; i54 < i40; i54++) {
                    int i55 = iArr4[i54] + h18;
                    if (i55 > 0 && zArr[i39 + i54]) {
                        iArr6[i53] = i55;
                        i53++;
                    }
                }
                iArr4 = Arrays.copyOf(iArr6, i53);
                i40 = i53;
                i39 = i47;
                iArr3 = copyOf;
            } else {
                i18 = h17;
                i19 = g11;
                i20 = i27;
                iArr = iArr2;
                i21 = g12;
                i22 = h10;
                int h19 = b0Var.h();
                int h20 = b0Var.h();
                int[] iArr7 = new int[h19];
                for (int i56 = 0; i56 < h19; i56++) {
                    iArr7[i56] = b0Var.h() + 1;
                    b0Var.k();
                }
                int i57 = 1;
                int[] iArr8 = new int[h20];
                int i58 = 0;
                while (i58 < h20) {
                    iArr8[i58] = b0Var.h() + i57;
                    b0Var.k();
                    i58++;
                    i57 = 1;
                }
                i39 = h19;
                i40 = h20;
                iArr3 = iArr7;
                iArr4 = iArr8;
            }
            i38++;
            h10 = i22;
            g12 = i21;
            g11 = i19;
            iArr2 = iArr;
            i27 = i20;
            h17 = i18;
            z11 = true;
        }
        int i59 = g11;
        int i60 = i27;
        int[] iArr9 = iArr2;
        int i61 = g12;
        int i62 = h10;
        if (b0Var.f()) {
            for (int i63 = 0; i63 < b0Var.h(); i63++) {
                b0Var.l(h16 + 4 + 1);
            }
        }
        int i64 = 1;
        b0Var.l(2);
        float f12 = 1.0f;
        if (b0Var.f()) {
            if (b0Var.f()) {
                int g13 = b0Var.g(8);
                if (g13 == 255) {
                    int g14 = b0Var.g(16);
                    int g15 = b0Var.g(16);
                    if (g14 != 0 && g15 != 0) {
                        f12 = g14 / g15;
                    }
                } else if (g13 < 17) {
                    f12 = f6391b[g13];
                } else {
                    androidx.activity.b.n("Unexpected aspect_ratio_idc value: ", g13, "NalUnitUtil");
                }
            }
            if (b0Var.f()) {
                b0Var.k();
            }
            if (b0Var.f()) {
                b0Var.l(3);
                boolean f13 = b0Var.f();
                if (b0Var.f()) {
                    int g16 = b0Var.g(8);
                    int g17 = b0Var.g(8);
                    b0Var.l(8);
                    i17 = androidx.media3.common.e.a(g16);
                    if (!f13) {
                        i64 = 2;
                    }
                    i14 = androidx.media3.common.e.b(g17);
                    if (b0Var.f()) {
                        b0Var.h();
                        b0Var.h();
                    }
                    b0Var.k();
                    if (b0Var.f()) {
                        h11 *= 2;
                    }
                    i16 = i64;
                    f10 = f12;
                    i13 = h11;
                    i15 = i17;
                }
            }
            i64 = -1;
            i14 = -1;
            i17 = -1;
            if (b0Var.f()) {
            }
            b0Var.k();
            if (b0Var.f()) {
            }
            i16 = i64;
            f10 = f12;
            i13 = h11;
            i15 = i17;
        } else {
            f10 = 1.0f;
            i13 = h11;
            i14 = -1;
            i15 = -1;
            i16 = -1;
        }
        return new a(g10, f11, i59, i60, iArr9, i61, i62, i13, f10, i15, i16, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c d(byte[] bArr, int i10, int i11) {
        int h;
        boolean z10;
        boolean z11;
        int i12;
        int i13;
        int i14;
        boolean z12;
        int i15;
        boolean f10;
        float f11;
        float f12;
        int g4;
        int i16;
        int i17;
        b0 b0Var = new b0(bArr, i10 + 1, i11);
        int g10 = b0Var.g(8);
        int g11 = b0Var.g(8);
        int g12 = b0Var.g(8);
        int h10 = b0Var.h();
        if (g10 != 100 && g10 != 110 && g10 != 122 && g10 != 244 && g10 != 44 && g10 != 83 && g10 != 86 && g10 != 118 && g10 != 128 && g10 != 138) {
            h = 1;
            z11 = false;
        } else {
            h = b0Var.h();
            if (h == 3) {
                z10 = b0Var.f();
            } else {
                z10 = false;
            }
            b0Var.h();
            b0Var.h();
            b0Var.k();
            if (b0Var.f()) {
                if (h != 3) {
                    i12 = 8;
                } else {
                    i12 = 12;
                }
                for (int i18 = 0; i18 < i12; i18++) {
                    if (b0Var.f()) {
                        if (i18 < 6) {
                            i13 = 16;
                        } else {
                            i13 = 64;
                        }
                        int i19 = 8;
                        int i20 = 8;
                        for (int i21 = 0; i21 < i13; i21++) {
                            if (i19 != 0) {
                                i19 = ((b0Var.i() + i20) + 256) % 256;
                            }
                            if (i19 != 0) {
                                i20 = i19;
                            }
                        }
                    }
                }
            }
            z11 = z10;
        }
        int h11 = b0Var.h() + 4;
        int h12 = b0Var.h();
        if (h12 == 0) {
            i14 = b0Var.h() + 4;
        } else {
            if (h12 == 1) {
                boolean f13 = b0Var.f();
                b0Var.i();
                b0Var.i();
                long h13 = b0Var.h();
                for (int i22 = 0; i22 < h13; i22++) {
                    b0Var.h();
                }
                z12 = f13;
                i15 = 0;
                b0Var.h();
                b0Var.k();
                int h14 = b0Var.h() + 1;
                int h15 = b0Var.h() + 1;
                f10 = b0Var.f();
                int i23 = 2 - (f10 ? 1 : 0);
                int i24 = h15 * i23;
                if (!f10) {
                    b0Var.k();
                }
                b0Var.k();
                int i25 = h14 * 16;
                int i26 = i24 * 16;
                if (b0Var.f()) {
                    int h16 = b0Var.h();
                    int h17 = b0Var.h();
                    int h18 = b0Var.h();
                    int h19 = b0Var.h();
                    if (h == 0) {
                        i17 = 1;
                    } else {
                        int i27 = 2;
                        if (h == 3) {
                            i16 = 1;
                        } else {
                            i16 = 2;
                        }
                        if (h != 1) {
                            i27 = 1;
                        }
                        i23 *= i27;
                        i17 = i16;
                    }
                    i25 -= (h16 + h17) * i17;
                    i26 -= (h18 + h19) * i23;
                }
                int i28 = i26;
                int i29 = i25;
                if (b0Var.f() && b0Var.f()) {
                    g4 = b0Var.g(8);
                    if (g4 != 255) {
                        int g13 = b0Var.g(16);
                        int g14 = b0Var.g(16);
                        if (g13 != 0 && g14 != 0) {
                            f12 = g13 / g14;
                            return new c(g10, g11, g12, h10, i29, i28, f12, z11, f10, h11, h12, i15, z12);
                        }
                    } else {
                        if (g4 < 17) {
                            f11 = f6391b[g4];
                            f12 = f11;
                            return new c(g10, g11, g12, h10, i29, i28, f12, z11, f10, h11, h12, i15, z12);
                        }
                        androidx.activity.b.n("Unexpected aspect_ratio_idc value: ", g4, "NalUnitUtil");
                    }
                }
                f11 = 1.0f;
                f12 = f11;
                return new c(g10, g11, g12, h10, i29, i28, f12, z11, f10, h11, h12, i15, z12);
            }
            i14 = 0;
        }
        z12 = false;
        i15 = i14;
        b0Var.h();
        b0Var.k();
        int h142 = b0Var.h() + 1;
        int h152 = b0Var.h() + 1;
        f10 = b0Var.f();
        int i232 = 2 - (f10 ? 1 : 0);
        int i242 = h152 * i232;
        if (!f10) {
        }
        b0Var.k();
        int i252 = h142 * 16;
        int i262 = i242 * 16;
        if (b0Var.f()) {
        }
        int i282 = i262;
        int i292 = i252;
        if (b0Var.f()) {
            g4 = b0Var.g(8);
            if (g4 != 255) {
            }
        }
        f11 = 1.0f;
        f12 = f11;
        return new c(g10, g11, g12, h10, i292, i282, f12, z11, f10, h11, h12, i15, z12);
    }

    public static int e(byte[] bArr, int i10) {
        int i11;
        synchronized (f6392c) {
            int i12 = 0;
            int i13 = 0;
            while (i12 < i10) {
                while (true) {
                    if (i12 < i10 - 2) {
                        if (bArr[i12] == 0 && bArr[i12 + 1] == 0 && bArr[i12 + 2] == 3) {
                            break;
                        }
                        i12++;
                    } else {
                        i12 = i10;
                        break;
                    }
                }
                if (i12 < i10) {
                    int[] iArr = f6393d;
                    if (iArr.length <= i13) {
                        f6393d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f6393d[i13] = i12;
                    i12 += 3;
                    i13++;
                }
            }
            i11 = i10 - i13;
            int i14 = 0;
            int i15 = 0;
            for (int i16 = 0; i16 < i13; i16++) {
                int i17 = f6393d[i16] - i15;
                System.arraycopy(bArr, i15, bArr, i14, i17);
                int i18 = i14 + i17;
                int i19 = i18 + 1;
                bArr[i18] = 0;
                i14 = i19 + 1;
                bArr[i19] = 0;
                i15 += i17 + 3;
            }
            System.arraycopy(bArr, i15, bArr, i14, i11 - i14);
        }
        return i11;
    }
}
