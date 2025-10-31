package androidx.media3.exoplayer.source;

import android.content.Context;
import androidx.media3.common.k;
import androidx.media3.datasource.a;
import androidx.media3.datasource.b;
import androidx.media3.exoplayer.dash.DashMediaSource;
import androidx.media3.exoplayer.hls.HlsMediaSource;
import androidx.media3.exoplayer.smoothstreaming.SsMediaSource;
import androidx.media3.exoplayer.source.d;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.n;
import d2.y;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: DefaultMediaSourceFactory.java */
/* loaded from: classes.dex */
public final class d implements i.a {

    /* renamed from: a, reason: collision with root package name */
    public final a f5022a;

    /* renamed from: b, reason: collision with root package name */
    public final a.InterfaceC0040a f5023b;

    /* renamed from: c, reason: collision with root package name */
    public androidx.media3.exoplayer.upstream.b f5024c;

    /* renamed from: d, reason: collision with root package name */
    public final long f5025d;

    /* renamed from: e, reason: collision with root package name */
    public final long f5026e;

    /* renamed from: f, reason: collision with root package name */
    public final long f5027f;

    /* renamed from: g, reason: collision with root package name */
    public final float f5028g;
    public final float h;

    /* compiled from: DefaultMediaSourceFactory.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final b3.q f5029a;

        /* renamed from: b, reason: collision with root package name */
        public final HashMap f5030b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        public final HashSet f5031c = new HashSet();

        /* renamed from: d, reason: collision with root package name */
        public final HashMap f5032d = new HashMap();

        /* renamed from: e, reason: collision with root package name */
        public a.InterfaceC0040a f5033e;

        /* renamed from: f, reason: collision with root package name */
        public m2.c f5034f;

        /* renamed from: g, reason: collision with root package name */
        public androidx.media3.exoplayer.upstream.b f5035g;

