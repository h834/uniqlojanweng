package d4;

import androidx.media3.common.i;
import b3.f0;
import d4.d0;

/* compiled from: Id3Reader.java */
/* loaded from: classes.dex */
public final class o implements j {

    /* renamed from: b, reason: collision with root package name */
    public f0 f11658b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f11659c;

    /* renamed from: e, reason: collision with root package name */
    public int f11661e;

    /* renamed from: f, reason: collision with root package name */
    public int f11662f;

    /* renamed from: a, reason: collision with root package name */
    public final d2.q f11657a = new d2.q(10);

    /* renamed from: d, reason: collision with root package name */
    public long f11660d = -9223372036854775807L;

    @Override // d4.j
    public final void a(d2.q qVar) {
        ac.g.j(this.f11658b);
        if (!this.f11659c) {
            return;
        }
        int i10 = qVar.f11345c - qVar.f11344b;
        int i11 = this.f11662f;
        if (i11 < 10) {
            int min = Math.min(i10, 10 - i11);
            byte[] bArr = qVar.f11343a;
            int i12 = qVar.f11344b;
            d2.q qVar2 = this.f11657a;
            System.arraycopy(bArr, i12, qVar2.f11343a, this.f11662f, min);
            if (this.f11662f + min == 10) {
                qVar2.G(0);
                if (73 == qVar2.v() && 68 == qVar2.v() && 51 == qVar2.v()) {
                    qVar2.H(3);
                    this.f11661e = qVar2.u() + 10;
                } else {
                    d2.k.f("Id3Reader", "Discarding invalid ID3 tag");
                    this.f11659c = false;
                    return;
                }
            }
        }
        int min2 = Math.min(i10, this.f11661e - this.f11662f);
        this.f11658b.a(min2, qVar);
        this.f11662f += min2;
    }

    @Override // d4.j
    public final void c() {
        this.f11659c = false;
        this.f11660d = -9223372036854775807L;
    }

    @Override // d4.j
    public final void d() {
        int i10;
        ac.g.j(this.f11658b);
        if (this.f11659c && (i10 = this.f11661e) != 0 && this.f11662f == i10) {
            long j10 = this.f11660d;
            if (j10 != -9223372036854775807L) {
                this.f11658b.b(j10, 1, i10, 0, null);
            }
            this.f11659c = false;
        }
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        f0 t7 = pVar.t(dVar.f11488d, 5);
        this.f11658b = t7;
        i.a aVar = new i.a();
        dVar.b();
        aVar.f3979a = dVar.f11489e;
        aVar.f3988k = "application/id3";
        t7.c(new androidx.media3.common.i(aVar));
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if ((i10 & 4) == 0) {
            return;
        }
        this.f11659c = true;
        if (j10 != -9223372036854775807L) {
            this.f11660d = j10;
        }
        this.f11661e = 0;
        this.f11662f = 0;
    }
}
