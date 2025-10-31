package bg;

import java.util.concurrent.Executor;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class m implements wr.a<Executor> {

    /* renamed from: a, reason: collision with root package name */
    public final t f6741a;

    public m(t tVar) {
        this.f6741a = tVar;
    }

    @Override // wr.a
    public final Executor get() {
        Executor k10 = this.f6741a.k();
        aj.t.v(k10);
        return k10;
    }
}
