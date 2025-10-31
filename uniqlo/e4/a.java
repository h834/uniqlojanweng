package e4;

import ac.g;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import b3.c0;
import b3.f0;
import b3.n;
import b3.o;
import b3.p;
import d2.k;
import d2.q;
import d2.y;
import e4.c;

/* compiled from: WavExtractor.java */
/* loaded from: classes.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public p f12443a;

    /* renamed from: b, reason: collision with root package name */
    public f0 f12444b;

    /* renamed from: e, reason: collision with root package name */
    public b f12447e;

    /* renamed from: c, reason: collision with root package name */
    public int f12445c = 0;

    /* renamed from: d, reason: collision with root package name */
    public long f12446d = -1;

    /* renamed from: f, reason: collision with root package name */
    public int f12448f = -1;

    /* renamed from: g, reason: collision with root package name */
    public long f12449g = -1;

    /* compiled from: WavExtractor.java */
    /* renamed from: e4.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0172a implements b {

        /* renamed from: m, reason: collision with root package name */
        public static final int[] f12450m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: n, reason: collision with root package name */
        public static final int[] f12451n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: a, reason: collision with root package name */
        public final p f12452a;

        /* renamed from: b, reason: collision with root package name */
        public final f0 f12453b;

        /* renamed from: c, reason: collision with root package name */
        public final e4.b f12454c;

        /* renamed from: d, reason: collision with root package name */
        public final int f12455d;

        /* renamed from: e, reason: collision with root package name */
        public final byte[] f12456e;

        /* renamed from: f, reason: collision with root package name */
        public final q f12457f;

        /* renamed from: g, reason: collision with root package name */
        public final int f12458g;
        public final i h;

        /* renamed from: i, reason: collision with root package name */
        public int f12459i;

        /* renamed from: j, reason: collision with root package name */
        public long f12460j;

        /* renamed from: k, reason: collision with root package name */
        public int f12461k;

        /* renamed from: l, reason: collision with root package name */
        public long f12462l;

        public C0172a(p pVar, f0 f0Var, e4.b bVar) {
            this.f12452a = pVar;
            this.f12453b = f0Var;
            this.f12454c = bVar;
            int i10 = bVar.f12471b;
            int max = Math.max(1, i10 / 10);
            this.f12458g = max;
            q qVar = new q(bVar.f12474e);
            qVar.n();
            int n10 = qVar.n();
            this.f12455d = n10;
            int i11 = bVar.f12470a;
            int i12 = bVar.f12472c;
            int i13 = (((i12 - (i11 * 4)) * 8) / (bVar.f12473d * i11)) + 1;
            if (n10 == i13) {
                int i14 = y.f11361a;
                int i15 = ((max + n10) - 1) / n10;
                this.f12456e = new byte[i15 * i12];
                this.f12457f = new q(n10 * 2 * i11 * i15);
                int i16 = ((i12 * i10) * 8) / n10;
                i.a aVar = new i.a();
                aVar.f3988k = "audio/raw";
                aVar.f3984f = i16;
                aVar.f3985g = i16;
                aVar.f3989l = max * 2 * i11;
                aVar.f4000x = i11;
                aVar.f4001y = i10;
                aVar.f4002z = 2;
                this.h = new i(aVar);
                return;
            }
            throw ParserException.a("Expected frames per block: " + i13 + "; got: " + n10, null);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0166  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0049 -> B:4:0x004b). Please report as a decompilation issue!!! */
        @Override // e4.a.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final boolean a(o oVar, long j10) {
            e4.b bVar;
            int i10;
            int i11;
            boolean z10;
            long j11;
            int i12;
            o oVar2;
            byte[] bArr;
            int i13;
            boolean z11;
            int i14;
            int i15;
            q qVar;
            int i16;
            int i17;
            int read;
            int i18 = this.f12461k;
            e4.b bVar2 = this.f12454c;
            int i19 = i18 / (bVar2.f12470a * 2);
            int i20 = this.f12458g;
            int i21 = y.f11361a;
            int i22 = this.f12455d;
            int i23 = ((((i20 - i19) + i22) - 1) / i22) * bVar2.f12472c;
            if (j10 == 0) {
                bVar = bVar2;
                i10 = i20;
                i11 = i22;
                j11 = j10;
                i12 = i23;
                oVar2 = oVar;
                z10 = true;
                while (true) {
                    bArr = this.f12456e;
                    if (!!z10 || (i17 = this.f12459i) >= i12) {
                        break;
                    }
                    read = oVar2.read(bArr, this.f12459i, (int) Math.min(i12 - i17, j11));
                    if (read == -1) {
                        break;
                    }
                    this.f12459i += read;
                }
                i13 = this.f12459i / bVar.f12472c;
                e4.b bVar3 = this.f12454c;
                if (i13 <= 0) {
                    int i24 = 0;
                    while (true) {
                        i15 = bVar.f12472c;
                        qVar = this.f12457f;
                        if (i24 >= i13) {
                            break;
                        }
                        int i25 = 0;
                        while (true) {
                            int i26 = bVar.f12470a;
                            if (i25 < i26) {
                                byte[] bArr2 = qVar.f11343a;
                                int i27 = (i25 * 4) + (i24 * i15);
                                int i28 = (i26 * 4) + i27;
                                int i29 = (i15 / i26) - 4;
                                int i30 = (short) ((bArr[i27] & 255) | ((bArr[i27 + 1] & 255) << 8));
                                int i31 = bArr[i27 + 2] & 255;
                                e4.b bVar4 = bVar;
                                int min = Math.min(i31, 88);
                                int[] iArr = f12451n;
                                int i32 = iArr[min];
                                int i33 = ((i24 * i11 * i26) + i25) * 2;
                                bArr2[i33] = (byte) (i30 & 255);
                                bArr2[i33 + 1] = (byte) (i30 >> 8);
                                int i34 = min;
                                boolean z12 = z10;
                                int i35 = 0;
                                while (i35 < i29 * 2) {
                                    int i36 = bArr[((i35 / 8) * i26 * 4) + i28 + ((i35 / 2) % 4)] & 255;
                                    if (i35 % 2 == 0) {
                                        i16 = i36 & 15;
                                    } else {
                                        i16 = i36 >> 4;
                                    }
                                    int i37 = (((i16 & 7) * 2) + 1) * i32;
                                    byte[] bArr3 = bArr;
                                    int i38 = i37 >> 3;
                                    if ((i16 & 8) != 0) {
                                        i38 = -i38;
                                    }
                                    i30 = y.h(i30 + i38, -32768, 32767);
                                    i33 = (i26 * 2) + i33;
                                    bArr2[i33] = (byte) (i30 & 255);
                                    bArr2[i33 + 1] = (byte) (i30 >> 8);
                                    i34 = y.h(i34 + f12450m[i16], 0, 88);
                                    i35++;
                                    bArr = bArr3;
                                    i10 = i10;
                                    i32 = iArr[i34];
                                }
                                i25++;
                                z10 = z12;
                                bVar = bVar4;
                            }
                        }
                        i24++;
                    }
                    int i39 = i10;
                    z11 = z10;
                    int i40 = i11 * i13 * 2 * bVar3.f12470a;
                    qVar.G(0);
                    qVar.F(i40);
                    this.f12459i -= i13 * i15;
                    int i41 = qVar.f11345c;
                    this.f12453b.a(i41, qVar);
                    int i42 = this.f12461k + i41;
                    this.f12461k = i42;
                    if (i42 / (bVar3.f12470a * 2) >= i39) {
                        d(i39);
                    }
                } else {
                    z11 = z10;
                }
                if (z11 && (i14 = this.f12461k / (bVar3.f12470a * 2)) > 0) {
                    d(i14);
                }
                return z11;
            }
            bVar = bVar2;
            i10 = i20;
            i11 = i22;
            z10 = false;
            j11 = j10;
            i12 = i23;
            oVar2 = oVar;
            while (true) {
                bArr = this.f12456e;
                if (!z10) {
                    break;
                }
                break;
                this.f12459i += read;
            }
            i13 = this.f12459i / bVar.f12472c;
            e4.b bVar32 = this.f12454c;
            if (i13 <= 0) {
            }
            if (z11) {
                d(i14);
            }
            return z11;
        }

        @Override // e4.a.b
        public final void b(long j10) {
            this.f12459i = 0;
            this.f12460j = j10;
            this.f12461k = 0;
            this.f12462l = 0L;
        }

        @Override // e4.a.b
        public final void c(int i10, long j10) {
            this.f12452a.l(new d(this.f12454c, this.f12455d, i10, j10));
            this.f12453b.c(this.h);
        }

        public final void d(int i10) {
            long j10 = this.f12460j;
            long j11 = this.f12462l;
            e4.b bVar = this.f12454c;
            long Q = j10 + y.Q(j11, 1000000L, bVar.f12471b);
            int i11 = i10 * 2 * bVar.f12470a;
            this.f12453b.b(Q, 1, i11, this.f12461k - i11, null);
            this.f12462l += i10;
            this.f12461k -= i11;
        }
    }

    /* compiled from: WavExtractor.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(o oVar, long j10);

        void b(long j10);

        void c(int i10, long j10);
    }

    /* compiled from: WavExtractor.java */
    /* loaded from: classes.dex */
    public static final class c implements b {

        /* renamed from: a, reason: collision with root package name */
        public final p f12463a;

        /* renamed from: b, reason: collision with root package name */
        public final f0 f12464b;

        /* renamed from: c, reason: collision with root package name */
        public final e4.b f12465c;

        /* renamed from: d, reason: collision with root package name */
        public final i f12466d;

        /* renamed from: e, reason: collision with root package name */
        public final int f12467e;

        /* renamed from: f, reason: collision with root package name */
        public long f12468f;

        /* renamed from: g, reason: collision with root package name */
        public int f12469g;
        public long h;

        public c(p pVar, f0 f0Var, e4.b bVar, String str, int i10) {
            this.f12463a = pVar;
            this.f12464b = f0Var;
            this.f12465c = bVar;
            int i11 = bVar.f12473d;
            int i12 = bVar.f12470a;
            int i13 = (i11 * i12) / 8;
            int i14 = bVar.f12472c;
            if (i14 == i13) {
                int i15 = bVar.f12471b;
                int i16 = i15 * i13;
                int i17 = i16 * 8;
                int max = Math.max(i13, i16 / 10);
                this.f12467e = max;
                i.a aVar = new i.a();
                aVar.f3988k = str;
                aVar.f3984f = i17;
                aVar.f3985g = i17;
                aVar.f3989l = max;
                aVar.f4000x = i12;
                aVar.f4001y = i15;
                aVar.f4002z = i10;
                this.f12466d = new i(aVar);
                return;
            }
            throw ParserException.a("Expected block size: " + i13 + "; got: " + i14, null);
        }

        @Override // e4.a.b
        public final boolean a(o oVar, long j10) {
            int i10;
            int i11;
            long j11 = j10;
            while (j11 > 0 && (i10 = this.f12469g) < (i11 = this.f12467e)) {
                int e10 = this.f12464b.e(oVar, (int) Math.min(i11 - i10, j11), true);
                if (e10 == -1) {
                    j11 = 0;
                } else {
                    this.f12469g += e10;
                    j11 -= e10;
                }
            }
            int i12 = this.f12465c.f12472c;
            int i13 = this.f12469g / i12;
            if (i13 > 0) {
                long Q = this.f12468f + y.Q(this.h, 1000000L, r1.f12471b);
                int i14 = i13 * i12;
                int i15 = this.f12469g - i14;
                this.f12464b.b(Q, 1, i14, i15, null);
                this.h += i13;
                this.f12469g = i15;
            }
            if (j11 <= 0) {
                return true;
            }
            return false;
        }

        @Override // e4.a.b
        public final void b(long j10) {
            this.f12468f = j10;
            this.f12469g = 0;
            this.h = 0L;
        }

        @Override // e4.a.b
        public final void c(int i10, long j10) {
            this.f12463a.l(new d(this.f12465c, 1, i10, j10));
            this.f12464b.c(this.f12466d);
        }
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f12443a = pVar;
        this.f12444b = pVar.t(0, 1);
        pVar.o();
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        int i10;
        if (j10 == 0) {
            i10 = 0;
        } else {
            i10 = 4;
        }
        this.f12445c = i10;
        b bVar = this.f12447e;
        if (bVar != null) {
            bVar.b(j11);
        }
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        return e4.c.a(oVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x017c, code lost:
    
        if (r9 != 65534) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0181, code lost:
    
        if (r2 == 32) goto L60;
     */
    /* JADX WARN: Removed duplicated region for block: B:55:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01a7  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        boolean z10;
        boolean z11;
        byte[] bArr;
        int i10;
        g.j(this.f12444b);
        int i11 = y.f11361a;
        int i12 = this.f12445c;
        int i13 = 4;
        boolean z12 = true;
        if (i12 != 0) {
            long j10 = -1;
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 == 4) {
                            if (this.f12449g == -1) {
                                z12 = false;
                            }
                            g.i(z12);
                            long position = this.f12449g - oVar.getPosition();
                            b bVar = this.f12447e;
                            bVar.getClass();
                            if (bVar.a(oVar, position)) {
                                return -1;
                            }
                            return 0;
                        }
                        throw new IllegalStateException();
                    }
                    oVar.i();
                    c.a b9 = e4.c.b(1684108385, oVar, new q(8));
                    oVar.j(8);
                    Pair create = Pair.create(Long.valueOf(oVar.getPosition()), Long.valueOf(b9.f12476b));
                    this.f12448f = ((Long) create.first).intValue();
                    long longValue = ((Long) create.second).longValue();
                    long j11 = this.f12446d;
                    if (j11 != -1 && longValue == 4294967295L) {
                        longValue = j11;
                    }
                    this.f12449g = this.f12448f + longValue;
                    long length = oVar.getLength();
                    if (length != -1 && this.f12449g > length) {
                        k.f("WavExtractor", "Data exceeds input length: " + this.f12449g + ", " + length);
                        this.f12449g = length;
                    }
                    b bVar2 = this.f12447e;
                    bVar2.getClass();
                    bVar2.c(this.f12448f, this.f12449g);
                    this.f12445c = 4;
                    return 0;
                }
                q qVar = new q(16);
                long j12 = e4.c.b(1718449184, oVar, qVar).f12476b;
                if (j12 >= 16) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                g.i(z11);
                oVar.l(qVar.f11343a, 0, 16);
                qVar.G(0);
                int n10 = qVar.n();
                int n11 = qVar.n();
                int m4 = qVar.m();
                qVar.m();
                int n12 = qVar.n();
                int n13 = qVar.n();
                int i14 = ((int) j12) - 16;
                if (i14 > 0) {
                    bArr = new byte[i14];
                    oVar.l(bArr, 0, i14);
                } else {
                    bArr = y.f11366f;
                }
                oVar.j((int) (oVar.e() - oVar.getPosition()));
                e4.b bVar3 = new e4.b(n10, n11, m4, n12, n13, bArr);
                if (n10 == 17) {
                    this.f12447e = new C0172a(this.f12443a, this.f12444b, bVar3);
                } else if (n10 == 6) {
                    this.f12447e = new c(this.f12443a, this.f12444b, bVar3, "audio/g711-alaw", -1);
                } else if (n10 == 7) {
                    this.f12447e = new c(this.f12443a, this.f12444b, bVar3, "audio/g711-mlaw", -1);
                } else {
                    if (n10 != 1) {
                        if (n10 != 3) {
                        }
                        i10 = 0;
                        if (i10 == 0) {
                            this.f12447e = new c(this.f12443a, this.f12444b, bVar3, "audio/raw", i10);
                        } else {
                            throw ParserException.c("Unsupported WAV format type: " + n10);
                        }
                    }
                    i13 = y.v(n13);
                    i10 = i13;
                    if (i10 == 0) {
                    }
                }
                this.f12445c = 3;
                return 0;
            }
            q qVar2 = new q(8);
            c.a a10 = c.a.a(oVar, qVar2);
            if (a10.f12475a != 1685272116) {
                oVar.i();
            } else {
                oVar.f(8);
                qVar2.G(0);
                oVar.l(qVar2.f11343a, 0, 8);
                j10 = qVar2.j();
                oVar.j(((int) a10.f12476b) + 8);
            }
            this.f12446d = j10;
            this.f12445c = 2;
            return 0;
        }
        if (oVar.getPosition() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        g.i(z10);
        int i15 = this.f12448f;
        if (i15 != -1) {
            oVar.j(i15);
            this.f12445c = 4;
        } else if (e4.c.a(oVar)) {
            oVar.j((int) (oVar.e() - oVar.getPosition()));
            this.f12445c = 1;
        } else {
            throw ParserException.a("Unsupported or unrecognized wav file type.", null);
        }
        return 0;
    }

    @Override // b3.n
    public final void a() {
    }
}
