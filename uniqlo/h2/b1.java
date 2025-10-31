package h2;

import androidx.media3.common.t;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.source.i;
import java.util.List;

/* compiled from: PlaybackInfo.java */
/* loaded from: classes.dex */
public final class b1 {

    /* renamed from: s, reason: collision with root package name */
    public static final i.b f15143s = new i.b(new Object());

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.common.t f15144a;

    /* renamed from: b, reason: collision with root package name */
    public final i.b f15145b;

    /* renamed from: c, reason: collision with root package name */
    public final long f15146c;

    /* renamed from: d, reason: collision with root package name */
    public final long f15147d;

    /* renamed from: e, reason: collision with root package name */
    public final int f15148e;

    /* renamed from: f, reason: collision with root package name */
    public final ExoPlaybackException f15149f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f15150g;
    public final t2.s h;

    /* renamed from: i, reason: collision with root package name */
    public final w2.o f15151i;

    /* renamed from: j, reason: collision with root package name */
    public final List<androidx.media3.common.m> f15152j;

    /* renamed from: k, reason: collision with root package name */
    public final i.b f15153k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f15154l;

    /* renamed from: m, reason: collision with root package name */
    public final int f15155m;

    /* renamed from: n, reason: collision with root package name */
    public final androidx.media3.common.o f15156n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f15157o;

    /* renamed from: p, reason: collision with root package name */
    public volatile long f15158p;

    /* renamed from: q, reason: collision with root package name */
    public volatile long f15159q;

    /* renamed from: r, reason: collision with root package name */
    public volatile long f15160r;

    public b1(androidx.media3.common.t tVar, i.b bVar, long j10, long j11, int i10, ExoPlaybackException exoPlaybackException, boolean z10, t2.s sVar, w2.o oVar, List<androidx.media3.common.m> list, i.b bVar2, boolean z11, int i11, androidx.media3.common.o oVar2, long j12, long j13, long j14, boolean z12) {
        this.f15144a = tVar;
        this.f15145b = bVar;
        this.f15146c = j10;
        this.f15147d = j11;
        this.f15148e = i10;
        this.f15149f = exoPlaybackException;
        this.f15150g = z10;
        this.h = sVar;
        this.f15151i = oVar;
        this.f15152j = list;
        this.f15153k = bVar2;
        this.f15154l = z11;
        this.f15155m = i11;
        this.f15156n = oVar2;
        this.f15158p = j12;
        this.f15159q = j13;
        this.f15160r = j14;
        this.f15157o = z12;
    }

    public static b1 h(w2.o oVar) {
        t.a aVar = androidx.media3.common.t.f4207a;
        i.b bVar = f15143s;
        return new b1(aVar, bVar, -9223372036854775807L, 0L, 1, null, false, t2.s.f31462d, oVar, xd.n0.f35468e, bVar, false, 0, androidx.media3.common.o.f4179d, 0L, 0L, 0L, false);
    }

    public final b1 a(i.b bVar) {
        return new b1(this.f15144a, this.f15145b, this.f15146c, this.f15147d, this.f15148e, this.f15149f, this.f15150g, this.h, this.f15151i, this.f15152j, bVar, this.f15154l, this.f15155m, this.f15156n, this.f15158p, this.f15159q, this.f15160r, this.f15157o);
    }

    public final b1 b(i.b bVar, long j10, long j11, long j12, long j13, t2.s sVar, w2.o oVar, List<androidx.media3.common.m> list) {
        return new b1(this.f15144a, bVar, j11, j12, this.f15148e, this.f15149f, this.f15150g, sVar, oVar, list, this.f15153k, this.f15154l, this.f15155m, this.f15156n, this.f15158p, j13, j10, this.f15157o);
    }

    public final b1 c(int i10, boolean z10) {
        return new b1(this.f15144a, this.f15145b, this.f15146c, this.f15147d, this.f15148e, this.f15149f, this.f15150g, this.h, this.f15151i, this.f15152j, this.f15153k, z10, i10, this.f15156n, this.f15158p, this.f15159q, this.f15160r, this.f15157o);
    }

    public final b1 d(ExoPlaybackException exoPlaybackException) {
        return new b1(this.f15144a, this.f15145b, this.f15146c, this.f15147d, this.f15148e, exoPlaybackException, this.f15150g, this.h, this.f15151i, this.f15152j, this.f15153k, this.f15154l, this.f15155m, this.f15156n, this.f15158p, this.f15159q, this.f15160r, this.f15157o);
    }

    public final b1 e(androidx.media3.common.o oVar) {
        return new b1(this.f15144a, this.f15145b, this.f15146c, this.f15147d, this.f15148e, this.f15149f, this.f15150g, this.h, this.f15151i, this.f15152j, this.f15153k, this.f15154l, this.f15155m, oVar, this.f15158p, this.f15159q, this.f15160r, this.f15157o);
    }

    public final b1 f(int i10) {
        return new b1(this.f15144a, this.f15145b, this.f15146c, this.f15147d, i10, this.f15149f, this.f15150g, this.h, this.f15151i, this.f15152j, this.f15153k, this.f15154l, this.f15155m, this.f15156n, this.f15158p, this.f15159q, this.f15160r, this.f15157o);
    }

    public final b1 g(androidx.media3.common.t tVar) {
        return new b1(tVar, this.f15145b, this.f15146c, this.f15147d, this.f15148e, this.f15149f, this.f15150g, this.h, this.f15151i, this.f15152j, this.f15153k, this.f15154l, this.f15155m, this.f15156n, this.f15158p, this.f15159q, this.f15160r, this.f15157o);
    }
}
