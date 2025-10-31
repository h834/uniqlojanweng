package mq;

/* compiled from: MaybeJust.java */
/* loaded from: classes2.dex */
public final class m<T> extends bq.i<T> implements iq.h<T> {

    /* renamed from: a, reason: collision with root package name */
    public final T f23645a;

    public m(T t7) {
        this.f23645a = t7;
    }

    @Override // iq.h, java.util.concurrent.Callable
    public final T call() {
        return this.f23645a;
    }

    @Override // bq.i
    public final void g(bq.k<? super T> kVar) {
        kVar.b(gq.c.INSTANCE);
        kVar.onSuccess(this.f23645a);
    }
}
