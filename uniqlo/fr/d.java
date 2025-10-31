package fr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import wq.i;
import yq.j;

/* compiled from: MaybeFlatMapCompletable.java */
/* loaded from: classes2.dex */
public final class d<T> extends wq.b {

    /* renamed from: a, reason: collision with root package name */
    public final i<T> f14452a;

    /* renamed from: b, reason: collision with root package name */
    public final j<? super T, ? extends wq.d> f14453b;

    /* compiled from: MaybeFlatMapCompletable.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicReference<xq.b> implements wq.h<T>, wq.c, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.c f14454a;

        /* renamed from: b, reason: collision with root package name */
        public final j<? super T, ? extends wq.d> f14455b;

        public a(wq.c cVar, j<? super T, ? extends wq.d> jVar) {
            this.f14454a = cVar;
            this.f14455b = jVar;
        }

        @Override // wq.h
        public final void a() {
            this.f14454a.a();
        }

        @Override // wq.h
        public final void b(xq.b bVar) {
            zq.b.replace(this, bVar);
        }

        public final boolean c() {
            return zq.b.isDisposed(get());
        }

        @Override // xq.b
        public final void dispose() {
            zq.b.dispose(this);
        }

        @Override // wq.h
        public final void onError(Throwable th2) {
            this.f14454a.onError(th2);
        }

        @Override // wq.h
        public final void onSuccess(T t7) {
            try {
                wq.d apply = this.f14455b.apply(t7);
                Objects.requireNonNull(apply, "The mapper returned a null CompletableSource");
                wq.d dVar = apply;
                if (!c()) {
                    dVar.b(this);
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                onError(th2);
            }
        }
    }

    public d(i<T> iVar, j<? super T, ? extends wq.d> jVar) {
        this.f14452a = iVar;
        this.f14453b = jVar;
    }

    @Override // wq.b
    public final void n(wq.c cVar) {
        a aVar = new a(cVar, this.f14453b);
        cVar.b(aVar);
        this.f14452a.b(aVar);
    }
}
