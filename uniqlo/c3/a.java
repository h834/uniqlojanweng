package c3;

import ac.g;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.h;
import b3.n;
import b3.o;
import b3.p;
import d2.y;
import java.io.EOFException;
import java.util.Arrays;

/* compiled from: AmrExtractor.java */
/* loaded from: classes.dex */
public final class a implements n {

    /* renamed from: q, reason: collision with root package name */
    public static final int[] f7069q;

    /* renamed from: t, reason: collision with root package name */
    public static final int f7072t;

    /* renamed from: c, reason: collision with root package name */
    public boolean f7075c;

    /* renamed from: d, reason: collision with root package name */
    public long f7076d;

    /* renamed from: e, reason: collision with root package name */
    public int f7077e;

    /* renamed from: f, reason: collision with root package name */
    public int f7078f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7079g;
    public long h;

    /* renamed from: j, reason: collision with root package name */
    public int f7081j;

    /* renamed from: k, reason: collision with root package name */
    public long f7082k;

    /* renamed from: l, reason: collision with root package name */
    public p f7083l;

    /* renamed from: m, reason: collision with root package name */
    public f0 f7084m;

    /* renamed from: n, reason: collision with root package name */
    public d0 f7085n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f7086o;

    /* renamed from: p, reason: collision with root package name */
    public static final int[] f7068p = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f7070r = y.C("#!AMR\n");

    /* renamed from: s, reason: collision with root package name */
    public static final byte[] f7071s = y.C("#!AMR-WB\n");

    /* renamed from: b, reason: collision with root package name */
    public final int f7074b = 0;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f7073a = new byte[1];

    /* renamed from: i, reason: collision with root package name */
    public int f7080i = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        f7069q = iArr;
        f7072t = iArr[8];
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if (r0 != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b(o oVar) {
        String str;
        boolean z10;
        boolean z11;
        oVar.i();
        byte[] bArr = this.f7073a;
        boolean z12 = false;
        oVar.l(bArr, 0, 1);
        byte b9 = bArr[0];
        if ((b9 & 131) <= 0) {
            int i10 = (b9 >> 3) & 15;
            if (i10 >= 0 && i10 <= 15) {
                boolean z13 = this.f7075c;
                if (z13 && (i10 < 10 || i10 > 13)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (!z13 && (i10 < 12 || i10 > 14)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                }
                z12 = true;
            }
            if (!z12) {
                StringBuilder sb2 = new StringBuilder("Illegal AMR ");
                if (this.f7075c) {
                    str = "WB";
                } else {
                    str = "NB";
                }
                sb2.append(str);
                sb2.append(" frame type ");
                sb2.append(i10);
                throw ParserException.a(sb2.toString(), null);
            }
            if (this.f7075c) {
                return f7069q[i10];
            }
            return f7068p[i10];
        }
        throw ParserException.a("Invalid padding bits for frame header " + ((int) b9), null);
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f7083l = pVar;
        this.f7084m = pVar.t(0, 1);
        pVar.o();
    }

    public final boolean d(o oVar) {
        oVar.i();
        byte[] bArr = f7070r;
        byte[] bArr2 = new byte[bArr.length];
        oVar.l(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.f7075c = false;
            oVar.j(bArr.length);
            return true;
        }
        oVar.i();
        byte[] bArr3 = f7071s;
        byte[] bArr4 = new byte[bArr3.length];
        oVar.l(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.f7075c = true;
        oVar.j(bArr3.length);
        return true;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.f7076d = 0L;
        this.f7077e = 0;
        this.f7078f = 0;
        if (j10 != 0) {
            d0 d0Var = this.f7085n;
            if (d0Var instanceof h) {
                this.f7082k = ((Math.max(0L, j10 - ((h) d0Var).f6487b) * 8) * 1000000) / r0.f6490e;
                return;
            }
        }
        this.f7082k = 0L;
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        return d(oVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ab  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        int i10;
        int i11;
        boolean z10;
        String str;
        int i12;
        g.j(this.f7084m);
        int i13 = y.f11361a;
        if (oVar.getPosition() == 0 && !d(oVar)) {
            throw ParserException.a("Could not find AMR header.", null);
        }
        if (!this.f7086o) {
            this.f7086o = true;
            boolean z11 = this.f7075c;
            if (z11) {
                str = "audio/amr-wb";
            } else {
                str = "audio/3gpp";
            }
            if (z11) {
                i12 = 16000;
            } else {
                i12 = 8000;
            }
            f0 f0Var = this.f7084m;
            i.a aVar = new i.a();
            aVar.f3988k = str;
            aVar.f3989l = f7072t;
            aVar.f4000x = 1;
            aVar.f4001y = i12;
            f0Var.c(new i(aVar));
        }
        if (this.f7078f == 0) {
            try {
                int b9 = b(oVar);
                this.f7077e = b9;
                this.f7078f = b9;
                if (this.f7080i == -1) {
                    this.h = oVar.getPosition();
                    this.f7080i = this.f7077e;
                }
                if (this.f7080i == this.f7077e) {
                    this.f7081j++;
                }
            } catch (EOFException unused) {
            }
        }
        int e10 = this.f7084m.e(oVar, this.f7078f, true);
        if (e10 != -1) {
            int i14 = this.f7078f - e10;
            this.f7078f = i14;
            if (i14 <= 0) {
                this.f7084m.b(this.f7082k + this.f7076d, 1, this.f7077e, 0, null);
                this.f7076d += 20000;
            }
            i10 = 0;
            long length = oVar.getLength();
            if (!this.f7079g) {
                int i15 = this.f7074b;
                if ((i15 & 1) != 0 && length != -1 && ((i11 = this.f7080i) == -1 || i11 == this.f7077e)) {
                    if (this.f7081j >= 20 || i10 == -1) {
                        if ((i15 & 2) != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        h hVar = new h(length, (int) (((i11 * 8) * 1000000) / 20000), i11, this.h, z10);
                        this.f7085n = hVar;
                        this.f7083l.l(hVar);
                        this.f7079g = true;
                    }
                } else {
                    d0.b bVar = new d0.b(-9223372036854775807L);
                    this.f7085n = bVar;
                    this.f7083l.l(bVar);
                    this.f7079g = true;
                }
            }
            return i10;
        }
        i10 = -1;
        long length2 = oVar.getLength();
        if (!this.f7079g) {
        }
        return i10;
    }

    @Override // b3.n
    public final void a() {
    }
}
