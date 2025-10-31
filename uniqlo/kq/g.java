package kq;

import a2.k;
import io.reactivex.exceptions.CompositeException;

/* compiled from: CompletableResumeNext.java */
/* loaded from: classes2.dex */
public final class g extends bq.b {

    /* renamed from: a, reason: collision with root package name */
    public final bq.d f21878a;

    /* renamed from: b, reason: collision with root package name */
    public final fq.c<? super Throwable, ? extends bq.d> f21879b;

    /* compiled from: CompletableResumeNext.java */
    /* loaded from: classes2.dex */
    public final class a implements bq.c {

        /* renamed from: a, reason: collision with root package name */
        public final bq.c f21880a;

        /* renamed from: b, reason: collision with root package name */
        public final gq.e f21881b;

        /* compiled from: CompletableResumeNext.java */
        /* renamed from: kq.g$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public final class C0283a implements bq.c {
            public C0283a() {
            }

            @Override // bq.c
            public final void a() {
                a.this.f21880a.a();
            }

            @Override // bq.c
            public final void b(dq.b bVar) {
                gq.e eVar = a.this.f21881b;
                eVar.getClass();
                gq.b.set(eVar, bVar);
            }

            @Override // bq.c
            public final void onError(Throwable th2) {
                a.this.f21880a.onError(th2);
            }
        }

        public a(bq.c cVar, gq.e eVar) {
            this.f21880a = cVar;
            this.f21881b = eVar;
        }

        @Override // bq.c
        public final void a() {
            this.f21880a.a();
        }

        @Override // bq.c
        public final void b(dq.b bVar) {
            gq.e eVar = this.f21881b;
            eVar.getClass();
            gq.b.set(eVar, bVar);
        }

        @Override // bq.c
        public final void onError(Throwable th2) {
            bq.c cVar = this.f21880a;
            try {
                bq.d apply = g.this.f21879b.apply(th2);
                if (apply == null) {
                    NullPointerException nullPointerException = new NullPointerException("The CompletableConsumable returned is null");
                    nullPointerException.initCause(th2);
                    cVar.onError(nullPointerException);
                    return;
                }
                apply.b(new C0283a());
            } catch (Throwable th3) {
                a7.g.P(th3);
                cVar.onError(new CompositeException(th3, th2));
            }
        }
    }

    public g(f fVar, k kVar) {
        this.f21878a = fVar;
        this.f21879b = kVar;
    }

    @Override // bq.b
    public final void e(bq.c cVar) {
        gq.e eVar = new gq.e();
        cVar.b(eVar);
        this.f21878a.b(new a(cVar, eVar));
    }
}
