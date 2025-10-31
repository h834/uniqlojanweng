package ka;

import android.content.Context;
import ea.h;
import ea.p;
import ea.s;
import fa.g;
import fa.m;
import i2.y;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Executor;
import ma.a;

/* compiled from: Uploader.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final Context f20767a;

    /* renamed from: b, reason: collision with root package name */
    public final fa.e f20768b;

    /* renamed from: c, reason: collision with root package name */
    public final la.d f20769c;

    /* renamed from: d, reason: collision with root package name */
    public final l f20770d;

    /* renamed from: e, reason: collision with root package name */
    public final Executor f20771e;

    /* renamed from: f, reason: collision with root package name */
    public final ma.a f20772f;

    /* renamed from: g, reason: collision with root package name */
    public final na.a f20773g;
    public final na.a h;

    /* renamed from: i, reason: collision with root package name */
    public final la.c f20774i;

    public h(Context context, fa.e eVar, la.d dVar, l lVar, Executor executor, ma.a aVar, na.a aVar2, na.a aVar3, la.c cVar) {
        this.f20767a = context;
        this.f20768b = eVar;
        this.f20769c = dVar;
        this.f20770d = lVar;
        this.f20771e = executor;
        this.f20772f = aVar;
        this.f20773g = aVar2;
        this.h = aVar3;
        this.f20774i = cVar;
    }

    public final void a(final s sVar, int i10) {
        boolean z10;
        fa.b a10;
        boolean z11;
        m b9 = this.f20768b.b(sVar.b());
        new fa.b(g.a.OK, 0L);
        final long j10 = 0;
        while (true) {
            i2.d dVar = new i2.d(6, this, sVar);
            ma.a aVar = this.f20772f;
            if (((Boolean) aVar.M(dVar)).booleanValue()) {
                final Iterable iterable = (Iterable) aVar.M(new i2.e(4, this, sVar));
                if (!iterable.iterator().hasNext()) {
                    return;
                }
                int i11 = 7;
                if (b9 == null) {
                    ia.a.a(sVar, "Uploader", "Unknown backend for %s, deleting event batch for it...");
                    a10 = new fa.b(g.a.FATAL_ERROR, -1L);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((la.i) it.next()).a());
                    }
                    if (sVar.c() != null) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        la.c cVar = this.f20774i;
                        Objects.requireNonNull(cVar);
                        ha.a aVar2 = (ha.a) aVar.M(new a1.g(cVar, i11));
                        h.a aVar3 = new h.a();
                        aVar3.f12659f = new HashMap();
                        aVar3.f12657d = Long.valueOf(this.f20773g.a());
                        aVar3.f12658e = Long.valueOf(this.h.a());
                        aVar3.d("GDT_CLIENT_METRICS");
                        ba.c cVar2 = new ba.c("proto");
                        aVar2.getClass();
                        mf.g gVar = p.f12684a;
                        gVar.getClass();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gVar.a(aVar2, byteArrayOutputStream);
                        } catch (IOException unused) {
                        }
                        aVar3.c(new ea.m(cVar2, byteArrayOutputStream.toByteArray()));
                        arrayList.add(b9.b(aVar3.b()));
                    }
                    a10 = b9.a(new fa.a(arrayList, sVar.c()));
                }
                if (a10.f13646a == g.a.TRANSIENT_ERROR) {
                    aVar.M(new a.InterfaceC0310a() { // from class: ka.f
                        @Override // ma.a.InterfaceC0310a
                        public final Object execute() {
                            h hVar = h.this;
                            la.d dVar2 = hVar.f20769c;
                            dVar2.v0(iterable);
                            dVar2.l(hVar.f20773g.a() + j10, sVar);
                            return null;
                        }
                    });
                    this.f20770d.a(sVar, i10 + 1, true);
                    return;
                }
                aVar.M(new y(2, this, iterable));
                g.a aVar4 = g.a.OK;
                g.a aVar5 = a10.f13646a;
                if (aVar5 == aVar4) {
                    j10 = Math.max(j10, a10.f13647b);
                    if (sVar.c() != null) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        aVar.M(new gl.i(this, 5));
                    }
                } else if (aVar5 == g.a.INVALID_PAYLOAD) {
                    HashMap hashMap = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String k10 = ((la.i) it2.next()).a().k();
                        if (!hashMap.containsKey(k10)) {
                            hashMap.put(k10, 1);
                        } else {
                            hashMap.put(k10, Integer.valueOf(((Integer) hashMap.get(k10)).intValue() + 1));
                        }
                    }
                    aVar.M(new i2.d(i11, this, hashMap));
                }
            } else {
                aVar.M(new g(this, sVar, j10));
                return;
            }
        }
    }
}
