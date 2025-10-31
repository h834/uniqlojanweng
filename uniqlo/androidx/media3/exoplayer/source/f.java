package androidx.media3.exoplayer.source;

import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.i;
import d2.y;
import h2.i1;
import java.io.IOException;

/* compiled from: MaskingMediaPeriod.java */
/* loaded from: classes.dex */
public final class f implements h, h.a {

    /* renamed from: a, reason: collision with root package name */
    public final i.b f5041a;

    /* renamed from: b, reason: collision with root package name */
    public final long f5042b;

    /* renamed from: c, reason: collision with root package name */
    public final x2.b f5043c;

    /* renamed from: d, reason: collision with root package name */
    public i f5044d;

    /* renamed from: e, reason: collision with root package name */
    public h f5045e;

    /* renamed from: f, reason: collision with root package name */
    public h.a f5046f;

    /* renamed from: i, reason: collision with root package name */
    public long f5047i = -9223372036854775807L;

    public f(i.b bVar, x2.b bVar2, long j10) {
        this.f5041a = bVar;
        this.f5043c = bVar2;
        this.f5042b = j10;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.a();
    }

    @Override // androidx.media3.exoplayer.source.h.a
    public final void b(h hVar) {
        h.a aVar = this.f5046f;
        int i10 = y.f11361a;
        aVar.b(this);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public final void c(h hVar) {
        h.a aVar = this.f5046f;
        int i10 = y.f11361a;
        aVar.c(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.d(j10, i1Var);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        h hVar = this.f5045e;
        if (hVar != null && hVar.e(j10)) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        h hVar = this.f5045e;
        if (hVar != null && hVar.f()) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.g();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        hVar.h(j10);
    }

    public final void i(i.b bVar) {
        long j10 = this.f5047i;
        if (j10 == -9223372036854775807L) {
            j10 = this.f5042b;
        }
        i iVar = this.f5044d;
        iVar.getClass();
        h c10 = iVar.c(bVar, this.f5043c, j10);
        this.f5045e = c10;
        if (this.f5046f != null) {
            c10.q(this, j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
        long j11;
        long j12 = this.f5047i;
        if (j12 != -9223372036854775807L && j10 == this.f5042b) {
            this.f5047i = -9223372036854775807L;
            j11 = j12;
        } else {
            j11 = j10;
        }
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.j(iVarArr, zArr, oVarArr, zArr2, j11);
    }

    public final void k() {
        if (this.f5045e != null) {
            i iVar = this.f5044d;
            iVar.getClass();
            iVar.n(this.f5045e);
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        try {
            h hVar = this.f5045e;
            if (hVar != null) {
                hVar.m();
                return;
            }
            i iVar = this.f5044d;
            if (iVar != null) {
                iVar.h();
            }
        } catch (IOException e10) {
            throw e10;
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.n(j10);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.p();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        this.f5046f = aVar;
        h hVar = this.f5045e;
        if (hVar != null) {
            long j11 = this.f5047i;
            if (j11 == -9223372036854775807L) {
                j11 = this.f5042b;
            }
            hVar.q(this, j11);
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final t2.s r() {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        return hVar.r();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        h hVar = this.f5045e;
        int i10 = y.f11361a;
        hVar.u(j10, z10);
    }
}
