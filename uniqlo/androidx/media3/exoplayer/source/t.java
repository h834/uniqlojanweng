package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.i;
import d2.y;

/* compiled from: WrappingMediaSource.java */
/* loaded from: classes.dex */
public abstract class t extends c<Void> {

    /* renamed from: s, reason: collision with root package name */
    public final i f5201s;

    public t(i iVar) {
        this.f5201s = iVar;
    }

    @Override // androidx.media3.exoplayer.source.c
    public final void A(Void r1, i iVar, androidx.media3.common.t tVar) {
        D(tVar);
    }

    public abstract void D(androidx.media3.common.t tVar);

    public void E() {
        B(null, this.f5201s);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.common.k g() {
        return this.f5201s.g();
    }

    @Override // androidx.media3.exoplayer.source.i
    public final boolean i() {
        return this.f5201s.i();
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.common.t j() {
        return this.f5201s.j();
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.f5014r = iVar;
        this.f5013q = y.k(null);
        E();
    }

    @Override // androidx.media3.exoplayer.source.c
    public final i.b x(Void r1, i.b bVar) {
        return C(bVar);
    }

    @Override // androidx.media3.exoplayer.source.c
    public final long y(long j10, Object obj) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.c
    public final int z(int i10, Object obj) {
        return i10;
    }

    public i.b C(i.b bVar) {
        return bVar;
    }
}
