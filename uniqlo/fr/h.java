package fr;

import java.util.concurrent.atomic.AtomicReference;
import wq.i;
import wq.o;

/* compiled from: MaybeSubscribeOn.java */
/* loaded from: classes2.dex */
public final class h<T> extends fr.a<T, T> {

    /* renamed from: b, reason: collision with root package name */
    public final o f14473b;

    /* compiled from: MaybeSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.h<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final zq.e f14474a = new zq.e();

        /* renamed from: b, reason: collision with root package name */
        public final wq.h<? super T> f14475b;

        public a(wq.h<? super T> hVar) {
            this.f14475b = hVar;
        }

        @Override // wq.h
        public final void a() {
            this.f14475b.a();
        }

        @Override // wq.h
        public final void b(xq.b bVar) {
            zq.b.setOnce(this, bVar);
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
            zq.e eVar = this.f14474a;
            eVar.getClass();
            zq.b.dispose(eVar);
        }

        @Override // wq.h
        public final void onError(Throwable th2) {
            this.f14475b.onError(th2);
        }

        @Override // wq.h
        public final void onSuccess(T t7) {
            this.f14475b.onSuccess(t7);
        }
    }

    /* compiled from: MaybeSubscribeOn.java */
    /* loaded from: classes2.dex */
    public static final class b<T> implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.h<? super T> f14476a;

        /* renamed from: b, reason: collision with root package name */
        public final i<T> f14477b;

        public b(a aVar, i iVar) {
            this.f14476a = aVar;
            this.f14477b = iVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f14477b.b(this.f14476a);
        }
    }

    public h(i<T> iVar, o oVar) {
        super(iVar);
        this.f14473b = oVar;
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        a aVar = new a(hVar);
        hVar.b(aVar);
        xq.b b9 = this.f14473b.b(new b(aVar, this.f14443a));
        zq.e eVar = aVar.f14474a;
        eVar.getClass();
        zq.b.replace(eVar, b9);
    }
}
