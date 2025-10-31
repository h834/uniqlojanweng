package oq;

import a7.g;
import bq.q;
import bq.r;
import bq.s;

/* compiled from: SingleDoOnSuccess.java */
/* loaded from: classes2.dex */
public final class b<T> extends q<T> {

    /* renamed from: a, reason: collision with root package name */
    public final s<T> f26897a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.b<? super T> f26898b;

    /* compiled from: SingleDoOnSuccess.java */
    /* loaded from: classes2.dex */
    public final class a implements r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final r<? super T> f26899a;

        public a(r<? super T> rVar) {
            this.f26899a = rVar;
        }

        @Override // bq.r
        public final void b(dq.b bVar) {
            this.f26899a.b(bVar);
        }

        @Override // bq.r
        public final void onError(Throwable th2) {
            this.f26899a.onError(th2);
        }

        @Override // bq.r
        public final void onSuccess(T t7) {
            r<? super T> rVar = this.f26899a;
            try {
                b.this.f26898b.accept(t7);
                rVar.onSuccess(t7);
            } catch (Throwable th2) {
                g.P(th2);
                rVar.onError(th2);
            }
        }
    }

    public b(s<T> sVar, fq.b<? super T> bVar) {
        this.f26897a = sVar;
        this.f26898b = bVar;
    }

    @Override // bq.q
    public final void e(r<? super T> rVar) {
        this.f26897a.c(new a(rVar));
    }
}
