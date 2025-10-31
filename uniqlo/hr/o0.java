package hr;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: ObservableScalarXMap.java */
/* loaded from: classes2.dex */
public final class o0 {

    /* compiled from: ObservableScalarXMap.java */
    /* loaded from: classes2.dex */
    public static final class a<T> extends AtomicInteger implements br.b<T>, Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super T> f16406a;

        /* renamed from: b, reason: collision with root package name */
        public final T f16407b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, wq.n nVar) {
            this.f16406a = nVar;
            this.f16407b = obj;
        }

        @Override // br.f
        public final void clear() {
            lazySet(3);
        }

        @Override // xq.b
        public final void dispose() {
            set(3);
        }

        @Override // br.f
        public final boolean isEmpty() {
            if (get() != 1) {
                return true;
            }
            return false;
        }

        @Override // br.f
        public final boolean offer(T t7) {
            throw new UnsupportedOperationException("Should not be called!");
        }

        @Override // br.f
        public final T poll() {
            if (get() == 1) {
                lazySet(3);
                return this.f16407b;
            }
            return null;
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            if ((i10 & 1) != 0) {
                lazySet(1);
                return 1;
            }
            return 0;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (get() == 0 && compareAndSet(0, 2)) {
                T t7 = this.f16407b;
                wq.n<? super T> nVar = this.f16406a;
                nVar.c(t7);
                if (get() == 2) {
                    lazySet(3);
                    nVar.a();
                }
            }
        }
    }

    /* compiled from: ObservableScalarXMap.java */
    /* loaded from: classes2.dex */
    public static final class b<T, R> extends wq.j<R> {

        /* renamed from: a, reason: collision with root package name */
        public final T f16408a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends wq.m<? extends R>> f16409b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(yq.j jVar, Object obj) {
            this.f16408a = obj;
            this.f16409b = jVar;
        }

        @Override // wq.j
        public final void w(wq.n<? super R> nVar) {
            try {
                wq.m<? extends R> apply = this.f16409b.apply(this.f16408a);
                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                wq.m<? extends R> mVar = apply;
                if (mVar instanceof yq.l) {
                    try {
                        Object obj = ((yq.l) mVar).get();
                        if (obj == null) {
                            zq.c.complete(nVar);
                            return;
                        }
                        a aVar = new a(obj, nVar);
                        nVar.b(aVar);
                        aVar.run();
                        return;
                    } catch (Throwable th2) {
                        fe.b.o(th2);
                        zq.c.error(th2, nVar);
                        return;
                    }
                }
                mVar.d(nVar);
            } catch (Throwable th3) {
                fe.b.o(th3);
                zq.c.error(th3, nVar);
            }
        }
    }

    public static <T, R> boolean a(wq.m<T> mVar, wq.n<? super R> nVar, yq.j<? super T, ? extends wq.m<? extends R>> jVar) {
        if (mVar instanceof yq.l) {
            try {
                a0.f fVar = (Object) ((yq.l) mVar).get();
                if (fVar == null) {
                    zq.c.complete(nVar);
                    return true;
                }
                try {
                    wq.m<? extends R> apply = jVar.apply(fVar);
                    Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                    wq.m<? extends R> mVar2 = apply;
                    if (mVar2 instanceof yq.l) {
                        try {
                            Object obj = ((yq.l) mVar2).get();
                            if (obj == null) {
                                zq.c.complete(nVar);
                                return true;
                            }
                            a aVar = new a(obj, nVar);
                            nVar.b(aVar);
                            aVar.run();
                        } catch (Throwable th2) {
                            fe.b.o(th2);
                            zq.c.error(th2, nVar);
                            return true;
                        }
                    } else {
                        mVar2.d(nVar);
                    }
                    return true;
                } catch (Throwable th3) {
                    fe.b.o(th3);
                    zq.c.error(th3, nVar);
                    return true;
                }
            } catch (Throwable th4) {
                fe.b.o(th4);
                zq.c.error(th4, nVar);
                return true;
            }
        }
        return false;
    }
}
