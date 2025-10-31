package fr;

import io.reactivex.rxjava3.exceptions.CompositeException;
import wq.r;
import yq.k;

/* compiled from: MaybeOnErrorComplete.java */
/* loaded from: classes2.dex */
public final class f<T> implements wq.h<T>, r<T>, xq.b {

    /* renamed from: a, reason: collision with root package name */
    public final wq.h<? super T> f14461a;

    /* renamed from: b, reason: collision with root package name */
    public final k<? super Throwable> f14462b;

    /* renamed from: c, reason: collision with root package name */
    public xq.b f14463c;

    public f(wq.h<? super T> hVar, k<? super Throwable> kVar) {
        this.f14461a = hVar;
        this.f14462b = kVar;
    }

    @Override // wq.h
    public final void a() {
        this.f14461a.a();
    }

    @Override // wq.h
    public final void b(xq.b bVar) {
        if (zq.b.validate(this.f14463c, bVar)) {
            this.f14463c = bVar;
            this.f14461a.b(this);
        }
    }

    @Override // xq.b
    public final void dispose() {
        this.f14463c.dispose();
    }

    @Override // wq.h
    public final void onError(Throwable th2) {
        wq.h<? super T> hVar = this.f14461a;
        try {
            if (this.f14462b.test(th2)) {
                hVar.a();
            } else {
                hVar.onError(th2);
            }
        } catch (Throwable th3) {
            fe.b.o(th3);
            hVar.onError(new CompositeException(th2, th3));
        }
    }

    @Override // wq.h
    public final void onSuccess(T t7) {
        this.f14461a.onSuccess(t7);
    }
}
