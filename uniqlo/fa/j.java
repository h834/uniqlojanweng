package fa;

import android.content.Context;
import na.b;
import na.c;

/* compiled from: CreationContextFactory_Factory.java */
/* loaded from: classes.dex */
public final class j implements ga.b<i> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Context> f13655a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<na.a> f13656b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<na.a> f13657c;

    public j(ga.c cVar) {
        na.b bVar = b.a.f24335a;
        na.c cVar2 = c.a.f24336a;
        this.f13655a = cVar;
        this.f13656b = bVar;
        this.f13657c = cVar2;
    }

    @Override // wr.a
    public final Object get() {
        return new i(this.f13655a.get(), this.f13656b.get(), this.f13657c.get());
    }
}