        public a(b3.j jVar) {
            this.f5029a = jVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x0072  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final wd.r<i.a> a(int i10) {
            wd.r<i.a> rVar;
            wd.r<i.a> rVar2;
            HashMap hashMap = this.f5030b;
            if (hashMap.containsKey(Integer.valueOf(i10))) {
                return (wd.r) hashMap.get(Integer.valueOf(i10));
            }
            final a.InterfaceC0040a interfaceC0040a = this.f5033e;
            interfaceC0040a.getClass();
            try {
            } catch (ClassNotFoundException unused) {
                rVar = null;
            }
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 == 4) {
                                rVar = new wd.r() { // from class: t2.g
                                    @Override // wd.r
                                    public final Object get() {
                                        return new n.b(interfaceC0040a, d.a.this.f5029a);
                                    }
                                };
                            }
                            rVar = null;
                        } else {
                            rVar = new h2.n(Class.forName("androidx.media3.exoplayer.rtsp.RtspMediaSource$Factory").asSubclass(i.a.class), 1);
                        }
                        hashMap.put(Integer.valueOf(i10), rVar);
                        if (rVar != null) {
                            this.f5031c.add(Integer.valueOf(i10));
                        }
                        return rVar;
                    }
                    final Class asSubclass = HlsMediaSource.Factory.class.asSubclass(i.a.class);
                    rVar2 = new wd.r() { // from class: t2.f
                        @Override // wd.r
                        public final Object get() {
                            return androidx.media3.exoplayer.source.d.d(asSubclass, interfaceC0040a);
                        }
                    };
                } else {
                    final Class asSubclass2 = SsMediaSource.Factory.class.asSubclass(i.a.class);
                    rVar2 = new wd.r() { // from class: t2.e
                        @Override // wd.r
                        public final Object get() {
                            return androidx.media3.exoplayer.source.d.d(asSubclass2, interfaceC0040a);
                        }
                    };
                }
            } else {
                final Class asSubclass3 = DashMediaSource.Factory.class.asSubclass(i.a.class);
                rVar2 = new wd.r() { // from class: t2.d
                    @Override // wd.r
                    public final Object get() {
                        return androidx.media3.exoplayer.source.d.d(asSubclass3, interfaceC0040a);
                    }
                };
            }
            rVar = rVar2;
            hashMap.put(Integer.valueOf(i10), rVar);
            if (rVar != null) {
            }
            return rVar;
        }
    }

    public d(Context context, b3.j jVar) {
        b.a aVar = new b.a(context);
        this.f5023b = aVar;
        a aVar2 = new a(jVar);
        this.f5022a = aVar2;
        if (aVar != aVar2.f5033e) {
            aVar2.f5033e = aVar;
            aVar2.f5030b.clear();
            aVar2.f5032d.clear();
        }
        this.f5025d = -9223372036854775807L;
        this.f5026e = -9223372036854775807L;
        this.f5027f = -9223372036854775807L;
        this.f5028g = -3.4028235E38f;
        this.h = -3.4028235E38f;
    }

    public static i.a d(Class cls, a.InterfaceC0040a interfaceC0040a) {
        try {
            return (i.a) cls.getConstructor(a.InterfaceC0040a.class).newInstance(interfaceC0040a);
        } catch (Exception e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v3, types: [androidx.media3.exoplayer.upstream.b] */
    @Override // androidx.media3.exoplayer.source.i.a
    public final i a(androidx.media3.common.k kVar) {
        long j10;
        float f10;
        float f11;
        long j11;
        long j12;
        androidx.media3.common.k kVar2 = kVar;
        k.g gVar = kVar2.f4015b;
        gVar.getClass();
        String scheme = gVar.f4079a.getScheme();
        i.a aVar = null;
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        int E = y.E(gVar.f4079a, gVar.f4080b);
        a aVar2 = this.f5022a;
        HashMap hashMap = aVar2.f5032d;
        i.a aVar3 = (i.a) hashMap.get(Integer.valueOf(E));
        if (aVar3 != null) {
            aVar = aVar3;
        } else {
            wd.r<i.a> a10 = aVar2.a(E);
            if (a10 != null) {
                aVar = a10.get();
                m2.c cVar = aVar2.f5034f;
                if (cVar != null) {
                    aVar.b(cVar);
                }
                androidx.media3.exoplayer.upstream.b bVar = aVar2.f5035g;
                if (bVar != null) {
                    aVar.c(bVar);
                }
                hashMap.put(Integer.valueOf(E), aVar);
            }
        }
        ac.g.k(aVar, "No suitable media source factory found for content type: " + E);
        k.e eVar = kVar2.f4016c;
        eVar.getClass();
        if (eVar.f4069a == -9223372036854775807L) {
            j10 = this.f5025d;
        } else {
            j10 = eVar.f4069a;
        }
        long j13 = j10;
        if (eVar.f4072d == -3.4028235E38f) {
            f10 = this.f5028g;
        } else {
            f10 = eVar.f4072d;
        }
        float f12 = f10;
        if (eVar.f4073e == -3.4028235E38f) {
            f11 = this.h;
        } else {
            f11 = eVar.f4073e;
        }
        float f13 = f11;
        if (eVar.f4070b == -9223372036854775807L) {
            j11 = this.f5026e;
        } else {
            j11 = eVar.f4070b;
        }
        long j14 = j11;
        if (eVar.f4071c == -9223372036854775807L) {
            j12 = this.f5027f;
        } else {
            j12 = eVar.f4071c;
        }
        k.e eVar2 = new k.e(j13, j14, j12, f12, f13);
        if (!eVar2.equals(eVar)) {
            k.a aVar4 = new k.a(kVar2);
            aVar4.f4029k = new k.e.a(eVar2);
            kVar2 = aVar4.a();
        }
        i a11 = aVar.a(kVar2);
        xd.t<k.j> tVar = kVar2.f4015b.f4084f;
        if (!tVar.isEmpty()) {
            i[] iVarArr = new i[tVar.size() + 1];
            int i10 = 0;
            iVarArr[0] = a11;
            while (i10 < tVar.size()) {
                a.InterfaceC0040a interfaceC0040a = this.f5023b;
                interfaceC0040a.getClass();
                androidx.media3.exoplayer.upstream.a aVar5 = new androidx.media3.exoplayer.upstream.a();
                ?? r82 = this.f5024c;
                if (r82 != 0) {
                    aVar5 = r82;
                }
                int i11 = i10 + 1;
                iVarArr[i11] = new s(tVar.get(i10), interfaceC0040a, aVar5, true);
                i10 = i11;
            }
            a11 = new MergingMediaSource(iVarArr);
        }
        i iVar = a11;
        k.c cVar2 = kVar2.f4018e;
        long j15 = cVar2.f4038a;
        long j16 = cVar2.f4039b;
        if (j15 != 0 || j16 != Long.MIN_VALUE || cVar2.f4041d) {
            iVar = new ClippingMediaSource(iVar, y.K(j15), y.K(j16), !cVar2.f4042e, cVar2.f4040c, cVar2.f4041d);
        }
        kVar2.f4015b.getClass();
        return iVar;
    }

    @Override // androidx.media3.exoplayer.source.i.a
    public final i.a b(m2.c cVar) {
        if (cVar != null) {
            a aVar = this.f5022a;
            aVar.f5034f = cVar;
            Iterator it = aVar.f5032d.values().iterator();
            while (it.hasNext()) {
                ((i.a) it.next()).b(cVar);
            }
            return this;
        }
        throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
    }

    @Override // androidx.media3.exoplayer.source.i.a
    public final i.a c(androidx.media3.exoplayer.upstream.b bVar) {
        if (bVar != null) {
            this.f5024c = bVar;
            a aVar = this.f5022a;
            aVar.f5035g = bVar;
            Iterator it = aVar.f5032d.values().iterator();
            while (it.hasNext()) {
                ((i.a) it.next()).c(bVar);
            }
            return this;
        }
        throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
    }
}
