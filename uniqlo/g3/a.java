package g3;

import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.common.m;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.n;
import b3.o;
import b3.p;
import d2.k;
import d2.q;
import g3.b;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import s3.g;

/* compiled from: JpegExtractor.java */
/* loaded from: classes.dex */
public final class a implements n {

    /* renamed from: b, reason: collision with root package name */
    public p f14572b;

    /* renamed from: c, reason: collision with root package name */
    public int f14573c;

    /* renamed from: d, reason: collision with root package name */
    public int f14574d;

    /* renamed from: e, reason: collision with root package name */
    public int f14575e;

    /* renamed from: g, reason: collision with root package name */
    public n3.b f14577g;
    public o h;

    /* renamed from: i, reason: collision with root package name */
    public c f14578i;

    /* renamed from: j, reason: collision with root package name */
    public g f14579j;

    /* renamed from: a, reason: collision with root package name */
    public final q f14571a = new q(6);

    /* renamed from: f, reason: collision with root package name */
    public long f14576f = -1;

    @Override // b3.n
    public final void a() {
        g gVar = this.f14579j;
        if (gVar != null) {
            gVar.getClass();
        }
    }

    public final void b() {
        d(new m.b[0]);
        p pVar = this.f14572b;
        pVar.getClass();
        pVar.o();
        this.f14572b.l(new d0.b(-9223372036854775807L));
        this.f14573c = 6;
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f14572b = pVar;
    }

    public final void d(m.b... bVarArr) {
        p pVar = this.f14572b;
        pVar.getClass();
        f0 t7 = pVar.t(1024, 4);
        i.a aVar = new i.a();
        aVar.f3987j = "image/jpeg";
        aVar.f3986i = new m(bVarArr);
        t7.c(new i(aVar));
    }

    public final int e(b3.i iVar) {
        q qVar = this.f14571a;
        qVar.D(2);
        iVar.d(qVar.f11343a, 0, 2, false);
        return qVar.A();
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        if (j10 == 0) {
            this.f14573c = 0;
            this.f14579j = null;
        } else if (this.f14573c == 5) {
            g gVar = this.f14579j;
            gVar.getClass();
            gVar.f(j10, j11);
        }
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        b3.i iVar = (b3.i) oVar;
        if (e(iVar) != 65496) {
            return false;
        }
        int e10 = e(iVar);
        this.f14574d = e10;
        q qVar = this.f14571a;
        if (e10 == 65504) {
            qVar.D(2);
            iVar.d(qVar.f11343a, 0, 2, false);
            iVar.k(qVar.A() - 2, false);
            this.f14574d = e(iVar);
        }
        if (this.f14574d != 65505) {
            return false;
        }
        iVar.k(2, false);
        qVar.D(6);
        iVar.d(qVar.f11343a, 0, 6, false);
        if (qVar.w() != 1165519206 || qVar.A() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        String p10;
        b bVar;
        n3.b bVar2;
        long j10;
        int i10 = this.f14573c;
        q qVar = this.f14571a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 4) {
                        if (i10 != 5) {
                            if (i10 == 6) {
                                return -1;
                            }
                            throw new IllegalStateException();
                        }
                        if (this.f14578i == null || oVar != this.h) {
                            this.h = oVar;
                            this.f14578i = new c(oVar, this.f14576f);
                        }
                        g gVar = this.f14579j;
                        gVar.getClass();
                        int h = gVar.h(this.f14578i, c0Var);
                        if (h == 1) {
                            c0Var.f6433a += this.f14576f;
                        }
                        return h;
                    }
                    long position = oVar.getPosition();
                    long j11 = this.f14576f;
                    if (position != j11) {
                        c0Var.f6433a = j11;
                        return 1;
                    }
                    if (!oVar.d(qVar.f11343a, 0, 1, true)) {
                        b();
                    } else {
                        oVar.i();
                        if (this.f14579j == null) {
                            this.f14579j = new g();
                        }
                        c cVar = new c(oVar, this.f14576f);
                        this.f14578i = cVar;
                        if (this.f14579j.g(cVar)) {
                            g gVar2 = this.f14579j;
                            long j12 = this.f14576f;
                            p pVar = this.f14572b;
                            pVar.getClass();
                            gVar2.f30375r = new d(j12, pVar);
                            n3.b bVar3 = this.f14577g;
                            bVar3.getClass();
                            d(bVar3);
                            this.f14573c = 5;
                        } else {
                            b();
                        }
                    }
                    return 0;
                }
                if (this.f14574d == 65505) {
                    q qVar2 = new q(this.f14575e);
                    oVar.readFully(qVar2.f11343a, 0, this.f14575e);
                    if (this.f14577g == null && "http://ns.adobe.com/xap/1.0/".equals(qVar2.p()) && (p10 = qVar2.p()) != null) {
                        long length = oVar.getLength();
                        if (length != -1) {
                            try {
                                bVar = e.a(p10);
                            } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                                k.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                                bVar = null;
                            }
                            if (bVar != null) {
                                List<b.a> list = bVar.f14581b;
                                if (list.size() >= 2) {
                                    int size = list.size() - 1;
                                    long j13 = -1;
                                    long j14 = -1;
                                    long j15 = -1;
                                    long j16 = -1;
                                    boolean z10 = false;
                                    while (size >= 0) {
                                        b.a aVar = list.get(size);
                                        boolean equals = "video/mp4".equals(aVar.f14582a) | z10;
                                        if (size == 0) {
                                            length -= aVar.f14584c;
                                            j10 = 0;
                                        } else {
                                            j10 = length - aVar.f14583b;
                                        }
                                        long j17 = length;
                                        length = j10;
                                        if (equals && length != j17) {
                                            j16 = j17 - length;
                                            j15 = length;
                                            equals = false;
                                        }
                                        if (size == 0) {
                                            j13 = length;
                                            j14 = j17;
                                        }
                                        size--;
                                        z10 = equals;
                                    }
                                    if (j15 != -1 && j16 != -1 && j13 != -1 && j14 != -1) {
                                        bVar2 = new n3.b(j13, j14, bVar.f14580a, j15, j16);
                                        this.f14577g = bVar2;
                                        if (bVar2 != null) {
                                            this.f14576f = bVar2.f23971d;
                                        }
                                    }
                                }
                            }
                        }
                        bVar2 = null;
                        this.f14577g = bVar2;
                        if (bVar2 != null) {
                        }
                    }
                } else {
                    oVar.j(this.f14575e);
                }
                this.f14573c = 0;
                return 0;
            }
            qVar.D(2);
            oVar.readFully(qVar.f11343a, 0, 2);
            this.f14575e = qVar.A() - 2;
            this.f14573c = 2;
            return 0;
        }
        qVar.D(2);
        oVar.readFully(qVar.f11343a, 0, 2);
        int A = qVar.A();
        this.f14574d = A;
        if (A == 65498) {
            if (this.f14576f != -1) {
                this.f14573c = 4;
                return 0;
            }
            b();
            return 0;
        }
        if ((A < 65488 || A > 65497) && A != 65281) {
            this.f14573c = 1;
            return 0;
        }
        return 0;
    }
}
