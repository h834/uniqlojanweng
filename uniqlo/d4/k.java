package d4;

import android.util.Pair;
import androidx.media3.common.i;
import b3.f0;
import d4.d0;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: H262Reader.java */
/* loaded from: classes.dex */
public final class k implements j {

    /* renamed from: q, reason: collision with root package name */
    public static final double[] f11541q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a, reason: collision with root package name */
    public String f11542a;

    /* renamed from: b, reason: collision with root package name */
    public f0 f11543b;

    /* renamed from: c, reason: collision with root package name */
    public final e0 f11544c;

    /* renamed from: d, reason: collision with root package name */
    public final d2.q f11545d;

    /* renamed from: e, reason: collision with root package name */
    public final r f11546e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f11547f = new boolean[4];

    /* renamed from: g, reason: collision with root package name */
    public final a f11548g = new a();
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f11549i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f11550j;

    /* renamed from: k, reason: collision with root package name */
    public long f11551k;

    /* renamed from: l, reason: collision with root package name */
    public long f11552l;

    /* renamed from: m, reason: collision with root package name */
    public long f11553m;

    /* renamed from: n, reason: collision with root package name */
    public long f11554n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11555o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f11556p;

    /* compiled from: H262Reader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: e, reason: collision with root package name */
        public static final byte[] f11557e = {0, 0, 1};

        /* renamed from: a, reason: collision with root package name */
        public boolean f11558a;

        /* renamed from: b, reason: collision with root package name */
        public int f11559b;

        /* renamed from: c, reason: collision with root package name */
        public int f11560c;

        /* renamed from: d, reason: collision with root package name */
        public byte[] f11561d = new byte[128];

