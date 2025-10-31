package b3;

import androidx.media3.common.ParserException;

/* compiled from: AacUtil.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f6385a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f6386b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* compiled from: AacUtil.java */
    /* renamed from: b3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0070a {

        /* renamed from: a, reason: collision with root package name */
        public final int f6387a;

        /* renamed from: b, reason: collision with root package name */
        public final int f6388b;

        /* renamed from: c, reason: collision with root package name */
        public final String f6389c;

        public C0070a(int i10, int i11, String str) {
            this.f6387a = i10;
            this.f6388b = i11;
            this.f6389c = str;
        }
    }

    public static byte[] a(int i10, int i11, int i12) {
        return new byte[]{(byte) (((i10 << 3) & 248) | ((i11 >> 1) & 7)), (byte) (((i11 << 7) & 128) | ((i12 << 3) & 120))};
    }

    public static int b(d2.p pVar) {
        int g4 = pVar.g(4);
        if (g4 == 15) {
            if (pVar.b() >= 24) {
                return pVar.g(24);
            }
            throw ParserException.a("AAC header insufficient data", null);
        }
        if (g4 < 13) {
            return f6385a[g4];
        }
        throw ParserException.a("AAC header wrong Sampling Frequency Index", null);
    }

    public static C0070a c(d2.p pVar, boolean z10) {
        int g4 = pVar.g(5);
        if (g4 == 31) {
            g4 = pVar.g(6) + 32;
        }
        int b9 = b(pVar);
        int g10 = pVar.g(4);
        String f10 = ag.x.f("mp4a.40.", g4);
        if (g4 == 5 || g4 == 29) {
            b9 = b(pVar);
            int g11 = pVar.g(5);
            if (g11 == 31) {
                g11 = pVar.g(6) + 32;
            }
            g4 = g11;
            if (g4 == 22) {
                g10 = pVar.g(4);
            }
        }
        if (z10) {
            if (g4 != 1 && g4 != 2 && g4 != 3 && g4 != 4 && g4 != 6 && g4 != 7 && g4 != 17) {
                switch (g4) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.c("Unsupported audio object type: " + g4);
                }
            }
            if (pVar.f()) {
                d2.k.f("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (pVar.f()) {
                pVar.m(14);
            }
            boolean f11 = pVar.f();
            if (g10 != 0) {
                if (g4 == 6 || g4 == 20) {
                    pVar.m(3);
                }
                if (f11) {
                    if (g4 == 22) {
                        pVar.m(16);
                    }
                    if (g4 == 17 || g4 == 19 || g4 == 20 || g4 == 23) {
                        pVar.m(3);
                    }
                    pVar.m(1);
                }
                switch (g4) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int g12 = pVar.g(2);
                        if (g12 == 2 || g12 == 3) {
                            throw ParserException.c("Unsupported epConfig: " + g12);
                        }
                }
            } else {
                throw new UnsupportedOperationException();
            }
        }
        int i10 = f6386b[g10];
        if (i10 != -1) {
            return new C0070a(b9, i10, f10);
        }
        throw ParserException.a(null, null);
    }
}
