package jh;

import java.util.concurrent.atomic.AtomicLong;

/* compiled from: Gson.java */
/* loaded from: classes2.dex */
public final class f extends w<AtomicLong> {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f18036a;

    public f(w wVar) {
        this.f18036a = wVar;
    }

    @Override // jh.w
    public final AtomicLong a(ph.a aVar) {
        return new AtomicLong(((Number) this.f18036a.a(aVar)).longValue());
    }

    @Override // jh.w
    public final void b(ph.c cVar, AtomicLong atomicLong) {
        this.f18036a.b(cVar, Long.valueOf(atomicLong.get()));
    }
}
