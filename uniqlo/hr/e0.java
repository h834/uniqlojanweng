package hr;

import hr.o0;

/* compiled from: ObservableJust.java */
/* loaded from: classes2.dex */
public final class e0<T> extends wq.j<T> implements br.d<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f16228a;

    public e0(T t7) {
        this.f16228a = t7;
    }

    @Override // br.d, yq.l
    public final T get() {
        return this.f16228a;
    }

    @Override // wq.j
    public final void w(wq.n<? super T> nVar) {
        o0.a aVar = new o0.a(this.f16228a, nVar);
        nVar.b(aVar);
        aVar.run();
    }
}
