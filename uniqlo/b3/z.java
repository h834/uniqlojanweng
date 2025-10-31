package b3;

/* compiled from: MpegAudioUtil.java */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f6556a = {"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};

    /* renamed from: b, reason: collision with root package name */
    public static final int[] f6557b = {44100, 48000, 32000};

    /* renamed from: c, reason: collision with root package name */
    public static final int[] f6558c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f6559d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f6560e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* renamed from: f, reason: collision with root package name */
    public static final int[] f6561f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f6562g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* compiled from: MpegAudioUtil.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public int f6563a;

        /* renamed from: b, reason: collision with root package name */
        public String f6564b;

        /* renamed from: c, reason: collision with root package name */
        public int f6565c;

        /* renamed from: d, reason: collision with root package name */
        public int f6566d;

        /* renamed from: e, reason: collision with root package name */
        public int f6567e;

        /* renamed from: f, reason: collision with root package name */
        public int f6568f;

        /* renamed from: g, reason: collision with root package name */
        public int f6569g;

        public final boolean a(int i10) {
            boolean z10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            int i16;
            if ((i10 & (-2097152)) == -2097152) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
                return false;
            }
            this.f6563a = i11;
            this.f6564b = z.f6556a[3 - i12];
            int i17 = z.f6557b[i14];
            this.f6566d = i17;
            int i18 = 2;
            if (i11 == 2) {
                this.f6566d = i17 / 2;
            } else if (i11 == 0) {
                this.f6566d = i17 / 4;
            }
            int i19 = (i10 >>> 9) & 1;
            int i20 = 1152;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 == 3) {
                        i20 = 384;
                    } else {
                        throw new IllegalArgumentException();
                    }
                }
            } else if (i11 != 3) {
                i20 = 576;
            }
            this.f6569g = i20;
            if (i12 == 3) {
                if (i11 == 3) {
                    i16 = z.f6558c[i13 - 1];
                } else {
                    i16 = z.f6559d[i13 - 1];
                }
                this.f6568f = i16;
                this.f6565c = (((i16 * 12) / this.f6566d) + i19) * 4;
            } else {
                int i21 = 144;
                if (i11 == 3) {
                    if (i12 == 2) {
                        i15 = z.f6560e[i13 - 1];
                    } else {
                        i15 = z.f6561f[i13 - 1];
                    }
                    this.f6568f = i15;
                    this.f6565c = ((i15 * 144) / this.f6566d) + i19;
                } else {
                    int i22 = z.f6562g[i13 - 1];
                    this.f6568f = i22;
                    if (i12 == 1) {
                        i21 = 72;
                    }
                    this.f6565c = ((i21 * i22) / this.f6566d) + i19;
                }
            }
            if (((i10 >> 6) & 3) == 3) {
                i18 = 1;
            }
            this.f6567e = i18;
            return true;
        }
    }

    public static int a(int i10) {
        boolean z10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        if ((i10 & (-2097152)) == -2097152) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0 || (i13 = (i10 >>> 12) & 15) == 0 || i13 == 15 || (i14 = (i10 >>> 10) & 3) == 3) {
            return -1;
        }
        int i17 = f6557b[i14];
        if (i11 == 2) {
            i17 /= 2;
        } else if (i11 == 0) {
            i17 /= 4;
        }
        int i18 = (i10 >>> 9) & 1;
        if (i12 == 3) {
            if (i11 == 3) {
                i16 = f6558c[i13 - 1];
            } else {
                i16 = f6559d[i13 - 1];
            }
            return (((i16 * 12) / i17) + i18) * 4;
        }
        if (i11 == 3) {
            if (i12 == 2) {
                i15 = f6560e[i13 - 1];
            } else {
                i15 = f6561f[i13 - 1];
            }
        } else {
            i15 = f6562g[i13 - 1];
        }
        int i19 = 144;
        if (i11 == 3) {
            return a2.p.a(i15, 144, i17, i18);
        }
        if (i12 == 1) {
            i19 = 72;
        }
        return a2.p.a(i19, i15, i17, i18);
    }

    public static int b(int i10) {
        boolean z10;
        int i11;
        int i12;
        if ((i10 & (-2097152)) == -2097152) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10 || (i11 = (i10 >>> 19) & 3) == 1 || (i12 = (i10 >>> 17) & 3) == 0) {
            return -1;
        }
        int i13 = (i10 >>> 12) & 15;
        int i14 = (i10 >>> 10) & 3;
        if (i13 == 0 || i13 == 15 || i14 == 3) {
            return -1;
        }
        if (i12 != 1) {
            if (i12 == 2) {
                return 1152;
            }
            if (i12 == 3) {
                return 384;
            }
            throw new IllegalArgumentException();
        }
        if (i11 == 3) {
            return 1152;
        }
        return 576;
    }
}
