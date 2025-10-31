package d4;

import androidx.media3.common.i;
import b3.f0;
import d4.d0;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: H263Reader.java */
/* loaded from: classes.dex */
public final class l implements j {

    /* renamed from: l, reason: collision with root package name */
    public static final float[] f11562l = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};

    /* renamed from: a, reason: collision with root package name */
    public final e0 f11563a;

    /* renamed from: f, reason: collision with root package name */
    public b f11568f;

    /* renamed from: g, reason: collision with root package name */
    public long f11569g;
    public String h;

    /* renamed from: i, reason: collision with root package name */
    public f0 f11570i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f11571j;

    /* renamed from: c, reason: collision with root package name */
    public final boolean[] f11565c = new boolean[4];

    /* renamed from: d, reason: collision with root package name */
    public final a f11566d = new a();

    /* renamed from: k, reason: collision with root package name */
    public long f11572k = -9223372036854775807L;

    /* renamed from: e, reason: collision with root package name */
    public final r f11567e = new r(178);

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11564b = new d2.q();

    /* compiled from: H263Reader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: f, reason: collision with root package name */
        public static final byte[] f11573f = {0, 0, 1};

        /* renamed from: a, reason: collision with root package name */
        public boolean f11574a;

        /* renamed from: b, reason: collision with root package name */
        public int f11575b;

        /* renamed from: c, reason: collision with root package name */
        public int f11576c;

        /* renamed from: d, reason: collision with root package name */
        public int f11577d;

        /* renamed from: e, reason: collision with root package name */
        public byte[] f11578e = new byte[128];

        public final void a(byte[] bArr, int i10, int i11) {
            if (!this.f11574a) {
                return;
            }
            int i12 = i11 - i10;
            byte[] bArr2 = this.f11578e;
            int length = bArr2.length;
            int i13 = this.f11576c;
            if (length < i13 + i12) {
                this.f11578e = Arrays.copyOf(bArr2, (i13 + i12) * 2);
            }
            System.arraycopy(bArr, i10, this.f11578e, this.f11576c, i12);
            this.f11576c += i12;
        }
    }

    /* compiled from: H263Reader.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final f0 f11579a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f11580b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f11581c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f11582d;

        /* renamed from: e, reason: collision with root package name */
        public int f11583e;

        /* renamed from: f, reason: collision with root package name */
        public int f11584f;

        /* renamed from: g, reason: collision with root package name */
        public long f11585g;
        public long h;

        public b(f0 f0Var) {
            this.f11579a = f0Var;
        }

        public final void a(byte[] bArr, int i10, int i11) {
            boolean z10;
            if (this.f11581c) {
                int i12 = this.f11584f;
                int i13 = (i10 + 1) - i12;
                if (i13 < i11) {
                    if (((bArr[i13] & 192) >> 6) == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    this.f11582d = z10;
                    this.f11581c = false;
                    return;
                }
                this.f11584f = (i11 - i10) + i12;
            }
        }
    }

    public l(e0 e0Var) {
        this.f11563a = e0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0231 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0279  */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        int i10;
        int i11;
        boolean z10;
        b bVar;
        boolean z11;
        boolean z12;
        long j10;
        int i12;
        int i13;
        boolean z13;
        float f10;
        ac.g.j(this.f11568f);
        ac.g.j(this.f11570i);
        int i14 = qVar.f11344b;
        int i15 = qVar.f11345c;
        byte[] bArr = qVar.f11343a;
        int i16 = i15 - i14;
        this.f11569g += i16;
        this.f11570i.a(i16, qVar);
        while (true) {
            int b9 = b3.a0.b(bArr, i14, i15, this.f11565c);
            a aVar = this.f11566d;
            r rVar = this.f11567e;
            if (b9 == i15) {
                if (!this.f11571j) {
                    aVar.a(bArr, i14, i15);
                }
                this.f11568f.a(bArr, i14, i15);
                if (rVar != null) {
                    rVar.a(bArr, i14, i15);
                    return;
                }
                return;
            }
            int i17 = b9 + 3;
            int i18 = qVar.f11343a[i17] & 255;
            int i19 = b9 - i14;
            if (!this.f11571j) {
                if (i19 > 0) {
                    aVar.a(bArr, i14, b9);
                }
                if (i19 < 0) {
                    i13 = -i19;
                } else {
                    i13 = 0;
                }
                int i20 = aVar.f11575b;
                if (i20 != 0) {
                    if (i20 != 1) {
                        if (i20 != 2) {
                            if (i20 != 3) {
                                if (i20 == 4) {
                                    if (i18 == 179 || i18 == 181) {
                                        aVar.f11576c -= i13;
                                        aVar.f11574a = false;
                                        z13 = true;
                                        if (z13) {
                                            f0 f0Var = this.f11570i;
                                            int i21 = aVar.f11577d;
                                            String str = this.h;
                                            str.getClass();
                                            byte[] copyOf = Arrays.copyOf(aVar.f11578e, aVar.f11576c);
                                            i11 = i17;
                                            d2.p pVar = new d2.p(copyOf, copyOf.length);
                                            pVar.n(i21);
                                            pVar.n(4);
                                            pVar.l();
                                            pVar.m(8);
                                            if (pVar.f()) {
                                                pVar.m(4);
                                                pVar.m(3);
                                            }
                                            int g4 = pVar.g(4);
                                            i10 = i15;
                                            if (g4 == 15) {
                                                int g10 = pVar.g(8);
                                                int g11 = pVar.g(8);
                                                if (g11 == 0) {
                                                    d2.k.f("H263Reader", "Invalid aspect ratio");
                                                    f10 = 1.0f;
                                                    if (pVar.f()) {
                                                        pVar.m(2);
                                                        pVar.m(1);
                                                        if (pVar.f()) {
                                                            pVar.m(15);
                                                            pVar.l();
                                                            pVar.m(15);
                                                            pVar.l();
                                                            pVar.m(15);
                                                            pVar.l();
                                                            pVar.m(3);
                                                            pVar.m(11);
                                                            pVar.l();
                                                            pVar.m(15);
                                                            pVar.l();
                                                        }
                                                    }
                                                    if (pVar.g(2) != 0) {
                                                        d2.k.f("H263Reader", "Unhandled video object layer shape");
                                                    }
                                                    pVar.l();
                                                    int g12 = pVar.g(16);
                                                    pVar.l();
                                                    if (pVar.f()) {
                                                        if (g12 == 0) {
                                                            d2.k.f("H263Reader", "Invalid vop_increment_time_resolution");
                                                        } else {
                                                            int i22 = 0;
                                                            for (int i23 = g12 - 1; i23 > 0; i23 >>= 1) {
                                                                i22++;
                                                            }
                                                            pVar.m(i22);
                                                        }
                                                    }
                                                    pVar.l();
                                                    int g13 = pVar.g(13);
                                                    pVar.l();
                                                    int g14 = pVar.g(13);
                                                    pVar.l();
                                                    pVar.l();
                                                    i.a aVar2 = new i.a();
                                                    aVar2.f3979a = str;
                                                    aVar2.f3988k = "video/mp4v-es";
                                                    aVar2.f3993p = g13;
                                                    aVar2.f3994q = g14;
                                                    aVar2.f3997t = f10;
                                                    aVar2.f3990m = Collections.singletonList(copyOf);
                                                    f0Var.c(new androidx.media3.common.i(aVar2));
                                                    this.f11571j = true;
                                                } else {
                                                    f10 = g10 / g11;
                                                    if (pVar.f()) {
                                                    }
                                                    if (pVar.g(2) != 0) {
                                                    }
                                                    pVar.l();
                                                    int g122 = pVar.g(16);
                                                    pVar.l();
                                                    if (pVar.f()) {
                                                    }
                                                    pVar.l();
                                                    int g132 = pVar.g(13);
                                                    pVar.l();
                                                    int g142 = pVar.g(13);
                                                    pVar.l();
                                                    pVar.l();
                                                    i.a aVar22 = new i.a();
                                                    aVar22.f3979a = str;
                                                    aVar22.f3988k = "video/mp4v-es";
                                                    aVar22.f3993p = g132;
                                                    aVar22.f3994q = g142;
                                                    aVar22.f3997t = f10;
                                                    aVar22.f3990m = Collections.singletonList(copyOf);
                                                    f0Var.c(new androidx.media3.common.i(aVar22));
                                                    this.f11571j = true;
                                                }
                                            } else if (g4 < 7) {
                                                f10 = f11562l[g4];
                                                if (pVar.f()) {
                                                }
                                                if (pVar.g(2) != 0) {
                                                }
                                                pVar.l();
                                                int g1222 = pVar.g(16);
                                                pVar.l();
                                                if (pVar.f()) {
                                                }
                                                pVar.l();
                                                int g1322 = pVar.g(13);
                                                pVar.l();
                                                int g1422 = pVar.g(13);
                                                pVar.l();
                                                pVar.l();
                                                i.a aVar222 = new i.a();
                                                aVar222.f3979a = str;
                                                aVar222.f3988k = "video/mp4v-es";
                                                aVar222.f3993p = g1322;
                                                aVar222.f3994q = g1422;
                                                aVar222.f3997t = f10;
                                                aVar222.f3990m = Collections.singletonList(copyOf);
                                                f0Var.c(new androidx.media3.common.i(aVar222));
                                                this.f11571j = true;
                                            } else {
                                                d2.k.f("H263Reader", "Invalid aspect ratio");
                                                f10 = 1.0f;
                                                if (pVar.f()) {
                                                }
                                                if (pVar.g(2) != 0) {
                                                }
                                                pVar.l();
                                                int g12222 = pVar.g(16);
                                                pVar.l();
                                                if (pVar.f()) {
                                                }
                                                pVar.l();
                                                int g13222 = pVar.g(13);
                                                pVar.l();
                                                int g14222 = pVar.g(13);
                                                pVar.l();
                                                pVar.l();
                                                i.a aVar2222 = new i.a();
                                                aVar2222.f3979a = str;
                                                aVar2222.f3988k = "video/mp4v-es";
                                                aVar2222.f3993p = g13222;
                                                aVar2222.f3994q = g14222;
                                                aVar2222.f3997t = f10;
                                                aVar2222.f3990m = Collections.singletonList(copyOf);
                                                f0Var.c(new androidx.media3.common.i(aVar2222));
                                                this.f11571j = true;
                                            }
                                            this.f11568f.a(bArr, i14, b9);
                                            if (rVar != null) {
                                                if (i19 > 0) {
                                                    rVar.a(bArr, i14, b9);
                                                    i12 = 0;
                                                } else {
                                                    i12 = -i19;
                                                }
                                                if (rVar.b(i12)) {
                                                    int e10 = b3.a0.e(rVar.f11696d, rVar.f11697e);
                                                    int i24 = d2.y.f11361a;
                                                    byte[] bArr2 = rVar.f11696d;
                                                    d2.q qVar2 = this.f11564b;
                                                    qVar2.E(bArr2, e10);
                                                    this.f11563a.a(this.f11572k, qVar2);
                                                }
                                                if (i18 == 178) {
                                                    z10 = true;
                                                    if (qVar.f11343a[b9 + 2] == 1) {
                                                        rVar.d(i18);
                                                    }
                                                    int i25 = i10 - b9;
                                                    long j11 = this.f11569g - i25;
                                                    bVar = this.f11568f;
                                                    boolean z14 = this.f11571j;
                                                    if (bVar.f11583e == 182 && z14 && bVar.f11580b) {
                                                        j10 = bVar.h;
                                                        if (j10 != -9223372036854775807L) {
                                                            bVar.f11579a.b(j10, bVar.f11582d ? 1 : 0, (int) (j11 - bVar.f11585g), i25, null);
                                                        }
                                                    }
                                                    if (bVar.f11583e != 179) {
                                                        bVar.f11585g = j11;
                                                    }
                                                    b bVar2 = this.f11568f;
                                                    long j12 = this.f11572k;
                                                    bVar2.f11583e = i18;
                                                    bVar2.f11582d = false;
                                                    if (i18 == 182 && i18 != 179) {
                                                        z11 = false;
                                                    } else {
                                                        z11 = z10;
                                                    }
                                                    bVar2.f11580b = z11;
                                                    if (i18 == 182) {
                                                        z12 = z10;
                                                    } else {
                                                        z12 = false;
                                                    }
                                                    bVar2.f11581c = z12;
                                                    bVar2.f11584f = 0;
                                                    bVar2.h = j12;
                                                    i14 = i11;
                                                    i15 = i10;
                                                }
                                            }
                                            z10 = true;
                                            int i252 = i10 - b9;
                                            long j112 = this.f11569g - i252;
                                            bVar = this.f11568f;
                                            boolean z142 = this.f11571j;
                                            if (bVar.f11583e == 182) {
                                                j10 = bVar.h;
                                                if (j10 != -9223372036854775807L) {
                                                }
                                            }
                                            if (bVar.f11583e != 179) {
                                            }
                                            b bVar22 = this.f11568f;
                                            long j122 = this.f11572k;
                                            bVar22.f11583e = i18;
                                            bVar22.f11582d = false;
                                            if (i18 == 182) {
                                            }
                                            z11 = z10;
                                            bVar22.f11580b = z11;
                                            if (i18 == 182) {
                                            }
                                            bVar22.f11581c = z12;
                                            bVar22.f11584f = 0;
                                            bVar22.h = j122;
                                            i14 = i11;
                                            i15 = i10;
                                        }
                                    }
                                } else {
                                    throw new IllegalStateException();
                                }
                            } else if ((i18 & 240) != 32) {
                                d2.k.f("H263Reader", "Unexpected start code value");
                                aVar.f11574a = false;
                                aVar.f11576c = 0;
                                aVar.f11575b = 0;
                            } else {
                                aVar.f11577d = aVar.f11576c;
                                aVar.f11575b = 4;
                            }
                        } else if (i18 > 31) {
                            d2.k.f("H263Reader", "Unexpected start code value");
                            aVar.f11574a = false;
                            aVar.f11576c = 0;
                            aVar.f11575b = 0;
                        } else {
                            aVar.f11575b = 3;
                        }
                    } else if (i18 != 181) {
                        d2.k.f("H263Reader", "Unexpected start code value");
                        aVar.f11574a = false;
                        aVar.f11576c = 0;
                        aVar.f11575b = 0;
                    } else {
                        aVar.f11575b = 2;
                    }
                } else if (i18 == 176) {
                    aVar.f11575b = 1;
                    aVar.f11574a = true;
                }
                aVar.a(a.f11573f, 0, 3);
                z13 = false;
                if (z13) {
                }
            }
            i10 = i15;
            i11 = i17;
            this.f11568f.a(bArr, i14, b9);
            if (rVar != null) {
            }
            z10 = true;
            int i2522 = i10 - b9;
            long j1122 = this.f11569g - i2522;
            bVar = this.f11568f;
            boolean z1422 = this.f11571j;
            if (bVar.f11583e == 182) {
            }
            if (bVar.f11583e != 179) {
            }
            b bVar222 = this.f11568f;
            long j1222 = this.f11572k;
            bVar222.f11583e = i18;
            bVar222.f11582d = false;
            if (i18 == 182) {
            }
            z11 = z10;
            bVar222.f11580b = z11;
            if (i18 == 182) {
            }
            bVar222.f11581c = z12;
            bVar222.f11584f = 0;
            bVar222.h = j1222;
            i14 = i11;
            i15 = i10;
        }
    }

    @Override // d4.j
    public final void c() {
        b3.a0.a(this.f11565c);
        a aVar = this.f11566d;
        aVar.f11574a = false;
        aVar.f11576c = 0;
        aVar.f11575b = 0;
        b bVar = this.f11568f;
        if (bVar != null) {
            bVar.f11580b = false;
            bVar.f11581c = false;
            bVar.f11582d = false;
            bVar.f11583e = -1;
        }
        r rVar = this.f11567e;
        if (rVar != null) {
            rVar.c();
        }
        this.f11569g = 0L;
        this.f11572k = -9223372036854775807L;
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.h = dVar.f11489e;
        dVar.b();
        f0 t7 = pVar.t(dVar.f11488d, 2);
        this.f11570i = t7;
        this.f11568f = new b(t7);
        e0 e0Var = this.f11563a;
        if (e0Var != null) {
            e0Var.b(pVar, dVar);
        }
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11572k = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
