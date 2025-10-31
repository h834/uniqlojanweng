package fa;

import android.content.Context;

/* compiled from: MetadataBackendRegistry_Factory.java */
/* loaded from: classes.dex */
public final class l implements ga.b<k> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Context> f13663a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<i> f13664b;

    public l(ga.c cVar, j jVar) {
        this.f13663a = cVar;
        this.f13664b = jVar;
    }

    @Override // wr.a
    public final Object get() {
        return new k(this.f13663a.get(), this.f13664b.get());
    }
}
