package mp;

import java.util.concurrent.Executor;
import mp.a;
import np.l;

/* compiled from: CompositeCallCredentials.java */
/* loaded from: classes2.dex */
public final class i extends mp.a {

    /* renamed from: a, reason: collision with root package name */
    public final mp.a f23496a;

    /* compiled from: CompositeCallCredentials.java */
    /* loaded from: classes2.dex */
    public final class a extends a.AbstractC0313a {
        public a(a.AbstractC0313a abstractC0313a, n nVar) {
            aj.t.t(nVar, "context");
        }
    }

    public i(mp.a aVar, mp.a aVar2) {
        aj.t.t(aVar, "creds1");
        this.f23496a = aVar;
    }

    @Override // mp.a
    public final void a(l.a.b bVar, Executor executor, a.AbstractC0313a abstractC0313a) {
        this.f23496a.a(bVar, executor, new a(abstractC0313a, n.b()));
    }
}
