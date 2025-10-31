package sf;

import android.app.Application;
import java.util.Map;
import qf.o;
import uf.f;
import uf.j;
import uf.n;
import uf.p;
import uf.q;

/* compiled from: FirebaseInAppMessagingDisplay_Factory.java */
/* loaded from: classes2.dex */
public final class e implements wr.a {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<o> f30787a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<Map<String, wr.a<n>>> f30788b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<f> f30789c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<p> f30790d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<p> f30791e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<j> f30792f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<Application> f30793g;
    public final wr.a<uf.a> h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a<uf.d> f30794i;

    public e(wr.a aVar, wr.a aVar2, wr.a aVar3, wr.a aVar4, wr.a aVar5, wr.a aVar6, wr.a aVar7) {
        q qVar = q.a.f32540a;
        this.f30787a = aVar;
        this.f30788b = aVar2;
        this.f30789c = aVar3;
        this.f30790d = qVar;
        this.f30791e = qVar;
        this.f30792f = aVar4;
        this.f30793g = aVar5;
        this.h = aVar6;
        this.f30794i = aVar7;
    }

    @Override // wr.a
    public final Object get() {
        return new a(this.f30787a.get(), this.f30788b.get(), this.f30789c.get(), this.f30790d.get(), this.f30791e.get(), this.f30792f.get(), this.f30793g.get(), this.h.get(), this.f30794i.get());
    }
}
