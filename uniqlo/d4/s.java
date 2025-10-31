package d4;

import androidx.media3.common.i;
import b3.f0;
import d4.d0;

/* compiled from: PassthroughSectionPayloadReader.java */
/* loaded from: classes.dex */
public final class s implements x {

    /* renamed from: a, reason: collision with root package name */
    public androidx.media3.common.i f11698a;

    /* renamed from: b, reason: collision with root package name */
    public d2.v f11699b;

    /* renamed from: c, reason: collision with root package name */
    public f0 f11700c;

    public s(String str) {
        i.a aVar = new i.a();
        aVar.f3988k = str;
        this.f11698a = new androidx.media3.common.i(aVar);
    }

    @Override // d4.x
    public final void a(d2.q qVar) {
        long c10;
        long j10;
        long j11;
        ac.g.j(this.f11699b);
        int i10 = d2.y.f11361a;
        d2.v vVar = this.f11699b;
        synchronized (vVar) {
            long j12 = vVar.f11358c;
            if (j12 != -9223372036854775807L) {
                c10 = j12 + vVar.f11357b;
            } else {
                c10 = vVar.c();
            }
            j10 = c10;
        }
        d2.v vVar2 = this.f11699b;
        synchronized (vVar2) {
            j11 = vVar2.f11357b;
        }
        if (j10 != -9223372036854775807L && j11 != -9223372036854775807L) {
            androidx.media3.common.i iVar = this.f11698a;
            if (j11 != iVar.f3976x) {
                i.a aVar = new i.a(iVar);
                aVar.f3992o = j11;
                androidx.media3.common.i iVar2 = new androidx.media3.common.i(aVar);
                this.f11698a = iVar2;
                this.f11700c.c(iVar2);
            }
            int i11 = qVar.f11345c - qVar.f11344b;
            this.f11700c.a(i11, qVar);
            this.f11700c.b(j10, 1, i11, 0, null);
        }
    }

    @Override // d4.x
    public final void b(d2.v vVar, b3.p pVar, d0.d dVar) {
        this.f11699b = vVar;
        dVar.a();
        dVar.b();
        f0 t7 = pVar.t(dVar.f11488d, 5);
        this.f11700c = t7;
        t7.c(this.f11698a);
    }
}
