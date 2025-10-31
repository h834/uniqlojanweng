package ir;

import java.util.Iterator;
import java.util.Objects;

/* compiled from: SingleFlatMapIterableObservable.java */
/* loaded from: classes2.dex */
public final class j<T, R> extends wq.j<R> {

    /* renamed from: a, reason: collision with root package name */
    public final wq.t<T> f17487a;

    /* renamed from: b, reason: collision with root package name */
    public final yq.j<? super T, ? extends Iterable<? extends R>> f17488b;

    /* compiled from: SingleFlatMapIterableObservable.java */
    /* loaded from: classes2.dex */
    public static final class a<T, R> extends cr.b<R> implements wq.r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final wq.n<? super R> f17489a;

        /* renamed from: b, reason: collision with root package name */
        public final yq.j<? super T, ? extends Iterable<? extends R>> f17490b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f17491c;

        /* renamed from: d, reason: collision with root package name */
        public volatile Iterator<? extends R> f17492d;

        /* renamed from: e, reason: collision with root package name */
        public volatile boolean f17493e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f17494f;

        public a(wq.n<? super R> nVar, yq.j<? super T, ? extends Iterable<? extends R>> jVar) {
            this.f17489a = nVar;
            this.f17490b = jVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f17491c, bVar)) {
                this.f17491c = bVar;
                this.f17489a.b(this);
            }
        }

        @Override // br.f
        public final void clear() {
            this.f17492d = null;
        }

        @Override // xq.b
        public final void dispose() {
            this.f17493e = true;
            this.f17491c.dispose();
            this.f17491c = zq.b.DISPOSED;
        }

        @Override // br.f
        public final boolean isEmpty() {
            if (this.f17492d == null) {
                return true;
            }
            return false;
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f17491c = zq.b.DISPOSED;
            this.f17489a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            wq.n<? super R> nVar = this.f17489a;
            try {
                Iterator<? extends R> it = this.f17490b.apply(t7).iterator();
                if (!it.hasNext()) {
                    nVar.a();
                    return;
                }
                if (this.f17494f) {
                    this.f17492d = it;
                    nVar.c(null);
                    nVar.a();
                    return;
                }
                while (!this.f17493e) {
                    try {
                        nVar.c(it.next());
                        if (this.f17493e) {
                            return;
                        }
                        try {
                            if (!it.hasNext()) {
                                nVar.a();
                                return;
                            }
                        } catch (Throwable th2) {
                            fe.b.o(th2);
                            nVar.onError(th2);
                            return;
                        }
                    } catch (Throwable th3) {
                        fe.b.o(th3);
                        nVar.onError(th3);
                        return;
                    }
                }
            } catch (Throwable th4) {
                fe.b.o(th4);
                this.f17489a.onError(th4);
            }
        }

        @Override // br.f
        public final R poll() {
            Iterator<? extends R> it = this.f17492d;
            if (it == null) {
                return null;
            }
            R next = it.next();
            Objects.requireNonNull(next, "The iterator returned a null value");
            if (!it.hasNext()) {
                this.f17492d = null;
            }
            return next;
        }

        @Override // br.c
        public final int requestFusion(int i10) {
            if ((i10 & 2) != 0) {
                this.f17494f = true;
                return 2;
            }
            return 0;
        }
    }

    public j(wq.t<T> tVar, yq.j<? super T, ? extends Iterable<? extends R>> jVar) {
        this.f17487a = tVar;
        this.f17488b = jVar;
    }

    @Override // wq.j
    public final void w(wq.n<? super R> nVar) {
        this.f17487a.c(new a(nVar, this.f17488b));
    }
}
