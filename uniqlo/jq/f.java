package jq;

import bq.r;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: ResumeSingleObserver.java */
/* loaded from: classes2.dex */
public final class f<T> implements r<T> {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference<dq.b> f20513a;

    /* renamed from: b, reason: collision with root package name */
    public final r<? super T> f20514b;

    public f(AtomicReference<dq.b> atomicReference, r<? super T> rVar) {
        this.f20513a = atomicReference;
        this.f20514b = rVar;
    }

    @Override // bq.r
    public final void b(dq.b bVar) {
        gq.b.replace(this.f20513a, bVar);
    }

    @Override // bq.r
    public final void onError(Throwable th2) {
        this.f20514b.onError(th2);
    }

    @Override // bq.r
    public final void onSuccess(T t7) {
        this.f20514b.onSuccess(t7);
    }
}
