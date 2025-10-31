package cr;

import java.util.concurrent.atomic.AtomicReference;
import wq.r;

/* compiled from: ResumeSingleObserver.java */
/* loaded from: classes2.dex */
public final class m<T> implements r<T> {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<xq.b> f11276a;

    /* renamed from: b, reason: collision with root package name */
    public final r<? super T> f11277b;

    public m(AtomicReference<xq.b> atomicReference, r<? super T> rVar) {
        this.f11276a = atomicReference;
        this.f11277b = rVar;
    }

    @Override // wq.r
    public final void b(xq.b bVar) {
        zq.b.replace(this.f11276a, bVar);
    }

    @Override // wq.r
    public final void onError(Throwable th2) {
        this.f11277b.onError(th2);
    }

    @Override // wq.r
    public final void onSuccess(T t7) {
        this.f11277b.onSuccess(t7);
    }
}
