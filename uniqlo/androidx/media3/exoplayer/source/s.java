package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.i;
import androidx.media3.common.k;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.source.i;
import java.util.Collections;
import java.util.Map;

/* compiled from: SingleSampleMediaSource.java */
/* loaded from: classes.dex */
public final class s extends a {

    /* renamed from: p, reason: collision with root package name */
    public final e2.d f5193p;

    /* renamed from: q, reason: collision with root package name */
    public final a.InterfaceC0040a f5194q;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.media3.common.i f5195r;

    /* renamed from: s, reason: collision with root package name */
    public final long f5196s = -9223372036854775807L;

    /* renamed from: t, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f5197t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final t2.q f5198v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.media3.common.k f5199w;

    /* renamed from: x, reason: collision with root package name */
    public e2.i f5200x;

    public s(k.j jVar, a.InterfaceC0040a interfaceC0040a, androidx.media3.exoplayer.upstream.b bVar, boolean z10) {
        this.f5194q = interfaceC0040a;
        this.f5197t = bVar;
        this.u = z10;
        k.a aVar = new k.a();
        aVar.f4021b = Uri.EMPTY;
        String uri = jVar.f4096a.toString();
        uri.getClass();
        aVar.f4020a = uri;
        aVar.h = xd.t.q(xd.t.w(jVar));
        aVar.f4027i = null;
        androidx.media3.common.k a10 = aVar.a();
        this.f5199w = a10;
        i.a aVar2 = new i.a();
        aVar2.f3988k = (String) wd.h.a(jVar.f4097b, "text/x-unknown");
        aVar2.f3981c = jVar.f4098c;
        aVar2.f3982d = jVar.f4099d;
        aVar2.f3983e = jVar.f4100e;
        aVar2.f3980b = jVar.f4101f;
        String str = jVar.f4102g;
        aVar2.f3979a = str != null ? str : null;
        this.f5195r = new androidx.media3.common.i(aVar2);
        Map emptyMap = Collections.emptyMap();
        Uri uri2 = jVar.f4096a;
        ac.g.k(uri2, "The uri must be set.");
        this.f5193p = new e2.d(uri2, 0L, 1, null, emptyMap, 0L, -1L, null, 1, null);
        this.f5198v = new t2.q(-9223372036854775807L, true, false, a10);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final h c(i.b bVar, x2.b bVar2, long j10) {
        return new r(this.f5193p, this.f5194q, this.f5200x, this.f5195r, this.f5196s, this.f5197t, p(bVar), this.u);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.common.k g() {
        return this.f5199w;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(h hVar) {
        ((r) hVar).f5181q.e(null);
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.f5200x = iVar;
        u(this.f5198v);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void h() {
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void w() {
    }
}
