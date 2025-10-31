package t3;

import b3.d0;
import b3.e0;
import b3.o;
import d2.y;
import java.io.EOFException;
import java.io.IOException;

/* compiled from: DefaultOggSeeker.java */
/* loaded from: classes.dex */
public final class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final e f31468a;

    /* renamed from: b, reason: collision with root package name */
    public final long f31469b;

    /* renamed from: c, reason: collision with root package name */
    public final long f31470c;

    /* renamed from: d, reason: collision with root package name */
    public final h f31471d;

    /* renamed from: e, reason: collision with root package name */
    public int f31472e;

    /* renamed from: f, reason: collision with root package name */
    public long f31473f;

    /* renamed from: g, reason: collision with root package name */
    public long f31474g;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public long f31475i;

    /* renamed from: j, reason: collision with root package name */
    public long f31476j;

    /* renamed from: k, reason: collision with root package name */
    public long f31477k;

    /* renamed from: l, reason: collision with root package name */
    public long f31478l;

    /* compiled from: DefaultOggSeeker.java */
    /* renamed from: t3.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public final class C0441a implements d0 {
        public C0441a() {
        }

        @Override // b3.d0
        public final boolean e() {
            return true;
        }

        @Override // b3.d0
        public final d0.a i(long j10) {
            a aVar = a.this;
            long j11 = aVar.f31469b;
            long j12 = aVar.f31470c;
            e0 e0Var = new e0(j10, y.i(((((j12 - j11) * ((aVar.f31471d.f31511i * j10) / 1000000)) / aVar.f31473f) + j11) - 30000, j11, j12 - 1));
            return new d0.a(e0Var, e0Var);
        }

        @Override // b3.d0
        public final long j() {
            return (a.this.f31473f * 1000000) / r0.f31471d.f31511i;
        }
    }

    public a(h hVar, long j10, long j11, long j12, long j13, boolean z10) {
        boolean z11;
        if (j10 >= 0 && j11 > j10) {
            z11 = true;
        } else {
            z11 = false;
        }
        ac.g.c(z11);
        this.f31471d = hVar;
        this.f31469b = j10;
        this.f31470c = j11;
        if (j12 != j11 - j10 && !z10) {
            this.f31472e = 0;
        } else {
            this.f31473f = j13;
            this.f31472e = 4;
        }
        this.f31468a = new e();
    }

    @Override // t3.f
    public final d0 a() {
        if (this.f31473f != 0) {
            return new C0441a();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ce  */
    @Override // t3.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long b(o oVar) {
        e eVar;
        boolean z10;
        e eVar2;
        long j10;
        long j11;
        long j12;
        int i10 = this.f31472e;
        long j13 = this.f31470c;
        e eVar3 = this.f31468a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            return -1L;
                        }
                        throw new IllegalStateException();
                    }
                    eVar2 = eVar3;
                    j10 = -1;
                } else {
                    if (this.f31475i != this.f31476j) {
                        long position = oVar.getPosition();
                        if (!eVar3.b(oVar, this.f31476j)) {
                            long j14 = this.f31475i;
                            if (j14 != position) {
                                j11 = j14;
                                eVar2 = eVar3;
                            } else {
                                throw new IOException("No ogg page can be found.");
                            }
                        } else {
                            eVar3.a(oVar, false);
                            oVar.i();
                            long j15 = this.h;
                            long j16 = eVar3.f31495b;
                            long j17 = j15 - j16;
                            int i11 = eVar3.f31497d + eVar3.f31498e;
                            if (0 > j17 || j17 >= 72000) {
                                if (j17 < 0) {
                                    this.f31476j = position;
                                    this.f31478l = j16;
                                } else {
                                    this.f31475i = oVar.getPosition() + i11;
                                    this.f31477k = eVar3.f31495b;
                                }
                                long j18 = this.f31476j;
                                long j19 = this.f31475i;
                                if (j18 - j19 < 100000) {
                                    this.f31476j = j19;
                                    eVar2 = eVar3;
                                    j11 = j19;
                                } else {
                                    long j20 = i11;
                                    if (j17 <= 0) {
                                        j12 = 2;
                                    } else {
                                        j12 = 1;
                                    }
                                    long position2 = oVar.getPosition() - (j20 * j12);
                                    long j21 = this.f31476j;
                                    long j22 = this.f31475i;
                                    eVar2 = eVar3;
                                    j11 = y.i((((j21 - j22) * j17) / (this.f31478l - this.f31477k)) + position2, j22, j21 - 1);
                                }
                            }
                        }
                        j10 = -1;
                        if (j11 == j10) {
                            return j11;
                        }
                        this.f31472e = 3;
                    }
                    eVar2 = eVar3;
                    j10 = -1;
                    j11 = -1;
                    if (j11 == j10) {
                    }
                }
                e eVar4 = eVar2;
                while (true) {
                    eVar4.b(oVar, j10);
                    eVar4.a(oVar, false);
                    if (eVar4.f31495b > this.h) {
                        oVar.i();
                        this.f31472e = 4;
                        return -(this.f31477k + 2);
                    }
                    oVar.j(eVar4.f31497d + eVar4.f31498e);
                    this.f31475i = oVar.getPosition();
                    this.f31477k = eVar4.f31495b;
                    j10 = -1;
                }
            } else {
                eVar = eVar3;
            }
        } else {
            eVar = eVar3;
            long position3 = oVar.getPosition();
            this.f31474g = position3;
            this.f31472e = 1;
            long j23 = j13 - 65307;
            if (j23 > position3) {
                return j23;
            }
        }
        eVar.f31494a = 0;
        eVar.f31495b = 0L;
        eVar.f31496c = 0;
        eVar.f31497d = 0;
        eVar.f31498e = 0;
        if (eVar.b(oVar, -1L)) {
            eVar.a(oVar, false);
            oVar.j(eVar.f31497d + eVar.f31498e);
            long j24 = eVar.f31495b;
            while ((eVar.f31494a & 4) != 4 && eVar.b(oVar, -1L) && oVar.getPosition() < j13 && eVar.a(oVar, true)) {
                try {
                    oVar.j(eVar.f31497d + eVar.f31498e);
                    z10 = true;
                } catch (EOFException unused) {
                    z10 = false;
                }
                if (!z10) {
                    break;
                }
                j24 = eVar.f31495b;
            }
            this.f31473f = j24;
            this.f31472e = 4;
            return this.f31474g;
        }
        throw new EOFException();
    }

    @Override // t3.f
    public final void c(long j10) {
        this.h = y.i(j10, 0L, this.f31473f - 1);
        this.f31472e = 2;
        this.f31475i = this.f31469b;
        this.f31476j = this.f31470c;
        this.f31477k = 0L;
        this.f31478l = this.f31473f;
    }
}
