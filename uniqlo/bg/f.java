package bg;

import java.util.concurrent.Executor;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f implements wr.a<Executor> {

    /* renamed from: a, reason: collision with root package name */
    public final t f6734a;

    public f(t tVar) {
        this.f6734a = tVar;
    }

    @Override // wr.a
    public final Executor get() {
        Executor c10 = this.f6734a.c();
        aj.t.v(c10);
        return c10;
    }
}
