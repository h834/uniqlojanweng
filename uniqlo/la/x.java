package la;

import android.content.Context;
import la.f;
import la.g;

/* compiled from: SchemaManager_Factory.java */
/* loaded from: classes.dex */
public final class x implements ga.b<w> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Context> f22400a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<String> f22401b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<Integer> f22402c;

    public x(wr.a aVar) {
        f fVar = f.a.f22359a;
        g gVar = g.a.f22360a;
        this.f22400a = aVar;
        this.f22401b = fVar;
        this.f22402c = gVar;
    }

    @Override // wr.a
    public final Object get() {
        return new w(this.f22402c.get().intValue(), this.f22400a.get(), this.f22401b.get());
    }
}
