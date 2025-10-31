package ja;

import android.content.Context;
import ka.l;
import na.c;

/* compiled from: SchedulingModule_WorkSchedulerFactory.java */
/* loaded from: classes.dex */
public final class e implements ga.b<l> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<Context> f17885a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<la.d> f17886b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<ka.d> f17887c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<na.a> f17888d;

    public e(wr.a aVar, wr.a aVar2, d dVar) {
        na.c cVar = c.a.f24336a;
        this.f17885a = aVar;
        this.f17886b = aVar2;
        this.f17887c = dVar;
        this.f17888d = cVar;
    }

    @Override // wr.a
    public final Object get() {
        Context context = this.f17885a.get();
        la.d dVar = this.f17886b.get();
        ka.d dVar2 = this.f17887c.get();
        this.f17888d.get();
        return new ka.c(context, dVar, dVar2);
    }
}
