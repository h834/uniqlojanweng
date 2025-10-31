package ea;

import android.content.Context;
import ea.o;
import java.util.concurrent.Executor;
import na.b;

/* compiled from: DaggerTransportRuntimeComponent.java */
/* loaded from: classes.dex */
public final class k extends x {

    /* renamed from: a, reason: collision with root package name */
    public wr.a<Executor> f12674a = ga.a.a(o.a.f12683a);

    /* renamed from: b, reason: collision with root package name */
    public ga.c f12675b;

    /* renamed from: c, reason: collision with root package name */
    public wr.a f12676c;

    /* renamed from: d, reason: collision with root package name */
    public la.x f12677d;

    /* renamed from: e, reason: collision with root package name */
    public wr.a<String> f12678e;

    /* renamed from: f, reason: collision with root package name */
    public wr.a<la.p> f12679f;

    /* renamed from: i, reason: collision with root package name */
    public wr.a<w> f12680i;

    public k(Context context) {
        if (context != null) {
            ga.c cVar = new ga.c(context);
            this.f12675b = cVar;
            na.b bVar = b.a.f24335a;
            this.f12676c = ga.a.a(new fa.l(cVar, new fa.j(cVar)));
            ga.c cVar2 = this.f12675b;
            this.f12677d = new la.x(cVar2);
            wr.a<String> a10 = ga.a.a(new ja.d(cVar2, 1));
            this.f12678e = a10;
            wr.a<la.p> a11 = ga.a.a(new la.q(this.f12677d, a10));
            this.f12679f = a11;
            ja.d dVar = new ja.d(bVar, 0);
            ga.c cVar3 = this.f12675b;
            ja.e eVar = new ja.e(cVar3, a11, dVar);
            wr.a<Executor> aVar = this.f12674a;
            wr.a aVar2 = this.f12676c;
            this.f12680i = ga.a.a(new y(new ja.b(aVar, aVar2, eVar, a11, a11), new ka.i(cVar3, aVar2, a11, eVar, aVar, a11, a11), new ka.k(aVar, a11, eVar, a11)));
            return;
        }
        throw new NullPointerException("instance cannot be null");
    }
}
