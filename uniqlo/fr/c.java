package fr;

import wq.r;
import wq.t;
import yq.k;

/* compiled from: MaybeFilterSingle.java */
/* loaded from: classes2.dex */
public final class c<T> extends wq.g<T> {

    /* renamed from: a, reason: collision with root package name */
    public final t<T> f14447a;

    /* renamed from: b, reason: collision with root package name */
    public final k<? super T> f14448b;

    /* compiled from: MaybeFilterSingle.java */
    /* loaded from: classes2.dex */
    public static final class a<T> implements r<T>, xq.b {

        /* renamed from: a, reason: collision with root package name */
        public final wq.h<? super T> f14449a;

        /* renamed from: b, reason: collision with root package name */
        public final k<? super T> f14450b;

        /* renamed from: c, reason: collision with root package name */
        public xq.b f14451c;

        public a(wq.h<? super T> hVar, k<? super T> kVar) {
            this.f14449a = hVar;
            this.f14450b = kVar;
        }

        @Override // wq.r
        public final void b(xq.b bVar) {
            if (zq.b.validate(this.f14451c, bVar)) {
                this.f14451c = bVar;
                this.f14449a.b(this);
            }
        }

        @Override // xq.b
        public final void dispose() {
            xq.b bVar = this.f14451c;
            this.f14451c = zq.b.DISPOSED;
            bVar.dispose();
        }

        @Override // wq.r
        public final void onError(Throwable th2) {
            this.f14449a.onError(th2);
        }

        @Override // wq.r
        public final void onSuccess(T t7) {
            wq.h<? super T> hVar = this.f14449a;
            try {
                if (this.f14450b.test(t7)) {
                    hVar.onSuccess(t7);
                } else {
                    hVar.a();
                }
            } catch (Throwable th2) {
                fe.b.o(th2);
                hVar.onError(th2);
            }
        }
    }

    public c(t<T> tVar, k<? super T> kVar) {
        this.f14447a = tVar;
        this.f14448b = kVar;
    }

    @Override // wq.g
    public final void e(wq.h<? super T> hVar) {
        this.f14447a.c(new a(hVar, this.f14448b));
    }
}
