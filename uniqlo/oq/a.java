package oq;

import a7.g;
import ag.v;
import bq.q;
import bq.r;
import bq.s;
import io.reactivex.exceptions.CompositeException;

/* compiled from: SingleDoOnError.java */
/* loaded from: classes2.dex */
public final class a<T> extends q<T> {

    /* renamed from: a, reason: collision with root package name */
    public final s<T> f26893a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.b<? super Throwable> f26894b;

    /* compiled from: SingleDoOnError.java */
    /* renamed from: oq.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0353a implements r<T> {

        /* renamed from: a, reason: collision with root package name */
        public final r<? super T> f26895a;

        public C0353a(r<? super T> rVar) {
            this.f26895a = rVar;
        }

        @Override // bq.r
        public final void b(dq.b bVar) {
            this.f26895a.b(bVar);
        }

        @Override // bq.r
        public final void onError(Throwable th2) {
            try {
                a.this.f26894b.accept(th2);
            } catch (Throwable th3) {
                g.P(th3);
                th2 = new CompositeException(th2, th3);
            }
            this.f26895a.onError(th2);
        }

        @Override // bq.r
        public final void onSuccess(T t7) {
            this.f26895a.onSuccess(t7);
        }
    }

    public a(nq.c cVar, v vVar) {
        this.f26893a = cVar;
        this.f26894b = vVar;
    }

    @Override // bq.q
    public final void e(r<? super T> rVar) {
        this.f26893a.c(new C0353a(rVar));
    }
}
