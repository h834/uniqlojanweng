package androidx.media3.exoplayer.smoothstreaming;

import androidx.media3.common.u;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.smoothstreaming.b;
import androidx.media3.exoplayer.smoothstreaming.manifest.a;
import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.source.q;
import e2.i;
import h2.i1;
import java.util.ArrayList;
import t2.o;
import t2.s;

/* compiled from: SsMediaPeriod.java */
/* loaded from: classes.dex */
public final class c implements h, q.a<u2.h<b>> {

    /* renamed from: a, reason: collision with root package name */
    public final b.a f4909a;

    /* renamed from: b, reason: collision with root package name */
    public final i f4910b;

    /* renamed from: c, reason: collision with root package name */
    public final x2.h f4911c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f4912d;

    /* renamed from: e, reason: collision with root package name */
    public final b.a f4913e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4914f;

    /* renamed from: i, reason: collision with root package name */
    public final j.a f4915i;

    /* renamed from: p, reason: collision with root package name */
    public final x2.b f4916p;

    /* renamed from: q, reason: collision with root package name */
    public final s f4917q;

    /* renamed from: r, reason: collision with root package name */
    public final rg.b f4918r;

    /* renamed from: s, reason: collision with root package name */
    public h.a f4919s;

    /* renamed from: t, reason: collision with root package name */
    public androidx.media3.exoplayer.smoothstreaming.manifest.a f4920t;
    public u2.h<b>[] u;

    /* renamed from: v, reason: collision with root package name */
    public t2.c f4921v;

    public c(androidx.media3.exoplayer.smoothstreaming.manifest.a aVar, b.a aVar2, i iVar, rg.b bVar, androidx.media3.exoplayer.drm.c cVar, b.a aVar3, androidx.media3.exoplayer.upstream.b bVar2, j.a aVar4, x2.h hVar, x2.b bVar3) {
        this.f4920t = aVar;
        this.f4909a = aVar2;
        this.f4910b = iVar;
        this.f4911c = hVar;
        this.f4912d = cVar;
        this.f4913e = aVar3;
        this.f4914f = bVar2;
        this.f4915i = aVar4;
        this.f4916p = bVar3;
        this.f4918r = bVar;
        u[] uVarArr = new u[aVar.f4957f.length];
        int i10 = 0;
        while (true) {
            a.b[] bVarArr = aVar.f4957f;
            if (i10 < bVarArr.length) {
                androidx.media3.common.i[] iVarArr = bVarArr[i10].f4970j;
                androidx.media3.common.i[] iVarArr2 = new androidx.media3.common.i[iVarArr.length];
                for (int i11 = 0; i11 < iVarArr.length; i11++) {
                    androidx.media3.common.i iVar2 = iVarArr[i11];
                    iVarArr2[i11] = iVar2.b(cVar.d(iVar2));
                }
                uVarArr[i10] = new u(Integer.toString(i10), iVarArr2);
                i10++;
            } else {
                this.f4917q = new s(uVarArr);
                u2.h<b>[] hVarArr = new u2.h[0];
                this.u = hVarArr;
                bVar.getClass();
                this.f4921v = new t2.c(hVarArr);
                return;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        return this.f4921v.a();
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public final void c(u2.h<b> hVar) {
        this.f4919s.c(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        for (u2.h<b> hVar : this.u) {
            if (hVar.f32001a == 2) {
                return hVar.f32005e.d(j10, i1Var);
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        return this.f4921v.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.f4921v.f();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        return this.f4921v.g();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        this.f4921v.h(j10);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long j(w2.i[] iVarArr, boolean[] zArr, o[] oVarArr, boolean[] zArr2, long j10) {
        int i10;
        w2.i iVar;
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        while (i11 < iVarArr.length) {
            o oVar = oVarArr[i11];
            if (oVar != null) {
                u2.h hVar = (u2.h) oVar;
                w2.i iVar2 = iVarArr[i11];
                if (iVar2 != null && zArr[i11]) {
                    ((b) hVar.f32005e).b(iVar2);
                    arrayList.add(hVar);
                } else {
                    hVar.B(null);
                    oVarArr[i11] = null;
                }
            }
            if (oVarArr[i11] == null && (iVar = iVarArr[i11]) != null) {
                int b9 = this.f4917q.b(iVar.c());
                i10 = i11;
                u2.h hVar2 = new u2.h(this.f4920t.f4957f[b9].f4962a, null, null, this.f4909a.a(this.f4911c, this.f4920t, b9, iVar, this.f4910b), this, this.f4916p, j10, this.f4912d, this.f4913e, this.f4914f, this.f4915i);
                arrayList.add(hVar2);
                oVarArr[i10] = hVar2;
                zArr2[i10] = true;
            } else {
                i10 = i11;
            }
            i11 = i10 + 1;
        }
        u2.h<b>[] hVarArr = new u2.h[arrayList.size()];
        this.u = hVarArr;
        arrayList.toArray(hVarArr);
        u2.h<b>[] hVarArr2 = this.u;
        this.f4918r.getClass();
        this.f4921v = new t2.c(hVarArr2);
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        this.f4911c.c();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        for (u2.h<b> hVar : this.u) {
            hVar.C(j10);
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        this.f4919s = aVar;
        aVar.b(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final s r() {
        return this.f4917q;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        for (u2.h<b> hVar : this.u) {
            hVar.u(j10, z10);
        }
    }
}
