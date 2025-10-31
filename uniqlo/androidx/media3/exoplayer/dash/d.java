package androidx.media3.exoplayer.dash;

import a2.h;
import android.os.Handler;
import android.os.Message;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.common.m;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.source.o;
import androidx.media3.exoplayer.source.p;
import b3.f0;
import d2.q;
import d2.y;
import h2.j0;
import java.util.TreeMap;

/* compiled from: PlayerEmsgHandler.java */
/* loaded from: classes.dex */
public final class d implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final x2.b f4571a;

    /* renamed from: b, reason: collision with root package name */
    public final b f4572b;

    /* renamed from: f, reason: collision with root package name */
    public l2.c f4576f;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4577i;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4578p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4579q;

    /* renamed from: e, reason: collision with root package name */
    public final TreeMap<Long, Long> f4575e = new TreeMap<>();

    /* renamed from: d, reason: collision with root package name */
    public final Handler f4574d = y.k(this);

    /* renamed from: c, reason: collision with root package name */
    public final j3.b f4573c = new j3.b();

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f4580a;

        /* renamed from: b, reason: collision with root package name */
        public final long f4581b;

        public a(long j10, long j11) {
            this.f4580a = j10;
            this.f4581b = j11;
        }
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    /* compiled from: PlayerEmsgHandler.java */
    /* loaded from: classes.dex */
    public final class c implements f0 {

        /* renamed from: a, reason: collision with root package name */
        public final p f4582a;

        /* renamed from: b, reason: collision with root package name */
        public final j0 f4583b = new j0(0);

        /* renamed from: c, reason: collision with root package name */
        public final h3.b f4584c = new h3.b();

        /* renamed from: d, reason: collision with root package name */
        public long f4585d = -9223372036854775807L;

        public c(x2.b bVar) {
            this.f4582a = new p(bVar, null, null);
        }

        @Override // b3.f0
        public final void b(long j10, int i10, int i11, int i12, f0.a aVar) {
            long g4;
            long j11;
            this.f4582a.b(j10, i10, i11, i12, aVar);
            while (true) {
                boolean z10 = false;
                if (!this.f4582a.r(false)) {
                    break;
                }
                h3.b bVar = this.f4584c;
                bVar.n();
                if (this.f4582a.v(this.f4583b, bVar, 0, false) == -4) {
                    bVar.q();
                } else {
                    bVar = null;
                }
                if (bVar != null) {
                    long j12 = bVar.f4392e;
                    m a10 = d.this.f4573c.a(bVar);
                    if (a10 != null) {
                        j3.a aVar2 = (j3.a) a10.f4174a[0];
                        String str = aVar2.f17771a;
                        String str2 = aVar2.f17772b;
                        if ("urn:mpeg:dash:event:2012".equals(str) && ("1".equals(str2) || "2".equals(str2) || "3".equals(str2))) {
                            z10 = true;
                        }
                        if (z10) {
                            try {
                                j11 = y.N(y.m(aVar2.f17775e));
                            } catch (ParserException unused) {
                                j11 = -9223372036854775807L;
                            }
                            if (j11 != -9223372036854775807L) {
                                a aVar3 = new a(j12, j11);
                                Handler handler = d.this.f4574d;
                                handler.sendMessage(handler.obtainMessage(1, aVar3));
                            }
                        }
                    }
                }
            }
            p pVar = this.f4582a;
            o oVar = pVar.f5144a;
            synchronized (pVar) {
                int i13 = pVar.f5161s;
                if (i13 == 0) {
                    g4 = -1;
                } else {
                    g4 = pVar.g(i13);
                }
            }
            oVar.b(g4);
        }

        @Override // b3.f0
        public final void c(i iVar) {
            this.f4582a.c(iVar);
        }

        @Override // b3.f0
        public final void d(int i10, q qVar) {
            this.f4582a.a(i10, qVar);
        }

        @Override // b3.f0
        public final int f(h hVar, int i10, boolean z10) {
            return this.f4582a.f(hVar, i10, z10);
        }
    }

    public d(l2.c cVar, DashMediaSource.c cVar2, x2.b bVar) {
        this.f4576f = cVar;
        this.f4572b = cVar2;
        this.f4571a = bVar;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (this.f4579q) {
            return true;
        }
        if (message.what != 1) {
            return false;
        }
        a aVar = (a) message.obj;
        long j10 = aVar.f4580a;
        TreeMap<Long, Long> treeMap = this.f4575e;
        long j11 = aVar.f4581b;
        Long l10 = treeMap.get(Long.valueOf(j11));
        if (l10 == null) {
            treeMap.put(Long.valueOf(j11), Long.valueOf(j10));
        } else if (l10.longValue() > j10) {
            treeMap.put(Long.valueOf(j11), Long.valueOf(j10));
        }
        return true;
    }
}