        public final void a(byte[] bArr, int i10, int i11) {
            if (!this.f11558a) {
                return;
            }
            int i12 = i11 - i10;
            byte[] bArr2 = this.f11561d;
            int length = bArr2.length;
            int i13 = this.f11559b;
            if (length < i13 + i12) {
                this.f11561d = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f11561d, this.f11559b, i12);
            this.f11559b += i12;
        }
    }

    public k(e0 e0Var) {
        this.f11544c = e0Var;
        if (e0Var != null) {
            this.f11546e = new r(178);
            this.f11545d = new d2.q();
        } else {
            this.f11546e = null;
            this.f11545d = null;
        }
        this.f11552l = -9223372036854775807L;
        this.f11554n = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01cd  */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        a aVar;
        r rVar;
        int i10;
        int i11;
        int i12;
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        long j11;
        int i13;
        int i14;
        boolean z13;
        float f10;
        int i15;
        float f11;
        int i16;
        long j12;
        d2.q qVar2 = qVar;
        ac.g.j(this.f11543b);
        int i17 = qVar2.f11344b;
        int i18 = qVar2.f11345c;
        byte[] bArr = qVar2.f11343a;
        int i19 = i18 - i17;
        this.h += i19;
        this.f11543b.a(i19, qVar2);
        while (true) {
            int b9 = b3.a0.b(bArr, i17, i18, this.f11547f);
            aVar = this.f11548g;
            rVar = this.f11546e;
            if (b9 == i18) {
                break;
            }
            int i20 = b9 + 3;
            int i21 = qVar2.f11343a[i20] & 255;
            int i22 = b9 - i17;
            if (!this.f11550j) {
                if (i22 > 0) {
                    aVar.a(bArr, i17, b9);
                }
                if (i22 < 0) {
                    i14 = -i22;
                } else {
                    i14 = 0;
                }
                if (aVar.f11558a) {
                    int i23 = aVar.f11559b - i14;
                    aVar.f11559b = i23;
                    if (aVar.f11560c == 0 && i21 == 181) {
                        aVar.f11560c = i23;
                    } else {
                        aVar.f11558a = false;
                        z13 = true;
                        if (z13) {
                            String str = this.f11542a;
                            str.getClass();
                            byte[] copyOf = Arrays.copyOf(aVar.f11561d, aVar.f11559b);
                            int i24 = copyOf[4] & 255;
                            int i25 = copyOf[5] & 255;
                            i11 = i20;
                            int i26 = (i24 << 4) | (i25 >> 4);
                            int i27 = (copyOf[6] & 255) | ((i25 & 15) << 8);
                            int i28 = (copyOf[7] & 240) >> 4;
                            if (i28 != 2) {
                                if (i28 != 3) {
                                    if (i28 != 4) {
                                        f11 = 1.0f;
                                        i.a aVar2 = new i.a();
                                        aVar2.f3979a = str;
                                        aVar2.f3988k = "video/mpeg2";
                                        aVar2.f3993p = i26;
                                        aVar2.f3994q = i27;
                                        aVar2.f3997t = f11;
                                        aVar2.f3990m = Collections.singletonList(copyOf);
                                        androidx.media3.common.i iVar = new androidx.media3.common.i(aVar2);
                                        i16 = (copyOf[7] & 15) - 1;
                                        if (i16 < 0 && i16 < 8) {
                                            double d5 = f11541q[i16];
                                            byte b10 = copyOf[aVar.f11560c + 9];
                                            int i29 = (b10 & 96) >> 5;
                                            if (i29 != (b10 & 31)) {
                                                i10 = i17;
                                                d5 *= (i29 + 1.0d) / (r6 + 1);
                                            } else {
                                                i10 = i17;
                                            }
                                            j12 = (long) (1000000.0d / d5);
                                        } else {
                                            i10 = i17;
                                            j12 = 0;
                                        }
                                        Pair create = Pair.create(iVar, Long.valueOf(j12));
                                        this.f11543b.c((androidx.media3.common.i) create.first);
                                        this.f11551k = ((Long) create.second).longValue();
                                        this.f11550j = true;
                                        if (rVar != null) {
                                            if (i22 > 0) {
                                                rVar.a(bArr, i10, b9);
                                                i13 = 0;
                                            } else {
                                                i13 = -i22;
                                            }
                                            if (rVar.b(i13)) {
                                                int e10 = b3.a0.e(rVar.f11696d, rVar.f11697e);
                                                int i30 = d2.y.f11361a;
                                                byte[] bArr2 = rVar.f11696d;
                                                d2.q qVar3 = this.f11545d;
                                                qVar3.E(bArr2, e10);
                                                this.f11544c.a(this.f11554n, qVar3);
                                            }
                                            if (i21 == 178) {
                                                qVar2 = qVar;
                                                if (qVar2.f11343a[b9 + 2] == 1) {
                                                    rVar.d(i21);
                                                }
                                                if (i21 == 0 && i21 != 179) {
                                                    if (i21 == 184) {
                                                        this.f11555o = true;
                                                    }
                                                } else {
                                                    i12 = i18 - b9;
                                                    if (this.f11556p && this.f11550j) {
                                                        j11 = this.f11554n;
                                                        if (j11 != -9223372036854775807L) {
                                                            this.f11543b.b(j11, this.f11555o ? 1 : 0, ((int) (this.h - this.f11553m)) - i12, i12, null);
                                                        }
                                                    }
                                                    if (!this.f11549i && !this.f11556p) {
                                                        z10 = false;
                                                        z11 = true;
                                                    } else {
                                                        this.f11553m = this.h - i12;
                                                        j10 = this.f11552l;
                                                        if (j10 == -9223372036854775807L) {
                                                            long j13 = this.f11554n;
                                                            if (j13 != -9223372036854775807L) {
                                                                j10 = j13 + this.f11551k;
                                                            } else {
                                                                j10 = -9223372036854775807L;
                                                            }
                                                        }
                                                        this.f11554n = j10;
                                                        z10 = false;
                                                        this.f11555o = false;
                                                        this.f11552l = -9223372036854775807L;
                                                        z11 = true;
                                                        this.f11549i = true;
                                                    }
                                                    if (i21 != 0) {
                                                        z12 = z11;
                                                    } else {
                                                        z12 = z10;
                                                    }
                                                    this.f11556p = z12;
                                                }
                                                i17 = i11;
                                            }
                                        }
                                        qVar2 = qVar;
                                        if (i21 == 0) {
                                        }
                                        i12 = i18 - b9;
                                        if (this.f11556p) {
                                            j11 = this.f11554n;
                                            if (j11 != -9223372036854775807L) {
                                            }
                                        }
                                        if (!this.f11549i) {
                                        }
                                        this.f11553m = this.h - i12;
                                        j10 = this.f11552l;
                                        if (j10 == -9223372036854775807L) {
                                        }
                                        this.f11554n = j10;
                                        z10 = false;
                                        this.f11555o = false;
                                        this.f11552l = -9223372036854775807L;
                                        z11 = true;
                                        this.f11549i = true;
                                        if (i21 != 0) {
                                        }
                                        this.f11556p = z12;
                                        i17 = i11;
                                    } else {
                                        f10 = i27 * 121;
                                        i15 = i26 * 100;
                                    }
                                } else {
                                    f10 = i27 * 16;
                                    i15 = i26 * 9;
                                }
                            } else {
                                f10 = i27 * 4;
                                i15 = i26 * 3;
                            }
                            f11 = f10 / i15;
                            i.a aVar22 = new i.a();
                            aVar22.f3979a = str;
                            aVar22.f3988k = "video/mpeg2";
                            aVar22.f3993p = i26;
                            aVar22.f3994q = i27;
                            aVar22.f3997t = f11;
                            aVar22.f3990m = Collections.singletonList(copyOf);
                            androidx.media3.common.i iVar2 = new androidx.media3.common.i(aVar22);
                            i16 = (copyOf[7] & 15) - 1;
                            if (i16 < 0) {
                            }
                            i10 = i17;
                            j12 = 0;
                            Pair create2 = Pair.create(iVar2, Long.valueOf(j12));
                            this.f11543b.c((androidx.media3.common.i) create2.first);
                            this.f11551k = ((Long) create2.second).longValue();
                            this.f11550j = true;
                            if (rVar != null) {
                            }
                            qVar2 = qVar;
                            if (i21 == 0) {
                            }
                            i12 = i18 - b9;
                            if (this.f11556p) {
                            }
                            if (!this.f11549i) {
                            }
                            this.f11553m = this.h - i12;
                            j10 = this.f11552l;
                            if (j10 == -9223372036854775807L) {
                            }
                            this.f11554n = j10;
                            z10 = false;
                            this.f11555o = false;
                            this.f11552l = -9223372036854775807L;
                            z11 = true;
                            this.f11549i = true;
                            if (i21 != 0) {
                            }
                            this.f11556p = z12;
                            i17 = i11;
                        }
                    }
                } else if (i21 == 179) {
                    aVar.f11558a = true;
                }
                aVar.a(a.f11557e, 0, 3);
                z13 = false;
                if (z13) {
                }
            }
            i10 = i17;
            i11 = i20;
            if (rVar != null) {
            }
            qVar2 = qVar;
            if (i21 == 0) {
            }
            i12 = i18 - b9;
            if (this.f11556p) {
            }
            if (!this.f11549i) {
            }
            this.f11553m = this.h - i12;
            j10 = this.f11552l;
            if (j10 == -9223372036854775807L) {
            }
            this.f11554n = j10;
            z10 = false;
            this.f11555o = false;
            this.f11552l = -9223372036854775807L;
            z11 = true;
            this.f11549i = true;
            if (i21 != 0) {
            }
            this.f11556p = z12;
            i17 = i11;
        }
        if (!this.f11550j) {
            aVar.a(bArr, i17, i18);
        }
        if (rVar != null) {
            rVar.a(bArr, i17, i18);
        }
    }

    @Override // d4.j
    public final void c() {
        b3.a0.a(this.f11547f);
        a aVar = this.f11548g;
        aVar.f11558a = false;
        aVar.f11559b = 0;
        aVar.f11560c = 0;
        r rVar = this.f11546e;
        if (rVar != null) {
            rVar.c();
        }
        this.h = 0L;
        this.f11549i = false;
        this.f11552l = -9223372036854775807L;
        this.f11554n = -9223372036854775807L;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11542a = dVar.f11489e;
        dVar.b();
        this.f11543b = pVar.t(dVar.f11488d, 2);
        e0 e0Var = this.f11544c;
        if (e0Var != null) {
            e0Var.b(pVar, dVar);
        }
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        this.f11552l = j10;
    }

    @Override // d4.j
    public final void d() {
    }
}
