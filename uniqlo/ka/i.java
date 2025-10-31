package ka;

import android.content.Context;
import java.util.concurrent.Executor;
import na.b;
import na.c;

/* compiled from: Uploader_Factory.java */
/* loaded from: classes.dex */
public final class i implements ga.b<h> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Context> f20775a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<fa.e> f20776b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<la.d> f20777c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<l> f20778d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<Executor> f20779e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<ma.a> f20780f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<na.a> f20781g;
    public final wr.a<na.a> h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a<la.c> f20782i;

    public i(wr.a aVar, wr.a aVar2, wr.a aVar3, ja.e eVar, wr.a aVar4, wr.a aVar5, wr.a aVar6) {
        na.b bVar = b.a.f24335a;
        na.c cVar = c.a.f24336a;
        this.f20775a = aVar;
        this.f20776b = aVar2;
        this.f20777c = aVar3;
        this.f20778d = eVar;
        this.f20779e = aVar4;
        this.f20780f = aVar5;
        this.f20781g = bVar;
        this.h = cVar;
        this.f20782i = aVar6;
    }

    @Override // wr.a
    public final Object get() {
        return new h(this.f20775a.get(), this.f20776b.get(), this.f20777c.get(), this.f20778d.get(), this.f20779e.get(), this.f20780f.get(), this.f20781g.get(), this.h.get(), this.f20782i.get());
    }
}
