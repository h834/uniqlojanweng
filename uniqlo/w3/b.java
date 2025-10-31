package w3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import d2.p;
import d2.y;

/* compiled from: DvbParser.java */
/* loaded from: classes.dex */
public final class b {
    public static final byte[] h = {0, 7, 8, 15};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f33851i = {0, 119, -120, -1};

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f33852j = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};

    /* renamed from: a, reason: collision with root package name */
    public final Paint f33853a;

    /* renamed from: b, reason: collision with root package name */
    public final Paint f33854b;

    /* renamed from: c, reason: collision with root package name */
    public final Canvas f33855c;

    /* renamed from: d, reason: collision with root package name */
    public final C0492b f33856d;

    /* renamed from: e, reason: collision with root package name */
    public final a f33857e;

    /* renamed from: f, reason: collision with root package name */
    public final h f33858f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f33859g;

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final int f33860a;

        /* renamed from: b, reason: collision with root package name */
        public final int[] f33861b;

        /* renamed from: c, reason: collision with root package name */
        public final int[] f33862c;

        /* renamed from: d, reason: collision with root package name */
        public final int[] f33863d;

        public a(int i10, int[] iArr, int[] iArr2, int[] iArr3) {
            this.f33860a = i10;
            this.f33861b = iArr;
            this.f33862c = iArr2;
            this.f33863d = iArr3;
        }
    }

    /* compiled from: DvbParser.java */
    /* renamed from: w3.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0492b {

        /* renamed from: a, reason: collision with root package name */
        public final int f33864a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33865b;

        /* renamed from: c, reason: collision with root package name */
        public final int f33866c;

        /* renamed from: d, reason: collision with root package name */
        public final int f33867d;

        /* renamed from: e, reason: collision with root package name */
        public final int f33868e;

        /* renamed from: f, reason: collision with root package name */
        public final int f33869f;

        public C0492b(int i10, int i11, int i12, int i13, int i14, int i15) {
            this.f33864a = i10;
            this.f33865b = i11;
            this.f33866c = i12;
            this.f33867d = i13;
            this.f33868e = i14;
            this.f33869f = i15;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public final int f33870a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f33871b;

        /* renamed from: c, reason: collision with root package name */
        public final byte[] f33872c;

        /* renamed from: d, reason: collision with root package name */
        public final byte[] f33873d;

        public c(int i10, boolean z10, byte[] bArr, byte[] bArr2) {
            this.f33870a = i10;
            this.f33871b = z10;
            this.f33872c = bArr;
            this.f33873d = bArr2;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f33874a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33875b;

        /* renamed from: c, reason: collision with root package name */
        public final SparseArray<e> f33876c;

        public d(int i10, int i11, SparseArray sparseArray) {
            this.f33874a = i10;
            this.f33875b = i11;
            this.f33876c = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final int f33877a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33878b;

        public e(int i10, int i11) {
            this.f33877a = i10;
            this.f33878b = i11;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final int f33879a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f33880b;

        /* renamed from: c, reason: collision with root package name */
        public final int f33881c;

        /* renamed from: d, reason: collision with root package name */
        public final int f33882d;

        /* renamed from: e, reason: collision with root package name */
        public final int f33883e;

        /* renamed from: f, reason: collision with root package name */
        public final int f33884f;

        /* renamed from: g, reason: collision with root package name */
        public final int f33885g;
        public final int h;

        /* renamed from: i, reason: collision with root package name */
        public final int f33886i;

        /* renamed from: j, reason: collision with root package name */
        public final SparseArray<g> f33887j;

        public f(int i10, boolean z10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, SparseArray sparseArray) {
            this.f33879a = i10;
            this.f33880b = z10;
            this.f33881c = i11;
            this.f33882d = i12;
            this.f33883e = i13;
            this.f33884f = i14;
            this.f33885g = i15;
            this.h = i16;
            this.f33886i = i17;
            this.f33887j = sparseArray;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public final int f33888a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33889b;

        public g(int i10, int i11) {
            this.f33888a = i10;
            this.f33889b = i11;
        }
    }

    /* compiled from: DvbParser.java */
    /* loaded from: classes.dex */
    public static final class h {

        /* renamed from: a, reason: collision with root package name */
        public final int f33890a;

        /* renamed from: b, reason: collision with root package name */
        public final int f33891b;

        /* renamed from: c, reason: collision with root package name */
        public final SparseArray<f> f33892c = new SparseArray<>();

        /* renamed from: d, reason: collision with root package name */
        public final SparseArray<a> f33893d = new SparseArray<>();

        /* renamed from: e, reason: collision with root package name */
        public final SparseArray<c> f33894e = new SparseArray<>();

        /* renamed from: f, reason: collision with root package name */
        public final SparseArray<a> f33895f = new SparseArray<>();

        /* renamed from: g, reason: collision with root package name */
        public final SparseArray<c> f33896g = new SparseArray<>();
        public C0492b h;

        /* renamed from: i, reason: collision with root package name */
        public d f33897i;

        public h(int i10, int i11) {
            this.f33890a = i10;
            this.f33891b = i11;
        }
    }

    public b(int i10, int i11) {
        Paint paint = new Paint();
        this.f33853a = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.f33854b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.f33855c = new Canvas();
        this.f33856d = new C0492b(719, 575, 0, 719, 0, 575);
        this.f33857e = new a(0, new int[]{0, -1, -16777216, -8421505}, a(), b());
        this.f33858f = new h(i10, i11);
    }

    public static int[] a() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i15 = 1; i15 < 16; i15++) {
            if (i15 < 8) {
                if ((i15 & 1) != 0) {
                    i12 = 255;
                } else {
                    i12 = 0;
                }
                if ((i15 & 2) != 0) {
                    i13 = 255;
                } else {
                    i13 = 0;
                }
                if ((i15 & 4) != 0) {
                    i14 = 255;
                } else {
                    i14 = 0;
                }
                iArr[i15] = c(255, i12, i13, i14);
            } else {
                int i16 = i15 & 1;
                int i17 = ModuleDescriptor.MODULE_VERSION;
                if (i16 != 0) {
                    i10 = 127;
                } else {
                    i10 = 0;
                }
                if ((i15 & 2) != 0) {
                    i11 = 127;
                } else {
                    i11 = 0;
                }
                if ((i15 & 4) == 0) {
                    i17 = 0;
                }
                iArr[i15] = c(255, i10, i11, i17);
            }
        }
        return iArr;
    }

    public static int[] b() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i28 = 0; i28 < 256; i28++) {
            int i29 = 255;
            if (i28 < 8) {
                if ((i28 & 1) != 0) {
                    i26 = 255;
                } else {
                    i26 = 0;
                }
                if ((i28 & 2) != 0) {
                    i27 = 255;
                } else {
                    i27 = 0;
                }
                if ((i28 & 4) == 0) {
                    i29 = 0;
                }
                iArr[i28] = c(63, i26, i27, i29);
            } else {
                int i30 = i28 & 136;
                int i31 = 170;
                int i32 = 85;
                if (i30 != 0) {
                    if (i30 != 8) {
                        int i33 = 43;
                        if (i30 != 128) {
                            if (i30 == 136) {
                                if ((i28 & 1) != 0) {
                                    i22 = 43;
                                } else {
                                    i22 = 0;
                                }
                                if ((i28 & 16) != 0) {
                                    i23 = 85;
                                } else {
                                    i23 = 0;
                                }
                                int i34 = i22 + i23;
                                if ((i28 & 2) != 0) {
                                    i24 = 43;
                                } else {
                                    i24 = 0;
                                }
                                if ((i28 & 32) != 0) {
                                    i25 = 85;
                                } else {
                                    i25 = 0;
                                }
                                int i35 = i24 + i25;
                                if ((i28 & 4) == 0) {
                                    i33 = 0;
                                }
                                if ((i28 & 64) == 0) {
                                    i32 = 0;
                                }
                                iArr[i28] = c(255, i34, i35, i33 + i32);
                            }
                        } else {
                            if ((i28 & 1) != 0) {
                                i18 = 43;
                            } else {
                                i18 = 0;
                            }
                            int i36 = i18 + ModuleDescriptor.MODULE_VERSION;
                            if ((i28 & 16) != 0) {
                                i19 = 85;
                            } else {
                                i19 = 0;
                            }
                            int i37 = i36 + i19;
                            if ((i28 & 2) != 0) {
                                i20 = 43;
                            } else {
                                i20 = 0;
                            }
                            int i38 = i20 + ModuleDescriptor.MODULE_VERSION;
                            if ((i28 & 32) != 0) {
                                i21 = 85;
                            } else {
                                i21 = 0;
                            }
                            int i39 = i38 + i21;
                            if ((i28 & 4) == 0) {
                                i33 = 0;
                            }
                            int i40 = i33 + ModuleDescriptor.MODULE_VERSION;
                            if ((i28 & 64) == 0) {
                                i32 = 0;
                            }
                            iArr[i28] = c(255, i37, i39, i40 + i32);
                        }
                    } else {
                        if ((i28 & 1) != 0) {
                            i14 = 85;
                        } else {
                            i14 = 0;
                        }
                        if ((i28 & 16) != 0) {
                            i15 = 170;
                        } else {
                            i15 = 0;
                        }
                        int i41 = i14 + i15;
                        if ((i28 & 2) != 0) {
                            i16 = 85;
                        } else {
                            i16 = 0;
                        }
                        if ((i28 & 32) != 0) {
                            i17 = 170;
                        } else {
                            i17 = 0;
                        }
                        int i42 = i16 + i17;
                        if ((i28 & 4) == 0) {
                            i32 = 0;
                        }
                        if ((i28 & 64) == 0) {
                            i31 = 0;
                        }
                        iArr[i28] = c(ModuleDescriptor.MODULE_VERSION, i41, i42, i32 + i31);
                    }
                } else {
                    if ((i28 & 1) != 0) {
                        i10 = 85;
                    } else {
                        i10 = 0;
                    }
                    if ((i28 & 16) != 0) {
                        i11 = 170;
                    } else {
                        i11 = 0;
                    }
                    int i43 = i10 + i11;
                    if ((i28 & 2) != 0) {
                        i12 = 85;
                    } else {
                        i12 = 0;
                    }
                    if ((i28 & 32) != 0) {
                        i13 = 170;
                    } else {
                        i13 = 0;
                    }
                    int i44 = i12 + i13;
                    if ((i28 & 4) == 0) {
                        i32 = 0;
                    }
                    if ((i28 & 64) == 0) {
                        i31 = 0;
                    }
                    iArr[i28] = c(255, i43, i44, i32 + i31);
                }
            }
        }
        return iArr;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return (i10 << 24) | (i11 << 16) | (i12 << 8) | i13;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01e2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0139 A[LOOP:2: B:42:0x009d->B:53:0x0139, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01bf A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e8 A[LOOP:3: B:88:0x015e->B:99:0x01e8, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void d(byte[] bArr, int[] iArr, int i10, int i11, int i12, Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        int i13;
        boolean z10;
        int g4;
        boolean z11;
        int i14;
        int i15;
        int g10;
        int i16;
        byte[] bArr4;
        int i17;
        int g11;
        int g12;
        int i18;
        boolean z12;
        int i19;
        int i20;
        int i21;
        int i22;
        byte[] bArr5;
        int i23;
        int g13;
        int i24;
        p pVar = new p(bArr, bArr.length);
        int i25 = i11;
        int i26 = i12;
        byte[] bArr6 = null;
        byte[] bArr7 = null;
        byte[] bArr8 = null;
        while (pVar.b() != 0) {
            int i27 = 8;
            int g14 = pVar.g(8);
            if (g14 != 240) {
                int i28 = 4;
                int i29 = 2;
                int i30 = 1;
                int i31 = 3;
                switch (g14) {
                    case 16:
                        if (i10 == 3) {
                            if (bArr6 == null) {
                                bArr3 = f33851i;
                            } else {
                                bArr3 = bArr6;
                            }
                        } else if (i10 == 2) {
                            if (bArr8 == null) {
                                bArr3 = h;
                            } else {
                                bArr3 = bArr8;
                            }
                        } else {
                            bArr2 = null;
                            i13 = i25;
                            z10 = false;
                            while (true) {
                                g4 = pVar.g(2);
                                if (g4 == 0) {
                                    i14 = 1;
                                } else {
                                    if (pVar.f()) {
                                        g10 = pVar.g(3) + 3;
                                        g4 = pVar.g(2);
                                    } else {
                                        if (pVar.f()) {
                                            i15 = 1;
                                        } else {
                                            int g15 = pVar.g(2);
                                            if (g15 != 0) {
                                                if (g15 != 1) {
                                                    if (g15 != 2) {
                                                        if (g15 == 3) {
                                                            g10 = pVar.g(8) + 29;
                                                            g4 = pVar.g(2);
                                                        }
                                                    } else {
                                                        g10 = pVar.g(4) + 12;
                                                        g4 = pVar.g(2);
                                                    }
                                                } else {
                                                    i15 = 2;
                                                }
                                            } else {
                                                z10 = true;
                                            }
                                            z11 = z10;
                                            g4 = 0;
                                            i14 = 0;
                                            if (i14 == 0 && paint != null) {
                                                if (bArr2 != 0) {
                                                    g4 = bArr2[g4];
                                                }
                                                paint.setColor(iArr[g4]);
                                                i16 = i13;
                                                canvas.drawRect(i13, i26, i13 + i14, i26 + 1, paint);
                                            } else {
                                                i16 = i13;
                                            }
                                            i13 = i16 + i14;
                                            if (!z11) {
                                                pVar.c();
                                                i25 = i13;
                                                break;
                                            } else {
                                                z10 = z11;
                                            }
                                        }
                                        i14 = i15;
                                        z11 = z10;
                                        g4 = 0;
                                        if (i14 == 0) {
                                        }
                                        i16 = i13;
                                        i13 = i16 + i14;
                                        if (!z11) {
                                        }
                                    }
                                    i14 = g10;
                                }
                                z11 = z10;
                                if (i14 == 0) {
                                }
                                i16 = i13;
                                i13 = i16 + i14;
                                if (!z11) {
                                }
                            }
                        }
                        bArr2 = bArr3;
                        i13 = i25;
                        z10 = false;
                        while (true) {
                            g4 = pVar.g(2);
                            if (g4 == 0) {
                            }
                            z11 = z10;
                            if (i14 == 0) {
                            }
                            i16 = i13;
                            i13 = i16 + i14;
                            if (!z11) {
                            }
                            z10 = z11;
                        }
                    case 17:
                        if (i10 == 3) {
                            if (bArr7 == null) {
                                bArr5 = f33852j;
                            } else {
                                bArr5 = bArr7;
                            }
                            bArr4 = bArr5;
                        } else {
                            bArr4 = null;
                        }
                        int i32 = i25;
                        boolean z13 = false;
                        while (true) {
                            int g16 = pVar.g(i28);
                            if (g16 != 0) {
                                i18 = 1;
                            } else {
                                if (!pVar.f()) {
                                    int g17 = pVar.g(i31);
                                    if (g17 != 0) {
                                        i17 = g17 + 2;
                                        z12 = z13;
                                        i19 = i17;
                                        g16 = 0;
                                    } else {
                                        z13 = true;
                                        z12 = z13;
                                        g16 = 0;
                                        i19 = 0;
                                    }
                                } else {
                                    if (!pVar.f()) {
                                        g11 = pVar.g(i29) + i28;
                                        g12 = pVar.g(i28);
                                    } else {
                                        int g18 = pVar.g(i29);
                                        if (g18 != 0) {
                                            if (g18 != 1) {
                                                if (g18 != i29) {
                                                    if (g18 == i31) {
                                                        g11 = pVar.g(i27) + 25;
                                                        g12 = pVar.g(i28);
                                                    }
                                                    z12 = z13;
                                                    g16 = 0;
                                                    i19 = 0;
                                                } else {
                                                    g11 = pVar.g(i28) + 9;
                                                    g12 = pVar.g(i28);
                                                }
                                            } else {
                                                i17 = i29;
                                            }
                                        } else {
                                            i17 = 1;
                                        }
                                        z12 = z13;
                                        i19 = i17;
                                        g16 = 0;
                                    }
                                    int i33 = g12;
                                    i18 = g11;
                                    g16 = i33;
                                }
                                if (i19 == 0 && paint != null) {
                                    if (bArr4 != 0) {
                                        g16 = bArr4[g16];
                                    }
                                    paint.setColor(iArr[g16]);
                                    i20 = 3;
                                    i21 = i32;
                                    i22 = i29;
                                    canvas.drawRect(i32, i26, i32 + i19, i26 + 1, paint);
                                } else {
                                    i20 = i31;
                                    i21 = i32;
                                    i22 = i29;
                                }
                                i32 = i21 + i19;
                                if (!z12) {
                                    pVar.c();
                                    i25 = i32;
                                    break;
                                } else {
                                    i29 = i22;
                                    i31 = i20;
                                    z13 = z12;
                                    i27 = 8;
                                    i28 = 4;
                                }
                            }
                            z12 = z13;
                            i19 = i18;
                            if (i19 == 0) {
                            }
                            i20 = i31;
                            i21 = i32;
                            i22 = i29;
                            i32 = i21 + i19;
                            if (!z12) {
                            }
                        }
                    case 18:
                        int i34 = i25;
                        int i35 = 0;
                        while (true) {
                            int g19 = pVar.g(8);
                            if (g19 != 0) {
                                i23 = i35;
                                g13 = i30;
                            } else if (!pVar.f()) {
                                int g20 = pVar.g(7);
                                if (g20 != 0) {
                                    i23 = i35;
                                    g13 = g20;
                                    g19 = 0;
                                } else {
                                    i23 = i30;
                                    g19 = 0;
                                    g13 = 0;
                                }
                            } else {
                                i23 = i35;
                                g13 = pVar.g(7);
                                g19 = pVar.g(8);
                            }
                            if (g13 != 0 && paint != null) {
                                paint.setColor(iArr[g19]);
                                i24 = i30;
                                canvas.drawRect(i34, i26, i34 + g13, i26 + 1, paint);
                            } else {
                                i24 = i30;
                            }
                            i34 += g13;
                            if (i23 != 0) {
                                i25 = i34;
                                break;
                            } else {
                                i30 = i24;
                                i35 = i23;
                            }
                        }
                    default:
                        switch (g14) {
                            case 32:
                                bArr8 = new byte[4];
                                for (int i36 = 0; i36 < 4; i36++) {
                                    bArr8[i36] = (byte) pVar.g(4);
                                }
                                break;
                            case 33:
                                bArr6 = new byte[4];
                                for (int i37 = 0; i37 < 4; i37++) {
                                    bArr6[i37] = (byte) pVar.g(8);
                                }
                                break;
                            case 34:
                                bArr7 = new byte[16];
                                for (int i38 = 0; i38 < 16; i38++) {
                                    bArr7[i38] = (byte) pVar.g(8);
                                }
                                break;
                        }
                }
            } else {
                i26 += 2;
                i25 = i11;
            }
        }
    }

    public static a e(p pVar, int i10) {
        int[] iArr;
        int g4;
        int g10;
        int i11;
        int i12;
        int i13 = 8;
        int g11 = pVar.g(8);
        pVar.m(8);
        int i14 = i10 - 2;
        int i15 = 4;
        int[] iArr2 = {0, -1, -16777216, -8421505};
        int[] a10 = a();
        int[] b9 = b();
        while (i14 > 0) {
            int g12 = pVar.g(i13);
            int g13 = pVar.g(i13);
            int i16 = i14 - 2;
            if ((g13 & 128) != 0) {
                iArr = iArr2;
            } else if ((g13 & 64) != 0) {
                iArr = a10;
            } else {
                iArr = b9;
            }
            if ((g13 & 1) != 0) {
                i11 = pVar.g(i13);
                i12 = pVar.g(i13);
                g4 = pVar.g(i13);
                g10 = pVar.g(i13);
                i14 = i16 - 4;
            } else {
                int g14 = pVar.g(6) << 2;
                int g15 = pVar.g(i15) << i15;
                i14 = i16 - 2;
                g4 = pVar.g(i15) << i15;
                g10 = pVar.g(2) << 6;
                i11 = g14;
                i12 = g15;
            }
            if (i11 == 0) {
                g10 = 255;
                i12 = 0;
                g4 = 0;
            }
            double d5 = i11;
            double d10 = i12 - 128;
            double d11 = g4 - 128;
            iArr[g12] = c((byte) (255 - (g10 & 255)), y.h((int) ((1.402d * d10) + d5), 0, 255), y.h((int) ((d5 - (0.34414d * d11)) - (d10 * 0.71414d)), 0, 255), y.h((int) ((d11 * 1.772d) + d5), 0, 255));
            iArr2 = iArr2;
            g11 = g11;
            i13 = 8;
            i15 = 4;
        }
        return new a(g11, iArr2, a10, b9);
    }

    public static c f(p pVar) {
        byte[] bArr;
        int g4 = pVar.g(16);
        pVar.m(4);
        int g10 = pVar.g(2);
        boolean f10 = pVar.f();
        pVar.m(1);
        byte[] bArr2 = y.f11366f;
        if (g10 == 1) {
            pVar.m(pVar.g(8) * 16);
        } else if (g10 == 0) {
            int g11 = pVar.g(16);
            int g12 = pVar.g(16);
            if (g11 > 0) {
                bArr2 = new byte[g11];
                pVar.i(bArr2, g11);
            }
            if (g12 > 0) {
                bArr = new byte[g12];
                pVar.i(bArr, g12);
                return new c(g4, f10, bArr2, bArr);
            }
        }
        bArr = bArr2;
        return new c(g4, f10, bArr2, bArr);
    }
}
